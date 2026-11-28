package com.example.ui.screens

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.LicenseManager
import com.example.ui.components.AdminLicenseGeneratorDialog
import com.example.ui.components.AdminPinDialog
import com.example.ui.components.NeumorphicCard
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.LocalNeuColors
import java.util.Locale

@Composable
fun LicenseActivationScreen(
    onActivateLicense: (String) -> Boolean,
    onActivationSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(enabled = true) {
        // Full version must be activated before accessing Dashboard
    }

    val neu = LocalNeuColors.current
    val context = LocalContext.current
    var codeInput by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }
    var showAdminPinDialog by remember { mutableStateOf(false) }
    var showAdminGeneratorDialog by remember { mutableStateOf(false) }
    var secretTapCount by remember { mutableStateOf(0) }
    var lastSecretTapMillis by remember { mutableStateOf(0L) }

    fun handleSecretTap() {
        val now = System.currentTimeMillis()
        val nextCount = if (now - lastSecretTapMillis <= 2000L) {
            secretTapCount + 1
        } else {
            1
        }
        lastSecretTapMillis = now
        if (nextCount >= 7) {
            secretTapCount = 0
            showAdminPinDialog = true
        } else {
            secretTapCount = nextCount
        }
    }

    fun submitCode() {
        val success = onActivateLicense(codeInput)
        if (success) {
            errorText = null
            Toast.makeText(context, "Lisensi Full Version berhasil diaktifkan!", Toast.LENGTH_SHORT).show()
            onActivationSuccess()
        } else {
            errorText = "Kode lisensi tidak valid. Pastikan format CPNS-XXXX-YYYY benar."
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(neu.background)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .testTag("license_activation_screen"),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_fg_art),
                contentDescription = "Logo Simulasi CAT CPNS",
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = ::handleSecretTap
                    )
                    .testTag("activation_logo_secret_trigger"),
                contentScale = ContentScale.Crop
            )

            NeumorphicCard(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = 24.dp,
                surfaceColor = neu.elevated,
                contentPadding = PaddingValues(22.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VerifiedUser,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Aktivasi Lisensi Full Version",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Text(
                        text = "Simulasi CAT CPNS",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = ::handleSecretTap
                            )
                            .testTag("activation_title_secret_trigger")
                    )

                    Text(
                        text = "Masukkan kode lisensi Anda untuk membuka akses penuh selamanya secara offline tanpa batas waktu.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )

                    OutlinedTextField(
                        value = codeInput,
                        onValueChange = { raw ->
                            codeInput = raw.uppercase(Locale.US).replace(" ", "")
                            errorText = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("license_code_input"),
                        label = { Text("Kode Lisensi (CPNS-XXXX-YYYY)") },
                        placeholder = { Text("CPNS-XXXX-YYYY") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Key,
                                contentDescription = null
                            )
                        },
                        textStyle = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = JetBrainsMono,
                            fontWeight = FontWeight.Bold
                        ),
                        singleLine = true,
                        isError = errorText != null,
                        supportingText = errorText?.let { msg -> { Text(msg) } },
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Characters,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { submitCode() }
                        ),
                        shape = RoundedCornerShape(14.dp)
                    )

                    Button(
                        onClick = { submitCode() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("activate_license_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "Aktifkan Full Version",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = { openOrderLicenseEmail(context) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("order_license_email_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Email,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Belum Punya Kode? Pesan via Email",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Text(
                text = "by Rafline Dev",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    if (showAdminPinDialog) {
        AdminPinDialog(
            onDismiss = { showAdminPinDialog = false },
            onPinVerified = {
                showAdminPinDialog = false
                showAdminGeneratorDialog = true
            }
        )
    }

    if (showAdminGeneratorDialog) {
        AdminLicenseGeneratorDialog(
            onDismiss = { showAdminGeneratorDialog = false },
            onUseCode = { selectedCode ->
                codeInput = selectedCode
                errorText = null
                showAdminGeneratorDialog = false
            }
        )
    }
}

private fun openOrderLicenseEmail(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse(LicenseManager.buildOrderLicenseMailtoUri())
        putExtra(Intent.EXTRA_SUBJECT, LicenseManager.ORDER_LICENSE_SUBJECT)
    }
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(
            context,
            "Tidak ada aplikasi email. Hubungi: ${LicenseManager.ORDER_EMAIL}",
            Toast.LENGTH_LONG
        ).show()
    }
}
