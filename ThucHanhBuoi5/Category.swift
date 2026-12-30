import Foundation

struct Category: Identifiable {
    let id: Int
    let name: String
    let logo: String    // tên file hình
}

// Dữ liệu mẫu viết thẳng trong code
let sampleCategories = [
    Category(id: 1, name: "Nike", logo: "nike.png"),
    Category(id: 2, name: "Adidas", logo: "adidas.png"),
    Category(id: 3, name: "Puma", logo: "puma.png"),
    Category(id: 4, name: "New Balance", logo: "newbalance.png"),
    Category(id: 5, name: "Reebok", logo: "reebok.png"),
    Category(id: 6, name: "Under Armour", logo: "underarmour.png"),
    Category(id: 7, name: "The North Face", logo: "thenorthface.png"),
    Category(id: 8, name: "Jordan", logo: "jordan.png"),
    Category(id: 9, name: "Fila", logo: "fila.png"),
    Category(id: 10, name: "Uniqlo", logo: "uniqlo.png"),
    Category(id: 11, name: "Zara", logo: "zara.png"),
    Category(id: 12, name: "H&M", logo: "handm.png")
]
