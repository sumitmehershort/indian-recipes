package com.example.data

import com.example.R
import com.example.localization.localized
import com.example.model.IndianState
import com.example.model.Ingredient
import com.example.model.Recipe
import com.example.model.RecipeCategory

internal val nonVegNorthAndWestRecipes: List<Recipe> = listOf(
    Recipe(
        id = "keema_pav",
        title = localized(en = "Mumbai Irani Keema Pav", hi = "मुंबई ईरानी कीमा पाव"),
        shortDescription = localized(
            en = "Richly spiced minced mutton sautéed with green peas and herbs, served with buttered pav.",
            hi = "हरे मटर और खुशबूदार मसालों में पका मुंबई का प्रसिद्ध कीमा और मक्खन वाला पाव।"
        ),
        category = RecipeCategory.BREAKFAST,
        state = IndianState.MAHARASHTRA,
        imageRes = R.drawable.img_dish_keema_pav,
        prepTimeMinutes = 15,
        cookTimeMinutes = 30,
        servings = 4,
        isVegetarian = false,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Minced Mutton (Keema)", "मटन कीमा"), localized("500 g", "500 ग्राम")),
            Ingredient(localized("Ladi Pav Buns", "लादी पाव"), localized("8 buns", "8 पाव")),
            Ingredient(localized("Green Peas (Matar)", "हरी मटर"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Onions & Tomatoes (finely chopped)", "बारीक कटा प्याज़ व टमाटर"), localized("2 each", "2-2")),
            Ingredient(localized("Ginger-Garlic & Green Chilli Paste", "अदरक-लहसुन व हरी मिर्च पेस्ट"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Garam Masala, Coriander & Turmeric", "गरम मसाला, धनिया व हल्दी"), localized("1 tbsp total", "1 बड़ा चम्मच")),
            Ingredient(localized("Butter & Fresh Lemon", "मक्खन व नींबू"), localized("3 tbsp + 1", "3 बड़े चम्मच + 1"))
        ),
        steps = listOf(
            localized(
                "Heat oil and butter in a heavy pan, add whole spices, and saute chopped onions until golden brown.",
                "पैन में तेल व मक्खन गरम करें, खड़े मसाले डालकर प्याज़ सुनहरा होने तक भूनें।"
            ),
            localized(
                "Add ginger-garlic-chilli paste and tomatoes, cooking until soft and aromatic.",
                "अदरक-लहसुन-मिर्च पेस्ट और टमाटर डालकर नरम होने तक पकाएँ।"
            ),
            localized(
                "Stir in minced mutton, turmeric, chilli powder, and coriander; sear on high heat for 6 minutes breaking lumps.",
                "कीमा, हल्दी, लाल मिर्च और धनिया पाउडर डालकर 6 मिनट तेज़ आँच पर भूनें।"
            ),
            localized(
                "Add green peas, 1/2 cup warm water, cover, and simmer 15 minutes until rich and tender; finish with garam masala and cilantro.",
                "हरी मटर और आधा कप पानी डालकर 15 मिनट ढककर पकाएँ, फिर गरम मसाला व धनिया मिलाएँ।"
            ),
            localized(
                "Toast split pav buns in butter on a tawa and serve hot alongside keema, sliced onions, and lemon.",
                "तवे पर मक्खन लगाकर पाव सेंकें और गरमागरम कीमा, प्याज़ व नींबू के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "butter_chicken",
        title = localized(en = "Punjabi Butter Chicken", hi = "पंजाबी बटर चिकन"),
        shortDescription = localized(
            en = "Char-grilled tandoori chicken simmered in a silky tomato, butter, cream, and kasuri methi gravy.",
            hi = "टमाटर, मक्खन, क्रीम और कसूरी मेथी की मखमली ग्रेवी में पका विश्वप्रसिद्ध बटर चिकन।"
        ),
        category = RecipeCategory.CHICKEN_RECIPES,
        state = IndianState.PUNJAB,
        imageRes = R.drawable.img_dish_butter_chicken,
        prepTimeMinutes = 30,
        cookTimeMinutes = 35,
        servings = 4,
        isVegetarian = false,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Boneless Chicken Thighs", "बोनलेस चिकन"), localized("600 g", "600 ग्राम")),
            Ingredient(localized("Thick Yogurt & Lemon Juice", "गाढ़ा दही व नींबू रस"), localized("1/2 cup + 1 tbsp", "1/2 कप + 1 बड़ा चम्मच")),
            Ingredient(localized("Ripe Tomatoes & Cashews", "पके टमाटर व काजू"), localized("5 large + 12", "5 बड़े + 12")),
            Ingredient(localized("Salted Butter", "मक्खन"), localized("4 tbsp", "4 बड़े चम्मच")),
            Ingredient(localized("Fresh Cream", "ताज़ी क्रीम"), localized("1/3 cup", "1/3 कप")),
            Ingredient(localized("Kashmiri Chilli & Kasuri Methi", "कश्मीरी मिर्च व कसूरी मेथी"), localized("2 tsp + 1 tbsp", "2 छोटे चम्मच + 1 बड़ा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Marinate chicken with yogurt, ginger-garlic, lemon juice, Kashmiri chilli, and salt for 30 minutes, then pan-roast until charred.",
                "चिकन को दही, अदरक-लहसुन, नींबू और मसालों में 30 मिनट मैरिनेट कर सुनहरा भून लें।"
            ),
            localized(
                "Simmer chopped tomatoes, cashews, cardamom, and ginger for 12 minutes, cool, and blend smooth.",
                "टमाटर, काजू, इलायची और अदरक को 12 मिनट उबालकर चिकना पेस्ट पीस लें।"
            ),
            localized(
                "Melt butter in a kadhai, strain in the tomato-cashew puree, add Kashmiri chilli and honey/sugar, and simmer 10 minutes.",
                "कड़ाही में मक्खन पिघलाकर छनी हुई प्यूरी डालें और 10 मिनट गाढ़ी होने तक पकाएँ।"
            ),
            localized(
                "Fold in roasted chicken pieces and simmer 6 minutes so the meat absorbs the buttery sauce.",
                "भुना हुआ चिकन डालकर 6 मिनट धीमी आँच पर पकने दें।"
            ),
            localized(
                "Swirl in fresh cream and crushed kasuri methi; serve hot with garlic naan.",
                "क्रीम और कसूरी मेथी मिलाएँ और गरमागरम गार्लिक नान के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "rogan_josh",
        title = localized(en = "Kashmiri Mutton Rogan Josh", hi = "कश्मीरी मटन रोगन जोश"),
        shortDescription = localized(
            en = "Slow-braised Kashmiri lamb curry vibrant with Kashmiri red chillies, fennel, dry ginger, and saffron.",
            hi = "कश्मीरी लाल मिर्च, सौंफ, सोंठ और केसर की सुगंध में धीमी आँच पर पका मटन रोगन जोश।"
        ),
        category = RecipeCategory.MUTTON_RECIPES,
        state = IndianState.JAMMU_KASHMIR,
        imageRes = R.drawable.img_dish_rogan_josh,
        prepTimeMinutes = 20,
        cookTimeMinutes = 50,
        servings = 4,
        isVegetarian = false,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Bone-in Mutton Pieces", "मटन के टुकड़े"), localized("750 g", "750 ग्राम")),
            Ingredient(localized("Mustard Oil", "सरसों का तेल"), localized("4 tbsp", "4 बड़े चम्मच")),
            Ingredient(localized("Kashmiri Red Chilli Powder", "कश्मीरी लाल मिर्च पाउडर"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Fennel Powder (Saunf) & Dry Ginger (Sonth)", "सौंफ व सोंठ पाउडर"), localized("1.5 tsp + 1 tsp", "1.5 + 1 छोटा चम्मच")),
            Ingredient(localized("Whisked Yogurt", "फेंटा दही"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Black Cardamom, Cloves & Saffron", "बड़ी इलायची, लौंग व केसर"), localized("3 + 4 + pinch", "3 + 4 + चुटकी"))
        ),
        steps = listOf(
            localized(
                "Heat mustard oil until lightly smoking, cool slightly, and fry black cardamom, cinnamon, cloves, and hing.",
                "सरसों का तेल अच्छी तरह गरम करके हल्का ठंडा करें और बड़ी इलायची, दालचीनी, लौंग व हींग भूनें।"
            ),
            localized(
                "Add mutton pieces and brown evenly on medium-high heat for 8-10 minutes.",
                "मटन के टुकड़े डालकर मध्यम-तेज़ आँच पर 8-10 मिनट सुनहरा भूनें।"
            ),
            localized(
                "Stir in whisked yogurt mixed with Kashmiri red chilli powder, fennel powder, dry ginger, and salt.",
                "फेंटा दही, कश्मीरी मिर्च, सौंफ, सोंठ और नमक मिलाकर धीमी आँच पर भूनें।"
            ),
            localized(
                "Pour 2 cups warm water, cover tightly, and simmer 35-40 minutes (or pressure cook 4 whistles) until tender.",
                "2 कप गरम पानी डालें और ढककर 35-40 मिनट धीमी आँच पर नरम होने तक पकाएँ।"
            ),
            localized(
                "Finish with saffron water and garam masala; serve piping hot with steamed basmati rice.",
                "केसर का पानी और गरम मसाला डालकर उबले चावल के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "goan_prawn_curry",
        title = localized(en = "Goan Prawn Curry (Hooman)", hi = "गोअन झींगा करी (हूमन)"),
        shortDescription = localized(
            en = "Coastal Goan prawns simmered in a tangy golden coconut, Kashmiri chili, and kokum gravy.",
            hi = "नारियल, कश्मीरी मिर्च, हल्दी और कोकम के खट्टे स्वाद में बनी प्रामाणिक गोअन झींगा करी।"
        ),
        category = RecipeCategory.PRAWNS_SEAFOOD,
        state = IndianState.GOA,
        imageRes = R.drawable.img_dish_goan_prawn_curry,
        prepTimeMinutes = 20,
        cookTimeMinutes = 20,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Cleaned & Deveined Prawns", "साफ़ किए झींगे"), localized("500 g", "500 ग्राम")),
            Ingredient(localized("Fresh Grated Coconut", "ताज़ा कसा नारियल"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Whole Kashmiri Red Chillies", "साबुत कश्मीरी लाल मिर्च"), localized("6-7", "6-7")),
            Ingredient(localized("Kokum Petals or Tamarind", "कोकम या इमली"), localized("4 petals", "4 टुकड़े")),
            Ingredient(localized("Onions & Slit Green Chillies", "प्याज़ व हरी मिर्च"), localized("1 large + 2", "1 बड़ा + 2")),
            Ingredient(localized("Turmeric, Coriander Seeds & Coconut Oil", "हल्दी, धनिया व नारियल तेल"), localized("1/2 tsp + 1 tbsp + 2 tbsp", "1/2 चम्मच + 1 चम्मच + 2 चम्मच"))
        ),
        steps = listOf(
            localized(
                "Rub prawns with turmeric and salt; rest 15 minutes.",
                "झींगों पर हल्दी और नमक लगाकर 15 मिनट मैरिनेट करें।"
            ),
            localized(
                "Grind grated coconut, Kashmiri chillies, coriander seeds, garlic, and tamarind with water into a velvety paste.",
                "नारियल, कश्मीरी मिर्च, धनिया बीज, लहसुन और इमली को पानी के साथ बारीक पीस लें।"
            ),
            localized(
                "Heat coconut oil in a clay pot, saute chopped onions and slit green chillies until translucent.",
                "मिट्टी की हांडी में नारियल तेल गरम कर प्याज़ और हरी मिर्च भूनें।"
            ),
            localized(
                "Pour in the coconut masala with 1.5 cups water and kokum petals; bring to a gentle simmer for 6 minutes.",
                "नारियल मसाला, 1.5 कप पानी और कोकम डालकर 6 मिनट धीमी आँच पर उबालें।"
            ),
            localized(
                "Gently drop in prawns and simmer just 4-5 minutes until pink and tender. Serve with steamed rice.",
                "झींगे डालकर केवल 4-5 मिनट पकाएँ जब तक गुलाबी न हो जाएँ। उबले चावल के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "tandoori_chicken",
        title = localized(en = "Chandigarh Healthy Tandoori Chicken", hi = "चंडीगढ़ तंदूरी चिकन"),
        shortDescription = localized(
            en = "High-protein yogurt-marinated chicken roasted until smoky and charred with lemon and mint.",
            hi = "दही और भुने मसालों में मैरिनेट करके तंदूर/ग्रिल में भूना प्रोटीन से भरपूर तंदूरी चिकन।"
        ),
        category = RecipeCategory.HEALTHY_FOOD,
        state = IndianState.CHANDIGARH,
        imageRes = R.drawable.img_dish_tandoori_chicken,
        prepTimeMinutes = 30,
        cookTimeMinutes = 25,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Skinless Chicken Legs & Thighs (scored)", "स्किनलेस चिकन लेग्स"), localized("800 g", "800 ग्राम")),
            Ingredient(localized("Hung Curd (thick yogurt)", "हंग कर्ड (गाढ़ा दही)"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Lemon Juice & Ginger-Garlic Paste", "नींबू रस व अदरक-लहसुन पेस्ट"), localized("2 tbsp each", "2-2 बड़े चम्मच")),
            Ingredient(localized("Kashmiri Chilli, Cumin & Garam Masala", "कश्मीरी मिर्च, जीरा व गरम मसाला"), localized("1 tbsp total", "1 बड़ा चम्मच")),
            Ingredient(localized("Mustard Oil & Chaat Masala", "सरसों तेल व चाट मसाला"), localized("1 tbsp + 1 tsp", "1 बड़ा चम्मच + 1 छोटा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Make deep slashes in chicken pieces and rub with lemon juice, 1 tsp chilli powder, and salt; rest 15 minutes.",
                "चिकन में गहरे कट लगाकर नींबू रस, लाल मिर्च और नमक मलें और 15 मिनट रखें।"
            ),
            localized(
                "Whisk hung curd, ginger-garlic paste, mustard oil, Kashmiri chilli, cumin, and garam masala; coat chicken and chill 2 hours.",
                "हंग कर्ड, अदरक-लहसुन, सरसों तेल और मसाले मिलाकर चिकन पर लगाएँ और 2 घंटे मैरिनेट करें।"
            ),
            localized(
                "Roast on a preheated grill/oven (220°C) or cast-iron skillet for 22-25 minutes, turning once.",
                "ओवन (220°C) या ग्रिल पैन पर 22-25 मिनट पलटते हुए अच्छी तरह सेकें।"
            ),
            localized(
                "Brush lightly with melted butter or oil during the final 3 minutes for smoky charred edges.",
                "आखिरी 3 मिनट में हल्का मक्खन या तेल लगाकर सुनहरे-भूरे निशान आने तक पकाएँ।"
            ),
            localized(
                "Sprinkle chaat masala and serve with onion rings, lemon wedges, and green mint chutney.",
                "चाट मसाला छिड़ककर प्याज़ के छल्लों, नींबू और पुदीना चटनी के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "egg_roast",
        title = localized(en = "Kerala Nadan Egg Roast", hi = "केरल नाडन एग रोस्ट"),
        shortDescription = localized(
            en = "Hard-boiled eggs coated in a deeply caramelized onion, tomato, curry leaf, and black pepper masala.",
            hi = "भुने प्याज़, टमाटर, करी पत्ते और काली मिर्च के गाढ़े मसाले में लिपटा केरल स्पेशल एग रोस्ट।"
        ),
        category = RecipeCategory.EGG_RECIPES,
        state = IndianState.KERALA,
        imageRes = R.drawable.img_dish_egg_roast,
        prepTimeMinutes = 15,
        cookTimeMinutes = 25,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Hard-Boiled Eggs (peeled & halved)", "उबले अंडे"), localized("6", "6")),
            Ingredient(localized("Onions (thinly sliced)", "पतला कटा प्याज़"), localized("3 large", "3 बड़े")),
            Ingredient(localized("Ripe Tomatoes (chopped)", "कटे टमाटर"), localized("2 medium", "2 मध्यम")),
            Ingredient(localized("Coconut Oil & Curry Leaves", "नारियल तेल व करी पत्ता"), localized("3 tbsp + 2 sprigs", "3 बड़े चम्मच + 2 डंठल")),
            Ingredient(localized("Freshly Crushed Black Pepper", "कुटी काली मिर्च"), localized("1.5 tsp", "1.5 छोटा चम्मच")),
            Ingredient(localized("Coriander, Chilli & Garam Masala", "धनिया, मिर्च व गरम मसाला"), localized("1 tbsp total", "1 बड़ा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Heat coconut oil in a heavy pan, splutter mustard seeds and curry leaves, and add thinly sliced onions with a pinch of salt.",
                "नारियल तेल में राई और करी पत्ता चटकाकर कटा प्याज़ और नमक डालें।"
            ),
            localized(
                "Saute onions slowly for 10-12 minutes until deep golden brown and caramelized.",
                "प्याज़ को धीमी-मध्यम आँच पर 10-12 मिनट गहरा सुनहरा होने तक भूनें।"
            ),
            localized(
                "Stir in minced ginger, garlic, green chillies, and chopped tomatoes until mushy.",
                "अदरक, लहसुन, हरी मिर्च और टमाटर डालकर नरम होने तक पकाएँ।"
            ),
            localized(
                "Add turmeric, chilli powder, coriander, garam masala, and crushed black pepper; cook until thick masala forms.",
                "हल्दी, मिर्च, धनिया, गरम मसाला और काली मिर्च डालकर गाढ़ा मसाला भून लें।"
            ),
            localized(
                "Gently coat halved boiled eggs in the masala for 3 minutes and serve warm with appam or parotta.",
                "उबले अंडों को मसाले में 3 मिनट लपेटें और अप्पम या परोठा के साथ गरमागरम परोसें।"
            )
        )
    ),
    Recipe(
        id = "chicken_biryani",
        title = localized(en = "Hyderabadi Chicken Dum Biryani", hi = "हैदराबादी चिकन दम बिरयानी"),
        shortDescription = localized(
            en = "Royal saffron basmati rice layered with yogurt-marinated spiced chicken, birista, and mint.",
            hi = "दही में मैरिनेट चिकन, केसर, तले प्याज़ और पुदीने की परतों से बनी शाही चिकन दम बिरयानी।"
        ),
        category = RecipeCategory.RICE_DISHES,
        state = IndianState.TELANGANA,
        imageRes = R.drawable.img_dish_chicken_biryani,
        prepTimeMinutes = 35,
        cookTimeMinutes = 40,
        servings = 5,
        isVegetarian = false,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Chicken Pieces (bone-in)", "चिकन के टुकड़े"), localized("750 g", "750 ग्राम")),
            Ingredient(localized("Aged Basmati Rice (soaked 30 min)", "बासमती चावल"), localized("2.5 cups", "2.5 कप")),
            Ingredient(localized("Thick Yogurt & Fried Onions (Birista)", "गाढ़ा दही व तले प्याज़"), localized("1 cup each", "1-1 कप")),
            Ingredient(localized("Saffron soaked in Warm Milk", "केसर वाला दूध"), localized("1/4 cup", "1/4 कप")),
            Ingredient(localized("Fresh Mint, Coriander & Ginger-Garlic", "पुदीना, धनिया व अदरक-लहसुन"), localized("1/2 cup + 2 tbsp", "1/2 कप + 2 बड़े चम्मच")),
            Ingredient(localized("Ghee, Shahi Jeera & Whole Spices", "घी, शाही जीरा व खड़े मसाले"), localized("4 tbsp + 1 tbsp", "4 बड़े चम्मच + 1 बड़ा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Marinate chicken in yogurt, ginger-garlic, red chilli, turmeric, biryani masala, half the birista, mint, and lemon juice for 1 hour.",
                "चिकन को दही, अदरक-लहसुन, मसाले, आधे तले प्याज़ और पुदीने में 1 घंटे मैरिनेट करें।"
            ),
            localized(
                "Boil basmati rice with shahi jeera, bay leaf, cardamom, and cloves until 70% cooked, then drain.",
                "चावल को खड़े मसालों के साथ 70% पकने तक उबालकर पानी छान लें।"
            ),
            localized(
                "Place marinated chicken in a heavy handi and layer the par-cooked rice evenly on top.",
                "भारी हांडी में मैरिनेट चिकन बिछाकर ऊपर से चावल की परत लगाएँ।"
            ),
            localized(
                "Drizzle saffron milk, melted ghee, remaining fried onions, and mint leaves.",
                "ऊपर से केसर दूध, घी, बचे तले प्याज़ और पुदीना पत्ते डालें।"
            ),
            localized(
                "Seal lid tightly and cook 5 minutes on medium then 25 minutes on very low dum heat; serve with raita.",
                "ढक्कन सील करके 5 मिनट मध्यम और 25 मिनट धीमी दम आँच पर पकाएँ; रायते के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "ladakhi_thukpa",
        title = localized(en = "Ladakhi Mutton Gyathuk", hi = "लद्दाखी मटन थुकपा"),
        shortDescription = localized(
            en = "Hearty high-altitude hand-pulled wheat noodles in slow-simmered spiced mutton bone broth.",
            hi = "पहाड़ी मसालों के साथ धीमी आँच पर पके मटन सूप और नूडल्स वाला गरमागरम लद्दाखी थुकपा।"
        ),
        category = RecipeCategory.DINNER,
        state = IndianState.LADAKH,
        imageRes = R.drawable.img_dish_ladakhi_thukpa,
        prepTimeMinutes = 25,
        cookTimeMinutes = 40,
        servings = 4,
        isVegetarian = false,
        ingredients = listOf(
            Ingredient(localized("Mutton Pieces (bone-in)", "मटन के टुकड़े"), localized("450 g", "450 ग्राम")),
            Ingredient(localized("Flat Wheat Noodles", "गेहूँ के नूडल्स"), localized("250 g", "250 ग्राम")),
            Ingredient(localized("Radish, Carrot & Spinach Leaves", "मूली, गाजर व पालक"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Garlic, Ginger & Spring Onions", "लहसुन, अदरक व हरा प्याज़"), localized("2 tbsp + 1/4 cup", "2 बड़े चम्मच + 1/4 कप")),
            Ingredient(localized("Sichuan Pepper (Timur) & Black Pepper", "टिमुर व काली मिर्च"), localized("1 tsp", "1 छोटा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Simmer mutton pieces with crushed ginger, garlic, onion, and 5 cups water for 30 minutes until tender and rich broth forms.",
                "मटन को अदरक, लहसुन, प्याज़ और 5 कप पानी के साथ 30 मिनट उबालकर गाढ़ा सूप तैयार करें।"
            ),
            localized(
                "Boil flat wheat noodles separately until al dente, drain, and rinse briefly.",
                "नूडल्स को अलग से उबालकर पानी छान लें।"
            ),
            localized(
                "Add sliced radish, carrots, turmeric, and timur pepper to the simmering mutton broth for 6 minutes.",
                "मटन सूप में कटी मूली, गाजर, हल्दी और काली मिर्च डालकर 6 मिनट पकाएँ।"
            ),
            localized(
                "Toss in spinach leaves and spring onions until wilted.",
                "पालक और हरा प्याज़ डालकर 2 मिनट पकाएँ।"
            ),
            localized(
                "Divide noodles into deep bowls and ladle piping hot mutton broth and tender meat over top.",
                "कटोरे में नूडल्स रखकर ऊपर से गरमागरम मटन सूप और टुकड़े परोसें।"
            )
        )
    )
)
