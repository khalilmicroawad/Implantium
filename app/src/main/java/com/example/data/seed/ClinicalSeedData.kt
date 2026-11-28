package com.example.data.seed

import com.example.data.model.*

object ClinicalSeedData {

    val roadmapLevels: List<RoadmapLevel> = listOf(
        RoadmapLevel(
            levelNumber = 1,
            titleEn = "Surgical Anatomy of Head & Jaws",
            titleAr = "التشريح الجراحي للرأس والفكين",
            subtitleEn = "Vital neurovascular pathways, sinus boundaries & safe corridors",
            subtitleAr = "المسارات العصبية والوعائية وحدود الجيب الفكي والمناطق الآمنة",
            keyTopicsEn = listOf("IAN Canal", "Mental Loop", "Maxillary Sinus", "Sublingual Arteries"),
            keyTopicsAr = listOf("العصب السنخي (IAN)", "الثقبة الذقنية (Mental)", "الجيب الفكي (Sinus)")
        ),
        RoadmapLevel(
            levelNumber = 2,
            titleEn = "Surgical Armamentarium & Drills",
            titleAr = "العدة الجراحية والمثاقب (Drills)",
            subtitleEn = "Sequential drills, physiodispenser calibration & torque control",
            subtitleAr = "تسلسل أقطار المثاقب ومعايرة جهاز الزرع (Physiodispenser) والعزم",
            keyTopicsEn = listOf("Pilot & Twist Drills", "Bone Tap", "Irrigation <47°C", "Torque Ratchet"),
            keyTopicsAr = listOf("مثقاب التوجيه (Pilot)", "أداة اللولبة (Bone Tap)", "التبريد <47°C")
        ),
        RoadmapLevel(
            levelNumber = 3,
            titleEn = "Diagnosis & CBCT Planning",
            titleAr = "التشخيص والتخطيط بالأشعة ثلاثية الأبعاد (CBCT)",
            subtitleEn = "Misch D1–D4 bone density, ridge mapping & golden safety margins",
            subtitleAr = "تصنيف كثافة العظم (D1–D4) وقياس العظم وهوامش الأمان الذهبية",
            keyTopicsEn = listOf("D1–D4 Density", "2mm IAN Margin", "1.5mm Tooth Rule", "3mm Inter-Implant"),
            keyTopicsAr = listOf("كثافة (D1–D4)", "هامش 2mm للعصب", "1.5mm عن الجذر")
        ),
        RoadmapLevel(
            levelNumber = 4,
            titleEn = "Basic Surgical Protocol",
            titleAr = "البروتوكول الجراحي الأساسي",
            subtitleEn = "Flap design, density-adapted drilling, primary stability & suturing",
            subtitleAr = "تصميم الشريحة (Flap) والحفر المتدرج والثبات الأولي (35 Ncm) والخياطة",
            keyTopicsEn = listOf("Full-Thickness Flap", "Sequential Osteotomy", "35 Ncm Stability", "PTFE Closure"),
            keyTopicsAr = listOf("الشريحة الكاملة (Flap)", "الثبات الأولي (35 Ncm)", "الخياطة (PTFE)")
        ),
        RoadmapLevel(
            levelNumber = 5,
            titleEn = "Advanced Procedures",
            titleAr = "الإجراءات الجراحية المتقدمة",
            subtitleEn = "Immediate placement, GBR grafting, ridge splitting & sinus lifts",
            subtitleAr = "الزرع الفوري (Immediate) وتجديد العظم الموجه (GBR) ورفع الجيب الفكي",
            keyTopicsEn = listOf("Immediate Socket", "Jumping Gap >2mm", "Sinus Lift", "GBR Membrane"),
            keyTopicsAr = listOf("الزرع الفوري", "فجوة القفز >2mm", "رفع الجيب (Sinus Lift)")
        ),
        RoadmapLevel(
            levelNumber = 6,
            titleEn = "Prosthetics & Follow-Up",
            titleAr = "التركيبات السنية والمتابعة الدورية",
            subtitleEn = "Uncovering, healing abutments, scanbodies, torque & maintenance",
            subtitleAr = "كشف الغرسة وطبعات الطابع المفتوح (Open Tray) والمجس الرقمي (Scanbody)",
            keyTopicsEn = listOf("Healing Abutment", "Open vs Closed Tray", "Scanbody", "Peri-Implant Care"),
            keyTopicsAr = listOf("دعامة الشفاء", "المجس الرقمي (Scanbody)", "عزم التثبيت (30–35 Ncm)")
        )
    )

    val instrumentFlashcards: List<InstrumentFlashcard> = listOf(
        InstrumentFlashcard(
            id = "inst_lance",
            nameEn = "Precision Lance Drill",
            nameAr = "مثقاب البداية الدقيق (Lance Drill)",
            categoryEn = "Initial Cortical Entry",
            categoryAr = "اختراق القشرة العظمية الأولي",
            diameterLabel = "1.5 mm Point",
            rpmRule = "800–1200 RPM",
            torqueRuleEn = "High Speed / Light Peck",
            torqueRuleAr = "سرعة عالية / نقر خفيف",
            irrigationRuleEn = "Continuous external sterile saline (0.9% NaCl)",
            irrigationRuleAr = "تبريد خارجي مستمر بمحلول ملحي معقم (0.9% NaCl)",
            clinicalUsageEn = "Perforates dense cortical crest (D1/D2) at the prosthetically driven entry point so the 2.0 mm pilot drill does not skive off sloped bone.",
            clinicalUsageAr = "يخترق الصفيحة القشرية الكثيفة (D1/D2) في نقطة الدخول التعويضية المحددة لمنع انزلاق المثقاب التوجيهي (2.0 mm Pilot) على الحواف المائلة.",
            colorBandHex = 0xFF38BDF8
        ),
        InstrumentFlashcard(
            id = "inst_pilot_20",
            nameEn = "Pilot Twist Drill",
            nameAr = "مثقاب التوجيه الأولي (Pilot Twist Drill)",
            categoryEn = "Axis & Depth Setter",
            categoryAr = "تحديد المحور والعمق النهائي",
            diameterLabel = "2.0 mm Ø",
            rpmRule = "800–1200 RPM",
            torqueRuleEn = "Pumping In-and-Out Motion",
            torqueRuleAr = "حركة ضخ متقطعة (Pumping Motion)",
            irrigationRuleEn = "Copious chilled saline; clear flutes every 3–4 mm",
            irrigationRuleAr = "محلول ملحي بارد غزير مع تنظيف الأخاديد كل 3–4 mm",
            clinicalUsageEn = "Establishes final osteotomy depth and 3D angulation. Insert a 2.0 mm paralleling pin and verify with a periapical radiograph before widening.",
            clinicalUsageAr = "يحدد العمق النهائي والمحور ثلاثي الأبعاد. يُدخل دبوس التوازي (2.0 mm Parallel Pin) وتؤخذ صورة أشعة ذروية (Periapical) للتحقق قبل التوسيع.",
            colorBandHex = 0xFF10B981
        ),
        InstrumentFlashcard(
            id = "inst_twist_28",
            nameEn = "Intermediate Twist Drill",
            nameAr = "المثقاب الحلزوني المتوسط (Twist Drill)",
            categoryEn = "Osteotomy Widening",
            categoryAr = "توسيع الحفرة العظمية",
            diameterLabel = "2.8 mm Ø",
            rpmRule = "600–800 RPM",
            torqueRuleEn = "35–45 Ncm Motor Limit",
            torqueRuleAr = "حد عزم المحرك 35–45 Ncm",
            irrigationRuleEn = "External + internal irrigation; keep bone < 47°C",
            irrigationRuleAr = "تبريد خارجي وداخلي مستمر لإبقاء حرارة العظم أقل من 47°C",
            clinicalUsageEn = "Widens osteotomy after axis check. In D4 soft bone, this may serve as the final drill before placing a 3.5–3.75 mm tapered implant to maximize stability.",
            clinicalUsageAr = "يوسع الحفرة بعد التأكد من المحور. في العظم الرخو (D4) قد يكون آخر مثقاب قبل غرسة مخروطية (3.5–3.75 mm) لتعزيز الثبات الأولي.",
            colorBandHex = 0xFFF59E0B
        ),
        InstrumentFlashcard(
            id = "inst_final_35",
            nameEn = "Final Shaping Drill",
            nameAr = "مثقاب التشكيل النهائي (Final Shaping Drill)",
            categoryEn = "Site Calibration",
            categoryAr = "معايرة القطر النهائي",
            diameterLabel = "3.5 mm Ø",
            rpmRule = "500–800 RPM",
            torqueRuleEn = "Light Axial Pressure",
            torqueRuleAr = "ضغط محوري خفيف",
            irrigationRuleEn = "Continuous chilled saline, pause every 2 sec",
            irrigationRuleAr = "تبريد مستمر بمحلول معقم بارد مع توقف كل ثانيتين",
            clinicalUsageEn = "Prepares site for a 4.0–4.2 mm regular-platform implant in D2/D3 bone. In D4 bone, stop short or omit to preserve lateral bone compression.",
            clinicalUsageAr = "يهيئ الموقع لغرسة قياسية (4.0–4.2 mm) في عظم (D2/D3). في عظم (D4) يُتجاوز أو يُختصر للحفاظ على انضغاط العظم الجانبي.",
            colorBandHex = 0xFF6366F1
        ),
        InstrumentFlashcard(
            id = "inst_bone_tap",
            nameEn = "Cortical Bone Tap",
            nameAr = "أداة اللولبة القشرية (Cortical Bone Tap)",
            categoryEn = "D1 Dense Bone Relief",
            categoryAr = "تخفيف الضغط في العظم الكثيف (D1)",
            diameterLabel = "3.8 / 4.2 mm Thread",
            rpmRule = "15–25 RPM",
            torqueRuleEn = "Max 35–45 Ncm",
            torqueRuleAr = "الحد الأقصى 35–45 Ncm",
            irrigationRuleEn = "Slow speed; reverse out at 15–25 RPM",
            irrigationRuleAr = "سرعة بطيئة جداً والخروج بالعكس (Reverse) على 15–25 RPM",
            clinicalUsageEn = "Pre-cuts internal threads exclusively in dense D1 cortical bone (anterior mandible) to prevent >50 Ncm insertion torque and crestal pressure necrosis.",
            clinicalUsageAr = "يقطع مسارات اللولبة حصراً في العظم القشري الكثيف (D1) لتفادي تجاوز عزم الإدخال 50 Ncm وحدوث تنخر ضغطي قشري (Pressure Necrosis).",
            colorBandHex = 0xFFEF4444
        ),
        InstrumentFlashcard(
            id = "inst_torque_wrench",
            nameEn = "Calibrated Torque Ratchet",
            nameAr = "مفتاح العزم المعاير (Torque Ratchet)",
            categoryEn = "Stability & Prosthetic Driver",
            categoryAr = "قياس الثبات وشد الدعامات",
            diameterLabel = "15–50 Ncm Scale",
            rpmRule = "Manual Controlled Turn",
            torqueRuleEn = "30–45 Ncm Implant | 30–35 Ncm Abutment",
            torqueRuleAr = "30–45 Ncm للغرسة | 30–35 Ncm للدعامة",
            irrigationRuleEn = "Dry field during prosthetic screw torquing",
            irrigationRuleAr = "حقل جاف تماماً أثناء شد برغي الدعامة التعويضية",
            clinicalUsageEn = "Measures surgical insertion torque (ITV) to decide immediate vs. delayed loading, and delivers calibrated preload to prosthetic abutment screws.",
            clinicalUsageAr = "يقيس عزم الإدخال الجراحي (ITV) لتحديد إمكانية التحميل الفوري، ويطبق الشد المعاير على براغي الدعامات التعويضية (Abutment Screws).",
            colorBandHex = 0xFF14B8A6
        )
    )

    val seedLessons: List<Lesson> = listOf(
        // LEVEL 1
        Lesson(
            id = "lesson_1_anatomy",
            levelNumber = 1,
            title = "Neurovascular & Sinus Danger Zones",
            titleAr = "المناطق التشريحية الخطرة (الأعصاب والأوعية والجيوب)",
            summary = "Master the 3D course of the Inferior Alveolar Nerve, mental nerve anterior loop, sublingual arteries, and maxillary sinus floor before osteotomy.",
            summaryAr = "إتقان التتبع ثلاثي الأبعاد لمسار العصب السنخي السفلي (IAN)، والالتفاف الأمامي للعصب الذقني (Anterior Loop)، والشرايين تحت اللسان، وقاع الجيب الفكي قبل البدء بالحفر.",
            estimatedMinutes = 8,
            diagramType = DiagramType.MANDIBULAR_ANATOMY,
            chapters = listOf(
                ChapterTimestamp("00:00", 0, "Cortical vs Trabecular Map", "Identifying buccal/lingual cortical plates and medullary space on sagittal view.", "تشريح القشرة والعظم الإسفنجي", "تحديد الصفائح القشرية الدهليزية واللسانية والمسافة النخاعية."),
                ChapterTimestamp("00:45", 45, "IAN Canal & Mental Loop", "Tracing the inferior alveolar canal and its 3–5 mm anterior loop near premolars.", "القناة السنخية والالتفاف الذقني", "تتبع قناة العصب السنخي السفلي (IAN) والالتفاف الأمامي (3–5 mm) قرب الضواحك."),
                ChapterTimestamp("01:30", 90, "Lingual Concavity & Arteries", "Avoiding submandibular fossa perforation and sublingual arterial hemorrhage.", "التقعر اللساني والشرايين", "تجنب ثقب الحفرة تحت الفك (Submandibular Fossa) ونزيف الشريان تحت اللسان."),
                ChapterTimestamp("02:15", 135, "Maxillary Sinus Boundaries", "Evaluating Schneiderian membrane thickness and sinus septa.", "حدود الجيب الفكي العلوي", "تقييم سماكة غشاء شنايدر (Schneiderian Membrane) والحواجز العظمية.")
            ),
            hotspots = listOf(
                HotspotPin(
                    id = "hs_ian",
                    xPercent = 0.62f,
                    yPercent = 0.66f,
                    label = "Inferior Alveolar Canal (IAN)",
                    labelAr = "القناة السنخية السفلية (IAN)",
                    clinicalNote = "Runs inside the posterior mandible carrying sensory fibers to lower lip and chin. Maintain strict 2.0 mm vertical clearance from implant apex to canal roof.",
                    clinicalNoteAr = "تمر داخل الفك السفلي الخلفي وتغذي الشفة السفلى والذقن حسياً. يجب الحفاظ على مسافة أمان عمودية صارمة لا تقل عن 2.0 mm بين ذروة الغرسة وسقف القناة.",
                    safetyMetric = "Min 2.0 mm Clearance",
                    safetyMetricAr = "أمان ≥ 2.0 mm",
                    isCriticalZone = true
                ),
                HotspotPin(
                    id = "hs_mental",
                    xPercent = 0.36f,
                    yPercent = 0.63f,
                    label = "Mental Foramen & Anterior Loop",
                    labelAr = "الثقبة الذقنية والالتفاف الأمامي (Mental Loop)",
                    clinicalNote = "Usually lies between 1st and 2nd mandibular premolar apices. The mental nerve loops 3–5 mm mesially before exiting—verify on CBCT.",
                    clinicalNoteAr = "تقع غالباً بين ذروتي الضاحك الأول والثاني السفليين. يلتف العصب الذقني أنسياً بمقدار 3–5 mm قبل خروجه، لذا يجب التحقق عبر (CBCT).",
                    safetyMetric = "5.0 mm Mesial Margin",
                    safetyMetricAr = "هامش أنسي 5.0 mm",
                    isCriticalZone = true
                ),
                HotspotPin(
                    id = "hs_sublingual",
                    xPercent = 0.24f,
                    yPercent = 0.74f,
                    label = "Sublingual Artery & Lingual Plate",
                    labelAr = "الشريان تحت اللسان والصفيحة اللسانية",
                    clinicalNote = "Perforating the lingual cortex in the anterior mandible can lacerate sublingual branches, causing life-threatening floor-of-mouth hematoma.",
                    clinicalNoteAr = "اختراق القشرة اللسانية في الفك السفلي الأمامي قد يمزق فروع الشريان تحت اللسان، مما يسبب ورماً دموياً مهدداً لمجرى التنفس (Floor-of-Mouth Hematoma).",
                    safetyMetric = "Keep 1.5 mm Lingual Bone",
                    safetyMetricAr = "حفظ 1.5 mm عظم لساني",
                    isCriticalZone = true
                ),
                HotspotPin(
                    id = "hs_crest",
                    xPercent = 0.54f,
                    yPercent = 0.36f,
                    label = "Alveolar Crest Corridor",
                    labelAr = "ممر الحافة السنخية (Alveolar Crest)",
                    clinicalNote = "Ideal crestal width >= 6.0 mm for a 4.0 mm implant to preserve at least 1.0 mm buccal and lingual cortical bone.",
                    clinicalNoteAr = "العرض المثالي للحافة ≥ 6.0 mm لغرسة بقطر 4.0 mm لضمان بقاء صفيحة عظمية ≥ 1.0 mm من الجهتين الدهليزية واللسانية.",
                    safetyMetric = ">= 6.0 mm Ridge Width",
                    safetyMetricAr = "عرض الحافة ≥ 6.0 mm",
                    isCriticalZone = false
                )
            ),
            beforeAfter = BeforeAfterSpec(
                beforeLabel = "Unmapped Edentulous Site",
                beforeLabelAr = "منطقة درد غير مخططة",
                afterLabel = "CBCT-Guided Safe Corridor",
                afterLabelAr = "ممر آمن مخطط بـ CBCT",
                clinicalCaption = "Visualizing the 2.0 mm IAN buffer and lingual undercut prevents catastrophic neurovascular injury.",
                clinicalCaptionAr = "تحديد هامش 2.0 mm فوق القناة السنخية والتقعر اللساني يمنع الإصابات العصبية والوعائية الخطيرة.",
                caseVariant = "MANDIBULAR_POSTERIOR"
            ),
            instrumentCardIds = listOf("inst_lance", "inst_pilot_20"),
            clinicalPearls = listOf(
                "Always measure from the most coronal aspect of the IAN canal roof—not the center of the canal.",
                "Account for the 1.0–1.5 mm drill tip 'Y-dimension' beyond the laser depth mark.",
                "Palpate the submandibular fossa digitally prior to reflecting the lingual mucoperiosteal flap."
            ),
            clinicalPearlsAr = listOf(
                "قِس دائماً من أعلى نقطة في سقف القناة السنخية (IAN Roof) وليس من منتصف القناة.",
                "احتسب الطول الإضافي لرأس المثقاب المخروطي (Y-Dimension: 0.5–1.5 mm) أسفل علامة الليزر.",
                "جس الحفرة تحت الفك (Submandibular Fossa) سريرياً قبل رفع الشريحة اللسانية."
            ),
            redFlagWarning = "CRITICAL RED FLAG: Never rely solely on a 2D panoramic X-ray for posterior mandible vertical measurement (up to 25% magnification distortion). Perforating the lingual cortex near #32–#42 risks fatal floor-of-mouth hematoma.",
            redFlagWarningAr = "تنبيه جراحي حرج (RED FLAG): لا تعتمد مطلقاً على الأشعة البانورامية ثنائية الأبعاد وحدها لقياس الارتفاع في الفك السفلي الخلفي (نسبة التكبير قد تصل إلى 25%). ثقب القشرة اللسانية في المنطقة الأمامية قد يسبب نزيفاً قاتلاً في قاع الفم.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q1_l1",
                    question = "What is the minimum vertical safety margin between an implant apex and the roof of the Inferior Alveolar Canal (Misch)?",
                    questionAr = "ما هو الحد الأدنى لهامش الأمان العمودي بين ذروة الغرسة وسقف قناة العصب السنخي السفلي (IAN) حسب تصنيف Misch؟",
                    options = listOf("0.5 mm", "1.0 mm", "2.0 mm", "4.0 mm"),
                    optionsAr = listOf("0.5 mm", "1.0 mm", "2.0 mm", "4.0 mm"),
                    correctIndex = 2,
                    explanation = "A strict 2.0 mm safety margin protects the IAN neurovascular bundle from drill-tip over-extension (Y-dimension) and post-op edema compression.",
                    explanationAr = "هامش الأمان الصارم (2.0 mm) يحمي الحزمة العصبية الوعائية (IAN) من امتداد رأس المثقاب الإضافي (Y-Dimension) ومن الضغط الناتج عن الوذمة بعد الجراحة."
                ),
                QuizQuestion(
                    id = "q2_l1",
                    question = "Which complication can occur if a drill perforates the lingual cortical plate in the anterior mandible?",
                    questionAr = "ما المضاعفة الأخطر عند اختراق الصفيحة القشرية اللسانية في الفك السفلي الأمامي؟",
                    options = listOf("Maxillary sinusitis", "Sublingual arterial hematoma & airway obstruction", "Oroantral fistula", "Nasopalatine cyst"),
                    optionsAr = listOf("التهاب الجيب الفكي", "ورم دموي شرياني تحت اللسان وانسداد مجرى الهواء", "ناسور فموي جيبي", "كيس أنفي حنكي"),
                    correctIndex = 1,
                    explanation = "The sublingual and submental arteries course close to the lingual cortex; perforation can cause rapid floor-of-mouth swelling.",
                    explanationAr = "تسير فروع الشريان تحت اللسان وتحت الذقن ملاصقة للقشرة اللسانية؛ واختراقها يسبب تورماً سريعاً قد يسد مجرى التنفس."
                )
            ),
            pocketProtocol = PocketProtocol(
                title = "Anatomical Clearance Protocol",
                titleAr = "بروتوكول هوامش الأمان التشريحية",
                rpm = "N/A (Diagnostic & Mapping Phase)",
                rpmAr = "مرحلة التخطيط والتصوير (CBCT)",
                torqueNcm = "N/A",
                torqueNcmAr = "غير مطبق",
                irrigation = "Verify CBCT slice thickness <= 0.2 mm",
                irrigationAr = "دقة شرائح الأشعة المقطعية ≤ 0.2 mm",
                safetyDistances = listOf(
                    "IAN Canal Roof: >= 2.0 mm vertical",
                    "Mental Foramen: >= 5.0 mm mesial",
                    "Adjacent Tooth Root: >= 1.5 mm",
                    "Inter-Implant Distance: >= 3.0 mm",
                    "Buccal/Lingual Plate: >= 1.0–1.5 mm"
                ),
                safetyDistancesAr = listOf(
                    "سقف القناة السنخية (IAN): ≥ 2.0 mm عمودياً",
                    "الثقبة الذقنية (Mental Foramen): ≥ 5.0 mm أنسياً",
                    "جذر السن المجاور: ≥ 1.5 mm أفقياً",
                    "المسافة بين غرستين: ≥ 3.0 mm",
                    "الصفيحة الدهليزية/اللسانية المتبقية: ≥ 1.0–1.5 mm"
                ),
                sequenceSteps = listOf(
                    "1. Trace IAN canal bilaterally to mental foramen",
                    "2. Check for anterior mental loop on axial/cross-section",
                    "3. Inspect lingual undercut depth (submandibular fossa)",
                    "4. Measure crestal width at 2 mm below crest"
                ),
                sequenceStepsAr = listOf(
                    "1. تتبع قناة (IAN) من الجانبين حتى الثقبة الذقنية",
                    "2. فحص وجود الالتفاف الأمامي (Anterior Loop) على المقاطع المحورية",
                    "3. تقييم التقعر اللساني في الحفرة تحت الفك",
                    "4. قياس عرض العظم على عمق 2 mm أسفل القمة السنخية"
                )
            )
        ),

        // LEVEL 2
        Lesson(
            id = "lesson_2_armamentarium",
            levelNumber = 2,
            title = "Surgical Drills, RPM & Thermal Control",
            titleAr = "المثاقب الجراحية، سرعة الدوران (RPM) والتحكم الحراري",
            summary = "Understand sequential osteotomy drill geometry, physiodispenser RPM/torque limits, and chilled saline irrigation to keep bone below 47°C.",
            summaryAr = "فهم التسلسل الهندسي لمثاقب الحفر، وضبط حدود السرعة (RPM) والعزم (Ncm) في جهاز الزرع، والتبريد بالمحلول الملحي لإبقاء حرارة العظم دون 47°C.",
            estimatedMinutes = 9,
            diagramType = DiagramType.DRILL_SEQUENCE,
            chapters = listOf(
                ChapterTimestamp("00:00", 0, "Lance & 2.0 mm Pilot", "Scoring cortical bone at 1000 RPM and verifying angulation with a parallel pin.", "مثقاب البداية والتوجيه (2.0 mm)", "ثقب القشرة بسرعة 1000 RPM والتحقق من التوازي عبر (Parallel Pin)."),
                ChapterTimestamp("00:45", 45, "Sequential Twist Widening", "Stepping up 2.0 -> 2.8 -> 3.5 mm at progressively lower RPM (600–800).", "التوسيع التدريجي للمثاقب", "التدرج 2.0 ← 2.8 ← 3.5 mm مع خفض السرعة تدريجياً (600–800 RPM)."),
                ChapterTimestamp("01:30", 90, "Thermal Necrosis Threshold", "Why exceeding 47°C for 1 minute destroys osteocytes and causes early failure.", "عتبة التنخر الحراري (47°C)", "لماذا يؤدي تجاوز 47°C لمدة دقيقة إلى موت الخلايا العظمية وفشل الاندماج."),
                ChapterTimestamp("02:15", 135, "Bone Tap & Torque Driver", "Low-speed 20 RPM tapping in D1 bone and calibrating 35 Ncm insertion torque.", "أداة اللولبة ومفتاح العزم", "اللولبة البطيئة (20 RPM) في عظم D1 ومعايرة عزم الإدخال (35 Ncm).")
            ),
            hotspots = listOf(
                HotspotPin(
                    id = "hs_drill_tip",
                    xPercent = 0.30f,
                    yPercent = 0.50f,
                    label = "Drill Y-Dimension Tip",
                    labelAr = "رأس المثقاب الإضافي (Y-Dimension)",
                    clinicalNote = "Standard twist drills have a 0.5–1.0 mm conical tip beyond the laser depth mark. Always factor this extra tip length above the IAN canal.",
                    clinicalNoteAr = "تمتلك المثاقب الحلزونية رأساً مخروطياً يمتد 0.5–1.0 mm بعد خط القياس الليزري. يجب دائماً احتساب هذه الزيادة فوق قناة (IAN).",
                    safetyMetric = "+0.5 to 1.0 mm Tip",
                    safetyMetricAr = "+0.5–1.0 mm إضافي",
                    isCriticalZone = true
                ),
                HotspotPin(
                    id = "hs_irrigation",
                    xPercent = 0.58f,
                    yPercent = 0.38f,
                    label = "External & Internal Irrigation Port",
                    labelAr = "منفذ التبريد الخارجي والداخلي",
                    clinicalNote = "Maintain >= 40 mL/min chilled sterile saline and use an intermittent pumping stroke (2 sec in, 1 sec out) so coolant reaches the apex.",
                    clinicalNoteAr = "حافظ على تدفق محلول ملحي بارد ≥ 40 mL/min مع حركة ضخ متقطعة (ثانيتان دخول، ثانية خروج) لوصول التبريد إلى قاع الحفرة.",
                    safetyMetric = "Keep Bone < 47°C",
                    safetyMetricAr = "الحرارة < 47°C",
                    isCriticalZone = false
                ),
                HotspotPin(
                    id = "hs_wrench",
                    xPercent = 0.78f,
                    yPercent = 0.62f,
                    label = "Torque Ratchet Head",
                    labelAr = "رأس مفتاح العزم (Torque Ratchet)",
                    clinicalNote = "Calibrate torque limit to 35–45 Ncm during fixture seating. Excess torque (>50 Ncm) crushes cortical microvasculature.",
                    clinicalNoteAr = "اضبط حد العزم بين 35–45 Ncm عند تثبيت الغرسة. تجاوز 50 Ncm يسحق الأوعية الدقيقة في العظم القشري.",
                    safetyMetric = "Target 35–45 Ncm",
                    safetyMetricAr = "المستهدف 35–45 Ncm",
                    isCriticalZone = false
                )
            ),
            beforeAfter = BeforeAfterSpec(
                beforeLabel = "Overheated / Uncooled Drill",
                beforeLabelAr = "حفر مرتفع الحرارة دون تبريد",
                afterLabel = "Pumping + Chilled Irrigation",
                afterLabelAr = "حركة ضخ + تبريد مستمر",
                clinicalCaption = "Intermittent pumping with sharp drills (<50 uses) keeps cortical bone viable for rapid osseointegration.",
                clinicalCaptionAr = "الحركة المتقطعة مع مثاقب حادة (أقل من 50 استخداماً) تحافظ على حيوية العظم للاندماج العظمي (Osseointegration).",
                caseVariant = "DRILL_THERMAL"
            ),
            instrumentCardIds = listOf("inst_lance", "inst_pilot_20", "inst_twist_28", "inst_final_35", "inst_bone_tap", "inst_torque_wrench"),
            clinicalPearls = listOf(
                "As drill diameter increases, REDUCE RPM (e.g., 1000 RPM for 2.0 mm -> 600 RPM for 3.5 mm) to limit peripheral velocity and friction.",
                "Retire drills after 30–50 osteotomies (sooner in D1 bone); dull flutes exponentially increase heat.",
                "Only use sterile 0.9% physiological saline—never tap water."
            ),
            clinicalPearlsAr = listOf(
                "كلما زاد قطر المثقاب، خفّض السرعة (مثلاً 1000 RPM لقطر 2.0 mm ← 600 RPM لقطر 3.5 mm) لتقليل الاحتكاك المحيطي.",
                "استبدل المثاقب بعد 30–50 عملية حفر (أو أقل في عظم D1) لأن الشفرات الكليلة تضاعف الحرارة.",
                "استخدم محلولاً ملحياً معقماً (0.9% NaCl) حصراً ولا تستخدم ماء الصنبور أبداً."
            ),
            redFlagWarning = "CRITICAL RED FLAG: Heating bone above 47°C for just 60 seconds (Eriksson & Albrektsson) causes irreversible osteocyte necrosis and fibrous encapsulation instead of osseointegration.",
            redFlagWarningAr = "تنبيه جراحي حرج (RED FLAG): ارتفاع حرارة العظم فوق 47°C لمدة 60 ثانية فقط (Eriksson & Albrektsson) يسبب تنخراً غير عكوس للخلايا العظمية وتغليفاً ليفياً بدلاً من الاندماج العظمي.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q1_l2",
                    question = "What is the critical bone temperature threshold above which irreversible thermal osteonecrosis occurs within 1 minute?",
                    questionAr = "ما هي عتبة الحرارة الحرجة للعظم التي يحدث فوقها تنخر عظمي حراري غير عكوس خلال دقيقة واحدة؟",
                    options = listOf("39°C", "42°C", "47°C", "55°C"),
                    optionsAr = listOf("39°C", "42°C", "47°C", "55°C"),
                    correctIndex = 2,
                    explanation = "Eriksson and Albrektsson demonstrated that 47°C for 1 minute impairs osteogenesis and causes crestal bone resorption.",
                    explanationAr = "أثبت كل من Eriksson و Albrektsson أن بلوغ 47°C لمدة دقيقة يوقف التكون العظمي ويؤدي لامتصاص العظم حول الغرسة."
                ),
                QuizQuestion(
                    id = "q2_l2",
                    question = "At what speed should a cortical bone tap or implant insertion motor be operated?",
                    questionAr = "ما هي السرعة الصحيحة لتشغيل أداة اللولبة القشرية (Bone Tap) أو إدخال الغرسة آلياً؟",
                    options = listOf("800–1200 RPM", "400–600 RPM", "15–25 RPM", "2000 RPM"),
                    optionsAr = listOf("800–1200 RPM", "400–600 RPM", "15–25 RPM", "2000 RPM"),
                    correctIndex = 2,
                    explanation = "Bone tapping and fixture insertion are performed at ultra-low speed (15–25 RPM) with controlled torque.",
                    explanationAr = "تتم اللولبة وإدخال الغرسة بسرعة منخفضة جداً (15–25 RPM) مع ضبط العزم لتجنب الحرارة وتلف السنون العظمية."
                )
            ),
            pocketProtocol = PocketProtocol(
                title = "Sequential Drilling & Cooling",
                titleAr = "بروتوكول الحفر المتسلسل والتبريد",
                rpm = "Pilot: 800–1200 | Shaping: 500–800 | Tap/Insert: 15–25",
                rpmAr = "التوجيه: 800–1200 | التشكيل: 500–800 | الإدخال: 15–25 RPM",
                torqueNcm = "Surgical Insertion: 30–45 Ncm",
                torqueNcmAr = "عزم الإدخال الجراحي: 30–45 Ncm",
                irrigation = "Chilled sterile 0.9% NaCl, pumping stroke every 2–3 sec",
                irrigationAr = "محلول ملحي معقم بارد (0.9% NaCl) بحركة ضخ كل 2–3 ثوانٍ",
                safetyDistances = listOf(
                    "Max Bone Temp: < 47°C (< 1 min)",
                    "Drill Tip Y-Dimension: +0.5–1.0 mm",
                    "Drill Retirement: Max 30–50 uses"
                ),
                safetyDistancesAr = listOf(
                    "حرارة العظم القصوى: < 47°C",
                    "زيادة رأس المثقاب (Y-Dimension): +0.5–1.0 mm",
                    "عمر المثقاب الأقصى: 30–50 استخداماً"
                ),
                sequenceSteps = listOf(
                    "1. Lance 1.5 mm cortical notch (1000 RPM)",
                    "2. Pilot 2.0 mm to working length + paralleling pin X-ray",
                    "3. Intermediate 2.8 mm (700 RPM) with copious saline",
                    "4. Final shaping 3.5 mm (600 RPM) adapted to D1–D4",
                    "5. Optional D1 Bone Tap (20 RPM) -> Seat implant (20 RPM)"
                ),
                sequenceStepsAr = listOf(
                    "1. اختراق القشرة بمثقاب 1.5 mm (1000 RPM)",
                    "2. مثقاب التوجيه 2.0 mm للطول الكامل + صورة أشعة بدبوس التوازي",
                    "3. المثقاب المتوسط 2.8 mm (700 RPM) مع تبريد غزير",
                    "4. التشكيل النهائي 3.5 mm (600 RPM) وفق كثافة D1–D4",
                    "5. لولبة اختيارية لعظم D1 (20 RPM) ثم إدخال الغرسة (20 RPM)"
                )
            )
        ),

        // LEVEL 3
        Lesson(
            id = "lesson_3_cbct",
            levelNumber = 3,
            title = "CBCT Planning & Misch D1–D4 Density",
            titleAr = "تخطيط الأشعة المقطعية (CBCT) وكثافة العظم (Misch D1–D4)",
            summary = "Classify bone density (D1–D4), measure ridge dimensions on CBCT, and apply Misch's 3D spacing rules (2.0 mm IAN, 1.5 mm tooth, 3.0 mm inter-implant).",
            summaryAr = "تصنيف كثافة العظم (Misch D1–D4) بوحدات هاونسفيلد (HU)، وقياس أبعاد السنخ على (CBCT)، وتطبيق قواعد الأمان ثلاثية الأبعاد (2.0 mm للعصب، 1.5 mm للسن، 3.0 mm بين الغرسات).",
            estimatedMinutes = 10,
            diagramType = DiagramType.CBCT_PLANNING,
            chapters = listOf(
                ChapterTimestamp("00:00", 0, "Misch D1–D4 Classification", "Comparing Oak (D1), Pine (D2), Balsa (D3), and Styrofoam (D4) tactile resistance.", "تصنيف Misch D1–D4", "مقارنة المقاومة اللمسية: البلوط (D1)، الصنوبر (D2)، البلسا (D3)، الفلين (D4)."),
                ChapterTimestamp("00:50", 50, "Mesiodistal Golden Rules", "Maintaining 1.5 mm from natural roots and 3.0 mm between adjacent implants.", "القواعد الأفقية الذهبية", "الحفاظ على 1.5 mm عن الجذور المجاورة و 3.0 mm بين الغرسات."),
                ChapterTimestamp("01:40", 100, "Buccolingual Bone Envelope", "Securing >= 1.5 mm facial bone thickness to prevent mid-facial recession.", "السماكة الدهليزية اللسانية", "تأمين ≥ 1.5 mm من الصفيحة الدهليزية لمنع الانحسار اللثوي."),
                ChapterTimestamp("02:25", 145, "Prosthetic Emergence Depth", "Positioning platform 3–4 mm apical to the future cementoenamel junction.", "عمق البزوغ التعويضي", "وضع منصة الغرسة على عمق 3–4 mm ذروياً عن الملتقى المينائي الملاطي (CEJ).")
            ),
            hotspots = listOf(
                HotspotPin(
                    id = "hs_tooth_margin",
                    xPercent = 0.25f,
                    yPercent = 0.42f,
                    label = "1.5 mm Adjacent Tooth Rule",
                    labelAr = "قاعدة 1.5 mm عن السن المجاور",
                    clinicalNote = "Keep >= 1.5 mm horizontally between the implant shoulder and the PDL of adjacent teeth to preserve interproximal bone crest and papilla.",
                    clinicalNoteAr = "حافظ على مسافة أفقية ≥ 1.5 mm بين كتف الغرسة والرباط حول السني (PDL) للأسنان المجاورة للحفاظ على العظم البيني والحليمة اللثوية.",
                    safetyMetric = ">= 1.5 mm to Root",
                    safetyMetricAr = "≥ 1.5 mm عن الجذر",
                    isCriticalZone = false
                ),
                HotspotPin(
                    id = "hs_inter_implant",
                    xPercent = 0.50f,
                    yPercent = 0.42f,
                    label = "3.0 mm Inter-Implant Rule",
                    labelAr = "قاعدة 3.0 mm بين الغرسات (Tarnow)",
                    clinicalNote = "Because saucerization creates ~1.5 mm lateral bone loss around each platform, adjacent implants require >= 3.0 mm separation to retain a papillary peak.",
                    clinicalNoteAr = "نظراً للامتصاص الجانبي (~1.5 mm) حول كل منصة، تتطلب الغرستان المتجاورتان مسافة ≥ 3.0 mm لتجنب تلاشي العظم البيني والحليمة.",
                    safetyMetric = ">= 3.0 mm Between",
                    safetyMetricAr = "≥ 3.0 mm بين الغرسات",
                    isCriticalZone = false
                ),
                HotspotPin(
                    id = "hs_buccal_plate",
                    xPercent = 0.72f,
                    yPercent = 0.48f,
                    label = "Buccal Cortical Envelope",
                    labelAr = "الصفيحة القشرية الدهليزية (Buccal Plate)",
                    clinicalNote = "Maintain >= 1.5 mm facial bone wall. If < 1.0 mm remains after osteotomy, simultaneous GBR augmentation is mandatory.",
                    clinicalNoteAr = "حافظ على جدار عظمي دهليزي ≥ 1.5 mm. إذا تبقى أقل من 1.0 mm بعد الحفر فيجب إجراء تطعيم عظمي (GBR) فوري.",
                    safetyMetric = ">= 1.5 mm Buccal",
                    safetyMetricAr = "≥ 1.5 mm دهليزياً",
                    isCriticalZone = true
                )
            ),
            beforeAfter = BeforeAfterSpec(
                beforeLabel = "Resorbed Knife-Edge Ridge",
                beforeLabelAr = "حافة سنخية ممتصة رقيقة",
                afterLabel = "3D Prosthetically Driven Plan",
                afterLabelAr = "تخطيط ثلاثي الأبعاد موجّه تعويضياً",
                clinicalCaption = "CBCT cross-section matches implant diameter (4.1 mm) to a >= 6.5 mm ridge while respecting the 2 mm IAN zone.",
                clinicalCaptionAr = "مقطع (CBCT) يطابق قطر الغرسة (4.1 mm) مع عرض سنخ ≥ 6.5 mm مع احترام هامش 2.0 mm فوق العصب.",
                caseVariant = "CBCT_PLANNING"
            ),
            instrumentCardIds = listOf("inst_pilot_20", "inst_final_35", "inst_torque_wrench"),
            clinicalPearls = listOf(
                "D1 bone (>1250 HU): Highest initial stability but lowest vascularity—avoid over-compression and always tap.",
                "D4 bone (150–350 HU): Poor initial stability—under-drill by 0.5 mm and extend healing to 5–6 months.",
                "Minimum mesiodistal space for a single 4.0 mm implant = 1.5 + 4.0 + 1.5 = 7.0 mm."
            ),
            clinicalPearlsAr = listOf(
                "عظم D1 (>1250 HU): أعلى ثبات أولي لكن أقل تروية دموية — تجنب الضغط الزائد واستخدم (Bone Tap) دائماً.",
                "عظم D4 (150–350 HU): ثبات أولي ضعيف — اختصر قطر المثقاب الأخير بمقدار 0.5 mm ومدد فترة الشفاء إلى 5–6 أشهر.",
                "أقل مسافة أنسية وحشية لغرسة واحدة بقطر 4.0 mm هي: 1.5 + 4.0 + 1.5 = 7.0 mm."
            ),
            redFlagWarning = "CRITICAL RED FLAG: Violating the 1.5 mm tooth margin causes horizontal crestal bone loss and root devitalization. Placing implants < 3.0 mm apart fuses lateral saucerization defects and flattens the papilla.",
            redFlagWarningAr = "تنبيه جراحي حرج (RED FLAG): اختراق هامش 1.5 mm عن السن المجاور يسبب فقدان العظم القمّي وأذية الرباط السني. كما أن وضع غرستين بمسافة أقل من 3.0 mm يدمج الامتصاص العظمي ويدمر الحليمة اللثوية.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q1_l3",
                    question = "What is the minimum mesiodistal edentulous space required to place a single 4.0 mm diameter implant between two natural teeth?",
                    questionAr = "ما هي أقل مسافة أنسية وحشية (Mesiodistal) مطلوبة لوضع غرسة واحدة بقطر 4.0 mm بين سنين طبيعيين؟",
                    options = listOf("5.0 mm", "6.0 mm", "7.0 mm", "8.5 mm"),
                    optionsAr = listOf("5.0 mm", "6.0 mm", "7.0 mm", "8.5 mm"),
                    correctIndex = 2,
                    explanation = "1.5 mm (mesial tooth margin) + 4.0 mm (implant diameter) + 1.5 mm (distal tooth margin) = 7.0 mm minimum.",
                    explanationAr = "1.5 mm (هامش السن الأنسي) + 4.0 mm (قطر الغرسة) + 1.5 mm (هامش السن الوحشي) = 7.0 mm كحد أدنى."
                ),
                QuizQuestion(
                    id = "q2_l3",
                    question = "How does Misch's protocol adapt osteotomy preparation in D4 (150–350 HU) posterior maxillary bone?",
                    questionAr = "كيف يتكيف بروتوكول Misch أثناء تحضير العظم الرخو (D4: 150–350 HU) في الفك العلوي الخلفي؟",
                    options = listOf("Use a cortical bone tap to full depth", "Under-prepare diameter / skip final drill & avoid tapping", "Drill at 2000 RPM without irrigation", "Load immediately at 15 Ncm"),
                    optionsAr = listOf("استخدام Bone Tap للعمق الكامل", "تقليص قطر التحضير النهائي (Under-drilling) وتجنب اللولبة", "الحفر بسرعة 2000 RPM دون تبريد", "التحميل الفوري بعزم 15 Ncm"),
                    correctIndex = 1,
                    explanation = "In soft D4 bone, under-sizing the final osteotomy condenses trabeculae laterally to achieve adequate primary stability.",
                    explanationAr = "في العظم الإسفنجي الرخو (D4)، يؤدي تقليص القطر النهائي إلى ضغط الترابيق جانبياً لتحقيق ثبات أولي كافٍ."
                )
            ),
            pocketProtocol = PocketProtocol(
                title = "Misch 3D Planning & Density Matrix",
                titleAr = "مصفوفة Misch للتخطيط ثلاثي الأبعاد والكثافة",
                rpm = "D1: 500–800 + Tap (20) | D4: 400–600 (No Tap)",
                rpmAr = "D1: 500–800 + Tap (20) | D4: 400–600 (دون Tap)",
                torqueNcm = "Target Insertion: 30–45 Ncm",
                torqueNcmAr = "العزم المستهدف: 30–45 Ncm",
                irrigation = "Verify CBCT 1:1 calibrated grid",
                irrigationAr = "التأكد من معايرة شبكة القياس 1:1 على CBCT",
                safetyDistances = listOf(
                    "Adjacent Tooth Root: >= 1.5 mm",
                    "Inter-Implant Spacing: >= 3.0 mm",
                    "IAN Canal Roof: >= 2.0 mm",
                    "Sinus / Nasal Floor: >= 1.0 mm",
                    "Buccal Bone Plate: >= 1.5 mm ideal"
                ),
                safetyDistancesAr = listOf(
                    "جذر السن المجاور: ≥ 1.5 mm",
                    "المسافة بين غرستين: ≥ 3.0 mm",
                    "سقف القناة السنخية (IAN): ≥ 2.0 mm",
                    "قاع الجيب الفكي / الأنف: ≥ 1.0 mm",
                    "الصفيحة الدهليزية: ≥ 1.5 mm مثالياً"
                ),
                sequenceSteps = listOf(
                    "D1 (>1250 HU): Full sequence + Bone Tap + copious cooling",
                    "D2 (850–1250 HU): Standard full drill sequence",
                    "D3 (350–850 HU): Standard or slight crestal countersink skip",
                    "D4 (150–350 HU): Under-drill by 1 step, no tap, extend healing 5–6 mo"
                ),
                sequenceStepsAr = listOf(
                    "D1 (>1250 HU): تسلسل كامل + أداة لولبة (Bone Tap) + تبريد غزير",
                    "D2 (850–1250 HU): تسلسل مثاقب قياسي كامل",
                    "D3 (350–850 HU): تسلسل قياسي مع تجنب توسيع القمة (Countersink)",
                    "D4 (150–350 HU): تقليص المثقاب الأخير خطوة واحدة، دون Tap، شفاء 5–6 أشهر"
                )
            )
        ),

        // LEVEL 4
        Lesson(
            id = "lesson_4_protocol",
            levelNumber = 4,
            title = "Basic Surgical Protocol & Primary Stability",
            titleAr = "البروتوكول الجراحي الأساسي والثبات الأولي (Primary Stability)",
            summary = "Execute mid-crestal flap elevation, guided osteotomy sequencing, fixture seating at 20 RPM, primary stability verification, and tension-free suturing.",
            summaryAr = "تنفيذ الشريحة المخاطية السمحاقية الكاملة، وتسلسل الحفر الموجّه، وإدخال الغرسة بسرعة 20 RPM، والتحقق من الثبات الأولي (30–45 Ncm)، والخياطة دون شد.",
            estimatedMinutes = 9,
            diagramType = DiagramType.BASIC_SURGERY,
            chapters = listOf(
                ChapterTimestamp("00:00", 0, "Mid-Crestal Flap Design", "Full-thickness mucoperiosteal elevation preserving keratinized mucosa.", "تصميم الشريحة الجراحية (Flap)", "شق منتصف القمة السنخية ورفع شريحة كاملة مع الحفاظ على اللثة المقرنة."),
                ChapterTimestamp("00:45", 45, "Osteotomy & Parallel Pin", "2.0 mm pilot -> radiographic pin check -> sequential shaping.", "الحفر ودبوس التوازي", "مثقاب 2.0 mm ثم صورة الأشعة بدبوس التوازي ثم التوسيع المتدرج."),
                ChapterTimestamp("01:30", 90, "Fixture Seating & Torque", "Inserting at 20 RPM until platform sits flush/subcrestal at 35 Ncm.", "تثبيت الغرسة وفحص العزم", "إدخال الغرسة بسرعة 20 RPM حتى مستوى العظم وبعزم 35 Ncm."),
                ChapterTimestamp("02:15", 135, "Cover Screw & Suturing", "Tension-free interrupted 4-0 PTFE/monofilament closure.", "برغي التغطية والخياطة", "إغلاق خالٍ من الشد بخيوط أحادية الشعيرات (4-0 PTFE).")
            ),
            hotspots = listOf(
                HotspotPin(
                    id = "hs_flap",
                    xPercent = 0.28f,
                    yPercent = 0.35f,
                    label = "Keratinized Tissue Split",
                    labelAr = "توزيع اللثة المقرنة (Keratinized Tissue)",
                    clinicalNote = "Bisect keratinized gingiva with a mid-crestal incision so >= 2.0 mm of attached keratinized mucosa remains on the buccal aspect.",
                    clinicalNoteAr = "شطر اللثة المقرنة عند منتصف القمة بحيث يتبقى ≥ 2.0 mm من اللثة المقرنة الملتصقة على الجانب الدهليزي.",
                    safetyMetric = ">= 2.0 mm Keratinized",
                    safetyMetricAr = "لثة مقرنة ≥ 2.0 mm",
                    isCriticalZone = false
                ),
                HotspotPin(
                    id = "hs_platform",
                    xPercent = 0.52f,
                    yPercent = 0.44f,
                    label = "Platform Depth & Primary Stability",
                    labelAr = "عمق المنصة والثبات الأولي",
                    clinicalNote = "Seat bone-level implants flush to 0.5–1.0 mm subcrestal; verify 30–45 Ncm primary mechanical stability.",
                    clinicalNoteAr = "تُوضع غرسات مستوى العظم (Bone-Level) بمستوى القمة أو أعمق بـ 0.5–1.0 mm، مع تأكيد ثبات ميكانيكي أولي 30–45 Ncm.",
                    safetyMetric = "30–45 Ncm Stability",
                    safetyMetricAr = "ثبات 30–45 Ncm",
                    isCriticalZone = false
                ),
                HotspotPin(
                    id = "hs_apex_clearance",
                    xPercent = 0.52f,
                    yPercent = 0.72f,
                    label = "Apical Safety Buffer",
                    labelAr = "منطقة الأمان الذروية",
                    clinicalNote = "Confirm 2.0 mm clearance from vital structures on intraoperative check before final seating.",
                    clinicalNoteAr = "تأكيد مسافة الأمان 2.0 mm عن البنى الحيوية بالأشعة الجراحية قبل الإنزال النهائي.",
                    safetyMetric = "2.0 mm Verified",
                    safetyMetricAr = "تم التحقق 2.0 mm",
                    isCriticalZone = true
                )
            ),
            beforeAfter = BeforeAfterSpec(
                beforeLabel = "Healed Edentulous Ridge",
                beforeLabelAr = "حافة سنخية ملتئمة",
                afterLabel = "Seated Fixture + Healing Cap",
                afterLabelAr = "غرسة مثبتة + غطاء شفاء",
                clinicalCaption = "Bone-level fixture placed in prosthetically driven axis with >= 35 Ncm primary stability and keratinized cuff.",
                clinicalCaptionAr = "غرسة بمستوى العظم في المحور التعويضي الصحيح مع ثبات أولي ≥ 35 Ncm وطوق لثوي مقرّن.",
                caseVariant = "MANDIBULAR_POSTERIOR"
            ),
            instrumentCardIds = listOf("inst_lance", "inst_pilot_20", "inst_twist_28", "inst_final_35", "inst_torque_wrench"),
            clinicalPearls = listOf(
                "Always check the 2.0 mm pilot radiograph BEFORE widening—correcting angulation is easy at 2.0 mm and impossible after 3.5 mm.",
                "If insertion torque stalls above 45 Ncm prematurely, reverse half a turn, irrigate, and tap cortical bone.",
                "Use monofilament (PTFE or nylon) rather than braided silk to minimize bacterial wicking."
            ),
            clinicalPearlsAr = listOf(
                "تحقق دائماً من صورة الأشعة عند قطر 2.0 mm قبل التوسيع — تعديل الميلان سهل عند 2.0 mm ومستحيل بعد 3.5 mm.",
                "إذا تجاوز عزم الإدخال 45 Ncm مبكراً، تراجع نصف لفة واغسل الحفرة واستخدم (Bone Tap).",
                "استخدم خيوطاً أحادية الشعيرات (PTFE أو النايلون) بدلاً من الحرير المضفر لتقليل تجمع اللويحة الجرثومية."
            ),
            redFlagWarning = "CRITICAL RED FLAG: Never force an implant above 50 Ncm into dense D1 bone—excessive compressive strain induces pressure necrosis, crestal bone loss, or internal hex fracture.",
            redFlagWarningAr = "تنبيه جراحي حرج (RED FLAG): لا تجبر الغرسة على الدخول بعزم يتجاوز 50 Ncm في العظم الكثيف (D1)، لأن الضغط المفرط يسبب تنخراً قمياً أو كسر السداسي الداخلي للغرسة.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q1_l4",
                    question = "At which stage is it safest and easiest to correct an implant's 3D mesiodistal or buccolingual angulation?",
                    questionAr = "في أي مرحلة يكون تعديل الميلان ثلاثي الأبعاد للغرسة أكثر أماناً وسهولة؟",
                    options = listOf("After the final 3.5 mm shaping drill", "Immediately after the 2.0 mm pilot drill with a parallel pin", "While torquing the implant at 40 Ncm", "During second-stage uncovering"),
                    optionsAr = listOf("بعد مثقاب التشكيل النهائي 3.5 mm", "مباشرة بعد مثقاب التوجيه 2.0 mm باستخدام دبوس التوازي", "أثناء شد الغرسة بعزم 40 Ncm", "أثناء مرحلة الكشف الثاني"),
                    correctIndex = 1,
                    explanation = "At 2.0 mm diameter, sufficient bone remains to redirect the osteotomy cleanly without creating an oversized elliptical defect.",
                    explanationAr = "عند قطر 2.0 mm يتبقى عظم كافٍ لتصحيح مسار الحفر بدقة دون إحداث تجويف بيضوي واسع."
                )
            ),
            pocketProtocol = PocketProtocol(
                title = "Single Implant Surgical Protocol",
                titleAr = "بروتوكول الزرع الجراحي المفرد",
                rpm = "Osteotomy: 600–1000 | Insertion: 15–25 RPM",
                rpmAr = "الحفر: 600–1000 | الإدخال: 15–25 RPM",
                torqueNcm = "Target: 30–45 Ncm (Immediate Load >= 35 Ncm)",
                torqueNcmAr = "المستهدف: 30–45 Ncm (التحميل الفوري ≥ 35 Ncm)",
                irrigation = "Sterile 0.9% saline throughout drilling",
                irrigationAr = "محلول ملحي معقم 0.9% طوال مراحل الحفر",
                safetyDistances = listOf(
                    "Keratinized Mucosa: >= 2.0 mm buccal",
                    "Platform Depth: 3–4 mm apical to CEJ",
                    "Suture Tension: Zero blanching on closure"
                ),
                safetyDistancesAr = listOf(
                    "اللثة المقرنة الدهليزية: ≥ 2.0 mm",
                    "عمق المنصة: 3–4 mm ذروياً عن CEJ",
                    "إغلاق الشريحة: خالٍ من الشد أو الشحوب"
                ),
                sequenceSteps = listOf(
                    "1. Mid-crestal incision + full-thickness flap",
                    "2. Lance mark + 2.0 mm pilot + parallel pin X-ray",
                    "3. Sequential widening (2.8 -> 3.5 mm) per bone density",
                    "4. Seat fixture at 20 RPM -> verify 35 Ncm",
                    "5. Place cover screw/healing abutment + 4-0 sutures"
                ),
                sequenceStepsAr = listOf(
                    "1. شق منتصف القمة ورفع الشريحة الكاملة",
                    "2. مثقاب البداية + 2.0 mm + أشعة بدبوس التوازي",
                    "3. التوسيع المتدرج (2.8 ← 3.5 mm) حسب كثافة العظم",
                    "4. إدخال الغرسة بسرعة 20 RPM والتحقق من عزم 35 Ncm",
                    "5. تركيب برغي التغطية/دعامة الشفاء والخياطة بخيط 4-0"
                )
            )
        ),

        // LEVEL 5
        Lesson(
            id = "lesson_5_advanced",
            levelNumber = 5,
            title = "Immediate Placement, GBR & Sinus Lift",
            titleAr = "الزرع الفوري، التطعيم العظمي (GBR) ورفع الجيب الفكي (Sinus Lift)",
            summary = "Manage extraction sockets with >2 mm buccal jumping gap grafting, Guided Bone Regeneration membranes, and crestal/lateral maxillary sinus elevations.",
            summaryAr = "إدارة أسناخ القلع مع تطعيم فجوة القفز (>2.0 mm Jumping Gap)، وأغشية تجديد العظم الموجه (GBR)، ورفع الجيب الفكي المغلق (Crestal) والمفتوح (Lateral).",
            estimatedMinutes = 11,
            diagramType = DiagramType.SINUS_AND_IMMEDIATE,
            chapters = listOf(
                ChapterTimestamp("00:00", 0, "Atraumatic Extraction", "Periotome luxation to keep the fragile <1 mm facial plate intact.", "القلع غير الراض (Atraumatic)", "استخدام (Periotome) للحفاظ على الصفيحة الشفوية الرقيقة (< 1 mm) سليمة."),
                ChapterTimestamp("00:50", 50, "Palatal Anchor & Jumping Gap", "Engaging palatal/apical bone + grafting buccal gaps > 2.0 mm.", "التثبيت الحنكي وفجوة القفز", "الارتكاز في العظم الحنكي/الذروي وتطعيم الفجوة الدهليزية > 2.0 mm."),
                ChapterTimestamp("01:40", 100, "Crestal vs Lateral Sinus", "Choosing transcrestal (5–8 mm) vs. lateral window (<5 mm) sinus lift.", "رفع الجيب المغلق مقابل الجانبي", "الاختيار بين الرفع القمّي (5–8 mm) والنافذة الجانبية (< 5 mm)."),
                ChapterTimestamp("02:25", 145, "GBR Membrane Stabilization", "Using resorbable collagen membranes and PASS principles for ridge gain.", "تثبيت غشاء GBR", "تطبيق مبادئ PASS واستخدام أغشية الكولاجين الممتصة لبناء الحافة.")
            ),
            hotspots = listOf(
                HotspotPin(
                    id = "hs_sinus_mem",
                    xPercent = 0.52f,
                    yPercent = 0.30f,
                    label = "Schneiderian Membrane",
                    labelAr = "غشاء شنايدر (Schneiderian Membrane)",
                    clinicalNote = "Delicate 0.3–0.8 mm respiratory epithelium. Perforation > 5 mm requires collagen membrane patching or aborting graft placement.",
                    clinicalNoteAr = "ظهارة تنفسية رقيقة بسماكة 0.3–0.8 mm. الانثقاب الأكبر من 5 mm يتطلب رقعة كولاجين أو إيقاف التطعيم وتأجيله.",
                    safetyMetric = "Lift 3–5 mm Safely",
                    safetyMetricAr = "رفع آمن 3–5 mm",
                    isCriticalZone = true
                ),
                HotspotPin(
                    id = "hs_jumping_gap",
                    xPercent = 0.36f,
                    yPercent = 0.56f,
                    label = "Buccal Jumping Gap (> 2.0 mm)",
                    labelAr = "فجوة القفز الدهليزية (> 2.0 mm Jumping Gap)",
                    clinicalNote = "Place immediate anterior implants palatally and pack slow-resorbing xenograft into any buccal gap > 2.0 mm.",
                    clinicalNoteAr = "تُوجَّه الغرسة الأمامية الفورية نحو الجدار الحنكي، ويُعبأ طُعم عظمي بطيء الامتصاص (Xenograft) في أي فجوة دهليزية تتجاوز 2.0 mm.",
                    safetyMetric = "Graft if Gap > 2 mm",
                    safetyMetricAr = "تطعيم إذا > 2 mm",
                    isCriticalZone = false
                )
            ),
            beforeAfter = BeforeAfterSpec(
                beforeLabel = "Pneumatized Sinus (5 mm)",
                beforeLabelAr = "جيب فكي متوسع (5 mm)",
                afterLabel = "Sinus Elevation + Grafted Site",
                afterLabelAr = "رفع الجيب + تطعيم عظمي",
                clinicalCaption = "Transcrestal elevation adds 4–5 mm vertical bone height beneath an intact Schneiderian membrane.",
                clinicalCaptionAr = "الرفع عبر القمة يضيف 4–5 mm ارتفاعاً عظمياً عمودياً تحت غشاء شنايدر السليم.",
                caseVariant = "SINUS_LIFT"
            ),
            instrumentCardIds = listOf("inst_pilot_20", "inst_twist_28", "inst_torque_wrench"),
            clinicalPearls = listOf(
                "Wang's PASS principles for GBR: Primary closure, Angiogenesis, Space maintenance, Stability of clot.",
                "Residual bone height >= 5 mm favors crestal lift; < 5 mm indicates lateral window approach.",
                "Never engage the thin buccal plate during immediate anterior placement—anchor 3–5 mm palatally/apically."
            ),
            clinicalPearlsAr = listOf(
                "مبادئ PASS لنجاح التطعيم (Wang): إغلاق أولي (Primary closure)، تروية دموية، حفظ المسافة، وثبات الخثرة/الغشاء.",
                "ارتفاع العظم المتبقي ≥ 5 mm يلائم الرفع القمّي (Crestal)، وأقل من 5 mm يستدعي النافذة الجانبية (Lateral Window).",
                "لا ترتكز أبداً على الصفيحة الشفوية الرقيقة في الزرع الفوري الأمامي — ارتكز 3–5 mm في العظم الحنكي والذروي."
            ),
            redFlagWarning = "CRITICAL RED FLAG: Placing an immediate implant against the thin labial cortical plate causes inevitable facial dehiscence and aesthetic failure.",
            redFlagWarningAr = "تنبيه جراحي حرج (RED FLAG): إمالة الغرسة الفورية لتلامس الصفيحة القشرية الشفوية الرقيقة يؤدي حتماً إلى انكشاف الغرسة (Dehiscence) وفشل تجميلي غير قابل للعلاج بسهولة.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q1_l5",
                    question = "In immediate anterior implant placement, what should be done when the horizontal jumping gap between implant and buccal wall exceeds 2.0 mm?",
                    questionAr = "في الزرع الفوري الأمامي، ما الإجراء الصحيح عندما تتجاوز فجوة القفز الأفقية (Jumping Gap) بين الغرسة والجدار الدهليزي 2.0 mm؟",
                    options = listOf("Leave empty for spontaneous healing", "Pack bone graft material into the buccal gap", "Widen implant to touch the buccal wall", "Place a larger cover screw"),
                    optionsAr = listOf("تركها فارغة للشفاء التلقائي", "تعبئة الفجوة الدهليزية بمادة تطعيم عظمي (Xenograft)", "توسيع الغرسة لتلامس الجدار الدهليزي", "تركيب برغي تغطية أكبر"),
                    correctIndex = 1,
                    explanation = "Filling gaps > 2.0 mm with slow-resorbing xenograft maintains facial ridge volume and soft tissue aesthetics.",
                    explanationAr = "تعبئة الفجوة الأكبر من 2.0 mm بطعم عظمي بطيء الامتصاص يحافظ على حجم الحافة الدهليزية وجمالية اللثة."
                )
            ),
            pocketProtocol = PocketProtocol(
                title = "Sinus Lift & Immediate Matrix",
                titleAr = "بروتوكول رفع الجيب والزرع الفوري",
                rpm = "Densification / Crestal: 800 RPM CCW or Manual Osteotome",
                rpmAr = "التكثيف العظمي: 800 RPM عكس عقارب الساعة أو مدكّات يدوية",
                torqueNcm = "Immediate Implant Apical Stability >= 35 Ncm",
                torqueNcmAr = "ثبات الغرسة الفورية الذروي ≥ 35 Ncm",
                irrigation = "Zero pressurized saline inside perforated sinus",
                irrigationAr = "منع ضخ المحلول الملحي تحت ضغط داخل جيب مثقوب",
                safetyDistances = listOf(
                    "Crestal Sinus Lift: Residual height 5–8 mm",
                    "Lateral Window Lift: Residual height < 5 mm",
                    "Immediate Palatal Offset: 2–3 mm palatal"
                ),
                safetyDistancesAr = listOf(
                    "الرفع القمّي (Crestal): عظم متبقٍ 5–8 mm",
                    "النافذة الجانبية (Lateral): عظم متبقٍ < 5 mm",
                    "الإزاحة الحنكية في الفوري: 2–3 mm حنكياً"
                ),
                sequenceSteps = listOf(
                    "1. Verify buccal wall integrity & palatal bone volume",
                    "2. Elevate sinus floor slowly with Valsalva patency check",
                    "3. Graft jumping gap (>2 mm) or subantral space",
                    "4. Stabilize resorbable collagen membrane (PASS)"
                ),
                sequenceStepsAr = listOf(
                    "1. التحقق من سلامة الجدار الشفوي وتوفر العظم الحنكي",
                    "2. رفع قاع الجيب ببطء مع اختبار فالسالفا (Valsalva Check)",
                    "3. تطعيم فجوة القفز (>2 mm) أو الفراغ تحت الجيب",
                    "4. تثبيت غشاء الكولاجين الممتص وفق مبادئ (PASS)"
                )
            )
        ),

        // LEVEL 6
        Lesson(
            id = "lesson_6_prosthetics",
            levelNumber = 6,
            title = "Prosthetics, Scanbodies & Maintenance",
            titleAr = "التركيبات التعويضية، المجسات الرقمية (Scanbodies) والمتابعة",
            summary = "Transition from osseointegration to custom emergence profiles, open/closed tray impressions, intraoral scanbodies, verified torque delivery, and peri-implant maintenance.",
            summaryAr = "الانتقال بعد الاندماج العظمي إلى تشكيل بزوغ اللثة (Emergence Profile)، وطبعات الطابع المفتوح/المغلق، والمجس الرقمي (Scanbody)، وشد البراغي بالعزم المعاير وصيانة الغرسات.",
            estimatedMinutes = 8,
            diagramType = DiagramType.PROSTHETIC_WORKFLOW,
            chapters = listOf(
                ChapterTimestamp("00:00", 0, "Uncovering & Healing Cuff", "Exposing submerged fixtures and selecting transmucosal abutment height.", "الكشف ودعامة الشفاء", "كشف الغرسات المغمورة واختيار ارتفاع دعامة الشفاء (Healing Abutment)."),
                ChapterTimestamp("00:45", 45, "Open/Closed Tray & Scanbody", "Choosing pick-up open tray for multi-unit vs. digital scanbody for single crowns.", "الطبعة والمجس الرقمي", "اختيار الطابع المفتوح (Open Tray) للجسور مقابل (Scanbody) للتعويضات المفردة."),
                ChapterTimestamp("01:30", 90, "Crown Seating & Screw Torque", "Radiographic passive-fit check and 30–35 Ncm prosthetic torque.", "تثبيت التاج وعزم الشد", "التحقق الشعاعي من الانطباق السلبي (Passive Fit) والشد بعزم 30–35 Ncm."),
                ChapterTimestamp("02:15", 135, "Peri-Implant Maintenance", "Plastic/titanium scalers, probing baselines, and annual radiographic checks.", "صيانة الأنسجة حول الغرسة", "استخدام أدوات التنظيف غير المعدنية (PEEK/Titanium) والمراقبة الدورية.")
            ),
            hotspots = listOf(
                HotspotPin(
                    id = "hs_scanbody",
                    xPercent = 0.48f,
                    yPercent = 0.28f,
                    label = "PEEK / Titanium Scanbody",
                    labelAr = "المجس الرقمي (PEEK / Titanium Scanbody)",
                    clinicalNote = "Must seat completely flush on the implant hex—verify clinically and radiographically before intraoral scanning.",
                    clinicalNoteAr = "يجب أن ينطبق تماماً على سداسي الغرسة — تأكد سريرياً وشعاعياً قبل المسح الضوئي (Intraoral Scan).",
                    safetyMetric = "100% Flush Seating",
                    safetyMetricAr = "انطباق تام 100%",
                    isCriticalZone = false
                ),
                HotspotPin(
                    id = "hs_emergence",
                    xPercent = 0.48f,
                    yPercent = 0.52f,
                    label = "Emergence Profile & Cement Margin",
                    labelAr = "مظهر البزوغ وحافة الإلصاق",
                    clinicalNote = "Keep cement margins <= 1.0 mm subgingival or prefer screw-retained crowns to eliminate subgingival residual cement.",
                    clinicalNoteAr = "أبقِ حواف الإلصاق ≤ 1.0 mm تحت اللثة أو فضّل التعويضات المثبتة بالبرغي (Screw-Retained) لتلافي بقايا الإسمنت المسببة لالتهاب ما حول الغرسة.",
                    safetyMetric = "Prefer Screw-Retained",
                    safetyMetricAr = "تفضيل التثبيت بالبرغي",
                    isCriticalZone = true
                )
            ),
            beforeAfter = BeforeAfterSpec(
                beforeLabel = "Healing Abutment Cuff",
                beforeLabelAr = "طوق لثوي حول دعامة الشفاء",
                afterLabel = "Screw-Retained Zirconia Crown",
                afterLabelAr = "تاج زيركونيا مثبت بالبرغي",
                clinicalCaption = "Concave emergence profile preserves soft tissue thickness; screw access sealed with PTFE + composite.",
                clinicalCaptionAr = "تصميم البزوغ المقعر يحافظ على سماكة اللثة؛ ويُغلق منفذ البرغي بشريط (PTFE) وكومبوزيت.",
                caseVariant = "PROSTHETIC_CROWN"
            ),
            instrumentCardIds = listOf("inst_torque_wrench"),
            clinicalPearls = listOf(
                "Always take a periapical X-ray BEFORE final torquing to confirm complete abutment seating.",
                "Retorque prosthetic screws 10 minutes after initial torque (settling effect) to prevent screw loosening.",
                "Never use stainless steel scalers on titanium abutments—use titanium, carbon-fiber, or PEEK tips."
            ),
            clinicalPearlsAr = listOf(
                "التقط صورة أشعة ذروية قبل الشد النهائي للتأكد من جلوس الدعامة الكامل دون انحصار عظم أو لثة.",
                "أعد شد البرغي بعد 10 دقائق من الشد الأولي (Settling Effect) لمنع ارتخاء البرغي مستقبلاً.",
                "تجنب تقليح دعامات التيتانيوم بأدوات الفولاذ المقاوم للصدأ — استخدم رؤوس (PEEK) أو التيتانيوم."
            ),
            redFlagWarning = "CRITICAL RED FLAG: Unremoved subgingival luting cement triggers aggressive peri-implantitis and rapid crestal bone destruction. Prefer screw-retained crowns whenever angulation permits.",
            redFlagWarningAr = "تنبيه جراحي حرج (RED FLAG): بقايا الإسمنت غير المزالة تحت اللثة تحرض التهاباً شديداً حول الغرسة (Peri-Implantitis) وتآكلاً عظمياً سريعاً. فضّل التعويضات المثبتة بالبرغي متى أمكن.",
            quizQuestions = listOf(
                QuizQuestion(
                    id = "q1_l6",
                    question = "Which restorative design best eliminates the risk of residual subgingival cement-induced peri-implantitis?",
                    questionAr = "ما التصميم التعويضي الأفضل لتفادي التهاب ما حول الغرسة الناتج عن بقايا الإسمنت تحت اللثة؟",
                    options = listOf("Deep subgingival zinc phosphate cementation", "Screw-retained restoration with PTFE-sealed access", "Resin-modified glass ionomer cement 3 mm subgingival", "Unvented full-coverage crown"),
                    optionsAr = listOf("إلصاق عميق تحت اللثة بفوسفات الزنك", "تعويض مثبت بالبرغي (Screw-Retained) مع إغلاق بـ PTFE", "إسمنت غلاس أيونومير بعمق 3 mm تحت اللثة", "تاج كامل دون فتحة تهوية"),
                    correctIndex = 1,
                    explanation = "Screw-retained crowns eliminate luting cement altogether and allow effortless retrievability for maintenance.",
                    explanationAr = "التعويضات المثبتة بالبرغي تلغي الحاجة للإسمنت كلياً وتسمح بفك التاج بسهولة للصيانة."
                )
            ),
            pocketProtocol = PocketProtocol(
                title = "Prosthetic Delivery & Maintenance",
                titleAr = "بروتوكول تسليم التعويض والصيانة",
                rpm = "N/A (Manual Prosthetic Torque)",
                rpmAr = "شد يدوي بمفتاح العزم المعاير",
                torqueNcm = "Abutment / Crown Screw: 30–35 Ncm",
                torqueNcmAr = "برغي الدعامة / التاج: 30–35 Ncm",
                irrigation = "Chlorhexidine 0.12% internal well flush prior to sealing",
                irrigationAr = "غسل القناة الداخلية بكلورهيكسيدين 0.12% قبل الإغلاق",
                safetyDistances = listOf(
                    "Cement Margin (if used): <= 1.0 mm subgingival",
                    "Occlusion: Light centric contact, zero excursive interferences",
                    "Recall Interval: Every 4–6 months"
                ),
                safetyDistancesAr = listOf(
                    "حافة الإسمنت (عند الضرورة): ≤ 1.0 mm تحت اللثة",
                    "الإطباق: تماس مركزي خفيف دون تداخلات جانبية",
                    "فترة المتابعة الدورية: كل 4–6 أشهر"
                ),
                sequenceSteps = listOf(
                    "1. Remove healing abutment & flush internal connection",
                    "2. Seat crown/abutment -> verify passive fit via X-ray",
                    "3. Torque to 30–35 Ncm -> wait 10 min -> retorque",
                    "4. Seal screw channel with sterile PTFE + composite"
                ),
                sequenceStepsAr = listOf(
                    "1. إزالة دعامة الشفاء وغسل الوصلة الداخلية",
                    "2. تجربة التاج والتحقق شعاعياً من الانطباق السلبي (Passive Fit)",
                    "3. الشد بعزم 30–35 Ncm ثم الانتظار 10 دقائق وإعادة الشد",
                    "4. إغلاق منفذ البرغي بشريط PTFE معقم وكومبوزيت"
                )
            )
        )
    )

    val atlasStructures: List<AtlasStructure> = listOf(
        AtlasStructure(
            id = "atlas_ian",
            nameEn = "Inferior Alveolar Nerve (IAN) Canal",
            nameAr = "قناة العصب السنخي السفلي (IAN Canal)",
            category = AtlasCategory.LANDMARK,
            layer = AtlasLayer.NERVES_ARTERIES,
            regionEn = "Posterior Mandible",
            regionAr = "الفك السفلي الخلفي",
            safetyDistanceEn = ">= 2.0 mm vertical clearance",
            safetyDistanceAr = "أمان عمودي ≥ 2.0 mm",
            clinicalSpecsEn = "Houses inferior alveolar nerve, artery, and vein from mandibular foramen to mental foramen. Cortical roof visible on CBCT cross-section.",
            clinicalSpecsAr = "تضم العصب والشريان والوريد السنخي السفلي. يظهر سقفها القشري بوضوح على مقاطع (CBCT) ويلزم هامش أمان 2.0 mm فوقها.",
            coordX = 0.65f,
            coordY = 0.66f,
            isCriticalWarning = true
        ),
        AtlasStructure(
            id = "atlas_mental",
            nameEn = "Mental Foramen & Anterior Loop",
            nameAr = "الثقبة الذقنية والالتفاف الأمامي (Mental Loop)",
            category = AtlasCategory.LANDMARK,
            layer = AtlasLayer.NERVES_ARTERIES,
            regionEn = "Mandibular Premolar Region",
            regionAr = "منطقة الضواحك السفلية",
            safetyDistanceEn = ">= 5.0 mm mesial to foramen",
            safetyDistanceAr = "≥ 5.0 mm أنسياً عن الثقبة",
            clinicalSpecsEn = "Mental neurovascular bundle exits beneath 1st/2nd premolars. Anterior loop extends 3–5 mm mesially in ~50% of patients.",
            clinicalSpecsAr = "تخرج الحزمة العصبية الذقنية أسفل الضواحك، ويمتد الالتفاف الأمامي (Anterior Loop) بمقدار 3–5 mm أنسياً لدى نحو 50% من المرضى.",
            coordX = 0.36f,
            coordY = 0.63f,
            isCriticalWarning = true
        ),
        AtlasStructure(
            id = "atlas_sinus",
            nameEn = "Maxillary Sinus & Schneiderian Membrane",
            nameAr = "الجيب الفكي وغشاء شنايدر (Maxillary Sinus)",
            category = AtlasCategory.LANDMARK,
            layer = AtlasLayer.MAXILLARY_SINUS,
            regionEn = "Posterior Maxilla",
            regionAr = "الفك العلوي الخلفي",
            safetyDistanceEn = ">= 1.0 mm floor / Lift if < 8 mm",
            safetyDistanceAr = "≥ 1.0 mm عن القاع / رفع إذا < 8 mm",
            clinicalSpecsEn = "Pneumatized cavity lined by 0.3–0.8 mm respiratory mucosa. Evaluate Underwood septa and PSAA artery in lateral wall on CBCT.",
            clinicalSpecsAr = "تجويف هوائي مبطن بغشاء تنفسي رقيق (0.3–0.8 mm). يجب فحص الحواجز العظمية (Septa) والشريان السنخي العلوي الخلفي (PSAA) في الجدار الجانبي.",
            coordX = 0.64f,
            coordY = 0.25f,
            isCriticalWarning = true
        ),
        AtlasStructure(
            id = "atlas_sublingual",
            nameEn = "Sublingual & Submental Arteries",
            nameAr = "الشرايين تحت اللسان وتحت الذقن (Sublingual Arteries)",
            category = AtlasCategory.LANDMARK,
            layer = AtlasLayer.NERVES_ARTERIES,
            regionEn = "Anterior / Canine Lingual Cortex",
            regionAr = "القشرة اللسانية الأمامية ومنطقة الناب",
            safetyDistanceEn = "Zero lingual cortical perforation",
            safetyDistanceAr = "منع اختراق القشرة اللسانية نهائياً",
            clinicalSpecsEn = "Branches of lingual and facial arteries coursing along the floor of the mouth. Laceration causes rapid sublingual hematoma.",
            clinicalSpecsAr = "فروع شريانية تسير ملاصقة لقاع الفم؛ أي اختراق بالمحور اللساني قد يسبب نزيفاً شريانياً وتورماً يهدد مجرى التنفس.",
            coordX = 0.23f,
            coordY = 0.72f,
            isCriticalWarning = true
        ),
        AtlasStructure(
            id = "atlas_cortical",
            nameEn = "Buccal & Lingual Cortical Plates",
            nameAr = "الصفائح القشرية الدهليزية واللسانية (Cortical Plates)",
            category = AtlasCategory.LANDMARK,
            layer = AtlasLayer.CORTICAL_BONE,
            regionEn = "Alveolar Ridge Envelope",
            regionAr = "الغلاف القشري للحافة السنخية",
            safetyDistanceEn = ">= 1.0–1.5 mm residual plate",
            safetyDistanceAr = "صفيحة متبقية ≥ 1.0–1.5 mm",
            clinicalSpecsEn = "Dense lamellar outer bone providing primary mechanical engagement. Facial plate < 1.0 mm risks mid-facial dehiscence.",
            clinicalSpecsAr = "عظم صفائحي كثيف يمنح الثبات الميكانيكي الأولي. السماكة الدهليزية < 1.0 mm تزيد خطر الانكشاف والانحسار اللثوي.",
            coordX = 0.48f,
            coordY = 0.44f,
            isCriticalWarning = false
        ),
        AtlasStructure(
            id = "atlas_zones",
            nameEn = "Prosthetic Implant Zone (#46 / #16)",
            nameAr = "منطقة الغرسة التعويضية (#46 / #16)",
            category = AtlasCategory.LANDMARK,
            layer = AtlasLayer.IMPLANT_ZONES,
            regionEn = "Ideal Edentulous Corridor",
            regionAr = "الممر التعويضي المثالي",
            safetyDistanceEn = "1.5 mm tooth | 3.0 mm implant",
            safetyDistanceAr = "1.5 mm عن السن | 3.0 mm بين الغرسات",
            clinicalSpecsEn = "Centered beneath central fossa of planned crown, 3–4 mm apical to CEJ, with >= 6.0 mm ridge width for regular platform.",
            clinicalSpecsAr = "تتمركز أسفل الحفرة المركزية للتاج المخطط، بعمق 3–4 mm ذروياً عن (CEJ)، وعرض عظمي ≥ 6.0 mm للمنصة القياسية.",
            coordX = 0.56f,
            coordY = 0.42f,
            isCriticalWarning = false
        ),
        AtlasStructure(
            id = "atlas_physio",
            nameEn = "Physiodispenser 20:1 Handpiece",
            nameAr = "قبضة جهاز الزرع المخفّضة (20:1 Handpiece)",
            category = AtlasCategory.INSTRUMENT,
            layer = AtlasLayer.IMPLANT_ZONES,
            regionEn = "Surgical Motor System",
            regionAr = "منظومة المحرك الجراحي",
            safetyDistanceEn = "15–1200 RPM | Torque 5–70 Ncm",
            safetyDistanceAr = "15–1200 RPM | عزم 5–70 Ncm",
            clinicalSpecsEn = "20:1 reduction contra-angle with integrated sterile saline pump, precise RPM control, and auto-stop torque clutch.",
            clinicalSpecsAr = "قبضة تخفيض 20:1 مزودة بمضخة تبريد ملحية معقمة وتحكم دقيق بالسرعة (RPM) وقابض توقف تلقائي للعزم.",
            coordX = 0.45f,
            coordY = 0.50f
        ),
        AtlasStructure(
            id = "atlas_pin",
            nameEn = "2.0 mm Parallel & Depth Pin",
            nameAr = "دبوس التوازي والعمق (2.0 mm Parallel Pin)",
            category = AtlasCategory.INSTRUMENT,
            layer = AtlasLayer.IMPLANT_ZONES,
            regionEn = "Osteotomy Verification",
            regionAr = "التحقق من محور الحفر",
            safetyDistanceEn = "Check X-ray at 2.0 mm Pilot",
            safetyDistanceAr = "فحص الأشعة عند 2.0 mm Pilot",
            clinicalSpecsEn = "Titanium indicator pin inserted after 2.0 mm pilot drill to verify 3D axis parallelism against adjacent roots and opposing occlusion.",
            clinicalSpecsAr = "مؤشر تيتانيوم يُدخل بعد مثقاب 2.0 mm للتحقق شعاعياً من التوازي مع الجذور المجاورة ومحور الإطباق المقابل.",
            coordX = 0.50f,
            coordY = 0.45f
        ),
        AtlasStructure(
            id = "atlas_curette",
            nameEn = "Sinus Elevation Curettes",
            nameAr = "مجارف رفع غشاء الجيب (Sinus Curettes)",
            category = AtlasCategory.INSTRUMENT,
            layer = AtlasLayer.MAXILLARY_SINUS,
            regionEn = "Lateral Window Access",
            regionAr = "مدخل النافذة الجانبية للجيب",
            safetyDistanceEn = "Keep tip strictly on bone floor",
            safetyDistanceAr = "إبقاء الرأس ملاصقاً للعظم تماماً",
            clinicalSpecsEn = "Angled dome and mushroom elevators used to gently detach the Schneiderian membrane circumferentially from bony sinus walls.",
            clinicalSpecsAr = "روافع منحنية غير حادة لفصل غشاء شنايدر محيطياً عن الجدران العظمية للجيب دون تمزيقه.",
            coordX = 0.62f,
            coordY = 0.27f
        ),
        AtlasStructure(
            id = "atlas_trephine",
            nameEn = "Depth Probe & Calibrated Gauge",
            nameAr = "مسبار العمق العظمي المعاير (Depth Gauge)",
            category = AtlasCategory.INSTRUMENT,
            layer = AtlasLayer.CORTICAL_BONE,
            regionEn = "Osteotomy Tactile Check",
            regionAr = "الفحص اللمسي للحفرة العظمية",
            safetyDistanceEn = "Confirm 4 intact bony walls",
            safetyDistanceAr = "تأكيد سلامة 4 جدران عظمية",
            clinicalSpecsEn = "Blunt millimeter-marked probe used after every drill step to palpate apical floor and verify no buccal/lingual fenestration.",
            clinicalSpecsAr = "مسبار كليل مدرج بالمليمتر لجس قاع الحفرة والجدران الأربعة بعد كل مثقاب والتأكد من عدم وجود انثقاب.",
            coordX = 0.55f,
            coordY = 0.55f
        )
    )

    val clinicalCases: List<ClinicalCase> = listOf(
        ClinicalCase(
            id = "case_mandibular_molar",
            titleEn = "Case 1: Posterior Mandible (#46)",
            titleAr = "الحالة 1: الرحى السفلية (#46 / #30)",
            toothRegionEn = "Mandibular Right First Molar (#46)",
            toothRegionAr = "الرحى الأولى السفلية اليمنى (#46)",
            patientProfileEn = "54-year-old Male • Missing #46 for 3 years",
            patientProfileAr = "مريض ذكر 54 عاماً • فقدان السن #46 منذ 3 سنوات",
            medicalHistoryEn = "Well-controlled Type 2 Diabetes (HbA1c 6.7%), non-smoker, BP 124/78 mmHg.",
            medicalHistoryAr = "سكري نوع ثاني مضبوط (HbA1c 6.7%)، غير مدخن، ضغط الدم 124/78 mmHg.",
            intraoralFindingsEn = "Keratinized band 4 mm, mesiodistal span 9.5 mm, CBCT D2 density.",
            intraoralFindingsAr = "لثة مقرنة بعرض 4 mm، مسافة أنسية وحشية 9.5 mm، كثافة عظمية (D2) على CBCT.",
            boneDensity = BoneDensity.D2,
            availableHeightMm = 12.5f,
            availableWidthMm = 7.2f,
            safetyDistanceToVitalMm = 2.0f,
            vitalStructureNameEn = "Inferior Alveolar Nerve (IAN) Canal",
            vitalStructureNameAr = "قناة العصب السنخي السفلي (IAN)",
            step1PromptEn = "Assess patient eligibility & systemic surgical risk:",
            step1PromptAr = "تقييم أهلية المريض والمخاطر الجراحية الجهازية:",
            step1OptionsEn = listOf(
                "Contraindicated due to Type 2 Diabetes",
                "Eligible — HbA1c < 7.0% with adequate 7.2 mm ridge width",
                "Requires lateral maxillary sinus lift first",
                "Immediate extraction & socket grafting required"
            ),
            step1OptionsAr = listOf(
                "مضاد استطباب مطلق بسبب السكري",
                "مؤهل للزرع — HbA1c < 7.0% مع عرض سنخي كافٍ (7.2 mm)",
                "يتطلب رفع الجيب الفكي الجانبي أولاً",
                "يتطلب قلعاً فورياً وتطعيم السنخ"
            ),
            step1CorrectIdx = 1,
            step1FeedbackSuccessEn = "Correct! Controlled diabetes (HbA1c < 7.0%) is not a contraindication; standard sterile protocol applies.",
            step1FeedbackSuccessAr = "إجابة دقيقة! السكري المضبوط (HbA1c < 7.0%) ليس مانعاً للزرع، مع الالتزام بالتعقيم الصارم.",
            step1FeedbackErrorEn = "Re-evaluate systemic guidelines: well-controlled diabetics (HbA1c < 7.0%) show implant survival comparable to healthy patients.",
            step1FeedbackErrorAr = "أعد تقييم البروتوكول الجهازي: مرضى السكري المضبوط (HbA1c < 7.0%) يحققون نسب نجاح مماثلة للأصحاء.",
            diameterOptionsMm = listOf(3.5f, 4.1f, 4.8f, 5.5f),
            lengthOptionsMm = listOf(8.5f, 10.0f, 11.5f, 13.0f),
            correctDiameterMm = 4.8f,
            correctLengthMm = 10.0f,
            maxSafeLengthMm = 10.5f,
            oversizedAlertEn = "CRITICAL IAN PERFORATION ALERT! Crest-to-IAN height is 12.5 mm. Keeping Misch's mandatory 2.0 mm safety margin limits max implant length to 10.5 mm. Selecting 11.5–13.0 mm risks permanent IAN paresthesia!",
            oversizedAlertAr = "تحذير حرج — اختراق العصب السنخي (IAN)! المسافة إلى القناة 12.5 mm؛ ومع طرح هامش الأمان الإلزامي (2.0 mm) يكون الحد الأقصى الآمن للطول 10.5 mm. اختيار 11.5–13.0 mm يهدد بشلل/خدر دائم في العصب!",
            undersizedNoteEn = "While safe, a posterior molar bears heavy occlusal load—a 4.8 mm fixture within the 7.2 mm ridge provides superior biomechanical strength.",
            undersizedNoteAr = "رغم الأمان التشريحي، تتحمل الرحى الخلفية قوى إطباقية عالية؛ لذا يُفضّل قطر 4.8 mm مع طول 10.0 mm داخل عرض 7.2 mm لمتانة ميكانيكية مثلى.",
            step3PromptEn = "Select the optimal drilling & torque protocol for D2 Bone:",
            step3PromptAr = "اختر بروتوكول الحفر والعزم الأمثل لعظم الكثافة (D2):",
            step3OptionsEn = listOf(
                "Under-drill to 2.8 mm, skip shaping drill, place at 15 Ncm",
                "Full sequential osteotomy (2.0 -> 2.8 -> 3.5 -> 4.3 mm) at 600–1000 RPM with chilled saline; seat at 20 RPM (35–40 Ncm)",
                "Drill without irrigation at 1800 RPM, use cortical bone tap to apex",
                "Use lateral window sinus curettes and pack xenograft"
            ),
            step3OptionsAr = listOf(
                "تقصير الحفر عند 2.8 mm والإنزال بعزم 15 Ncm",
                "حفر متسلسل كامل (2.0 ← 2.8 ← 3.5 ← 4.3 mm) بسرعة 600–1000 RPM مع تبريد ملحي، ثم إدخال على 20 RPM بعزم (35–40 Ncm)",
                "الحفر دون تبريد بسرعة 1800 RPM واستخدام Bone Tap",
                "استخدام مجارف رفع الجيب الجانبي مع طعم عظمي"
            ),
            step3CorrectIdx = 1,
            step3FeedbackSuccessEn = "Outstanding clinical judgment! D2 bone accepts standard sequential osteotomy with chilled irrigation, yielding ideal 35–40 Ncm primary stability.",
            step3FeedbackSuccessAr = "قرار جراحي ممتاز! يقبل عظم (D2) التسلسل القياسي الكامل مع التبريد المستمر لتحقيق ثبات أولي مثالي (35–40 Ncm).",
            step3FeedbackErrorEn = "Check Misch D2 bone protocol: under-drilling excessively risks over-torque (>50 Ncm), while skipping cooling risks thermal necrosis.",
            step3FeedbackErrorAr = "راجع بروتوكول عظم (D2): تقليص الحفر المفرط يرفع العزم فوق 50 Ncm، وترك التبريد يسبب تنخراً حرارياً.",
            masteryPoints = 150
        ),
        ClinicalCase(
            id = "case_posterior_maxilla",
            titleEn = "Case 2: Posterior Maxilla (#16)",
            titleAr = "الحالة 2: الرحى العلوية الخلفية (#16 / #3)",
            toothRegionEn = "Maxillary Right First Molar (#16)",
            toothRegionAr = "الرحى الأولى العلوية اليمنى (#16)",
            patientProfileEn = "61-year-old Female • Missing #16 for 6 years",
            patientProfileAr = "مريضة أنثى 61 عاماً • فقدان السن #16 منذ 6 سنوات",
            medicalHistoryEn = "Controlled hypertension (Amlodipine), non-smoker, no sinusitis history.",
            medicalHistoryAr = "ارتفاع ضغط دم مضبوط (Amlodipine)، غير مدخنة، لا توجد سوابق التهاب جيوب.",
            intraoralFindingsEn = "Wide keratinized ridge, mesiodistal span 9.0 mm, CBCT shows pneumatized sinus (D4 bone).",
            intraoralFindingsAr = "حافة مقرنة عريضة، مسافة 9.0 mm، الأشعة المقطعية تظهر توسع الجيب الفكي وكثافة رخوة (D4).",
            boneDensity = BoneDensity.D4,
            availableHeightMm = 7.0f,
            availableWidthMm = 6.6f,
            safetyDistanceToVitalMm = 1.0f,
            vitalStructureNameEn = "Maxillary Sinus Floor (Schneiderian Membrane)",
            vitalStructureNameAr = "قاع الجيب الفكي (Schneiderian Membrane)",
            step1PromptEn = "Evaluate residual bone height (7.0 mm) & surgical eligibility:",
            step1PromptAr = "تقييم الارتفاع العظمي المتبقي (7.0 mm) وخطة العلاج:",
            step1OptionsEn = listOf(
                "Eligible — 7.0 mm height allows 6.0 mm short implant OR 8.5 mm via transcrestal sinus lift",
                "Absolute contraindication; only removable denture possible",
                "Place 13.0 mm implant directly without sinus elevation",
                "Immediate placement into fresh extraction socket"
            ),
            step1OptionsAr = listOf(
                "مؤهلة — ارتفاع 7.0 mm يسمح بغرسة قصيرة (6.0 mm) أو 8.5 mm مع رفع جيب قمّي (Transcrestal)",
                "مضاد استطباب مطلق؛ التعويض المتحرك فقط",
                "وضع غرسة بطول 13.0 mm مباشرة دون رفع الجيب",
                "الزرع الفوري في سنخ قلع حديث"
            ),
            step1CorrectIdx = 0,
            step1FeedbackSuccessEn = "Spot on! With 7.0 mm subantral bone, a short fixture or transcrestal elevation preserves Schneiderian membrane integrity.",
            step1FeedbackSuccessAr = "إجابة موفقة! ارتفاع 7.0 mm تحت الجيب يتيح غرسة قصيرة آمنة (6.0 mm) أو رفعاً قمّياً دون ثقب غشاء شنايدر.",
            step1FeedbackErrorEn = "Look closely at the 7.0 mm residual height below the sinus floor—placing 13 mm directly perforates the sinus cavity!",
            step1FeedbackErrorAr = "انتبه للارتفاع المتبقي (7.0 mm) أسفل الجيب الفكي — إدخال غرسة 13 mm مباشرة سيخترق الجيب حتماً!",
            diameterOptionsMm = listOf(3.5f, 4.1f, 4.8f, 5.5f),
            lengthOptionsMm = listOf(6.0f, 8.5f, 10.0f, 11.5f),
            correctDiameterMm = 4.1f,
            correctLengthMm = 6.0f,
            maxSafeLengthMm = 6.5f,
            oversizedAlertEn = "SCHNEIDERIAN MEMBRANE PERFORATION ALERT! Direct residual bone height is 7.0 mm (max 6.0 mm without sinus elevation). An 8.5–11.5 mm fixture without concurrent sinus lift penetrates the sinus!",
            oversizedAlertAr = "تحذير حرج — اختراق غشاء شنايدر (Schneiderian Perforation)! الارتفاع العظمي المباشر 7.0 mm فقط (الحد الآمن دون رفع هو 6.0 mm). اختيار 8.5–11.5 mm دون رفع سيخترق الجيب الفكي!",
            undersizedNoteEn = "A 4.1 x 6.0 mm fixture fits safely inside the 6.6 mm ridge below the sinus floor with optimal wall preservation.",
            undersizedNoteAr = "غرسة بقطر 4.1 mm وطول 6.0 mm تحترم الجدران العظمية في عرض 6.6 mm وتبقى آمنة أسفل قاع الجيب الفكي.",
            step3PromptEn = "Select the Misch D4 soft-bone osteotomy modification:",
            step3PromptAr = "اختر تعديل بروتوكول الحفر الملائم للعظم الرخو (Misch D4):",
            step3OptionsEn = listOf(
                "Use cortical bone tap to full working depth at 25 RPM",
                "Under-prepare final drill diameter (skip final shaping drill / osseodensification) & omit bone tap to maximize D4 stability",
                "Over-drill by 0.5 mm for passive seating",
                "Immediate provisionalization at 10 Ncm"
            ),
            step3OptionsAr = listOf(
                "استخدام أداة اللولبة (Bone Tap) للعمق الكامل بسرعة 25 RPM",
                "تقليص قطر المثقاب الأخير (Under-preparation / Osseodensification) وإلغاء Bone Tap لزيادة الثبات الأولي في D4",
                "توسيع الحفر بمقدار +0.5 mm لإنزال خالٍ من الاحتكاك",
                "تركيب تاج مؤقت فوري بعزم 10 Ncm"
            ),
            step3CorrectIdx = 1,
            step3FeedbackSuccessEn = "Masterful D4 adaptation! Under-sizing the final osteotomy and omitting the bone tap compacts trabeculae laterally for stable 30–35 Ncm torque.",
            step3FeedbackSuccessAr = "تكيّف احترافي مع عظم (D4)! تقليص القطر النهائي وإلغاء اللولبة يكثفان الترابيق جانبياً ويرفعان العزم إلى 30–35 Ncm.",
            step3FeedbackErrorEn = "In D4 trabecular bone, tapping or over-drilling destroys primary stability and causes a 'spinner' implant.",
            step3FeedbackErrorAr = "في العظم الإسفنجي (D4)، يؤدي استخدام (Bone Tap) أو التوسيع الزائد إلى فقدان الثبات الأولي (Spinner Implant).",
            masteryPoints = 175
        ),
        ClinicalCase(
            id = "case_anterior_immediate",
            titleEn = "Case 3: Anterior Immediate (#11)",
            titleAr = "الحالة 3: الزرع الفوري الأمامي (#11 / #8)",
            toothRegionEn = "Maxillary Right Central Incisor (#11)",
            toothRegionAr = "القاطعة المركزية العلوية اليمنى (#11)",
            patientProfileEn = "38-year-old Male • Horizontal root fracture (#11)",
            patientProfileAr = "مريض ذكر 38 عاماً • كسر أفقي في جذر السن #11",
            medicalHistoryEn = "Healthy ASA I, non-smoker, high smile line.",
            medicalHistoryAr = "صحة عامة سليمة (ASA I)، غير مدخن، خط ابتسامة مرتفع (High Smile Line).",
            intraoralFindingsEn = "Intact 1.0 mm labial bone wall on CBCT, 4.0 mm apical bone beyond root apex, D3 palatal bone.",
            intraoralFindingsAr = "جدار شفوي سليم بسماكة 1.0 mm على CBCT، و 4.0 mm عظم ذروي، وكثافة حنكية (D3).",
            boneDensity = BoneDensity.D3,
            availableHeightMm = 15.0f,
            availableWidthMm = 6.5f,
            safetyDistanceToVitalMm = 2.0f,
            vitalStructureNameEn = "Nasal Floor & Nasopalatine Canal",
            vitalStructureNameAr = "قاع الأنف والقناة القاطعة (Nasopalatine Canal)",
            step1PromptEn = "Determine immediate implant eligibility for fractured #11:",
            step1PromptAr = "تحديد استطباب الزرع الفوري للقاطعة المكسورة #11:",
            step1OptionsEn = listOf(
                "Eligible — intact facial plate + 4 mm apical bone allows palatal immediate placement",
                "Contraindicated in all anterior teeth",
                "Requires IAN nerve lateralization",
                "Extract and leave unfilled without grafting"
            ),
            step1OptionsAr = listOf(
                "مؤهل — جدار شفوي سليم مع 4 mm عظم ذروي يسمح بزرع فوري بارتكاز حنكي",
                "ممنوع في جميع الأسنان الأمامية",
                "يتطلب إزاحة العصب السنخي السفلي",
                "القلع والترك دون أي تطعيم أو غرسة"
            ),
            step1CorrectIdx = 0,
            step1FeedbackSuccessEn = "Correct! Intact labial plate and >= 3–4 mm of apical/palatal bone satisfy criteria for immediate anterior placement.",
            step1FeedbackSuccessAr = "صحيح! سلامة الجدار الشفوي وتوفر ≥ 3–4 mm من العظم الذروي/الحنكي يحققان شروط الزرع الفوري التجميلي.",
            step1FeedbackErrorEn = "Check the CBCT notes: intact buccal wall + 4 mm apical bone in an ASA I patient is an ideal immediate candidate.",
            step1FeedbackErrorAr = "راجع معطيات (CBCT): الجدار الشفوي سليم والعظم الذروي كافٍ في مريض سليم، مما يؤهله للزرع الفوري.",
            diameterOptionsMm = listOf(3.0f, 3.5f, 4.1f, 5.0f),
            lengthOptionsMm = listOf(8.5f, 10.0f, 11.5f, 13.0f),
            correctDiameterMm = 3.5f,
            correctLengthMm = 11.5f,
            maxSafeLengthMm = 13.0f,
            oversizedAlertEn = "FACIAL PLATE / NASAL FLOOR ALERT! A 5.0 mm wide implant in a 6.5 mm anterior ridge leaves < 0.75 mm buccal plate, causing severe labial recession and aesthetic failure!",
            oversizedAlertAr = "تحذير حرج — تهديد الصفيحة الشفوية! وضع غرسة بقطر 5.0 mm في عرض 6.5 mm يترك أقل من 0.75 mm دهليزياً، مما يؤدي إلى انحسار لثوي وفشل تجميلي حتمي!",
            undersizedNoteEn = "In #11 with a 6.5 mm ridge, a 3.5 x 11.5 mm tapered implant preserves a >= 2.0 mm buccal jumping gap for xenografting and protects adjacent roots by >= 1.5 mm.",
            undersizedNoteAr = "في القاطعة #11 بعرض 6.5 mm، تحفظ غرسة 3.5 × 11.5 mm فجوة قفز ≥ 2.0 mm للتطعيم وتحمي الجذور المجاورة بـ 1.5 mm.",
            step3PromptEn = "Choose the key surgical execution rule for #11 immediate placement:",
            step3PromptAr = "اختر القاعدة الجراحية الأساسية أثناء الزرع الفوري في #11:",
            step3OptionsEn = listOf(
                "Press implant hard against the thin labial cortical wall",
                "Engage palatal/apical bone (35 Ncm) & pack xenograft into >2.0 mm buccal jumping gap",
                "Use a 5.0 mm cortical bone tap",
                "Leave without soft tissue support"
            ),
            step3OptionsAr = listOf(
                "الضغط بالغرسة على الجدار القشري الشفوي الرقيق",
                "الارتكاز في العظم الحنكي والذروي (35 Ncm) وتطعيم فجوة القفز >2.0 mm بـ (Xenograft)",
                "استخدام Bone Tap بقطر 5.0 mm",
                "ترك المنطقة دون دعم للأنسجة الرخوة"
            ),
            step3CorrectIdx = 1,
            step3FeedbackSuccessEn = "Textbook aesthetic implantology! Palatal engagement + grafting the >2 mm jumping gap preserves labial soft-tissue contour.",
            step3FeedbackSuccessAr = "تطبيق نموذجي لطب الزرع التجميلي! الارتكاز الحنكي وتطعيم فجوة القفز يحافظان على البروز اللثوي الطبيعي.",
            step3FeedbackErrorEn = "Never load or press against the thin labial plate in the aesthetic zone—always anchor palatally and graft the jumping gap.",
            step3FeedbackErrorAr = "يُمنع الضغط على الصفيحة الشفوية الرقيقة في المنطقة التجميلية — ارتكز حنكياً وطعّم فجوة القفز دائماً.",
            masteryPoints = 200
        )
    )

    val checklistSections: List<ChecklistSection> = listOf(
        ChecklistSection(
            id = "chk_preop",
            titleEn = "Pre-Op Preparation",
            titleAr = "ما قبل الجراحة (Pre-Op)",
            subtitleEn = "Diagnostics, asepsis & equipment readiness",
            subtitleAr = "التشخيص والتعقيم وجاهزية الأجهزة",
            items = listOf(
                ChecklistItem("pre_1", "Medical & HbA1c / Antiresorptive Review", "مراجعة التاريخ الطبي و (HbA1c) ومضادات الارتشاف", "Screen diabetes (<7% HbA1c), bisphosphonates, anticoagulants, and smoking status.", "تقييم السكري (<7%)، البيسفوسفونات، المميعات، والتدخين.", "ASA I–II"),
                ChecklistItem("pre_2", "CBCT 3D Safety Margin Verification", "التحقق من هوامش الأمان على (CBCT)", "Measure crest width (>=6 mm), IAN clearance (>=2 mm), tooth margin (>=1.5 mm).", "قياس عرض الحافة (≥6 mm)، العصب (≥2 mm)، والسن المجاور (≥1.5 mm).", ">= 2.0 mm"),
                ChecklistItem("pre_3", "Pre-Op Chlorhexidine 0.12% Rinse", "المضمضة بالكلورهيكسيدين 0.12%", "60-second antimicrobial oral rinse immediately prior to sterile draping.", "مضمضة مطهرة لمدة 60 ثانية قبل التغطية الجراحية المعقمة.", "60 sec"),
                ChecklistItem("pre_4", "Physiodispenser & Chilled Saline Setup", "تجهيز جهاز الزرع والمحلول البارد", "Verify 20:1 contra-angle calibration, sterile 0.9% NaCl, and sharp drill kit (<50 uses).", "معايرة قبضة 20:1 ومحلول ملحي معقم 0.9% ومثاقب حادة (<50 استخداماً).", "0.9% NaCl"),
                ChecklistItem("pre_5", "Prosthetic Surgical Guide Try-In", "تجربة الدليل الجراحي (Surgical Guide)", "Confirm seating stability and occlusal window clearance before infiltration.", "تأكيد ثبات الدليل الجراحي وخلوه من التداخل الإطباقي قبل التخدير.", "1:1 Fit")
            )
        ),
        ChecklistSection(
            id = "chk_intraop",
            titleEn = "Intra-Op Drilling & Placement",
            titleAr = "أثناء الحفر والغرس (Intra-Op)",
            subtitleEn = "Thermal safety, parallelism & stability",
            subtitleAr = "التحكم الحراري والتوازي والثبات الأولي",
            items = listOf(
                ChecklistItem("intra_1", "Mid-Crestal Full-Thickness Flap", "شريحة منتصف القمة الكاملة (Flap)", "Preserve >= 2.0 mm buccal keratinized tissue; visualize bony crest clearly.", "الحفاظ على ≥ 2.0 mm من اللثة المقرنة وكشف القمة العظمية بوضوح.", ">= 2.0 mm KT"),
                ChecklistItem("intra_2", "Lance & 2.0 mm Pilot + Parallel Pin X-Ray", "المثقاب التوجيهي 2.0 mm + أشعة التوازي", "Confirm 3D axis and apical distance to vital structures before widening.", "تأكيد المحور ثلاثي الأبعاد والبعد عن البنى الحيوية قبل التوسيع.", "800–1200 RPM"),
                ChecklistItem("intra_3", "Sequential Drills with Pumping Irrigation", "الحفر المتسلسل مع التبريد بالضخ", "Decrease RPM as diameter increases (600–800 RPM); keep bone < 47°C.", "خفض السرعة مع ازدياد القطر (600–800 RPM) وإبقاء الحرارة < 47°C.", "< 47°C"),
                ChecklistItem("intra_4", "Tactile Wall Inspection (Depth Gauge)", "فحص الجدران العظمية بمسبار العمق", "Confirm 4 intact bony walls and zero lingual/buccal fenestration.", "التأكد من سلامة الجدران الأربعة وعدم وجود انثقاب دهليزي أو لساني.", "4 Walls"),
                ChecklistItem("intra_5", "Implant Seating & Torque Verification", "إنزال الغرسة والتحقق من العزم", "Insert at 15–25 RPM; target 30–45 Ncm (tap first if D1 > 45 Ncm).", "الإدخال بسرعة 15–25 RPM؛ المستهدف 30–45 Ncm (استخدم Tap في D1).", "30–45 Ncm"),
                ChecklistItem("intra_6", "Tension-Free Monofilament Closure", "خياطة خالية من الشد (Monofilament)", "Place cover screw or healing abutment; suture with 4-0 PTFE without blanching.", "وضع برغي التغطية أو دعامة الشفاء والخياطة بخيط 4-0 PTFE دون شحوب.", "4-0 PTFE")
            )
        ),
        ChecklistSection(
            id = "chk_postop",
            titleEn = "Post-Op & Prosthetic Delivery",
            titleAr = "ما بعد الجراحة والتسليم (Post-Op)",
            subtitleEn = "Osseointegration, scanbody & torque care",
            subtitleAr = "الاندماج العظمي والمجس الرقمي وشد التعويض",
            items = listOf(
                ChecklistItem("post_1", "Post-Op Control Radiograph", "صورة أشعة للمراقبة بعد الغرس", "Verify crestal bone level and vital-structure safety buffer.", "توثيق مستوى العظم القمّي وهوامش الأمان عن العصب والجيب.", "Baseline X-Ray"),
                ChecklistItem("post_2", "Osseointegration Waiting Period", "فترة انتظار الاندماج العظمي", "Mandible / D1–D2: 8–12 weeks; Maxilla / D4 / GBR: 16–24 weeks.", "الفك السفلي D1–D2: 8–12 أسبوعاً | العلوي D4 / GBR: 16–24 أسبوعاً.", "8–24 Wks"),
                ChecklistItem("post_3", "Scanbody / Open-Tray Flush Verification", "التحقق من انطباق (Scanbody / Coping)", "Confirm complete hex engagement clinically and via radiograph prior to capture.", "التحقق سريرياً وشعاعياً من الانطباق التام على السداسي قبل المسح أو الطبعة.", "100% Flush"),
                ChecklistItem("post_4", "Final Crown Passive Fit & Retorque", "الانطباق السلبي وإعادة الشد (Retorque)", "Torque screw to 30–35 Ncm, wait 10 min, retorque, seal with PTFE + composite.", "الشد بعزم 30–35 Ncm، الانتظار 10 دقائق، إعادة الشد ثم الإغلاق بـ PTFE.", "30–35 Ncm"),
                ChecklistItem("post_5", "Cement Check & Occlusal Shimstock", "فحص بقايا الإسمنت والإطباق", "Verify zero subgingival cement residue and light centric contact.", "التأكد من خلو اللثة تماماً من الإسمنت وضبط التماس الإطباقي الخفيف.", "Zero Cement")
            )
        )
    )

    val troubleshootingGuides: List<TroubleshootingGuide> = listOf(
        TroubleshootingGuide(
            id = "tr_spinner",
            scenarioEn = "Lack of Primary Stability ('Spinner' Implant < 15 Ncm)",
            scenarioAr = "انعدام الثبات الأولي — غرسة دوّارة (Spinner Implant < 15 Ncm)",
            urgencyEn = "URGENT",
            urgencyAr = "عاجل (URGENT)",
            isCritical = false,
            immediateActionEn = "Do NOT leave an unstable mobile implant for immediate loading—micro-motion > 150 µm causes fibrous encapsulation.",
            immediateActionAr = "يُمنع التحميل الفوري لغرسة غير ثابتة — الحركة المجهرية > 150 µm تؤدي لتغليف ليفي وفشل الاندماج.",
            stepByStepEn = listOf(
                "1. Reverse out mobile fixture gently at 20 RPM and inspect osteotomy walls.",
                "2. Option A: Step up to the next wider rescue implant if >= 1.5 mm buccal/lingual bone remains.",
                "3. Option B: Deepen osteotomy 1–2 mm (ONLY if >= 2.0 mm IAN/sinus margin remains).",
                "4. Option C: In severely soft D4 bone, graft site and delay placement 12–16 weeks."
            ),
            stepByStepAr = listOf(
                "1. أخرج الغرسة الدوارة بلطف بالعكس (20 RPM) وافحص جدران الحفرة.",
                "2. الخيار أ: التبديل إلى غرسة إنقاذ أعرض (Rescue Implant) إذا تبقى ≥ 1.5 mm عظم دهليزي ولساني.",
                "3. الخيار ب: تعميق الحفرة 1–2 mm (فقط إذا بقي هامش ≥ 2.0 mm عن العصب/الجيب).",
                "4. الخيار ج: في عظم D4 الرخو الشديد، طعم الموقع وأجّل الزرع 12–16 أسبوعاً."
            ),
            preventionRuleEn = "Under-size the final shaping drill in D3/D4 bone and skip bone tapping outside true D1 bone.",
            preventionRuleAr = "قلّص قطر المثقاب الأخير في عظم D3/D4 وتجنب استخدام (Bone Tap) خارج عظم D1 الكثيف."
        ),
        TroubleshootingGuide(
            id = "tr_sinus_perf",
            scenarioEn = "Schneiderian Membrane Perforation During Sinus Lift",
            scenarioAr = "انثقاب غشاء شنايدر (Schneiderian Perforation) أثناء رفع الجيب",
            urgencyEn = "CRITICAL",
            urgencyAr = "حرج (CRITICAL)",
            isCritical = true,
            immediateActionEn = "STOP irrigation and suction directly over the perforation immediately to prevent graft displacement.",
            immediateActionAr = "أوقف التبريد والشفط المباشر فوق منطقة الانثقاب فوراً لمنع تسرب الطعم العظمي إلى داخل الجيب الفكي.",
            stepByStepEn = listOf(
                "1. Small (< 2 mm): Membrane often folds onto itself; place folded resorbable collagen sponge.",
                "2. Medium (2–5 mm): Enlarge lateral bony window to relieve tension and drape a stiff collagen membrane.",
                "3. Large (> 5 mm): Abort grafting/implant placement, close flap, prescribe sinus precautions, re-enter in 3–4 months."
            ),
            stepByStepAr = listOf(
                "1. انثقاب صغير (< 2 mm): غالباً ينطوي الغشاء على نفسه؛ ضع إسفنجة أو غشاء كولاجين ممتص.",
                "2. انثقاب متوسط (2–5 mm): وسّع النافذة العظمية لتخفيف الشد وغطِّ التمزق بغشاء كولاجين متماسك مثبت بمسامير.",
                "3. انثقاب كبير (> 5 mm): أوقف التطعيم والغرس، أغلق الشريحة، وأعطِ تعليمات الجيب الفكي مع إعادة الدخول بعد 3–4 أشهر."
            ),
            preventionRuleEn = "Inspect CBCT for thin (<1 mm) membranes and Underwood septa; keep curettes flat against bone.",
            preventionRuleAr = "افحص سماكة الغشاء والحواجز العظمية (Septa) على CBCT وأبقِ المجارف ملاصقة للعظم تماماً."
        ),
        TroubleshootingGuide(
            id = "tr_floor_bleed",
            scenarioEn = "Floor of Mouth Bleeding / Lingual Cortex Perforation",
            scenarioAr = "نزيف قاع الفم / اختراق الصفيحة اللسانية (Floor-of-Mouth Hematoma)",
            urgencyEn = "CRITICAL",
            urgencyAr = "طوارئ قصوى (CRITICAL)",
            isCritical = true,
            immediateActionEn = "Apply immediate bimanual firm digital compression (intraoral lingual + extraoral submental) for >= 10–15 minutes.",
            immediateActionAr = "طبّق ضغطاً يدوياً مزدوجاً محكماً فوراً (إصبع داخل الفم على الجهة اللسانية وإصبع تحت الذقن) لمدة 10–15 دقيقة متواصلة.",
            stepByStepEn = listOf(
                "1. Remove drill/implant and inspect lingual perforation under suction and illumination.",
                "2. Apply sustained bimanual compression + topical hemostatic agent.",
                "3. Monitor tongue elevation, swallowing, speech, and airway patency continuously.",
                "4. If expanding hematoma elevates the tongue or causes stridor, activate emergency EMS immediately."
            ),
            stepByStepAr = listOf(
                "1. أزل المثقاب فوراً وعاين موقع الاختراق اللساني تحت إضاءة قوية.",
                "2. حافظ على الضغط المزدوج مع وضع مرقئات موضعية (Oxidized Cellulose).",
                "3. راقب ارتفاع اللسان والبلع والنطق ومجرى التنفس باستمرار.",
                "4. عند توسع الورم الدموي أو ارتفاع اللسان أو ضيق التنفس، حوّل المريض للإسعاف الفوري لتأمين مجرى الهواء."
            ),
            preventionRuleEn = "Palpate lingual concavity before surgery and verify CBCT buccolingual angulation.",
            preventionRuleAr = "جس التقعر اللساني سريرياً قبل الجراحة وتحقق من المحور الدهليزي اللساني على (CBCT)."
        ),
        TroubleshootingGuide(
            id = "tr_ian_drop",
            scenarioEn = "Drill Drop / Suspected IAN Canal Intrusion",
            scenarioAr = "هبوط مفاجئ للمثقاب / الاشتباه باختراق قناة العصب (IAN)",
            urgencyEn = "CRITICAL",
            urgencyAr = "حرج (CRITICAL)",
            isCritical = true,
            immediateActionEn = "Stop drilling immediately, irrigate gently, and verify depth on an intraoperative radiograph with a depth gauge.",
            immediateActionAr = "أوقف الحفر فوراً واغسل بلطف والتقط صورة أشعة فورية مع مسبار العمق لتحديد المسافة المتبقية عن القناة.",
            stepByStepEn = listOf(
                "1. If osteotomy encroached < 2 mm from IAN: Place shorter implant leaving >= 2.0 mm buffer—NEVER push into canal.",
                "2. If post-op paresthesia occurs with implant touching canal: Remove/back out implant within 24–36 hours.",
                "3. Initiate corticosteroid taper per protocol and document baseline neurosensory mapping."
            ),
            stepByStepAr = listOf(
                "1. إذا اقترب الحفر لأقل من 2 mm: استخدم غرسة أقصر تحافظ على هامش 2.0 mm — لا تدفع الغرسة نحو القناة أبداً.",
                "2. عند حدوث خدر (Paresthesia) بعد الجراحة مع تماس شعاعي: أخرج الغرسة أو ارفعها خلال 24–36 ساعة.",
                "3. ابدأ ببروتوكول الستيروئيدات القشرية ووثّق خريطة الحس العصبي."
            ),
            preventionRuleEn = "Account for the 0.5–1.0 mm drill tip Y-dimension and use physical drill depth stops.",
            preventionRuleAr = "احتسب رأس المثقاب المخروطي (Y-Dimension) واستخدم مصدات العمق الميكانيكية (Drill Stops)."
        ),
        TroubleshootingGuide(
            id = "tr_stripped_hex",
            scenarioEn = "Over-Torque (> 50 Ncm) or Stripped Internal Driver",
            scenarioAr = "فرط العزم (> 50 Ncm) أو تآكل السداسي الداخلي للغرسة",
            urgencyEn = "URGENT",
            urgencyAr = "عاجل (URGENT)",
            isCritical = false,
            immediateActionEn = "Stop applying clockwise force immediately to prevent cold-welding or cortical fracture.",
            immediateActionAr = "أوقف التدوير باتجاه عقارب الساعة فوراً لتجنب انحشار الغرسة أو كسر العظم القشري أو انكسار المفك.",
            stepByStepEn = listOf(
                "1. Reverse fixture out half to one full turn at 15–20 RPM.",
                "2. If torque stays > 45 Ncm prematurely in D1 bone, remove fixture, irrigate, and tap cortical bone.",
                "3. If internal hex rounds out, use manufacturer's reverse-thread retrieval tool immediately."
            ),
            stepByStepAr = listOf(
                "1. تراجع بالغرسة نصف لفة إلى لفة كاملة بسرعة 15–20 RPM.",
                "2. إذا بقي العزم > 45 Ncm مبكراً في عظم D1، أخرج الغرسة واغسل واستخدم (Bone Tap).",
                "3. إذا تآكل السداسي الداخلي، استخدم أداة الاستخراج العكسية الخاصة بالنظام فوراً."
            ),
            preventionRuleEn = "Set motor auto-stop at 45 Ncm and always bone-tap dense D1 mandibular bone.",
            preventionRuleAr = "اضبط التوقف التلقائي للمحرك عند 45 Ncm واستخدم (Bone Tap) دائماً في عظم D1 الكثيف."
        )
    )
}
