package com.example.data

import com.example.model.CenterMotif.*
import com.example.model.KolamDesign
import com.example.model.KolamDifficulty.*
import com.example.model.KolamPaletteTheme.*
import com.example.model.KolamStyle.*
import com.example.model.MiddlePattern.*
import com.example.model.OuterBorder.*
import com.example.model.PongalDay.*
import com.example.model.PulliGridType.*

object PongalFestiveRecipes {

    val designs: List<KolamDesign> = listOf(
        // --- BHOGI (10 festive designs) ---
        buildRecipeDesign(
            "bhogi_agni_vilakku", "போகி அக்னி சுடர் (7-5-3-1)", "Bhogi Sacred Flame (7-5-3-1)",
            "பழையன கழிக்கும் போகி அக்னி தீபக் கோலம்", "Auspicious Bhogi fire-flame diamond kolam",
            "போகிப் பண்டிகையன்று புதிய ஒளியையும் தூய்மையையும் வரவேற்கும் தீபக் கோலம்.", "Celebrates Bhogi renewal with bright flame petals on a 7-dot diamond.",
            BHOGI, PULLI, EASY, DIAMOND_7, 8, 8,
            SUNBURST_CORE, TEARDROP_RING, TEMPLE_CROWN, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "bhogi_margazhi_sikku", "மார்கழி இறுதி சிக்கு (6×6)", "Margazhi Finale Sikku (6×6)",
            "மார்கழி நிறைவு போகி சிக்குக் கோலம்", "Interlaced Margazhi-to-Thai transition Sikku",
            "மார்கழியின் கடைசி நாளான போகியன்று போடப்படும் பாரம்பரிய சிக்கு கோலம்.", "Marks the culmination of Margazhi dawn kolams on Bhogi morning.",
            BHOGI, SIKKU, MEDIUM, NER_6X6, 10, 4,
            SIKKU_KNOT, INTERLOCKING_LOOPS, KAAVI_RING, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "bhogi_kappu_kattu", "காப்பு கட்டு தோரணம் (5×5)", "Kappu Kattu Garland (5×5)",
            "வேப்பிலை மாவிலை காப்பு கட்டுக் கோலம்", "Herbal neem & mango-leaf Bhogi garland",
            "போகி அன்று வாசலில் கட்டப்படும் வேப்பிலை, பூலாப்பூ காப்பைப் போற்றும் கோலம்.", "Honors the traditional Bhogi Kappu Kattu protective herbal garland.",
            BHOGI, PULLI, EASY, NER_5X5, 6, 8,
            CROSS_PETAL, HEART_VINE, LEAF_GARLAND, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "bhogi_panchabhootha", "பஞ்சபூதச் சக்கரம் (7×7)", "Panchabhootha Mandala (7×7)",
            "இயற்கை ஐம்பூதங்களைப் போற்றும் 7×7 கோலம்", "Five-element harmony mandala on 7×7 dots",
            "நிலம், நீர், நெருப்பு, காற்று, ஆகாயம் ஆகிய இயற்கைக்கு நன்றி கூறும் போகி கோலம்.", "Honors the five elements of nature on the eve of the harvest festival.",
            BHOGI, RANGOLI, MEDIUM, NER_7X7, 12, 12,
            SOLAR_WHEEL, STAR_POLYGON, DOUBLE_HALO, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "bhogi_padi_deepam", "போகி நிலைப்படி தீபம் (6×6)", "Bhogi Threshold Lamp (6×6)",
            "வாசல் படிக்கு மங்கலம் தரும் தீபப் படி கோலம்", "Threshold Padi with corner lamp curls",
            "வீட்டின் தலைவாசலை அலங்கரிக்கும் பாரம்பரிய செங்காவி போகி படி கோலம்.", "Traditional doorway Padi kolam with red Kaavi borders for Bhogi eve.",
            BHOGI, PADI, MEDIUM, NER_6X6, 9, 4,
            SQUARE_KATTAM, STEPPED_GOPURAM, CORNER_CURLS, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "bhogi_udhayam_star", "போகி உதய நட்சத்திரம் (8-திசை)", "Bhogi Dawn Star (8-Ray)",
            "புதிய விடியலை வரவேற்கும் 8-கதிர் கோலம்", "Welcoming the new dawn of Thai month",
            "புதுத் தொடக்கத்தை வரவேற்கும் ஒளிமயமான விடியல் நட்சத்திரக் கோலம்.", "Bright 8-point dawn star welcoming auspicious Thai.",
            BHOGI, PULLI, EASY, CONCENTRIC_8, 6, 8,
            CHAKRA_STAR, WAVE_RIBBONS, PEARL_BEADS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "bhogi_vengai_poo", "வேங்கைப் பூ மண்டலம் (7×7)", "Vengai Blossom (7×7)",
            "மஞ்சள் வேங்கை மலர் வடிவ போகி கோலம்", "Golden Vengai blossom on 7×7 dots",
            "தமிழ் இலக்கியங்களில் போற்றப்படும் வேங்கை மலர் வடிவ பண்டிகைக் கோலம்.", "Classic Tamil Sangam golden blossom rendered across 49 straight dots.",
            BHOGI, RANGOLI, MEDIUM, NER_7X7, 10, 8,
            FLOWER_ROSETTE, PETAL_CROWN, LOTUS_TIPS, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "bhogi_sankalpam_sikku", "சங்கல்ப சிக்கு (7-5-3-1)", "Sankalpam Sikku (7-5-3-1)",
            "7-5-3-1 புள்ளியில் நுட்பமான போகி சிக்கு", "Meditative 7-dot diamond Sikku weave",
            "பழைய கவலைகளை நீக்கி மன அமைதி தரும் போகி சிக்கு கோலம்.", "Continuous braided lines symbolizing clarity and fresh beginnings.",
            BHOGI, SIKKU, MEDIUM, DIAMOND_7, 9, 4,
            SPIRAL_CONCH, CURL_PINWHEEL, SCALLOP_ARCHES, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "bhogi_kudumba_vilakku", "குடும்ப விளக்கு (5-3-1)", "Family Lamp Pulli (5-3-1)",
            "எளிய 13-புள்ளி போகி விளக்குக் கோலம்", "Quick 13-dot family diya kolam",
            "சிறிய வாசல்களிலும் போகியன்று உடனடியாகப் போடக்கூடிய எளிய தீபக் கோலம்.", "Quick 5-minute auspicious Bhogi diya pattern for compact entrances.",
            BHOGI, PULLI, EASY, IDUKKU_5X5, 5, 4,
            LOTUS_BUD, TEARDROP_RING, DIAMOND_TIPS, PONGAL_CLASSIC, 45f
        ),
        buildRecipeDesign(
            "bhogi_tharpan_padi", "மங்களத் தோரணப் படி (8×8)", "Auspicious Arch Padi (8×8)",
            "64 புள்ளியில் பிரம்மாண்ட போகி படி கோலம்", "Grand 8×8 stepped threshold Padi",
            "பெரிய முற்றம் மற்றும் கூட்டுக் குடும்ப வாசல்களுக்கான அழகிய படி கோலம்.", "Expansive 64-dot geometric threshold kolam for wide courtyards.",
            BHOGI, PADI, GRAND, NER_8X8, 16, 4,
            DIAMOND_CORE, STEPPED_GOPURAM, SQUARE_PADI, JASMINE_KAAVI
        ),

        // --- THAI PONGAL (10 festive designs) ---
        buildRecipeDesign(
            "thai_aadhi_surya", "ஆதி சூரியன் (12-திசை)", "Aadhi Surya Mandala (12-Ray)",
            "12 சூரியக் கதிர்களுடன் தைப் பொங்கல் கோலம்", "12-ray Sun wheel for Thai Pongal morning",
            "உழவுக்கு உயிர் கொடுக்கும் கதிரவனைப் போற்றும் 12-கதிர் தைப் பொங்கல் கோலம்.", "Honors Surya Bhagavan with twelve golden rays at dawn.",
            THAI_PONGAL, RANGOLI, GRAND, CONCENTRIC_12, 14, 12,
            SUNBURST_CORE, PETAL_CROWN, DOUBLE_HALO, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "thai_karumbu_kattu", "கரும்புக் கட்டு (7×7)", "Sugarcane Bundle Pulli (7×7)",
            "பசுமைக் கரும்பு & பொன் வண்ண 7×7 கோலம்", "Emerald sugarcane frame on 7×7 dots",
            "தைப் பொங்கல் படையலில் இடம்பெறும் செங்கரும்பின் இனிமையைக் குறிக்கும் கோலம்.", "Celebrates sweet sugarcane stalks with emerald leaf borders.",
            THAI_PONGAL, PULLI, MEDIUM, NER_7X7, 11, 8,
            CROSS_PETAL, DIAGONAL_LATTICE, LEAF_GARLAND, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "thai_pongal_thamarai", "தைத் தாமரை (9-7-5-3-1)", "Thai Grand Lotus (9-Dot Diamond)",
            "9-புள்ளி வைரத்தில் பொங்கல் சிறப்புத் தாமரை", "Grand 9-dot diamond lotus centerpiece",
            "தைப் பொங்கல் அன்று பொங்கல் பானை வைக்கும் இடத்தைச் சுற்றி வரையப்படும் தாமரை.", "Drawn right around the outdoor Pongal cooking hearth.",
            THAI_PONGAL, RANGOLI, GRAND, DIAMOND_9, 18, 12,
            LOTUS_BUD, PEACOCK_PLUMES, LOTUS_TIPS, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "thai_manjal_kothu", "மஞ்சள் கொத்து கோலம் (6×6)", "Turmeric Bunch Pulli (6×6)",
            "மங்கலப் பசுமை மஞ்சள் கொத்து 6×6 கோலம்", "Auspicious turmeric-leaf rosette on 6×6 dots",
            "பானையில் கட்டப்படும் பச்சை மஞ்சள் கொத்தைச் சிறப்பிக்கும் பொங்கல் கோலம்.", "Inspired by fresh turmeric stalks tied around the Pongal pot.",
            THAI_PONGAL, PULLI, MEDIUM, NER_6X6, 9, 8,
            FLOWER_ROSETTE, HEART_VINE, LEAF_GARLAND, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "thai_ther_mandalam", "பொங்கல் தேர் மண்டலம் (8×8)", "Pongal Chariot Mandala (8×8)",
            "64 புள்ளியில் சூரிய ரதத் தேர் கோலம்", "Sun Chariot wheel on 8×8 straight grid",
            "தை முதல் நாளில் வடதிசை நோக்கிப் பயணிக்கும் சூரியத் தேரைப் போற்றும் கோலம்.", "Celebrates Surya's northward Uttarayana journey on Thai 1st.",
            THAI_PONGAL, PADI, GRAND, NER_8X8, 16, 8,
            SOLAR_WHEEL, STEPPED_GOPURAM, TEMPLE_CROWN, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "thai_venn_pongal_sikku", "வெண்பொங்கல் சுழி (5×5)", "Pongal Foam Swirl (5×5)",
            "பொங்கும் நுரை போன்ற 5×5 சுழல் சிக்கு", "Bubbling milk-foam swirls on 5×5 dots",
            "பானையில் பால் பொங்கி வழிவதை நினைவூட்டும் எளிய 5×5 சுழல் கோலம்.", "Playful curling loops evoking overflowing Pongal milk foam.",
            THAI_PONGAL, SIKKU, EASY, NER_5X5, 6, 8,
            SPIRAL_CONCH, CURL_PINWHEEL, PEARL_BEADS, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "thai_surya_rathinam", "சூரிய ரத்தினம் (7-5-3-1)", "Solar Jewel Pulli (7-5-3-1)",
            "நவரத்தினக் கதிர்கள் கொண்ட 7-5-3-1 கோலம்", "8-point solar gem on 7-dot diamond",
            "தைத் திருநாளில் வாசலை ஒளிரச் செய்யும் சூரிய ரத்தினக் கோலம்.", "Sharp solar star points framed by golden diamond tips.",
            THAI_PONGAL, PULLI, MEDIUM, DIAMOND_7, 9, 8,
            CHAKRA_STAR, STAR_POLYGON, DIAMOND_TIPS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "thai_sakkara_pongal", "சர்க்கரைப் பொங்கல் பூ (6×6)", "Sweet Pongal Bloom (6×6)",
            "தங்க மஞ்சள் & காவி நிற 6×6 பூக்கோலம்", "Golden jaggery & ghee-hued 6×6 bloom",
            "வெல்லம், நெய், முந்திரி சேர்த்த சர்க்கரைப் பொங்கலின் செழுமையைக் குறிக்கும் கோலம்.", "Warm turmeric and Kaavi hues echoing festive Sakkarai Pongal.",
            THAI_PONGAL, RANGOLI, EASY, NER_6X6, 8, 6,
            DIAMOND_CORE, PETAL_CROWN, SCALLOP_ARCHES, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "thai_palli_koodam", "வளர்பிறை நட்சத்திரம் (8-திசை)", "Waxing Star Pulli (8-Ray)",
            "தைப் பிறப்பால் வளரும் நல்வாழ்வு கோலம்", "Prosperity star for Thai Piranthal",
            "தை பிறந்தால் வழி பிறக்கும் என்ற பழமொழியைப் போற்றும் வளர்பிறை கோலம்.", "Embodies the Tamil proverb 'Thai Piranthal Vazhi Pirakkum' (New paths open in Thai).",
            THAI_PONGAL, SIKKU, EASY, CONCENTRIC_8, 6, 8,
            SIKKU_KNOT, WAVE_RIBBONS, KAAVI_RING, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "thai_maha_surya", "மகா சூரிய மண்டலம் (9×9)", "Maha Surya Grand (9×9)",
            "81 புள்ளியில் பிரம்மாண்ட சூரிய மண்டலம்", "Grand 81-dot Surya temple mandala",
            "பெரிய முற்றத்தில் தைப் பொங்கல் கொண்டாட்டத்திற்கு வரையப்படும் மகத்தான கோலம்.", "Monumental 9×9 courtyard centerpiece for grand Pongal mornings.",
            THAI_PONGAL, RANGOLI, GRAND, NER_9X9, 22, 16,
            SUNBURST_CORE, TEARDROP_RING, DOUBLE_HALO, PONGAL_CLASSIC
        ),

        // --- MAATTU PONGAL (10 festive designs) ---
        buildRecipeDesign(
            "maattu_mani_malai", "மணி மாலை கோலம் (6×6)", "Cattle Bell Garland (6×6)",
            "மாட்டுப் பொங்கல் சலங்கை & மணி கோலம்", "Festive cattle-bell wreath on 6×6 dots",
            "காளைகளின் கழுத்தில் கட்டப்படும் சலங்கை மணிகளைப் போற்றும் 6×6 கோலம்.", "Inspired by brass jingle bells adorned on cattle during Maattu Pongal.",
            MAATTU_PONGAL, PULLI, EASY, NER_6X6, 8, 8,
            FLOWER_ROSETTE, PEACOCK_PLUMES, PEARL_BEADS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "maattu_uzhavari_sikku", "உழவரி சிக்கு (7×7)", "Ploughman's Harvest Sikku (7×7)",
            "வயல் வரப்பு போன்ற 7×7 சிக்கு கோலம்", "Terraced paddy-field Sikku on 7×7 grid",
            "உழவுத் தொழிலையும் வயல் வரப்புகளையும் போற்றும் மாட்டுப் பொங்கல் சிக்கு.", "Woven ribbons echoing lush irrigated rice terraces.",
            MAATTU_PONGAL, SIKKU, MEDIUM, NER_7X7, 11, 4,
            SQUARE_KATTAM, WAVE_RIBBONS, LEAF_GARLAND, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "maattu_nel_maniyam", "நெல்மணிப் பூ (5×5)", "Golden Rice Grain Pulli (5×5)",
            "25 புள்ளியில் பொன் நெல்மணி இதழ் கோலம்", "Golden grain petal bloom on 5×5 dots",
            "அறுவடை செய்த புது நெல்மணிகளைக் கொண்டாடும் எளிய 5×5 கோலம்.", "Teardrop golden rice grains arranged symmetrically on 25 dots.",
            MAATTU_PONGAL, PULLI, EASY, NER_5X5, 6, 8,
            LOTUS_BUD, TEARDROP_RING, DIAMOND_TIPS, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "maattu_kombu_alankaram", "கொம்பு அலங்காரம் (7-5-3-1)", "Painted Horn Pulli (7-5-3-1)",
            "வண்ணக் கொம்பு வளைவுகள் கொண்ட வைரக் கோலம்", "Sweeping horn curves on 7-dot diamond",
            "மாடுகளின் கொம்புகளுக்கு மஞ்சள் குங்குமம் பூசும் மரபைக் குறிக்கும் கோலம்.", "Dynamic curling horn arcs in vibrant turmeric and kumkum hues.",
            MAATTU_PONGAL, RANGOLI, MEDIUM, DIAMOND_7, 9, 4,
            SPIRAL_CONCH, CURL_PINWHEEL, TEMPLE_CROWN, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "maattu_pasumai_vayal", "பசுமை வயல் படி (7×7)", "Emerald Paddy Padi (7×7)",
            "வயல்வெளி சமச்சீர் கொண்ட 7×7 படி கோலம்", "Geometric paddy-field Padi on 7×7 grid",
            "செழிப்பான வயல்வெளிகளைப் போற்றும் மாட்டுப் பொங்கல் படி கோலம்.", "Crisp field-border Padi pattern accented with harvest green.",
            MAATTU_PONGAL, PADI, MEDIUM, NER_7X7, 10, 4,
            DIAMOND_CORE, STEPPED_GOPURAM, SQUARE_PADI, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "maattu_kaalai_chakra", "நந்தி சக்கரம் (8-திசை)", "Nandi Wheel Pulli (8-Ray)",
            "8-திசை வட்டப் புள்ளியில் நந்தி சக்கரக் கோலம்", "Sacred Nandi 8-spoke wheel mandala",
            "தொழுவத்தின் முன் மாட்டுப் பொங்கல் அன்று வரையப்படும் புனித நந்தி சக்கரம்.", "Drawn before the cattle shed on Maattu Pongal morning.",
            MAATTU_PONGAL, PULLI, EASY, CONCENTRIC_8, 6, 8,
            SOLAR_WHEEL, DIAGONAL_LATTICE, KAAVI_RING, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "maattu_salangai_poo", "சலங்கைப் பூ (5-3-1)", "Anklet Bell Flower (5-3-1)",
            "13 புள்ளியில் எளிய மாட்டுப் பொங்கல் கோலம்", "Quick 13-dot bell flower for Maattu Pongal",
            "அனைவரும் எளிதாக வரையக்கூடிய சிறிய மாட்டுப் பொங்கல் பூக்கோலம்.", "Quick 5-minute floral bell motif on 1-3-5-3-1 dots.",
            MAATTU_PONGAL, PULLI, EASY, IDUKKU_5X5, 5, 6,
            CROSS_PETAL, PETAL_CROWN, CORNER_CURLS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "maattu_ponni_nadhi", "பொன்னி நதி சிக்கு (8×8)", "Ponni River Sikku (8×8)",
            "64 புள்ளியில் பெருக்கெடுக்கும் பொன்னி சிக்கு", "Grand 8×8 flowing Ponni river Sikku",
            "தமிழக உழவுக்கு வளம் சேர்க்கும் பொன்னி நதியைப் போற்றும் பெருங்கோலம்.", "Sweeping interwoven loops celebrating Tamil Nadu's fertile rivers.",
            MAATTU_PONGAL, SIKKU, GRAND, NER_8X8, 16, 8,
            SIKKU_KNOT, INTERLOCKING_LOOPS, DOUBLE_HALO, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "maattu_er_uzhavavu", "ஏர் உழவு நட்சத்திரம் (6×6)", "Plough Star Pulli (6×6)",
            "உழவுக் கருவிகளைப் போற்றும் 6×6 நட்சத்திரம்", "8-point harvest star on 6×6 dots",
            "ஏர், கலப்பை என உழவுக் கருவிகளுக்கு நன்றி கூறும் 6×6 கோலம்.", "Sharp geometric star honors the tools of farming.",
            MAATTU_PONGAL, PADI, MEDIUM, NER_6X6, 8, 8,
            CHAKRA_STAR, STAR_POLYGON, LOTUS_TIPS, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "maattu_thozhuvam_grand", "தொழுவ மண்டலம் (9-7-5-3-1)", "Grand Barn Mandala (9-Dot Diamond)",
            "9-புள்ளி வைரத்தில் பெரிய மாட்டுப் பொங்கல் கோலம்", "Ornate 9-dot diamond harvest centerpiece",
            "மாட்டுப் பொங்கல் படையலுக்காக வாசலில் போடப்படும் பெரிய அலங்காரக் கோலம்.", "Festive 12-fold diamond mandala for Maattu Pongal celebrations.",
            MAATTU_PONGAL, RANGOLI, GRAND, DIAMOND_9, 18, 12,
            SUNBURST_CORE, HEART_VINE, PEARL_BEADS, MARIGOLD_FEST
        ),

        // --- KAANUM PONGAL (10 festive designs) ---
        buildRecipeDesign(
            "kaanum_mayil_peeli", "மயில் பீலி மண்டலம் (12-திசை)", "Peacock Feather Mandala (12-Ray)",
            "12 மயில் தோகைகள் விரியும் காணும் பொங்கல் கோலம்", "12-plume peacock feather wheel",
            "காணும் பொங்கல் அன்று உறவுகள் மகிழும் வண்ணமயமான மயில் பீலி ரங்கோலி.", "Twelve vibrant teal-and-gold peacock plumes radiating cleanly.",
            KAANUM_PONGAL, RANGOLI, GRAND, CONCENTRIC_12, 16, 12,
            FLOWER_ROSETTE, PEACOCK_PLUMES, DOUBLE_HALO, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "kaanum_ther_rangoli", "அலங்காரத் தேர் ரங்கோலி (9×9)", "Grand Festival Rangoli (9×9)",
            "81 புள்ளியில் காணும் பொங்கல் பெருங்கோலம்", "81-dot royal festival Rangoli",
            "திருவிழாப் பொலிவுடன் கூடிய 9×9 பிரம்மாண்ட வண்ணக் கோலம்.", "Showstopping 16-fold symmetrical mandala for Kaanum Pongal.",
            KAANUM_PONGAL, RANGOLI, GRAND, NER_9X9, 24, 16,
            CHAKRA_STAR, PETAL_CROWN, LOTUS_TIPS, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "kaanum_muthamizh_poo", "முத்தமிழ் மலர் (9-7-5-3-1)", "Muthamizh Blossom (9-Dot Diamond)",
            "இயல், இசை, நாடகத்தைக் குறிக்கும் 9-புள்ளி கோலம்", "Tri-art celebratory diamond mandala",
            "தமிழ்க் கலைகளையும் உறவுகளின் ஒற்றுமையையும் கொண்டாடும் காணும் பொங்கல் கோலம்.", "Celebrates Tamil arts, music, and family togetherness.",
            KAANUM_PONGAL, RANGOLI, GRAND, DIAMOND_9, 17, 12,
            LOTUS_BUD, HEART_VINE, SCALLOP_ARCHES, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "kaanum_kummi_sikku", "கும்மி ஆட்ட சிக்கு (7×7)", "Kummi Dance Sikku (7×7)",
            "கும்மியாட்ட வட்டம் போன்ற 7×7 சிக்கு கோலம்", "Joyful Kummi-dance circular Sikku",
            "காணும் பொங்கல் மாலையில் பெண்கள் கூடி ஆடும் கும்மியை நினைவூட்டும் கோலம்.", "Dancing rhythmic loops honoring traditional Pongal Kummi.",
            KAANUM_PONGAL, SIKKU, MEDIUM, NER_7X7, 12, 8,
            SIKKU_KNOT, CURL_PINWHEEL, PEARL_BEADS, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "kaanum_vanna_thamarai", "வண்ணத் தாமரை (8×8)", "Colorful Lotus Rangoli (8×8)",
            "64 புள்ளியில் பலவண்ணத் தாமரைப் பூக்கோலம்", "Multi-hued lotus mandala on 8×8 dots",
            "விருந்தினர்களை வரவேற்கும் வண்ணமயமான 8×8 தாமரை ரங்கோலி.", "Bright magenta and gold petals welcoming visiting relatives.",
            KAANUM_PONGAL, RANGOLI, GRAND, NER_8X8, 18, 8,
            CROSS_PETAL, PETAL_CROWN, TEMPLE_CROWN, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "kaanum_uravugal_malai", "உறவுகள் மலர் மாலை (6×6)", "Kinship Wreath Pulli (6×6)",
            "இணைந்த இதய இலைகள் கொண்ட 6×6 கோலம்", "Interlocking kinship garland on 6×6 dots",
            "குடும்ப உறவுகளின் அன்பையும் பிணைப்பையும் உணர்த்தும் காணும் பொங்கல் கோலம்.", "Interlinked leaf garlands symbolizing warmth and family bonds.",
            KAANUM_PONGAL, PULLI, EASY, NER_6X6, 8, 8,
            FLOWER_ROSETTE, HEART_VINE, LEAF_GARLAND, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "kaanum_chola_padi", "சோழர் கலைப் படி (8×8)", "Chola Heritage Padi (8×8)",
            "சோழர் கோவில் சிற்ப நயம் கொண்ட 8×8 படி", "Chola-inspired architectural 8×8 Padi",
            "தஞ்சை பெரிய கோவில் கலைநயத்தை நினைவூட்டும் 8×8 படி கோலம்.", "Architectural Padi symmetry echoing classical Chola stone motifs.",
            KAANUM_PONGAL, PADI, GRAND, NER_8X8, 17, 4,
            SQUARE_KATTAM, STEPPED_GOPURAM, SQUARE_PADI, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "kaanum_nava_pushpam", "நவபுஷ்பம் (7-5-3-1)", "Nine-Flower Pulli (7-5-3-1)",
            "எளிய 7-5-3-1 வண்ணப் பூக்கோலம்", "Bright 7-dot diamond floral kolam",
            "குறைந்த நேரத்தில் வண்ணமயமாகப் போடக்கூடிய காணும் பொங்கல் கோலம்.", "Quick festive Rangoli with cheerful turmeric and teal petals.",
            KAANUM_PONGAL, RANGOLI, EASY, DIAMOND_7, 8, 8,
            SOLAR_WHEEL, TEARDROP_RING, CORNER_CURLS, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "kaanum_sangeetha_chakra", "சங்கீத சக்கரம் (12-திசை)", "Melody Wheel (12-Ray)",
            "12-திசை வட்டப் புள்ளியில் இசைச் சக்கரக் கோலம்", "12-fold melodic star mandala",
            "மங்கள இசை நாதஸ்வரம் போல இனிமை சேர்க்கும் 12-திசை கோலம்.", "Twelve interlocking star lines evoking auspicious festival Nadaswaram.",
            KAANUM_PONGAL, SIKKU, MEDIUM, CONCENTRIC_12, 11, 12,
            SPIRAL_CONCH, STAR_POLYGON, KAAVI_RING, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "kaanum_vilayattu_poo", "மகிழ்ச்சிப் பூக்கோலம் (5×5)", "Joyful Courtyard Bloom (5×5)",
            "சிறுவர்களும் போடும் வண்ண 5×5 பூக்கோலம்", "Cheerful 5×5 festive flower for all ages",
            "காணும் பொங்கல் கொண்டாட்டத்தில் அனைவரும் சேர்ந்து போடும் இனிய கோலம்.", "Easy, vibrant 5×5 flower mandala perfect for family drawing together.",
            KAANUM_PONGAL, RANGOLI, EASY, NER_5X5, 6, 8,
            DIAMOND_CORE, DIAGONAL_LATTICE, SCALLOP_ARCHES, LOTUS_ROSE
        )
    )
}
