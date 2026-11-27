package com.example.data

import com.example.R
import com.example.localization.localized
import com.example.model.IndianState
import com.example.model.Ingredient
import com.example.model.Recipe
import com.example.model.RecipeCategory

internal val breakfastAndSnacksRecipes: List<Recipe> = listOf(
    Recipe(
        id = "masala_dosa",
        title = localized(en = "Crispy Masala Dosa", hi = "क्रिस्पी मसाला डोसा"),
        shortDescription = localized(
            en = "Golden fermented rice-lentil crepe stuffed with spiced potato masala.",
            hi = "सुनहरा कुरकुरा डोसा जिसमें मसालेदार आलू की स्टफिंग भरी होती है।"
        ),
        category = RecipeCategory.BREAKFAST,
        state = IndianState.TAMIL_NADU,
        imageRes = R.drawable.img_dish_dosa,
        prepTimeMinutes = 20,
        cookTimeMinutes = 25,
        servings = 4,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Dosa Batter (fermented)", "डोसा बैटर (खमीर उठा हुआ)"), localized("3 cups", "3 कप")),
            Ingredient(localized("Boiled Potatoes (mashed)", "उबले हुए आलू (मसले हुए)"), localized("4 medium", "4 मध्यम")),
            Ingredient(localized("Onions (thinly sliced)", "प्याज़ (पतला कटा हुआ)"), localized("2 medium", "2 मध्यम")),
            Ingredient(localized("Mustard Seeds", "राई के दाने"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Curry Leaves", "करी पत्ता"), localized("10-12 leaves", "10-12 पत्ते")),
            Ingredient(localized("Turmeric Powder", "हल्दी पाउडर"), localized("1/2 tsp", "1/2 छोटा चम्मच")),
            Ingredient(localized("Green Chillies (chopped)", "हरी मिर्च (कटी हुई)"), localized("2", "2")),
            Ingredient(localized("Ghee or Oil", "घी या तेल"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Salt", "नमक"), localized("to taste", "स्वादानुसार"))
        ),
        steps = listOf(
            localized(
                "Heat 1 tbsp oil in a pan, crackle mustard seeds, and add curry leaves and green chillies.",
                "पैन में 1 बड़ा चम्मच तेल गरम करें, राई चटकाएँ और करी पत्ता व हरी मिर्च डालें।"
            ),
            localized(
                "Add sliced onions and saute until translucent, then stir in turmeric powder and salt.",
                "कटा प्याज़ डालकर नरम होने तक भूनें, फिर हल्दी और नमक मिलाएँ।"
            ),
            localized(
                "Fold in mashed boiled potatoes with 2 tbsp water, mix well for 3 minutes, and keep aside.",
                "उबले मसले आलू और 2 बड़े चम्मच पानी डालकर 3 मिनट अच्छी तरह मिलाएँ और अलग रखें।"
            ),
            localized(
                "Heat a flat tawa, pour a ladle of dosa batter in the center, and spread outward in thin circles.",
                "गरम तवे के बीच में एक करछी बैटर डालें और गोल घुमाते हुए पतला फैलाएँ।"
            ),
            localized(
                "Drizzle ghee along the edges. Once golden and crisp, place potato masala inside, fold, and serve hot with chutney and sambar.",
                "किनारों पर घी लगाएँ। सुनहरा और कुरकुरा होने पर बीच में आलू मसाला रखें, मोड़ें और चटनी व सांभर के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "kanda_poha",
        title = localized(en = "Maharashtrian Kanda Poha", hi = "महाराष्ट्रीयन कांदा पोहा"),
        shortDescription = localized(
            en = "Fluffy flattened rice tossed with caramelized onions, peanuts, turmeric, and fresh lemon.",
            hi = "प्याज़, मूंगफली, हल्दी और नींबू के स्वाद से भरपूर हल्का व स्वादिष्ट पोहा।"
        ),
        category = RecipeCategory.BREAKFAST,
        state = IndianState.MAHARASHTRA,
        imageRes = R.drawable.img_dish_kanda_poha,
        prepTimeMinutes = 10,
        cookTimeMinutes = 12,
        servings = 3,
        ingredients = listOf(
            Ingredient(localized("Thick Poha (flattened rice)", "मोटा पोहा"), localized("2 cups", "2 कप")),
            Ingredient(localized("Onions (finely chopped)", "प्याज़ (बारीक कटा हुआ)"), localized("2 medium", "2 मध्यम")),
            Ingredient(localized("Raw Peanuts", "कच्ची मूंगफली"), localized("1/3 cup", "1/3 कप")),
            Ingredient(localized("Mustard Seeds", "राई"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Curry Leaves", "करी पत्ता"), localized("8-10 leaves", "8-10 पत्ते")),
            Ingredient(localized("Turmeric Powder", "हल्दी पाउडर"), localized("1/2 tsp", "1/2 छोटा चम्मच")),
            Ingredient(localized("Sugar", "चीनी"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Fresh Lemon Juice", "ताज़ा नींबू का रस"), localized("1 tbsp", "1 बड़ा चम्मच")),
            Ingredient(localized("Fresh Coriander & Sev", "हरा धनिया और सेव"), localized("for garnish", "सजावट के लिए"))
        ),
        steps = listOf(
            localized(
                "Rinse poha gently in a colander under water and drain completely. Let it soften for 5 minutes.",
                "पोहे को छलनी में हल्के से धोकर सारा पानी निकाल दें और 5 मिनट के लिए नरम होने दें।"
            ),
            localized(
                "Heat oil in a kadhai, roast peanuts until crunchy, then crackle mustard seeds, green chillies, and curry leaves.",
                "कड़ाही में तेल गरम करें, मूंगफली को कुरकुरा भूनें, फिर राई, हरी मिर्च और करी पत्ता डालें।"
            ),
            localized(
                "Add chopped onions and saute until soft and lightly golden.",
                "कटा हुआ प्याज़ डालें और हल्का सुनहरा होने तक भूनें।"
            ),
            localized(
                "Stir in turmeric, salt, and sugar, then gently toss in the softened poha on low heat for 2 minutes.",
                "हल्दी, नमक और चीनी डालें, फिर नरम पोहा डालकर धीमी आँच पर 2 मिनट हल्के हाथ से मिलाएँ।"
            ),
            localized(
                "Turn off heat, squeeze fresh lemon juice, garnish with coriander and crunchy sev, and serve warm.",
                "गैस बंद करें, नींबू का रस निचोड़ें, हरा धनिया और सेव डालकर गरमागरम परोसें।"
            )
        )
    ),
    Recipe(
        id = "aloo_paratha",
        title = localized(en = "Punjabi Aloo Paratha", hi = "पंजाबी आलू पराठा"),
        shortDescription = localized(
            en = "Whole wheat flatbread stuffed with zesty spiced potato mash, pan-roasted in butter.",
            hi = "मसालेदार आलू की स्टफिंग से भरा और मक्खन में सेंका हुआ स्वादिष्ट पराठा।"
        ),
        category = RecipeCategory.BREADS,
        state = IndianState.PUNJAB,
        imageRes = R.drawable.img_dish_aloo_paratha,
        prepTimeMinutes = 20,
        cookTimeMinutes = 20,
        servings = 4,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Whole Wheat Flour", "गेहूँ का आटा"), localized("2 cups", "2 कप")),
            Ingredient(localized("Boiled Potatoes (grated)", "उबले आलू (कद्दूकस किए हुए)"), localized("3 large", "3 बड़े")),
            Ingredient(localized("Green Chillies (minced)", "हरी मिर्च (बारीक कटी)"), localized("2", "2")),
            Ingredient(localized("Roasted Cumin Powder", "भुना जीरा पाउडर"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Amchur (dry mango powder)", "अमचूर पाउडर"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Fresh Coriander (chopped)", "हरा धनिया (कटा हुआ)"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Butter or Ghee", "मक्खन या घी"), localized("4 tbsp", "4 बड़े चम्मच")),
            Ingredient(localized("Salt", "नमक"), localized("to taste", "स्वादानुसार"))
        ),
        steps = listOf(
            localized(
                "Knead whole wheat flour with water and a pinch of salt into a soft, smooth dough. Rest 15 minutes.",
                "गेहूँ के आटे में चुटकी भर नमक और पानी मिलाकर नरम आटा गूँथें और 15 मिनट ढककर रखें।"
            ),
            localized(
                "Mix grated boiled potatoes with green chillies, cumin powder, amchur, coriander, and salt.",
                "कद्दूकस किए उबले आलू में हरी मिर्च, भुना जीरा, अमचूर, धनिया और नमक मिलाएँ।"
            ),
            localized(
                "Take a dough ball, roll slightly, place a generous scoop of potato stuffing in the center, and seal the edges.",
                "आटे की लोई बेलें, बीच में आलू का मसाला भरें और किनारों को अच्छी तरह बंद करें।"
            ),
            localized(
                "Dust with flour and gently roll into a medium-thick circle without tearing.",
                "सूखा आटा लगाकर हल्के हाथों से गोल पराठा बेल लें।"
            ),
            localized(
                "Roast on a hot tawa, flipping and brushing butter on both sides until crisp and golden brown. Serve with curd and pickle.",
                "गरम तवे पर दोनों तरफ मक्खन लगाकर सुनहरा और कुरकुरा होने तक सेंकें। दही और अचार के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "khaman_dhokla",
        title = localized(en = "Gujarati Khaman Dhokla", hi = "गुजराती खमन ढोकला"),
        shortDescription = localized(
            en = "Soft, spongy steamed gram flour cakes tempered with mustard seeds and curry leaves.",
            hi = "बेसन से बना मुलायम स्पंजी ढोकला, राई और मीठे नीम के तड़के के साथ।"
        ),
        category = RecipeCategory.SNACKS_STREET_FOOD,
        state = IndianState.GUJARAT,
        imageRes = R.drawable.img_dish_khaman_dhokla,
        prepTimeMinutes = 15,
        cookTimeMinutes = 20,
        servings = 4,
        ingredients = listOf(
            Ingredient(localized("Besan (gram flour)", "बेसन"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Lemon Juice", "नींबू का रस"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Ginger-Green Chilli Paste", "अदरक-हरी मिर्च पेस्ट"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Turmeric Powder", "हल्दी पाउडर"), localized("1/4 tsp", "1/4 छोटा चम्मच")),
            Ingredient(localized("Eno Fruit Salt", "ईनो फ्रूट सॉल्ट"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Mustard Seeds", "राई"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Slit Green Chillies", "लंबी कटी हरी मिर्च"), localized("3", "3")),
            Ingredient(localized("Sugar", "चीनी"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Water (for tempering)", "पानी (तड़के के लिए)"), localized("1/2 cup", "1/2 कप"))
        ),
        steps = listOf(
            localized(
                "Whisk besan, water, lemon juice, ginger-chilli paste, turmeric, and salt into a smooth lump-free batter.",
                "बेसन में पानी, नींबू का रस, अदरक-मिर्च पेस्ट, हल्दी और नमक मिलाकर चिकना घोल बना लें।"
            ),
            localized(
                "Stir in Eno fruit salt gently until the batter turns airy and frothy, then pour into a greased steaming tin.",
                "ईनो मिलाकर हल्के से फेंटें और चिकनाई लगी थाली में तुरंत डालें।"
            ),
            localized(
                "Steam on medium-high heat for 15 minutes until a toothpick inserted comes out clean.",
                "मध्यम-तेज़ आँच पर 15 मिनट भाप में पकाएँ जब तक टूथपिक साफ़ न निकले।"
            ),
            localized(
                "For tempering, heat oil, crackle mustard seeds, add slit chillies, curry leaves, water, and sugar, and bring to a boil.",
                "तड़के के लिए तेल में राई, हरी मिर्च, करी पत्ता, पानी और चीनी डालकर उबाल लें।"
            ),
            localized(
                "Cut dhokla into squares, spoon the warm sweet-tangy tempering evenly on top, garnish with coriander, and serve.",
                "ढोकले को चौकोर टुकड़ों में काटें, ऊपर से तड़के का पानी डालें और हरा धनिया सजाकर परोसें।"
            )
        )
    ),
    Recipe(
        id = "punjabi_samosa",
        title = localized(en = "Golden Crisp Samosa", hi = "कुरकुरा समोसा"),
        shortDescription = localized(
            en = "Flaky ajwain-scented pastry triangles filled with spiced potatoes and green peas.",
            hi = "अजवाइन की खुशबू वाली कुरकुरी परत में मसालेदार आलू-मटर की स्वादिष्ट भरावन।"
        ),
        category = RecipeCategory.SNACKS_STREET_FOOD,
        state = IndianState.UTTAR_PRADESH,
        imageRes = R.drawable.img_dish_samosa,
        prepTimeMinutes = 30,
        cookTimeMinutes = 25,
        servings = 6,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("All-Purpose Flour (Maida)", "मैदा"), localized("2 cups", "2 कप")),
            Ingredient(localized("Ghee (melted for dough)", "घी (मोयन के लिए)"), localized("4 tbsp", "4 बड़े चम्मच")),
            Ingredient(localized("Ajwain (carom seeds)", "अजवाइन"), localized("1/2 tsp", "1/2 छोटा चम्मच")),
            Ingredient(localized("Boiled Potatoes (cubed)", "उबले आलू (टुकड़ों में)"), localized("4 medium", "4 मध्यम")),
            Ingredient(localized("Green Peas", "हरी मटर"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Coriander Seeds (crushed)", "कुटा साबुत धनिया"), localized("1 tbsp", "1 बड़ा चम्मच")),
            Ingredient(localized("Garam Masala", "गरम मसाला"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Oil (for deep frying)", "तेल (तलने के लिए)"), localized("as needed", "आवश्यकतानुसार"))
        ),
        steps = listOf(
            localized(
                "Rub melted ghee, ajwain, and salt into maida until crumbly, then knead with cold water into a stiff dough.",
                "मैदे में घी, अजवाइन और नमक मिलाकर मसलें और ठंडे पानी से सख्त आटा गूँथकर 20 मिनट रखें।"
            ),
            localized(
                "Saute crushed coriander seeds, cumin, ginger, and green peas in 1 tbsp oil, then toss in potatoes and garam masala.",
                "पैन में कुटा धनिया, जीरा, अदरक और मटर भूनें, फिर आलू और गरम मसाला डालकर ठंडा कर लें।"
            ),
            localized(
                "Roll dough balls into ovals, cut each in half, form a cone with water on the edges, and fill with potato mixture.",
                "आटे की अंडाकार लोई बेलकर दो भागों में काटें, पानी से कोन बनाकर आलू का मसाला भरें और सील करें।"
            ),
            localized(
                "Deep fry samosas in moderately warm oil on low-medium heat for 10-12 minutes until blister-free and golden.",
                "धीमी से मध्यम आँच पर 10-12 मिनट सुनहरा और खस्ता होने तक तलें।"
            ),
            localized(
                "Drain on paper towels and serve hot with mint-coriander and tamarind chutneys.",
                "अतिरिक्त तेल निकालकर हरी पुदीना चटनी और इमली चटनी के साथ गरमागरम परोसें।"
            )
        )
    ),
    Recipe(
        id = "litti_chokha",
        title = localized(en = "Bihari Litti Chokha", hi = "बिहारी लिट्टी चोखा"),
        shortDescription = localized(
            en = "Roasted whole-wheat dough balls stuffed with spiced sattu served with smoky brinjal-tomato chokha.",
            hi = "भुने चने के सत्तू से भरी सिकी हुई लिट्टी और भुने बैंगन-टमाटर का स्वादिष्ट चोखा।"
        ),
        category = RecipeCategory.REGIONAL_SPECIAL,
        state = IndianState.BIHAR,
        imageRes = R.drawable.img_dish_litti_chokha,
        prepTimeMinutes = 25,
        cookTimeMinutes = 30,
        servings = 4,
        ingredients = listOf(
            Ingredient(localized("Whole Wheat Flour", "गेहूँ का आटा"), localized("2 cups", "2 कप")),
            Ingredient(localized("Sattu (roasted gram flour)", "सत्तू"), localized("1 cup", "1 कप")),
            Ingredient(localized("Mustard Oil", "सरसों का तेल"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Large Brinjal (for roasting)", "बड़ा बैंगन (भूनने के लिए)"), localized("1", "1")),
            Ingredient(localized("Ripe Tomatoes", "पके टमाटर"), localized("2 medium", "2 मध्यम")),
            Ingredient(localized("Garlic & Ginger (minced)", "लहसुन और अदरक (बारीक कटा)"), localized("1 tbsp each", "1-1 बड़ा चम्मच")),
            Ingredient(localized("Pickle Masala & Lemon Juice", "अचार मसाला व नींबू रस"), localized("1 tbsp each", "1-1 बड़ा चम्मच")),
            Ingredient(localized("Pure Desi Ghee", "शुद्ध देसी घी"), localized("4 tbsp", "4 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Roast the brinjal and tomatoes directly over flame until charred and soft, peel, and mash with mustard oil, garlic, chilli, and salt.",
                "बैंगन और टमाटर को आँच पर भूनकर छील लें और सरसों तेल, लहसुन, हरी मिर्च व नमक के साथ मसलकर चोखा बनाएँ।"
            ),
            localized(
                "Mix sattu with mustard oil, garlic, ginger, pickle masala, ajwain, lemon juice, and coriander for the filling.",
                "भरावन के लिए सत्तू में सरसों का तेल, अदरक, लहसुन, अचार मसाला, अजवाइन, नींबू रस और धनिया मिलाएँ।"
            ),
            localized(
                "Knead a firm wheat dough, shape into cups, fill with spiced sattu, and seal into smooth round littis.",
                "सख्त आटा गूँथें, लोई में सत्तू का मसाला भरकर गोल लिट्टी तैयार करें।"
            ),
            localized(
                "Bake in an appe pan, oven (200°C for 25 min), or heavy skillet, turning frequently until browned evenly.",
                "अप्पे पैन, ओवन या भारी तवे पर पलटते हुए चारों तरफ से सुनहरा सेक लें।"
            ),
            localized(
                "Dip warm littis generously in melted desi ghee and serve alongside smoky chokha.",
                "गरम लिट्टी को पिघले देसी घी में डुबोकर स्वादिष्ट चोखे के साथ परोसें।"
            )
        )
    )
)
