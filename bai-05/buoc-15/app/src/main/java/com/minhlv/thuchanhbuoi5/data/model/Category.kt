package com.minhlv.thuchanhbuoi5.data.model

data class Category(
    val id: Int,
    val name: String,
    val logo: String       // tên file trong assets/images/logos
)

// Dữ liệu mẫu viết thẳng trong code
val sampleCategories = listOf(
    Category(1, "Nike", "nike.png"),
    Category(2, "Adidas", "adidas.png"),
    Category(3, "Puma", "puma.png"),
    Category(4, "New Balance", "newbalance.png"),
    Category(5, "Reebok", "reebok.png"),
    Category(6, "Under Armour", "underarmour.png"),
    Category(7, "The North Face", "thenorthface.png"),
    Category(8, "Jordan", "jordan.png"),
    Category(9, "Fila", "fila.png"),
    Category(10, "Uniqlo", "uniqlo.png"),
    Category(11, "Zara", "zara.png"),
    Category(12, "H&M", "handm.png")
)
