package com.example.campusapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campusapp.ui.components.AppIcons
import com.example.campusapp.ui.components.DemoTopBadge
import com.example.campusapp.ui.components.PrimaryPillButton
import com.example.campusapp.ui.theme.BrandGreen
import com.example.campusapp.ui.theme.CampusAppTheme
import com.example.campusapp.ui.theme.FilterBackground
import com.example.campusapp.ui.theme.ScreenBackground
import com.example.campusapp.ui.theme.SoftGreen
import com.example.campusapp.ui.theme.SurfaceWhite
import com.example.campusapp.ui.theme.TextPrimary
import com.example.campusapp.ui.theme.TextSecondary

@Composable
fun EtatVideScreen(
    onExploreDocuments: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .padding(horizontal = 20.dp)
            .padding(bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Spacer(modifier = Modifier.height(12.dp))
            DemoTopBadge()
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Mes démarches",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 26.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Empty segmented toggle (En cours · 0 / Terminées · 0)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(50))
                    .background(FilterBackground)
                    .padding(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .clip(RoundedCornerShape(50))
                        .background(BrandGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "En cours · 0",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = SurfaceWhite
                        )
                    )
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color.Transparent),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Terminées · 0",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextSecondary
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .size(112.dp)
                .clip(RoundedCornerShape(34.dp))
                .background(SoftGreen),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = AppIcons.FolderPlus,
                contentDescription = null,
                tint = BrandGreen,
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Votre première démarche\ncommence ici",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontSize = 24.sp,
                lineHeight = 32.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Choisissez un document pour découvrir\nles pièces utiles et préparer votre dossier\nà votre rythme.",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 14.5.sp,
                lineHeight = 22.sp,
                color = TextSecondary
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(34.dp))

        PrimaryPillButton(
            text = "Explorer les documents",
            onClick = onExploreDocuments
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Aucun compte requis pour consulter les fiches.",
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 12.5.sp,
                color = TextSecondary
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true)
@Composable
private fun EtatVideScreenPreview() {
    CampusAppTheme {
        EtatVideScreen(onExploreDocuments = {})
    }
}


