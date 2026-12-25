package com.smartstudycenter.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.smartstudycenter.app.R
import com.smartstudycenter.app.ui.theme.RoyalBlue
import com.smartstudycenter.app.ui.theme.RoyalBlueDark
import com.smartstudycenter.app.ui.theme.SaffronGold
import com.smartstudycenter.app.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartTopBar(
    title: String,
    subtitle: String? = null,
    canNavigateBack: Boolean,
    onBack: () -> Unit,
    onShowCredits: () -> Unit
) {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (!subtitle.isNullOrBlank()) {
                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.85f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
            } else {
                Image(
                    painter = painterResource(id = R.drawable.app_logo),
                    contentDescription = "Smart Study Center Logo",
                    modifier = Modifier
                        .padding(start = 12.dp)
                        .size(34.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
            }
        },
        actions = {
            IconButton(onClick = onShowCredits) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Credits & About",
                    tint = Color.White
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = RoyalBlue,
            titleContentColor = Color.White
        )
    )
}

@Composable
fun StepProgressHeader(
    stepNumber: Int,
    totalSteps: Int = 5,
    heading: String,
    subheading: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                color = SaffronGold.copy(alpha = 0.18f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "STEP $stepNumber OF $totalSteps",
                    color = RoyalBlueDark,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            LinearProgressIndicator(
                progress = { stepNumber / totalSteps.toFloat() },
                modifier = Modifier
                    .weight(1f)
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = RoyalBlue,
                trackColor = RoyalBlue.copy(alpha = 0.15f)
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = heading,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = RoyalBlueDark
        )
        Text(
            text = subheading,
            fontSize = 13.sp,
            color = TextSecondary
        )
    }
}

@Composable
fun CreditsFooter() {
    Surface(
        color = RoyalBlueDark,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "App by Om Prakash Rai",
                color = SaffronGold,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
            Text(
                text = "Founder • Smart Study Center, Burari Nathu Pura",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 11.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun CreditsDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
            ) {
                Text("Close")
            }
        },
        icon = {
            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
        },
        title = {
            Text(
                text = "Smart Study Center",
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Complete MCQ & Textbook PDF Learning App for CBSE (Class 6–12) & NIOS (Class 10 & 12).",
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    color = TextSecondary
                )
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            Brush.linearGradient(listOf(RoyalBlue, RoyalBlueDark))
                        )
                        .padding(14.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Icon(
                            imageVector = Icons.Default.School,
                            contentDescription = null,
                            tint = SaffronGold,
                            modifier = Modifier
                                .size(28.dp)
                                .background(Color.White.copy(alpha = 0.12f), CircleShape)
                                .padding(4.dp)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "App by Om Prakash Rai",
                            color = SaffronGold,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                        Text(
                            text = "Founder, Smart Study Center",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp
                        )
                        Text(
                            text = "Burari Nathu Pura",
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 12.sp
                        )
                    }
                }
                Text(
                    text = "5 Subjects: Hindi • English • Science • SST • Maths\n30 MCQs per Chapter + Textbook PDF",
                    fontSize = 11.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
            }
        }
    )
}
