package com.example.data

import com.example.R
import com.example.localization.localized
import com.example.model.IndianState
import com.example.model.Ingredient
import com.example.model.Recipe
import com.example.model.RecipeCategory

internal val sweetsAndDrinksRecipes: List<Recipe> = listOf(
    Recipe(
        id = "gulab_jamun",
        title = localized(en = "Classic Gulab Jamun", hi = "शाही गुलाब जामुन"),
        shortDescription = localized(
            en = "Melt-in-mouth khoya dumplings soaked in warm cardamom-rose sugar syrup.",
            hi = "इलायची और गुलाब जल की चाशनी में डूबे नरम व रसीले खोया गुलाब जामुन।"
        ),
        category = RecipeCategory.SWEETS_DESSERTS,
        state = IndianState.UTTAR_PRADESH,
        imageRes = R.drawable.img_dish_gulab_jamun,
        prepTimeMinutes = 20,
        cookTimeMinutes = 25,
        servings = 6,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Fresh Khoya / Mawa (grated)", "ताज़ा खोया / मावा"), localized("250 g", "250 ग्राम")),
            Ingredient(localized("All-Purpose Flour (Maida)", "मैदा"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Sugar", "चीनी"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Water", "पानी"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Green Cardamom Powder", "हरी इलायची पाउडर"), localized("1/2 tsp", "1/2 छोटा चम्मच")),
            Ingredient(localized("Rose Water & Saffron Strands", "गुलाब जल व केसर"), localized("1 tsp + pinch", "1 छोटा चम्मच + चुटकी भर")),
            Ingredient(localized("Ghee (for slow frying)", "घी (तलने के लिए)"), localized("as needed", "आवश्यकतानुसार"))
        ),
        steps = listOf(
            localized(
                "Boil sugar, water, crushed cardamom, saffron, and rose water for 6-7 minutes to make a slightly sticky syrup. Keep warm.",
                "चीनी, पानी, इलायची, केसर और गुलाब जल को 6-7 मिनट उबालकर हल्की चिपचिपी चाशनी बनाएँ।"
            ),
            localized(
                "Knead grated khoya with maida and a pinch of baking powder gently for 5 minutes until smooth and crack-free.",
                "खोया में मैदा और चुटकी भर बेकिंग पाउडर मिलाकर 5 मिनट चिकना व मुलायम गूँथें।"
            ),
            localized(
                "Shape into smooth small balls without any surface cracks.",
                "बिना किसी दरार के छोटे और चिकने गोल जामुन बना लें।"
            ),
            localized(
                "Fry in warm (not hot) ghee on low heat, swirling the ghee gently until evenly deep golden brown.",
                "धीमी आँच पर हल्के गरम घी में घुमाते हुए गहरा सुनहरा भूरा होने तक तलें।"
            ),
            localized(
                "Transfer warm jamuns directly into warm syrup and soak for at least 1 hour before serving with pistachios.",
                "तले हुए गरम जामुन को गुनगुनी चाशनी में डालकर 1 घंटे भिगोएँ और पिस्ता से सजाकर परोसें।"
            )
        )
    ),
    Recipe(
        id = "chhena_poda",
        title = localized(en = "Odisha Chhena Poda", hi = "ओडिशा छेना पोड़ा"),
        shortDescription = localized(
            en = "Caramelized baked cottage cheese cake flavored with cardamom, ghee, and roasted cashews.",
            hi = "ओडिशा की प्रसिद्ध भुनी हुई छेने की मिठाई, इलायची और काजू-किशमिश के स्वाद के साथ।"
        ),
        category = RecipeCategory.SWEETS_DESSERTS,
        state = IndianState.ODISHA,
        imageRes = R.drawable.img_dish_chhena_poda,
        prepTimeMinutes = 20,
        cookTimeMinutes = 40,
        servings = 6,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Fresh Homemade Chhena (paneer)", "ताज़ा छेना"), localized("400 g", "400 ग्राम")),
            Ingredient(localized("Sugar or Jaggery", "चीनी या गुड़"), localized("3/4 cup", "3/4 कप")),
            Ingredient(localized("Semolina (Sooji)", "सूजी"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Green Cardamom Powder", "इलायची पाउडर"), localized("1 tsp", "1 छोटा चम्मच")),
            Ingredient(localized("Cashews & Raisins", "काजू और किशमिश"), localized("2 tbsp each", "2-2 बड़े चम्मच")),
            Ingredient(localized("Pure Desi Ghee", "शुद्ध देसी घी"), localized("2 tbsp", "2 बड़े चम्मच"))
        ),
        steps = listOf(
            localized(
                "Mash fresh chhena smoothly with your palm until creamy, then blend in sugar, sooji, cardamom, and 2 tbsp whey/milk.",
                "ताज़े छेने को हथेली से चिकना मसलें और चीनी, सूजी, इलायची व 2 बड़े चम्मच दूध मिलाएँ।"
            ),
            localized(
                "Lightly roast cashews and raisins in 1 tbsp ghee and fold into the chhena batter.",
                "काजू और किशमिश को घी में हल्का भूनकर छेने के मिश्रण में मिला दें।"
            ),
            localized(
                "Line a baking pan with parchment or banana leaf brushed with ghee, and sprinkle 1 tbsp sugar at the base for caramel crust.",
                "बेकिंग टिन में घी लगा कागज़ या केले का पत्ता बिछाएँ और नीचे 1 चम्मच चीनी छिड़कें।"
            ),
            localized(
                "Pour in the mixture and bake at 180°C for 35-40 minutes until the edges and top turn richly caramelized brown.",
                "मिश्रण डालकर 180°C पर 35-40 मिनट बेक करें जब तक ऊपर व किनारे सुनहरे कैरामेल रंग के न हो जाएँ।"
            ),
            localized(
                "Cool completely before slicing into squares and serve this beloved Odia delicacy.",
                "पूरी तरह ठंडा होने पर टुकड़ों में काटें और ओडिशा की इस प्रसिद्ध मिठाई का आनंद लें।"
            )
        )
    ),
    Recipe(
        id = "bengali_rasgulla",
        title = localized(en = "Spongy Bengali Rasgulla", hi = "बंगाली रसगुल्ला"),
        shortDescription = localized(
            en = "Pillow-soft chhena spheres cooked in light fragrant sugar syrup.",
            hi = "हल्की मीठी चाशनी में पके रुई जैसे नरम व स्पंजी बंगाली रसगुल्ले।"
        ),
        category = RecipeCategory.SWEETS_DESSERTS,
        state = IndianState.WEST_BENGAL,
        imageRes = R.drawable.img_dish_rasgulla,
        prepTimeMinutes = 25,
        cookTimeMinutes = 20,
        servings = 6,
        ingredients = listOf(
            Ingredient(localized("Full-Cream Milk", "फुल क्रीम दूध"), localized("1 liter", "1 लीटर")),
            Ingredient(localized("Lemon Juice (for curdling)", "नींबू का रस"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Sugar", "चीनी"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Water", "पानी"), localized("5 cups", "5 कप")),
            Ingredient(localized("Green Cardamom Pods", "हरी इलायची"), localized("3", "3"))
        ),
        steps = listOf(
            localized(
                "Boil milk, turn off heat, and add diluted lemon juice gently until milk curdles. Drain in a muslin cloth and rinse.",
                "दूध उबालकर गैस बंद करें और नींबू का रस डालकर छेना फाड़ लें। मलमल के कपड़े में छानकर धो लें।"
            ),
            localized(
                "Hang chhena for 30 minutes, then knead on a plate with the heel of your palm for 8 minutes until velvety smooth.",
                "30 मिनट लटकाने के बाद छेने को थाली में 8 मिनट मसलकर मखमली चिकना बना लें।"
            ),
            localized(
                "Roll into smooth, crack-free marble-sized balls.",
                "चिकने और बिना दरार वाले छोटे गोल रसगुल्ले बना लें।"
            ),
            localized(
                "Bring sugar, 5 cups water, and cardamom to a rolling boil in a wide pot and gently drop in the balls.",
                "चौड़े बर्तन में चीनी, 5 कप पानी और इलायची उबालें और उसमें छेने की गोलियाँ डालें।"
            ),
            localized(
                "Cover and boil on medium-high for 15 minutes until doubled in size and spongy. Cool in syrup and serve chilled.",
                "ढककर 15 मिनट तेज़ आँच पर पकाएँ जब तक आकार दोगुना न हो जाए। ठंडा करके परोसें।"
            )
        )
    ),
    Recipe(
        id = "masala_chai",
        title = localized(en = "Kulhad Masala Chai", hi = "कुल्हड़ मसाला चाय"),
        shortDescription = localized(
            en = "Strong Assam tea simmered with crushed ginger, cardamom, cloves, and creamy milk.",
            hi = "अदरक, इलायची, लौंग और दूध के साथ उबाली गई कड़क व सुगंधित मसाला चाय।"
        ),
        category = RecipeCategory.DRINKS,
        state = IndianState.MAHARASHTRA,
        imageRes = R.drawable.img_dish_masala_chai,
        prepTimeMinutes = 5,
        cookTimeMinutes = 10,
        servings = 2,
        isFeatured = true,
        ingredients = listOf(
            Ingredient(localized("Water", "पानी"), localized("1 cup", "1 कप")),
            Ingredient(localized("Full-Fat Milk", "दूध"), localized("1 cup", "1 कप")),
            Ingredient(localized("Assam Loose Tea Leaves", "चाय पत्ती"), localized("2 tsp", "2 छोटे चम्मच")),
            Ingredient(localized("Fresh Ginger (crushed)", "कुटा ताज़ा अदरक"), localized("1 inch piece", "1 इंच टुकड़ा")),
            Ingredient(localized("Green Cardamom & Cloves", "हरी इलायची व लौंग"), localized("2 pods + 2 cloves", "2 इलायची + 2 लौंग")),
            Ingredient(localized("Sugar", "चीनी"), localized("2-3 tsp", "2-3 छोटे चम्मच"))
        ),
        steps = listOf(
            localized(
                "Crush fresh ginger, cardamom pods, and cloves coarsely in a mortar and pestle.",
                "अदरक, हरी इलायची और लौंग को इमामदस्ते में दरदरा कूट लें।"
            ),
            localized(
                "Bring 1 cup water with crushed spices to a brisk boil in a saucepan for 2 minutes.",
                "पैन में 1 कप पानी और कुटे मसाले डालकर 2 मिनट अच्छी तरह उबालें।"
            ),
            localized(
                "Add tea leaves and sugar, and let it simmer for 1 minute until rich amber in color.",
                "चाय पत्ती और चीनी डालें और 1 मिनट तक गाढ़ा रंग आने तक उबालें।"
            ),
            localized(
                "Pour in milk and bring to 2-3 gentle rolling boils, stirring with a spoon for frothy texture.",
                "दूध डालें और चम्मच से चलाते हुए 2-3 उबाल आने दें।"
            ),
            localized(
                "Strain hot into earthen kulhads or mugs and enjoy immediately.",
                "कुल्हड़ या कप में छानकर गरमागरम मसाला चाय का आनंद लें।"
            )
        )
    ),
    Recipe(
        id = "mango_lassi",
        title = localized(en = "Punjabi Mango Lassi", hi = "पंजाबी मैंगो लस्सी"),
        shortDescription = localized(
            en = "Chilled velvety yogurt drink blended with sweet Alphonso mangoes and aromatic cardamom.",
            hi = "पके आम, ताज़े दही और इलायची से बनी ठंडी व मलाईदार पंजाबी मैंगो लस्सी।"
        ),
        category = RecipeCategory.DRINKS,
        state = IndianState.PUNJAB,
        imageRes = R.drawable.img_dish_mango_lassi,
        prepTimeMinutes = 10,
        cookTimeMinutes = 0,
        servings = 2,
        ingredients = listOf(
            Ingredient(localized("Ripe Sweet Mangoes (chopped)", "पके मीठे आम"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Chilled Fresh Yogurt (Curd)", "ठंडा ताज़ा दही"), localized("1 cup", "1 कप")),
            Ingredient(localized("Chilled Milk", "ठंडा दूध"), localized("1/4 cup", "1/4 कप")),
            Ingredient(localized("Sugar or Honey", "चीनी या शहद"), localized("2 tbsp", "2 बड़े चम्मच")),
            Ingredient(localized("Cardamom Powder", "इलायची पाउडर"), localized("1/4 tsp", "1/4 छोटा चम्मच")),
            Ingredient(localized("Crushed Pistachios & Saffron", "कटे पिस्ते व केसर"), localized("for garnish", "सजावट के लिए"))
        ),
        steps = listOf(
            localized(
                "Combine chopped ripe mango cubes, chilled yogurt, milk, sugar, and cardamom powder in a blender.",
                "मिक्सी में पके आम के टुकड़े, ठंडा दही, दूध, चीनी और इलायची पाउडर डालें।"
            ),
            localized(
                "Add 4-5 ice cubes if desired and blend for 45 seconds until thick, smooth, and frothy.",
                "चाहें तो 4-5 बर्फ के टुकड़े डालें और 45 सेकंड तक झागदार व चिकना होने तक ब्लेंड करें।"
            ),
            localized(
                "Pour into tall chilled glasses.",
                "लंबे ठंडे गिलासों में निकालें।"
            ),
            localized(
                "Garnish with crushed pistachios and saffron strands and serve chilled.",
                "ऊपर से कटे पिस्ते और केसर के रेशे सजाकर ठंडा परोसें।"
            )
        )
    ),
    Recipe(
        id = "filter_coffee",
        title = localized(en = "South Indian Filter Coffee", hi = "दक्षिण भारतीय फ़िल्टर कॉफ़ी"),
        shortDescription = localized(
            en = "Rich brass-filtered coffee decoction frothed into steaming milk and served in a davara-tumbler.",
            hi = "पारंपरिक ब्रास फ़िल्टर डिकॉक्शन और झागदार दूध से बनी सुगंधित फ़िल्टर कॉफ़ी।"
        ),
        category = RecipeCategory.DRINKS,
        state = IndianState.TAMIL_NADU,
        imageRes = R.drawable.img_dish_filter_coffee,
        prepTimeMinutes = 15,
        cookTimeMinutes = 5,
        servings = 2,
        ingredients = listOf(
            Ingredient(localized("Filter Coffee Powder (80:20 coffee-chicory)", "फ़िल्टर कॉफ़ी पाउडर"), localized("3 tbsp", "3 बड़े चम्मच")),
            Ingredient(localized("Boiling Water", "उबलता पानी"), localized("1/2 cup", "1/2 कप")),
            Ingredient(localized("Hot Full-Cream Milk", "गरम फुल-क्रीम दूध"), localized("1.5 cups", "1.5 कप")),
            Ingredient(localized("Sugar", "चीनी"), localized("2 tsp", "2 छोटे चम्मच"))
        ),
        steps = listOf(
            localized(
                "Pack filter coffee powder into the upper chamber of a South Indian coffee filter and press lightly with the plunger.",
                "कॉफ़ी फ़िल्टर के ऊपरी हिस्से में कॉफ़ी पाउडर डालकर हल्के से दबाएँ।"
            ),
            localized(
                "Pour boiling water over the plunger, cover with the lid, and let the rich decoction drip for 12-15 minutes.",
                "उबलता पानी डालें, ढक्कन लगाएँ और 12-15 मिनट तक गाढ़ा डिकॉक्शन टपकने दें।"
            ),
            localized(
                "Boil milk until steaming hot and dissolve sugar into a brass davara-tumbler.",
                "दूध को अच्छी तरह गरम करें और कप या गिलास में चीनी डालें।"
            ),
            localized(
                "Add 3-4 tbsp of fresh coffee decoction and hot milk, then pour back and forth between davara and tumbler for natural froth.",
                "3-4 बड़े चम्मच कॉफ़ी डिकॉक्शन और गरम दूध मिलाकर दो बर्तनों में ऊपर से उछालकर झाग बनाएँ और परोसें।"
            )
        )
    )
)
