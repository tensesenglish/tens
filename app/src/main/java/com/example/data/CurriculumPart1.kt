package com.example.data

import com.example.model.GrammarRuleItem
import com.example.model.Lesson
import com.example.model.LessonContent
import com.example.model.QuizQuestion
import com.example.model.SectionCategory
import com.example.model.SectionInfo
import com.example.model.TenseChartRow
import com.example.model.TenseMainBranch
import com.example.model.TenseSubTypeNode

object CurriculumPart1 {

    val sections: List<SectionInfo> = listOf(
        SectionInfo(
            category = SectionCategory.INTRODUCTION,
            englishTitle = "Introduction",
            hindiTitle = "परिचय और टेंस चार्ट",
            descriptionHindi = "टेंस की परिभाषा, 12 प्रकार का ट्री चार्ट और मास्टर टेबल",
            lessonCount = 2
        ),
        SectionInfo(
            category = SectionCategory.PRESENT,
            englishTitle = "Present Tense",
            hindiTitle = "वर्तमान काल",
            descriptionHindi = "Simple, Continuous, Perfect और Perfect Continuous",
            lessonCount = 4
        ),
        SectionInfo(
            category = SectionCategory.PAST,
            englishTitle = "Past Tense",
            hindiTitle = "भूतकाल",
            descriptionHindi = "बीते हुए समय के चारों टेंस, नियम और अभ्यास",
            lessonCount = 4
        ),
        SectionInfo(
            category = SectionCategory.FUTURE,
            englishTitle = "Future Tense",
            hindiTitle = "भविष्य काल",
            descriptionHindi = "आने वाले समय के चारों टेंस और उदाहरण",
            lessonCount = 4
        ),
        SectionInfo(
            category = SectionCategory.RULES,
            englishTitle = "Spelling & Grammar Rules",
            hindiTitle = "वर्तनी और ग्रामर नियम",
            descriptionHindi = "Verb में S/ES और ING जोड़ने के आसान नियम",
            lessonCount = 2
        )
    )

    val introLessons: List<Lesson> = listOf(
        Lesson(
            id = "intro_tenses",
            numberInSection = 1,
            category = SectionCategory.INTRODUCTION,
            englishTitle = "Tenses: Definition & Types",
            hindiTitle = "टेंस की परिभाषा और प्रकार",
            shortSummaryHindi = "काल (Tense) क्या है और इसके 12 भाग कैसे बनते हैं?",
            content = LessonContent.IntroTreeContent(
                definitionTitleHindi = "Tense (काल) क्या होता है?",
                definitionBodyHindi = "Tense का अर्थ 'समय' या 'काल' होता है। English Grammar में Tense हमें यह बताता है कि कोई कार्य (Action) किस समय में हुआ है — अभी हो रहा है (वर्तमान), पहले हो चुका है (भूतकाल), या आने वाले समय में होगा (भविष्य)। साथ ही यह काम की स्थिति (अधूरा, पूरा या लगातार जारी) भी दिखाता है।",
                keyPointHindi = "मुख्य सूत्र: 3 मुख्य काल × 4 उप-भाग = कुल 12 Tenses",
                branches = listOf(
                    TenseMainBranch(
                        category = SectionCategory.PRESENT,
                        nameEnglish = "1. Present Tense",
                        nameHindi = "वर्तमान काल (अभी का समय)",
                        timeHintHindi = "पहचान: है, हैं, हूँ, हो",
                        subTypes = listOf(
                            TenseSubTypeNode("Simple / Indefinite", "सामान्य वर्तमान", "He plays.", "वह खेलता है।"),
                            TenseSubTypeNode("Continuous", "अपूर्ण वर्तमान", "He is playing.", "वह खेल रहा है।"),
                            TenseSubTypeNode("Perfect", "पूर्ण वर्तमान", "He has played.", "वह खेल चुका है।"),
                            TenseSubTypeNode("Perfect Continuous", "पूर्ण निरंतर", "He has been playing.", "वह सुबह से खेल रहा है।")
                        )
                    ),
                    TenseMainBranch(
                        category = SectionCategory.PAST,
                        nameEnglish = "2. Past Tense",
                        nameHindi = "भूतकाल (बीता हुआ समय)",
                        timeHintHindi = "पहचान: था, थी, थे, आ/ई/ए",
                        subTypes = listOf(
                            TenseSubTypeNode("Simple / Indefinite", "सामान्य भूतकाल", "He played.", "उसने खेला / वह खेलता था।"),
                            TenseSubTypeNode("Continuous", "अपूर्ण भूतकाल", "He was playing.", "वह खेल रहा था।"),
                            TenseSubTypeNode("Perfect", "पूर्ण भूतकाल", "He had played.", "वह खेल चुका था।"),
                            TenseSubTypeNode("Perfect Continuous", "पूर्ण निरंतर भूतकाल", "He had been playing.", "वह दो घंटे से खेल रहा था।")
                        )
                    ),
                    TenseMainBranch(
                        category = SectionCategory.FUTURE,
                        nameEnglish = "3. Future Tense",
                        nameHindi = "भविष्य काल (आने वाला समय)",
                        timeHintHindi = "पहचान: गा, गी, गे",
                        subTypes = listOf(
                            TenseSubTypeNode("Simple / Indefinite", "सामान्य भविष्य", "He will play.", "वह खेलेगा।"),
                            TenseSubTypeNode("Continuous", "अपूर्ण भविष्य", "He will be playing.", "वह खेल रहा होगा।"),
                            TenseSubTypeNode("Perfect", "पूर्ण भविष्य", "He will have played.", "वह खेल चुका होगा।"),
                            TenseSubTypeNode("Perfect Continuous", "पूर्ण निरंतर भविष्य", "He will have been playing.", "वह सुबह से खेल रहा होगा।")
                        )
                    )
                )
            )
        ),
        Lesson(
            id = "intro_chart",
            numberInSection = 2,
            category = SectionCategory.INTRODUCTION,
            englishTitle = "Master Tense Chart",
            hindiTitle = "टेंस चार्ट (सभी 12 टेंस एक साथ)",
            shortSummaryHindi = "सभी 12 टेंस की पहचान, Helping Verb और Verb Form की पूरी तालिका",
            content = LessonContent.TenseChartContent(
                introNoteHindi = "नीचे दी गई तालिका में सभी 12 Tenses को रंगों के अनुसार बांटा गया है। दाएं-बाएं स्क्रॉल करके पूरा चार्ट आसानी से पढ़ें।",
                rows = listOf(
                    TenseChartRow(
                        category = SectionCategory.PRESENT,
                        tenseName = "Simple Present",
                        tenseHindi = "सामान्य वर्तमान",
                        pehchanHindi = "ता है, ती है, ते हैं",
                        helpingVerb = "Do / Does (Neg/Int में)",
                        mainVerb = "V1 (+ s/es)",
                        exampleEnglish = "She writes a letter.",
                        exampleHindi = "वह एक पत्र लिखती है।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.PRESENT,
                        tenseName = "Present Continuous",
                        tenseHindi = "अपूर्ण वर्तमान",
                        pehchanHindi = "रहा है, रही है, रहे हैं",
                        helpingVerb = "is / am / are",
                        mainVerb = "V1 + ing",
                        exampleEnglish = "She is writing a letter.",
                        exampleHindi = "वह एक पत्र लिख रही है।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.PRESENT,
                        tenseName = "Present Perfect",
                        tenseHindi = "पूर्ण वर्तमान",
                        pehchanHindi = "चुका है, चुकी है, लिया है",
                        helpingVerb = "has / have",
                        mainVerb = "V3 (Past Participle)",
                        exampleEnglish = "She has written a letter.",
                        exampleHindi = "वह एक पत्र लिख चुकी है।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.PRESENT,
                        tenseName = "Present Perfect Continuous",
                        tenseHindi = "पूर्ण निरंतर वर्तमान",
                        pehchanHindi = "समय से + रहा है, रही है",
                        helpingVerb = "has been / have been",
                        mainVerb = "V1 + ing (+ since/for)",
                        exampleEnglish = "She has been writing since morning.",
                        exampleHindi = "वह सुबह से लिख रही है।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.PAST,
                        tenseName = "Simple Past",
                        tenseHindi = "सामान्य भूतकाल",
                        pehchanHindi = "आ, ई, ए / ता था, ती थी",
                        helpingVerb = "Did (Neg/Int में)",
                        mainVerb = "V2 (Aff.) / V1 (Neg/Int)",
                        exampleEnglish = "She wrote a letter.",
                        exampleHindi = "उसने एक पत्र लिखा।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.PAST,
                        tenseName = "Past Continuous",
                        tenseHindi = "अपूर्ण भूतकाल",
                        pehchanHindi = "रहा था, रही थी, रहे थे",
                        helpingVerb = "was / were",
                        mainVerb = "V1 + ing",
                        exampleEnglish = "She was writing a letter.",
                        exampleHindi = "वह एक पत्र लिख रही थी।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.PAST,
                        tenseName = "Past Perfect",
                        tenseHindi = "पूर्ण भूतकाल",
                        pehchanHindi = "चुका था, चुकी थी, लिया था",
                        helpingVerb = "had",
                        mainVerb = "V3 (Past Participle)",
                        exampleEnglish = "She had written a letter.",
                        exampleHindi = "वह एक पत्र लिख चुकी थी।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.PAST,
                        tenseName = "Past Perfect Continuous",
                        tenseHindi = "पूर्ण निरंतर भूतकाल",
                        pehchanHindi = "समय से + रहा था, रही थी",
                        helpingVerb = "had been",
                        mainVerb = "V1 + ing (+ since/for)",
                        exampleEnglish = "She had been writing for an hour.",
                        exampleHindi = "वह एक घंटे से लिख रही थी।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.FUTURE,
                        tenseName = "Simple Future",
                        tenseHindi = "सामान्य भविष्य",
                        pehchanHindi = "गा, गी, गे",
                        helpingVerb = "will / shall",
                        mainVerb = "V1 (Base Form)",
                        exampleEnglish = "She will write a letter.",
                        exampleHindi = "वह एक पत्र लिखेगी।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.FUTURE,
                        tenseName = "Future Continuous",
                        tenseHindi = "अपूर्ण भविष्य",
                        pehchanHindi = "रहा होगा, रही होगी, रहे होंगे",
                        helpingVerb = "will be / shall be",
                        mainVerb = "V1 + ing",
                        exampleEnglish = "She will be writing a letter.",
                        exampleHindi = "वह एक पत्र लिख रही होगी।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.FUTURE,
                        tenseName = "Future Perfect",
                        tenseHindi = "पूर्ण भविष्य",
                        pehchanHindi = "चुका होगा, चुकी होगी, लिया होगा",
                        helpingVerb = "will have / shall have",
                        mainVerb = "V3 (Past Participle)",
                        exampleEnglish = "She will have written a letter.",
                        exampleHindi = "वह एक पत्र लिख चुकी होगी।"
                    ),
                    TenseChartRow(
                        category = SectionCategory.FUTURE,
                        tenseName = "Future Perfect Continuous",
                        tenseHindi = "पूर्ण निरंतर भविष्य",
                        pehchanHindi = "समय से + रहा होगा, रही होगी",
                        helpingVerb = "will have been",
                        mainVerb = "V1 + ing (+ since/for)",
                        exampleEnglish = "She will have been writing for 2 hours.",
                        exampleHindi = "वह दो घंटे से लिख रही होगी।"
                    )
                )
            )
        )
    )

    val rulesLessons: List<Lesson> = listOf(
        Lesson(
            id = "rules_s_es",
            numberInSection = 1,
            category = SectionCategory.RULES,
            englishTitle = "Rules for Adding S / ES",
            hindiTitle = "S / ES जोड़ने के नियम",
            shortSummaryHindi = "Simple Present Tense में He, She, It के साथ S या ES कब लगाएं?",
            content = LessonContent.RulesLessonContent(
                introHindi = "Simple Present Tense के सकारात्मक (Affirmative) वाक्यों में जब कर्ता (Subject) एकवचन (He, She, It, या किसी का नाम) हो, तो मुख्य क्रिया (V1) के अंत में 's' या 'es' जोड़ा जाता है। नीचे इसके 4 सरल नियम दिए गए हैं:",
                rules = listOf(
                    GrammarRuleItem(
                        ruleNumber = 1,
                        titleHindi = "अंत में o, s, ss, sh, ch, x, या z होने पर 'es' जोड़ें",
                        explanationHindi = "यदि किसी Verb का अंतिम अक्षर o, s, ss, sh, ch, x या z हो, तो उसके अंत में 'es' लगाया जाता है।",
                        patternHighlight = "Verb ending in (o, s, ss, sh, ch, x, z) + es",
                        examples = listOf(
                            "go → goes" to "वह स्कूल जाता है (He goes to school.)",
                            "watch → watches" to "वह टीवी देखती है (She watches TV.)",
                            "wash → washes" to "राम कपड़े धोता है (Ram washes clothes.)",
                            "fix → fixes" to "वह गाड़ी ठीक करता है (He fixes the car.)",
                            "pass → passes" to "वह परीक्षा पास करती है (She passes the exam.)"
                        )
                    ),
                    GrammarRuleItem(
                        ruleNumber = 2,
                        titleHindi = "अंत में Consonant + y होने पर 'y' हटाकर 'ies' लगाएं",
                        explanationHindi = "यदि Verb के अंत में 'y' हो और उससे ठीक पहले कोई व्यंजन (Consonant: b, c, d, f, g, l, r आदि) हो, तो 'y' को हटाकर 'ies' लगाते हैं।",
                        patternHighlight = "Consonant + y → हटाएं y + ies",
                        examples = listOf(
                            "fly → flies" to "पक्षी उड़ता है (A bird flies.)",
                            "cry → cries" to "बच्चा रोता है (The baby cries.)",
                            "study → studies" to "रोहन पढ़ाई करता है (Rohan studies.)",
                            "try → tries" to "वह कोशिश करती है (She tries.)"
                        )
                    ),
                    GrammarRuleItem(
                        ruleNumber = 3,
                        titleHindi = "अंत में Vowel + y होने पर केवल 's' जोड़ें",
                        explanationHindi = "यदि Verb के अंत में 'y' हो और उससे ठीक पहले कोई स्वर (Vowel: a, e, i, o, u) हो, तो 'y' नहीं हटाते—सीधे 's' जोड़ते हैं।",
                        patternHighlight = "Vowel (a,e,i,o,u) + y → केवल + s",
                        examples = listOf(
                            "play → plays" to "अमित क्रिकेट खेलता है (Amit plays cricket.)",
                            "buy → buys" to "माँ फल खरीदती है (Mother buys fruits.)",
                            "say → says" to "वह सच कहता है (He says the truth.)",
                            "enjoy → enjoys" to "वह संगीत का आनंद लेती है (She enjoys music.)"
                        )
                    ),
                    GrammarRuleItem(
                        ruleNumber = 4,
                        titleHindi = "बाकी सभी Verbs के साथ केवल 's' लगाएं",
                        explanationHindi = "उपरोक्त नियमों के अलावा बाकी लगभग सभी सामान्य क्रियाओं के अंत में केवल 's' लगाया जाता है।",
                        patternHighlight = "All other verbs + s",
                        examples = listOf(
                            "read → reads" to "वह किताब पढ़ता है (He reads a book.)",
                            "write → writes" to "नेहा पत्र लिखती है (Neha writes a letter.)",
                            "eat → eats" to "गाय घास खाती है (The cow eats grass.)",
                            "sleep → sleeps" to "बच्चा जल्दी सोता है (The child sleeps early.)"
                        )
                    )
                ),
                summaryTipHindi = "याद रखें: Negative (does not) और Interrogative (Does...?) वाक्यों में Verb से s/es हट जाता है और केवल V1 का उपयोग होता है!",
                quiz = listOf(
                    QuizQuestion(
                        id = "q_ses_1",
                        questionHindi = "'She _____ (teach) English.' के लिए सही विकल्प चुनें:",
                        questionEnglish = "Choose the correct verb form for 'teach' with 'She':",
                        options = listOf("teachs", "teaches", "teachies"),
                        correctIndex = 1,
                        explanationHindi = "'teach' के अंत में 'ch' है, इसलिए नियम 1 के अनुसार 'es' जुड़ेगा → teaches।"
                    ),
                    QuizQuestion(
                        id = "q_ses_2",
                        questionHindi = "'The boy _____ (try) very hard.' में सही शब्द क्या होगा?",
                        questionEnglish = "Fill in the blank: The boy _____ very hard.",
                        options = listOf("trys", "tryes", "tries"),
                        correctIndex = 2,
                        explanationHindi = "'try' में 'y' से पहले Consonant 'r' है, इसलिए 'y' हटाकर 'ies' लगेगा → tries।"
                    )
                )
            )
        ),
        Lesson(
            id = "rules_ing",
            numberInSection = 2,
            category = SectionCategory.RULES,
            englishTitle = "Rules for Adding ING",
            hindiTitle = "Verb में ING लगाने के नियम",
            shortSummaryHindi = "Continuous Tenses में V1 + ing बनाते समय स्पेलिंग के महत्वपूर्ण नियम",
            content = LessonContent.RulesLessonContent(
                introHindi = "सभी Continuous और Perfect Continuous Tenses में Verb की पहली फॉर्म (V1) के साथ '-ing' जोड़ा जाता है। सही अंग्रेजी स्पेलिंग लिखने के लिए ये 5 आसान नियम जरूर सीखें:",
                rules = listOf(
                    GrammarRuleItem(
                        ruleNumber = 1,
                        titleHindi = "अंत में 'e' हो तो 'e' हटाकर 'ing' लगाएं",
                        explanationHindi = "यदि Verb के अंत में एक silent 'e' आता है, तो 'ing' जोड़ते समय अंतिम 'e' को हटा देते हैं। (अपवाद: be → being, see → seeing)",
                        patternHighlight = "Verb ending in -e → हटाएं e + ing",
                        examples = listOf(
                            "make → making" to "बनाना (She is making tea.)",
                            "write → writing" to "लिखना (He is writing a story.)",
                            "come → coming" to "आना (They are coming home.)",
                            "dance → dancing" to "नाचना (Riya is dancing.)"
                        )
                    ),
                    GrammarRuleItem(
                        ruleNumber = 2,
                        titleHindi = "अंत में 'ie' होने पर 'ie' को 'y' में बदलकर 'ing' जोड़ें",
                        explanationHindi = "यदि Verb के अंत में 'ie' हो, तो पहले 'ie' को हटाकर 'y' लिखते हैं और फिर 'ing' लगाते हैं।",
                        patternHighlight = "Verb ending in -ie → y + ing",
                        examples = listOf(
                            "lie → lying" to "झूठ बोलना / लेटना (He is lying.)",
                            "die → dying" to "मरना (The plant is dying.)",
                            "tie → tying" to "बांधना (She is tying her shoelaces.)"
                        )
                    ),
                    GrammarRuleItem(
                        ruleNumber = 3,
                        titleHindi = "छोटे शब्द के अंत में CVC (व्यंजन + स्वर + व्यंजन) हो तो अंतिम अक्षर Double करें",
                        explanationHindi = "यदि एक-syllable शब्द के अंत में एक Vowel (a, e, i, o, u) और उसके बाद एक Consonant हो, तो अंतिम Consonant को दो बार (double) लिखकर 'ing' जोड़ते हैं। (नोट: w, x, y को double नहीं करते।)",
                        patternHighlight = "Consonant + Single Vowel + Consonant → Double last letter + ing",
                        examples = listOf(
                            "run → running" to "दौड़ना (He is running fast.)",
                            "sit → sitting" to "बैठना (We are sitting here.)",
                            "stop → stopping" to "रुकना (The train is stopping.)",
                            "swim → swimming" to "तैरना (Boys are swimming.)"
                        )
                    ),
                    GrammarRuleItem(
                        ruleNumber = 4,
                        titleHindi = "अंतिम अक्षर से पहले दो Vowels हों या अंत में w, x, y हो तो Double न करें",
                        explanationHindi = "यदि अंतिम व्यंजन से पहले दो स्वर (जैसे ea, ee, oo) हों या अंत में w, x, y आए, तो अक्षर double नहीं होता—सीधे 'ing' जोड़ते हैं।",
                        patternHighlight = "Double Vowel + Consonant / (w, x, y) → सीधे + ing",
                        examples = listOf(
                            "read → reading" to "पढ़ना (ea दो स्वर हैं)",
                            "sleep → sleeping" to "सोना (ee दो स्वर हैं)",
                            "play → playing" to "खेलना (अंत में y है)",
                            "grow → growing" to "बढ़ना (अंत में w है)"
                        )
                    ),
                    GrammarRuleItem(
                        ruleNumber = 5,
                        titleHindi = "अंत में 'ee' या 'y' होने पर सीधे 'ing' जोड़ें",
                        explanationHindi = "जिन क्रियाओं के अंत में 'ee' या 'y' हो, उनमें कोई बदलाव किए बिना सीधे 'ing' लगाया जाता है।",
                        patternHighlight = "Verb ending in -ee or -y → सीधे + ing",
                        examples = listOf(
                            "see → seeing" to "देखना (I am seeing the view.)",
                            "agree → agreeing" to "सहमत होना (He is agreeing.)",
                            "fly → flying" to "उड़ना (Birds are flying.)",
                            "study → studying" to "पढ़ाई करना (She is studying.)"
                        )
                    )
                ),
                summaryTipHindi = "विशेष ध्यान दें: 'study + ing = studying' होता है, यहां 'y' को हटाया नहीं जाता है!",
                quiz = listOf(
                    QuizQuestion(
                        id = "q_ing_1",
                        questionHindi = "'write' में '-ing' जोड़ने पर सही स्पेलिंग क्या बनेगी?",
                        questionEnglish = "Choose the correct '-ing' form of 'write':",
                        options = listOf("writeing", "writing", "writting"),
                        correctIndex = 1,
                        explanationHindi = "'write' के अंत में 'e' है, इसलिए नियम 1 के अनुसार 'e' हटाकर 'ing' जुड़ेगा → writing।"
                    ),
                    QuizQuestion(
                        id = "q_ing_2",
                        questionHindi = "'run' का सही '-ing' रूप चुनें:",
                        questionEnglish = "Choose the correct '-ing' form of 'run':",
                        options = listOf("runing", "running", "runying"),
                        correctIndex = 1,
                        explanationHindi = "'run' में CVC पैटर्न (r-u-n) है, इसलिए अंतिम 'n' double होकर 'running' बनेगा।"
                    )
                )
            )
        )
    )
}
