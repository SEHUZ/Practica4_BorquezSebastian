package sebastian.borquez.practica4_borquezsebastian.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sebastian.borquez.practica4_borquezsebastian.R
import sebastian.borquez.practica4_borquezsebastian.model.Film

@Composable
fun FilmCard(film: Film, onFilmClick: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 12.dp)
            .clickable { onFilmClick(film.id) },
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(all = 12.dp)
        ) {
            Image(
                painter = painterResource(id = film.imageRes),
                contentDescription = "logo${film.id}",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .size(size = 90.dp)
            )
            Spacer(modifier = Modifier.width(width = 12.dp))
            Column() {
                Text(
                    text = film.title,
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(height = 16.dp))
                Text(text = film.description)
            }
        }
    }
}

@Preview (showBackground = true)
@Composable
fun FilmCardPreview(){
    FilmCard(Film(id = 5, title = "Scarface", description = "En el Miami de 1980, un decidido inmigrante cubano se hace con un cártel de la droga y sucumbe a la codicia.", imageRes = R.drawable.scarface), {})
}