package com.example.ui

import com.example.model.AppLanguage
import com.example.model.BilingualText

object UiStrings {
    val appTitle = BilingualText("பொங்கல் கோலம்", "Pongal Kolam")
    val tabGallery = BilingualText("கோலங்கள்", "Designs")
    val tabStudio = BilingualText("பயிற்சி", "Studio")
    val tabTraditions = BilingualText("மரபு", "Pongal")

    val heroGreeting = BilingualText("இனிய தைப் பொங்கல் நல்வாழ்த்துக்கள்", "Happy Thai Pongal")
    val heroSubtitle = BilingualText(
        "தமிழ்நாட்டின் பாரம்பரிய பொங்கல் கோலங்களைப் படிப்படியாகக் கற்று வரையுங்கள்",
        "Explore & draw traditional Tamil Nadu Pongal kolams step by step"
    )
    val heroButton = BilingualText("சிறப்பு கோலம்", "Featured Kolam")

    val searchHint = BilingualText("கோலம், புள்ளி அல்லது நாள் தேடுக...", "Search kolam, pulli, or day...")
    val allStyles = BilingualText("அனைத்து வகை", "All Styles")
    val favoritesOnly = BilingualText("விருப்பம்", "Saved")
    val easyPulliOnly = BilingualText("எளிதான புள்ளி", "Easy Only")
    val designsCountSuffix = BilingualText("கோலங்கள்", "Designs")
    val emptyFavoritesTitle = BilingualText("விருப்பமான கோலங்கள் இல்லை", "No saved kolams yet")
    val emptyFavoritesBody = BilingualText(
        "உங்களுக்குப் பிடித்த கோலங்களில் உள்ள இதயக் குறியை அழுத்தி இங்கே சேமிக்கலாம்.",
        "Tap the heart on any Pongal kolam to save it for quick morning access."
    )
    val clearFilters = BilingualText("வடிகட்டலை நீக்கு", "Clear filters")
    val minutesShort = BilingualText("நிமி", "min")

    // Detail / Guide Screen
    val back = BilingualText("பின்செல்", "Back")
    val stepLabel = BilingualText("படி", "Step")
    val ofLabel = BilingualText("/", "of")
    val dotsToggle = BilingualText("புள்ளி", "Dots")
    val colorsToggle = BilingualText("வண்ணம்", "Colors")
    val autoPlay = BilingualText("வரைந்து காட்டு", "Draw Live")
    val stopPlay = BilingualText("நிறுத்து", "Pause")
    val replayDrawing = BilingualText("மீண்டும் வரை", "Replay")
    val drawingSpeed = BilingualText("வேகம்", "Speed")
    val watchingHowToDraw = BilingualText("கோலம் வரையும் முறை", "How to Draw")
    val drawingCompleted = BilingualText("கோலம் நிறைவடைந்தது", "Completed")
    val prevStep = BilingualText("முந்தைய", "Previous")
    val nextStep = BilingualText("அடுத்தது", "Next")
    val practiceButton = BilingualText("பயிற்சி பலகையில் வரைந்து பார்", "Trace & Practice in Studio")
    val culturalHeading = BilingualText("பாரம்பரிய சிறப்பு", "Cultural Significance")
    val pulliTypeHeading = BilingualText("புள்ளி அளவு", "Pulli Grid")
    val styleHeading = BilingualText("கோல வகை", "Style")
    val difficultyHeading = BilingualText("நிலை", "Difficulty")

    // Studio Screen
    val studioTitle = BilingualText("கோலப் பயிற்சி பலகை", "Kolam Practice Studio")
    val studioSubtitle = BilingualText(
        "விரலால் கோலம் வரைந்து பழகுங்கள் — சமச்சீர் வசதியுடன்",
        "Draw with rice-flour & rangoli hues using symmetry"
    )
    val traceGuideLabel = BilingualText("வழிகாட்டி", "Stencil")
    val blankGridLabel = BilingualText("வெற்றுப் புள்ளி", "Blank Dots")
    val symmetryFree = BilingualText("1× சாதாரணம்", "1× Free")
    val symmetry4 = BilingualText("4× சமச்சீர்", "4× Mirror")
    val symmetry8 = BilingualText("8× மண்டலம்", "8× Mandala")
    val undo = BilingualText("செயல்தவிர்", "Undo")
    val clear = BilingualText("அழி", "Clear")
    val guideOpacity = BilingualText("மங்கல்", "Trace")

    // Traditions Screen
    val traditionsHeroTitle = BilingualText("தமிழர் திருநாள் கோல மரபு", "Tamil Nadu Pongal Kolam Heritage")
    val traditionsHeroSubtitle = BilingualText(
        "நான்கு நாள் பொங்கல் பண்டிகையும் வாசல் கோலங்களின் தத்துவமும்",
        "Four days of harvest gratitude and sacred doorstep art"
    )
    val viewDesignsForDay = BilingualText("இந்த நாள் கோலங்கள்", "View Designs")
    val tipsHeading = BilingualText("பாரம்பரியக் குறிப்புகள்", "Traditional Kolam Tips")

    fun text(b: BilingualText, lang: AppLanguage): String = b.get(lang)
}
