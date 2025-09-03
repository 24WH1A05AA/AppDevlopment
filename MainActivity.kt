package com.example.myself

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import com.example.myself.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AboutMeScreen(
                        name = "T LAKSHMI VYSHNAVI",
                        hobbies = listOf("🎶 Listening to Music", "📺 Watching TV", "🎨 Painting", "📚 Watching documentaries")
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutMeScreen(
    name: String,
    hobbies: List<String>
) {
    // ✅ Multiple fun facts
    val funFacts = listOf(
        "I know a little bit of Korean! 🇰🇷",
        "I love painting sunsets 🌅",
        "I binge-watch K-dramas 🎬",
        "I enjoy learning new languages 📖"
    )
    var showFunFact by remember { mutableStateOf(false) }
    var currentFact by remember { mutableStateOf(funFacts.random()) }

    // ✅ Languages Known
    val languages = listOf("Painting", "Singing \uD83D\uDCAB")
    var selectedLanguage by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient( // ✅ Gradient background
                    listOf(Color(0xFFFF9A9E), Color(0xFFFAD0C4)) // pink → peach
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Title
            Text(
                text = "About Me",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 24.dp),
                textAlign = TextAlign.Center,
                color = Color.White // ✅ theme-based
            )

            // Photo
            ElevatedCard(
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.size(160.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.profile), // replace with your photo
                    contentDescription = "Profile photo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(Modifier.height(16.dp))

            // Name box
            ElevatedCard(
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth(0.9f),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = Color(0xFFE07B58), // ✅ orange background
                    contentColor = Color.White          // ✅ White text
                )
            ) {
                Text(
                    text = name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center,
                    color = Color.White // ✅ highlight with primary
                )
            }

            Spacer(Modifier.height(16.dp))

            // Fun fact button
            Button(
                onClick = {
                    if (!showFunFact) {
                        currentFact = funFacts.random()

                    }
                    showFunFact = !showFunFact
                },
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (showFunFact) "Hide fun fact" else "Show fun fact")

            }

            if (showFunFact) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = currentFact,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = Color(0xFF0D47A1) // ✅ readable on cards
                )
            }

            Spacer(Modifier.height(24.dp))

            // Hobbies
            Text(
                "Hobbies",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF0D47A1) // ✅ different accent
            )
            Spacer(Modifier.height(8.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth(0.8f),
            ) {
                hobbies.forEach { hobby ->
                    OutlinedButton(
                        onClick = { /* add actions later */ },
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(hobby)

                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            // ✅ Languages Known Section
            Text(
                "\uD83C\uDF08 My Special Abilities",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF0D47A1)
            )
            Spacer(Modifier.height(8.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth(0.7f),
            ) {
                languages.forEach { lang ->
                    OutlinedButton(
                        onClick = { selectedLanguage = lang },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (selectedLanguage == lang) Color(0xFF0ED2F7).copy(alpha = 0.3f) else Color.Transparent
                        )
                    ) {
                        Text(
                            text = lang,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium

                        )
                    }
                }
            }

            if (selectedLanguage != null) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "I know ${selectedLanguage!!}!",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF6200EE) // Deep Purple highlight
                )
            }
        }
    }
}
