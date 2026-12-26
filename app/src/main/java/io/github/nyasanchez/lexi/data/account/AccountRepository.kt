package io.github.nyasanchez.lexi.data.account

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.ClearCredentialException
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AccountUser(val id: String, val name: String, val email: String)

/** Sesión con Google mediante Firebase. Sin google-services.json la app funciona igual, pero sin cuentas. */
class AccountRepository(context: Context) {
    private val appContext = context.applicationContext
    private val credentials by lazy { CredentialManager.create(appContext) }
    private val webClientId = findWebClientId()

    /** Indica si esta compilación incluye la configuración de Firebase. */
    val available: Boolean = webClientId != null && FirebaseApp.getApps(appContext).isNotEmpty()

    private val auth: FirebaseAuth? = if (available) FirebaseAuth.getInstance() else null
    private val mutableUser = MutableStateFlow(auth?.currentUser?.toAccountUser())
    val user = mutableUser.asStateFlow()

    init {
        auth?.addAuthStateListener { mutableUser.value = it.currentUser?.toAccountUser() }
    }

    suspend fun signIn(activity: Activity) {
        requireAuth().signInWithCredential(requestGoogleCredential(activity)).await()
    }

    suspend fun signOut() {
        requireAuth().signOut()
        try {
            credentials.clearCredentialState(ClearCredentialStateRequest())
        } catch (_: ClearCredentialException) {
            // La sesión de Lexi ya se cerró; solo falló olvidar la última cuenta elegida.
        }
    }

    /** Firebase exige confirmar la identidad poco antes de borrar una cuenta. */
    suspend fun confirmIdentity(activity: Activity) {
        requireNotNull(requireAuth().currentUser).reauthenticate(requestGoogleCredential(activity)).await()
    }

    suspend fun deleteUser() {
        requireNotNull(requireAuth().currentUser).delete().await()
    }

    private suspend fun requestGoogleCredential(activity: Activity): AuthCredential {
        val option = GetSignInWithGoogleOption.Builder(requireNotNull(webClientId)).build()
        val request = GetCredentialRequest.Builder().addCredentialOption(option).build()
        val credential = credentials.getCredential(activity, request).credential
        check(
            credential is CustomCredential &&
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL,
        ) { "Google devolvió una credencial inesperada." }
        return GoogleAuthProvider.getCredential(GoogleIdTokenCredential.createFrom(credential.data).idToken, null)
    }

    private fun requireAuth(): FirebaseAuth = checkNotNull(auth) { "Firebase no está configurado." }

    // El recurso lo genera google-services.json; se busca por nombre para poder compilar sin ese archivo.
    @SuppressLint("DiscouragedApi")
    private fun findWebClientId(): String? {
        val id = appContext.resources.getIdentifier("default_web_client_id", "string", appContext.packageName)
        return if (id == 0) null else appContext.getString(id)
    }

    private fun FirebaseUser.toAccountUser() = AccountUser(uid, displayName.orEmpty(), email.orEmpty())
}
