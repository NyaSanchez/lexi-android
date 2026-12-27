package io.github.nyasanchez.lexi.data.vocabulary

/**
 * Banco del Reto diario: 53 semanas de lunes a domingo, de menor a mayor dificultad.
 * No repite palabras de los niveles. Definiciones y ejemplos redactados para Lexi.
 *
 * El orden decide qué palabra toca cada día. Una vez publicado, no mover, quitar ni insertar entradas:
 * dos personas con versiones distintas verían retos diferentes. Solo se pueden corregir textos o añadir
 * semanas completas al final, antes de que termine la vuelta, conservando un total impar.
 */
internal object DailyVocabulary {
    /** Subnivel de cada día, de lunes a domingo. */
    val weekLevels: List<CefrLevel> = listOf(
        CefrLevel.A1, CefrLevel.A2, CefrLevel.B1, CefrLevel.B1, CefrLevel.B2, CefrLevel.C1, CefrLevel.C2,
    )

    private data class Translation(val spanish: VocabularyText, val english: VocabularyText)

    private fun word(
        spanish: String, spanishDefinition: String, spanishExample: String,
        english: String, englishDefinition: String, englishExample: String,
    ) = Translation(
        VocabularyText(spanish, spanishDefinition, spanishExample),
        VocabularyText(english, englishDefinition, englishExample),
    )

    private val words: List<Translation> = listOf(
        // Semana 1
        word(
            "lluvia", "Agua que cae de las nubes.", "La lluvia mojó mi ropa.",
            "rain", "Water that falls from the clouds.", "The rain soaked my clothes.",
        ),
        word(
            "teléfono", "Aparato para hablar con personas que están lejos.", "Contesta el teléfono, por favor.",
            "telephone", "A device used to speak to people far away.", "Please answer the telephone.",
        ),
        word(
            "carta", "Mensaje escrito en papel que se envía a alguien.", "Recibí una carta de mi amiga.",
            "letter", "A written message sent to someone by mail.", "I received a letter from my friend.",
        ),
        word(
            "clavo", "Pieza de metal con punta que se golpea para unir cosas.", "Colgué el cuadro de un clavo.",
            "nail", "A thin pointed piece of metal hit into walls.", "I hung the picture on a nail.",
        ),
        word(
            "selva", "Bosque tropical con muchas plantas y animales.", "El jaguar vive en la selva.",
            "jungle", "A thick tropical forest.", "The jaguar lives in the jungle.",
        ),
        word(
            "mazmorra", "Prisión subterránea de un castillo.", "Encerraron al traidor en la mazmorra.",
            "dungeon", "An underground prison in a castle.", "They locked the traitor in the dungeon.",
        ),
        word(
            "nítido", "Que se ve con mucha claridad.", "El sonido es nítido.",
            "crisp", "Very clear and sharp.", "The new screen gives a crisp image.",
        ),
        // Semana 2
        word(
            "pelo", "Conjunto de hilos finos que crecen en la cabeza.", "Tiene el pelo largo.",
            "hair", "The thin threads that grow on the head.", "She has long hair.",
        ),
        word(
            "arena", "Granos muy finos que cubren las playas.", "La arena estaba caliente.",
            "sand", "Very fine grains that cover beaches.", "The sand was hot.",
        ),
        word(
            "barato", "Que cuesta poco dinero.", "Este teléfono es barato.",
            "cheap", "Costing little money.", "This phone is cheap.",
        ),
        word(
            "mañana", "Parte del día que va del amanecer al mediodía.", "Corro cada mañana.",
            "morning", "The part of the day before noon.", "I run every morning.",
        ),
        word(
            "ático", "Espacio que queda justo debajo del techo de una casa.", "Hay cajas viejas en el ático.",
            "attic", "The space just under the roof of a house.", "There are old boxes in the attic.",
        ),
        word(
            "óxido", "Capa rojiza que se forma en el hierro húmedo.", "El óxido arruinó la bisagra.",
            "rust", "The reddish layer that forms on wet iron.", "The old gate is covered in rust.",
        ),
        word(
            "audaz", "Que se atreve a hacer cosas arriesgadas.", "Fue una decisión audaz.",
            "bold", "Not afraid to take risks.", "It was a bold decision.",
        ),
        // Semana 3
        word(
            "diente", "Pieza dura y blanca que sirve para morder.", "Al niño se le cayó un diente.",
            "tooth", "A hard white object in the mouth used for biting.", "The boy lost a tooth.",
        ),
        word(
            "zanahoria", "Verdura larga de color anaranjado.", "El conejo come una zanahoria.",
            "carrot", "A long orange vegetable that grows underground.", "The rabbit is eating a carrot.",
        ),
        word(
            "beso", "Contacto de los labios que muestra cariño.", "Le dio un beso en la frente.",
            "kiss", "A touch with the lips that shows love.", "She gave him a kiss on the forehead.",
        ),
        word(
            "sorpresa", "Algo que ocurre sin que se espere.", "La visita fue una sorpresa.",
            "surprise", "Something that happens when you do not expect it.", "The visit was a surprise.",
        ),
        word(
            "cueva", "Hueco natural dentro de una montaña.", "Los murciélagos duermen en la cueva.",
            "cave", "A natural hole in the side of a mountain.", "Bats sleep inside the cave.",
        ),
        word(
            "becario", "Estudiante que trabaja para ganar experiencia.", "El becario aprendió muy rápido.",
            "intern", "A student who works to gain experience.", "The intern learned very quickly.",
        ),
        word(
            "perenne", "Que dura siempre o no pierde sus hojas.", "El pino es un árbol perenne.",
            "perennial", "Lasting for many years.", "Lack of money is a perennial problem.",
        ),
        // Semana 4
        word(
            "tren", "Vehículo largo que avanza sobre vías.", "El tren sale a las ocho.",
            "train", "A long vehicle that travels on tracks.", "The train leaves at eight.",
        ),
        word(
            "sal", "Polvo blanco que da sabor a la comida.", "Le falta sal al arroz.",
            "salt", "White grains used to give flavor to food.", "The rice needs more salt.",
        ),
        word(
            "alumno", "Persona que recibe clases.", "Cada alumno trajo su libro.",
            "student", "A person who is learning at a school.", "Each student brought a book.",
        ),
        word(
            "error", "Algo que se hizo mal sin querer.", "Cometí un error en la cuenta.",
            "mistake", "Something that is wrong or done badly by accident.", "I made a mistake in the bill.",
        ),
        word(
            "otoño", "Estación en la que caen las hojas.", "En otoño los días son más cortos.",
            "autumn", "The season when leaves fall from the trees.", "The days get shorter in autumn.",
        ),
        word(
            "herradura", "Pieza de hierro que se clava en la pata del caballo.", "Colgó una herradura en la puerta.",
            "horseshoe", "A curved piece of iron fixed to the foot of a horse.", "He hung a horseshoe on the door.",
        ),
        word(
            "engañar", "Hacer creer algo que es falso.", "Quiso engañar a sus socios.",
            "deceive", "To make someone believe something false.", "He tried to deceive his partners.",
        ),
        // Semana 5
        word(
            "nieve", "Copos blancos y fríos que caen en invierno.", "La nieve cubre el jardín.",
            "snow", "Soft white flakes that fall from the sky in winter.", "The snow covers the garden.",
        ),
        word(
            "parque", "Lugar con árboles y juegos para pasear.", "Los niños corren en el parque.",
            "park", "A public place with grass and trees.", "The children run in the park.",
        ),
        word(
            "soldado", "Persona que forma parte de un ejército.", "El soldado volvió a casa.",
            "soldier", "A person who is in an army.", "The soldier returned home.",
        ),
        word(
            "pelota", "Objeto redondo que se lanza, se bota o se patea.", "La pelota cayó en el techo.",
            "ball", "A round object that is thrown, kicked or hit.", "The ball landed on the roof.",
        ),
        word(
            "lección", "Tema que se estudia en una clase.", "La lección de hoy es corta.",
            "lesson", "A period of time in which something is taught.", "Today's lesson is short.",
        ),
        word(
            "jinete", "Persona que monta a caballo.", "El jinete cayó en el último salto.",
            "rider", "A person who travels on a horse.", "The rider fell at the last jump.",
        ),
        word(
            "divulgar", "Dar a conocer algo a mucha gente.", "No quiso divulgar la noticia.",
            "disclose", "To make hidden information known.", "He refused to disclose the details.",
        ),
        // Semana 6
        word(
            "limón", "Fruta pequeña de sabor muy ácido.", "Ponle limón a la sopa.",
            "lemon", "A yellow fruit with a very sour taste.", "Add some lemon to the soup.",
        ),
        word(
            "jugo", "Bebida que se saca de las frutas.", "Tomé jugo de naranja.",
            "juice", "A drink made from fruit.", "I drank orange juice.",
        ),
        word(
            "piloto", "Persona que conduce un avión.", "El piloto saludó a los pasajeros.",
            "pilot", "A person who flies a plane.", "The pilot greeted the passengers.",
        ),
        word(
            "verano", "Estación más calurosa del año.", "En verano vamos al mar.",
            "summer", "The hottest season of the year.", "We go to the sea in summer.",
        ),
        word(
            "costa", "Tierra que está junto al mar.", "Recorrimos la costa en coche.",
            "coast", "The land next to the sea.", "We drove along the coast.",
        ),
        word(
            "garra", "Uña curva y afilada de algunos animales.", "El halcón tiene una garra herida.",
            "claw", "A curved sharp nail on an animal's foot.", "The hawk has an injured claw.",
        ),
        word(
            "asombro", "Gran admiración ante algo extraordinario.", "Miró el cielo con asombro.",
            "awe", "A feeling of great respect and wonder.", "He looked at the sky in awe.",
        ),
        // Semana 7
        word(
            "oreja", "Parte del cuerpo a cada lado de la cabeza que ayuda a oír.", "Lleva un arete en la oreja.",
            "ear", "The part of the body on each side of the head used for hearing.", "She wears an earring in one ear.",
        ),
        word(
            "cielo", "Espacio azul que se ve sobre la tierra.", "El cielo está despejado.",
            "sky", "The space above the earth where clouds appear.", "The sky is clear today.",
        ),
        word(
            "sucio", "Que tiene manchas o polvo.", "Tu pantalón está sucio.",
            "dirty", "Covered with marks or mud.", "Your trousers are dirty.",
        ),
        word(
            "mochila", "Objeto con dos correas que se carga en la espalda.", "Mi mochila pesa demasiado.",
            "backpack", "A container with two straps carried behind the shoulders.", "My backpack is too heavy.",
        ),
        word(
            "hueso", "Cada una de las piezas duras del esqueleto.", "El perro entierra su hueso.",
            "bone", "One of the hard parts of a skeleton.", "The dog buried its bone.",
        ),
        word(
            "aprendiz", "Persona que aprende un oficio trabajando.", "El aprendiz ayuda en el taller.",
            "apprentice", "A person who learns a trade by working with an expert.", "The apprentice helps in the workshop.",
        ),
        word(
            "efímero", "Que dura muy poco tiempo.", "Fue un éxito efímero.",
            "fleeting", "Lasting only a very short time.", "We had a fleeting glimpse of the comet.",
        ),
        // Semana 8
        word(
            "nariz", "Parte de la cara con la que se respira y se huele.", "Tengo la nariz fría.",
            "nose", "The part of the face used for breathing and smelling.", "My nose is cold.",
        ),
        word(
            "papa", "Alimento que crece bajo la tierra y se come frito o hervido.", "Pela la papa antes de cocerla.",
            "potato", "A round vegetable that grows underground and is often fried.", "Peel the potato before cooking it.",
        ),
        word(
            "baile", "Movimiento del cuerpo al ritmo de la música.", "Practican un baile tradicional.",
            "dance", "A series of movements done to music.", "They are practicing a traditional dance.",
        ),
        word(
            "revista", "Publicación con artículos y fotos que sale cada semana o mes.", "Compré una revista de cocina.",
            "magazine", "A thin publication with articles and photos, sold weekly or monthly.", "I bought a cooking magazine.",
        ),
        word(
            "pintor", "Artista que hace cuadros.", "El pintor terminó el retrato.",
            "painter", "An artist who makes pictures.", "The painter finished the portrait.",
        ),
        word(
            "alba", "Primera luz del día antes de salir el sol.", "Salieron de viaje al alba.",
            "dawn", "The first light of the day.", "They left on their trip at dawn.",
        ),
        word(
            "otorgar", "Conceder algo a alguien.", "Van a otorgar tres becas.",
            "bestow", "To give something as an honor.", "The king will bestow a title on her.",
        ),
        // Semana 9
        word(
            "elefante", "Animal muy grande con trompa y orejas enormes.", "El elefante bebe con la trompa.",
            "elephant", "A very large grey animal with a trunk.", "The elephant drinks with its trunk.",
        ),
        word(
            "vaso", "Recipiente sin asa que se usa para beber.", "Sirve agua en el vaso.",
            "glass", "A container without a handle used for drinking.", "Pour some water into the glass.",
        ),
        word(
            "falda", "Prenda que cuelga de la cintura y no cubre cada pierna por separado.", "La falda le llega a las rodillas.",
            "skirt", "Clothing that hangs from the waist and has no separate legs.", "Her skirt reaches her knees.",
        ),
        word(
            "frío", "Que tiene la temperatura baja.", "El café ya está frío.",
            "cold", "Having a low temperature.", "The coffee is cold now.",
        ),
        word(
            "cascada", "Caída de agua desde un lugar alto.", "Nadamos cerca de la cascada.",
            "waterfall", "A place where a river drops from a high point.", "We swam near the waterfall.",
        ),
        word(
            "moho", "Hongo que crece en lugares o alimentos húmedos.", "El pan tiene moho.",
            "mold", "A soft growth that appears on old food or damp walls.", "There is mold on the bread.",
        ),
        word(
            "escudriñar", "Examinar algo con mucha atención.", "Se puso a escudriñar el mapa.",
            "scrutinize", "To examine something very carefully.", "The auditors will scrutinize every bill.",
        ),
        // Semana 10
        word(
            "oveja", "Animal de granja cubierto de lana.", "La oveja sigue al pastor.",
            "sheep", "A farm animal covered in wool.", "The sheep follows the shepherd.",
        ),
        word(
            "frijol", "Semilla que se come guisada y es típica de México.", "Quiero un taco de frijol.",
            "bean", "A seed eaten as a vegetable, often cooked in a pot.", "He planted a bean in the pot.",
        ),
        word(
            "fuerte", "Que tiene mucho poder físico.", "Es tan fuerte que cargó el sofá.",
            "strong", "Having a lot of physical power.", "She is strong enough to lift the sofa.",
        ),
        word(
            "cuerda", "Hilo muy grueso que sirve para atar.", "Ata la caja con una cuerda.",
            "rope", "Thick strong string used for tying things.", "Tie the box with a rope.",
        ),
        word(
            "colina", "Elevación del terreno menor que una montaña.", "La casa está sobre una colina.",
            "hill", "An area of high land, smaller than a mountain.", "The house is on a hill.",
        ),
        word(
            "grieta", "Abertura larga y delgada en una superficie.", "Hay una grieta en la pared.",
            "crack", "A long thin opening in a surface.", "There is a crack in the wall.",
        ),
        word(
            "codicia", "Deseo excesivo de tener riquezas.", "La codicia lo llevó a la ruina.",
            "greed", "A strong desire to have more than you need.", "His greed led to his ruin.",
        ),
        // Semana 11
        word(
            "ratón", "Animal pequeño, de cola larga, al que persiguen los gatos.", "Un ratón se escondió en la pared.",
            "mouse", "A small animal with a long tail that cats chase.", "A mouse hid in the wall.",
        ),
        word(
            "tienda", "Lugar donde se venden cosas.", "La tienda cierra a las nueve.",
            "store", "A place where things are sold.", "The store closes at nine.",
        ),
        word(
            "palabra", "Unidad con significado que se dice o se escribe.", "No entiendo esta palabra.",
            "word", "A unit of speech or writing that has a meaning.", "I do not understand this word.",
        ),
        word(
            "cuello", "Parte del cuerpo que une la cabeza con los hombros.", "Me duele el cuello.",
            "neck", "The part of the body between the head and the shoulders.", "My neck hurts.",
        ),
        word(
            "sangre", "Líquido rojo que recorre el cuerpo.", "Le sacaron sangre del brazo.",
            "blood", "The red liquid that flows through the body.", "They took blood from his arm.",
        ),
        word(
            "telar", "Máquina para hacer telas con hilos.", "Mi abuela trabajaba en un telar.",
            "loom", "A machine for weaving thread into cloth.", "My grandmother worked at a loom.",
        ),
        word(
            "desafiar", "Enfrentarse a alguien o a una regla.", "Se atrevió a desafiar al rey.",
            "defy", "To refuse openly to obey.", "She dared to defy the king.",
        ),
        // Semana 12
        word(
            "playa", "Orilla del mar cubierta de arena.", "Fuimos a la playa en verano.",
            "beach", "An area of sand next to the sea.", "We went to the beach in summer.",
        ),
        word(
            "bicicleta", "Vehículo de dos ruedas que se mueve con pedales.", "Voy a la escuela en bicicleta.",
            "bicycle", "A vehicle with two wheels moved by pedals.", "I ride my bicycle to school.",
        ),
        word(
            "vacío", "Que no tiene nada dentro.", "El refrigerador está vacío.",
            "empty", "With nothing inside.", "The fridge is empty.",
        ),
        word(
            "canasta", "Recipiente tejido con asas.", "Llevó fruta en una canasta.",
            "basket", "A container made of woven strips.", "She carried fruit in a basket.",
        ),
        word(
            "espalda", "Parte posterior del cuerpo, del cuello a la cintura.", "Duerme de espalda.",
            "back", "The rear part of the body, from the neck to the waist.", "He sleeps on his back.",
        ),
        word(
            "jurado", "Grupo de personas que decide en un juicio.", "El jurado lo declaró inocente.",
            "jury", "A group of people who decide a case in court.", "The jury found him innocent.",
        ),
        word(
            "podar", "Cortar ramas para que la planta crezca mejor.", "Hay que podar los rosales.",
            "prune", "To cut branches so that a plant grows better.", "It is time to prune the roses.",
        ),
        // Semana 13
        word(
            "bebé", "Persona que acaba de nacer o tiene pocos meses.", "El bebé duerme en su cuarto.",
            "baby", "A very young child who cannot walk or talk yet.", "The baby is sleeping in his room.",
        ),
        word(
            "hormiga", "Insecto pequeño que vive en grupos bajo la tierra.", "Una hormiga carga una hoja.",
            "ant", "A tiny insect that lives in large groups underground.", "An ant is carrying a leaf.",
        ),
        word(
            "ladrón", "Persona que roba.", "El ladrón entró por la ventana.",
            "thief", "A person who steals things.", "The thief came in through the window.",
        ),
        word(
            "examen", "Prueba para medir lo que alguien sabe.", "El examen tiene veinte preguntas.",
            "exam", "A formal test of what someone knows.", "The exam has twenty questions.",
        ),
        word(
            "pincel", "Instrumento con cerdas para pintar cuadros.", "Limpia el pincel con agua.",
            "brush", "A tool with hairs used for painting.", "Clean the brush with water.",
        ),
        word(
            "partera", "Mujer que ayuda en los nacimientos.", "La partera llegó de madrugada.",
            "midwife", "A person trained to help women give birth.", "The midwife arrived before sunrise.",
        ),
        word(
            "desdén", "Actitud de desprecio hacia alguien.", "Me respondió con desdén.",
            "disdain", "The feeling that someone does not deserve respect.", "She answered me with disdain.",
        ),
        // Semana 14
        word(
            "león", "Felino grande con melena que vive en África.", "El león rugió muy fuerte.",
            "lion", "A large wild cat; the male has a mane.", "The lion roared loudly.",
        ),
        word(
            "raíz", "Parte de la planta que crece bajo la tierra.", "La raíz absorbe el agua.",
            "root", "The part of a plant that grows underground.", "The root takes in water.",
        ),
        word(
            "banco", "Empresa que guarda y presta dinero.", "Fui al banco a pagar.",
            "bank", "A business that keeps and lends money.", "I went to the bank to pay.",
        ),
        word(
            "cuento", "Narración corta de hechos inventados.", "Me leyó un cuento antes de dormir.",
            "story", "A description of events, real or imagined.", "He told me a story before bed.",
        ),
        word(
            "alegría", "Sentimiento de gran felicidad.", "Saltó de alegría.",
            "joy", "A feeling of great happiness.", "She jumped for joy.",
        ),
        word(
            "refrán", "Frase popular que da un consejo.", "Mi abuela tiene un refrán para todo.",
            "proverb", "A well-known saying that gives advice.", "My grandmother has a proverb for everything.",
        ),
        word(
            "sagaz", "Que entiende con rapidez lo que no es evidente.", "La sagaz detective halló la pista.",
            "astute", "Quick to see how to gain an advantage.", "The astute detective found the clue.",
        ),
        // Semana 15
        word(
            "calle", "Camino de una ciudad por donde pasan coches.", "Cruza la calle con cuidado.",
            "street", "A road in a city with buildings along it.", "Cross the street carefully.",
        ),
        word(
            "primo", "Hijo de un tío o de una tía.", "Mi primo juega futbol.",
            "cousin", "The child of your uncle or aunt.", "My cousin plays football.",
        ),
        word(
            "regalo", "Cosa que se da a alguien sin cobrarle.", "Abrió el regalo con cuidado.",
            "gift", "Something you give to someone without asking for money.", "She opened the gift carefully.",
        ),
        word(
            "premio", "Lo que recibe quien gana un concurso.", "Ganó el primer premio.",
            "prize", "Something given to the winner of a competition.", "She won first prize.",
        ),
        word(
            "barril", "Recipiente grande y redondo para guardar líquidos.", "El vino reposa en un barril.",
            "barrel", "A large round container for liquids.", "The wine rests in a barrel.",
        ),
        word(
            "gaviota", "Ave blanca y gris que vive cerca del mar.", "La gaviota me robó el pan.",
            "seagull", "A white and grey bird that lives near the sea.", "The seagull stole my sandwich.",
        ),
        word(
            "locuaz", "Que habla mucho.", "El vino lo volvió locuaz.",
            "talkative", "Liking to speak a lot.", "He becomes talkative after dinner.",
        ),
        // Semana 16
        word(
            "pie", "Parte del cuerpo sobre la que se camina.", "Me duele el pie derecho.",
            "foot", "The part of the body you stand on.", "My right foot hurts.",
        ),
        word(
            "plato", "Objeto redondo y plano donde se sirve la comida.", "Lava el plato después de comer.",
            "plate", "A flat round dish that food is served on.", "Wash your plate after eating.",
        ),
        word(
            "camino", "Vía por la que se va de un lugar a otro.", "El camino está lleno de baches.",
            "road", "A hard surface that vehicles travel on.", "The road is full of holes.",
        ),
        word(
            "oficina", "Lugar donde trabajan personas con escritorios.", "La oficina abre a las nueve.",
            "office", "A place where people work at desks.", "The office opens at nine.",
        ),
        word(
            "sello", "Papel pequeño que se pega en las cartas para enviarlas.", "Al sobre le falta un sello.",
            "stamp", "A small piece of paper stuck on a letter before mailing it.", "The envelope needs a stamp.",
        ),
        word(
            "glaciar", "Gran masa de hielo que se mueve muy despacio.", "El glaciar pierde hielo cada año.",
            "glacier", "A huge mass of ice that moves very slowly.", "The glacier loses ice every year.",
        ),
        word(
            "tedio", "Sensación de aburrimiento.", "Leía para escapar del tedio.",
            "boredom", "The feeling of having nothing interesting to do.", "He read to escape boredom.",
        ),
        // Semana 17
        word(
            "cama", "Mueble en el que se duerme.", "Mi cama es muy cómoda.",
            "bed", "A piece of furniture you sleep on.", "My bed is very comfortable.",
        ),
        word(
            "piña", "Fruta tropical de cáscara dura y hojas puntiagudas.", "El jugo es de piña.",
            "pineapple", "A tropical fruit with rough skin and spiky leaves.", "This is pineapple juice.",
        ),
        word(
            "amor", "Sentimiento de cariño muy grande.", "Escribió un poema de amor.",
            "love", "A very strong feeling of affection.", "He wrote a poem about love.",
        ),
        word(
            "anillo", "Aro que se lleva en el dedo como adorno.", "Perdió su anillo en la playa.",
            "ring", "A circular piece of jewelry worn on a finger.", "She lost her ring at the beach.",
        ),
        word(
            "pulmón", "Órgano con el que se respira.", "Respira hondo y llena cada pulmón.",
            "lung", "One of the two organs used for breathing.", "The X-ray shows a healthy lung.",
        ),
        word(
            "chispa", "Partícula encendida que salta del fuego.", "Una chispa inició el fuego.",
            "spark", "A tiny piece of burning material that flies off.", "A spark started the fire.",
        ),
        word(
            "sosiego", "Estado de calma y tranquilidad.", "Buscaba sosiego en el campo.",
            "stillness", "A state of complete calm and silence.", "I love the stillness of the countryside.",
        ),
        // Semana 18
        word(
            "vaca", "Animal de granja que da leche.", "La vaca come pasto.",
            "cow", "A large farm animal that gives milk.", "The cow is eating grass.",
        ),
        word(
            "uva", "Fruta pequeña que crece en racimos.", "Esta uva no tiene semillas.",
            "grape", "A small round fruit that grows in bunches.", "This grape has no seeds.",
        ),
        word(
            "lágrima", "Gota que sale de los ojos al llorar.", "Una lágrima corrió por su cara.",
            "tear", "A drop of water that falls from the eye when you cry.", "A tear ran down his face.",
        ),
        word(
            "precio", "Cantidad que hay que pagar por algo.", "El precio subió otra vez.",
            "price", "The amount you have to pay for something.", "The price went up again.",
        ),
        word(
            "cartero", "Persona que reparte las cartas.", "El cartero tocó el timbre.",
            "mailman", "A man who delivers letters to houses.", "The mailman rang the doorbell.",
        ),
        word(
            "palanca", "Barra que ayuda a mover algo pesado.", "Levantó la piedra con una palanca.",
            "lever", "A bar used to lift or move something heavy.", "He used a lever to move the rock.",
        ),
        word(
            "menguar", "Hacerse poco a poco más pequeño.", "Las reservas empezaron a menguar.",
            "dwindle", "To become gradually smaller.", "Our supplies began to dwindle.",
        ),
        // Semana 19
        word(
            "naranja", "Fruta redonda y jugosa con la que se hace jugo.", "Comí una naranja en el desayuno.",
            "orange", "A round juicy fruit with a thick skin.", "I ate an orange for breakfast.",
        ),
        word(
            "carne", "Parte de los animales que se come.", "La carne está bien cocida.",
            "meat", "The part of an animal that people eat.", "The meat is well cooked.",
        ),
        word(
            "madera", "Material que se obtiene de los árboles.", "La mesa es de madera.",
            "wood", "The hard material that trees are made of.", "The table is made of wood.",
        ),
        word(
            "ruido", "Sonido fuerte o desagradable.", "No puedo dormir con tanto ruido.",
            "noise", "A loud or unpleasant sound.", "I cannot sleep with all this noise.",
        ),
        word(
            "tornillo", "Pieza de metal con rosca que se gira para fijar algo.", "Aprieta bien el tornillo.",
            "screw", "A metal pin with a spiral line that you turn to fix things.", "Tighten the screw well.",
        ),
        word(
            "avispa", "Insecto amarillo y negro que pica y no hace miel.", "La avispa hizo su nido en el techo.",
            "wasp", "A black and yellow insect that stings and makes no honey.", "The wasp built its nest on the roof.",
        ),
        word(
            "taciturno", "Que habla poco y parece triste.", "Estuvo taciturno toda la cena.",
            "sullen", "Silent and in a bad mood.", "He was sullen all through dinner.",
        ),
        // Semana 20
        word(
            "gallina", "Ave de granja que pone huevos.", "La gallina puso tres huevos.",
            "hen", "A female farm bird that lays eggs.", "The hen laid three eggs.",
        ),
        word(
            "zorro", "Animal salvaje de cola peluda y hocico puntiagudo.", "El zorro cruzó el camino.",
            "fox", "A wild animal with a bushy tail and a pointed nose.", "The fox crossed the path.",
        ),
        word(
            "corbata", "Tira de tela que se anuda al cuello de la camisa.", "Usa corbata en la oficina.",
            "tie", "A long strip of cloth worn around the neck with a shirt.", "He wears a tie at the office.",
        ),
        word(
            "seco", "Que no tiene agua ni humedad.", "El suelo ya está seco.",
            "dry", "Without any water.", "The ground is dry now.",
        ),
        word(
            "jardinero", "Persona que cuida plantas y flores.", "El jardinero riega las rosas.",
            "gardener", "A person who takes care of plants and flowers.", "The gardener waters the roses.",
        ),
        word(
            "aserrín", "Polvo que se desprende al cortar madera.", "El taller está lleno de aserrín.",
            "sawdust", "The powder produced when wood is cut.", "The workshop is covered in sawdust.",
        ),
        word(
            "sumiso", "Que obedece sin protestar.", "Bajó la cabeza con gesto sumiso.",
            "submissive", "Always obeying others without question.", "The dog lowered its head in a submissive way.",
        ),
        // Semana 21
        word(
            "ciudad", "Lugar grande con muchas calles y edificios.", "Vivo en una ciudad ruidosa.",
            "city", "A large place with many streets and buildings.", "I live in a noisy city.",
        ),
        word(
            "sandía", "Fruta grande, verde por fuera y roja por dentro.", "La sandía refresca en verano.",
            "watermelon", "A large fruit that is green outside and red inside.", "We ate watermelon in the park.",
        ),
        word(
            "calor", "Temperatura alta.", "Hace mucho calor en mayo.",
            "heat", "High temperature.", "I cannot stand the heat in May.",
        ),
        word(
            "cocinero", "Persona que prepara la comida.", "El cocinero probó la salsa.",
            "cook", "A person who prepares food.", "The cook tasted the sauce.",
        ),
        word(
            "pegamento", "Sustancia que sirve para unir cosas.", "Une las piezas con pegamento.",
            "glue", "A sticky substance used to join things.", "Join the pieces with glue.",
        ),
        word(
            "hocico", "Parte saliente de la cara de un animal.", "El perro metió el hocico en la bolsa.",
            "snout", "The long nose and mouth of an animal.", "The dog pushed its snout into the bag.",
        ),
        word(
            "trueque", "Intercambio de cosas sin usar dinero.", "Hicieron un trueque de maíz por sal.",
            "barter", "The exchange of goods without using money.", "The village lived by barter.",
        ),
        // Semana 22
        word(
            "niña", "Persona de sexo femenino que todavía es pequeña.", "La niña lee un libro.",
            "girl", "A young female person.", "The girl is reading a book.",
        ),
        word(
            "cebra", "Animal parecido al caballo con rayas blancas y negras.", "La cebra bebe en el río.",
            "zebra", "An African animal like a horse with black and white stripes.", "The zebra drinks from the river.",
        ),
        word(
            "biblioteca", "Lugar donde se guardan y prestan libros.", "Estudio en la biblioteca.",
            "library", "A place where you can read or borrow books.", "I study at the library.",
        ),
        word(
            "fábrica", "Lugar donde se producen cosas con máquinas.", "La fábrica hace zapatos.",
            "factory", "A building where things are made with machines.", "The factory makes shoes.",
        ),
        word(
            "freno", "Mecanismo que detiene un vehículo.", "Pisa el freno despacio.",
            "brake", "The part of a vehicle that makes it stop.", "Press the brake slowly.",
        ),
        word(
            "zanja", "Hoyo largo y estrecho hecho en la tierra.", "El coche cayó en una zanja.",
            "ditch", "A long narrow channel dug at the side of a road.", "The car fell into a ditch.",
        ),
        word(
            "enmendar", "Corregir algo que está mal.", "Quiere enmendar su error.",
            "amend", "To make changes to a law or text.", "They voted to amend the law.",
        ),
        // Semana 23
        word(
            "reina", "Mujer que es la máxima autoridad de una monarquía.", "La reina saludó a la gente.",
            "queen", "A woman who rules a country because of her royal family.", "The queen waved to the people.",
        ),
        word(
            "aceite", "Líquido graso que se usa para freír.", "Calienta el aceite en la sartén.",
            "oil", "A thick liquid used for frying.", "Heat the oil in the pan.",
        ),
        word(
            "cumpleaños", "Aniversario del nacimiento de una persona.", "Hoy es el cumpleaños de Ana.",
            "birthday", "The date on which a person was born.", "Today is my birthday.",
        ),
        word(
            "enfermo", "Que tiene mala salud.", "Mi hermano está enfermo.",
            "sick", "Not healthy.", "My brother is sick today.",
        ),
        word(
            "carpintero", "Persona que hace muebles de madera.", "El carpintero arregló la puerta.",
            "carpenter", "A person who makes things out of wood.", "The carpenter fixed the door.",
        ),
        word(
            "tejón", "Mamífero de cara rayada que excava túneles.", "El tejón salió de su madriguera.",
            "badger", "An animal with a striped face that digs tunnels.", "The badger came out of its hole.",
        ),
        word(
            "apaciguar", "Calmar a alguien que está enojado.", "Intentó apaciguar a la multitud.",
            "appease", "To make someone less angry by giving what they want.", "He tried to appease the crowd.",
        ),
        // Semana 24
        word(
            "pato", "Ave que nada y tiene el pico plano.", "Un pato nada en el lago.",
            "duck", "A water bird with a flat beak.", "A duck is swimming in the lake.",
        ),
        word(
            "tenedor", "Cubierto con puntas para pinchar la comida.", "El tenedor va a la izquierda.",
            "fork", "A tool with points used for picking up food.", "The fork goes on the left.",
        ),
        word(
            "caja", "Recipiente cuadrado, a menudo de cartón.", "Guardé los libros en una caja.",
            "box", "A container with flat sides, often made of cardboard.", "I put the books in a box.",
        ),
        word(
            "panadero", "Persona que hace pan.", "El panadero se levanta a las cuatro.",
            "baker", "A person who makes bread.", "The baker gets up at four.",
        ),
        word(
            "risa", "Sonido que se hace cuando algo es gracioso.", "Su risa es contagiosa.",
            "laughter", "The sound people make when something is funny.", "We heard laughter in the next room.",
        ),
        word(
            "coartada", "Prueba de que alguien estaba en otro lugar.", "El sospechoso no tenía coartada.",
            "alibi", "Proof that someone was somewhere else during a crime.", "The suspect had no alibi.",
        ),
        word(
            "áspero", "Que no es suave al tacto.", "El papel de lija es áspero.",
            "rough", "Not smooth to the touch.", "His hands are rough from work.",
        ),
        // Semana 25
        word(
            "arroz", "Granos blancos y pequeños que se comen cocidos.", "Hoy comemos arroz con pollo.",
            "rice", "Small white grains that are cooked and eaten.", "Today we are having rice with chicken.",
        ),
        word(
            "maíz", "Cereal de granos amarillos con el que se hacen tortillas.", "La tortilla es de maíz.",
            "corn", "A tall plant with yellow grains that people eat.", "We grow corn on the farm.",
        ),
        word(
            "farmacia", "Lugar donde se venden medicinas.", "La farmacia abre toda la noche.",
            "pharmacy", "A place where medicines are sold.", "The pharmacy is open all night.",
        ),
        word(
            "bolsa", "Recipiente flexible para llevar cosas.", "Guarda el pan en la bolsa.",
            "bag", "A soft container used to carry things.", "Put the bread in the bag.",
        ),
        word(
            "famoso", "Conocido por muchas personas.", "Es un cantante famoso.",
            "famous", "Known by many people.", "She is a famous singer.",
        ),
        word(
            "lápida", "Piedra con el nombre de un difunto.", "Dejó flores junto a la lápida.",
            "tombstone", "A stone that marks a grave.", "She left flowers by the tombstone.",
        ),
        word(
            "congoja", "Pena muy intensa.", "La noticia lo llenó de congoja.",
            "anguish", "Extreme mental pain.", "The news filled him with anguish.",
        ),
        // Semana 26
        word(
            "corazón", "Órgano que mueve la sangre por el cuerpo.", "El corazón late rápido al correr.",
            "heart", "The organ that moves blood around the body.", "Your heart beats fast when you run.",
        ),
        word(
            "hielo", "Agua congelada.", "Ponle hielo al refresco.",
            "ice", "Frozen water.", "Put some ice in the drink.",
        ),
        word(
            "papel", "Material delgado sobre el que se escribe.", "Dame una hoja de papel.",
            "paper", "Thin material used for writing on.", "Give me a sheet of paper.",
        ),
        word(
            "pintura", "Líquido de color que se aplica en paredes o cuadros.", "La pintura todavía está fresca.",
            "paint", "A colored liquid used to cover walls or make pictures.", "The paint is still wet.",
        ),
        word(
            "granero", "Edificio donde se guarda el grano.", "El granero está lleno de trigo.",
            "barn", "A large farm building for storing crops.", "The barn is full of hay.",
        ),
        word(
            "foca", "Mamífero marino con aletas que descansa en las rocas.", "La foca duerme sobre el hielo.",
            "seal", "A sea mammal with flippers that rests on rocks.", "The seal is sleeping on the ice.",
        ),
        word(
            "tibio", "Ni frío ni caliente.", "El té ya está tibio.",
            "lukewarm", "Only slightly warm.", "The tea is lukewarm now.",
        ),
        // Semana 27
        word(
            "caballo", "Animal grande de cuatro patas que se puede montar.", "El caballo corre por el campo.",
            "horse", "A large four-legged animal that people ride.", "The horse runs across the field.",
        ),
        word(
            "taza", "Recipiente con asa para bebidas calientes.", "Quiero una taza de chocolate.",
            "cup", "A small container with a handle for hot drinks.", "I want a cup of hot chocolate.",
        ),
        word(
            "calcetín", "Prenda de tela que cubre el pie dentro del zapato.", "Perdí un calcetín en la lavadora.",
            "sock", "A soft piece of clothing worn on the foot inside a shoe.", "I lost a sock in the washing machine.",
        ),
        word(
            "semana", "Periodo de siete días.", "Nos vemos la próxima semana.",
            "week", "A period of seven days.", "See you next week.",
        ),
        word(
            "ascensor", "Aparato que sube y baja personas en un edificio.", "El ascensor no funciona.",
            "elevator", "A machine that carries people up and down in a building.", "The elevator is not working.",
        ),
        word(
            "langosta", "Crustáceo marino muy apreciado como alimento.", "Pidió langosta para cenar.",
            "lobster", "A sea animal with a hard shell and two large claws.", "She ordered lobster for dinner.",
        ),
        word(
            "aplazar", "Dejar algo para más adelante.", "Decidieron aplazar la reunión.",
            "postpone", "To arrange for something to happen later.", "They decided to postpone the meeting.",
        ),
        // Semana 28
        word(
            "estrella", "Punto de luz que se ve en el cielo de noche.", "Vimos una estrella muy brillante.",
            "star", "A small bright point of light in the night sky.", "We saw a very bright star.",
        ),
        word(
            "viento", "Aire que se mueve en la naturaleza.", "El viento tiró las hojas.",
            "wind", "Air that moves outdoors.", "The wind blew the leaves away.",
        ),
        word(
            "abrigo", "Prenda larga que se usa encima de la ropa cuando hace frío.", "Ponte el abrigo antes de salir.",
            "coat", "A long piece of clothing worn outdoors to keep warm.", "Put on your coat before you leave.",
        ),
        word(
            "collar", "Adorno que se lleva alrededor del cuello.", "El collar es de perlas.",
            "necklace", "A piece of jewelry worn around the neck.", "Her necklace is made of pearls.",
        ),
        word(
            "odio", "Sentimiento muy fuerte de rechazo hacia alguien.", "El odio no resuelve nada.",
            "hate", "A very strong feeling of dislike.", "His eyes were full of hate.",
        ),
        word(
            "escudo", "Arma defensiva que protege de los golpes.", "El guerrero alzó su escudo.",
            "shield", "A large object carried for protection in battle.", "The warrior raised his shield.",
        ),
        word(
            "ahondar", "Investigar algo con más profundidad.", "Conviene ahondar en el tema.",
            "delve", "To search deeply for information.", "We need to delve into the subject.",
        ),
        // Semana 29
        word(
            "cabeza", "Parte superior del cuerpo, donde están los ojos y la boca.", "Me duele la cabeza.",
            "head", "The top part of the body, where the eyes and mouth are.", "He nodded his head.",
        ),
        word(
            "lengua", "Órgano de la boca con el que se perciben los sabores.", "Me quemé la lengua con la sopa.",
            "tongue", "The soft part inside the mouth used for tasting.", "I burned my tongue with the soup.",
        ),
        word(
            "limpio", "Que no tiene manchas ni polvo.", "Dejó el cuarto limpio.",
            "clean", "Without marks or dust.", "He left the room clean.",
        ),
        word(
            "juego", "Actividad con reglas que se hace por diversión.", "Este juego es para cuatro personas.",
            "game", "An activity with rules that people do for fun.", "This game is for four people.",
        ),
        word(
            "rodilla", "Parte por la que se dobla la pierna.", "Se raspó la rodilla al caer.",
            "knee", "The part in the middle of the leg where it bends.", "He scraped his knee when he fell.",
        ),
        word(
            "topo", "Animal casi ciego que vive bajo tierra.", "Un topo hizo hoyos en el jardín.",
            "mole", "A small, almost blind animal that lives underground.", "A mole dug holes in the garden.",
        ),
        word(
            "fiable", "Que merece confianza.", "Necesito una fuente fiable.",
            "reliable", "That can be trusted to work well.", "I need a reliable source.",
        ),
        // Semana 30
        word(
            "tigre", "Felino grande con rayas negras.", "El tigre caza de noche.",
            "tiger", "A large wild cat with black stripes.", "The tiger hunts at night.",
        ),
        word(
            "lago", "Extensión de agua dulce rodeada de tierra.", "Pescamos en el lago.",
            "lake", "A large area of water surrounded by land.", "We went fishing on the lake.",
        ),
        word(
            "juguete", "Objeto con el que los niños se divierten.", "Su juguete favorito es un robot.",
            "toy", "An object that children play with.", "His favorite toy is a robot.",
        ),
        word(
            "miedo", "Lo que se siente ante un peligro.", "Le tiene miedo a la oscuridad.",
            "fear", "The feeling you have when you are in danger.", "She has a fear of the dark.",
        ),
        word(
            "volcán", "Montaña por la que puede salir lava.", "El volcán lanzó ceniza.",
            "volcano", "A mountain that can throw out hot lava.", "The volcano threw out ash.",
        ),
        word(
            "polea", "Rueda con una cuerda que sirve para levantar peso.", "Subieron el piano con una polea.",
            "pulley", "A wheel with a rope used for lifting heavy things.", "They lifted the piano with a pulley.",
        ),
        word(
            "eludir", "Evitar con habilidad algo molesto.", "Trató de eludir la pregunta.",
            "evade", "To avoid something in a clever way.", "He tried to evade the question.",
        ),
        // Semana 31
        word(
            "niño", "Persona de sexo masculino que todavía es pequeña.", "El niño juega con su perro.",
            "boy", "A young male person.", "The boy plays with his dog.",
        ),
        word(
            "jirafa", "Animal africano de cuello muy largo.", "La jirafa come hojas altas.",
            "giraffe", "An African animal with a very long neck.", "The giraffe eats high leaves.",
        ),
        word(
            "pulsera", "Adorno que se lleva en la muñeca.", "Me regaló una pulsera tejida.",
            "bracelet", "A piece of jewelry worn around the wrist.", "He gave me a woven bracelet.",
        ),
        word(
            "guitarra", "Instrumento musical de seis cuerdas.", "Aprendí a tocar la guitarra.",
            "guitar", "A musical instrument with six strings.", "I learned to play the guitar.",
        ),
        word(
            "hierro", "Metal fuerte con el que se hace el acero.", "La reja es de hierro.",
            "iron", "A strong metal used to make steel.", "The gate is made of iron.",
        ),
        word(
            "estribo", "Pieza donde el jinete apoya el pie.", "Puso el pie en el estribo.",
            "stirrup", "The metal ring that supports a rider's foot.", "He put his foot in the stirrup.",
        ),
        word(
            "frágil", "Que se rompe con facilidad.", "El jarrón es muy frágil.",
            "brittle", "Hard but easily broken.", "Old bones become brittle.",
        ),
        // Semana 32
        word(
            "mono", "Animal de cola larga que trepa a los árboles.", "El mono come un plátano.",
            "monkey", "An animal with a long tail that climbs trees.", "The monkey is eating a banana.",
        ),
        word(
            "lobo", "Animal salvaje parecido al perro que caza en manada.", "El lobo aulló toda la noche.",
            "wolf", "A wild animal like a large dog that hunts in packs.", "The wolf howled all night.",
        ),
        word(
            "invierno", "Estación más fría del año.", "El invierno fue largo.",
            "winter", "The coldest season of the year.", "It was a long winter.",
        ),
        word(
            "teatro", "Lugar donde los actores representan obras.", "Fuimos al teatro anoche.",
            "theater", "A building where actors perform plays.", "We went to the theater last night.",
        ),
        word(
            "cubeta", "Recipiente con asa para cargar agua.", "Llena la cubeta de agua.",
            "bucket", "An open container with a handle used to carry water.", "Fill the bucket with water.",
        ),
        word(
            "colmillo", "Diente largo y puntiagudo.", "El lobo mostró un colmillo.",
            "fang", "A long sharp tooth.", "The snake has a broken fang.",
        ),
        word(
            "acatar", "Obedecer una orden o norma.", "Debes acatar las reglas.",
            "comply", "To obey an order or rule.", "You must comply with the rules.",
        ),
        // Semana 33
        word(
            "amigo", "Persona a la que se tiene cariño y confianza.", "Mi mejor amigo vive cerca.",
            "friend", "A person you like and enjoy spending time with.", "My best friend lives nearby.",
        ),
        word(
            "hoja", "Parte plana y verde que crece en las ramas.", "Una hoja cayó del árbol.",
            "leaf", "A flat green part that grows on a branch.", "A leaf fell from the tree.",
        ),
        word(
            "caro", "Que cuesta mucho dinero.", "El hotel es muy caro.",
            "expensive", "Costing a lot of money.", "The hotel is very expensive.",
        ),
        word(
            "lleno", "Que ya no tiene espacio.", "El autobús va lleno.",
            "full", "With no space left inside.", "The bus is full.",
        ),
        word(
            "esquina", "Punto donde se cruzan dos calles.", "Te espero en la esquina.",
            "corner", "The point where two streets meet.", "I will wait for you at the corner.",
        ),
        word(
            "medusa", "Animal marino transparente que puede picar.", "Me picó una medusa en la playa.",
            "jellyfish", "A soft transparent sea animal that can sting.", "A jellyfish stung me at the beach.",
        ),
        word(
            "acechar", "Vigilar a escondidas para atacar.", "El puma suele acechar a su presa.",
            "lurk", "To wait hidden, ready to attack.", "Crocodiles lurk under the water.",
        ),
        // Semana 34
        word(
            "plátano", "Fruta larga y amarilla que se pela con la mano.", "El plátano está maduro.",
            "banana", "A long yellow fruit that you peel.", "The banana is ripe.",
        ),
        word(
            "tío", "Hermano del padre o de la madre.", "Mi tío vive en Puebla.",
            "uncle", "The brother of your mother or father.", "My uncle lives in Puebla.",
        ),
        word(
            "dibujo", "Imagen hecha con lápiz o colores.", "Pegó su dibujo en la pared.",
            "drawing", "A picture made with a pencil or pen.", "He stuck his drawing on the wall.",
        ),
        word(
            "sobre", "Cubierta de papel en la que se mete una carta.", "Escribe la dirección en el sobre.",
            "envelope", "A paper cover in which a letter is sent.", "Write the address on the envelope.",
        ),
        word(
            "estadio", "Lugar grande donde se juegan partidos ante el público.", "El estadio estaba lleno.",
            "stadium", "A large place where sports events are watched.", "The stadium was full.",
        ),
        word(
            "arroyo", "Corriente de agua pequeña.", "Los niños cruzaron el arroyo descalzos.",
            "creek", "A small stream of water.", "The children crossed the creek barefoot.",
        ),
        word(
            "abismo", "Profundidad muy grande y peligrosa.", "Se asomó al borde del abismo.",
            "abyss", "A hole so deep that it seems to have no bottom.", "He stood at the edge of the abyss.",
        ),
        // Semana 35
        word(
            "madre", "Mujer que tiene uno o más hijos.", "Su madre trabaja en un banco.",
            "mother", "A woman who has a child.", "His mother works in a bank.",
        ),
        word(
            "autobús", "Vehículo grande que lleva a muchos pasajeros.", "El autobús llegó tarde.",
            "bus", "A large vehicle that carries many passengers.", "The bus arrived late.",
        ),
        word(
            "cuaderno", "Conjunto de hojas unidas en el que se escribe.", "Olvidé mi cuaderno en casa.",
            "notebook", "A book of empty pages for writing in.", "I left my notebook at home.",
        ),
        word(
            "dinero", "Billetes y monedas que se usan para pagar.", "No tengo dinero en efectivo.",
            "money", "Coins and notes used to buy things.", "I have no money with me.",
        ),
        word(
            "pasillo", "Espacio largo y estrecho que comunica habitaciones.", "El baño está al final del pasillo.",
            "hallway", "A long narrow passage that leads to rooms.", "The bathroom is at the end of the hallway.",
        ),
        word(
            "ocaso", "Momento en que el sol se pone.", "El ocaso tiñó el mar de rojo.",
            "dusk", "The time just before night when it is almost dark.", "The street lights come on at dusk.",
        ),
        word(
            "añoranza", "Tristeza por algo o alguien que está lejos.", "Sentía añoranza de su pueblo.",
            "longing", "A strong wish for something far away or lost.", "He felt a deep longing for home.",
        ),
        // Semana 36
        word(
            "hijo", "Persona de sexo masculino respecto de sus padres.", "Su hijo tiene cinco años.",
            "son", "A male child in relation to his parents.", "Their son is five years old.",
        ),
        word(
            "semilla", "Parte del fruto de la que nace una planta.", "Planté una semilla de girasol.",
            "seed", "A small object from which a new plant grows.", "I planted a sunflower seed.",
        ),
        word(
            "bandera", "Tela con colores que representa a un país.", "La bandera ondea en la plaza.",
            "flag", "A piece of cloth with colors that represents a country.", "The flag is flying in the square.",
        ),
        word(
            "piso", "Superficie sobre la que se camina en una casa.", "El piso está mojado.",
            "floor", "The surface you walk on inside a room.", "The floor is wet.",
        ),
        word(
            "primavera", "Estación en la que nacen las flores.", "En primavera florecen las jacarandas.",
            "spring", "The season when flowers begin to grow.", "The trees bloom in spring.",
        ),
        word(
            "cangrejo", "Animal marino con pinzas que camina de lado.", "El cangrejo se escondió en la arena.",
            "crab", "A sea animal with claws that walks sideways.", "The crab hid in the sand.",
        ),
        word(
            "júbilo", "Felicidad muy viva que se expresa abiertamente.", "La multitud gritó de júbilo.",
            "glee", "Great delight, often shown openly.", "The children shouted with glee.",
        ),
        // Semana 37
        word(
            "pierna", "Parte del cuerpo que va de la cadera al tobillo.", "Se rompió la pierna jugando.",
            "leg", "The part of the body between the hip and the ankle.", "He broke his leg while playing.",
        ),
        word(
            "piedra", "Pedazo duro de roca.", "Lanzó una piedra al agua.",
            "stone", "A small hard piece of rock.", "He threw a stone into the water.",
        ),
        word(
            "canción", "Música con letra para cantar.", "Esta canción me pone feliz.",
            "song", "A piece of music with words.", "This song makes me happy.",
        ),
        word(
            "carrera", "Competencia para ver quién llega primero.", "La carrera es de cinco kilómetros.",
            "race", "A competition to see who is fastest.", "The race is five kilometers long.",
        ),
        word(
            "regla", "Objeto recto que sirve para medir y trazar líneas.", "Traza la línea con una regla.",
            "ruler", "A straight object used for measuring and drawing lines.", "Draw the line with a ruler.",
        ),
        word(
            "hoguera", "Fuego grande que se hace al aire libre.", "Cantamos alrededor de la hoguera.",
            "bonfire", "A large fire made outdoors.", "We sang around the bonfire.",
        ),
        word(
            "saquear", "Robar todo lo que hay en un lugar.", "Los piratas querían saquear el puerto.",
            "plunder", "To steal goods by force, especially in war.", "The pirates came to plunder the port.",
        ),
        // Semana 38
        word(
            "hermana", "Hija de los mismos padres que otra persona.", "Mi hermana estudia medicina.",
            "sister", "A girl or woman with the same parents as you.", "My sister studies medicine.",
        ),
        word(
            "sombrero", "Prenda que cubre la cabeza y protege del sol.", "Lleva un sombrero de paja.",
            "hat", "Something worn on the head, often with a brim.", "He is wearing a straw hat.",
        ),
        word(
            "periódico", "Publicación diaria con noticias.", "Mi abuelo lee el periódico.",
            "newspaper", "A set of printed pages with news, sold every day.", "My grandfather reads the newspaper.",
        ),
        word(
            "edificio", "Construcción de varios niveles.", "El edificio tiene diez pisos.",
            "building", "A structure with walls and a roof.", "The building has ten floors.",
        ),
        word(
            "piel", "Capa que cubre el cuerpo.", "El sol me quemó la piel.",
            "skin", "The outer layer that covers the body.", "The sun burned my skin.",
        ),
        word(
            "brasa", "Trozo de carbón encendido y sin llama.", "Una brasa saltó de la parrilla.",
            "ember", "A small piece of glowing coal without a flame.", "An ember jumped out of the grill.",
        ),
        word(
            "ocioso", "Que no está haciendo nada.", "Pasó la tarde ocioso en casa.",
            "idle", "Not working or doing anything.", "The machines stood idle all week.",
        ),
        // Semana 39
        word(
            "hermano", "Hijo de los mismos padres que otra persona.", "Mi hermano es más alto que yo.",
            "brother", "A boy or man with the same parents as you.", "My brother is taller than me.",
        ),
        word(
            "tomate", "Fruto rojo que se usa en salsas y ensaladas.", "Agrega un tomate a la ensalada.",
            "tomato", "A soft red fruit used in salads and sauces.", "Add a tomato to the salad.",
        ),
        word(
            "moneda", "Pieza redonda de metal con la que se paga.", "Encontré una moneda en el suelo.",
            "coin", "A round piece of metal used to pay for things.", "I found a coin on the ground.",
        ),
        word(
            "abrazo", "Gesto de rodear a alguien con los brazos.", "Me dio un abrazo muy fuerte.",
            "hug", "The act of holding someone in your arms.", "He gave me a big hug.",
        ),
        word(
            "pescador", "Persona que vive de sacar peces del agua.", "El pescador reparó su red.",
            "fisherman", "A man who catches fish for a living.", "The fisherman repaired his net.",
        ),
        word(
            "bisagra", "Pieza que permite abrir y cerrar una puerta.", "La bisagra rechina mucho.",
            "hinge", "The metal part on which a door swings.", "The hinge squeaks a lot.",
        ),
        word(
            "turbio", "Que no es claro ni transparente.", "El río bajaba turbio después de la lluvia.",
            "murky", "Dark and difficult to see through.", "We could not see the bottom of the murky pond.",
        ),
        // Semana 40
        word(
            "pastel", "Postre dulce que se come en los cumpleaños.", "El pastel es de chocolate.",
            "cake", "A sweet baked food often eaten at birthdays.", "It is a chocolate cake.",
        ),
        word(
            "mosca", "Insecto pequeño con dos alas que molesta en la comida.", "Hay una mosca en la cocina.",
            "fly", "A small insect with two wings, often seen near food.", "There is a fly in the kitchen.",
        ),
        word(
            "mapa", "Dibujo que muestra países, ciudades o caminos.", "Busca la calle en el mapa.",
            "map", "A drawing that shows where places are.", "Find the street on the map.",
        ),
        word(
            "bota", "Calzado que cubre el pie y parte de la pierna.", "Se le rompió una bota.",
            "boot", "A strong shoe that covers the foot and part of the leg.", "His left boot has a hole in it.",
        ),
        word(
            "cerebro", "Órgano con el que se piensa.", "El cerebro controla el cuerpo.",
            "brain", "The organ used for thinking.", "The brain controls the body.",
        ),
        word(
            "pergamino", "Piel de animal preparada para escribir en ella.", "El mapa estaba dibujado en pergamino.",
            "parchment", "Animal skin prepared for writing on.", "The map was drawn on parchment.",
        ),
        word(
            "altruista", "Que ayuda a los demás sin esperar nada.", "Donarlo fue un acto altruista.",
            "selfless", "Caring more about others than about yourself.", "Donating it was a selfless act.",
        ),
        // Semana 41
        word(
            "sopa", "Comida líquida y caliente que se toma con cuchara.", "La sopa está muy caliente.",
            "soup", "A hot liquid food eaten with a spoon.", "The soup is very hot.",
        ),
        word(
            "tía", "Hermana del padre o de la madre.", "Mi tía nos visita los domingos.",
            "aunt", "The sister of your mother or father.", "My aunt visits us on Sundays.",
        ),
        word(
            "rápido", "Que se mueve a gran velocidad.", "Es el corredor más rápido.",
            "fast", "Moving at high speed.", "He is a fast runner.",
        ),
        word(
            "tambor", "Instrumento que se toca golpeándolo.", "El tambor marca el ritmo.",
            "drum", "A musical instrument that you hit.", "The drum keeps the beat.",
        ),
        word(
            "vendedor", "Persona que ofrece productos a cambio de dinero.", "El vendedor bajó el precio.",
            "seller", "A person who offers goods for money.", "The seller lowered the price.",
        ),
        word(
            "lanza", "Arma con un palo largo y punta afilada.", "El guardia sostenía una lanza.",
            "spear", "A weapon with a long pole and a sharp point.", "The guard was holding a spear.",
        ),
        word(
            "ilegible", "Que no se puede leer.", "Su firma es ilegible.",
            "illegible", "Impossible to read.", "His signature is illegible.",
        ),
        // Semana 42
        word(
            "hija", "Persona de sexo femenino respecto de sus padres.", "Mi hija canta en el coro.",
            "daughter", "A female child in relation to her parents.", "My daughter sings in the choir.",
        ),
        word(
            "fresa", "Fruta roja y dulce con semillas por fuera.", "La fresa está muy dulce.",
            "strawberry", "A sweet red fruit with tiny seeds on the outside.", "The strawberry is very sweet.",
        ),
        word(
            "lento", "Que tarda mucho en moverse o hacer algo.", "El tráfico está muy lento.",
            "slow", "Taking a long time to move or do something.", "The traffic is very slow.",
        ),
        word(
            "mojado", "Cubierto de agua.", "Tengo el pelo mojado.",
            "wet", "Covered with water.", "My hair is wet.",
        ),
        word(
            "sierra", "Herramienta con dientes que sirve para cortar madera.", "Cortó la rama con una sierra.",
            "saw", "A tool with sharp teeth used for cutting wood.", "He cut the branch with a saw.",
        ),
        word(
            "alce", "Ciervo muy grande de cuernos anchos.", "Un alce cruzó la carretera.",
            "moose", "A very large deer with wide flat horns.", "A moose crossed the highway.",
        ),
        word(
            "vasto", "Que es muy extenso.", "Cruzaron el vasto desierto.",
            "vast", "Extremely large.", "They crossed the vast desert.",
        ),
        // Semana 43
        word(
            "coche", "Vehículo de cuatro ruedas para pocas personas.", "El coche está en la calle.",
            "car", "A vehicle with four wheels for a few people.", "The car is on the street.",
        ),
        word(
            "pera", "Fruta dulce, más ancha por abajo que por arriba.", "Corté una pera en cuatro.",
            "pear", "A sweet fruit that is wider at the bottom than at the top.", "I cut a pear into four pieces.",
        ),
        word(
            "respuesta", "Lo que se dice cuando alguien quiere saber algo.", "Nadie supo la respuesta.",
            "answer", "What you say when someone asks you something.", "Nobody knew the answer.",
        ),
        word(
            "oro", "Metal amarillo muy valioso.", "La medalla es de oro.",
            "gold", "A valuable yellow metal.", "The medal is made of gold.",
        ),
        word(
            "pizarra", "Superficie del salón en la que se escribe con gis.", "Escribió la fecha en la pizarra.",
            "blackboard", "A dark surface in a classroom that you write on with chalk.", "She wrote the date on the blackboard.",
        ),
        word(
            "cincel", "Herramienta con filo para labrar piedra o metal.", "El escultor afiló su cincel.",
            "chisel", "A tool with a sharp end used for shaping stone or wood.", "The sculptor sharpened his chisel.",
        ),
        word(
            "mitigar", "Hacer que algo sea menos grave.", "El hielo ayuda a mitigar el dolor.",
            "mitigate", "To make something less serious.", "Trees help to mitigate the effects of heat.",
        ),
        // Semana 44
        word(
            "avión", "Vehículo con alas que vuela.", "El avión aterrizó a tiempo.",
            "airplane", "A vehicle with wings that flies.", "The airplane landed on time.",
        ),
        word(
            "lámpara", "Aparato que da luz en una habitación.", "Enciende la lámpara para leer.",
            "lamp", "A device that gives light in a room.", "Turn on the lamp to read.",
        ),
        word(
            "maestro", "Persona que da clases.", "El maestro explicó el tema.",
            "teacher", "A person whose job is to help others learn.", "The teacher explained the topic.",
        ),
        word(
            "mundo", "El planeta en que vivimos y todos sus habitantes.", "Quiere viajar por el mundo.",
            "world", "The planet we live on and all its people.", "She wants to travel around the world.",
        ),
        word(
            "pala", "Herramienta que sirve para mover tierra.", "Usa la pala para hacer el hoyo.",
            "shovel", "A tool used for digging and moving earth.", "Use the shovel to dig the hole.",
        ),
        word(
            "sastre", "Persona que hace trajes a la medida.", "El sastre ajustó el saco.",
            "tailor", "A person who makes suits for customers.", "The tailor adjusted the jacket.",
        ),
        word(
            "disuadir", "Convencer a alguien de no hacer algo.", "Logró disuadir a su amigo.",
            "dissuade", "To persuade someone not to do something.", "I tried to dissuade him from leaving.",
        ),
        // Semana 45
        word(
            "rey", "Hombre que gobierna un reino.", "El rey vive en un palacio.",
            "king", "A man who rules a country because of his royal family.", "The king lives in a palace.",
        ),
        word(
            "pasto", "Hierba corta que cubre el suelo.", "No pises el pasto.",
            "grass", "Short green plants that cover the ground.", "Do not step on the grass.",
        ),
        word(
            "mesero", "Persona que atiende las mesas en un restaurante.", "El mesero trajo la cuenta.",
            "waiter", "A man who serves food in a restaurant.", "The waiter brought the bill.",
        ),
        word(
            "cliente", "Persona que compra en una tienda.", "El cliente pidió su cambio.",
            "customer", "A person who buys something from a shop.", "The customer asked for his change.",
        ),
        word(
            "siglo", "Periodo de cien años.", "El puente tiene más de un siglo.",
            "century", "A period of one hundred years.", "The bridge is over a century old.",
        ),
        word(
            "ceniza", "Polvo gris que queda después de quemar algo.", "La ceniza cubrió los techos.",
            "ash", "The grey powder left after something burns.", "The ash covered the roofs.",
        ),
        word(
            "tacaño", "Que no quiere gastar ni compartir.", "Es tan tacaño que nunca invita.",
            "stingy", "Unwilling to spend or share money.", "He is too stingy to leave a tip.",
        ),
        // Semana 46
        word(
            "pollo", "Ave de granja muy común cuya carne se come.", "El pollo está en el horno.",
            "chicken", "A common farm bird kept for its eggs and meat.", "The chicken is in the oven.",
        ),
        word(
            "galleta", "Dulce pequeño, plano y crujiente.", "Me comí una galleta con leche.",
            "cookie", "A small, flat, sweet baked food.", "I ate a cookie with milk.",
        ),
        word(
            "borrador", "Objeto que quita lo escrito con lápiz.", "Préstame tu borrador.",
            "eraser", "A small object used to remove pencil marks.", "Can I borrow your eraser?",
        ),
        word(
            "sonrisa", "Gesto de alegría que se hace con los labios.", "Me saludó con una sonrisa.",
            "smile", "A happy expression made with the lips.", "She greeted me with a smile.",
        ),
        word(
            "deuda", "Dinero que se tiene que devolver.", "Por fin pagó su deuda.",
            "debt", "Money that you owe to someone.", "He finally paid his debt.",
        ),
        word(
            "tregua", "Acuerdo para dejar de pelear por un tiempo.", "Ambos países firmaron una tregua.",
            "truce", "An agreement to stop fighting for a time.", "Both countries signed a truce.",
        ),
        word(
            "derrochar", "Gastar sin ningún cuidado.", "No debes derrochar tu dinero.",
            "squander", "To waste money or time foolishly.", "Do not squander your savings.",
        ),
        // Semana 47
        word(
            "cerdo", "Animal de granja de cuerpo grueso y cola enroscada.", "El cerdo se revuelca en el lodo.",
            "pig", "A farm animal with a fat body and a curly tail.", "The pig rolls in the mud.",
        ),
        word(
            "reloj", "Aparato que muestra la hora.", "El reloj de la pared se paró.",
            "clock", "An object that shows the time.", "The clock on the wall stopped.",
        ),
        word(
            "ejemplo", "Caso que sirve para explicar algo.", "Dame un ejemplo sencillo.",
            "example", "Something that helps to explain an idea.", "Give me a simple example.",
        ),
        word(
            "museo", "Lugar donde se exhiben obras de arte u objetos históricos.", "El museo es gratis los domingos.",
            "museum", "A building where works of art or old objects are shown.", "The museum is free on Sundays.",
        ),
        word(
            "cadena", "Serie de aros de metal unidos entre sí.", "La cadena de la bicicleta se rompió.",
            "chain", "A line of metal rings joined together.", "The bicycle chain broke.",
        ),
        word(
            "granizo", "Bolitas de hielo que caen de las nubes.", "El granizo rompió el parabrisas.",
            "hail", "Small balls of ice that fall like rain.", "The hail broke the windshield.",
        ),
        word(
            "tenaz", "Que no abandona lo que se propone.", "Es tenaz y nunca se rinde.",
            "tenacious", "Never giving up a goal.", "She is tenacious and never gives up.",
        ),
        // Semana 48
        word(
            "padre", "Hombre que tiene uno o más hijos.", "Mi padre cocina muy bien.",
            "father", "A man who has a child.", "My father cooks very well.",
        ),
        word(
            "barco", "Vehículo grande que viaja por el mar.", "El barco salió del puerto.",
            "ship", "A large vehicle that travels on the sea.", "The ship left the port.",
        ),
        word(
            "equipo", "Grupo de personas que compiten o trabajan juntas.", "Nuestro equipo ganó el partido.",
            "team", "A group of people who play or work together.", "Our team won the match.",
        ),
        word(
            "campana", "Objeto de metal que suena al golpearlo.", "La campana sonó tres veces.",
            "bell", "A hollow metal object that makes a sound when hit.", "The bell rang three times.",
        ),
        word(
            "ladrillo", "Bloque de barro cocido para construir muros.", "La casa es de ladrillo.",
            "brick", "A block of baked clay used for building.", "The house is made of brick.",
        ),
        word(
            "grillo", "Insecto que canta por las noches.", "Un grillo no me dejó dormir.",
            "cricket", "A jumping insect that sings at night.", "A cricket kept me awake.",
        ),
        word(
            "anhelar", "Desear algo con mucha fuerza.", "Es normal anhelar la paz.",
            "yearn", "To want something very much.", "Many people yearn for peace.",
        ),
        // Semana 49
        word(
            "café", "Bebida oscura y caliente que muchos toman por la mañana.", "Tomo café sin azúcar.",
            "coffee", "A hot dark drink that many people have in the morning.", "I drink coffee without sugar.",
        ),
        word(
            "iglesia", "Edificio donde los cristianos se reúnen a rezar.", "La iglesia tiene dos torres.",
            "church", "A building where Christians go to pray.", "The church has two towers.",
        ),
        word(
            "cansado", "Que necesita dormir o descansar.", "Llegué muy cansado del trabajo.",
            "tired", "Needing to rest or sleep.", "I came home from work very tired.",
        ),
        word(
            "cerca", "Barrera que rodea un terreno.", "El perro saltó la cerca.",
            "fence", "A barrier around a piece of land.", "The dog jumped over the fence.",
        ),
        word(
            "candado", "Cerradura portátil que asegura puertas o cadenas.", "Puso un candado en la reja.",
            "padlock", "A small lock that can be attached to a gate or chain.", "He put a padlock on the gate.",
        ),
        word(
            "cumbre", "Parte más alta de una montaña.", "Llegaron a la cumbre al amanecer.",
            "summit", "The highest point of a mountain.", "They reached the summit at sunrise.",
        ),
        word(
            "huraño", "Que evita el trato con la gente.", "El gato es huraño con las visitas.",
            "aloof", "Not friendly and keeping a distance.", "The cat is aloof with visitors.",
        ),
        // Semana 50
        word(
            "boca", "Parte de la cara que se usa para comer y hablar.", "Abre la boca, por favor.",
            "mouth", "The part of the face used for eating and speaking.", "Open your mouth, please.",
        ),
        word(
            "vestido", "Prenda de una sola pieza que cubre el cuerpo y parte de las piernas.", "Compró un vestido azul.",
            "dress", "A piece of clothing that covers the body and part of the legs.", "She bought a blue dress.",
        ),
        word(
            "fiesta", "Reunión de personas para celebrar y divertirse.", "La fiesta terminó a medianoche.",
            "party", "An event where people meet to celebrate and have fun.", "The party ended at midnight.",
        ),
        word(
            "boda", "Ceremonia en la que dos personas se casan.", "La boda será en junio.",
            "wedding", "A ceremony in which two people get married.", "The wedding will be in June.",
        ),
        word(
            "honesto", "Que dice la verdad y no hace trampa.", "Fue honesto y devolvió la cartera.",
            "honest", "Always telling the truth and never cheating.", "He was honest and returned the wallet.",
        ),
        word(
            "yunque", "Bloque de hierro sobre el que se trabajan los metales.", "Golpeó el metal sobre el yunque.",
            "anvil", "A heavy iron block on which metal is shaped.", "He hammered the metal on the anvil.",
        ),
        word(
            "astucia", "Habilidad para engañar o evitar engaños.", "El zorro escapó con astucia.",
            "cunning", "Skill at tricking people.", "The fox escaped by pure cunning.",
        ),
        // Semana 51
        word(
            "brazo", "Parte del cuerpo que va del hombro a la mano.", "Levanta el brazo izquierdo.",
            "arm", "The part of the body between the shoulder and the hand.", "Raise your left arm.",
        ),
        word(
            "abeja", "Insecto que produce miel.", "Una abeja voló hacia la flor.",
            "bee", "An insect that makes honey.", "A bee flew toward the flower.",
        ),
        word(
            "pregunta", "Lo que se dice para pedir información.", "Tengo una pregunta para ti.",
            "question", "A sentence that asks for information.", "I have a question for you.",
        ),
        word(
            "noche", "Tiempo en que no hay luz del sol.", "Trabaja de noche.",
            "night", "The time when it is dark outside.", "He works at night.",
        ),
        word(
            "sótano", "Parte de una casa que está bajo el nivel de la calle.", "Guardan el vino en el sótano.",
            "basement", "The part of a house that is below ground level.", "They keep the wine in the basement.",
        ),
        word(
            "hollín", "Polvo negro que deja el humo.", "La chimenea está llena de hollín.",
            "soot", "The black powder left by smoke.", "The chimney is full of soot.",
        ),
        word(
            "hurgar", "Buscar algo revolviendo las cosas.", "Empezó a hurgar en el cajón.",
            "rummage", "To search by moving things around untidily.", "She began to rummage through the drawer.",
        ),
        // Semana 52
        word(
            "oso", "Animal grande y peludo que duerme durante el invierno.", "El oso busca miel.",
            "bear", "A large furry animal that sleeps through the winter.", "The bear is looking for honey.",
        ),
        word(
            "médico", "Persona que cura a los enfermos.", "El médico me dio una receta.",
            "doctor", "A person whose job is to treat sick people.", "The doctor gave me a prescription.",
        ),
        word(
            "granja", "Lugar donde se crían animales y se cultiva.", "Hay vacas en la granja.",
            "farm", "A place where animals are raised and crops are grown.", "There are cows on the farm.",
        ),
        word(
            "clima", "Condiciones de temperatura y lluvia de un lugar.", "El clima cambió de repente.",
            "weather", "The temperature, rain and wind at a certain time.", "The weather changed suddenly.",
        ),
        word(
            "cobre", "Metal rojizo que se usa en cables eléctricos.", "El cable es de cobre.",
            "copper", "A reddish metal used in electric wires.", "The wire is made of copper.",
        ),
        word(
            "herrero", "Persona que trabaja el hierro.", "El herrero forjó una reja.",
            "blacksmith", "A person who shapes iron by hand.", "The blacksmith made a gate.",
        ),
        word(
            "arduo", "Que exige mucho esfuerzo.", "Fue un arduo camino a la cima.",
            "arduous", "Requiring a great deal of effort.", "It was an arduous climb to the top.",
        ),
        // Semana 53
        word(
            "dedo", "Cada una de las cinco partes en que termina la mano.", "Me corté un dedo.",
            "finger", "One of the long thin parts at the end of the hand.", "I cut my finger.",
        ),
        word(
            "pueblo", "Lugar habitado más pequeño que una ciudad.", "En el pueblo todos se conocen.",
            "town", "A place with houses and shops, smaller than a city.", "Everyone knows each other in this town.",
        ),
        word(
            "plata", "Metal gris y brillante que se usa en joyas.", "Compré unos aretes de plata.",
            "silver", "A shiny grey metal used to make jewelry.", "I bought some silver earrings.",
        ),
        word(
            "idioma", "Sistema de palabras que usa un país para comunicarse.", "Aprender un idioma toma tiempo.",
            "language", "The system of words used by the people of a country.", "Learning a language takes time.",
        ),
        word(
            "casco", "Protección dura para la cabeza.", "Usa casco al andar en moto.",
            "helmet", "A hard hat that protects the head.", "Wear a helmet on your motorcycle.",
        ),
        word(
            "alfarero", "Persona que hace vasijas de barro.", "El alfarero moldeó una jarra.",
            "potter", "A person who makes objects out of clay.", "The potter shaped a jug.",
        ),
        word(
            "envidia", "Malestar por lo que otros tienen.", "Siente envidia de su hermano.",
            "envy", "The unhappy wish to have what others have.", "She looked at his car with envy.",
        ),
    )

    val entries: List<VocabularyEntry> = words.mapIndexed { index, word ->
        val cefr = weekLevels[index % weekLevels.size]
        VocabularyEntry(
            id = "daily-" + (index + 1).toString().padStart(3, '0'),
            spanish = word.spanish,
            english = word.english,
            level = cefr.level,
            cefr = cefr,
        )
    }
}
