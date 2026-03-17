package br.com.fiap.recipes.model

import android.os.Build
import androidx.annotation.DrawableRes
import androidx.annotation.RequiresApi
import java.time.LocalDate

data class Recipe @RequiresApi(Build.VERSION_CODES.O) constructor(
    val id: Int = 0,
    val name: String = "",
    val category: Category,
    val user: User,
    val difficultLevel: DifficultLevel,
    val description: String = "",
    val cookingTime: Int = 0,
    val createdAt: LocalDate = LocalDate.now(),
    @DrawableRes val image: Int

)
