package com.example.dz312.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    // small: используется для мелких кнопок, чипов
    small = RoundedCornerShape(8.dp),

    // medium: используется для КАРТОЧЕК (Card)
    // Сделаем углы асимметричными (два острых, два круглых), чтобы было видно изменение
    medium = RoundedCornerShape(
        topStart = 4.dp,
        topEnd = 32.dp,
        bottomStart = 32.dp,
        bottomEnd = 4.dp
    ),

    // large: используется для больших контейнеров, диалогов
    large = RoundedCornerShape(50.dp)
)