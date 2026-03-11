package sebastian.borquez.practica4_borquezsebastian.model

import sebastian.borquez.practica4_borquezsebastian.R

data class Film(
    val id: Int,
    val title: String,
    val description: String,
    val imageRes: Int = 0
)

val sampleFilms = listOf(
    Film(id = 1, title = "Kill Bill: The Whole Bloody Affair", description = "Una mujer debe matar a su ex jefe y amante Bill, quien la traicionó en su ceremonia de boda, le disparó en la cabeza y se llevó a su hija no nacida.", imageRes = R.drawable.wholebloodyaffair),
    Film(id = 2, title = "Seven Samurai", description = "Un pueblo pobre atacado por bandidos recluta a siete samuráis desempleados para que les ayuden a defenderse.", imageRes = R.drawable.sevensamurai),
    Film(id = 3, title = "Star Wars: Una nueva esperanza", description = "Luke Skywalker une sus fuerzas con un caballero jedi, un piloto fanfarrón, un wookiee y dos droides para salvar a la galaxia de la estación espacial del Imperio, a la vez que intenta rescatar a la princesa Leia del malvado Darth Vader.", imageRes = R.drawable.starwars),
    Film(id = 4, title = "Coco", description = "El aspirante a músico Miguel le planta cara a la prohibición generacional de su familia a la música, y se adentra en la Tierra de los Muertos para encontrar a su tátara-tátara-abuelo, un legendario cantante..", imageRes = R.drawable.coco),
    Film(id = 5, title = "Scarface", description = "En el Miami de 1980, un decidido inmigrante cubano se hace con un cártel de la droga y sucumbe a la codicia.", imageRes = R.drawable.scarface),
)