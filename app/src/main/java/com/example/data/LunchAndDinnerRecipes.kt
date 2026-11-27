package com.example.data

import com.example.R
import com.example.localization.localized
import com.example.model.IndianState
import com.example.model.Ingredient
import com.example.model.Recipe
import com.example.model.RecipeCategory

internal val lunchAndDinnerRecipes: List<Recipe> = listOf(
    Recipe(
        id = "rajma_chawal",
        title = localized(en = "Homestyle Rajma Chawal", hi = "पंजाबी राजमा चावल"),
        shortDescription = localized(
            en = "Slow-simmered red kidney beans in a rich onion-tomato gravy paired with steamed basmati rice.",
            hi = "प्याज़-टमाटर की गाढ़ी ग्रेवी में पके राजमा और खुशबूदार बासमती चावल।"
        ),
        category = RecipeCategory.LUNCH,
        state = IndianState.PUNJAB,
        imageRes = R.drawable.img_dish_rajma_chawal,
        prepTimeMinutes = 20,
        cookTimeMinutes = 40,
        servings = 4,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Red Kidney Beans (soaked overnight)", "राजमा (रात भर भिगोए हुए)"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Basmati Rice", "बासमती चावल"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Tomato Puree", "टमाटर प्यूरी"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Onions (finely chopped)", "प्याज़ (बारीक कटा)"), localized("2 large", "2 बड़े")),
            Ingredient(localized("Ginger-Garlic Paste", "अदरक-लहसुन पेस्ट"), localized("1.5 tbsp", "1.5 बड़े चम्मच")),
            Ingredient(localized("Kashmiri Red Chilli & Coriander Powder", "कश्मीरी मिर्च व धनिया पाउडर"), localized("1 tsp each", "1-1 छोटा चम्मच")),
            Ingredient(localized("Garam Masala", "गरम मसाला"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Ghee or Butter", "घी या मक्खन"), localized("2 tbsp", "2 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Pressure cook soaked rajma with salt and 4 cups water for 5-6 whistles until tender and creamy.",
                "भिगोए हुए राजमा को नमक और 4 कप पानी के साथ 5-6 सीटी आने तक नरम उबाल लें।"
            ),
            localized(
                "Heat ghee in a pan, crackle cumin seeds, and saute onions until deep golden brown.",
                "कड़ाही में घी गरम करें, जीरा चटकाएँ और प्याज़ को सुनहरा भूरा होने तक भूनें।"
            ),
            localized(
                "Add ginger-garlic paste, tomato puree, red chilli, turmeric, and coriander powder. Cook until oil separates.",
                "अदरक-लहसुन पेस्ट, टमाटर प्यूरी और सभी सूखे मसाले डालकर तेल अलग होने तक भूनें।"
            ),
            localized(
                "Pour in boiled rajma along with its cooking liquid, lightly mash a few beans, and simmer for 15 minutes.",
                "उबले राजमा और उसका पानी मिलाएँ, कुछ दाने हल्के मसल दें और 15 मिनट धीमी आँच पर पकने दें।"
            ),
            localized(
                "Finish with garam masala and fresh coriander. Serve piping hot over steamed basmati rice.",
                "गरम मसाला और हरा धनिया डालकर गरमागरम बासमती चावल के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "hyderabadi_biryani",
        title = localized(en = "Hyderabadi Veg Dum Biryani", hi = "हैदराबादी वेज दम बिरयानी"),
        shortDescription = localized(
            en = "Fragrant saffron-layered basmati rice slow-cooked on dum with spiced vegetables and mint.",
            hi = "केसर, पुदीना और भुने प्याज़ की खुशबू से भरपूर शाही हैदराबादी वेज दम बिरयानी।"
        ),
        category = RecipeCategory.RICE_DISHES,
        state = IndianState.TELANGANA,
        imageRes = R.drawable.img_dish_biryani,
        prepTimeMinutes = 30,
        cookTimeMinutes = 35,
        servings = 4,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Aged Basmati Rice (soaked 30 min)", "बासमती चावल (30 मिनट भिगोए)"), localized("2 cups", "2 कप")),
            Ingredient(localized("Mixed Vegetables (carrot, beans, peas, paneer)", "मिश्रित सब्ज़ियाँ व पनीर"), localized("2.5 cups", "2.5 कप")),
            Ingredient(localized("Thick Yogurt", "गाढ़ा दही"), localized("3/4 cup", "3/4 कप")),
            Ingredient(localized("Crispy Fried Onions (Birista)", "तले हुए प्याज़ (बरिस्ता)"), localized("3/4 cup", "3/4 कप")),
            Ingredient(localized("Saffron soaked in Warm Milk", "गुनगुने दूध में भीगा केसर"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Fresh Mint & Coriander Leaves", "पुदीना व हरा धनिया"), localized("1/2 cup each", "1/2-1/2 कप")),
            Ingredient(localized("Biryani Masala & Whole Spices", "बिरयानी मसाला व खड़े मसाले"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Ghee", "देसी घी"), localized("3 tbsp", "3 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Marinate vegetables and paneer in yogurt, ginger-garlic paste, biryani masala, half the fried onions, mint, and salt.",
                "सब्ज़ियों और पनीर को दही, अदरक-लहसुन पेस्ट, बिरयानी मसाला, तले प्याज़ और पुदीने के साथ मैरिनेट करें।"
            ),
            localized(
                "Boil soaked basmati rice with bay leaf, cardamom, and cloves until 75% cooked, then drain.",
                "चावल को तेजपत्ता, इलायची और लौंग के साथ 75% पकने तक उबालकर पानी छान लें।"
            ),
            localized(
                "Spread marinated vegetables at the bottom of a heavy pot and layer the par-cooked rice evenly over it.",
                "भारी तले के बर्तन में मसालेदार सब्ज़ियाँ बिछाएँ और ऊपर से चावल की परत लगाएँ।"
            ),
            localized(
                "Top with saffron milk, remaining fried onions, mint leaves, and melted ghee.",
                "ऊपर से केसर वाला दूध, बचे हुए तले प्याज़, पुदीना और घी डालें।"
            ),
            localized(
                "Cover tightly and cook on very low dum heat for 20 minutes. Fluff gently and serve with cooling raita.",
                "ढक्कन बंद करके धीमी आँच पर 20 मिनट दम पकाएँ। हल्के से मिलाकर रायते के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "bisi_bele_bath",
        title = localized(en = "Karnataka Bisi Bele Bath", hi = "कर्नाटक बिसी बेले भात"),
        shortDescription = localized(
            en = "Comforting hot lentil-rice medley simmered with tamarind, vegetables, and aromatic spice blend.",
            hi = "दाल, चावल, इमली और सुगंधित मसालों से बना गरमागरम दक्षिण भारतीय व्यंजन।"
        ),
        category = RecipeCategory.RICE_DISHES,
        state = IndianState.KARNATAKA,
        imageRes = R.drawable.img_dish_bisi_bele_bath,
        prepTimeMinutes = 15,
        cookTimeMinutes = 30,
        servings = 4,
        ingredients = listOf(
            Ingredient(localized("Raw Rice", "चावल"), localized("1 cup", "1 कप")),
            Ingredient(localized("Toor Dal (split pigeon peas)", "अरहर (तूर) दाल"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Mixed Vegetables (beans, carrot, peas)", "मिश्रित सब्ज़ियाँ"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Tamarind Pulp", "इमली का गूदा"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Bisi Bele Bath Masala", "बिसी बेले भात मसाला"), localized("2.5 tbsp", "2.5 बड़े चम्मच")),
            Ingredient(localized("Jaggery", "गुड़"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Cashews & Mustard Seeds", "काजू और राई"), localized("2 tbsp + 1 tsp", "2 बड़े चम्मच + 1 छोटा चम्मच")),
            Ingredient(localized("Pure Ghee", "शुद्ध घी"), localized("3 tbsp", "3 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Pressure cook rice and toor dal together with 4.5 cups water until soft and mushy.",
                "चावल और तूर दाल को 4.5 कप पानी के साथ नरम होने तक प्रेशर कुक करें।"
            ),
            localized(
                "Boil chopped vegetables in water until tender, then stir in tamarind pulp, jaggery, turmeric, and salt.",
                "कटी सब्ज़ियों को उबालें और उसमें इमली का गूदा, गुड़, हल्दी व नमक मिलाएँ।"
            ),
            localized(
                "Combine cooked rice-dal with the vegetable mixture, add Bisi Bele Bath masala, and simmer to porridge consistency.",
                "पके चावल-दाल को सब्ज़ियों में मिलाएँ, मसाला डालें और 8 मिनट धीमी आँच पर पकाएँ।"
            ),
            localized(
                "In a small pan, heat ghee and fry mustard seeds, curry leaves, hing, and golden cashews.",
                "छोटे पैन में घी गरम करके राई, करी पत्ता, हींग और काजू सुनहरा भूनें।"
            ),
            localized(
                "Pour the aromatic ghee tempering over the hot Bisi Bele Bath and serve with crunchy boondi.",
                "गरमागरम बिसी बेले भात पर घी का तड़का डालें और बूंदी के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "paneer_butter_masala",
        title = localized(en = "Paneer Butter Masala", hi = "पनीर बटर मसाला"),
        shortDescription = localized(
            en = "Soft paneer cubes simmered in a velvety spiced tomato-cashew butter gravy.",
            hi = "मखमली टमाटर-काजू की मक्खन वाली ग्रेवी में पके नरम पनीर के टुकड़े।"
        ),
        category = RecipeCategory.DINNER,
        state = IndianState.UTTAR_PRADESH,
        imageRes = R.drawable.img_dish_curry,
        prepTimeMinutes = 15,
        cookTimeMinutes = 25,
        servings = 4,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Fresh Paneer (cubed)", "ताज़ा पनीर (टुकड़ों में)"), localized("250 g", "250 ग्राम")),
            Ingredient(localized("Ripe Tomatoes (chopped)", "पके टमाटर"), localized("4 large", "4 बड़े")),
            Ingredient(localized("Cashew Nuts (soaked)", "भिगोए हुए काजू"), localized("15-18", "15-18")),
            Ingredient(localized("Salted Butter", "मक्खन"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Fresh Cream", "ताज़ी क्रीम"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Kashmiri Red Chilli Powder", "कश्मीरी लाल मिर्च"), localized("1.5 tsp", "1.5 छोटा चम्मच")),
            Ingredient(localized("Kasuri Methi (dried fenugreek)", "कसूरी मेथी"), localized("1 tbsp", "1 बड़ा चम्मच")),
            Ingredient(localized("Ginger-Garlic Paste", "अदरक-लहसुन पेस्ट"), localized("1 tbsp", "1 बड़ा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Simmer chopped tomatoes, cashews, and ginger in 1/2 cup water for 10 minutes, cool, and blend into a silky puree.",
                "टमाटर, काजू और अदरक को पानी में 10 मिनट उबालें, ठंडा करके बारीक पीस लें।"
            ),
            localized(
                "Melt butter in a pan, saute ginger-garlic paste briefly, and stir in Kashmiri red chilli powder.",
                "कड़ाही में मक्खन पिघलाएँ, अदरक-लहसुन पेस्ट भूनें और कश्मीरी लाल मिर्च डालें।"
            ),
            localized(
                "Strain the tomato-cashew puree into the pan and cook for 8 minutes until thick and glossy.",
                "छनी हुई टमाटर-काजू प्यूरी डालें और गाढ़ी होने तक 8 मिनट पकाएँ।"
            ),
            localized(
                "Add paneer cubes, a pinch of sugar, salt, and garam masala, then simmer gently for 4 minutes.",
                "पनीर के टुकड़े, चुटकी भर चीनी, नमक और गरम मसाला डालकर 4 मिनट धीमी आँच पर पकाएँ।"
            ),
            localized(
                "Swirl in fresh cream and crushed kasuri methi. Serve hot with butter naan or jeera rice.",
                "ताज़ी क्रीम और भुनी कसूरी मेथी मिलाएँ। बटर नान या जीरा राइस के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "dal_baati_churma",
        title = localized(en = "Rajasthani Dal Baati Churma", hi = "राजस्थानी दाल बाटी चूरमा"),
        shortDescription = localized(
            en = "Ghee-soaked baked wheat baatis served with five-lentil panchmel dal and sweet nutty churma.",
            hi = "घी में डूबी सिकी हुई बाटी, पंचमेल दाल और मीठे मेवेदार चूरमे की शाही थाली।"
        ),
        category = RecipeCategory.DINNER,
        state = IndianState.RAJASTHAN,
        imageRes = R.drawable.img_dish_dal_baati_churma,
        prepTimeMinutes = 25,
        cookTimeMinutes = 40,
        servings = 4,
        ingredients = listOf(
            Ingredient(localized("Coarse Wheat Flour", "दरदरा गेहूँ का आटा"), localized("2 cups", "2 कप")),
            Ingredient(localized("Mixed Lentils (Toor, Moong, Chana, Urad, Masoor)", "पंचमेल दाल"), localized("1 cup", "1 कप")),
            Ingredient(localized("Pure Desi Ghee", "शुद्ध देसी घी"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Powdered Jaggery or Sugar (for Churma)", "गुड़ या पिसी चीनी (चूरमा)"), localized("1/3 cup", "1/3 कप")),
            Ingredient(localized("Cardamom Powder & Almonds", "इलायची पाउडर व बादाम"), localized("1/2 tsp + 2 tbsp", "1/2 छोटा चम्मच + 2 बड़े चम्मच")),
            Ingredient(localized("Cumin, Hing & Red Chilli (for Dal)", "जीरा, हींग व लाल मिर्च"), localized("1 tsp each", "1-1 छोटा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Knead coarse wheat flour with melted ghee, ajwain, and salt into a stiff dough and shape into round baatis.",
                "दरदरे आटे में घी, अजवाइन और नमक मिलाकर सख्त आटा गूँथें और गोल बाटियाँ बना लें।"
            ),
            localized(
                "Bake baatis in an oven (190°C for 30 min) or baati cooker until golden and cracked, then dip in warm desi ghee.",
                "बाटियों को ओवन या बाटी कुकर में सुनहरा व दरार आने तक सेकें और गरम घी में डुबोएँ।"
            ),
            localized(
                "Pressure cook mixed lentils with turmeric and salt, then temper with ghee, cumin, hing, ginger, and red chilli.",
                "पंचमेल दाल को हल्दी-नमक के साथ उबालकर घी, जीरा, हींग और लाल मिर्च का तड़का लगाएँ।"
            ),
            localized(
                "Crush 2 baked baatis coarsely and mix with jaggery, ghee, cardamom powder, and chopped almonds to make churma.",
                "दो बाटियों को मसलकर उसमें गुड़, घी, इलायची पाउडर और कटे बादाम मिलाकर चूरमा तैयार करें।"
            ),
            localized(
                "Plate the ghee-soaked baatis, steaming panchmel dal, and sweet churma together.",
                "गरम घी की बाटी, मसालेदार पंचमेल दाल और मीठे चूरमे को एक साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "kerala_appam_stew",
        title = localized(en = "Appam & Coconut Vegetable Stew", hi = "केरल अप्पम और कोकोनट स्टू"),
        shortDescription = localized(
            en = "Soft lacy-edged rice hoppers paired with delicate coconut-milk vegetable stew.",
            hi = "नारियल के दूध में बनी सुगंधित सब्ज़ियों के स्टू के साथ नरम और जालीदार अप्पम।"
        ),
        category = RecipeCategory.DINNER,
        state = IndianState.KERALA,
        imageRes = R.drawable.img_dish_appam_stew,
        prepTimeMinutes = 20,
        cookTimeMinutes = 25,
        servings = 4,
        ingredients = listOf(
            Ingredient(localized("Fermented Appam Batter", "अप्पम बैटर (खमीर उठा)"), localized("3 cups", "3 कप")),
            Ingredient(localized("Thick & Thin Coconut Milk", "गाढ़ा व पतला नारियल दूध"), localized("1 cup each", "1-1 कप")),
            Ingredient(localized("Mixed Vegetables (potato, carrot, beans, peas)", "मिश्रित सब्ज़ियाँ"), localized("2 cups", "2 कप")),
            Ingredient(localized("Whole Spices (cardamom, cloves, cinnamon)", "खड़े मसाले (इलायची, लौंग, दालचीनी)"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Black Peppercorns (crushed)", "कुटी काली मिर्च"), localized("1/2 tsp", "1/2 छोटा चम्मच")),
            Ingredient(localized("Coconut Oil & Curry Leaves", "नारियल तेल व करी पत्ता"), localized("2 tbsp + 10 leaves", "2 बड़े चम्मच + 10 पत्ते"))
        ),
        steps = listOf(
            localized(
                "Heat coconut oil in a pot, add whole spices, sliced onion, ginger, green chillies, and curry leaves.",
                "बर्तन में नारियल का तेल गरम करें और खड़े मसाले, प्याज़, अदरक, हरी मिर्च व करी पत्ता भूनें।"
            ),
            localized(
                "Add chopped vegetables and thin coconut milk; simmer covered for 10 minutes until vegetables are tender.",
                "सब्ज़ियाँ और पतला नारियल दूध डालकर ढक दें और 10 मिनट नरम होने तक पकाएँ।"
            ),
            localized(
                "Lower heat, stir in thick coconut milk and crushed black pepper, warm gently without boiling, and turn off.",
                "आँच धीमी करके गाढ़ा नारियल दूध और काली मिर्च मिलाएँ; उबाले बिना हल्का गरम करें।"
            ),
            localized(
                "Pour a ladle of appam batter into a hot appachatti pan and swirl to coat the sides thinly while keeping the center thick.",
                "गरम अप्पम पैन में बैटर डालें और गोल घुमाएँ ताकि किनारे पतले व बीच का हिस्सा मुलायम रहे।"
            ),
            localized(
                "Cover and cook 2 minutes until lacy golden edges form. Serve warm with creamy coconut stew.",
                "ढककर 2 मिनट पकाएँ जब तक किनारे सुनहरे जालीदार न हो जाएँ। नारियल स्टू के साथ परोसें।"
            )
        )
    )
)
