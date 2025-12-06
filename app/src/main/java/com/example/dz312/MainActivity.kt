package com.example.dz312

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dz312.ui.theme.Dz312Theme

// --- ЗАДАНИЕ 1: Определить data class ---
// это называется Card, но так как у нас есть UI элемент Card,
// назовем его ListCard,
data class ListCard(
    @DrawableRes val imageResource: Int,
    val title: String,
    val content: String // "описание"
)

// --- ЗАДАНИЕ 1: Создать коллекцию объектов ---
val cardList = listOf(
    ListCard(R.drawable.fox, "Title 1", "Content description 1"),
    ListCard(R.drawable.frog, "Title 2", "Content description 2"),
    ListCard(R.drawable.smile, "Title 3", "Content description 3"),
    ListCard(R.drawable.chill, "Title 4", "Content description 4"),
    ListCard(R.drawable.pum, "Title 5", "Content description 5"),
    ListCard(R.drawable.black, "Title 6", "Content description 6"),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Dz312Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Вызываем нашу функцию отображения списка
                    ListSample(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// --- ЗАДАНИЕ 1: Реализовать LazyColumn ---
@Composable
fun ListSample(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(items = cardList) { item ->
            // --- ЗАДАНИЕ 1: Элемент списка представлен компонентом Card ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                // --- ЗАДАНИЕ 1: Содержащим Image и два Text, расположенные в Row ---
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = item.imageResource),
                        contentDescription = item.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(64.dp) // Задали размер картинки
                            .padding(end = 16.dp)
                    )

                    // Чтобы тексты были друг под другом (заголовок и описание),
                    // внутри Row мы используем Column для текста.
                    Column {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = item.content,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListSamplePreview() {
    Dz312Theme {
        ListSample()
    }
}