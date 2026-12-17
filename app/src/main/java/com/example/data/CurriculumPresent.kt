package com.example.data

import com.example.model.ExampleItem
import com.example.model.FormulaItem
import com.example.model.FormulaType
import com.example.model.Lesson
import com.example.model.LessonContent
import com.example.model.QuizQuestion
import com.example.model.SectionCategory

object CurriculumPresent {

    val lessons: List<Lesson> = listOf(
        Lesson(
            id = "present_simple",
            numberInSection = 1,
            category = SectionCategory.PRESENT,
            englishTitle = "Simple Present Tense",
            hindiTitle = "सामान्य वर्तमान काल",
            shortSummaryHindi = "रोजमर्रा की आदतें, सार्वभौमिक सत्य और दिनचर्या",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'ता है', 'ती है', 'ते हैं', 'ता हूँ', 'ती हूँ' आदि शब्द आते हैं। इसका प्रयोग आदत (habit), दिनचर्या और सत्य बातों के लिए होता है।",
                pehchanExamplesHindi = listOf("ता है", "ती है", "ते हैं", "ता हूँ"),
                helpingVerbSummary = "Do (I, We, You, They, Plural) / Does (He, She, It, Name) — केवल Negative और Interrogative में",
                mainVerbSummary = "V1 (Affirmative में He/She/It के साथ s/es जुड़ता है)",
                usageTipHindi = "ध्यान दें: 'Do' या 'Does' लगते ही मुख्य क्रिया (Verb) में से s या es हट जाता है।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + V1 (+ s/es) + Object",
                        hindiNote = "He, She, It, एकवचन नाम के साथ V1 में s/es लगाएं; I, You, We, They के साथ केवल V1।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + do / does + not + V1 + Object",
                        hindiNote = "He/She/It के साथ does not और बाकी के साथ do not लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Do / Does + Subject + V1 + Object + ?",
                        hindiNote = "क्या से शुरू होने वाले प्रश्नों में Do/Does सबसे आगे आता है।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Do / Does + Subject + not + V1 + Object + ?",
                        hindiNote = "प्रश्न में 'नहीं' होने पर Subject के ठीक बाद 'not' लगाएं।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह रोज़ सुबह स्कूल जाता है।", "He goes to school every morning.", listOf("goes")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "मैं प्रतिदिन अंग्रेजी का अभ्यास करता हूँ।", "I practice English every day.", listOf("practice")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "सूरज पूर्व दिशा में उगता है।", "The sun rises in the east.", listOf("rises")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "बच्चे शाम को पार्क में खेलते हैं।", "Children play in the park in the evening.", listOf("play")),

                    ExampleItem(FormulaType.NEGATIVE, "वह झूठ नहीं बोलती है।", "She does not tell a lie.", listOf("does not tell")),
                    ExampleItem(FormulaType.NEGATIVE, "हम रात को देर तक नहीं जागते हैं।", "We do not stay up late at night.", listOf("do not stay")),
                    ExampleItem(FormulaType.NEGATIVE, "राहुल चाय नहीं पीता है।", "Rahul does not drink tea.", listOf("does not drink")),
                    ExampleItem(FormulaType.NEGATIVE, "वे यहां नहीं रहते हैं।", "They do not live here.", listOf("do not live")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या आप रोज़ किताब पढ़ते हैं?", "Do you read a book every day?", listOf("Do", "read")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वह मधुर गाना गाती है?", "Does she sing a sweet song?", listOf("Does", "sing")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वे क्रिकेट खेलते हैं?", "Do they play cricket?", listOf("Do", "play")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या बारिश मौसम को ठंडा करती है?", "Does rain cool the weather?", listOf("Does", "cool")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह अपना काम समय पर नहीं करता है?", "Does he not do his work on time?", listOf("Does", "not do")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुम सुबह जल्दी नहीं उठते हो?", "Do you not wake up early in the morning?", listOf("Do", "not wake")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या प्रिया रोज़ मंदिर नहीं जाती है?", "Does Priya not go to the temple daily?", listOf("Does", "not go")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वे हमारी मदद नहीं करते हैं?", "Do they not help us?", listOf("Do", "not help"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_pres_sim_1",
                        questionHindi = "'वह रोज़ दूध पीती है।' का सही अनुवाद क्या है?",
                        questionEnglish = "Translate: वह रोज़ दूध पीती है।",
                        options = listOf("She drink milk daily.", "She drinks milk daily.", "She is drink milk daily."),
                        correctIndex = 1,
                        explanationHindi = "'She' एकवचन (Singular) है, इसलिए Simple Present में verb 'drink' के साथ 's' लगेगा → drinks।"
                    ),
                    QuizQuestion(
                        id = "q_pres_sim_2",
                        questionHindi = "'क्या रोहन स्कूल नहीं जाता है?' का सही अंग्रेजी वाक्य चुनें:",
                        questionEnglish = "Choose the correct Interrogative-Negative sentence:",
                        options = listOf("Does Rohan not go to school?", "Do Rohan not goes to school?", "Does Rohan not goes to school?"),
                        correctIndex = 0,
                        explanationHindi = "'Rohan' के साथ 'Does' आता है और Does लगने पर मुख्य क्रिया V1 ('go') ही रहती है।"
                    )
                )
            )
        ),
        Lesson(
            id = "present_continuous",
            numberInSection = 2,
            category = SectionCategory.PRESENT,
            englishTitle = "Present Continuous Tense",
            hindiTitle = "अपूर्ण वर्तमान काल",
            shortSummaryHindi = "जो काम बोलते समय अभी लगातार चल रहा है",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'रहा है', 'रही है', 'रहे हैं', 'रहा हूँ', 'रही हूँ' आदि आता है। इससे पता चलता है कि कार्य अभी जारी है और पूरा नहीं हुआ है।",
                pehchanExamplesHindi = listOf("रहा है", "रही है", "रहे हैं", "रहा हूँ"),
                helpingVerbSummary = "is (He, She, It, Name) • am (I) • are (You, We, They, Plural)",
                mainVerbSummary = "V1 + ing (Present Participle)",
                usageTipHindi = "ध्यान दें: 'I' के साथ हमेशा 'am' और बहुवचन (You, We, They) के साथ 'are' प्रयोग होता है।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + is / am / are + V1 + ing + Object",
                        hindiNote = "Subject के अनुसार is/am/are चुनें और Verb में ing लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + is / am / are + not + V1 + ing + Object",
                        hindiNote = "Helping Verb (is/am/are) के ठीक बाद 'not' जोड़ें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Is / Am / Are + Subject + V1 + ing + Object + ?",
                        hindiNote = "Is, Am, या Are को वाक्य की शुरुआत में रखें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Is / Am / Are + Subject + not + V1 + ing + Object + ?",
                        hindiNote = "Subject के बाद 'not' और फिर V1 + ing लिखें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "मैं अभी एक पत्र लिख रहा हूँ।", "I am writing a letter right now.", listOf("am writing")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह रसोई में खाना बना रही है।", "She is cooking food in the kitchen.", listOf("is cooking")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "लड़के मैदान में फुटबॉल खेल रहे हैं।", "The boys are playing football in the ground.", listOf("are playing")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "बाहर तेज़ बारिश हो रही है।", "It is raining heavily outside.", listOf("is raining")),

                    ExampleItem(FormulaType.NEGATIVE, "हम आज बाज़ार नहीं जा रहे हैं।", "We are not going to the market today.", listOf("are not going")),
                    ExampleItem(FormulaType.NEGATIVE, "वह मेरी बात नहीं सुन रहा है।", "He is not listening to me.", listOf("is not listening")),
                    ExampleItem(FormulaType.NEGATIVE, "मैं अपना समय बर्बाद नहीं कर रहा हूँ।", "I am not wasting my time.", listOf("am not wasting")),
                    ExampleItem(FormulaType.NEGATIVE, "तुम सच नहीं बोल रहे हो।", "You are not telling the truth.", listOf("are not telling")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या तुम अंग्रेजी सीख रहे हो?", "Are you learning English?", listOf("Are", "learning")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या बच्चा कमरे में सो रहा है?", "Is the baby sleeping in the room?", listOf("Is", "sleeping")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या मैं सही काम कर रहा हूँ?", "Am I doing the right thing?", listOf("Am", "doing")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वे दिल्ली आ रहे हैं?", "Are they coming to Delhi?", listOf("Are", "coming")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह आज स्कूल नहीं आ रही है?", "Is she not coming to school today?", listOf("Is", "not coming")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या आप परीक्षा की तैयारी नहीं कर रहे हैं?", "Are you not preparing for the exam?", listOf("Are", "not preparing")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या मैं तुम्हारी मदद नहीं कर रहा हूँ?", "Am I not helping you?", listOf("Am", "not helping")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या किसान खेत में काम नहीं कर रहे हैं?", "Are the farmers not working in the field?", listOf("Are", "not working"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_pres_cont_1",
                        questionHindi = "'वे अभी गाना गा रहे हैं।' का सही अंग्रेजी अनुवाद चुनें:",
                        questionEnglish = "Translate: वे अभी गाना गा रहे हैं।",
                        options = listOf("They is singing a song now.", "They are singing a song now.", "They were singing a song now."),
                        correctIndex = 1,
                        explanationHindi = "'They' बहुवचन है, इसलिए वर्तमान में जारी काम के लिए 'are + V1-ing' का प्रयोग होता है।"
                    ),
                    QuizQuestion(
                        id = "q_pres_cont_2",
                        questionHindi = "रिक्त स्थान भरें: I _____ not _____ TV right now.",
                        questionEnglish = "Fill in the blanks correctly:",
                        options = listOf("is, watching", "am, watching", "are, watch"),
                        correctIndex = 1,
                        explanationHindi = "'I' के साथ हमेशा 'am' और Continuous tense में verb के साथ 'ing' (watching) लगता है।"
                    )
                )
            )
        ),
        Lesson(
            id = "present_perfect",
            numberInSection = 3,
            category = SectionCategory.PRESENT,
            englishTitle = "Present Perfect Tense",
            hindiTitle = "पूर्ण वर्तमान काल",
            shortSummaryHindi = "जो कार्य अभी-अभी या हाल ही में पूरा हो चुका है",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'चुका है', 'चुकी है', 'चुके हैं', 'लिया है', 'दिया है', 'गया है', 'आ है / ई है / ए हैं' आता है। यह बताता है कि काम वर्तमान में पूरा हो गया है।",
                pehchanExamplesHindi = listOf("चुका है", "चुकी है", "लिया है", "गया है"),
                helpingVerbSummary = "Has (He, She, It, Singular) / Have (I, We, You, They, Plural)",
                mainVerbSummary = "V3 (Verb की 3rd Form — Past Participle)",
                usageTipHindi = "ध्यान दें: Present Perfect में हमेशा Verb की तीसरी फॉर्म (V3 जैसे gone, eaten, done, written) लगती है।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + has / have + V3 + Object",
                        hindiNote = "Singular के साथ has और I/We/You/They के साथ have + V3 लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + has / have + not + V3 + Object",
                        hindiNote = "has/have के तुरंत बाद 'not' और फिर V3 जोड़ें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Has / Have + Subject + V3 + Object + ?",
                        hindiNote = "Has या Have को Subject से पहले रखें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Has / Have + Subject + not + V3 + Object + ?",
                        hindiNote = "Subject के बाद 'not' और फिर V3 का प्रयोग करें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "मैंने अपना गृहकार्य पूरा कर लिया है।", "I have completed my homework.", listOf("have completed")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह बाज़ार जा चुकी है।", "She has gone to the market.", listOf("has gone")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "हमने यह फिल्म पहले ही देख ली है।", "We have already watched this movie.", listOf("have", "watched")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "मेहमान घर आ चुके हैं।", "The guests have arrived at home.", listOf("have arrived")),

                    ExampleItem(FormulaType.NEGATIVE, "उसने अभी तक खाना नहीं खाया है।", "He has not eaten food yet.", listOf("has not eaten")),
                    ExampleItem(FormulaType.NEGATIVE, "मैंने आपको पहले कभी नहीं देखा है।", "I have never seen you before.", listOf("have", "seen")),
                    ExampleItem(FormulaType.NEGATIVE, "ट्रेन अभी तक स्टेशन पर नहीं आई है।", "The train has not arrived at the station yet.", listOf("has not arrived")),
                    ExampleItem(FormulaType.NEGATIVE, "उन्होंने पत्र नहीं लिखा है।", "They have not written the letter.", listOf("have not written")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या आपने ताजमहल देखा है?", "Have you seen the Taj Mahal?", listOf("Have", "seen")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या उसने अपनी चाबियाँ ढूंढ ली हैं?", "Has he found his keys?", listOf("Has", "found")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या बारिश रुक चुकी है?", "Has the rain stopped?", listOf("Has", "stopped")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या सभी छात्र कक्षा में आ गए हैं?", "Have all students come to the class?", listOf("Have", "come")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुमने अपना पाठ याद नहीं किया है?", "Have you not memorized your lesson?", listOf("Have", "not memorized")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या सीमा ने फोन नहीं उठाया है?", "Has Seema not answered the phone?", listOf("Has", "not answered")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या उन्होंने फीस जमा नहीं की है?", "Have they not paid the fees?", listOf("Have", "not paid")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या अमन ने नया लैपटॉप नहीं खरीदा है?", "Has Aman not bought a new laptop?", listOf("Has", "not bought"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_pres_perf_1",
                        questionHindi = "'She has _____ (write) a poem.' में सही V3 रूप क्या होगा?",
                        questionEnglish = "Select the correct V3 form to complete the sentence:",
                        options = listOf("wrote", "writing", "written"),
                        correctIndex = 2,
                        explanationHindi = "Present Perfect (has/have) के साथ हमेशा Verb की तीसरी फॉर्म (V3) आती है; write की V3 'written' है।"
                    ),
                    QuizQuestion(
                        id = "q_pres_perf_2",
                        questionHindi = "'क्या तुमने अपना काम पूरा कर लिया है?' का सही अनुवाद चुनें:",
                        questionEnglish = "Translate into Present Perfect:",
                        options = listOf("Did you finished your work?", "Have you finished your work?", "Has you finished your work?"),
                        correctIndex = 1,
                        explanationHindi = "'You' के साथ Present Perfect में 'Have' लगता है और साथ में V3 ('finished') आता है।"
                    )
                )
            )
        ),
        Lesson(
            id = "present_perfect_continuous",
            numberInSection = 4,
            category = SectionCategory.PRESENT,
            englishTitle = "Present Perfect Continuous",
            hindiTitle = "पूर्ण निरंतर वर्तमान काल",
            shortSummaryHindi = "जो कार्य किसी समय से शुरू होकर अभी भी लगातार चल रहा है",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों में काम के शुरू होने का समय दिया होता है और अंत में 'रहा है', 'रही है', 'रहे हैं' आता है (जैसे: सुबह से पढ़ रहा है, दो घंटे से खेल रहे हैं)।",
                pehchanExamplesHindi = listOf("सुबह से... रहा है", "2 घंटे से... रही है", "2020 से... रहे हैं"),
                helpingVerbSummary = "Has been (He, She, It, Name) / Have been (I, We, You, They)",
                mainVerbSummary = "V1 + ing + since (निश्चित समय) / for (अनिश्चित अवधि)",
                usageTipHindi = "Since vs For: निश्चित समय (morning, 5 PM, Monday, 2022) के लिए 'since' और समय की अवधि (2 hours, 3 days, many years) के लिए 'for' लगाएं।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + has/have + been + V1 + ing + Obj + since/for + Time",
                        hindiNote = "Singular के साथ has been और Plural/I/You के साथ have been लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + has/have + not + been + V1 + ing + Obj + since/for + Time",
                        hindiNote = "ध्यान दें: 'not' हमेशा has/have और been के बीच में आता है (has not been)।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Has/Have + Subject + been + V1 + ing + Obj + since/for + Time + ?",
                        hindiNote = "केवल Has/Have आगे आता है, 'been' Subject के बाद ही रहता है।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Has/Have + Subject + not + been + V1 + ing + Obj + since/for + Time + ?",
                        hindiNote = "Subject के बाद 'not been' का प्रयोग करें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह सुबह से किताब पढ़ रही है।", "She has been reading a book since morning.", listOf("has been reading")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "हम तीन घंटे से क्रिकेट खेल रहे हैं।", "We have been playing cricket for three hours.", listOf("have been playing")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "मैं 2021 से इस शहर में रह रहा हूँ।", "I have been living in this city since 2021.", listOf("have been living")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "दो घंटे से लगातार बारिश हो रही है।", "It has been raining continuously for two hours.", listOf("has been raining")),

                    ExampleItem(FormulaType.NEGATIVE, "वह सोमवार से स्कूल नहीं आ रहा है।", "He has not been coming to school since Monday.", listOf("has not been coming")),
                    ExampleItem(FormulaType.NEGATIVE, "बच्चे आधे घंटे से शोर नहीं मचा रहे हैं।", "The children have not been making noise for half an hour.", listOf("have not been making")),
                    ExampleItem(FormulaType.NEGATIVE, "मैं दो दिनों से ऑफिस नहीं जा रहा हूँ।", "I have not been going to the office for two days.", listOf("have not been going")),
                    ExampleItem(FormulaType.NEGATIVE, "वे सुबह से टीवी नहीं देख रहे हैं।", "They have not been watching TV since morning.", listOf("have not been watching")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या आप चार बजे से मेरा इंतज़ार कर रहे हैं?", "Have you been waiting for me since 4 o'clock?", listOf("Have", "been waiting")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या मोहन दो साल से अंग्रेजी सीख रहा है?", "Has Mohan been learning English for two years?", listOf("Has", "been learning")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वह सुबह से खाना बना रही है?", "Has she been cooking food since morning?", listOf("Has", "been cooking")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या मजदूर शाम से काम कर रहे हैं?", "Have the workers been working since evening?", listOf("Have", "been working")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुम तीन दिन से दवा नहीं ले रहे हो?", "Have you not been taking medicine for three days?", listOf("Have", "not been taking")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह सुबह से पढ़ाई नहीं कर रही है?", "Has she not been studying since morning?", listOf("Has", "not been studying")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वे जनवरी से अभ्यास नहीं कर रहे हैं?", "Have they not been practicing since January?", listOf("Have", "not been practicing")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या राजू दो घंटे से सो नहीं रहा है?", "Has Raju not been sleeping for two hours?", listOf("Has", "not been sleeping"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_pres_pc_1",
                        questionHindi = "'He has been working here _____ 2019.' में सही शब्द चुनें:",
                        questionEnglish = "Choose 'since' or 'for':",
                        options = listOf("for", "since", "from"),
                        correctIndex = 1,
                        explanationHindi = "'2019' एक निश्चित शुरुआती बिंदु (Point of Time) है, इसलिए इसके साथ 'since' का प्रयोग होगा।"
                    ),
                    QuizQuestion(
                        id = "q_pres_pc_2",
                        questionHindi = "सही नकारात्मक वाक्य संरचना (Negative Structure) चुनें:",
                        questionEnglish = "Which sentence is grammatically correct?",
                        options = listOf("I have been not sleeping for an hour.", "I have not been sleeping for an hour.", "I am not been sleeping for an hour."),
                        correctIndex = 1,
                        explanationHindi = "Negative में 'not' हमेशा 'have' और 'been' के बीच में आता है → have not been।"
                    )
                )
            )
        )
    )
}
