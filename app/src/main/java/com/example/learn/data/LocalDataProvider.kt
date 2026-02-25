package com.example.learn.data

import com.example.learn.R

object LocalDataProvider {

    val defaultCategory = Category(
        id = -1,
        name = "",
        iconResId = R.drawable.ic_coffee
    )

    val allCategories = listOf(
        Category(1, "Кофейни", R.drawable.ic_coffee),
        Category(2, "Парки", R.drawable.ic_park),
        Category(3, "Шоппинг", R.drawable.ic_shopping),
        Category(4, "Музеи", R.drawable.ic_museum)
    )

    val coffeeShops = listOf(
        Place(
            id = 1,
            name = "Sant’Eustachio Il Caffè: Секретная пенка",
            description = "Уютная кофейня с лучшим тёмным обжаренным кофе в городе. Идеальное место для работы или встречи с друзьями. Свежая выпечка каждое утро!",
            imageResId = R.drawable.cafe_a
        ),
        Place(
            id = 2,
            name = "La Casa del Caffè Tazza d’Oro: Золотая чаша",
            description = "Атмосферное место с бесплатным Wi-Fi и мягкими диванами. Специализируются на латте-арте и авторских напитках на основе молока.",
            imageResId = R.drawable.cafe_b
        ),
        Place(
            id = 3,
            name = "Antico Caffè Greco: Музей в чашке",
            description = "Быстрое обслуживание для занятых людей. Крепкий эспрессо и напитки на вынос. Также есть веганские опции молока.",
            imageResId = R.drawable.cafe_c
        )
    )

    val parks = listOf(
        Place(
            id = 4,
            name = "Вилла Боргезе (Villa Borghese)",
            description = "Самый популярный парк в центре. Здесь можно арендовать лодку на озере, покормить черепах или просто дойти до террасы Пинчо (Pincio), откуда открывается лучший вид на площадь Пьяцца-дель-Пополо и купол собора Святого Петра на закате.",
            imageResId = R.drawable.galleria_borghese_facade
        ),
        Place(
            id = 5,
            name = "Вилла Дориа-Памфили (Villa Doria Pamphilj)",
            description = "Огромный парк, который в два раза больше Виллы Боргезе. Это идеальное место для тех, кто хочет сбежать от толп туристов. Здесь много дорожек для бега, фонтанов и тенистых сосновых аллей.",
            imageResId = R.drawable.park_a
        ),
        Place(
            id = 6,
            name = "Апельсиновый сад (Giardino degli Aranci)",
            description = "Маленький, но невероятно уютный и ароматный сад на холме Авентин. Отсюда открывается один из самых романтичных видов на Рим. Буквально в паре шагов находится знаменитая «Замочная скважина», в которую можно увидеть сразу три государства: Мальтийский орден, Италию и Ватикан.",
            imageResId = R.drawable.giardino_di_aranci_roma_park
    )
    )

    val shopping = listOf(
        Place(
            id = 7,
            name = "Via del Corso (Виа дель Корсо)",
            description = "Главная торговая артерия города. Здесь вы найдете популярные масс-маркет бренды (Zara, H&M, Massimo Dutti) и заглянете в историческую галерею Galleria Alberto Sordi с потрясающими витражными потолками.",
            imageResId = R.drawable.via_del_corso
        ),
        Place(
            id = 8,
            name = "Via Condotti (Виа Кондотти)",
            description = "Если ваша цель — тяжелый люкс и высокая мода (Gucci, Prada, Dior, Valentino), вам сюда. Даже если не планируете покупки, прогулка мимо витрин возле Испанской лестницы — это отдельный вид эстетического удовольствия.",
            imageResId = R.drawable.via_condotti
        ),
        Place(
            id = 9,
            name = "Район Монти (Monti)",
            description = "Для любителей уникальных вещей. Это квартал винтажных лавок, концепт-сторов и мастерских местных дизайнеров. Здесь можно найти то, чего точно не будет ни у кого другого.",
            imageResId = R.drawable.park_a
        )
    )

    val museums = listOf(
        Place(
            id = 10,
            name = "Галерея Боргезе (Galleria Borghese)",
            description = "Галерея Боргезе (Galleria Borghese): Если нужно выбрать только один музей (помимо Ватикана), пусть это будет он. В этой роскошной вилле собраны шедевры Бернини (его мраморные статуи выглядят как живая плоть) и Караваджо.\n" +
                    "\n" +
                    "Важно: Билеты нужно бронировать минимум за 2-4 недели до визита, так как количество посетителей строго ограничено.",
            imageResId = R.drawable.galleria_borghese
        ),
        Place(
            id = 11,
            name = "Музеи Ватикана (Musei Vaticani)",
            description = "Это, пожалуй, самый важный музейный комплекс в мире. Даже если вы не большой фанат искусства, масштаб этого места поражает.\n" +
                    "\n" +
                    "Главный хит: Конечно, Сикстинская капелла с фресками Микеланджело. Но не пропустите и Станцы Рафаэля, а также бесконечные коридоры с античными статуями и гигантскими географическими картами XVI века.\n" +
                    "\n" +
                    "Совет: Билеты нужно покупать онлайн за несколько недель, иначе придется стоять в очереди 2–3 часа. И помните про дресс-код (плечи и колени должны быть закрыты).",
            imageResId = R.drawable.museum_ajpg
        ),
        Place(
            id = 12,
            name = "Капитолийские музеи (Musei Capitolini)",
            description = "Это старейший публичный музей в мире (открыт в 1734 году), расположенный на вершине Капитолийского холма в зданиях, спроектированных самим Микеланджело.\n" +
                    "\n" +
                    "Главный хит: Оригинал знаменитой Капитолийской волчицы, вскармливающей Ромула и Рема (символ Рима), и колоссальные фрагменты статуи императора Константина (огромная голова, рука и нога во внутреннем дворике).\n" +
                    "\n" +
                    "Секретный бонус: Из подземной галереи музея (Tabularium) открывается, пожалуй, лучший вид на Римский Форум — вы окажетесь прямо над ним, и это идеальное место для панорамного фото без толп людей.",
            imageResId = R.drawable.museum_bjpg
        )
    )

    fun getPlacesByCategory(category: Category): List<Place> {
        return when (category.name) {
            "Кофейни" -> coffeeShops
            "Парки" -> parks
            "Шоппинг" -> shopping
            "Музеи" -> museums
            else -> emptyList()
        }
    }
}

