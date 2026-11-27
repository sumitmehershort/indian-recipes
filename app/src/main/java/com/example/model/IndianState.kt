package com.example.model

import com.example.localization.LocalizedText
import com.example.localization.localized

enum class IndianState(
    val id: String,
    val displayName: LocalizedText,
    val culinaryNote: LocalizedText,
    val isUnionTerritory: Boolean = false
) {
    ANDHRA_PRADESH(
        id = "andhra_pradesh",
        displayName = localized(en = "Andhra Pradesh", hi = "आंध्र प्रदेश"),
        culinaryNote = localized(
            en = "Fiery gongura chutneys, tangy pappu & coastal spice",
            hi = "तीखी गोंगुरा चटनी, दाल और तटीय मसालों का स्वाद"
        )
    ),
    ARUNACHAL_PRADESH(
        id = "arunachal_pradesh",
        displayName = localized(en = "Arunachal Pradesh", hi = "अरुणाचल प्रदेश"),
        culinaryNote = localized(
            en = "Steaming Himalayan thukpa, bamboo shoots & herb broths",
            hi = "गरमागरम हिमालयन थुकपा, बाँस के अंकुर और हर्बल सूप"
        )
    ),
    ASSAM(
        id = "assam",
        displayName = localized(en = "Assam", hi = "असम"),
        culinaryNote = localized(
            en = "Tangy river fish curries, mustard greens & fragrant tea",
            hi = "खट्टी मछली करी (मासोर टेंगा), सरसों साग और असम चाय"
        )
    ),
    BIHAR(
        id = "bihar",
        displayName = localized(en = "Bihar", hi = "बिहार"),
        culinaryNote = localized(
            en = "Smoky roasted sattu littis & spiced chokha",
            hi = "भुने हुए सत्तू की लिट्टी और मसालेदार चोखा"
        )
    ),
    CHHATTISGARH(
        id = "chhattisgarh",
        displayName = localized(en = "Chhattisgarh", hi = "छत्तीसगढ़"),
        culinaryNote = localized(
            en = "Steamed rice-flour faraa, cheela & wholesome grains",
            hi = "चावल के आटे के भाप में बने फरा, चीला और देसी व्यंजन"
        )
    ),
    GOA(
        id = "goa",
        displayName = localized(en = "Goa", hi = "गोवा"),
        culinaryNote = localized(
            en = "Coconut-kokum coastal prawn curries & vibrant spices",
            hi = "नारियल और कोकम से बनी गोअन झींगा करी और समुद्री स्वाद"
        )
    ),
    GUJARAT(
        id = "gujarat",
        displayName = localized(en = "Gujarat", hi = "गुजरात"),
        culinaryNote = localized(
            en = "Balanced sweet-tangy steamed farsan & snacks",
            hi = "खट्टे-मीठे और भाप में बने हल्के गुजराती स्नैक्स"
        )
    ),
    HARYANA(
        id = "haryana",
        displayName = localized(en = "Haryana", hi = "हरियाणा"),
        culinaryNote = localized(
            en = "Wholesome pearl millet khichdi, fresh ghee & buttermilk",
            hi = "पौष्टिक बाजरा खिचड़ी, देसी घी और ताज़ा मट्ठा"
        )
    ),
    HIMACHAL_PRADESH(
        id = "himachal_pradesh",
        displayName = localized(en = "Himachal Pradesh", hi = "हिमाचल प्रदेश"),
        culinaryNote = localized(
            en = "Yogurt-slow-cooked dham classics like Chana Madra",
            hi = "दही और सुगंधित मसालों में पका पारंपरिक चना मदरा"
        )
    ),
    JHARKHAND(
        id = "jharkhand",
        displayName = localized(en = "Jharkhand", hi = "झारखंड"),
        culinaryNote = localized(
            en = "Crisp fermented rice-lentil dhuska & earthy chutneys",
            hi = "चावल-दाल का कुरकुरा धुस्का और पारंपरिक चटनी"
        )
    ),
    KARNATAKA(
        id = "karnataka",
        displayName = localized(en = "Karnataka", hi = "कर्नाटक"),
        culinaryNote = localized(
            en = "Fragrant spiced lentil-rice bowls & temple cuisine",
            hi = "खुशबूदार मसालेदार चावल और पारंपरिक व्यंजन"
        )
    ),
    KERALA(
        id = "kerala",
        displayName = localized(en = "Kerala", hi = "केरल"),
        culinaryNote = localized(
            en = "Velvety coconut curries, lacy appams & peppery egg roasts",
            hi = "नारियल दूध वाली करी, नरम अप्पम और मसालेदार एग रोस्ट"
        )
    ),
    MADHYA_PRADESH(
        id = "madhya_pradesh",
        displayName = localized(en = "Madhya Pradesh", hi = "मध्य प्रदेश"),
        culinaryNote = localized(
            en = "Indori spiced corn bhutte ka kees & malwa street delights",
            hi = "इंदौरी भुट्टे का कीस और मालवा के स्वादिष्ट व्यंजन"
        )
    ),
    MAHARASHTRA(
        id = "maharashtra",
        displayName = localized(en = "Maharashtra", hi = "महाराष्ट्र"),
        culinaryNote = localized(
            en = "Kanda poha, festive modak & bustling Mumbai keema pav",
            hi = "कांदा पोहा, उकडीचे मोदक और मुंबई का प्रसिद्ध कीमा पाव"
        )
    ),
    MANIPUR(
        id = "manipur",
        displayName = localized(en = "Manipur", hi = "मणिपुर"),
        culinaryNote = localized(
            en = "Oil-free seasonal vegetable stews like Chamthong & herbs",
            hi = "ताज़ी सब्ज़ियों और जड़ी-बूटियों से बना पौष्टिक चामथोंग"
        )
    ),
    MEGHALAYA(
        id = "meghalaya",
        displayName = localized(en = "Meghalaya", hi = "मेघालय"),
        culinaryNote = localized(
            en = "Khasi aromatic red-hill rice Jadoh & smoky hill spices",
            hi = "खासी पहाड़ी सुगंधित चावल जादोह और पारंपरिक मसाले"
        )
    ),
    MIZORAM(
        id = "mizoram",
        displayName = localized(en = "Mizoram", hi = "मिज़ोरम"),
        culinaryNote = localized(
            en = "Light steamed vegetable-herb medleys like Mizo Bai",
            hi = "हल्की उबली सब्ज़ियों और हर्ब्स से बना पारंपरिक मिज़ो बाई"
        )
    ),
    NAGALAND(
        id = "nagaland",
        displayName = localized(en = "Nagaland", hi = "नागालैंड"),
        culinaryNote = localized(
            en = "Smoked meats braised with fermented bamboo shoot & king chilli",
            hi = "बाँस के अंकुर और राजा मिर्च के साथ पका पारंपरिक नागा व्यंजन"
        )
    ),
    ODISHA(
        id = "odisha",
        displayName = localized(en = "Odisha", hi = "ओडिशा"),
        culinaryNote = localized(
            en = "Caramelized roasted chhena poda & soulful sweets",
            hi = "भुने हुए छेने से बनी प्रसिद्ध छेना पोड़ा मिठाई"
        )
    ),
    PUNJAB(
        id = "punjab",
        displayName = localized(en = "Punjab", hi = "पंजाब"),
        culinaryNote = localized(
            en = "Tandoori parathas, butter chicken, rajma & creamy lassi",
            hi = "तंदूरी पराठे, बटर चिकन, राजमा और मलाईदार लस्सी"
        )
    ),
    RAJASTHAN(
        id = "rajasthan",
        displayName = localized(en = "Rajasthan", hi = "राजस्थान"),
        culinaryNote = localized(
            en = "Royal desert platters baked with pure ghee",
            hi = "शुद्ध घी में बने शाही राजस्थानी व्यंजन"
        )
    ),
    SIKKIM(
        id = "sikkim",
        displayName = localized(en = "Sikkim", hi = "सिक्किम"),
        culinaryNote = localized(
            en = "Steamed Himalayan momos & fiery dalle khursani chutney",
            hi = "भाप में बने हिमालयन मोमोज़ और तीखी डल्ले मिर्च चटनी"
        )
    ),
    TAMIL_NADU(
        id = "tamil_nadu",
        displayName = localized(en = "Tamil Nadu", hi = "तमिलनाडु"),
        culinaryNote = localized(
            en = "Crispy dosas, tangy sambar & aromatic filter coffee",
            hi = "कुरकुरे डोसे, सांभर और खुशबूदार फ़िल्टर कॉफ़ी"
        )
    ),
    TELANGANA(
        id = "telangana",
        displayName = localized(en = "Telangana", hi = "तेलंगाना"),
        culinaryNote = localized(
            en = "Saffron-layered royal Hyderabadi dum biryanis",
            hi = "केसर की खुशबू वाली शाही हैदराबादी दम बिरयानी"
        )
    ),
    TRIPURA(
        id = "tripura",
        displayName = localized(en = "Tripura", hi = "त्रिपुरा"),
        culinaryNote = localized(
            en = "Bamboo-infused Tripuri stews like Mui Borok & fresh greens",
            hi = "बाँस की खुशबू और ताज़ी सब्ज़ियों वाला त्रिपुरी मुई बोरोक"
        )
    ),
    UTTAR_PRADESH(
        id = "uttar_pradesh",
        displayName = localized(en = "Uttar Pradesh", hi = "उत्तर प्रदेश"),
        culinaryNote = localized(
            en = "Awadhi gravies, golden samosas & festive gulab jamun",
            hi = "अवधी ग्रेवी, कुरकुरे समोसे और शाही गुलाब जामुन"
        )
    ),
    UTTARAKHAND(
        id = "uttarakhand",
        displayName = localized(en = "Uttarakhand", hi = "उत्तराखंड"),
        culinaryNote = localized(
            en = "Iron-rich Pahadi spinach kafuli & hearty mountain grains",
            hi = "पौष्टिक पहाड़ी पालक काफुली और हिमालयी अनाज"
        )
    ),
    WEST_BENGAL(
        id = "west_bengal",
        displayName = localized(en = "West Bengal", hi = "पश्चिम बंगाल"),
        culinaryNote = localized(
            en = "Melt-in-mouth chhena sweets & delicate spices",
            hi = "मुँह में घुल जाने वाली छेना मिठाइयाँ और नाज़ुक मसाले"
        )
    ),

    // Union Territories (8)
    ANDAMAN_NICOBAR(
        id = "andaman_nicobar",
        displayName = localized(en = "Andaman & Nicobar Islands", hi = "अंडमान और निकोबार द्वीप समूह"),
        culinaryNote = localized(
            en = "Tropical island coconut-garlic prawns & coastal seafood",
            hi = "नारियल, लहसुन और द्वीपीय मसालों में पका ताज़ा झींगा"
        ),
        isUnionTerritory = true
    ),
    CHANDIGARH(
        id = "chandigarh",
        displayName = localized(en = "Chandigarh", hi = "चंडीगढ़"),
        culinaryNote = localized(
            en = "Char-grilled tandoori platters & crisp urban North Indian fare",
            hi = "तंदूर में भुना स्वादिष्ट तंदूरी चिकन और उत्तर भारतीय व्यंजन"
        ),
        isUnionTerritory = true
    ),
    DADRA_NAGAR_HAVELI_DAMAN_DIU(
        id = "dnh_daman_diu",
        displayName = localized(en = "Dadra & Nagar Haveli and Daman & Diu", hi = "दादरा और नगर हवेली और दमन और दीव"),
        culinaryNote = localized(
            en = "Earthen-pot herb-roasted winter delicacy Ubadiyu",
            hi = "मिट्टी के मटके में जड़ी-बूटियों के साथ पका पारंपरिक उबाड़ियू"
        ),
        isUnionTerritory = true
    ),
    DELHI(
        id = "delhi",
        displayName = localized(en = "Delhi", hi = "दिल्ली"),
        culinaryNote = localized(
            en = "Old Delhi puffed bhature, tangy chole & iconic chaat",
            hi = "पुरानी दिल्ली के फूले भटूरे, मसालेदार छोले और स्वादिष्ट चाट"
        ),
        isUnionTerritory = true
    ),
    JAMMU_KASHMIR(
        id = "jammu_kashmir",
        displayName = localized(en = "Jammu & Kashmir", hi = "जम्मू और कश्मीर"),
        culinaryNote = localized(
            en = "Saffron-almond Kahwa tea & aromatic Wazwan Rogan Josh",
            hi = "केसर-बादाम कहवा चाय और कश्मीरी रोगन जोश"
        ),
        isUnionTerritory = true
    ),
    LADAKH(
        id = "ladakh",
        displayName = localized(en = "Ladakh", hi = "लद्दाख"),
        culinaryNote = localized(
            en = "Warming high-altitude hand-pulled mutton thukpa & broths",
            hi = "ठंडे पहाड़ों का गरमागरम लद्दाखी मटन थुकपा"
        ),
        isUnionTerritory = true
    ),
    LAKSHADWEEP(
        id = "lakshadweep",
        displayName = localized(en = "Lakshadweep", hi = "लक्षद्वीप"),
        culinaryNote = localized(
            en = "Coral-island coconut tuna curry & fresh coastal spices",
            hi = "नारियल दूध और द्वीपीय मसालों में बनी लक्षद्वीप टूना करी"
        ),
        isUnionTerritory = true
    ),
    PUDUCHERRY(
        id = "puducherry",
        displayName = localized(en = "Puducherry", hi = "पुडुचेरी"),
        culinaryNote = localized(
            en = "Franco-Tamil coastal fish curries infused with fennel & coconut",
            hi = "सौंफ, नारियल और तमिल-फ्रेंच स्वाद वाली पुडुचेरी फिश करी"
        ),
        isUnionTerritory = true
    )
}
