package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.SupabaseSyncState
import com.example.data.model.*
import com.example.ui.components.MedicalSolidCard
import com.example.ui.components.MetricPill
import com.example.ui.theme.*
import com.example.ui.viewmodel.AdminConnectionState
import java.util.UUID
import kotlin.math.roundToInt

private enum class AdminCmsMode(val labelEn: String, val labelAr: String) {
    LESSON("New Lesson", "درس جديد"),
    HOTSPOT("Add Hotspot", "إضافة معلم"),
    CLINICAL_CASE("New Case", "حالة سريرية")
}

@Composable
fun AdminPinDialog(
    isArabic: Boolean,
    onDismiss: () -> Unit,
    onVerifyPin: (String) -> Boolean
) {
    var pinInput by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = SlateMid,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Rounded.Lock, contentDescription = null, tint = CyanPrimary)
                Text(if (isArabic) "دخول محرر المحتوى (Admin CMS)" else "Instructor CMS Access")
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = if (isArabic) "أدخل رمز الدخول لفتح منشئ المحتوى (الرمز الافتراضي: 1234)." else "Enter instructor PIN to open the Content Builder (default PIN: 1234).",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                OutlinedTextField(
                    value = pinInput,
                    onValueChange = {
                        if (it.length <= 8) {
                            pinInput = it
                            isError = false
                        }
                    },
                    label = { Text(if (isArabic) "رمز PIN" else "Admin PIN") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    isError = isError,
                    supportingText = if (isError) {
                        { Text(if (isArabic) "الرمز غير صحيح. الافتراضي هو 1234." else "Incorrect PIN. Default is 1234.", color = CrimsonRedFlag) }
                    } else null,
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_pin_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (!onVerifyPin(pinInput)) {
                        isError = true
                    }
                },
                modifier = Modifier.testTag("admin_pin_submit"),
                colors = ButtonDefaults.buttonColors(containerColor = CyanPrimary, contentColor = SlateDeep)
            ) {
                Text(if (isArabic) "فتح" else "Unlock", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (isArabic) "إلغاء" else "Cancel", color = TextSecondary)
            }
        }
    )
}

@Composable
fun AdminBuilderModal(
    isArabic: Boolean,
    syncState: SupabaseSyncState,
    adminConnectionState: AdminConnectionState,
    existingLessons: List<Lesson>,
    existingCases: List<ClinicalCase>,
    onClose: () -> Unit,
    onTestConnection: () -> Unit,
    onRefreshSync: () -> Unit,
    onSaveLesson: (Lesson) -> Unit,
    onUpdateLesson: (Lesson) -> Unit,
    onSaveHotspot: (lessonId: String, hotspot: HotspotPin, onComplete: (String) -> Unit) -> Unit,
    onDeleteHotspot: (lessonId: String, hotspotId: String, onComplete: (String) -> Unit) -> Unit,
    onSaveClinicalCase: (ClinicalCase) -> Unit,
    onUpdateClinicalCase: (ClinicalCase) -> Unit,
    onDeleteClinicalCase: (String) -> Unit,
    onDeleteCustomLesson: (String) -> Unit,
    onExportJson: () -> String,
    onImportJson: (String, (Result<Int>) -> Unit) -> Unit
) {
    BackHandler { onClose() }
    LaunchedEffect(Unit) { onTestConnection() }

    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val density = LocalDensity.current

    var cmsMode by remember { mutableStateOf(AdminCmsMode.LESSON) }
    var editingLessonId by remember { mutableStateOf<String?>(null) }

    var selectedLevel by remember { mutableIntStateOf(1) }
    var title by remember { mutableStateOf("") }
    var summary by remember { mutableStateOf("") }
    var videoUrl by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }
    var redFlag by remember { mutableStateOf("") }
    var pearlsText by remember { mutableStateOf("Verify 2.0 mm clearance on CBCT\nUse copious chilled 0.9% sterile saline") }

    val chapters = remember {
        mutableStateListOf(
            ChapterTimestamp("00:00", 0, "Introduction & Mapping", "Review surgical anatomy and margins.", "المقدمة والتخطيط", "مراجعة التشريح الجراحي وهوامش الأمان.")
        )
    }
    var chTime by remember { mutableStateOf("00:45") }
    var chTitle by remember { mutableStateOf("") }

    val hotspots = remember { mutableStateListOf<HotspotPin>() }
    var pendingX by remember { mutableFloatStateOf(0.50f) }
    var pendingY by remember { mutableFloatStateOf(0.50f) }
    var hsLabel by remember { mutableStateOf("") }
    var hsMetric by remember { mutableStateOf("2.0 mm Margin") }
    var hsNote by remember { mutableStateOf("") }
    var hsCritical by remember { mutableStateOf(false) }
    var previewSize by remember { mutableStateOf(IntSize.Zero) }

    var quizQuestion by remember { mutableStateOf("") }
    var optA by remember { mutableStateOf("") }
    var optB by remember { mutableStateOf("") }
    var optC by remember { mutableStateOf("") }
    var optD by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }
    var quizExplanation by remember { mutableStateOf("") }

    var jsonPasteDialogOpen by remember { mutableStateOf(false) }
    var pastedJson by remember { mutableStateOf("") }
    var feedbackMsg by remember { mutableStateOf<String?>(null) }

    val exportFileLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                val json = onExportJson()
                context.contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(json.toByteArray())
                }
                feedbackMsg = if (isArabic) "تم تصدير ملف JSON بنجاح." else "Exported curriculum JSON file."
            }.onFailure {
                feedbackMsg = "Export failed: ${it.message}"
            }
        }
    }

    val importFileLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                val content = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: ""
                onImportJson(content) { res ->
                    feedbackMsg = res.fold(
                        onSuccess = { if (isArabic) "تم استيراد $it درس بنجاح." else "Imported $it lesson(s) cleanly." },
                        onFailure = { "Import error: ${it.message}" }
                    )
                }
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = SlateDeep
    ) {
        Column(modifier = Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing)) {
            Surface(
                color = SlateMid,
                border = BorderStroke(1.dp, CardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null, tint = CyanPrimary)
                        Column {
                            Text(
                                text = if (isArabic) "منشئ المحتوى السريري (Supabase CMS)" else "Admin Content Builder (Supabase)",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isArabic) "إدراج الدروس والمعالم والحالات مباشرة إلى السحابة" else "Insert lessons, hotspots & clinical cases to Supabase",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.size(48.dp).testTag("admin_close_button")
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = "Close CMS", tint = TextPrimary)
                    }
                }
            }

            // Live Supabase Connection Status Badge (SELECT count(*) FROM implant_levels)
            val (badgeBg, badgeBorder, badgeTextColor, badgeText) = when (adminConnectionState) {
                is AdminConnectionState.Connected -> listOf(
                    EmeraldDarkBg,
                    EmeraldSafe,
                    EmeraldSafe,
                    "Connected to Supabase (${adminConnectionState.levelCount} Levels)"
                )
                is AdminConnectionState.Error -> listOf(
                    CrimsonDarkBg,
                    CrimsonRedFlag,
                    CrimsonRedFlag,
                    adminConnectionState.message
                )
                AdminConnectionState.Checking, AdminConnectionState.Idle -> listOf(
                    CyanDarkBg,
                    CardCyanBorder,
                    CyanPrimary,
                    if (isArabic) "جاري فحص الاتصال بـ Supabase..." else "Testing Supabase connection..."
                )
            }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .testTag("admin_connection_badge"),
                shape = RoundedCornerShape(10.dp),
                color = badgeBg as Color,
                border = BorderStroke(1.dp, badgeBorder as Color)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = when (adminConnectionState) {
                            is AdminConnectionState.Connected -> Icons.Rounded.CheckCircle
                            is AdminConnectionState.Error -> Icons.Rounded.ErrorOutline
                            else -> Icons.Rounded.Sync
                        },
                        contentDescription = null,
                        tint = badgeTextColor as Color,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = badgeText as String,
                        style = MaterialTheme.typography.labelLarge,
                        color = badgeTextColor,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 14.dp, bottom = 36.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (feedbackMsg != null) {
                    item {
                        MetricPill(text = feedbackMsg!!, accentColor = EmeraldSafe)
                    }
                }

                item {
                    MedicalSolidCard(borderColor = CardCyanBorder) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isArabic) "مزامنة Supabase والنسخ الاحتياطي" else "Supabase Sync & JSON Backup",
                                style = MaterialTheme.typography.titleSmall,
                                color = CyanPrimary
                            )
                            OutlinedButton(
                                onClick = {
                                    onTestConnection()
                                    onRefreshSync()
                                },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                modifier = Modifier.defaultMinSize(minHeight = 36.dp).testTag("cms_sync_now"),
                                border = BorderStroke(1.dp, CyanPrimary)
                            ) {
                                Icon(Icons.Rounded.Sync, contentDescription = null, tint = CyanPrimary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isArabic) "مزامنة الآن" else "Sync Now", color = CyanPrimary, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        val statusLabel = when (syncState) {
                            is SupabaseSyncState.Syncing -> if (isArabic) "جاري جلب الجداول من Supabase..." else "Fetching tables from Supabase..."
                            is SupabaseSyncState.Synced -> if (isArabic) "متصل بـ Supabase (${syncState.rowsLoaded} سجل)" else "Connected to Supabase (${syncState.rowsLoaded} rows)"
                            is SupabaseSyncState.FallbackSeed -> if (syncState.missingKey) {
                                if (isArabic) "مفتاح SUPABASE_ANON_KEY غير مضبوط بعد (وضع محلي)" else "SUPABASE_ANON_KEY missing in Secrets (Local fallback)"
                            } else {
                                if (isArabic) "وضع الاحتياط المحلي (الجداول فارغة أو غير متصلة)" else "Local seed fallback (empty tables or offline)"
                            }
                            is SupabaseSyncState.Idle -> if (isArabic) "جاهز للمزامنة" else "Ready to sync"
                        }
                        MetricPill(
                            text = statusLabel,
                            accentColor = if (syncState is SupabaseSyncState.Synced) EmeraldSafe else AmberWarn
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = { exportFileLauncher.launch("implantpro_lessons_backup.json") },
                                modifier = Modifier.weight(1f).height(46.dp).testTag("cms_export_json"),
                                border = BorderStroke(1.dp, CyanPrimary)
                            ) {
                                Icon(Icons.Rounded.Download, contentDescription = null, tint = CyanPrimary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isArabic) "تصدير" else "Export", color = CyanPrimary)
                            }
                            OutlinedButton(
                                onClick = {
                                    clipboard.setText(AnnotatedString(onExportJson()))
                                    feedbackMsg = if (isArabic) "تم نسخ JSON إلى الحافظة." else "Copied full lessons JSON to clipboard."
                                },
                                modifier = Modifier.weight(1f).height(46.dp),
                                border = BorderStroke(1.dp, CardBorder)
                            ) {
                                Icon(Icons.Rounded.ContentCopy, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isArabic) "نسخ" else "Copy", color = TextPrimary)
                            }
                            OutlinedButton(
                                onClick = { importFileLauncher.launch(arrayOf("application/json", "text/*")) },
                                modifier = Modifier.weight(1f).height(46.dp).testTag("cms_import_json"),
                                border = BorderStroke(1.dp, EmeraldSafe)
                            ) {
                                Icon(Icons.Rounded.Upload, contentDescription = null, tint = EmeraldSafe, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isArabic) "استيراد" else "Import", color = EmeraldSafe)
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        TextButton(onClick = { jsonPasteDialogOpen = true }) {
                            Text(if (isArabic) "أو لصق نص JSON يدوياً" else "Or paste JSON payload manually", color = TextSecondary)
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AdminCmsMode.entries.forEach { mode ->
                            FilterChip(
                                selected = cmsMode == mode,
                                onClick = { cmsMode = mode },
                                label = { Text(if (isArabic) mode.labelAr else mode.labelEn) },
                                modifier = Modifier.testTag("cms_mode_${mode.name}"),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = CyanPrimary,
                                    selectedLabelColor = SlateDeep,
                                    containerColor = SlateMid,
                                    labelColor = TextSecondary
                                )
                            )
                        }
                    }
                }

                when (cmsMode) {
                    AdminCmsMode.HOTSPOT -> {
                        item {
                            StandaloneHotspotForm(
                                isArabic = isArabic,
                                existingLessons = existingLessons,
                                onSaveHotspot = { lessonId, pin ->
                                    onSaveHotspot(lessonId, pin) { msg ->
                                        feedbackMsg = msg
                                    }
                                },
                                onDeleteHotspot = { lessonId, hotspotId ->
                                    onDeleteHotspot(lessonId, hotspotId) { msg ->
                                        feedbackMsg = msg
                                    }
                                }
                            )
                        }
                    }

                    AdminCmsMode.CLINICAL_CASE -> {
                        item {
                            ClinicalCaseBuilderForm(
                                isArabic = isArabic,
                                existingCases = existingCases,
                                onSaveCase = onSaveClinicalCase,
                                onUpdateCase = onUpdateClinicalCase,
                                onDeleteCase = onDeleteClinicalCase
                            )
                        }
                    }

                    AdminCmsMode.LESSON -> {
                        item {
                            MedicalSolidCard {
                                Text(if (isArabic) "1. بيانات الدرس" else "1. Lesson Metadata", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(if (isArabic) "اختر المستوى (1–6)" else "Select Level (1–6)", style = MaterialTheme.typography.labelLarge, color = TextSecondary)
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    (1..6).forEach { lvl ->
                                        FilterChip(
                                            selected = selectedLevel == lvl,
                                            onClick = { selectedLevel = lvl },
                                            label = { Text(if (isArabic) "مستوى $lvl" else "Level $lvl") },
                                            modifier = Modifier.testTag("cms_level_$lvl"),
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = CyanPrimary,
                                                selectedLabelColor = SlateDeep,
                                                containerColor = SlateDeep,
                                                labelColor = TextSecondary
                                            )
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                                CmsInputField(value = title, onValueChange = { title = it }, label = if (isArabic) "عنوان الدرس *" else "Lesson Title *", tag = "cms_title")
                                Spacer(modifier = Modifier.height(8.dp))
                                CmsInputField(value = summary, onValueChange = { summary = it }, label = if (isArabic) "الملخص السريري" else "Clinical Summary", singleLine = false)
                                Spacer(modifier = Modifier.height(8.dp))
                                CmsInputField(value = videoUrl, onValueChange = { videoUrl = it }, label = if (isArabic) "رابط الفيديو / المحاكاة (اختياري)" else "Video / Animation URL (optional)")
                            }
                        }

                        item {
                            MedicalSolidCard {
                                Text(if (isArabic) "2. فصول الفيديو (${chapters.size})" else "2. Chapter Timestamps (${chapters.size})", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    CmsInputField(value = chTime, onValueChange = { chTime = it }, label = "MM:SS", modifier = Modifier.weight(0.35f))
                                    CmsInputField(value = chTitle, onValueChange = { chTitle = it }, label = if (isArabic) "عنوان الفصل" else "Chapter Title", modifier = Modifier.weight(0.65f))
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedButton(
                                    onClick = {
                                        if (chTitle.isNotBlank()) {
                                            chapters.add(
                                                ChapterTimestamp(
                                                    timeLabel = chTime.ifBlank { "01:00" },
                                                    seconds = parseMmSs(chTime),
                                                    title = chTitle.trim(),
                                                    description = "Custom chapter marker",
                                                    titleAr = chTitle.trim(),
                                                    descriptionAr = "فصل مضاف بواسطة المدرب"
                                                )
                                            )
                                            chTitle = ""
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().height(44.dp),
                                    border = BorderStroke(1.dp, CyanPrimary)
                                ) {
                                    Text(if (isArabic) "+ إضافة فصل زمني" else "+ Add Chapter Pill", color = CyanPrimary)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                chapters.forEach { ch ->
                                    Text("• ${ch.timeLabel} — ${ch.localizedTitle(isArabic)}", style = ClinicalMonoStyle, color = TextSecondary)
                                }
                            }
                        }

                        item {
                            MedicalSolidCard(borderColor = CardCyanBorder) {
                                Text(if (isArabic) "3. أداة وضع نقاط التشريح (Hotspot Placer)" else "3. Interactive Hotspot Placer", style = MaterialTheme.typography.titleMedium, color = CyanPrimary)
                                Text(
                                    text = if (isArabic) "الصق رابط صورة (أو استخدم صورة CBCT الافتراضية) واضغط في أي مكان لتسجيل الإحداثيات (X%, Y%)." else "Paste an image URL (or use default CBCT) and tap anywhere on the preview to record (X%, Y%).",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                CmsInputField(value = imageUrl, onValueChange = { imageUrl = it }, label = if (isArabic) "رابط صورة المخطط / CBCT (اختياري)" else "Diagram / CBCT Image URL (optional)")
                                Spacer(modifier = Modifier.height(10.dp))

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(4f / 3f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(SlateDeep)
                                        .border(1.dp, CyanPrimary, RoundedCornerShape(12.dp))
                                        .onSizeChanged { previewSize = it }
                                        .pointerInput(Unit) {
                                            detectTapGestures { offset ->
                                                if (previewSize.width > 0 && previewSize.height > 0) {
                                                    pendingX = (offset.x / previewSize.width).coerceIn(0.04f, 0.96f)
                                                    pendingY = (offset.y / previewSize.height).coerceIn(0.04f, 0.96f)
                                                }
                                            }
                                        }
                                        .testTag("cms_hotspot_canvas")
                                ) {
                                    if (imageUrl.isNotBlank()) {
                                        AsyncImage(
                                            model = imageUrl,
                                            contentDescription = "Hotspot placement preview",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    } else {
                                        Image(
                                            painter = painterResource(id = R.drawable.img_cbct_atlas),
                                            contentDescription = "Default CBCT preview",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier.fillMaxSize()
                                        )
                                    }

                                    if (previewSize.width > 0 && previewSize.height > 0) {
                                        val halfPinPx = with(density) { 10.dp.roundToPx() }
                                        hotspots.forEach { pin ->
                                            Box(
                                                modifier = Modifier
                                                    .offset {
                                                        IntOffset(
                                                            (pin.xPercent * previewSize.width).roundToInt() - halfPinPx,
                                                            (pin.yPercent * previewSize.height).roundToInt() - halfPinPx
                                                        )
                                                    }
                                                    .size(20.dp)
                                                    .clip(CircleShape)
                                                    .background(EmeraldSafe)
                                                    .border(2.dp, Color.White, CircleShape)
                                            )
                                        }
                                        Box(
                                            modifier = Modifier
                                                .offset {
                                                    IntOffset(
                                                        (pendingX * previewSize.width).roundToInt() - halfPinPx,
                                                        (pendingY * previewSize.height).roundToInt() - halfPinPx
                                                    )
                                                }
                                                .size(20.dp)
                                                .clip(CircleShape)
                                                .background(CyanPrimary)
                                                .border(2.dp, Color.White, CircleShape)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                                MetricPill(
                                    text = "X=${(pendingX * 100).roundToInt()}%, Y=${(pendingY * 100).roundToInt()}%",
                                    accentColor = CyanPrimary
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                CmsInputField(value = hsLabel, onValueChange = { hsLabel = it }, label = if (isArabic) "اسم المعلم التشريحي" else "Hotspot Label")
                                Spacer(modifier = Modifier.height(6.dp))
                                CmsInputField(value = hsMetric, onValueChange = { hsMetric = it }, label = if (isArabic) "قياس الأمان (مثال: 2.0 mm)" else "Safety Measurement (e.g. 2.0 mm)")
                                Spacer(modifier = Modifier.height(6.dp))
                                CmsInputField(value = hsNote, onValueChange = { hsNote = it }, label = if (isArabic) "الملاحظة السريرية" else "Clinical Note", singleLine = false)
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(
                                        checked = hsCritical,
                                        onCheckedChange = { hsCritical = it },
                                        colors = CheckboxDefaults.colors(checkedColor = CrimsonRedFlag)
                                    )
                                    Text(
                                        text = if (isArabic) "تحديد كمنطقة خطر حرجة (أحمر)" else "Mark as Critical Danger Zone (Crimson)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextPrimary
                                    )
                                }
                                OutlinedButton(
                                    onClick = {
                                        if (hsLabel.isNotBlank()) {
                                            hotspots.add(
                                                HotspotPin(
                                                    id = UUID.randomUUID().toString(),
                                                    xPercent = pendingX,
                                                    yPercent = pendingY,
                                                    label = hsLabel.trim(),
                                                    clinicalNote = hsNote.ifBlank { "Verify anatomical clearance on CBCT." },
                                                    safetyMetric = hsMetric.ifBlank { "Verify Margin" },
                                                    isCriticalZone = hsCritical,
                                                    labelAr = hsLabel.trim(),
                                                    clinicalNoteAr = hsNote.ifBlank { "تحقق من مسافة الأمان التشريحية على CBCT." },
                                                    safetyMetricAr = hsMetric.ifBlank { "تحقق من الهامش" }
                                                )
                                            )
                                            hsLabel = ""
                                            hsNote = ""
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().height(44.dp).testTag("cms_add_hotspot"),
                                    border = BorderStroke(1.dp, EmeraldSafe)
                                ) {
                                    Text(if (isArabic) "+ تثبيت النقطة (${hotspots.size})" else "+ Attach Hotspot (${hotspots.size} placed)", color = EmeraldSafe)
                                }
                            }
                        }

                        item {
                            MedicalSolidCard {
                                Text(if (isArabic) "4. اللآلئ السريرية، التنبيه الحرج والاختبار" else "4. Pearls, Red Flag & Quiz", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                Spacer(modifier = Modifier.height(8.dp))
                                CmsInputField(
                                    value = pearlsText,
                                    onValueChange = { pearlsText = it },
                                    label = if (isArabic) "لآلئ سريرية (سطر لكل نقطة)" else "Clinical Pearls (one per line)",
                                    singleLine = false
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                CmsInputField(
                                    value = redFlag,
                                    onValueChange = { redFlag = it },
                                    label = if (isArabic) "تحذير جراحي حرج (Red Flag)" else "Critical Red Flag Warning",
                                    singleLine = false
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(if (isArabic) "سؤال تقييم (اختياري)" else "Quiz Question (Optional)", style = MaterialTheme.typography.labelLarge, color = CyanPrimary)
                                Spacer(modifier = Modifier.height(6.dp))
                                CmsInputField(value = quizQuestion, onValueChange = { quizQuestion = it }, label = if (isArabic) "نص السؤال" else "Question prompt")
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    CmsInputField(value = optA, onValueChange = { optA = it }, label = "A", modifier = Modifier.weight(1f))
                                    CmsInputField(value = optB, onValueChange = { optB = it }, label = "B", modifier = Modifier.weight(1f))
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    CmsInputField(value = optC, onValueChange = { optC = it }, label = "C", modifier = Modifier.weight(1f))
                                    CmsInputField(value = optD, onValueChange = { optD = it }, label = "D", modifier = Modifier.weight(1f))
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    listOf("A", "B", "C", "D").forEachIndexed { i, letter ->
                                        FilterChip(
                                            selected = correctIdx == i,
                                            onClick = { correctIdx = i },
                                            label = { Text(if (isArabic) "الصحيح: $letter" else "Correct: $letter") }
                                        )
                                    }
                                }
                                CmsInputField(value = quizExplanation, onValueChange = { quizExplanation = it }, label = if (isArabic) "التعليل العلمي" else "Quiz Explanation")
                            }
                        }

                        item {
                            Button(
                                onClick = {
                                    if (title.isBlank()) {
                                        feedbackMsg = if (isArabic) "يرجى إدخال عنوان الدرس أولاً." else "Please enter a Lesson Title before saving."
                                        return@Button
                                    }
                                    val pearls = pearlsText.lines().map { it.trim() }.filter { it.isNotBlank() }
                                    val opts = listOf(optA, optB, optC, optD).filter { it.isNotBlank() }
                                    val quizList = if (quizQuestion.isNotBlank() && opts.size >= 2) {
                                        listOf(
                                            QuizQuestion(
                                                id = UUID.randomUUID().toString(),
                                                question = quizQuestion.trim(),
                                                options = opts,
                                                correctIndex = correctIdx.coerceIn(0, opts.lastIndex),
                                                explanation = quizExplanation.ifBlank { "Verified by instructor curriculum." },
                                                questionAr = quizQuestion.trim(),
                                                optionsAr = opts,
                                                explanationAr = quizExplanation.ifBlank { "موثق من قبل المحاضر." }
                                            )
                                        )
                                    } else emptyList()

                                    val nextOrderIndex = existingLessons
                                        .filter { it.levelNumber == selectedLevel }
                                        .maxOfOrNull { it.orderIndex }?.plus(1) ?: 1

                                    val newLesson = Lesson(
                                        id = editingLessonId ?: UUID.randomUUID().toString(),
                                        levelNumber = selectedLevel,
                                        title = title.trim(),
                                        summary = summary.ifBlank { "Instructor-authored clinical module for Level $selectedLevel." },
                                        estimatedMinutes = 7,
                                        videoUrl = videoUrl.trim(),
                                        customImageUrl = imageUrl.trim(),
                                        diagramType = DiagramType.CBCT_PLANNING,
                                        chapters = chapters.toList(),
                                        hotspots = hotspots.toList(),
                                        beforeAfter = BeforeAfterSpec(
                                            beforeLabel = "Pre-Op Site",
                                            afterLabel = "Post-Op Restoration",
                                            clinicalCaption = "Instructor clinical comparison",
                                            caseVariant = "CBCT_PLANNING",
                                            beforeLabelAr = "قبل الجراحة",
                                            afterLabelAr = "بعد الترميم",
                                            clinicalCaptionAr = "مقارنة سريرية مضافة"
                                        ),
                                        instrumentCardIds = listOf("inst_pilot_20", "inst_twist_28", "inst_torque_wrench"),
                                        clinicalPearls = pearls.ifEmpty { listOf("Follow Misch 3D safety rules.") },
                                        redFlagWarning = redFlag.ifBlank { "CRITICAL RED FLAG: Always verify 2.0 mm clearance from vital neurovascular structures." },
                                        quizQuestions = quizList,
                                        pocketProtocol = PocketProtocol(
                                            title = title.trim(),
                                            rpm = "600–1000 RPM Drilling | 20 RPM Insertion",
                                            torqueNcm = "30–45 Ncm",
                                            irrigation = "Continuous chilled 0.9% sterile saline",
                                            safetyDistances = listOf("2.0 mm IAN", "1.5 mm Adjacent Tooth", "3.0 mm Inter-Implant"),
                                            sequenceSteps = chapters.mapIndexed { idx, c -> "${idx + 1}. ${c.title}" }
                                        ),
                                        isCustom = true,
                                        orderIndex = existingLessons.firstOrNull { it.id == editingLessonId }?.orderIndex ?: nextOrderIndex,
                                        titleAr = title.trim(),
                                        summaryAr = summary.ifBlank { "وحدة سريرية مضافة للمستوى $selectedLevel." },
                                        clinicalPearlsAr = pearls.ifEmpty { listOf("التزم بقواعد Misch ثلاثية الأبعاد.") },
                                        redFlagWarningAr = redFlag.ifBlank { "تنبيه جراحي حرج: تحقق دائماً من مسافة أمان 2.0 mm عن الأعصاب." }
                                    )
                                    if (editingLessonId != null) {
                                        onUpdateLesson(newLesson)
                                    } else {
                                        onSaveLesson(newLesson)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("cms_save_lesson"),
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldSafe, contentColor = SlateDeep)
                            ) {
                                Icon(Icons.Rounded.CloudUpload, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = when {
                                        editingLessonId != null -> if (isArabic) "تحديث الدرس في Supabase (L$selectedLevel)" else "Update Lesson in Supabase (Level $selectedLevel)"
                                        isArabic -> "نشر الدرس وحفظه في Supabase (L$selectedLevel)"
                                        else -> "Publish & Insert Lesson (Level $selectedLevel)"
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                val sortedLessons = existingLessons.sortedWith(compareBy({ it.levelNumber }, { it.orderIndex }))
                if (sortedLessons.isNotEmpty()) {
                    item {
                        MedicalSolidCard {
                            Text(
                                text = if (isArabic) "الدروس المسجلة (${sortedLessons.size})" else "Curriculum Lessons (${sortedLessons.size})",
                                style = MaterialTheme.typography.titleSmall,
                                color = AmberWarn
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            sortedLessons.forEach { cl ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "L${cl.levelNumber}: ${cl.localizedTitle(isArabic)}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextPrimary,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = {
                                            cmsMode = AdminCmsMode.LESSON
                                            editingLessonId = cl.id
                                            selectedLevel = cl.levelNumber
                                            title = cl.title
                                            summary = cl.summary
                                            videoUrl = cl.videoUrl
                                            imageUrl = cl.customImageUrl
                                            redFlag = cl.redFlagWarning
                                            pearlsText = cl.clinicalPearls.joinToString("\n")
                                            chapters.clear()
                                            chapters.addAll(cl.chapters)
                                            hotspots.clear()
                                            hotspots.addAll(cl.hotspots)
                                            cl.quizQuestions.firstOrNull()?.let { q ->
                                                quizQuestion = q.question
                                                optA = q.options.getOrElse(0) { "" }
                                                optB = q.options.getOrElse(1) { "" }
                                                optC = q.options.getOrElse(2) { "" }
                                                optD = q.options.getOrElse(3) { "" }
                                                correctIdx = q.correctIndex
                                                quizExplanation = q.explanation
                                            }
                                        },
                                        modifier = Modifier.size(40.dp)
                                    ) {
                                        Icon(Icons.Rounded.Edit, contentDescription = "Edit lesson", tint = CyanPrimary, modifier = Modifier.size(18.dp))
                                    }
                                    OutlinedButton(
                                        onClick = { onDeleteCustomLesson(cl.id) },
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                        modifier = Modifier
                                            .defaultMinSize(minHeight = 36.dp)
                                            .testTag("cms_delete_lesson_${cl.id}"),
                                        border = BorderStroke(1.dp, CrimsonRedFlag),
                                        colors = ButtonDefaults.outlinedButtonColors(
                                            containerColor = CrimsonDarkBg,
                                            contentColor = CrimsonRedFlag
                                        )
                                    ) {
                                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Delete", tint = CrimsonRedFlag, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(if (isArabic) "حذف" else "Delete", style = MaterialTheme.typography.labelMedium)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (jsonPasteDialogOpen) {
        AlertDialog(
            onDismissRequest = { jsonPasteDialogOpen = false },
            containerColor = SlateMid,
            title = { Text(if (isArabic) "لصق بيانات الدروس (JSON)" else "Paste Lessons JSON", color = TextPrimary) },
            text = {
                OutlinedTextField(
                    value = pastedJson,
                    onValueChange = { pastedJson = it },
                    label = { Text("JSON Bundle") },
                    minLines = 5,
                    maxLines = 10,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onImportJson(pastedJson) { res ->
                            feedbackMsg = res.fold(
                                onSuccess = { if (isArabic) "تم استيراد $it درس." else "Imported $it lesson(s)." },
                                onFailure = { "Invalid JSON: ${it.message}" }
                            )
                        }
                        jsonPasteDialogOpen = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldSafe, contentColor = SlateDeep)
                ) {
                    Text(if (isArabic) "استيراد" else "Import", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { jsonPasteDialogOpen = false }) {
                    Text(if (isArabic) "إلغاء" else "Cancel", color = TextSecondary)
                }
            }
        )
    }
}

private fun parseMmSs(raw: String): Int {
    val parts = raw.trim().split(":")
    if (parts.size == 2) {
        val m = parts[0].toIntOrNull() ?: 0
        val s = parts[1].toIntOrNull() ?: 0
        return (m * 60) + s
    }
    return raw.toIntOrNull() ?: 45
}
