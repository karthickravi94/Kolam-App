package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Celebration
import androidx.compose.material.icons.outlined.Eco
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AppLanguage
import com.example.model.BilingualText
import com.example.model.PongalDay
import com.example.ui.UiStrings

private data class DayTraditionInfo(
    val day: PongalDay,
    val icon: ImageVector,
    val dateNote: BilingualText,
    val description: BilingualText,
    val recommendedKolam: BilingualText
)

private data class KolamTipInfo(
    val title: BilingualText,
    val body: BilingualText
)

@Composable
fun PongalTraditionsScreen(
    language: AppLanguage,
    onViewDayDesigns: (PongalDay) -> Unit,
    modifier: Modifier = Modifier
) {
    val dayEntries = listOf(
        DayTraditionInfo(
            day = PongalDay.BHOGI,
            icon = Icons.Outlined.AutoAwesome,
            dateNote = BilingualText("நாள் 1 • மார்கழி கடைசி நாள்", "Day 1 • Eve of Thai"),
            description = BilingualText(
                "பழையன கழிதலும் புதியன புகுதலும். வீட்டைச் சுத்தம் செய்து வாசலில் மங்கல விளக்கு & சிக்கு கோலம் போட்டுப் புதுத் தொடக்கத்தை வரவேற்கும் நாள்.",
                "Honoring renewal by clearing old clutter and welcoming light with auspicious Sikku and Kuthu Vilakku kolams."
            ),
            recommendedKolam = BilingualText(
                "பரிந்துரை: தாமரை சிக்கு, குத்து விளக்கு",
                "Recommended: Thamarai Sikku & Kuthu Vilakku"
            )
        ),
        DayTraditionInfo(
            day = PongalDay.THAI_PONGAL,
            icon = Icons.Outlined.WbSunny,
            dateNote = BilingualText("நாள் 2 • தை முதல் நாள்", "Day 2 • Thai 1st Sunrise"),
            description = BilingualText(
                "சூரிய பகவானுக்கு நன்றி செலுத்தும் திருநாள். வாசலில் செங்காவி இட்டு பொங்கல் பானை, கரும்பு மற்றும் சூரிய கோலம் வரைந்து பொங்கல் வைப்பார்கள்.",
                "The heart of Pongal! Courtyards glow with overflowing Pongal Paanai, twin sugarcane stalks, and Surya Mandala kolams."
            ),
            recommendedKolam = BilingualText(
                "பரிந்துரை: பொங்கல் பானை, சூரிய மண்டலம்",
                "Recommended: Pongal Paanai & Surya Mandala"
            )
        ),
        DayTraditionInfo(
            day = PongalDay.MAATTU_PONGAL,
            icon = Icons.Outlined.Eco,
            dateNote = BilingualText("நாள் 3 • உழவர் & கால்நடை திருநாள்", "Day 3 • Gratitude to Cattle"),
            description = BilingualText(
                "உழவுக்குத் துணை நிற்கும் மாடுகளைக் குளிப்பாட்டி, கொம்புகளுக்கு வண்ணம் தீட்டி, மணி மாலை அணிவித்து காளை & நெற்கதிர் கோலம் போடும் நாள்.",
                "Cattle are bathed, adorned with painted horns, turmeric, and bells while courtyards feature Sacred Bull & Harvest Sheaves."
            ),
            recommendedKolam = BilingualText(
                "பரிந்துரை: மாட்டுப் பொங்கல் காளை, நெற்கதிர்",
                "Recommended: Sacred Bull & Paddy Sheaves"
            )
        ),
        DayTraditionInfo(
            day = PongalDay.KAANUM_PONGAL,
            icon = Icons.Outlined.Celebration,
            dateNote = BilingualText("நாள் 4 • உறவுகள் கூடும் நாள்", "Day 4 • Family & Joy"),
            description = BilingualText(
                "உற்றார் உறவினர்களைச் சந்தித்து மகிழும் நாள். முற்றத்தில் பெரிய மயில் ரங்கோலி மற்றும் வண்ணப் பூக்கோலங்கள் வரையப்படும்.",
                "Families gather and celebrate together amidst vibrant Dancing Peacock Rangolis and layered Pookolam mandalas."
            ),
            recommendedKolam = BilingualText(
                "பரிந்துரை: மயில் ரங்கோலி, பூக்கோலம்",
                "Recommended: Dancing Peacock & Pookolam"
            )
        )
    )

    val tips = listOf(
        KolamTipInfo(
            BilingualText("அரிசி மாவு கோலத்தின் சிறப்பு", "Why Raw Rice Flour (Pacharisi Maavu)?"),
            BilingualText(
                "பச்சரிசி மாவில் கோலம் போடுவதால் எறும்பு, குருவி போன்ற சிறு உயிரினங்களுக்கு உணவு கிடைக்கிறது; இது தமிழ் மரபின் உயிர்நேயம்.",
                "Traditional kolams use coarse rice flour rather than chalk so ants and birds are fed at dawn—an act of daily compassion."
            )
        ),
        KolamTipInfo(
            BilingualText("செங்காவி (Kaavi) எல்லைக்கோடு", "The Auspicious Red Kaavi Border"),
            BilingualText(
                "வெள்ளைக் கோலத்தைச் சுற்றி செம்மண் காவி பூசுவது கோலத்திற்குத் தெளிவான அழகையும் பண்டிகை பொலிவையும் தருகிறது.",
                "Outlining white rice-flour curves with earthy red Kaavi creates striking visual contrast and marks sacred festive space."
            )
        ),
        KolamTipInfo(
            BilingualText("நேர் புள்ளி vs சந்துப் புள்ளி", "Ner Pulli vs Sandu (Idukku) Pulli"),
            BilingualText(
                "நேர் புள்ளிகள் சதுர வரிசையில் அமையும்; சந்துப் புள்ளிகள் ஒவ்வொரு வரிசையிலும் இடைவெளியில் நட்சத்திரம் போல அமையும்.",
                "Ner Pulli aligns dots in a neat square grid, whereas Sandu/Idukku Pulli staggers dots in alternating rows for diamonds and stars."
            )
        )
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 620.dp)
        ) {
            // Editorial Heritage Header Card
            Card(
                shape = MaterialTheme.shapes.extraLarge,
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_kolam_craft),
                        contentDescription = UiStrings.traditionsHeroTitle.get(language),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0x33200B06),
                                        Color(0xD92B0E07)
                                    )
                                )
                            )
                    )
                    Column(
                        verticalArrangement = Arrangement.Bottom,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp)
                    ) {
                        Text(
                            text = UiStrings.traditionsHeroTitle.get(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = UiStrings.traditionsHeroSubtitle.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFFFE5C7)
                        )
                    }
                }
            }

            // 4-Day Pongal Breakdown Cards
            dayEntries.forEach { info ->
                Card(
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Icon(
                                    imageVector = info.icon,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(22.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = info.day.label.get(language),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = info.dateNote.get(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        Text(
                            text = info.description.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = info.recommendedKolam.get(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            TextButton(
                                onClick = { onViewDayDesigns(info.day) },
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colorScheme.primary
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                modifier = Modifier.testTag("tradition_view_${info.day.name.lowercase()}")
                            ) {
                                Text(UiStrings.viewDesignsForDay.get(language))
                                Spacer(modifier = Modifier.size(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            Text(
                text = UiStrings.tipsHeading.get(language),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 4.dp)
            )

            tips.forEach { tip ->
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Text(
                            text = tip.title.get(language),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = tip.body.get(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
