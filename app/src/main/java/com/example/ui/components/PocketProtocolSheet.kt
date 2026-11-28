package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MedicalInformation
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.PocketProtocol
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PocketProtocolSheet(
    protocol: PocketProtocol,
    isArabic: Boolean,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = SlateMid,
        contentColor = TextPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.MedicalInformation,
                    contentDescription = "Pocket Protocol",
                    tint = CyanPrimary
                )
                Column {
                    Text(
                        text = if (isArabic) "بروتوكول الجيب السريري (POCKET PROTOCOL)" else "CHAIRSIDE POCKET PROTOCOL",
                        style = MaterialTheme.typography.labelMedium,
                        color = CyanPrimary
                    )
                    Text(
                        text = protocol.localizedTitle(isArabic),
                        style = MaterialTheme.typography.headlineSmall,
                        color = TextPrimary
                    )
                }
            }

            MedicalSolidCard(borderColor = CardCyanBorder) {
                ProtocolRow(
                    label = if (isArabic) "السرعة (RPM)" else "SPEED (RPM)",
                    value = protocol.localizedRpm(isArabic),
                    accent = CyanPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                ProtocolRow(
                    label = if (isArabic) "العزم (Torque)" else "TORQUE",
                    value = protocol.localizedTorque(isArabic),
                    accent = EmeraldSafe
                )
                Spacer(modifier = Modifier.height(8.dp))
                ProtocolRow(
                    label = if (isArabic) "التبريد (Irrigation)" else "IRRIGATION",
                    value = protocol.localizedIrrigation(isArabic),
                    accent = AmberWarn
                )
            }

            MedicalSolidCard {
                Text(
                    text = if (isArabic) "هوامش الأمان (SAFETY MARGINS)" else "SAFETY MARGINS",
                    style = MaterialTheme.typography.labelMedium,
                    color = CrimsonRedFlag,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                protocol.localizedDistances(isArabic).forEach { line ->
                    Text(
                        text = "• $line",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }

            MedicalSolidCard {
                Text(
                    text = if (isArabic) "التسلسل السريري (SEQUENCE)" else "CLINICAL SEQUENCE",
                    style = MaterialTheme.typography.labelMedium,
                    color = EmeraldSafe,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                protocol.localizedSteps(isArabic).forEach { step ->
                    Text(
                        text = step,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary,
                        modifier = Modifier.padding(vertical = 3.dp)
                    )
                }
            }

            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CyanPrimary, contentColor = SlateDeep)
            ) {
                Text(
                    text = if (isArabic) "إغلاق البروتوكول" else "Close Pocket Protocol",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun ProtocolRow(label: String, value: String, accent: Color) {
    Column {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = accent)
        Text(text = value, style = MaterialTheme.typography.bodyMedium, color = TextPrimary, fontWeight = FontWeight.Medium)
    }
}
