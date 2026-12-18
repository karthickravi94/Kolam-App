package com.example.data

import com.example.model.BilingualText
import com.example.model.CenterMotif
import com.example.model.CenterMotif.*
import com.example.model.KolamDesign
import com.example.model.KolamDifficulty
import com.example.model.KolamDifficulty.*
import com.example.model.KolamPaletteTheme
import com.example.model.KolamPaletteTheme.*
import com.example.model.KolamRecipe
import com.example.model.KolamStep
import com.example.model.KolamStyle
import com.example.model.KolamStyle.*
import com.example.model.MiddlePattern
import com.example.model.MiddlePattern.*
import com.example.model.OuterBorder
import com.example.model.OuterBorder.*
import com.example.model.PongalDay
import com.example.model.PulliGridType
import com.example.model.PulliGridType.*

internal fun buildRecipeDesign(
    id: String,
    taName: String,
    enName: String,
    taTag: String,
    enTag: String,
    taMeaning: String,
    enMeaning: String,
    day: PongalDay,
    style: KolamStyle,
    difficulty: KolamDifficulty,
    grid: PulliGridType,
    minutes: Int,
    folds: Int,
    center: CenterMotif,
    middle: MiddlePattern,
    border: OuterBorder,
    palette: KolamPaletteTheme,
    rotDeg: Float = 0f,
    innerScale: Float = 1f
): KolamDesign {
    val recipe = KolamRecipe(
        folds = folds,
        center = center,
        middle = middle,
        border = border,
        palette = palette,
        rotationOffsetDeg = rotDeg,
        innerScale = innerScale
    )
    return KolamDesign(
        id = id,
        recipe = recipe,
        name = BilingualText(taName, enName),
        shortTagline = BilingualText(taTag, enTag),
        culturalMeaning = BilingualText(taMeaning, enMeaning),
        pongalDay = day,
        style = style,
        difficulty = difficulty,
        pulliSpec = grid.spec,
        gridType = grid,
        estimatedMinutes = minutes,
        steps = listOf(
            KolamStep(
                1,
                BilingualText("புள்ளி அமைப்பு: ${grid.spec.ta}", "Grid: ${grid.spec.en}"),
                BilingualText(
                    "சுத்தமான வாசலில் ${grid.spec.ta} என்ற அமைப்பில் சம இடைவெளியுடன் புள்ளிகளை வைக்கவும்.",
                    "Mark ${grid.spec.en} evenly on a freshly swept threshold to anchor symmetry."
                )
            ),
            KolamStep(
                2,
                BilingualText("மைய வடிவம்: ${center.taName}", "Center: ${center.enName.replaceFirstChar { it.uppercase() }}"),
                BilingualText(
                    "நடுப் புள்ளிகளைச் சுற்றி அழகிய ${center.taName} வடிவத்தைக் கவனமாக வரையவும்.",
                    "Draw the central ${center.enName} around the middle anchor dots."
                )
            ),
            KolamStep(
                3,
                BilingualText("நடு அடுக்கு: ${middle.taName}", "Middle: ${middle.enName.replaceFirstChar { it.uppercase() }}"),
                BilingualText(
                    "மையத்தைச் சுற்றி $folds திசைகளிலும் சமச்சீராக ${middle.taName} அமைக்கவும்.",
                    "Radiate ${middle.enName} evenly across all $folds symmetry folds around the center."
                )
            ),
            KolamStep(
                4,
                BilingualText("வெளி எல்லை: ${border.taName}", "Border: ${border.enName.replaceFirstChar { it.uppercase() }}"),
                BilingualText(
                    "வெளிப்புறப் புள்ளிகளை இணைத்து ${border.taName} வரைந்து வடிவத்தை மூடவும்.",
                    "Enclose the outer perimeter dots with ${border.enName} to frame the kolam."
                )
            ),
            KolamStep(
                5,
                BilingualText("வண்ணம் & செங்காவி பொட்டு", "Festive Color & Kaavi Accent"),
                BilingualText(
                    "மையத்தில் குங்குமப் பொட்டும் வெளியில் செங்காவி வண்ணமும் இட்டு மங்கலமாக நிறைவு செய்யவும்.",
                    "Finish with a bright center bindu dot and crisp Kaavi/turmeric festive accents."
                )
            )
        )
    )
}

object EverydayKolamRecipes {

    val designs: List<KolamDesign> = listOf(
        buildRecipeDesign(
            "malligai_3x3", "மல்லிகை மொட்டு (3×3)", "Jasmine Bud Pulli (3×3)",
            "9 புள்ளியில் எளிய மல்லிகை மொட்டு", "4-petal jasmine bud on 9 dots",
            "அதிகாலை நேரத்தில் மிக எளிதாகப் போடப்படும் 3×3 மல்லிகைக் கோலம்.", "A 3-minute morning jasmine bud for compact doorsteps.",
            PongalDay.DAILY, PULLI, EASY, NER_3X3, 3, 4,
            CROSS_PETAL, PETAL_CROWN, PEARL_BEADS, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "thulasi_maadam_3x3", "துளசி மாடக் கோலம் (3×3)", "Thulasi Courtyard Pulli (3×3)",
            "துளசி மாடத்திற்கு ஏற்ற சின்னப் படி கோலம்", "Compact geometric Padi for Thulasi altars",
            "துளசி மாடம் மற்றும் பூஜை மேடை முன் தினமும் வரையப்படும் எளிய கோலம்.", "Drawn daily before the Thulasi altar for serene morning prayers.",
            PongalDay.DAILY, PADI, EASY, NER_3X3, 3, 4,
            SQUARE_KATTAM, STEPPED_GOPURAM, CORNER_CURLS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "suriyan_oli_3x3", "காலைக் கதிர் (3×3)", "Dawn Sunburst Pulli (3×3)",
            "9 புள்ளியில் சுடர் விடும் சின்னக் கதிர்", "Radiant 8-ray sunburst on 9 dots",
            "காலை சூரிய ஒளியை வரவேற்கும் சிறிய கதிரவன் புள்ளி கோலம்.", "Welcomes morning sunlight across 9 straight dots.",
            PongalDay.DAILY, PULLI, EASY, NER_3X3, 3, 8,
            SUNBURST_CORE, TEARDROP_RING, DOUBLE_HALO, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "pavazham_3x3", "பவழச் சுருள் (3×3)", "Coral Swirl Sikku (3×3)",
            "ஒற்றை இழைப் பின்னல் 3×3 கோலம்", "Single-flow 3×3 Sikku pinwheel",
            "தொடக்க நிலைப் பயிற்சியாளர்களுக்கான சுழல் சக்கர 3×3 சிக்கு.", "An easy clockwise swirl for learning continuous Sikku strokes.",
            PongalDay.DAILY, SIKKU, EASY, NER_3X3, 4, 4,
            SIKKU_KNOT, CURL_PINWHEEL, KAAVI_RING, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "kumkum_pottu_3x3", "குங்குமப் பொட்டு (3×3)", "Kumkum Medallion (3×3)",
            "நெற்றிப் பொட்டு போன்ற எளிய வட்டக் கோலம்", "Symmetrical bindu rosette on 9 dots",
            "மங்கலக் குங்குமத்தை நினைவூட்டும் தினசரி 3×3 பூக்கோலம்.", "A compact bindu rosette celebrating daily auspiciousness.",
            PongalDay.DAILY, PULLI, EASY, NER_3X3, 3, 6,
            FLOWER_ROSETTE, HEART_VINE, LOTUS_TIPS, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "deepa_chinna_4x4", "சின்ன தீபக் கோலம் (4×4)", "Morning Diya Pulli (4×4)",
            "16 புள்ளியில் நான்கு தீபச் சுடர் கோலம்", "Four glowing lamp flames on 4×4 dots",
            "வாசலில் விளக்கேற்றியது போலத் தோன்றும் 4×4 தீபப் புள்ளி கோலம்.", "Four oil-lamp flames radiating from a 4×4 square grid.",
            PongalDay.DAILY, PULLI, EASY, NER_4X4, 4, 4,
            DIAMOND_CORE, TEARDROP_RING, TEMPLE_CROWN, PONGAL_CLASSIC, 45f
        ),
        buildRecipeDesign(
            "sangu_chuzhi_4x4", "சங்குச் சுழி கோலம் (4×4)", "Conch Swirl Pulli (4×4)",
            "வலம்புரிச் சுருள் கொண்ட 4×4 கோலம்", "Spiral conch center with 4×4 curls",
            "சங்கு சக்கர மங்கலத்தைத் தரும் 16-புள்ளி சுழல் கோலம்.", "Spiral conch motif framed by smooth 4-fold Sikku curves.",
            PongalDay.DAILY, SIKKU, EASY, NER_4X4, 5, 4,
            SPIRAL_CONCH, INTERLOCKING_LOOPS, CORNER_CURLS, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "thamarai_aalilai_4x4", "ஆலிலைக் கோலம் (4×4)", "Banyan Leaf Pulli (4×4)",
            "16 புள்ளியில் நான்கு ஆலிலை இதழ் கோலம்", "Four sacred leaf petals on 4×4 grid",
            "இயற்கை இலை வடிவத்தில் அமைந்த எளிய 4×4 காலைக் கோலம்.", "Organic four-leaf symmetry anchored on 16 straight dots.",
            PongalDay.DAILY, PULLI, EASY, NER_4X4, 5, 4,
            LOTUS_BUD, HEART_VINE, LEAF_GARLAND, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "kattam_padi_4x4", "சதுரக் கட்டக் கோலம் (4×4)", "Checker Padi Pulli (4×4)",
            "நேர்க்கோடுகள் கொண்ட 4×4 படி கோலம்", "Crisp stepped-square Padi on 4×4 dots",
            "நான்கு மூலைகளும் நேர்த்தியாக அமையும் 4×4 கட்டப் படி கோலம்.", "Crisp parallel lines forming stepped temple frames on 4×4 dots.",
            PongalDay.DAILY, PADI, EASY, NER_4X4, 4, 4,
            SQUARE_KATTAM, DIAGONAL_LATTICE, SQUARE_PADI, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "muththu_malai_4x4", "முத்து மாலை கோலம் (4×4)", "Pearl Garland Pulli (4×4)",
            "முத்துப் புள்ளி அலங்கார 4×4 பூக்கோலம்", "Bearded pearl border around 4×4 rosette",
            "சிறு முத்துப் புள்ளிகளால் அழகுபெறும் தினசரி 4×4 கோலம்.", "Soft 8-petal flower encircled by alternating pearl beads.",
            PongalDay.DAILY, PULLI, EASY, NER_4X4, 5, 8,
            FLOWER_ROSETTE, PETAL_CROWN, PEARL_BEADS, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "karumbu_nool_4x4", "கரும்பு நூல் சிக்கு (4×4)", "Sugarcane Knot Sikku (4×4)",
            "4×4 புள்ளியில் அழகிய கரும்புக் கம்பி பின்னல்", "Continuous wave ribbons over 4×4 dots",
            "கரும்புத் துண்டுகள் போன்ற வளைவுகளைக் கொண்ட தினசரி சிக்கு.", "Flowing wave ribbons curving cleanly around 16 dots.",
            PongalDay.DAILY, SIKKU, EASY, NER_4X4, 5, 4,
            CROSS_PETAL, WAVE_RIBBONS, DOUBLE_HALO, HARVEST_GREEN, 45f
        ),
        buildRecipeDesign(
            "poovarasam_4x4", "பூவரசம் பூ (4×4)", "Portia Blossom Pulli (4×4)",
            "அடுக்கு இதழ் 4×4 காலைப் பூக்கோலம்", "8-fold floral star on 4×4 dots",
            "கிராமப்புற வாசல்களில் அடிக்கடி வரையப்படும் பூவரசம் பூ கோலம்.", "Inspired by bright yellow Poovarasam blossoms along village lanes.",
            PongalDay.DAILY, RANGOLI, EASY, NER_4X4, 5, 8,
            SOLAR_WHEEL, DIAMOND_TIPS.let { STAR_POLYGON }, SCALLOP_ARCHES, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "then_koodu_531", "தேன்கூடு புள்ளி (5-3-1)", "Honeycomb Pulli (5-3-1)",
            "13 புள்ளியில் அறுகோண தேன்கூடு கோலம்", "Hexagonal honeycomb on 1-3-5-3-1 dots",
            "இடுக்குப் புள்ளியில் எளிமையாக அமையும் 6-பக்க தேன்கூடு கோலம்.", "Crisp 6-fold geometric lattice on 13 diamond dots.",
            PongalDay.DAILY, PULLI, EASY, IDUKKU_5X5, 4, 6,
            CHAKRA_STAR, DIAGONAL_LATTICE, DIAMOND_TIPS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "sembaruthi_531", "செம்பருத்திப் பூ (5-3-1)", "Hibiscus Blossom (5-3-1)",
            "5-3-1 புள்ளியில் ஐந்து இதழ் செம்பருத்தி", "Bold hibiscus flower on 13 dots",
            "மங்கலச் செம்பருத்தி இதழ்களைப் போல விரியும் எளிய இடுக்குப் புள்ளி.", "Five-to-six broad hibiscus petals radiating from a central core.",
            PongalDay.DAILY, RANGOLI, EASY, IDUKKU_5X5, 5, 6,
            LOTUS_BUD, PETAL_CROWN, LOTUS_TIPS, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "kaveri_alai_531", "காவிரி அலை சிக்கு (5-3-1)", "Kaveri Ripple Sikku (5-3-1)",
            "ஆற்றின் அலை போன்ற 5-3-1 சிக்கு கோலம்", "River-ripple Sikku on 13 dots",
            "காவிரி நதியின் அலைகளைப் போல் சுழலும் 5-3-1 கம்பி கோலம்.", "Graceful river ripples weaving around 13 staggered dots.",
            PongalDay.DAILY, SIKKU, EASY, IDUKKU_5X5, 5, 6,
            SIKKU_KNOT, WAVE_RIBBONS, SCALLOP_ARCHES, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "kalasa_mudi_531", "கலச முடி கோலம் (5-3-1)", "Kalash Crest Pulli (5-3-1)",
            "பூஜை அறைக்கு ஏற்ற கலசப் புள்ளி கோலம்", "Sacred Kalash finial on 13 dots",
            "பூஜை அறைக்கும் நிலைப்படிக்கும் மங்கலம் தரும் கலசக் கோலம்.", "Four temple finials crowning a balanced 1-3-5-3-1 diamond.",
            PongalDay.DAILY, PADI, EASY, IDUKKU_5X5, 5, 4,
            DIAMOND_CORE, STEPPED_GOPURAM, TEMPLE_CROWN, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "kanakambaram_5x5", "கனகாம்பரப் பூ (5×5)", "Firecracker Flower Pulli (5×5)",
            "25 புள்ளியில் அழகிய 8-இதழ் காலைக் கோலம்", "8-petal Kanakambaram bloom on 5×5 dots",
            "தினசரி வாசலில் சரமாகத் தொடுக்கும் கனகாம்பரப் பூ போன்ற கோலம்.", "Warm 8-petal floral rosette framed on a 5×5 grid.",
            PongalDay.DAILY, PULLI, EASY, NER_5X5, 6, 8,
            FLOWER_ROSETTE, HEART_VINE, PEARL_BEADS, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "pavalamalli_5x5", "பவளமல்லி சிக்கு (5×5)", "Coral Jasmine Sikku (5×5)",
            "25 புள்ளியில் 4-மூலை பவளமல்லி பின்னல்", "Interlocking 5×5 coral jasmine Sikku",
            "அதிகாலை வாசலில் பூக்கும் பவளமல்லியை நினைவூட்டும் சிக்கு கோலம்.", "Interlaced 4-fold Sikku loops with red Kaavi center points.",
            PongalDay.DAILY, SIKKU, EASY, NER_5X5, 6, 4,
            CROSS_PETAL, INTERLOCKING_LOOPS, KAAVI_RING, JASMINE_KAAVI, 45f
        ),
        buildRecipeDesign(
            "thumbai_poo_5x5", "தும்பைப் பூ கோலம் (5×5)", "Thumbai White Flower (5×5)",
            "தூய வெண்ணிற 5×5 அரிசி மாவு கோலம்", "Pure white rice-flour 8-petal Thumbai",
            "எளிமைக்கும் தூய்மைக்கும் பெயர் பெற்ற தும்பைப் பூ 5×5 கோலம்.", "Pure white rice-flour symmetry inspired by Thumbai blossoms.",
            PongalDay.DAILY, PULLI, EASY, NER_5X5, 5, 8,
            LOTUS_BUD, TEARDROP_RING, SCALLOP_ARCHES, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "chandra_mandalam_5x5", "சந்திர மண்டலம் (5×5)", "Crescent Moon Pulli (5×5)",
            "நிலவின் குளிர்ச்சியைத் தரும் 5×5 வட்டக் கோலம்", "Cool lunar mandala on 5×5 dots",
            "மாலை நேரத்திலும் அதிகாலையிலும் வரையப்படும் குளிர் நிலா கோலம்.", "Balanced 8-fold lunar halo framed by double white rings.",
            PongalDay.DAILY, PULLI, EASY, NER_5X5, 6, 8,
            SPIRAL_CONCH, CURL_PINWHEEL, DOUBLE_HALO, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "gopura_vasal_5x5", "கோபுர வாசல் படி (5×5)", "Gopuram Threshold (5×5)",
            "நான்கு திசை கோபுரங்கள் கொண்ட 5×5 படி கோலம்", "Four temple towers on 5×5 Ner Pulli",
            "ஆலய கோபுர வடிவத்தில் அமைந்த மங்கலப் படிப் புள்ளி கோலம்.", "Stepped temple gopuram borders rising on all four sides.",
            PongalDay.DAILY, PADI, EASY, NER_5X5, 6, 4,
            SQUARE_KATTAM, STEPPED_GOPURAM, SQUARE_PADI, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "neelambari_5x5", "நீலாம்பரி நட்சத்திரம் (5×5)", "Neelambari Star Lattice (5×5)",
            "25 புள்ளியில் பின்னப்பட்ட நட்சத்திர வலை", "Woven star polygon on 5×5 dots",
            "கோல இழைகள் குறுக்காகப் பின்னி நட்சத்திரம் உருவாகும் அழகுக் கோலம்.", "Crisp overlapping star lines weaving across 25 straight dots.",
            PongalDay.DAILY, SIKKU, EASY, NER_5X5, 6, 8,
            CHAKRA_STAR, STAR_POLYGON, DIAMOND_TIPS, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "punnai_malai_5x5", "புன்னை மலர் (5×5)", "Punnai Blossom Pulli (5×5)",
            "மஞ்சள் & பச்சை இணைந்த 5×5 பூக்கோலம்", "Golden-green floral wheel on 5×5 dots",
            "பசுமையும் பொன்னிறமும் கொண்ட தினசரி அலங்கார 5×5 கோலம்.", "Alternating green leaf garlands and golden inner petals.",
            PongalDay.DAILY, RANGOLI, EASY, NER_5X5, 6, 6,
            SOLAR_WHEEL, PETAL_CROWN, LEAF_GARLAND, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "sangu_nool_5x5", "சங்கு நூல் கோலம் (5×5)", "Conch Thread Sikku (5×5)",
            "சுருள் முனைகள் கொண்ட 5×5 கம்பி கோலம்", "Pinwheel curls on 5×5 square grid",
            "சங்கின் சுருள் போல நான்கு திசையும் சுழலும் தினசரி கோலம்.", "Smooth curling arms radiating gracefully across 25 dots.",
            PongalDay.DAILY, SIKKU, EASY, NER_5X5, 6, 8,
            SPIRAL_CONCH, CURL_PINWHEEL, CORNER_CURLS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "arali_poo_6x6", "அரளிப் பூ கோலம் (6×6)", "Oleander Blossom Pulli (6×6)",
            "36 புள்ளியில் சீரான 6-இதழ் பூக்கோலம்", "Balanced 6-petal flower on 6×6 dots",
            "நடுத்தர வாசல்களுக்கு ஏற்ற 6×6 நேர் புள்ளி மலர்க் கோலம்.", "Graceful 6-fold blossom proportioned for 36-dot courtyards.",
            PongalDay.DAILY, PULLI, EASY, NER_6X6, 7, 6,
            FLOWER_ROSETTE, PETAL_CROWN, SCALLOP_ARCHES, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "mutharam_6x6", "முத்தாரம் கோலம் (6×6)", "Pearl Necklace Pulli (6×6)",
            "36 புள்ளியில் முத்து வளைய 6×6 கோலம்", "Double-ring pearl lattice on 6×6 dots",
            "முத்தாரம் போல வரிசையாகப் புள்ளிகள் இணையும் 6×6 கோலம்.", "Double concentric pearl beads framing a crisp 6×6 Sikku knot.",
            PongalDay.DAILY, SIKKU, EASY, NER_6X6, 7, 8,
            SIKKU_KNOT, INTERLOCKING_LOOPS, PEARL_BEADS, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "kumbakonam_padi_6x6", "கும்பகோணம் படி கோலம் (6×6)", "Kumbakonam Padi (6×6)",
            "பாரம்பரியக் காவி பட்டை 6×6 படி கோலம்", "Classic Kumbakonam Kaavi Padi on 6×6 dots",
            "கும்பகோணம் அக்ரஹார வாசல்களில் போடப்படும் நேர்த்தியான படி கோலம்.", "Architectural double-line Padi border accented in red Kaavi.",
            PongalDay.DAILY, PADI, MEDIUM, NER_6X6, 8, 4,
            DIAMOND_CORE, STEPPED_GOPURAM, SQUARE_PADI, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "marudhani_6x6", "மருதாணி இலை கோலம் (6×6)", "Henna Leaf Pulli (6×6)",
            "பசுமை & செங்காவி இணைந்த 6×6 இலைக் கோலம்", "8-fold henna leaf filigree on 6×6 dots",
            "மருதாணி இலைகளின் நெளிவைப் போல நுட்பமான 6×6 புள்ளி கோலம்.", "Fine henna-inspired teardrop leaves arranged in 8-fold symmetry.",
            PongalDay.DAILY, PULLI, EASY, NER_6X6, 7, 8,
            LOTUS_BUD, HEART_VINE, LEAF_GARLAND, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "thamarai_kulam_6x6", "தாமரைக் குளம் (6×6)", "Lotus Pond Pulli (6×6)",
            "36 புள்ளியில் விரியும் தாமரைக் குளக் கோலம்", "8-petal pond lotus on 6×6 Ner Pulli",
            "நீர் அலையும் தாமரையும் இணைந்த அமைதியான 6×6 காலைக் கோலம்.", "Serene floating lotus encircled by rippling wave ribbons.",
            PongalDay.DAILY, RANGOLI, MEDIUM, NER_6X6, 8, 8,
            CROSS_PETAL, WAVE_RIBBONS, LOTUS_TIPS, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "velli_kizhamai_6x6", "வெள்ளிக்கிழமை கோலம் (6×6)", "Friday Pooja Pulli (6×6)",
            "வெள்ளி, செவ்வாய் சிறப்பு ஐஸ்வர்ய 6×6 கோலம்", "Auspicious Friday pooja kolam on 6×6 dots",
            "வெள்ளிக்கிழமை காலை பூஜைக்காக வரையப்படும் மங்கல சக்கரக் கோலம்.", "Drawn on auspicious Fridays to invite peace and prosperity.",
            PongalDay.DAILY, PULLI, EASY, NER_6X6, 7, 8,
            SOLAR_WHEEL, DIAGONAL_LATTICE, TEMPLE_CROWN, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "mayil_kan_7531", "மயில் கண் புள்ளி (7-5-3-1)", "Peacock Eye Pulli (7-5-3-1)",
            "வைரப் புள்ளியில் எளிமையான மயில் கண் வடிவம்", "Diamond-grid peacock eye plumes",
            "7-5-3-1 வைரப் புள்ளியில் எளிதாக வரையக்கூடிய மயில் தோகைக் கோலம்.", "Graceful peacock eye plumes balanced on a 7-dot diamond grid.",
            PongalDay.DAILY, RANGOLI, MEDIUM, DIAMOND_7, 8, 8,
            FLOWER_ROSETTE, PEACOCK_PLUMES, SCALLOP_ARCHES, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "vilakku_thoranam_7531", "விளக்குத் தோரணம் (7-5-3-1)", "Lamp Garland Pulli (7-5-3-1)",
            "8 தீபச் சுடர்கள் சுழலும் 7-5-3-1 கோலம்", "8-flame garland on 7-dot diamond grid",
            "வைரப் புள்ளிகளைச் சுற்றி எட்டுத் தீபங்கள் ஒளிரும் மாலைக் கோலம்.", "Eight glowing diya droplets ringed around a 7-dot diamond.",
            PongalDay.DAILY, PULLI, EASY, DIAMOND_7, 7, 8,
            SUNBURST_CORE, TEARDROP_RING, DOUBLE_HALO, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "chembulingam_7531", "நெளிப் பூட்டு கோலம் (7-5-3-1)", "Woven Knot Pulli (7-5-3-1)",
            "சிக்குப் பின்னல் கொண்ட 7-5-3-1 தினசரி கோலம்", "Interlocking Sikku knot on 7-dot diamond",
            "எளிமையாகப் பின்னிச் செல்லும் 7-5-3-1 வைர சிக்கு கோலம்.", "Continuous ribbon weave wrapping neatly around 7-5-3-1 dots.",
            PongalDay.DAILY, SIKKU, MEDIUM, DIAMOND_7, 8, 4,
            SIKKU_KNOT, INTERLOCKING_LOOPS, CORNER_CURLS, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "kovil_kalasam_7531", "கோவில் கலசப் படி (7-5-3-1)", "Temple Spire Pulli (7-5-3-1)",
            "நான்கு திசைக் கலசங்கள் கொண்ட 7-5-3-1 கோலம்", "4-way temple spire on 7-dot diamond",
            "கோவில் பிரகாரக் கோலங்களைப் போல் தோற்றம் தரும் எளிய வைரக் கோலம்.", "Stepped temple projections radiating from a diamond heart.",
            PongalDay.DAILY, PADI, MEDIUM, DIAMOND_7, 8, 4,
            DIAMOND_CORE, STEPPED_GOPURAM, TEMPLE_CROWN, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "shenbagam_7x7", "செண்பகப் பூ (7×7)", "Champak Blossom (7×7)",
            "49 புள்ளியில் விரியும் செண்பக மலர்க் கோலம்", "12-petal Champak mandala on 7×7 dots",
            "மணம் வீசும் செண்பக மலரைப் போல் 12 இதழ்கள் கொண்ட 7×7 கோலம்.", "Twelve delicate petals blooming smoothly over 49 straight dots.",
            PongalDay.DAILY, PULLI, MEDIUM, NER_7X7, 9, 12,
            LOTUS_BUD, PETAL_CROWN, PEARL_BEADS, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "kadambam_7x7", "கதம்ப மாலை (7×7)", "Kadambam Garland (7×7)",
            "பல்வகை இதழ்கள் இணைந்த 7×7 கதம்பக் கோலம்", "Mixed floral garland on 7×7 Ner Pulli",
            "பல மலர்களைத் தொடுத்த கதம்ப மாலை போன்ற அழகிய 7×7 கோலம்.", "A lush multi-petal wreath combining marigold, leaf, and lotus accents.",
            PongalDay.DAILY, RANGOLI, MEDIUM, NER_7X7, 10, 8,
            FLOWER_ROSETTE, HEART_VINE, LEAF_GARLAND, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "nandiyavattai_7x7", "நந்தியாவட்டை (7×7)", "Pinwheel Jasmine (7×7)",
            "49 புள்ளியில் சுழலும் நந்தியாவட்டை பூ", "8-arm pinwheel jasmine on 7×7 dots",
            "தூய வெண்ணிற நந்தியாவட்டை மலர் போலச் சுழலும் தினசரி கோலம்.", "Eight graceful pinwheel arms rotating over a 7×7 grid.",
            PongalDay.DAILY, SIKKU, MEDIUM, NER_7X7, 9, 8,
            SPIRAL_CONCH, CURL_PINWHEEL, KAAVI_RING, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "thanjavur_thattu_7x7", "தஞ்சாவூர் தட்டுப் பூ (7×7)", "Thanjavur Plate Mandala (7×7)",
            "தஞ்சாவூர் கலைத்தட்டு வடிவ 7×7 கோலம்", "Ornate Thanjavur medallion on 7×7 grid",
            "தஞ்சாவூர் கலைநயத்தைப் பிரதிபலிக்கும் 8-முனைப் புள்ளி கோலம்.", "Inspired by classical Thanjavur brass plates with fine geometric rays.",
            PongalDay.DAILY, PULLI, MEDIUM, NER_7X7, 10, 8,
            CHAKRA_STAR, STAR_POLYGON, DIAMOND_TIPS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "vaigai_padi_7x7", "வைகைப் படி கோலம் (7×7)", "Vaigai Threshold Padi (7×7)",
            "மதுரை மரபு செங்காவி 7×7 படி கோலம்", "Madurai heritage Padi kolam on 7×7 dots",
            "மதுரை வீதிகளில் காலை வேளையில் போடப்படும் கம்பீரமான 7×7 படி கோலம்.", "Traditional Madurai courtyard Padi design with crisp stepped corners.",
            PongalDay.DAILY, PADI, MEDIUM, NER_7X7, 9, 4,
            SQUARE_KATTAM, STEPPED_GOPURAM, SQUARE_PADI, JASMINE_KAAVI
        ),
        buildRecipeDesign(
            "nithya_kalyani_8_ring", "நித்ய கல்யாணி (8-திசை)", "Periwinkle Wheel (8-Ray)",
            "வட்டப் புள்ளியில் 5 நிமிட பூக்கோலம்", "Quick 5-minute 8-ray floral wheel",
            "நேர் புள்ளி இல்லாமலேயே எளிதாக வட்டமாகப் போடும் 8-இதழ் கோலம்.", "Effortless 8-fold radial flower guided by two concentric rings of dots.",
            PongalDay.DAILY, PULLI, EASY, CONCENTRIC_8, 5, 8,
            CROSS_PETAL, PETAL_CROWN, SCALLOP_ARCHES, LOTUS_ROSE
        ),
        buildRecipeDesign(
            "surya_kiranam_8_ring", "சூரிய கிரணம் (8-திசை)", "Morning Ray Mandala (8-Ray)",
            "8-திசை வட்டப் புள்ளியில் ஒளி வீசும் கதிர்", "Crisp 8-ray morning sun mandala",
            "தினசரி காலை சூரிய வணக்கத்திற்கு ஏற்ற எளிய வட்டக் கோலம்.", "Symmetrical morning rays framed by double concentric chalk rings.",
            PongalDay.DAILY, PULLI, EASY, CONCENTRIC_8, 5, 8,
            SUNBURST_CORE, DIAGONAL_LATTICE, DOUBLE_HALO, MARIGOLD_FEST
        ),
        buildRecipeDesign(
            "mullai_valayam_8_ring", "முல்லை வளையம் (8-திசை)", "Mullai Wreath (8-Ray)",
            "வட்ட வடிவ முல்லை இலை & பூக் கோலம்", "Circular Mullai floral wreath on 8 rays",
            "அடுக்கு முல்லை இதழ்களால் சுற்றப்பட்ட இனிமையான வட்டக் கோலம்.", "Interlocking circular loops crowned with fresh leaf garlands.",
            PongalDay.DAILY, SIKKU, EASY, CONCENTRIC_8, 6, 8,
            SIKKU_KNOT, INTERLOCKING_LOOPS, LEAF_GARLAND, HARVEST_GREEN
        ),
        buildRecipeDesign(
            "ratham_chakra_8_ring", "ரதச் சக்கரம் (8-திசை)", "Temple Chariot Wheel (8-Ray)",
            "தேர் சக்கரம் போன்ற 8-கதிர் வட்டக் கோலம்", "8-spoke temple chariot wheel kolam",
            "கோவில் தேரின் சக்கரத்தைப் போல் கம்பீரமாகச் சுழலும் வட்டக் கோலம்.", "Majestic 8-spoke wheel inspired by Tamil temple chariot carvings.",
            PongalDay.DAILY, PADI, EASY, CONCENTRIC_8, 6, 8,
            SOLAR_WHEEL, STAR_POLYGON, PEARL_BEADS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "navarathna_12_ring", "நவரத்தின வட்டம் (12-திசை)", "12-Ray Jewel Mandala",
            "12 திசை வட்டப் புள்ளியில் அழகிய மலர்ச் சக்கரம்", "12-fold gemstone floral wheel",
            "12 மாதங்களையும் குறிக்கும் விதமாக 12 இதழ்களுடன் கூடிய மங்கலக் கோலம்.", "Twelve delicate petals symbolizing harmony across every month.",
            PongalDay.DAILY, RANGOLI, MEDIUM, CONCENTRIC_12, 8, 12,
            FLOWER_ROSETTE, TEARDROP_RING, KAAVI_RING, MAYIL_TEAL
        ),
        buildRecipeDesign(
            "poorna_pushpam_6x6", "பூர்ண புஷ்பம் (6×6)", "Full Bloom Pulli (6×6)",
            "36 புள்ளியில் எளிமையான அடுக்கு இதழ் கோலம்", "Layered 8-petal bloom on 6×6 grid",
            "குறைந்த நேரத்தில் முழுமையான தோற்றம் தரும் 6×6 அடுக்குப் பூ.", "Balanced petal layers anchored across a 6×6 straight grid.",
            PongalDay.DAILY, PULLI, EASY, NER_6X6, 6, 8,
            LOTUS_BUD, HEART_VINE, LOTUS_TIPS, PONGAL_CLASSIC
        ),
        buildRecipeDesign(
            "pazhani_padi_5x5", "பழனிப் படி கோலம் (5×5)", "Hill Temple Steps (5×5)",
            "மலைக்கோவில் படிகள் போன்ற 5×5 புள்ளி கோலம்", "Stepped hill-temple lattice on 5×5 dots",
            "பக்தியும் நேர்த்தியும் இணைந்த எளிய 5×5 படிப் புள்ளி கோலம்.", "Crisp stepped arms extending cleanly from a central diamond.",
            PongalDay.DAILY, PADI, EASY, NER_5X5, 5, 4,
            DIAMOND_CORE, STEPPED_GOPURAM, DIAMOND_TIPS, JASMINE_KAAVI, 45f
        )
    )
}
