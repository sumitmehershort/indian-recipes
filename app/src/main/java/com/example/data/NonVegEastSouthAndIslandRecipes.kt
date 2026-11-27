package com.example.data

import com.example.R
import com.example.localization.localized
import com.example.model.IndianState
import com.example.model.Ingredient
import com.example.model.Recipe
import com.example.model.RecipeCategory

internal val nonVegEastSouthAndIslandRecipes: List<Recipe> = listOf(
    Recipe(
        id = "masor_tenga",
        title = localized(en = "Assamese Masor Tenga", hi = "असमिया मासोर टेंगा"),
        shortDescription = localized(
            en = "Light, tangy Assamese fish curry simmered with tomatoes, lemon or elephant apple, and mustard.",
            hi = "टमाटर और नींबू के हल्के खट्टे स्वाद में बनी असम की पारंपरिक मछली करी (मासोर टेंगा)।"
        ),
        category = RecipeCategory.FISH_RECIPES,
        state = IndianState.ASSAM,
        imageRes = R.drawable.img_dish_masor_tenga,
        prepTimeMinutes = 15,
        cookTimeMinutes = 20,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Rohu or Katla Fish Steaks", "रोहू या कतला मछली"), localized("500 g", "500 ग्राम")),
            Ingredient(localized("Ripe Tomatoes (roughly chopped)", "पके टमाटर"), localized("3 medium", "3 मध्यम")),
            Ingredient(localized("Ou Tenga or Fresh Lemon Juice", "नींबू का रस / आउ टेंगा"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Mustard Oil", "सरसों का तेल"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Panch Phoron & Green Chillies", "पंच फोरन व हरी मिर्च"), localized("1 tsp + 3", "1 छोटा चम्मच + 3")),
            Ingredient(localized("Turmeric & Fresh Coriander", "हल्दी व हरा धनिया"), localized("1 tsp + 2 tbsp", "1 छोटा चम्मच + 2 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Rub fish steaks with turmeric and salt, then shallow-fry in hot mustard oil until lightly golden on both sides.",
                "मछली पर हल्दी-नमक लगाकर सरसों के तेल में दोनों तरफ से हल्का सुनहरा तल लें।"
            ),
            localized(
                "In the same oil, crackle panch phoron (or mustard & fenugreek seeds) and slit green chillies.",
                "उसी तेल में पंच फोरन और हरी मिर्च चटकाएँ।"
            ),
            localized(
                "Add chopped tomatoes, turmeric, and salt; cook until tomatoes break down completely.",
                "कटे टमाटर, हल्दी और नमक डालकर नरम व गलने तक पकाएँ।"
            ),
            localized(
                "Pour 2.5 cups warm water and bring to a rolling boil for 5 minutes.",
                "2.5 कप गरम पानी डालकर 5 मिनट अच्छी तरह उबालें।"
            ),
            localized(
                "Slide in fried fish gently, simmer 4 minutes, finish with fresh lemon juice and coriander, and serve with rice.",
                "तली मछली डालकर 4 मिनट पकाएँ, नींबू रस व धनिया मिलाकर चावल के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "jadoh",
        title = localized(en = "Meghalaya Khasi Jadoh", hi = "मेघालय खासी जादोह"),
        shortDescription = localized(
            en = "Fragrant red-golden hill rice cooked slowly with spiced pork, ginger, turmeric, and black pepper.",
            hi = "अदरक, हल्दी और काली मिर्च के साथ पोर्क और पहाड़ी चावल से बना मेघालय का प्रसिद्ध जादोह।"
        ),
        category = RecipeCategory.RICE_DISHES,
        state = IndianState.MEGHALAYA,
        imageRes = R.drawable.img_dish_jadoh,
        prepTimeMinutes = 20,
        cookTimeMinutes = 35,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Short-Grain Red or Joha Rice", "जोहा या लाल चावल"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Pork Belly & Shoulder (small cubes)", "पोर्क के छोटे टुकड़े"), localized("400 g", "400 ग्राम")),
            Ingredient(localized("Shallots or Red Onions (sliced)", "छोटे प्याज़ (कटे)"), localized("1 cup", "1 कप")),
            Ingredient(localized("Ginger-Garlic Paste & Turmeric", "अदरक-लहसुन व हल्दी"), localized("1.5 tbsp + 1 tsp", "1.5 बड़े चम्मच + 1 छोटा चम्मच")),
            Ingredient(localized("Black Pepper & Bay Leaves", "काली मिर्च व तेजपत्ता"), localized("1 tsp + 2", "1 छोटा चम्मच + 2"))
        ),
        steps = listOf(
            localized(
                "Wash rice and soak for 20 minutes, then drain thoroughly.",
                "चावल धोकर 20 मिनट भिगोएँ और पानी छान लें।"
            ),
            localized(
                "Saute sliced shallots in a heavy pot until fragrant, add bay leaves, ginger-garlic paste, turmeric, and black pepper.",
                "भारी बर्तन में प्याज़ भूनें, फिर तेजपत्ता, अदरक-लहसुन, हल्दी और काली मिर्च डालें।"
            ),
            localized(
                "Add diced pork and sear on medium-high heat for 10 minutes until browned and aromatic.",
                "पोर्क के टुकड़े डालकर मध्यम-तेज़ आँच पर 10 मिनट सुनहरा भूनें।"
            ),
            localized(
                "Fold in soaked rice and stir 2 minutes so every grain coats in the spiced fat.",
                "भीगा हुआ चावल डालकर 2 मिनट अच्छी तरह मिलाएँ।"
            ),
            localized(
                "Add 3 cups hot water and salt, cover tightly, and simmer 18 minutes until rice is fluffy and meat tender.",
                "3 कप गरम पानी और नमक डालकर ढकें और 18 मिनट धीमी आँच पर पकाएँ।"
            )
        )
    ),
    Recipe(
        id = "chicken_momos",
        title = localized(en = "Sikkim Steamed Chicken Momos", hi = "सिक्किम चिकन मोमोज़"),
        shortDescription = localized(
            en = "Juicy ginger-scallion minced chicken dumplings steamed in bamboo baskets with fiery red chutney.",
            hi = "अदरक और हरे प्याज़ से भरे रसदार चिकन मोमोज़, तीखी डल्ले मिर्च चटनी के साथ।"
        ),
        category = RecipeCategory.SNACKS_STREET_FOOD,
        state = IndianState.SIKKIM,
        imageRes = R.drawable.img_dish_chicken_momos,
        prepTimeMinutes = 35,
        cookTimeMinutes = 15,
        servings = 4,
        isVegetarian = false,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Minced Chicken (with slight fat)", "चिकन कीमा"), localized("350 g", "350 ग्राम")),
            Ingredient(localized("All-Purpose Flour (Maida)", "मैदा"), localized("2 cups", "2 कप")),
            Ingredient(localized("Spring Onions & Onions (finely chopped)", "हरा प्याज़ व बारीक कटा प्याज़"), localized("1 cup", "1 कप")),
            Ingredient(localized("Grated Ginger & Garlic", "कसा अदरक व लहसुन"), localized("1.5 tbsp", "1.5 बड़े चम्मच")),
            Ingredient(localized("Soy Sauce, Black Pepper & Oil", "सोया सॉस, काली मिर्च व तेल"), localized("1 tbsp + 1 tsp + 1 tbsp", "1 बड़ा चम्मच + 1 चम्मच + 1 बड़ा चम्मच")),
            Ingredient(localized("Tomatoes & Red Chillies (for chutney)", "टमाटर व लाल मिर्च (चटनी)"), localized("3 + 4", "3 + 4"))
        ),
        steps = listOf(
            localized(
                "Knead maida with salt and water into a firm smooth dough; rest covered for 25 minutes.",
                "मैदे में नमक और पानी मिलाकर सख्त आटा गूँथें और 25 मिनट ढककर रखें।"
            ),
            localized(
                "Mix minced chicken with chopped onions, spring onions, ginger, garlic, soy sauce, black pepper, oil, and salt.",
                "चिकन कीमा में प्याज़, हरा प्याज़, अदरक, लहसुन, सोया सॉस, काली मिर्च व नमक मिलाएँ।"
            ),
            localized(
                "Roll dough into thin small circles, place 1 tbsp juicy chicken filling in the center, and pleat neatly.",
                "पतली छोटी पूरियाँ बेलें, बीच में भरावन रखकर सुंदर प्लेटें बनाते हुए मोमो बंद करें।"
            ),
            localized(
                "Steam in a cabbage-lined bamboo or metal steamer for 12-14 minutes until translucent and cooked.",
                "भाप में 12-14 मिनट पकाएँ जब तक मोमो पारदर्शी व पक न जाएँ।"
            ),
            localized(
                "Blend boiled tomatoes, red chillies, garlic, and salt into fiery Sikkimese chutney and serve hot.",
                "उबले टमाटर, लाल मिर्च और लहसुन की तीखी चटनी के साथ गरमागरम परोसें।"
            )
        )
    ),
    Recipe(
        id = "chicken_thukpa",
        title = localized(en = "Arunachal Chicken Thukpa", hi = "अरुणाचल चिकन थुकपा"),
        shortDescription = localized(
            en = "Steaming Himalayan noodle soup brimming with shredded chicken, crisp greens, and ginger broth.",
            hi = "ताज़ी सब्ज़ियों, चिकन और अदरक-लहसुन के स्वाद वाला अरुणाचल स्पेशल चिकन थुकपा।"
        ),
        category = RecipeCategory.DINNER,
        state = IndianState.ARUNACHAL_PRADESH,
        imageRes = R.drawable.img_dish_chicken_thukpa,
        prepTimeMinutes = 20,
        cookTimeMinutes = 25,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Chicken Breast or Thighs (shredded)", "चिकन (कटे/रेशे किए)"), localized("300 g", "300 ग्राम")),
            Ingredient(localized("Hakka / Wheat Noodles (boiled)", "उबले नूडल्स"), localized("200 g", "200 ग्राम")),
            Ingredient(localized("Bok Choy, Carrots & Cabbage", "पत्तागोभी, गाजर व हरी सब्ज़ियाँ"), localized("2 cups", "2 कप")),
            Ingredient(localized("Ginger, Garlic & Green Chillies", "अदरक, लहसुन व हरी मिर्च"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Chicken Stock or Water & Soy Sauce", "चिकन स्टॉक व सोया सॉस"), localized("4 cups + 1 tbsp", "4 कप + 1 बड़ा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Heat 1 tbsp oil in a deep pot and saute minced ginger, garlic, onions, and green chillies.",
                "गहरे बर्तन में तेल गरम करें और अदरक, लहसुन, प्याज़ व हरी मिर्च भूनें।"
            ),
            localized(
                "Add sliced chicken, black pepper, and salt; stir-fry for 4 minutes until sealed.",
                "चिकन के टुकड़े, काली मिर्च और नमक डालकर 4 मिनट भूनें।"
            ),
            localized(
                "Pour in 4 cups chicken stock/water and simmer for 12 minutes to build a clear aromatic broth.",
                "4 कप पानी या स्टॉक डालकर 12 मिनट धीमी आँच पर उबालें।"
            ),
            localized(
                "Add julienned carrots, cabbage, bok choy, and soy sauce; simmer 4 more minutes.",
                "गाजर, पत्तागोभी, हरी सब्ज़ियाँ और सोया सॉस डालकर 4 मिनट पकाएँ।"
            ),
            localized(
                "Place boiled noodles into bowls, pour steaming chicken broth and vegetables over top, and garnish with spring onions.",
                "कटोरे में नूडल्स डालें, ऊपर से गरमागरम सूप और चिकन डालकर हरे प्याज़ से सजाएँ।"
            )
        )
    ),
    Recipe(
        id = "naga_pork",
        title = localized(en = "Nagaland Pork with Bamboo Shoot", hi = "नागालैंड स्मोक्ड पोर्क (बाँस अंकुर)"),
        shortDescription = localized(
            en = "Slow-braised pork belly simmered with fermented bamboo shoots, garlic, and smoky red chilli.",
            hi = "खमीरी बाँस के अंकुर, लहसुन और तीखी लाल मिर्च के साथ पका नागालैंड का पारंपरिक पोर्क।"
        ),
        category = RecipeCategory.REGIONAL_SPECIAL,
        state = IndianState.NAGALAND,
        imageRes = R.drawable.img_dish_naga_pork,
        prepTimeMinutes = 20,
        cookTimeMinutes = 45,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Pork Belly / Shoulder (cubed)", "पोर्क के टुकड़े"), localized("600 g", "600 ग्राम")),
            Ingredient(localized("Fermented Bamboo Shoots", "फर्मेंटेड बाँस के अंकुर"), localized("1 cup", "1 कप")),
            Ingredient(localized("Raja Mircha / Dried Red Chilli", "नागा मिर्च / सूखी लाल मिर्च"), localized("2-3", "2-3")),
            Ingredient(localized("Garlic Cloves & Ginger (crushed)", "कुटा लहसुन व अदरक"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Salt & Water", "नमक व पानी"), localized("2 cups", "2 कप"))
        ),
        steps = listOf(
            localized(
                "Place pork cubes in a heavy pot with 2 cups water and salt, bringing to a boil and skimming excess foam.",
                "भारी बर्तन में पोर्क, 2 कप पानी और नमक डालकर उबालें।"
            ),
            localized(
                "Add sliced fermented bamboo shoots, crushed ginger, garlic, and whole dried red chillies.",
                "बाँस के अंकुर, कुटा अदरक, लहसुन और साबुत लाल मिर्च डालें।"
            ),
            localized(
                "Cover and simmer gently for 30-35 minutes until the pork turns melt-in-mouth tender.",
                "ढककर 30-35 मिनट धीमी आँच पर पकाएँ जब तक पोर्क नरम न हो जाए।"
            ),
            localized(
                "Uncover for the last 5 minutes to reduce the rich tangy broth to a glossy glaze.",
                "आखिरी 5 मिनट बिना ढके पकाएँ ताकि ग्रेवी गाढ़ी और चमकदार हो जाए।"
            ),
            localized(
                "Serve hot alongside steamed sticky rice and boiled greens.",
                "गरमागरम उबले चावल और हरी सब्ज़ियों के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "mui_borok",
        title = localized(en = "Tripuri Mui Borok Stew", hi = "त्रिपुरी मुई बोरोक"),
        shortDescription = localized(
            en = "Healthy oil-free Tripuri stew of dried/fermented fish, green papaya, beans, and fresh herbs.",
            hi = "त्रिपुरा का पारंपरिक व बिना तेल वाला स्वादिष्ट व्यंजन—मछली, कच्चा पपीता और ताज़ी सब्ज़ियाँ।"
        ),
        category = RecipeCategory.LUNCH,
        state = IndianState.TRIPURA,
        imageRes = R.drawable.img_dish_mui_borok,
        prepTimeMinutes = 15,
        cookTimeMinutes = 25,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Berma (fermented fish) or Dried Fish", "बर्मा / सूखी मछली"), localized("4 pieces", "4 टुकड़े")),
            Ingredient(localized("Green Papaya & Eggplant (cubed)", "कच्चा पपीता व बैंगन"), localized("2 cups", "2 कप")),
            Ingredient(localized("Yardlong Beans & Potato", "बरबटी और आलू"), localized("1 cup", "1 कप")),
            Ingredient(localized("Green Chillies, Onion & Garlic", "हरी मिर्च, प्याज़ व लहसुन"), localized("4 + 1 + 6 cloves", "4 + 1 + 6 कलियाँ")),
            Ingredient(localized("Turmeric & Fresh Coriander", "हल्दी व हरा धनिया"), localized("1/2 tsp + 2 tbsp", "1/2 छोटा चम्मच + 2 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Bring 3 cups water to a boil in a pot with sliced onion, crushed garlic, green chillies, turmeric, and salt.",
                "बर्तन में 3 कप पानी में प्याज़, लहसुन, हरी मिर्च, हल्दी और नमक डालकर उबालें।"
            ),
            localized(
                "Add washed berma/dried fish and simmer 5 minutes so the savory broth infuses.",
                "साफ़ की हुई बर्मा/सूखी मछली डालकर 5 मिनट उबालें।"
            ),
            localized(
                "Add cubed green papaya, potato, and beans; simmer covered for 12 minutes.",
                "कच्चा पपीता, आलू और बीन्स डालकर ढककर 12 मिनट पकाएँ।"
            ),
            localized(
                "Fold in eggplant cubes and cook 6 more minutes until tender and slightly thickened.",
                "बैंगन डालकर 6 मिनट और नरम होने तक पकाएँ।"
            ),
            localized(
                "Garnish with fresh coriander and serve hot with steamed rice.",
                "हरा धनिया डालकर गरमागरम चावल के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "tuna_curry",
        title = localized(en = "Lakshadweep Tuna Curry", hi = "लक्षद्वीप टूना करी"),
        shortDescription = localized(
            en = "Fresh island tuna simmered in creamy coconut milk, Kashmiri chilli, fenugreek, and curry leaves.",
            hi = "नारियल दूध, मेथी और करी पत्ते की खुशबू में बनी लक्षद्वीप की प्रसिद्ध टूना मछली करी।"
        ),
        category = RecipeCategory.FISH_RECIPES,
        state = IndianState.LAKSHADWEEP,
        imageRes = R.drawable.img_dish_tuna_curry,
        prepTimeMinutes = 20,
        cookTimeMinutes = 22,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Fresh Tuna Fillet (cubed)", "ताज़ा टूना मछली"), localized("500 g", "500 ग्राम")),
            Ingredient(localized("Thick & Thin Coconut Milk", "गाढ़ा व पतला नारियल दूध"), localized("1 cup each", "1-1 कप")),
            Ingredient(localized("Shallots, Garlic & Ginger", "छोटे प्याज़, लहसुन व अदरक"), localized("1/2 cup + 1 tbsp", "1/2 कप + 1 बड़ा चम्मच")),
            Ingredient(localized("Kashmiri Chilli, Turmeric & Coriander", "कश्मीरी मिर्च, हल्दी व धनिया"), localized("1 tbsp total", "1 बड़ा चम्मच")),
            Ingredient(localized("Fenugreek Seeds, Curry Leaves & Coconut Oil", "मेथी, करी पत्ता व नारियल तेल"), localized("1/2 tsp + 12 leaves + 2 tbsp", "1/2 चम्मच + 12 पत्ते + 2 चम्मच"))
        ),
        steps = listOf(
            localized(
                "Heat coconut oil in a clay pot, splutter fenugreek seeds and curry leaves, then saute shallots, ginger, and garlic.",
                "मिट्टी के बर्तन में नारियल तेल गरम करें, मेथी, करी पत्ता, प्याज़ और अदरक-लहसुन भूनें।"
            ),
            localized(
                "Add Kashmiri chilli, turmeric, coriander powder, and chopped tomato; cook until fragrant.",
                "कश्मीरी मिर्च, हल्दी, धनिया और टमाटर डालकर मसाला भून लें।"
            ),
            localized(
                "Pour in thin coconut milk and vinegar/tamarind; bring to a gentle simmer.",
                "पतला नारियल दूध और इमली का पानी डालकर धीमा उबाल आने दें।"
            ),
            localized(
                "Add fresh tuna cubes and simmer 8 minutes until cooked through.",
                "टूना मछली के टुकड़े डालकर 8 मिनट धीमी आँच पर पकाएँ।"
            ),
            localized(
                "Swirl in thick coconut milk, warm for 2 minutes without boiling, and serve with appam or rice.",
                "गाढ़ा नारियल दूध मिलाकर 2 मिनट गरम करें और अप्पम या चावल के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "andaman_prawn",
        title = localized(en = "Andaman Coconut Prawn Masala", hi = "अंडमान नारियल झींगा मसाला"),
        shortDescription = localized(
            en = "Island-style jumbo prawns tossed in roasted coconut, garlic, curry leaves, and black pepper.",
            hi = "भुने नारियल, लहसुन, काली मिर्च और करी पत्ते से बना अंडमान स्पेशल झींगा मसाला।"
        ),
        category = RecipeCategory.PRAWNS_SEAFOOD,
        state = IndianState.ANDAMAN_NICOBAR,
        imageRes = R.drawable.img_dish_andaman_prawn,
        prepTimeMinutes = 20,
        cookTimeMinutes = 18,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Large Island Prawns (cleaned)", "बड़े झींगे"), localized("500 g", "500 ग्राम")),
            Ingredient(localized("Fresh Grated Coconut", "ताज़ा कसा नारियल"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Garlic Cloves & Ginger", "लहसुन व अदरक"), localized("8 cloves + 1 inch", "8 कलियाँ + 1 इंच")),
            Ingredient(localized("Onions, Tomatoes & Curry Leaves", "प्याज़, टमाटर व करी पत्ता"), localized("2 + 1 + 12 leaves", "2 + 1 + 12 पत्ते")),
            Ingredient(localized("Black Pepper, Turmeric & Coconut Oil", "काली मिर्च, हल्दी व नारियल तेल"), localized("1 tsp + 1/2 tsp + 2 tbsp", "1 + 1/2 चम्मच + 2 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Marinate prawns with turmeric, black pepper, lime juice, and salt for 15 minutes.",
                "झींगों को हल्दी, काली मिर्च, नींबू रस और नमक में 15 मिनट मैरिनेट करें।"
            ),
            localized(
                "Heat coconut oil, saute curry leaves, sliced onions, ginger, and garlic until golden.",
                "नारियल तेल में करी पत्ता, प्याज़, अदरक और लहसुन सुनहरा भूनें।"
            ),
            localized(
                "Add chopped tomato, red chilli powder, and grated coconut; roast for 4 minutes.",
                "टमाटर, लाल मिर्च और कसा नारियल डालकर 4 मिनट भूनें।"
            ),
            localized(
                "Toss in marinated prawns and splash 1/4 cup water; cook 5-6 minutes until juicy and glazed.",
                "मैरिनेट झींगे और थोड़ा पानी डालकर 5-6 मिनट पकाएँ।"
            ),
            localized(
                "Garnish with fresh coriander and lime wedges and serve hot.",
                "हरा धनिया और नींबू के साथ गरमागरम परोसें।"
            )
        )
    ),
    Recipe(
        id = "puducherry_fish",
        title = localized(en = "Puducherry Fennel Fish Curry", hi = "पुडुचेरी फिश करी"),
        shortDescription = localized(
            en = "Franco-Tamil coastal fish curry delicately spiced with roasted fennel, shallots, and coconut.",
            hi = "सौंफ, छोटे प्याज़ और नारियल के दूध में बनी पुडुचेरी की स्वादिष्ट तटीय मछली करी।"
        ),
        category = RecipeCategory.LUNCH,
        state = IndianState.PUDUCHERRY,
        imageRes = null,
        prepTimeMinutes = 15,
        cookTimeMinutes = 22,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Seer or Snapper Fish Fillets", "समुद्री मछली के टुकड़े"), localized("500 g", "500 ग्राम")),
            Ingredient(localized("Coconut Milk", "नारियल का दूध"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Fennel Seeds (Saunf) & Mustard", "सौंफ व राई"), localized("1 tsp each", "1-1 छोटा चम्मच")),
            Ingredient(localized("Shallots & Tomatoes", "छोटे प्याज़ व टमाटर"), localized("1 cup + 2", "1 कप + 2")),
            Ingredient(localized("Curry Leaves, Turmeric & Tamarind", "करी पत्ता, हल्दी व इमली"), localized("10 leaves + 1/2 tsp + 1 tbsp", "10 पत्ते + 1/2 चम्मच + 1 बड़ा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Heat oil in a wide pan, crackle mustard seeds, fennel seeds, and curry leaves.",
                "चौड़े पैन में तेल गरम कर राई, सौंफ और करी पत्ता चटकाएँ।"
            ),
            localized(
                "Saute chopped shallots, garlic, and green chillies until translucent, then stir in tomatoes and turmeric.",
                "छोटे प्याज़, लहसुन और हरी मिर्च भूनें, फिर टमाटर व हल्दी डालें।"
            ),
            localized(
                "Add tamarind pulp and 1 cup water; simmer 5 minutes.",
                "इमली का गूदा और 1 कप पानी डालकर 5 मिनट उबालें।"
            ),
            localized(
                "Pour in coconut milk, gently add fish fillets, and simmer covered for 7-8 minutes.",
                "नारियल दूध और मछली के टुकड़े डालकर ढककर 7-8 मिनट धीमी आँच पर पकाएँ।"
            ),
            localized(
                "Finish with fresh herbs and serve alongside steamed rice.",
                "ताज़े धनिये से सजाकर उबले चावल के साथ परोसें।"
            )
        )
    )
)
