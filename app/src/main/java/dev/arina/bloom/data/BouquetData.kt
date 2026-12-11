package dev.arina.bloom.data

import dev.arina.bloom.model.Bouquet

object BouquetData {

    val bouquets = listOf(

        // ==============================
        // 0. БУКЕТИ
        // ==============================

        Bouquet(
            id = 1,
            name = "Класика",
            price = 1290,

            description = "Елегантний букет у ніжних відтінках. " +
                    "Вишукана композиція, яка стане чудовим " +
                    "подарунком для особливого моменту.",

            imageUrl = "https://images.unsplash.com/photo-1561181286-d3fee7d55364?w=800&q=85",

            category = 0,

            gallery = emptyList(),

            isPopular = true
        ),

        Bouquet(
            id = 2,
            name = "Ніжність",
            price = 1050,

            description = "Легка та романтична квіткова композиція. " +
                    "Створена для того, щоб передати турботу, " +
                    "тепло та найщиріші почуття.",

            imageUrl = "https://images.unsplash.com/photo-1526047932273-341f2a7631f9?w=800&q=85",

            category = 0,

            gallery = emptyList(),

            isPopular = true
        ),

        Bouquet(
            id = 3,
            name = "Романтика",
            price = 1590,

            description = "Виразний букет для незабутніх моментів. " +
                    "Ідеальний вибір для побачення, річниці " +
                    "або приємного сюрпризу без приводу.",

            imageUrl = "https://images.unsplash.com/photo-1563241527-3004b7be0ffd?w=800&q=85",

            category = 0,

            gallery = emptyList(),

            isPopular = true
        ),

        Bouquet(
            id = 4,
            name = "Весняний настрій",
            price = 890,

            description = "Свіжа квіткова композиція, наповнена " +
                    "легкістю та природною красою. " +
                    "Додасть яскравих емоцій до будь-якого дня.",

            imageUrl = "https://images.unsplash.com/photo-1490750967868-88aa4486c946?w=800&q=85",

            category = 0,

            gallery = emptyList(),

            isPopular = false
        ),

        Bouquet(
            id = 5,
            name = "Елегантність",
            price = 1890,

            description = "Вишуканий авторський букет із гармонійним " +
                    "поєднанням кольорів та текстур. " +
                    "Для тих, хто цінує красу в деталях.",

            imageUrl = "https://images.unsplash.com/photo-1487530811176-3780de880c2d?w=800&q=85",

            category = 0,

            gallery = emptyList(),

            isPopular = true
        ),


        // ==============================
        // 1. КІМНАТНІ РОСЛИНИ
        // ==============================

        Bouquet(
            id = 6,
            name = "Зелений куточок",
            price = 790,

            description = "Декоративна кімнатна рослина, яка додасть " +
                    "затишку та природної свіжості вашому інтер'єру. " +
                    "Чудовий подарунок для поціновувачів зелені.",

            imageUrl = "https://images.unsplash.com/photo-1485955900006-10f4d324d411?w=800&q=85",

            category = 1,

            gallery = emptyList(),

            isPopular = false
        ),

        Bouquet(
            id = 7,
            name = "Green Mood",
            price = 950,

            description = "Стильна кімнатна рослина для дому або офісу. " +
                    "Гармонійно доповнить сучасний інтер'єр " +
                    "та створить атмосферу спокою.",

            imageUrl = "https://images.unsplash.com/photo-1501004318641-b39e6451bec6?w=800&q=85",

            category = 1,

            gallery = emptyList(),

            isPopular = false
        ),


        // ==============================
        // 2. КВІТКОВІ КОМПОЗИЦІЇ
        // ==============================

        Bouquet(
            id = 8,
            name = "Bloom Signature",
            price = 2190,

            description = "Авторська квіткова композиція від Bloom. " +
                    "Продумане поєднання форм, кольорів і текстур " +
                    "для створення особливої атмосфери.",

            imageUrl = "https://images.unsplash.com/photo-1525310072745-f49212b5ac6d?w=800&q=85",

            category = 2,

            gallery = emptyList(),

            isPopular = true
        ),

        Bouquet(
            id = 9,
            name = "Sweet Moments",
            price = 1750,

            description = "Декоративна квіткова композиція, " +
                    "яка стане красивим акцентом у вашому домі " +
                    "або незабутнім подарунком близькій людині.",

            imageUrl = "https://images.unsplash.com/photo-1520763185298-1b434c919102?w=800&q=85",

            category = 2,

            gallery = emptyList(),

            isPopular = false
        ),


        // ==============================
        // 3. ПОДАРУНКИ
        // ==============================

        Bouquet(
            id = 10,
            name = "Bloom Gift",
            price = 650,

            description = "Особливий подарунок для близької людини. " +
                    "Може стати самостійним сюрпризом " +
                    "або доповненням до квіткового замовлення.",

            imageUrl = "https://images.unsplash.com/photo-1549465220-1a8b9238cd48?w=800&q=85",

            category = 3,

            gallery = emptyList(),

            isPopular = false
        )
    )


    // ==============================
    // Отримання всіх товарів
    // ==============================

    fun getAll(): List<Bouquet> {

        return bouquets
    }


    // ==============================
    // Фільтрація за категорією
    // ==============================

    fun getByCategory(category: Int): List<Bouquet> {

        return bouquets.filter {
            it.category == category
        }
    }


    // ==============================
    // Отримання товару за ID
    // ==============================

    fun getById(id: Int): Bouquet? {

        return bouquets.find {
            it.id == id
        }
    }


    // ==============================
    // Популярні товари
    // ==============================

    fun getPopular(): List<Bouquet> {

        return bouquets.filter {
            it.isPopular
        }
    }
}