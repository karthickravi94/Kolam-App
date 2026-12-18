package com.example.model

enum class AppLanguage(val code: String) {
    TAMIL("ta"),
    ENGLISH("en");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

data class BilingualText(
    val ta: String,
    val en: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.TAMIL -> ta
        AppLanguage.ENGLISH -> en
    }
}

enum class PongalDay(val label: BilingualText, val subtitle: BilingualText) {
    ALL(
        label = BilingualText("அனைத்தும்", "All"),
        subtitle = BilingualText("அனைத்துக் கோலங்கள்", "Full Kolam Collection")
    ),
    DAILY(
        label = BilingualText("தினசரி எளிது", "Daily Easy"),
        subtitle = BilingualText("தினமும் போடும் எளிய புள்ளி கோலங்கள்", "Quick Morning Pulli Kolams")
    ),
    BHOGI(
        label = BilingualText("போகி", "Bhogi"),
        subtitle = BilingualText("புதுமை & விளக்கு கோலங்கள்", "Cleansing & Sikku Kolams")
    ),
    THAI_PONGAL(
        label = BilingualText("தைப் பொங்கல்", "Thai Pongal"),
        subtitle = BilingualText("பொங்கல் பானை & சூரியன்", "Pongal Pot, Sun & Sugarcane")
    ),
    MAATTU_PONGAL(
        label = BilingualText("மாட்டுப் பொங்கல்", "Maattu Pongal"),
        subtitle = BilingualText("காளை, மணி & நெற்கதிர்", "Sacred Bull, Bells & Harvest")
    ),
    KAANUM_PONGAL(
        label = BilingualText("காணும் பொங்கல்", "Kaanum Pongal"),
        subtitle = BilingualText("மயில் & வண்ணப் பூக்கோலம்", "Peacock & Grand Rangoli")
    )
}

enum class KolamStyle(val label: BilingualText) {
    PULLI(BilingualText("புள்ளி கோலம்", "Pulli Kolam")),
    SIKKU(BilingualText("சிக்கு கோலம்", "Sikku Kolam")),
    RANGOLI(BilingualText("வண்ணக் கோலம்", "Color Rangoli")),
    PADI(BilingualText("படி கோலம்", "Padi Kolam"))
}

enum class KolamDifficulty(val label: BilingualText) {
    EASY(BilingualText("எளிது", "Easy")),
    MEDIUM(BilingualText("நடுத்தரம்", "Medium")),
    GRAND(BilingualText("பிரம்மாண்டம்", "Grand"))
}

enum class PulliGridType(val spec: BilingualText) {
    NER_3X3(BilingualText("3×3 நேர் புள்ளி (9 புள்ளிகள்)", "3×3 Ner Pulli (9 Dots)")),
    NER_4X4(BilingualText("4×4 நேர் புள்ளி (16 புள்ளிகள்)", "4×4 Ner Pulli (16 Dots)")),
    NER_5X5(BilingualText("5×5 நேர் புள்ளி (25 புள்ளிகள்)", "5×5 Ner Pulli (25 Dots)")),
    NER_6X6(BilingualText("6×6 நேர் புள்ளி (36 புள்ளிகள்)", "6×6 Ner Pulli (36 Dots)")),
    NER_7X7(BilingualText("7×7 நேர் புள்ளி (49 புள்ளிகள்)", "7×7 Ner Pulli (49 Dots)")),
    NER_8X8(BilingualText("8×8 நேர் புள்ளி (64 புள்ளிகள்)", "8×8 Ner Pulli (64 Dots)")),
    NER_9X9(BilingualText("9×9 நேர் புள்ளி (81 புள்ளிகள்)", "9×9 Ner Pulli (81 Dots)")),
    IDUKKU_5X5(BilingualText("1-3-5-3-1 இடுக்குப் புள்ளி", "1-3-5-3-1 Idukku Pulli")),
    DIAMOND_7(BilingualText("1-3-5-7-5-3-1 வைரப் புள்ளி", "1-3-5-7-5-3-1 Diamond Pulli")),
    DIAMOND_9(BilingualText("1-3-5-7-9-7-5-3-1 புள்ளி", "9-Dot Diamond Pulli")),
    CONCENTRIC_8(BilingualText("8-திசை வட்டப் புள்ளி", "8-Fold Concentric Pulli")),
    CONCENTRIC_12(BilingualText("12-திசை மண்டலப் புள்ளி", "12-Fold Mandala Pulli"))
}

enum class KolamDesignType {
    PONGAL_PAANAI,
    SURYA_MANDALA,
    THAMARAI_SIKKU,
    KUTHU_VILAKKU,
    MAATTU_NANDI,
    MAYIL_RANGOLI,
    VASAL_PADI,
    KAANUM_POOKOLAM,
    SANGU_CHAKRA,
    NEL_KATHIR_KALASH,
    NATCHATHIRA_3X3,
    NANGU_PULLI_POO,
    VETRILAIPOO_531,
    CHINNA_THAMARAI_531,
    AINTHU_PULLI_NELI,
    VAIRAM_DIAMOND_531,
    KILI_MOOKKU_4X4,
    THENNAI_STAR_5X5,
    MUKKONA_PADI_5X5,
    MANI_PULLI_5X5,
    VANNATHUPOOCHI_531,
    OTHAI_CHAKRA_3X3
}

enum class CenterMotif(val taName: String, val enName: String) {
    LOTUS_BUD("தாமரை மொட்டு", "lotus bud"),
    SOLAR_WHEEL("சூரிய சக்கரம்", "solar wheel"),
    CHAKRA_STAR("அஷ்டகோண நட்சத்திரம்", "8-point star"),
    SIKKU_KNOT("மைய சிக்கு முடிச்சு", "central Sikku knot"),
    DIAMOND_CORE("வைரக் கட்டம்", "diamond lattice core"),
    SPIRAL_CONCH("வலம்புரிச் சுருள்", "conch spiral"),
    SQUARE_KATTAM("இரட்டைச் சதுரக் கட்டம்", "double square frame"),
    FLOWER_ROSETTE("மல்லிகை மையப்பூ", "jasmine rosette"),
    CROSS_PETAL("நான்கு இதழ் பூ", "four-petal cross"),
    SUNBURST_CORE("கதிரவன் மையம்", "sunburst core")
}

enum class MiddlePattern(val taName: String, val enName: String) {
    INTERLOCKING_LOOPS("பின்னல் கம்பி வளைவுகள்", "interlocking Sikku loops"),
    PETAL_CROWN("மலர் இதழ் வரிசை", "layered floral petals"),
    WAVE_RIBBONS("நெளி அலைக் கோடுகள்", "flowing wave ribbons"),
    STEPPED_GOPURAM("கோபுரப் படி அமைப்பு", "stepped temple gopuram projections"),
    PEACOCK_PLUMES("தோகைக் கண் இதழ்கள்", "peacock-eye plumes"),
    DIAGONAL_LATTICE("குறுக்கு வைர வலை", "criss-cross diamond lattice"),
    TEARDROP_RING("தீபச் சுடர் வளையம்", "teardrop flame ring"),
    HEART_VINE("வெற்றிலை இதழ் வளைவு", "heart-shaped leaf vines"),
    STAR_POLYGON("நட்சத்திரப் பின்னல்", "overlapping star polygon"),
    CURL_PINWHEEL("சுழல் சக்கர வளைவு", "pinwheel curl arms")
}

enum class OuterBorder(val taName: String, val enName: String) {
    SCALLOP_ARCHES("வளைவுத் தோரண எல்லை", "scalloped lace arches"),
    KAAVI_RING("செங்காவி வட்ட எல்லை", "traditional red Kaavi ring"),
    CORNER_CURLS("மூலை முத்துச் சுருள்", "corner pearl curls"),
    LOTUS_TIPS("வெளி தாமரை முனைகள்", "pointed lotus tips"),
    PEARL_BEADS("முத்துப் புள்ளி மாலை", "beaded pearl garland"),
    TEMPLE_CROWN("கலச மகுட முனைகள்", "kalash crown finials"),
    DOUBLE_HALO("இரட்டை ஒளி வளையம்", "double concentric halo"),
    LEAF_GARLAND("மாவிலை தோரண எல்லை", "mango-leaf border"),
    DIAMOND_TIPS("வைர முனைக் காவல்", "diamond corner tips"),
    SQUARE_PADI("படி கோல எல்லை", "geometric Padi frame")
}

enum class KolamPaletteTheme {
    PONGAL_CLASSIC,   // Gold + Kumkum + Kaavi
    MAYIL_TEAL,       // Teal + Emerald + Gold
    MARIGOLD_FEST,    // Turmeric + Kumkum + Green
    JASMINE_KAAVI,    // Chalk White + Kaavi + Kumkum
    LOTUS_ROSE,       // Magenta + Gold + Chalk
    HARVEST_GREEN     // Emerald + Gold + Kaavi
}

data class KolamRecipe(
    val folds: Int,
    val center: CenterMotif,
    val middle: MiddlePattern,
    val border: OuterBorder,
    val palette: KolamPaletteTheme,
    val rotationOffsetDeg: Float = 0f,
    val innerScale: Float = 1f
)

data class KolamStep(
    val stepNumber: Int,
    val title: BilingualText,
    val instruction: BilingualText
)

data class KolamDesign(
    val id: String,
    val designType: KolamDesignType? = null,
    val recipe: KolamRecipe? = null,
    val name: BilingualText,
    val shortTagline: BilingualText,
    val culturalMeaning: BilingualText,
    val pongalDay: PongalDay,
    val style: KolamStyle,
    val difficulty: KolamDifficulty,
    val pulliSpec: BilingualText,
    val gridType: PulliGridType,
    val estimatedMinutes: Int,
    val steps: List<KolamStep>
)
