package com.example.data

import com.example.R
import com.example.localization.localized
import com.example.model.IndianState
import com.example.model.Ingredient
import com.example.model.Recipe
import com.example.model.RecipeCategory

internal val vegRegionalAndSpecialRecipes: List<Recipe> = listOf(
    Recipe(
        id = "gongura_pachadi",
        title = localized(en = "Andhra Gongura Pachadi", hi = "आंध्र गोंगुरा पचड़ी"),
        shortDescription = localized(
            en = "Tangy sorrel-leaf pickle chutney tempered with roasted red chillies, garlic, and sesame.",
            hi = "खट्टी गोंगुरा (अंबाड़ी) पत्तियों, लहसुन और भुनी लाल मिर्च से बनी आंध्र की प्रसिद्ध चटनी।"
        ),
        category = RecipeCategory.PICKLES_CHUTNEYS,
        state = IndianState.ANDHRA_PRADESH,
        imageRes = R.drawable.img_dish_gongura_pachadi,
        prepTimeMinutes = 15,
        cookTimeMinutes = 15,
        servings = 6,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Fresh Gongura (Sorrel) Leaves", "ताज़ा गोंगुरा पत्तियाँ"), localized("3 cups", "3 कप")),
            Ingredient(localized("Dried Red Chillies", "सूखी लाल मिर्च"), localized("8-10", "8-10")),
            Ingredient(localized("Coriander & Cumin Seeds", "साबुत धनिया व जीरा"), localized("1 tbsp + 1 tsp", "1 बड़ा चम्मच + 1 छोटा चम्मच")),
            Ingredient(localized("Garlic Cloves (crushed)", "लहसुन की कलियाँ"), localized("8", "8")),
            Ingredient(localized("Sesame Oil (Gingelly Oil)", "तिल का तेल"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Mustard Seeds, Curry Leaves & Hing", "राई, करी पत्ता व हींग"), localized("1 tsp + 10 leaves", "1 छोटा चम्मच + 10 पत्ते")),
            Ingredient(localized("Salt", "नमक"), localized("to taste", "स्वादानुसार"))
        ),
        steps = listOf(
            localized(
                "Wash and pat-dry gongura leaves completely so no moisture remains.",
                "गोंगुरा पत्तियों को अच्छी तरह धोकर कपड़े से पूरी तरह सुखा लें।"
            ),
            localized(
                "Dry-roast coriander seeds, cumin seeds, fenugreek seeds, and dried red chillies until aromatic, cool, and grind coarsely.",
                "साबुत धनिया, जीरा, मेथी दाना और सूखी लाल मिर्च को सूखा भूनकर दरदरा पीस लें।"
            ),
            localized(
                "Heat 1 tbsp sesame oil and saute gongura leaves on medium heat until wilted into a thick tangy mash.",
                "1 बड़ा चम्मच तिल के तेल में गोंगुरा की पत्तियाँ नरम और गाढ़ी होने तक भूनें।"
            ),
            localized(
                "Grind or mash cooked gongura with the roasted spice powder, half the garlic, and salt.",
                "पकी गोंगुरा में भुना मसाला, आधा लहसुन और नमक मिलाकर दरदरा पीस लें।"
            ),
            localized(
                "Heat remaining sesame oil, temper mustard seeds, remaining garlic, dried chilli, and curry leaves, and pour over the pachadi.",
                "बचे हुए तेल में राई, लहसुन, लाल मिर्च और करी पत्ते का तड़का लगाकर पचड़ी पर डालें और गरमागरम चावल-घी के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "ukadiche_modak",
        title = localized(en = "Maharashtrian Ukadiche Modak", hi = "महाराष्ट्रीयन उकडीचे मोदक"),
        shortDescription = localized(
            en = "Steamed rice-flour dumplings filled with sweet saffron-cardamom coconut and jaggery.",
            hi = "चावल के आटे की कोमल परत में नारियल और गुड़ के मीठे भरावन से बने पारंपरिक मोदक।"
        ),
        category = RecipeCategory.FESTIVAL_SPECIAL,
        state = IndianState.MAHARASHTRA,
        imageRes = R.drawable.img_dish_modak,
        prepTimeMinutes = 25,
        cookTimeMinutes = 20,
        servings = 6,
        isVegetarian = true,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Fine Rice Flour", "बारीक चावल का आटा"), localized("1 cup", "1 कप")),
            Ingredient(localized("Fresh Grated Coconut", "ताज़ा कसा नारियल"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Grated Organic Jaggery", "कद्दूकस किया गुड़"), localized("1 cup", "1 कप")),
            Ingredient(localized("Cardamom & Nutmeg Powder", "इलायची व जायफल पाउडर"), localized("1/2 tsp", "1/2 छोटा चम्मच")),
            Ingredient(localized("Pure Ghee", "शुद्ध घी"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Water & Pinch of Salt", "पानी व चुटकी भर नमक"), localized("1 cup", "1 कप"))
        ),
        steps = listOf(
            localized(
                "Cook grated coconut and jaggery together in a pan for 6-8 minutes until moist and thick; stir in cardamom, nutmeg, and 1 tsp ghee.",
                "कड़ाही में कसा नारियल और गुड़ को 6-8 मिनट गाढ़ा होने तक पकाएँ, फिर इलायची, जायफल और घी मिलाएँ।"
            ),
            localized(
                "Boil 1 cup water with 1 tsp ghee and a pinch of salt, stir in rice flour, cover, and rest 5 minutes off heat.",
                "1 कप पानी में घी व नमक डालकर उबालें, चावल का आटा मिलाएँ और ढककर 5 मिनट रखें।"
            ),
            localized(
                "Knead the warm rice dough with greased palms until completely smooth and pliable.",
                "हल्के गरम आटे को घी लगे हाथों से चिकना और मुलायम गूँथ लें।"
            ),
            localized(
                "Shape dough balls into thin bowls, add coconut-jaggery filling, pleat the edges neatly, and pinch the top peak.",
                "लोई की कटोरी बनाकर नारियल-गुड़ की भरावन रखें, किनारे मोड़कर मोदक का आकार दें।"
            ),
            localized(
                "Steam modaks over simmering water for 12 minutes until glossy, drizzle warm ghee, and serve.",
                "भाप में 12 मिनट पकाएँ जब तक चमकदार न दिखें। गरम घी डालकर परोसें।"
            )
        )
    ),
    Recipe(
        id = "kafuli",
        title = localized(en = "Uttarakhand Pahadi Kafuli", hi = "उत्तराखंड पहाड़ी काफुली"),
        shortDescription = localized(
            en = "Nourishing iron-rich spinach and fenugreek greens slow-cooked in a rustic Pahadi gravy.",
            hi = "पालक और मेथी के पत्तों से बनी उत्तराखंड की पारंपरिक व पौष्टिक पहाड़ी सब्ज़ी।"
        ),
        category = RecipeCategory.HEALTHY_FOOD,
        state = IndianState.UTTARAKHAND,
        imageRes = R.drawable.img_dish_kafuli,
        prepTimeMinutes = 15,
        cookTimeMinutes = 25,
        servings = 4,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Fresh Spinach (Palak)", "ताज़ा पालक"), localized("2 bunches", "2 गड्डी")),
            Ingredient(localized("Fresh Fenugreek (Methi) Leaves", "ताज़ी मेथी पत्तियाँ"), localized("1 small bunch", "1 छोटी गड्डी")),
            Ingredient(localized("Rice Flour (for thickening)", "चावल का आटा"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Mustard Oil", "सरसों का तेल"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Jakhya or Cumin Seeds & Hing", "जख्या या जीरा व हींग"), localized("1 tsp + pinch", "1 छोटा चम्मच + चुटकी")),
            Ingredient(localized("Ginger, Garlic & Green Chillies", "अदरक, लहसुन व हरी मिर्च"), localized("1 tbsp", "1 बड़ा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Blanch washed spinach and fenugreek leaves for 3 minutes, cool, and grind into a vibrant green paste.",
                "धुले पालक और मेथी को 3 मिनट उबालें, ठंडा करके हरी प्यूरी बना लें।"
            ),
            localized(
                "Heat mustard oil in an iron kadhai, crackle jakhya/cumin seeds and hing, and saute ginger, garlic, and green chillies.",
                "लोहे की कड़ाही में सरसों तेल गरम करें, जख्या/जीरा, हींग और अदरक-लहसुन-मिर्च भूनें।"
            ),
            localized(
                "Stir in the greens paste with turmeric, coriander powder, and salt, and simmer for 8 minutes.",
                "हरी प्यूरी, हल्दी, धनिया पाउडर और नमक डालकर 8 मिनट धीमी आँच पर पकाएँ।"
            ),
            localized(
                "Whisk rice flour with 1/2 cup water into a slurry and stir slowly into the simmering greens.",
                "चावल के आटे को पानी में घोलकर धीरे-धीरे साग में मिलाएँ।"
            ),
            localized(
                "Simmer 5 more minutes until creamy and serve hot with steamed hill rice.",
                "5 मिनट और पकाकर गाढ़ा करें और गरमागरम चावल के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "bajra_khichdi",
        title = localized(en = "Haryanvi Bajra Khichdi", hi = "हरियाणवी बाजरा खिचड़ी"),
        shortDescription = localized(
            en = "Wholesome crushed pearl millet and moong dal porridge finished with pure desi ghee.",
            hi = "कुटे हुए बाजरे और मूंग दाल से बनी पौष्टिक खिचड़ी, शुद्ध देसी घी के साथ।"
        ),
        category = RecipeCategory.HEALTHY_FOOD,
        state = IndianState.HARYANA,
        imageRes = R.drawable.img_dish_bajra_khichdi,
        prepTimeMinutes = 20,
        cookTimeMinutes = 30,
        servings = 4,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Pearl Millet (Bajra, coarsely crushed)", "दरदरा कुटा बाजरा"), localized("1 cup", "1 कप")),
            Ingredient(localized("Split Yellow Moong Dal", "पीली मूंग दाल"), localized("1/3 cup", "1/3 कप")),
            Ingredient(localized("Water", "पानी"), localized("4.5 cups", "4.5 कप")),
            Ingredient(localized("Cumin Seeds & Hing", "जीरा व हींग"), localized("1 tsp + pinch", "1 छोटा चम्मच + चुटकी")),
            Ingredient(localized("Pure Desi Ghee", "शुद्ध देसी घी"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Salt", "नमक"), localized("to taste", "स्वादानुसार"))
        ),
        steps = listOf(
            localized(
                "Sprinkle 2 tbsp water on whole bajra, pulse briefly in a grinder to remove husks and crack grains coarsely, and soak 20 minutes.",
                "बाजरे पर थोड़ा पानी छिड़ककर दरदरा कूटें, छिलका हटाकर 20 मिनट भिगो दें।"
            ),
            localized(
                "Heat 1 tbsp ghee in a pressure cooker, crackle cumin seeds and hing, and add drained bajra and washed moong dal.",
                "कुकर में घी गरम करें, जीरा व हींग चटकाएँ और भीगा बाजरा व मूंग दाल डालें।"
            ),
            localized(
                "Pour in 4.5 cups water and salt, stir well, and pressure cook for 4-5 whistles on medium-low heat.",
                "4.5 कप पानी और नमक डालकर मध्यम-धीमी आँच पर 4-5 सीटी आने तक पकाएँ।"
            ),
            localized(
                "Let pressure release naturally, mash gently to a velvety porridge texture.",
                "प्रेशर अपने आप निकलने दें और हल्के से मसलकर मुलायम कर लें।"
            ),
            localized(
                "Top generously with melted desi ghee and serve warm with spiced buttermilk or kadhi.",
                "ऊपर से शुद्ध देसी घी डालकर छाछ या कढ़ी के साथ गरमागरम परोसें।"
            )
        )
    ),
    Recipe(
        id = "faraa",
        title = localized(en = "Chhattisgarhi Faraa", hi = "छत्तीसगढ़ी फरा"),
        shortDescription = localized(
            en = "Oil-light steamed rice-flour dumplings tempered with sesame seeds, mustard, and curry leaves.",
            hi = "चावल के आटे से भाप में बने हल्के व स्वादिष्ट फरा, तिल और राई के तड़के के साथ।"
        ),
        category = RecipeCategory.SNACKS_STREET_FOOD,
        state = IndianState.CHHATTISGARH,
        imageRes = R.drawable.img_dish_faraa,
        prepTimeMinutes = 15,
        cookTimeMinutes = 20,
        servings = 4,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Rice Flour", "चावल का आटा"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Cooked Leftover Rice (optional, mashed)", "पके चावल (मसले हुए)"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("White Sesame Seeds", "सफेद तिल"), localized("1 tbsp", "1 बड़ा चम्मच")),
            Ingredient(localized("Mustard Seeds & Cumin", "राई व जीरा"), localized("1 tsp each", "1-1 छोटा चम्मच")),
            Ingredient(localized("Green Chillies & Curry Leaves", "हरी मिर्च व करी पत्ता"), localized("2 + 10 leaves", "2 + 10 पत्ते")),
            Ingredient(localized("Fresh Coriander & Oil", "हरा धनिया व तेल"), localized("2 tbsp each", "2-2 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Knead rice flour, mashed cooked rice, salt, and warm water into a soft, smooth dough.",
                "चावल के आटे, मसले चावल, नमक और गुनगुने पानी से नरम आटा गूँथ लें।"
            ),
            localized(
                "Pinch small portions and roll between palms into finger-sized tapered cylinders (faraa).",
                "छोटी लोई लेकर हथेलियों के बीच उँगली जैसे बेलनाकार फरा तैयार करें।"
            ),
            localized(
                "Steam the faraa in a greased steamer for 12-15 minutes until firm and cooked through.",
                "चिकनाई लगी छलनी में 12-15 मिनट भाप में पकाएँ।"
            ),
            localized(
                "Heat oil in a kadhai, crackle mustard seeds, cumin, sesame seeds, green chillies, and curry leaves.",
                "कड़ाही में तेल गरम करें और राई, जीरा, तिल, हरी मिर्च व करी पत्ता तड़काएँ।"
            ),
            localized(
                "Toss steamed faraa in the tempering for 2 minutes, garnish with coriander, and serve with tomato chutney.",
                "तैयार फरा को तड़के में 2 मिनट भूनें, धनिया सजाकर टमाटर चटनी के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "chana_madra",
        title = localized(en = "Himachali Chana Madra", hi = "हिमाचली चना मदरा"),
        shortDescription = localized(
            en = "Creamy Himachali dham specialty of chickpeas simmered in spiced yogurt, ghee, and raisins.",
            hi = "दही, देसी घी, काजू-किशमिश और खड़े मसालों में पका हिमाचल का प्रसिद्ध चना मदरा।"
        ),
        category = RecipeCategory.LUNCH,
        state = IndianState.HIMACHAL_PRADESH,
        imageRes = R.drawable.img_dish_chana_madra,
        prepTimeMinutes = 20,
        cookTimeMinutes = 30,
        servings = 4,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Kabuli Chana (soaked & boiled)", "काबुली चना (उबला हुआ)"), localized("2 cups", "2 कप")),
            Ingredient(localized("Thick Fresh Yogurt (whisked)", "गाढ़ा फेंटा दही"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Pure Desi Ghee", "शुद्ध देसी घी"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Black Cardamom, Cloves & Cinnamon", "बड़ी इलायची, लौंग व दालचीनी"), localized("2 + 3 + 1 inch", "2 + 3 + 1 इंच")),
            Ingredient(localized("Cashews, Raisins & Desiccated Coconut", "काजू, किशमिश व नारियल बूरा"), localized("2 tbsp each", "2-2 बड़े चम्मच")),
            Ingredient(localized("Turmeric, Coriander & Fennel Powder", "हल्दी, धनिया व सौंफ पाउडर"), localized("1 tsp each", "1-1 छोटा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Heat desi ghee in a heavy pot and add whole spices (black cardamom, cinnamon, cloves, bay leaf) until fragrant.",
                "भारी बर्तन में घी गरम करें और बड़ी इलायची, दालचीनी, लौंग व तेजपत्ता भूनें।"
            ),
            localized(
                "Lower heat completely, add whisked yogurt slowly while stirring continuously so it does not curdle.",
                "आँच धीमी करके फेंटा हुआ दही लगातार चलाते हुए मिलाएँ ताकि दही फटे नहीं।"
            ),
            localized(
                "Add turmeric, coriander powder, fennel powder, and cook gently on medium-low until ghee glistens on top.",
                "हल्दी, धनिया और सौंफ पाउडर डालकर धीमी आँच पर घी छोड़ने तक पकाएँ।"
            ),
            localized(
                "Stir in boiled chickpeas, cashews, raisins, coconut, and salt; simmer 10 minutes to absorb flavors.",
                "उबले चने, काजू, किशमिश, नारियल और नमक मिलाकर 10 मिनट धीमी आँच पर पकने दें।"
            ),
            localized(
                "Serve warm with steamed basmati rice as part of a traditional Himachali meal.",
                "गरमागरम बासमती चावल के साथ पारंपरिक हिमाचली मदरा परोसें।"
            )
        )
    ),
    Recipe(
        id = "dhuska",
        title = localized(en = "Jharkhand Crispy Dhuska", hi = "झारखंड कुरकुरा धुस्का"),
        shortDescription = localized(
            en = "Puffed golden-fried fermented rice and lentil fritters served with spicy potato-chana curry.",
            hi = "चावल, चना दाल और उड़द दाल से बना फूला हुआ सुनहरा धुस्का, आलू-चना सब्ज़ी के साथ।"
        ),
        category = RecipeCategory.BREAKFAST,
        state = IndianState.JHARKHAND,
        imageRes = R.drawable.img_dish_dhuska,
        prepTimeMinutes = 25,
        cookTimeMinutes = 20,
        servings = 4,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Raw Rice (soaked 4 hours)", "कच्चा चावल (4 घंटे भीगा)"), localized("1 cup", "1 कप")),
            Ingredient(localized("Chana Dal (soaked 4 hours)", "चना दाल (4 घंटे भीगी)"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Urad Dal (soaked 4 hours)", "उड़द दाल (4 घंटे भीगी)"), localized("1/4 cup", "1/4 कप")),
            Ingredient(localized("Ginger, Green Chillies & Cumin", "अदरक, हरी मिर्च व जीरा"), localized("1 tbsp + 1 tsp", "1 बड़ा चम्मच + 1 छोटा चम्मच")),
            Ingredient(localized("Turmeric & Hing", "हल्दी व हींग"), localized("1/4 tsp each", "1/4-1/4 छोटा चम्मच")),
            Ingredient(localized("Oil (for frying)", "तेल (तलने के लिए)"), localized("as needed", "आवश्यकतानुसार"))
        ),
        steps = listOf(
            localized(
                "Grind soaked rice, chana dal, urad dal, ginger, and green chillies into a smooth pouring batter; ferment 2-3 hours.",
                "भीगे चावल, चना दाल, उड़द दाल, अदरक और हरी मिर्च को बारीक पीसकर 2-3 घंटे खमीर उठने दें।"
            ),
            localized(
                "Mix in cumin seeds, turmeric, hing, chopped coriander, and salt just before frying.",
                "तलने से पहले बैटर में जीरा, हल्दी, हींग, हरा धनिया और नमक मिलाएँ।"
            ),
            localized(
                "Heat oil on medium flame and pour a ladleful of batter gently into the center of the oil.",
                "मध्यम आँच पर तेल गरम करें और एक करछी घोल बीच में डालें।"
            ),
            localized(
                "Splash hot oil lightly on top so the dhuska puffs up like a golden disc, then flip and fry crisp.",
                "ऊपर से हल्का गरम तेल डालकर फुलाएँ, पलटकर दोनों तरफ से सुनहरा व कुरकुरा तल लें।"
            ),
            localized(
                "Drain and serve hot with black chickpea-potato curry or mint chutney.",
                "तेल छानकर गरमागरम आलू-चना सब्ज़ी या हरी चटनी के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "chamthong",
        title = localized(en = "Manipuri Kangshoi (Chamthong)", hi = "मणिपुरी चामथोंग (कांगशोई)"),
        shortDescription = localized(
            en = "Oil-free fragrant Manipuri seasonal vegetable stew infused with ginger, chives, and basil.",
            hi = "बिना तेल के ताज़ी सब्ज़ियों, अदरक और जड़ी-बूटियों से बना हल्का व सेहतमंद मणिपुरी सूप।"
        ),
        category = RecipeCategory.HEALTHY_FOOD,
        state = IndianState.MANIPUR,
        imageRes = R.drawable.img_dish_chamthong,
        prepTimeMinutes = 15,
        cookTimeMinutes = 20,
        servings = 4,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Mixed Seasonal Vegetables (squash, carrot, beans, peas)", "मौसमी सब्ज़ियाँ"), localized("3 cups", "3 कप")),
            Ingredient(localized("Sliced Onions & Garlic Chives", "कटा प्याज़ व लहसुन पत्ते"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Crushed Fresh Ginger", "कुटा ताज़ा अदरक"), localized("1 tbsp", "1 बड़ा चम्मच")),
            Ingredient(localized("Maroi Nakuppi (or Spring Onion Greens)", "हरा प्याज़ / चाइव्स"), localized("1/3 cup", "1/3 कप")),
            Ingredient(localized("Whole Green Chillies", "साबुत हरी मिर्च"), localized("2-3", "2-3")),
            Ingredient(localized("Water & Salt", "पानी व नमक"), localized("3.5 cups", "3.5 कप"))
        ),
        steps = listOf(
            localized(
                "Bring 3.5 cups water to a gentle boil in a pot with sliced onions, crushed ginger, and salt.",
                "बर्तन में 3.5 कप पानी में प्याज़, कुटा अदरक और नमक डालकर उबालें।"
            ),
            localized(
                "Add firmer vegetables like potato, carrot, and squash first and simmer covered for 8 minutes.",
                "आलू, गाजर और लौकी जैसी सख्त सब्ज़ियाँ डालकर ढककर 8 मिनट पकाएँ।"
            ),
            localized(
                "Toss in green beans, peas, spinach or cabbage, and whole green chillies; simmer 6 more minutes.",
                "बीन्स, मटर, पत्तागोभी और हरी मिर्च डालकर 6 मिनट और पकाएँ।"
            ),
            localized(
                "Stir in fresh garlic chives/spring onion greens and turn off the heat to preserve fresh aroma.",
                "ताज़े हरे प्याज़/चाइव्स डालें और सुगंध बनाए रखने के लिए गैस बंद कर दें।"
            ),
            localized(
                "Ladle into warm bowls and enjoy as a nourishing oil-free stew with steamed rice.",
                "गरमागरम कटोरे में परोसें और उबले चावल के साथ इसका आनंद लें।"
            )
        )
    ),
    Recipe(
        id = "mizo_bai",
        title = localized(en = "Mizoram Traditional Veg Bai", hi = "मिज़ोरम पारंपरिक वेज बाई"),
        shortDescription = localized(
            en = "Comforting boiled medley of greens, bamboo shoots, beans, and rice starch from Mizoram.",
            hi = "मिज़ोरम की सादी और स्वादिष्ट सब्ज़ियों, साग व बाँस के अंकुर की पारंपरिक डिश।"
        ),
        category = RecipeCategory.REGIONAL_SPECIAL,
        state = IndianState.MIZORAM,
        imageRes = R.drawable.img_dish_mizo_bai,
        prepTimeMinutes = 15,
        cookTimeMinutes = 20,
        servings = 4,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Mustard Greens & Spinach (chopped)", "सरसों व पालक के पत्ते"), localized("3 cups", "3 कप")),
            Ingredient(localized("French Beans & Zucchini/Pumpkin", "बीन्स और कद्दू/तोरी"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Tender Bamboo Shoots (sliced)", "बाँस के अंकुर (कटे हुए)"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Crushed Green Chillies & Garlic", "कुटी हरी मिर्च व लहसुन"), localized("1 tbsp", "1 बड़ा चम्मच")),
            Ingredient(localized("Rice Flour or Mashed Rice (for silky broth)", "चावल का आटा"), localized("1 tbsp", "1 बड़ा चम्मच")),
            Ingredient(localized("Salt", "नमक"), localized("to taste", "स्वादानुसार"))
        ),
        steps = listOf(
            localized(
                "Bring 3 cups water to a boil in a saucepan with crushed garlic, green chillies, and salt.",
                "सॉसपैन में 3 कप पानी में लहसुन, हरी मिर्च और नमक डालकर उबालें।"
            ),
            localized(
                "Add beans, diced pumpkin, and sliced bamboo shoots; simmer for 10 minutes until tender.",
                "बीन्स, कद्दू और बाँस के अंकुर डालकर 10 मिनट नरम होने तक पकाएँ।"
            ),
            localized(
                "Fold in chopped mustard greens and spinach and cook for 4 minutes.",
                "कटे हुए सरसों व पालक के पत्ते डालकर 4 मिनट पकाएँ।"
            ),
            localized(
                "Stir in rice flour mixed with 3 tbsp water so the broth turns lightly creamy and velvety.",
                "पानी में घुला चावल का आटा डालकर सूप को हल्का गाढ़ा व रेशमी बना लें।"
            ),
            localized(
                "Serve steaming hot alongside plain steamed rice.",
                "सादे गरम चावल के साथ भाप उड़ता मिज़ो बाई परोसें।"
            )
        )
    ),
    Recipe(
        id = "bhutte_ka_kees",
        title = localized(en = "Indori Bhutte Ka Kees", hi = "इंदौरी भुट्टे का कीस"),
        shortDescription = localized(
            en = "Grated sweet corn sautéed in ghee, milk, green chillies, coconut, and tangy lemon.",
            hi = "दूध, घी, हरी मिर्च, नारियल और नींबू के स्वाद वाला इंदौर का प्रसिद्ध भुट्टे का कीस।"
        ),
        category = RecipeCategory.SNACKS_STREET_FOOD,
        state = IndianState.MADHYA_PRADESH,
        imageRes = R.drawable.img_dish_bhutte_ka_kees,
        prepTimeMinutes = 15,
        cookTimeMinutes = 18,
        servings = 3,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Fresh Sweet Corn (grated)", "ताज़ा भुट्टा (कद्दूकस किया)"), localized("2 cups", "2 कप")),
            Ingredient(localized("Warm Milk", "गुनगुना दूध"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Pure Ghee", "शुद्ध घी"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Mustard Seeds, Cumin & Fennel", "राई, जीरा व सौंफ"), localized("1/2 tsp each", "1/2-1/2 छोटा चम्मच")),
            Ingredient(localized("Fresh Grated Coconut & Coriander", "कसा नारियल व हरा धनिया"), localized("2 tbsp each", "2-2 बड़े चम्मच")),
            Ingredient(localized("Turmeric, Sugar & Lemon Juice", "हल्दी, चीनी व नींबू रस"), localized("1/4 tsp + 1 tsp + 1 tbsp", "1/4 चम्मच + 1 चम्मच + 1 बड़ा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Heat ghee in a non-stick pan, crackle mustard seeds, cumin, fennel, hing, ginger, and green chillies.",
                "पैन में घी गरम करें, राई, जीरा, सौंफ, हींग, अदरक और हरी मिर्च भूनें।"
            ),
            localized(
                "Add grated sweet corn and turmeric, saute on medium-low heat for 7-8 minutes stirring regularly.",
                "कद्दूकस भुट्टा और हल्दी डालें, लगातार चलाते हुए 7-8 मिनट भूनें।"
            ),
            localized(
                "Pour in milk, salt, and a pinch of sugar; cover and cook 5 minutes until soft and fragrant.",
                "दूध, नमक और चुटकी भर चीनी डालकर ढकें और 5 मिनट नरम होने तक पकाएँ।"
            ),
            localized(
                "Turn off heat and stir in fresh lemon juice, grated coconut, and chopped coriander.",
                "गैस बंद करके नींबू का रस, कसा नारियल और हरा धनिया मिलाएँ।"
            ),
            localized(
                "Top with crunchy Indori sev and serve warm as a monsoon street favorite.",
                "ऊपर से इंदौरी सेव डालकर गरमागरम परोसें।"
            )
        )
    ),
    Recipe(
        id = "ubadiyu",
        title = localized(en = "Daman & Valsad Ubadiyu", hi = "दमन और वलसाड उबाड़ियू"),
        shortDescription = localized(
            en = "Winter earthen-pot roasted medley of surti papdi, purple yam, baby potatoes, and carom herbs.",
            hi = "मिट्टी के मटके में सुरती पापड़ी, रतालू और अजवाइन की पत्तियों के साथ भुना पारंपरिक उबाड़ियू।"
        ),
        category = RecipeCategory.REGIONAL_SPECIAL,
        state = IndianState.DADRA_NAGAR_HAVELI_DAMAN_DIU,
        imageRes = R.drawable.img_dish_ubadiyu,
        prepTimeMinutes = 25,
        cookTimeMinutes = 35,
        servings = 4,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Surti Papdi & Valor Beans", "सुरती पापड़ी और वालोर"), localized("2 cups", "2 कप")),
            Ingredient(localized("Baby Potatoes & Purple Yam (Ratalu)", "छोटे आलू और रतालू"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Sweet Potatoes (cubed)", "शकरकंद"), localized("1 cup", "1 कप")),
            Ingredient(localized("Green Garlic, Coriander & Ajwain Leaves Paste", "हरा लहसुन, धनिया व अजवाइन पत्ता पेस्ट"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Sesame Oil & Ajwain Seeds", "तिल का तेल व अजवाइन"), localized("3 tbsp + 1 tsp", "3 बड़े चम्मच + 1 छोटा चम्मच")),
            Ingredient(localized("Turmeric & Salt", "हल्दी व नमक"), localized("1/2 tsp + taste", "1/2 छोटा चम्मच + स्वादानुसार"))
        ),
        steps = listOf(
            localized(
                "Blend green garlic, fresh coriander, green chillies, ginger, ajwain seeds, lemon juice, and salt into a vibrant green masala.",
                "हरा लहसुन, धनिया, हरी मिर्च, अदरक, अजवाइन, नींबू रस और नमक पीसकर हरा मसाला बनाएँ।"
            ),
            localized(
                "Toss papdi beans, baby potatoes, purple yam, and sweet potatoes with green masala and sesame oil.",
                "पापड़ी, छोटे आलू, रतालू और शकरकंद में हरा मसाला और तेल अच्छी तरह लपेटें।"
            ),
            localized(
                "Line a heavy clay pot or thick pressure cooker (without whistle) with kalhar/banana leaves.",
                "मिट्टी की हांडी या भारी बर्तन में केले के पत्ते या कालर के पत्ते बिछाएँ।"
            ),
            localized(
                "Pack the spiced vegetables inside, seal with leaves and lid, and slow-roast on low heat for 30-35 minutes, shaking occasionally.",
                "मसालेदार सब्ज़ियाँ भरकर ऊपर से पत्ते व ढक्कन लगाएँ और धीमी आँच पर 30-35 मिनट भूनें।"
            ),
            localized(
                "Serve smoky hot Ubadiyu with green chutney and chilled buttermilk.",
                "धुएँ की खुशबू वाले गरमागरम उबाड़ियू को हरी चटनी और छाछ के साथ परोसें।"
            )
        )
    ),
    Recipe(
        id = "kahwa",
        title = localized(en = "Kashmiri Saffron Kahwa", hi = "कश्मीरी केसर कहवा"),
        shortDescription = localized(
            en = "Golden aromatic green tea brewed with Kashmiri saffron, cardamom, cinnamon, and crushed almonds.",
            hi = "केसर, इलायची, दालचीनी और कटे बादाम के साथ उबाली गई कश्मीरी कहवा चाय।"
        ),
        category = RecipeCategory.DRINKS,
        state = IndianState.JAMMU_KASHMIR,
        imageRes = R.drawable.img_dish_kahwa,
        prepTimeMinutes = 5,
        cookTimeMinutes = 10,
        servings = 2,
        isVegetarian = true,
        ingredients = listOf(
            Ingredient(localized("Water", "पानी"), localized("2.5 cups", "2.5 कप")),
            Ingredient(localized("Kashmiri Green Tea Leaves", "कश्मीरी ग्रीन टी पत्ती"), localized("1.5 tsp", "1.5 छोटा चम्मच")),
            Ingredient(localized("Saffron Strands (Kesar)", "केसर के रेशे"), localized("10-12 strands", "10-12 रेशे")),
            Ingredient(localized("Green Cardamom & Cinnamon Stick", "हरी इलायची व दालचीनी"), localized("3 pods + 1 inch", "3 + 1 इंच")),
            Ingredient(localized("Slivered Almonds", "बारीक कटे बादाम"), localized("1 tbsp", "1 बड़ा चम्मच")),
            Ingredient(localized("Honey or Sugar", "शहद या चीनी"), localized("2 tsp", "2 छोटे चम्मच"))
        ),
        steps = listOf(
            localized(
                "Boil water in a samovar or saucepan with crushed cardamom pods, cinnamon stick, and honey/sugar for 4 minutes.",
                "पानी में कुटी इलायची, दालचीनी और चीनी/शहद डालकर 4 मिनट उबालें।"
            ),
            localized(
                "Turn heat to very low, add Kashmiri green tea leaves, cover, and steep for 2 minutes without boiling.",
                "आँच बिल्कुल धीमी करें, कश्मीरी चाय पत्ती डालकर ढकें और 2 मिनट दम होने दें।"
            ),
            localized(
                "Soak saffron strands in 1 tbsp warm brewed tea so the golden color blooms.",
                "1 बड़े चम्मच गरम चाय में केसर के रेशे भिगो दें।"
            ),
            localized(
                "Place slivered almonds in warm cups, strain the fragrant kahwa over them, and stir in saffron infusion.",
                "कप में कटे बादाम डालें, सुगंधित कहवा छानें और केसर वाला मिश्रण मिलाएँ।"
            ),
            localized(
                "Serve piping hot to warm the senses.",
                "सुगंधित कश्मीरी कहवा गरमागरम परोसें।"
            )
        )
    ),
    Recipe(
        id = "chole_bhature",
        title = localized(en = "Old Delhi Chole Bhature", hi = "पुरानी दिल्ली छोले भटूरे"),
        shortDescription = localized(
            en = "Fluffy puffed fermented-dough bhature paired with rich tea-darkened spiced Punjabi chole.",
            hi = "फूले हुए नरम भटूरों के साथ मसालेदार और गाढ़े पुरानी दिल्ली स्टाइल छोले।"
        ),
        category = RecipeCategory.BREADS,
        state = IndianState.DELHI,
        imageRes = R.drawable.img_dish_chole_bhature,
        prepTimeMinutes = 30,
        cookTimeMinutes = 35,
        servings = 4,
        isVegetarian = true,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("All-Purpose Flour (Maida) & Sooji", "मैदा व सूजी"), localized("2 cups + 2 tbsp", "2 कप + 2 बड़े चम्मच")),
            Ingredient(localized("Yogurt (for Bhature dough)", "दही (भटूरे के लिए)"), localized("1/3 cup", "1/3 कप")),
            Ingredient(localized("Kabuli Chana (soaked overnight)", "काबुली चना (रात भर भीगा)"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Tea Bag (for dark chole color)", "टी बैग (रंग के लिए)"), localized("1", "1")),
            Ingredient(localized("Onions, Tomatoes & Ginger-Garlic", "प्याज़, टमाटर व अदरक-लहसुन"), localized("2 each", "2-2")),
            Ingredient(localized("Chole Masala & Anardana Powder", "छोले मसाला व अनारदाना"), localized("2 tbsp + 1 tsp", "2 बड़े चम्मच + 1 छोटा चम्मच"))
        ),
        steps = listOf(
            localized(
                "Knead maida, sooji, yogurt, sugar, baking powder, and warm water into a soft dough; rest covered for 2 hours.",
                "मैदा, सूजी, दही, बेकिंग पाउडर और गुनगुने पानी से नरम आटा गूँथकर 2 घंटे ढककर रखें।"
            ),
            localized(
                "Pressure cook soaked chickpeas with salt, bay leaf, and 1 tea bag for 5 whistles until tender.",
                "भीगे चने को नमक, तेजपत्ता और 1 टी बैग के साथ 5 सीटी तक उबाल लें।"
            ),
            localized(
                "Cook onion-ginger-garlic paste, tomato puree, chole masala, and anardana in oil, then simmer boiled chole for 15 minutes.",
                "तेल में प्याज़, अदरक-लहसुन, टमाटर प्यूरी और छोले मसाला भूनकर उबले छोले 15 मिनट पकाएँ।"
            ),
            localized(
                "Roll rested dough balls into thick ovals and deep fry in hot oil, pressing gently so each bhatura puffs fully.",
                "लोई बेलकर गरम तेल में डालें और हल्का दबाते हुए दोनों तरफ सुनहरा फुलाएँ।"
            ),
            localized(
                "Serve piping hot chole bhature with pickled onions, green chilli, and mint chutney.",
                "सिरके वाले प्याज़, हरी मिर्च और चटनी के साथ गरमागरम छोले भटूरे परोसें।"
            )
        )
    )
)
