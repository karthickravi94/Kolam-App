package com.example.data

import com.example.model.BilingualText
import com.example.model.KolamDesign
import com.example.model.KolamDesignType
import com.example.model.KolamDifficulty
import com.example.model.KolamStep
import com.example.model.KolamStyle
import com.example.model.PongalDay
import com.example.model.PulliGridType

object KolamCatalog {

    private val signatureDesigns: List<KolamDesign> = listOf(
        KolamDesign(
            id = "pongal_paanai",
            designType = KolamDesignType.PONGAL_PAANAI,
            name = BilingualText("பொங்கல் பானை & கரும்பு", "Pongal Paanai & Sugarcane"),
            shortTagline = BilingualText(
                "பொங்கி வழியும் பானையுடன் கரும்புத் தோரணம்",
                "Overflowing brass pot framed by fresh sugarcane"
            ),
            culturalMeaning = BilingualText(
                "தைப் பொங்கல் அன்று வாசலில் வரையப்படும் முதன்மைக் கோலம். பொங்கி வழியும் பால் செழிப்பையும் மகிழ்ச்சியையும் குறிக்கிறது.",
                "The quintessential Thai Pongal courtyard kolam. The overflowing sweet rice pot symbolizes abundance, gratitude to nature, and prosperity."
            ),
            pongalDay = PongalDay.THAI_PONGAL,
            style = KolamStyle.RANGOLI,
            difficulty = KolamDifficulty.MEDIUM,
            pulliSpec = BilingualText("7×7 நேர் புள்ளி", "7×7 Ner Pulli"),
            gridType = PulliGridType.NER_7X7,
            estimatedMinutes = 15,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("7×7 நேர் புள்ளி வைத்தல்", "Place 7×7 Ner Pulli Grid"),
                    BilingualText(
                        "சுத்தமான வாசலில் 7 வரிசைகளில் தலா 7 நேர் புள்ளிகள் சம இடைவெளியில் வைக்கவும்.",
                        "Mark 7 rows of 7 evenly spaced straight rice-flour dots (Ner Pulli) as your anchor."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("பொங்கல் பானை வடிவம்", "Outline the Pongal Pot"),
                    BilingualText(
                        "மையப் புள்ளிகளைச் சுற்றி வட்டமான பானை, கழுத்துப் பகுதி மற்றும் இஞ்சி-மஞ்சள் கட்டை வரையவும்.",
                        "Draw the rounded belly of the clay pot around the center dots with a flared rim and turmeric collar."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("பால் பொங்கும் நுரை & கதிரவன்", "Add Overflowing Foam & Sun"),
                    BilingualText(
                        "பானையின் விளிம்பில் பொங்கி வழியும் நுரையையும் மேலே சூரியக் கிரணங்களையும் வரையவும்.",
                        "Sketch billowing milk-rice foam spilling from both sides and a radiant Sun crest above."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("இருபுறம் கரும்புத் தோரணம்", "Draw Twin Sugarcane Stalks"),
                    BilingualText(
                        "பானையின் இரு பக்கங்களிலும் கணுக்களுடன் கூடிய கரும்புகளையும் இலைகளையும் வரையவும்.",
                        "Frame both sides of the pot with segmented sugarcane stalks and arching emerald leaves."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("மஞ்சள், குங்குமம் & காவி வண்ணம்", "Fill Festive Colors & Kaavi"),
                    BilingualText(
                        "பானைக்குப் பொன் மஞ்சள், கரும்பிற்குப் பச்சை, சுற்றிலும் செங்காவி கோடுகள் இட்டு அழகுபடுத்தவும்.",
                        "Fill the pot with warm turmeric gold, leaves with emerald green, and finish with traditional red Kaavi borders."
                    )
                )
            )
        ),
        KolamDesign(
            id = "surya_mandala",
            designType = KolamDesignType.SURYA_MANDALA,
            name = BilingualText("சூரிய பகவான் மண்டலம்", "Surya Bhagavan Mandala"),
            shortTagline = BilingualText(
                "பன்னிரண்டு சுடர் கதிர்களுடன் கதிரவன் கோலம்",
                "Twelve-rayed Sun mandala for Thai Pongal sunrise"
            ),
            culturalMeaning = BilingualText(
                "உழவுக்கும் உயிர்களுக்கும் ஒளி தரும் சூரிய பகவானுக்கு நன்றி செலுத்தும் விதமாக தைப் பொங்கல் காலையில் வரையப்படுகிறது.",
                "Drawn at dawn on Thai Pongal to honor Surya, the Sun God, whose warmth ripens the harvest."
            ),
            pongalDay = PongalDay.THAI_PONGAL,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.MEDIUM,
            pulliSpec = BilingualText("8-கதிர் வட்டப் புள்ளி", "8-Ray Concentric Grid"),
            gridType = PulliGridType.CONCENTRIC_8,
            estimatedMinutes = 14,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("மையப் புள்ளி & வட்டப் புள்ளிகள்", "Mark Center & Radial Dots"),
                    BilingualText(
                        "மையத்தில் ஒரு புள்ளியும், அதைச் சுற்றி 8 திசைகளில் இரு வளையங்களாகப் புள்ளிகளும் வைக்கவும்.",
                        "Place a central dot surrounded by two concentric rings of 8 directional dots."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("உள் தாமரை வளையம்", "Draw Inner Sun Core"),
                    BilingualText(
                        "மையப் புள்ளியைச் சுற்றி 8 சிறிய இதழ்கள் கொண்ட உள் வட்டத்தை இணைக்கவும்.",
                        "Connect the inner ring into a crisp 8-petal solar core around the center dot."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("12 சுடர் கதிர்கள்", "Sculpt 12 Flame Rays"),
                    BilingualText(
                        "உள் வட்டத்திலிருந்து வெளிநோக்கி சுடர் போன்ற 12 சூரியக் கதிர்களைச் சமமாக வரையவும்.",
                        "Extend 12 alternating flame-tipped solar rays evenly outward from the inner ring."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("எண்கோணக் கவசம்", "Add Octagonal Temple Frame"),
                    BilingualText(
                        "கதிர்களைச் சுற்றி இரட்டை வட்டமும் கோண வடிவ வெளிப்புறக் கோடும் வரையவும்.",
                        "Enclose the rays with a double concentric halo and scalloped diamond points."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("கதிரவன் வண்ணம் & காவி", "Color with Turmeric & Kumkum"),
                    BilingualText(
                        "சூரிய மையத்தில் மஞ்சள், கதிர்களில் ஆரஞ்சு மற்றும் எல்லையில் காவி பூசி நிறைவு செய்யவும்.",
                        "Fill the center with bright turmeric gold, rays with vermilion, and rim with earthy Kaavi."
                    )
                )
            )
        ),
        KolamDesign(
            id = "thamarai_sikku",
            designType = KolamDesignType.THAMARAI_SIKKU,
            name = BilingualText("தாமரை சிக்கு கோலம்", "Thamarai Sikku Kolam"),
            shortTagline = BilingualText(
                "முடிவிலா இழைகளால் பின்னப்பட்ட தாமரைச் சிக்கு",
                "Continuous interwoven loop kolam forming a lotus"
            ),
            culturalMeaning = BilingualText(
                "புள்ளிகளைத் தொடாமல் சுற்றி வரும் கம்பி/சிக்கு கோலம், வாழ்வின் தொடர்ச்சியையும் அமைதியையும் உணர்த்துகிறது.",
                "An auspicious Sikku (Kambi) kolam whose unbroken rice-flour lines weave around dots without touching them, symbolizing harmony."
            ),
            pongalDay = PongalDay.BHOGI,
            style = KolamStyle.SIKKU,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("5×5 நேர் புள்ளி", "5×5 Ner Pulli"),
            gridType = PulliGridType.NER_5X5,
            estimatedMinutes = 10,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("5×5 புள்ளி அடுக்கு", "Set 5×5 Pulli Matrix"),
                    BilingualText(
                        "5 வரிசைகள் மற்றும் 5 நெடுவரிசைகளில் 25 புள்ளிகளை நேராக வைக்கவும்.",
                        "Place 25 straight dots in a 5×5 square matrix with uniform spacing."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("மையப் பூட்டு வளைவுகள்", "Loop Center Diamond Knot"),
                    BilingualText(
                        "நடுப் புள்ளியைச் சுற்றி நான்கு மூலைகளையும் இணைக்கும் சாய்வு வளைவுகளை வரையவும்.",
                        "Draw four interlocking figure-eight loops weaving around the center 3×3 dots."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("மூலைச் சுழல் பின்னல்", "Weave Corner Petal Loops"),
                    BilingualText(
                        "நான்கு மூலைப் புள்ளிகளையும் சுற்றி வளைந்து உள் கோடுகளுடன் இணையும்படி வரையவும்.",
                        "Curve smoothly around the four corner dots and return back into the central weave."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("தாமரை இதழ் முடிச்சு", "Add Outer Lotus Petals"),
                    BilingualText(
                        "நான்கு பக்க நடுப்பகுதிகளில் மென்மையான தாமரை இதழ் வளைவுகளைச் சேர்க்கவும்.",
                        "Crown the four cardinal sides with gentle lotus-petal arches."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("காவி எல்லைக் கோடு", "Accent with Kaavi Dots"),
                    BilingualText(
                        "புள்ளிகளின் மேல் சிறிய குங்குமப் பொட்டும், இதழ் முனைகளில் காவித் தொடுதலும் இடவும்.",
                        "Dot the centers with auspicious kumkum red and trace a crisp Kaavi outline."
                    )
                )
            )
        ),
        KolamDesign(
            id = "kuthu_vilakku",
            designType = KolamDesignType.KUTHU_VILAKKU,
            name = BilingualText("குத்து விளக்கு கோலம்", "Kuthu Vilakku Kolam"),
            shortTagline = BilingualText(
                "ஐந்து முகத் தீபம் ஒளிரும் மங்கல விளக்குக் கோலம்",
                "Traditional five-wick Tamil brass lamp kolam"
            ),
            culturalMeaning = BilingualText(
                "போகிப் பண்டிகையன்று பழையன கழித்துப் புதிய ஒளியை வரவேற்கும் மங்கலக் குத்து விளக்குக் கோலம்.",
                "Drawn on Bhogi morning to welcome auspicious light, wisdom, and fresh beginnings into the home."
            ),
            pongalDay = PongalDay.BHOGI,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("1-3-5-7-5-3-1 சந்துப் புள்ளி", "7-Dot Diamond Pulli"),
            gridType = PulliGridType.DIAMOND_7,
            estimatedMinutes = 12,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("வைர வடிவப் புள்ளிகள்", "Place Diamond Pulli Grid"),
                    BilingualText(
                        "1-3-5-7-5-3-1 என்ற வரிசையில் வைர வடிவில் இடைப் புள்ளிகள் வைக்கவும்.",
                        "Arrange dots in a symmetrical diamond count: 1-3-5-7-5-3-1."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("விளக்கின் பீடம் & தண்டு", "Sketch Lamp Pedestal & Stem"),
                    BilingualText(
                        "கீழ்ப் புள்ளிகளை இணைத்து அகலமான பீடமும் நேர்த்தியான மையத் தண்டும் வரையவும்.",
                        "Connect the lower dots into a stepped lotus base rising into a slender pillar."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("அகல் & மகுடக் கலசம்", "Draw Oil Bowl & Kalash Top"),
                    BilingualText(
                        "மேல் பகுதியில் அகலமான எண்ணெய் தட்டும் அதன் உச்சியில் கலசக் கூம்பும் வரையவும்.",
                        "Shape the curved oil basin and top finial aligned with the upper apex dot."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("ஐந்து சுடர் தீபங்கள்", "Add Five Glowing Flames"),
                    BilingualText(
                        "விளக்கின் இருபுறமும் உச்சியிலும் ஒளிரும் தீபச் சுடர்களை வரையவும்.",
                        "Place bright teardrop flames along the rim and crown of the lamp."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("பித்தளை & தீப வண்ணம்", "Fill Brass Gold & Flame Hues"),
                    BilingualText(
                        "விளக்கிற்குத் தங்க மஞ்சளும் சுடருக்குக் குங்கும ஆரஞ்சும் இட்டு ஒளிரச் செய்யவும்.",
                        "Shade the lamp in burnished brass gold, flames in saffron-red, and frame with rice-white arcs."
                    )
                )
            )
        ),
        KolamDesign(
            id = "maattu_nandi",
            designType = KolamDesignType.MAATTU_NANDI,
            name = BilingualText("மாட்டுப் பொங்கல் காளை", "Maattu Pongal Sacred Bull"),
            shortTagline = BilingualText(
                "வண்ணக் கொம்பும் மணியும் அணிந்த காளைக் கோலம்",
                "Decorated bull horns, temple bell & lotus tilak"
            ),
            culturalMeaning = BilingualText(
                "உழவுக்குத் துணை நிற்கும் கால்நடைகளுக்கு நன்றி கூறும் மாட்டுப் பொங்கல் நாளின் சிறப்புக் கோலம்.",
                "Celebrates Maattu Pongal by honoring cattle with painted horns, brass bells, and festive garlands."
            ),
            pongalDay = PongalDay.MAATTU_PONGAL,
            style = KolamStyle.RANGOLI,
            difficulty = KolamDifficulty.MEDIUM,
            pulliSpec = BilingualText("7×7 நேர் புள்ளி", "7×7 Ner Pulli"),
            gridType = PulliGridType.NER_7X7,
            estimatedMinutes = 16,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("7×7 புள்ளி அமைப்பு", "Mark 7×7 Guide Dots"),
                    BilingualText(
                        "7×7 சதுரப் புள்ளிகளை வைத்து முகத்தின் மைய அச்சைக் குறிக்கவும்.",
                        "Place a 7×7 square grid to balance the symmetrical face and sweeping horns."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("காளை முகம் & நெற்றித் திலகம்", "Draw Bull Face & Tilak"),
                    BilingualText(
                        "மையப் புள்ளிகளில் சாந்தமான முகம், கண்கள் மற்றும் நெற்றித் திலகம் வரையவும்.",
                        "Shape the noble head, gentle eyes, and sacred forehead tilak along the center column."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("வளைந்த வண்ணக் கொம்புகள்", "Sweep Upward Painted Horns"),
                    BilingualText(
                        "இருபுறமும் மேல்நோக்கிச் செல்லும் நீண்ட கொம்புகளும் குஞ்சங்களும் வரையவும்.",
                        "Curve tall, graceful horns upward on both sides capped with decorative tassels."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("மலர் மாலை & கழுத்து மணி", "Add Garland & Brass Bell"),
                    BilingualText(
                        "கீழ்ப் பகுதியில் சரமாகத் தொங்கும் பூமாலையும் நடுவில் மணியும் வரையவும்.",
                        "Drape a festive flower garland below the chin anchored by a temple bell."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("கொம்பு வண்ணம் & காவி பூச்சு", "Paint Horns & Festive Border"),
                    BilingualText(
                        "கொம்புகளுக்கு மஞ்சள், சிவப்பு, பச்சை வண்ண வரிகள் இட்டு அலங்கரிக்கவும்.",
                        "Color the horns in traditional turmeric, kumkum, and emerald stripes with a Kaavi frame."
                    )
                )
            )
        ),
        KolamDesign(
            id = "mayil_rangoli",
            designType = KolamDesignType.MAYIL_RANGOLI,
            name = BilingualText("மயில் ரங்கோலி கோலம்", "Dancing Peacock Rangoli"),
            shortTagline = BilingualText(
                "தோகை விரித்தாடும் வண்ண மயில் கோலம்",
                "Grand 6-fan peacock mandala for Kaanum Pongal"
            ),
            culturalMeaning = BilingualText(
                "காணும் பொங்கல் அன்று உறவினர்கள் ஒன்றுகூடும் மகிழ்ச்சியைப் பிரதிபலிக்கும் வண்ணமயமான தோகை மயில் கோலம்.",
                "A joyful, vibrant peacock centerpiece drawn for Kaanum Pongal when families gather and celebrate together."
            ),
            pongalDay = PongalDay.KAANUM_PONGAL,
            style = KolamStyle.RANGOLI,
            difficulty = KolamDifficulty.GRAND,
            pulliSpec = BilingualText("9×9 புள்ளி வட்டம்", "9×9 Radial Pulli"),
            gridType = PulliGridType.NER_9X9,
            estimatedMinutes = 25,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("9×9 பெரிய புள்ளி வலை", "Lay 9×9 Grand Dot Grid"),
                    BilingualText(
                        "பெரிய வாசலில் 9 வரிசைகள் கொண்ட 81 புள்ளிகளைச் சமமாக வைக்கவும்.",
                        "Mark an expansive 9×9 grid of 81 dots centered in your courtyard space."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("மயிலின் உடல் & கொண்டை", "Outline Graceful Peacock"),
                    BilingualText(
                        "மையப் பகுதியில் S-வடிவக் கழுத்து, தலை மற்றும் 3-இதழ் கொண்டை வரையவும்.",
                        "Draw the curved S-shaped neck, crest feathers, and almond-shaped body in the center."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("தோகை இறகு விசிறிகள்", "Fan Out 7 Tail Plumes"),
                    BilingualText(
                        "உடலைச் சுற்றி விசிறி போல் விரியும் 7 பெரிய மயில் தோகை இறகுகளை வரையவும்.",
                        "Radiate 7 symmetrical tail plumes with eye-spots fanning out behind the peacock."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("சுற்று மலர் வளையம்", "Add Scalloped Floral Ring"),
                    BilingualText(
                        "தோகைகளின் விளிம்பைச் சுற்றி அழகிய சங்கு-மலர் வளைவு எல்லை வரையவும்.",
                        "Surround the plumes with a continuous scalloped petal border."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("மயில் நீலம் & பச்சை வண்ணம்", "Fill Peacock Teal & Gold"),
                    BilingualText(
                        "மயிலுக்கு மயில் நீலம், தோகைக்கு மரகதப் பச்சை மற்றும் தங்க மஞ்சள் வண்ணம் நிரப்பவும்.",
                        "Blend peacock teal, emerald green, magenta eyes, and turmeric gold across every plume."
                    )
                )
            )
        ),
        KolamDesign(
            id = "vasal_padi",
            designType = KolamDesignType.VASAL_PADI,
            name = BilingualText("வாசல் படி கோலம்", "Traditional Padi Kolam"),
            shortTagline = BilingualText(
                "செங்காவி பட்டைகளுடன் நிலைப்படிக்கான படி கோலம்",
                "Sacred geometric threshold border with Kaavi bands"
            ),
            culturalMeaning = BilingualText(
                "வீட்டின் தலைவாசல் படியிலும் பூஜை அறையிலும் நேர் கோடுகளும் செங்காவியும் கொண்டு வரையப்படும் பாரம்பரியக் கோலம்.",
                "A timeless geometric line kolam drawn with wet rice-flour paste (Maavu) and red Kaavi stripes on thresholds."
            ),
            pongalDay = PongalDay.BHOGI,
            style = KolamStyle.PADI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("5×5 சதுரக் கட்டம்", "5×5 Geometric Grid"),
            gridType = PulliGridType.NER_5X5,
            estimatedMinutes = 8,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("மூலை வழிகாட்டிப் புள்ளிகள்", "Mark Geometric Anchor Dots"),
                    BilingualText(
                        "சதுரத்தின் சமச்சீர் அச்சுகளைக் குறிக்க 5×5 புள்ளிகளை வைக்கவும்.",
                        "Place a 5×5 dot reference to keep all parallel threshold lines razor-straight."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("மைய அஷ்டகோணக் கட்டம்", "Draw Double Square & Diamond"),
                    BilingualText(
                        "நடுவில் இரண்டு சுழன்ற சதுரங்களை (எண்கோணம்) இரட்டைக் கோடுகளால் வரையவும்.",
                        "Draw two interlocking squares rotated at 45° using crisp parallel double strokes."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("நான்கு திசைப் படிகள்", "Build Four Cardinal Steps"),
                    BilingualText(
                        "நான்கு பக்கங்களிலும் படிக்கட்டு போன்ற கோபுர முனைகளை வரையவும்.",
                        "Extend stepped temple-gopuram projections symmetrically on all four sides."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("மூலை தாமரை மொட்டுகள்", "Add Corner Lotus Buds"),
                    BilingualText(
                        "நான்கு மூலை இடைவெளிகளில் சிறிய தாமரை மொட்டுகளையும் சுருள்களையும் சேர்க்கவும்.",
                        "Tuck delicate curled finials and lotus buds into the four diagonal corners."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("செங்காவிப் பட்டை பூச்சு", "Fill Traditional Kaavi Stripes"),
                    BilingualText(
                        "இரட்டைக் கோடுகளுக்கு இடையே அடர் செங்காவி வண்ணம் பூசி நிறைவு செய்யவும்.",
                        "Fill the channels between double rice-flour lines with rich earthy red Kaavi."
                    )
                )
            )
        ),
        KolamDesign(
            id = "kaanum_pookolam",
            designType = KolamDesignType.KAANUM_POOKOLAM,
            name = BilingualText("காணும் பொங்கல் பூக்கோலம்", "Kaanum Pongal Pookolam"),
            shortTagline = BilingualText(
                "அடுக்கு மலர் இதழ்களுடன் கூடிய வண்ணப் பூக்கோலம்",
                "Layered marigold & jasmine petal mandala"
            ),
            culturalMeaning = BilingualText(
                "இயற்கை மலர்களாலும் வண்ணப் பொடிகளாலும் காணும் பொங்கல் கொண்டாட்டத்திற்கு வரையப்படும் கோலம்.",
                "Inspired by fresh marigold, rose, and jasmine garlands, bringing festive warmth to Kaanum Pongal gatherings."
            ),
            pongalDay = PongalDay.KAANUM_PONGAL,
            style = KolamStyle.RANGOLI,
            difficulty = KolamDifficulty.GRAND,
            pulliSpec = BilingualText("8-பிரிவு வட்ட வடிவம்", "8-Fold Radial Flower"),
            gridType = PulliGridType.CONCENTRIC_8,
            estimatedMinutes = 20,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("8-திசை வட்டப் புள்ளிகள்", "Plot 8-Fold Radial Dots"),
                    BilingualText(
                        "மையப் புள்ளியிலிருந்து 8 சம பாகங்களாகப் பிரிக்கும் வட்டப் புள்ளிகளை வைக்கவும்.",
                        "Mark radial guide dots dividing the circle into 8 equal floral sectors."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("மைய மல்லிகை இதழ்கள்", "Draw Inner Jasmine Ring"),
                    BilingualText(
                        "மையத்தில் சிறிய வட்டமும் அதைச் சுற்றி 8 கூர்மையான மல்லிகை இதழ்களும் வரையவும்.",
                        "Sketch a central medallion ringed by 8 pointed white jasmine petals."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("நடு சாமந்தி அடுக்கு", "Layer Middle Marigold Petals"),
                    BilingualText(
                        "முதல் அடுக்கிற்கு இடைப்பட்ட பகுதியில் 8 அகன்ற சாமந்தி இதழ்களை வரையவும்.",
                        "Nest 8 broad marigold petals in the spaces between the inner petals."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("வெளிப்புற அலங்கார வளைவு", "Crown with 16 Lace Arches"),
                    BilingualText(
                        "வெளி வளையத்தில் 16 சிறிய வளைவுகளும் முத்துப் புள்ளிகளும் இட்டு முடிக்கவும்.",
                        "Ring the outer circumference with 16 fine scalloped arches and pearl dots."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("மஞ்சள், சிவப்பு & பச்சை மலர்கள்", "Fill Floral Palette"),
                    BilingualText(
                        "உள் இதழில் வெண்மை, நடுவில் சாமந்தி மஞ்சள், வெளியில் செம்பருத்திச் சிவப்பு நிரப்பவும்.",
                        "Color with jasmine white, marigold gold, hibiscus magenta, and leaf green."
                    )
                )
            )
        ),
        KolamDesign(
            id = "sangu_chakra",
            designType = KolamDesignType.SANGU_CHAKRA,
            name = BilingualText("சங்கு சக்கரக் கோலம்", "Sangu & Chakra Kolam"),
            shortTagline = BilingualText(
                "மங்கலச் சங்கு, சக்கரம் & தாமரை இணைந்த கோலம்",
                "Sacred Conch & Discus woven in temple arches"
            ),
            culturalMeaning = BilingualText(
                "திருமால் வழிபாட்டிற்கும் தைப் பொங்கல் படையலுக்கும் உரிய மங்கலச் சின்னங்களைக் கொண்ட புனிதக் கோலம்.",
                "Combines the auspicious Conch (Sangu) and Discus (Chakra) emblems for Thai Pongal prayers and offerings."
            ),
            pongalDay = PongalDay.THAI_PONGAL,
            style = KolamStyle.SIKKU,
            difficulty = KolamDifficulty.MEDIUM,
            pulliSpec = BilingualText("1-3-5-7-5-3-1 புள்ளி", "7-Dot Diamond Pulli"),
            gridType = PulliGridType.DIAMOND_7,
            estimatedMinutes = 15,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("வைர வடிவப் புள்ளிகள்", "Place 7-Dot Diamond"),
                    BilingualText(
                        "1-3-5-7-5-3-1 வரிசையில் வைரப் புள்ளிகளை நேர்த்தியாக வைக்கவும்.",
                        "Place dots in a 1-3-5-7-5-3-1 diamond layout."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("வலம்புரிச் சங்கு & சுழல் சக்கரம்", "Draw Conch & Chakra Center"),
                    BilingualText(
                        "மையப் பகுதியில் எட்டுக் கோண சக்கரமும் அதன் நடுவில் சங்கின் சுழலும் வரையவும்.",
                        "Draw an 8-spoked Chakra wheel cradling a spiral Valampuri conch at the heart."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("கோவில் தோரண வளைவுகள்", "Weave Temple Arch Loops"),
                    BilingualText(
                        "புள்ளிகளைச் சுற்றி திருவாச்சி போன்ற வளைவுகளை நான்கு திசைகளிலும் வரையவும்.",
                        "Weave four ornate temple-arch loops around the outer diamond points."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("நெற்றித் திருமண் குறியீடு", "Add Auspicious Crest Marks"),
                    BilingualText(
                        "மேல் மற்றும் கீழ் முனைகளில் தீபக் குறியீடுகளையும் சுருள்களையும் சேர்க்கவும்.",
                        "Crown the top and bottom tips with sacred flame crests."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("மஞ்சள், சிவப்பு & காவி", "Accent with Gold & Kaavi"),
                    BilingualText(
                        "சக்கரத்திற்கு மஞ்சள், மையப் பொட்டிற்குக் குங்குமம் மற்றும் வெளிக் கோட்டிற்குக் காவி இடவும்.",
                        "Highlight the Chakra in turmeric gold, center in kumkum red, and rim in Kaavi."
                    )
                )
            )
        ),
        KolamDesign(
            id = "nel_kathir_kalash",
            designType = KolamDesignType.NEL_KATHIR_KALASH,
            name = BilingualText("நெற்கதிர் & கலசக் கோலம்", "Paddy Sheaves & Kalash"),
            shortTagline = BilingualText(
                "மாவிலை தேங்காய் கலசத்துடன் அறுவடை நெற்கதிர்",
                "Harvest paddy sheaves flanking a festive Kalash"
            ),
            culturalMeaning = BilingualText(
                "வயலில் விளைந்த புது நெற்கதிர்களையும் பூரண கும்பத்தையும் போற்றும் உழவர் திருநாள் கோலம்.",
                "Honors the golden rice harvest with twin paddy sheaves flanking a sacred mango-leaf Kalash."
            ),
            pongalDay = PongalDay.MAATTU_PONGAL,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.MEDIUM,
            pulliSpec = BilingualText("7×7 நேர் புள்ளி", "7×7 Ner Pulli"),
            gridType = PulliGridType.NER_7X7,
            estimatedMinutes = 14,
            steps = listOf(
                KolamStep(
                    1,
                    BilingualText("7×7 புள்ளி அமைப்பு", "Place 7×7 Pulli Dots"),
                    BilingualText(
                        "7 வரிசைகளில் 49 சம இடைவெளிப் புள்ளிகளை வைக்கவும்.",
                        "Mark a neat 7×7 dot grid as the foundation for the Kalash and sheaves."
                    )
                ),
                KolamStep(
                    2,
                    BilingualText("பூரண கும்பக் கலசம்", "Draw Central Kalash Pot"),
                    BilingualText(
                        "மையப் புள்ளிகளில் வட்டமான கலசப் பானையும் அதன் மேல் தேங்காயும் வரையவும்.",
                        "Outline the rounded Kalash vessel in the center topped with a coconut crest."
                    )
                ),
                KolamStep(
                    3,
                    BilingualText("ஐந்து மாவிலைக் கொத்து", "Add Five Mango Leaves"),
                    BilingualText(
                        "கலசக் கழுத்தைச் சுற்றி ஐந்து பசுமை மாவிலைகளை விசிறி போல் வரையவும்.",
                        "Fan five pointed mango leaves symmetrically behind the coconut."
                    )
                ),
                KolamStep(
                    4,
                    BilingualText("இருபுறம் நெற்கதிர்கள்", "Sketch Twin Paddy Sheaves"),
                    BilingualText(
                        "பக்கவாட்டுப் புள்ளிகளில் வளைந்த பொன் நெற்கதிர்களையும் மணிகளையும் வரையவும்.",
                        "Draw graceful arching paddy stalks laden with golden rice grains on both sides."
                    )
                ),
                KolamStep(
                    5,
                    BilingualText("பொன் நெல் & பசுமை வண்ணம்", "Fill Harvest Gold & Green"),
                    BilingualText(
                        "நெற்கதிர்களுக்குத் தங்க மஞ்சள், மாவிலைக்குப் பச்சை மற்றும் கலசத்தில் ஸ்வஸ்திக்/திலகம் இடவும்.",
                        "Fill the grains with harvest gold, mango leaves with green, and mark the pot with kumkum."
                    )
                )
            )
        ),
        // --- 12 EASY EVERYDAY PULLI KOLAMS ---
        KolamDesign(
            id = "natchathira_3x3",
            designType = KolamDesignType.NATCHATHIRA_3X3,
            name = BilingualText("நட்சத்திரப் புள்ளி கோலம் (3×3)", "Morning Star Pulli (3×3)"),
            shortTagline = BilingualText(
                "3 நிமிடத்தில் போடும் எளிய 9-புள்ளி நட்சத்திரம்",
                "Quick 3-minute 9-dot morning star kolam"
            ),
            culturalMeaning = BilingualText(
                "அவசரமான காலை நேரத்திலும் வாசலை மங்கலமாக வைக்க உதவும் மிக எளிய 3×3 நேர் புள்ளி கோலம்.",
                "The simplest 3×3 straight-dot morning kolam, ideal for busy weekday dawns while keeping the threshold auspicious."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("3×3 நேர் புள்ளி (9 புள்ளிகள்)", "3×3 Ner Pulli (9 Dots)"),
            gridType = PulliGridType.NER_3X3,
            estimatedMinutes = 3,
            steps = listOf(
                KolamStep(1, BilingualText("3×3 நேர் புள்ளி", "Place 3×3 Straight Dots"), BilingualText("3 வரிசைகளில் தலா 3 புள்ளிகள் (மொத்தம் 9) வைக்கவும்.", "Mark 3 rows of 3 straight dots (9 dots total).")),
                KolamStep(2, BilingualText("மையச் சதுரம் இணைப்பு", "Connect Center Diamond"), BilingualText("வெளிப்புற நடுப் புள்ளிகள் நான்கையும் சாய்வு கோட்டால் இணைக்கவும்.", "Join the 4 outer middle dots into a crisp diamond around the center dot.")),
                KolamStep(3, BilingualText("மூலை வளைவு இதழ்கள்", "Loop the 4 Corner Dots"), BilingualText("நான்கு மூலைப் புள்ளிகளைச் சுற்றி மென்மையான வளைவுகள் வரையவும்.", "Curve gentle arches around each of the four corner dots.")),
                KolamStep(4, BilingualText("நட்சத்திர முனைகள்", "Extend Star Tips"), BilingualText("நான்கு திசைகளிலும் நட்சத்திரம் போல கூர்மையான இதழ் முனைகள் சேர்க்கவும்.", "Connect the corner loops to form an 8-point morning star.")),
                KolamStep(5, BilingualText("காவி & மஞ்சள் தொடுதல்", "Add Kumkum & Kaavi Accent"), BilingualText("நடுப் புள்ளியில் மஞ்சள்-குங்குமம் இட்டு ஓரத்தில் காவி வரையவும்.", "Place a kumkum dot at the center and outline with red Kaavi."))
            )
        ),
        KolamDesign(
            id = "nangu_pulli_poo",
            designType = KolamDesignType.NANGU_PULLI_POO,
            name = BilingualText("நான்கு புள்ளிப் பூ கோலம் (4×4)", "4×4 Jasmine Blossom Pulli"),
            shortTagline = BilingualText(
                "16 புள்ளிகளில் எளிய 4-இதழ் காலைப் பூ கோலம்",
                "Easy 16-dot four-petal flower for daily courtyards"
            ),
            culturalMeaning = BilingualText(
                "புதியதாகக் கோலம் பழகுபவர்களும் அழகாகப் போடக்கூடிய 4×4 நேர் புள்ளி மல்லிகைப் பூக் கோலம்.",
                "A beginner-friendly 4×4 straight-dot kolam that blooms into a clean symmetrical jasmine flower."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("4×4 நேர் புள்ளி (16 புள்ளிகள்)", "4×4 Ner Pulli (16 Dots)"),
            gridType = PulliGridType.NER_4X4,
            estimatedMinutes = 5,
            steps = listOf(
                KolamStep(1, BilingualText("4×4 புள்ளி அமைப்பு", "Place 4×4 Ner Pulli"), BilingualText("4 வரிசைகளில் தலா 4 சம இடைவெளிப் புள்ளிகள் வைக்கவும்.", "Mark 4 rows of 4 evenly spaced dots (16 dots).")),
                KolamStep(2, BilingualText("உள் 4 புள்ளி வட்டம்", "Circle Inner 4 Dots"), BilingualText("மையத்தில் உள்ள 4 புள்ளிகளைச் சுற்றி ஒரு சிறிய பூ வளையம் வரையவும்.", "Draw a scalloped diamond circling the inner 2×2 dots.")),
                KolamStep(3, BilingualText("நான்கு பெரிய இதழ்கள்", "Draw 4 Side Petals"), BilingualText("நான்கு பக்கங்களின் இரு நடுப் புள்ளிகளைச் சுற்றி அகன்ற இதழ் வளைக்கவும்.", "Sweep four wide petals around the side pairs of dots.")),
                KolamStep(4, BilingualText("மூலைச் சுருள் முடிச்சு", "Add Corner Curls"), BilingualText("நான்கு மூலைப் புள்ளிகளைச் சுற்றி சிறிய வட்டச் சுருள் வரையவும்.", "Loop small pearl curls around the four outer corner dots.")),
                KolamStep(5, BilingualText("மஞ்சள் & சிவப்பு நிறம்", "Fill Soft Yellow & Kumkum"), BilingualText("இதழ் நடுவில் மஞ்சளும் மையத்தில் குங்குமப் பொட்டும் இடவும்.", "Tint the inner ring turmeric gold and dot the center with red."))
            )
        ),
        KolamDesign(
            id = "vetrilaipoo_531",
            designType = KolamDesignType.VETRILAIPOO_531,
            name = BilingualText("வெற்றிலைப் பூ கோலம் (5-3-1)", "Betel Leaf Knot (5-3-1)"),
            shortTagline = BilingualText(
                "மங்கல வெற்றிலை வடிவ இடுக்குப் புள்ளி கோலம்",
                "Auspicious betel-leaf curves on 5-3-1 dots"
            ),
            culturalMeaning = BilingualText(
                "வெற்றிலை மங்கலத்தின் அடையாளம். வெள்ளிக்கிழமை மற்றும் தினசரி பூஜைக்கு ஏற்ற எளிய இடுக்குப் புள்ளி கோலம்.",
                "Betel leaves signify auspiciousness in Tamil homes. This 5-3-1 Idukku Pulli design is quick and timeless for daily mornings."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.SIKKU,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("1-3-5-3-1 இடுக்குப் புள்ளி", "1-3-5-3-1 Idukku Pulli"),
            gridType = PulliGridType.IDUKKU_5X5,
            estimatedMinutes = 5,
            steps = listOf(
                KolamStep(1, BilingualText("1-3-5-3-1 புள்ளி வைத்தல்", "Mark 1-3-5-3-1 Dots"), BilingualText("நடுவில் 5 புள்ளி, இருபுறமும் 3, 1 என 13 புள்ளிகள் வைக்கவும்.", "Place 1-3-5-3-1 diamond dots (13 dots total).")),
                KolamStep(2, BilingualText("மையக் குறுக்கு இழை", "Draw Center Cross Loop"), BilingualText("நடுப் புள்ளியைச் சுற்றி மென்மையான '+' வடிவக் கம்பி வளைக்கவும்.", "Weave a smooth cross-loop circling the middle dot.")),
                KolamStep(3, BilingualText("நான்கு வெற்றிலை இதழ்கள்", "Shape 4 Betel Leaves"), BilingualText("நான்கு திசை முனைப் புள்ளிகளை நோக்கி இதய/வெற்றிலை வடிவம் வரையவும்.", "Curve four pointed betel-leaf petals toward the top, bottom, left, and right tips.")),
                KolamStep(4, BilingualText("இணைப்பு வளைவுகள்", "Join Outer Curves"), BilingualText("இலைகளுக்கு இடையே உள்ள இடைவெளிகளை வளைந்த கோடுகளால் இணைக்கவும்.", "Connect adjacent leaves with smooth scalloped arcs.")),
                KolamStep(5, BilingualText("பசுமை & காவி அலங்காரம்", "Accent with Green & Kaavi"), BilingualText("வெற்றிலை நரம்புகளில் பச்சை வண்ணமும் ஓரத்தில் காவியும் இடவும்.", "Highlight leaf veins in sugarcane green and border with Kaavi."))
            )
        ),
        KolamDesign(
            id = "chinna_thamarai_531",
            designType = KolamDesignType.CHINNA_THAMARAI_531,
            name = BilingualText("சின்னத் தாமரை கோலம்", "Everyday Mini Lotus (5-3-1)"),
            shortTagline = BilingualText(
                "13 புள்ளிகளில் எளிமையாகப் போடும் தாமரைக் கோலம்",
                "Compact 13-dot lotus bloom for daily doorways"
            ),
            culturalMeaning = BilingualText(
                "தினசரி வாசலிலும் பூஜை அறையிலும் 5 நிமிடத்தில் வரையக்கூடிய சுத்தமான தாமரைப் புள்ளி கோலம்.",
                "A clean, graceful lotus kolam tailored for small apartments and daily pooja corners."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("1-3-5-3-1 புள்ளி", "1-3-5-3-1 Pulli"),
            gridType = PulliGridType.IDUKKU_5X5,
            estimatedMinutes = 5,
            steps = listOf(
                KolamStep(1, BilingualText("1-3-5-3-1 புள்ளிகள்", "Place 1-3-5-3-1 Grid"), BilingualText("வைர வடிவில் 13 புள்ளிகளைச் சம இடைவெளியில் வைக்கவும்.", "Arrange 13 dots in a 1-3-5-3-1 diamond.")),
                KolamStep(2, BilingualText("மைய வட்ட மொட்டு", "Circle Center Bud"), BilingualText("மையப் புள்ளியைச் சுற்றி வட்டமும் 4 சிறிய இதழ்களும் வரையவும்.", "Draw a central ring and 4 inner lotus petals.")),
                KolamStep(3, BilingualText("8 தாமரை இதழ்கள்", "Draw 8 Outer Lotus Petals"), BilingualText("வெளிப் புள்ளிகளைத் தொட்டு 8 அழகிய தாமரை இதழ்கள் வரையவும்.", "Sweep 8 pointed lotus petals out to the perimeter dots.")),
                KolamStep(4, BilingualText("அலங்கார முத்துப் புள்ளி", "Add Outer Pearl Dots"), BilingualText("இதழ் இடைவெளிகளில் சிறிய அலங்கார வளைவுகள் சேர்க்கவும்.", "Tuck small decorative arcs between the outer petals.")),
                KolamStep(5, BilingualText("மஞ்சள் & சிவப்பு இதழ்கள்", "Tint Petals & Center"), BilingualText("உள் இதழ்களில் மஞ்சள் மற்றும் சிவப்பு வண்ணத் தொடுதல் சேர்க்கவும்.", "Fill gentle pink-red and turmeric highlights inside the petals."))
            )
        ),
        KolamDesign(
            id = "ainthu_pulli_neli",
            designType = KolamDesignType.AINTHU_PULLI_NELI,
            name = BilingualText("ஐந்து புள்ளி நெளி கோலம் (5×5)", "5×5 Wavy Neli Sikku"),
            shortTagline = BilingualText(
                "25 புள்ளிகளைச் சுற்றிச் செல்லும் அழகிய நெளி கோலம்",
                "Flowing continuous ribbon weave on 5×5 dots"
            ),
            culturalMeaning = BilingualText(
                "தமிழகக் கிராமங்களில் தினமும் போடப்படும் பாரம்பரிய நெளி/கம்பி கோலம். மன ஒருமைப்பாட்டை வளர்க்கும்.",
                "A classic Tamil Nadu everyday Neli Sikku where two continuous ribbons weave smoothly through 25 straight dots."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.SIKKU,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("5×5 நேர் புள்ளி (25 புள்ளிகள்)", "5×5 Ner Pulli (25 Dots)"),
            gridType = PulliGridType.NER_5X5,
            estimatedMinutes = 6,
            steps = listOf(
                KolamStep(1, BilingualText("5×5 நேர் புள்ளி", "Place 5×5 Ner Pulli"), BilingualText("5 வரிசைகளில் 25 புள்ளிகளைச் சமமாக வைக்கவும்.", "Set 25 dots in a neat 5×5 square.")),
                KolamStep(2, BilingualText("மூலைச் சுழல் நெளி", "Draw Diagonal Ribbon 1"), BilingualText("மேல்-இடது மூலை முதல் கீழ்-வலது வரை அலை போலச் சுற்றி வரையவும்.", "Weave a sinuous wave diagonally from top-left to bottom-right around the dots.")),
                KolamStep(3, BilingualText("எதிர் திசை நெளி", "Draw Cross Ribbon 2"), BilingualText("மறு மூலையிலிருந்து குறுக்காக இன்னொரு அலை வளைவு வரையவும்.", "Cross with the perpendicular ribbon wave from top-right to bottom-left.")),
                KolamStep(4, BilingualText("பக்கவாட்டு வளைவு இணைப்பு", "Close Side Loops"), BilingualText("நான்கு பக்க வெளிப் புள்ளிகளைச் சுற்றி மூடும் வளைவுகள் இடவும்.", "Close all open ribbon ends smoothly around the outer edge dots.")),
                KolamStep(5, BilingualText("காவி & மஞ்சள் பொட்டு", "Add Kaavi & Turmeric"), BilingualText("சதுர இடைவெளிகளில் மஞ்சள்-காவி புள்ளிகள் இட்டு முடிக்கவும்.", "Place small turmeric and Kaavi dots inside the woven loops."))
            )
        ),
        KolamDesign(
            id = "vairam_diamond_531",
            designType = KolamDesignType.VAIRAM_DIAMOND_531,
            name = BilingualText("வைரப் புள்ளி கோலம் (5-3-1)", "Diamond Lattice Pulli"),
            shortTagline = BilingualText(
                "நேர்த்தியான வைரக் கட்டங்கள் கொண்ட தினசரி கோலம்",
                "Crisp interlocking diamond lattice on 13 dots"
            ),
            culturalMeaning = BilingualText(
                "சமச்சீரான வைரக் கோடுகளால் ஆன இக்கோலம் மிகக் குறைந்த நேரத்தில் நேர்த்தியான தோற்றம் தரும்.",
                "A geometric diamond lattice that looks crisp and architectural on any clean doorstep in under 5 minutes."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.PADI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("1-3-5-3-1 புள்ளி", "1-3-5-3-1 Pulli"),
            gridType = PulliGridType.IDUKKU_5X5,
            estimatedMinutes = 4,
            steps = listOf(
                KolamStep(1, BilingualText("1-3-5-3-1 புள்ளி", "Place 1-3-5-3-1 Dots"), BilingualText("வைர வடிவில் 13 புள்ளிகளை அமைக்கவும்.", "Mark 13 dots in a 1-3-5-3-1 diamond formation.")),
                KolamStep(2, BilingualText("வெளிப்புற வைர எல்லை", "Draw Outer Diamond Frame"), BilingualText("வெளிப் புள்ளிகளை இணைத்து ஒரு பெரிய சதுர வைரம் வரையவும்.", "Connect the outer perimeter dots into a clean large diamond.")),
                KolamStep(3, BilingualText("உள் குறுக்கு வைரங்கள்", "Add Inner Cross Diamonds"), BilingualText("உள் புள்ளிகளை இணைத்து 4 சிறிய வைர அறைகள் உருவாக்கவும்.", "Draw intersecting inner diamond lines dividing the center into 4 cells.")),
                KolamStep(4, BilingualText("முனை மகுட வளைவு", "Add Crown Loops"), BilingualText("நான்கு வெளி முனைகளிலும் சிறிய தாமரை மகுடம் வரையவும்.", "Cap the four outer diamond points with neat petal loops.")),
                KolamStep(5, BilingualText("செங்காவிப் பட்டை", "Fill Kaavi Accent"), BilingualText("உள் வைரங்களில் காவி மற்றும் மஞ்சள் கோடுகள் இட்டு நிறைவு செய்யவும்.", "Accent alternate diamond cells with Kaavi and turmeric gold."))
            )
        ),
        KolamDesign(
            id = "kili_mookku_4x4",
            designType = KolamDesignType.KILI_MOOKKU_4X4,
            name = BilingualText("கிளி மூக்கு கோலம் (4×4)", "Parrot Beak Pulli (4×4)"),
            shortTagline = BilingualText(
                "4×4 புள்ளிகளில் வளைந்த கிளி மூக்கு இதழ் கோலம்",
                "Playful 16-dot curved parrot-beak pinwheel"
            ),
            culturalMeaning = BilingualText(
                "பசுமையையும் இனிமையையும் குறிக்கும் கிளி மூக்கு வடிவத்தில் சுழலும் பாரம்பரியப் புள்ளி கோலம்.",
                "Named after the graceful curve of a parrot's beak, this 4×4 pinwheel kolam brings lively motion to daily thresholds."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("4×4 நேர் புள்ளி (16 புள்ளிகள்)", "4×4 Ner Pulli (16 Dots)"),
            gridType = PulliGridType.NER_4X4,
            estimatedMinutes = 5,
            steps = listOf(
                KolamStep(1, BilingualText("4×4 புள்ளி அமைப்பு", "Set 4×4 Pulli Grid"), BilingualText("4 வரிசைகளில் 16 நேர் புள்ளிகள் வைக்கவும்.", "Place 16 dots in a 4×4 straight grid.")),
                KolamStep(2, BilingualText("நடு 4-புள்ளி சக்கரம்", "Draw Center Pinwheel"), BilingualText("மையத்தில் உள்ள 4 புள்ளிகளைச் சுற்றி சுழல் வட்டம் வரையவும்.", "Trace a small pinwheel around the center 4 dots.")),
                KolamStep(3, BilingualText("நான்கு கிளி மூக்கு வளைவு", "Sweep 4 Parrot Beaks"), BilingualText("ஒவ்வொரு பக்கத்திலிருந்தும் வளைந்த கூர்மையான மூக்கு இதழ் வரையவும்.", "Sweep four curved parrot-beak hooks clockwise around the outer dots.")),
                KolamStep(4, BilingualText("இலை & துளிர்ப்புள்ளி", "Add Leaf Accents"), BilingualText("மூக்கு வளைவுகளுக்குப் பின்னால் சிறிய இலை வளைவு சேர்க்கவும்.", "Balance each beak curve with a delicate leaf tip.")),
                KolamStep(5, BilingualText("கிளிப் பச்சை & சிவப்பு", "Color Emerald & Red"), BilingualText("இதழ்களில் கிளிப் பச்சையும் நுனியில் குங்குமச் சிவப்பும் இடவும்.", "Fill with vibrant parrot green and kumkum red beak tips."))
            )
        ),
        KolamDesign(
            id = "thennai_star_5x5",
            designType = KolamDesignType.THENNAI_STAR_5X5,
            name = BilingualText("தென்னை ஓலை நட்சத்திரம் (5×5)", "8-Point Starburst Pulli (5×5)"),
            shortTagline = BilingualText(
                "25 புள்ளிகளில் எட்டு முனை நட்சத்திரக் கோலம்",
                "Crisp 8-point starburst woven over 5×5 dots"
            ),
            culturalMeaning = BilingualText(
                "விழா நாட்களிலும் தினசரி காலை நேரத்திலும் மிக விரைவாகப் போடக்கூடிய எட்டு முனை நட்சத்திரக் கோலம்.",
                "A striking 8-point star geometry built effortlessly by connecting straight and diagonal lines across a 5×5 dot matrix."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("5×5 நேர் புள்ளி (25 புள்ளிகள்)", "5×5 Ner Pulli (25 Dots)"),
            gridType = PulliGridType.NER_5X5,
            estimatedMinutes = 6,
            steps = listOf(
                KolamStep(1, BilingualText("5×5 புள்ளி வரிசை", "Mark 5×5 Ner Pulli"), BilingualText("5×5 என்ற கணக்கில் 25 சமப் புள்ளிகள் வைக்கவும்.", "Place 25 evenly spaced dots in a 5×5 square.")),
                KolamStep(2, BilingualText("மையக் குறுக்கு நட்சத்திரம்", "Draw Cardinal Star Tips"), BilingualText("நடு வரிசை மற்றும் நெடுவரிசை முனைகளைக் கூர்மையாக இணைக்கவும்.", "Draw a tall 4-point star stretching to top, bottom, left, and right center dots.")),
                KolamStep(3, BilingualText("மூலைச் சாய்வு நட்சத்திரம்", "Add Diagonal Star Tips"), BilingualText("நான்கு மூலைப் புள்ளிகளை நோக்கி குறுக்கு நட்சத்திரம் வரையவும்.", "Layer a second 4-point star rotated 45° toward the four corners.")),
                KolamStep(4, BilingualText("உள் எண்கோண வளையம்", "Ring Inner Octagon"), BilingualText("மையப் புள்ளியைச் சுற்றி 8-இதழ் உள் பூ வரையவும்.", "Draw a neat 8-petal medallion around the center dot.")),
                KolamStep(5, BilingualText("தங்க மஞ்சள் & காவி", "Highlight Gold & Kaavi"), BilingualText("நட்சத்திர முனைகளில் மஞ்சளும் வெளியில் காவி வட்டமும் இடவும்.", "Shade alternating star tips in gold and frame with a Kaavi circle."))
            )
        ),
        KolamDesign(
            id = "mukkona_padi_5x5",
            designType = KolamDesignType.MUKKONA_PADI_5X5,
            name = BilingualText("சதுரப் படிப் புள்ளி (5×5)", "Square Step Pulli (5×5)"),
            shortTagline = BilingualText(
                "வாசல் படிக்கு ஏற்ற 5×5 எளிய கட்டக் கோலம்",
                "Neat stepped-square threshold kolam on 25 dots"
            ),
            culturalMeaning = BilingualText(
                "சிறிய வீட்டு வாசல்களுக்கு ஏற்றவாறு நேர் கோடுகளால் கட்டப்படும் எளிய படிப் புள்ளி கோலம்.",
                "A balanced stepped-square kolam ideal for narrow doorways and apartment entrances."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.PADI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("5×5 நேர் புள்ளி", "5×5 Ner Pulli"),
            gridType = PulliGridType.NER_5X5,
            estimatedMinutes = 5,
            steps = listOf(
                KolamStep(1, BilingualText("5×5 புள்ளி அடுக்கு", "Place 5×5 Dot Matrix"), BilingualText("5 வரிசைகளில் தலா 5 புள்ளிகள் வைக்கவும்.", "Lay out a clean 5×5 straight dot matrix.")),
                KolamStep(2, BilingualText("உள் 3×3 சதுரம்", "Draw Inner 3×3 Frame"), BilingualText("உள் 9 புள்ளிகளைச் சுற்றி சிறிய சதுரப் படி வரையவும்.", "Frame the inner 3×3 dots with a stepped border.")),
                KolamStep(3, BilingualText("நான்கு திசைப் படிகள்", "Step Out to Outer Dots"), BilingualText("நான்கு பக்கங்களின் நடு 3 புள்ளிகளைப் படிக்கட்டு போல இணைக்கவும்.", "Extend stepped projections outward to the middle dots of all 4 edges.")),
                KolamStep(4, BilingualText("மூலைச் சுருள்கள்", "Curl Corner Dots"), BilingualText("நான்கு மூலைப் புள்ளிகளையும் சுற்றிச் சிறிய வளைவுகள் இடவும்.", "Wrap neat circular loops around the 4 isolated corner dots.")),
                KolamStep(5, BilingualText("காவிப் பட்டை அலங்காரம்", "Add Kaavi Border"), BilingualText("படிகளுக்கு இடையே செங்காவி வண்ணம் பூசி நிறைவு செய்யவும்.", "Accent the stepped bands with earthy Kaavi red."))
            )
        ),
        KolamDesign(
            id = "mani_pulli_5x5",
            designType = KolamDesignType.MANI_PULLI_5X5,
            name = BilingualText("மணிப் புள்ளி கோலம் (5×5)", "Temple Bell Pulli (5×5)"),
            shortTagline = BilingualText(
                "நான்கு கோவில் மணிகள் தொங்கும் 5×5 புள்ளி கோலம்",
                "Four auspicious temple bells around 25 dots"
            ),
            culturalMeaning = BilingualText(
                "நான்கு திசைகளிலும் கோவில் மணி வடிவம் கொண்ட இக்கோலம் வீட்டிற்கு மங்கல ஓசையையும் அமைதியையும் தருவதாக நம்பப்படுகிறது.",
                "Shaped like four temple bells facing outward, this 5×5 kolam invokes serenity and auspicious morning resonance."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.SIKKU,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("5×5 நேர் புள்ளி", "5×5 Ner Pulli"),
            gridType = PulliGridType.NER_5X5,
            estimatedMinutes = 6,
            steps = listOf(
                KolamStep(1, BilingualText("5×5 புள்ளி அமைப்பு", "Set 5×5 Pulli Grid"), BilingualText("25 புள்ளிகளைச் சதுர வடிவில் நேராக வைக்கவும்.", "Place 25 straight dots in a 5×5 square.")),
                KolamStep(2, BilingualText("மையக் கம்பி வட்டம்", "Draw Center Ring"), BilingualText("மையப் புள்ளியைச் சுற்றி வட்டமான கம்பி வளைவு போடவும்.", "Draw a central diamond-circle around the middle dot.")),
                KolamStep(3, BilingualText("நான்கு திசை மணிகள்", "Shape 4 Outward Bells"), BilingualText("நான்கு பக்கங்களின் 3 புள்ளிகளை இணைத்து மணி வடிவம் வரையவும்.", "Form four flared temple bells pointing toward the 4 sides.")),
                KolamStep(4, BilingualText("மணி நாக்குப் புள்ளிகள்", "Add Bell Clappers"), BilingualText("ஒவ்வொரு மணியின் நுனியிலும் சிறிய வட்ட மணி நாக்கு வரையவும்.", "Draw a small clapper circle at the mouth of each bell.")),
                KolamStep(5, BilingualText("பித்தளை மஞ்சள் & காவி", "Fill Brass Gold"), BilingualText("மணிகளுக்குத் தங்க மஞ்சளும் மையத்தில் குங்குமமும் இடவும்.", "Shade the bells in warm brass gold with kumkum centers."))
            )
        ),
        KolamDesign(
            id = "vannathupoochi_531",
            designType = KolamDesignType.VANNATHUPOOCHI_531,
            name = BilingualText("வண்ணத்துப்பூச்சி புள்ளி (5-3-1)", "Butterfly Pulli (5-3-1)"),
            shortTagline = BilingualText(
                "குழந்தைகளும் எளிதாக வரையும் 13-புள்ளி வண்ணத்துப்பூச்சி",
                "Cheerful 13-dot butterfly kolam for everyone"
            ),
            culturalMeaning = BilingualText(
                "சிறுவர்களும் புதியவர்களும் ஆர்வத்துடன் கற்றுக்கொள்ளக்கூடிய 1-3-5-3-1 புள்ளி வண்ணத்துப்பூச்சி கோலம்.",
                "A joyful 1-3-5-3-1 kolam that children and beginners love learning for daily courtyards."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.PULLI,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("1-3-5-3-1 புள்ளி", "1-3-5-3-1 Pulli"),
            gridType = PulliGridType.IDUKKU_5X5,
            estimatedMinutes = 4,
            steps = listOf(
                KolamStep(1, BilingualText("1-3-5-3-1 புள்ளி", "Place 1-3-5-3-1 Dots"), BilingualText("வைர வடிவில் 13 புள்ளிகளை வைக்கவும்.", "Place 13 dots in a 1-3-5-3-1 diamond.")),
                KolamStep(2, BilingualText("உடல் & உணர்கொம்பு", "Draw Body & Antennae"), BilingualText("நடு 3 செங்குத்துப் புள்ளிகளை இணைத்து உடலும் உணர்கொம்பும் வரையவும்.", "Shape the slender butterfly body along the vertical center line with curved antennae.")),
                KolamStep(3, BilingualText("இரு மேல் இறக்கைகள்", "Sweep Upper Wings"), BilingualText("இருபுறமும் பெரிய வளைந்த மேல் இறக்கைகளை வரையவும்.", "Curve two sweeping upper wings circling the wide side dots.")),
                KolamStep(4, BilingualText("இரு கீழ் இறக்கைகள்", "Add Lower Wings"), BilingualText("கீழ்ப்பகுதிப் புள்ளிகளைச் சுற்றி அழகிய கீழ் இறக்கைகள் வரையவும்.", "Add rounded lower wings cradling the bottom dots.")),
                KolamStep(5, BilingualText("வண்ண இறக்கைப் பொட்டு", "Color Wing Spots"), BilingualText("இறக்கைகளில் மஞ்சள், நீலம் மற்றும் சிவப்பு வண்ணம் சேர்க்கவும்.", "Decorate the wings with turmeric gold, peacock teal, and magenta spots."))
            )
        ),
        KolamDesign(
            id = "othai_chakra_3x3",
            designType = KolamDesignType.OTHAI_CHAKRA_3X3,
            name = BilingualText("ஒற்றை சக்கரப் புள்ளி (3×3)", "9-Dot Morning Swirl (3×3)"),
            shortTagline = BilingualText(
                "3×3 புள்ளியில் ஒரே சுற்றில் முடியும் தொடக்கக் கோலம்",
                "Continuous single-loop 9-dot starter kolam"
            ),
            culturalMeaning = BilingualText(
                "எந்த இடத்திலும் கையை எடுக்காமல் ஒரே கோட்டில் போடக்கூடிய மிக எளிய 3×3 சுழல் புள்ளி கோலம்.",
                "A graceful single-stroke 3×3 Sikku loop designed for effortless, meditative morning drawing."
            ),
            pongalDay = PongalDay.DAILY,
            style = KolamStyle.SIKKU,
            difficulty = KolamDifficulty.EASY,
            pulliSpec = BilingualText("3×3 நேர் புள்ளி (9 புள்ளிகள்)", "3×3 Ner Pulli (9 Dots)"),
            gridType = PulliGridType.NER_3X3,
            estimatedMinutes = 3,
            steps = listOf(
                KolamStep(1, BilingualText("3×3 புள்ளி வைத்தல்", "Place 3×3 Dots"), BilingualText("3 வரிசைகளில் 9 சமப் புள்ளிகள் வைக்கவும்.", "Mark 9 dots in a simple 3×3 square.")),
                KolamStep(2, BilingualText("மையக் குறுக்கு வளையம்", "Loop Center & Sides"), BilingualText("நடுப் புள்ளியைச் சுற்றி செங்குத்து முட்டை வளைவு வரையவும்.", "Draw a tall oval loop enclosing the vertical center 3 dots.")),
                KolamStep(3, BilingualText("கிடைமட்டக் குறுக்கு வளையம்", "Cross Horizontal Loop"), BilingualText("கிடைமட்ட நடு 3 புள்ளிகளைச் சுற்றி மற்றொரு வளைவு சேர்க்கவும்.", "Cross with a horizontal oval loop enclosing the middle row.")),
                KolamStep(4, BilingualText("நான்கு மூலை வளைவு", "Wrap 4 Corner Petals"), BilingualText("நான்கு மூலைப் புள்ளிகளைச் சுற்றி வெளிப்புறமாக வளைத்து இணைக்கவும்.", "Circle the four corner dots with sweeping petal loops.")),
                KolamStep(5, BilingualText("குங்குமம் & மஞ்சள்", "Finish with Kumkum"), BilingualText("மையத்தில் குங்குமப் பொட்டும் ஓரங்களில் மஞ்சள் கோடும் இடவும்.", "Finish with a bright kumkum center and gold corner accents."))
            )
        )
    )

    val designs: List<KolamDesign> =
        signatureDesigns + EverydayKolamRecipes.designs + PongalFestiveRecipes.designs

    private val byIdMap: Map<String, KolamDesign> = designs.associateBy { it.id }

    fun byId(id: String): KolamDesign = byIdMap[id] ?: designs.first()
}
