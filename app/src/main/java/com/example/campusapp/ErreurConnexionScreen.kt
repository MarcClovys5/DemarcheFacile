package com.example.campusapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campusapp.ui.components.AppIcons
import com.example.campusapp.ui.components.DemoTopBadge
import com.example.campusapp.ui.components.PrimaryPillButton
import com.example.campusapp.ui.components.SecondaryPillButton
import com.example.campusapp.ui.theme.AlertBackground
import com.example.campusapp.ui.theme.AlertRed
import com.example.campusapp.ui.theme.CampusAppTheme
import com.example.campusapp.ui.theme.ScreenBackground
import com.example.campusapp.ui.theme.TextPrimary
import com.example.campusapp.ui.theme.TextSecondary

@Composable
fun ErreurConnexionScreen(
    onRetry: () -> Unit,
    onBackToDocuments: () -> Unit,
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
                text = "À proximité",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 26.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Box(
            modifier = Modifier
                .size(112.dp)
                .clip(RoundedCornerShape(34.dp))
                .background(AlertBackground),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = AppIcons.WifiOff,
                contentDescription = null,
                tint = AlertRed,
                modifier = Modifier.size(48.dp)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "La connexion fait une pause",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontSize = 24.sp,
                lineHeight = 32.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Impossible de charger la carte.\nVérifiez votre connexion Internet,\npuis réessayez.",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 14.5.sp,
                lineHeight = 22.sp,
                color = TextSecondary
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(36.dp))

        PrimaryPillButton(
            text = "Réessayer",
            onClick = onRetry
        )

        Spacer(modifier = Modifier.height(14.dp))

        SecondaryPillButton(
            text = "Retour aux documents",
            onClick = onBackToDocuments
        )

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Votre progression reste conservée sur cet appareil.",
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
private fun ErreurConnexionScreenPreview() {
    CampusAppTheme {
        ErreurConnexionScreen(
            onRetry = {},
            onBackToDocuments = {}
        )
    }
}
