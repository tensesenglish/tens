package com.example.data

import com.example.model.ExampleItem
import com.example.model.FormulaItem
import com.example.model.FormulaType
import com.example.model.Lesson
import com.example.model.LessonContent
import com.example.model.QuizQuestion
import com.example.model.SectionCategory

object CurriculumFuture {

    val lessons: List<Lesson> = listOf(
        Lesson(
            id = "future_simple",
            numberInSection = 1,
            category = SectionCategory.FUTURE,
            englishTitle = "Simple Future Tense",
            hindiTitle = "सामान्य भविष्य काल",
            shortSummaryHindi = "आने वाले समय में होने वाले सामान्य कार्य और निर्णय",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'गा', 'गी', 'गे' (जैसे: जाएगा, खाएगी, पढ़ेंगे) आता है। यह भविष्य की योजनाओं और इरादों को दर्शाता है।",
                pehchanExamplesHindi = listOf("जाएगा / आएगा", "पढ़ेगी", "खेलेंगे", "करूंगा"),
                helpingVerbSummary = "Will (सभी Subjects के साथ आधुनिक English में) / Shall (I, We के साथ औपचारिक रूप में)",
                mainVerbSummary = "V1 (Base Form of Verb)",
                usageTipHindi = "आधुनिक अंग्रेजी में आप I, We, You, He, She, They सभी के साथ 'will' का उपयोग कर सकते हैं। 'Shall' मुख्यतः I/We के साथ सुझाव या प्रश्न में प्रयोग होता है।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + will / shall + V1 + Object",
                        hindiNote = "Subject के बाद will/shall और हमेशा V1 लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + will / shall + not + V1 + Object",
                        hindiNote = "will/shall के बाद 'not' जोड़ें (संक्षेप में won't लिख सकते हैं)।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Will / Shall + Subject + V1 + Object + ?",
                        hindiNote = "Will या Shall को वाक्य की शुरुआत में रखें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Will / Shall + Subject + not + V1 + Object + ?",
                        hindiNote = "Subject के ठीक बाद 'not' और फिर V1 का प्रयोग करें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "मैं कल दिल्ली जाऊँगा।", "I will go to Delhi tomorrow.", listOf("will go")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह अपनी परीक्षा में कड़ी मेहनत करेगी।", "She will work hard in her exam.", listOf("will work")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "हम अगले सप्ताह एक नया घर खरीदेंगे।", "We will buy a new house next week.", listOf("will buy")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "मेहमान शाम तक यहां पहुंच जाएंगे।", "The guests will arrive here by evening.", listOf("will arrive")),

                    ExampleItem(FormulaType.NEGATIVE, "वह आज रात पार्टी में नहीं आएगा।", "He will not come to the party tonight.", listOf("will not come")),
                    ExampleItem(FormulaType.NEGATIVE, "मैं तुम्हारा विश्वास कभी नहीं तोडूंगा।", "I will never break your trust.", listOf("will", "break")),
                    ExampleItem(FormulaType.NEGATIVE, "वे इस प्रस्ताव को स्वीकार नहीं करेंगे।", "They will not accept this offer.", listOf("will not accept")),
                    ExampleItem(FormulaType.NEGATIVE, "अध्यापक कल कक्षा नहीं लेंगे।", "The teacher will not take the class tomorrow.", listOf("will not take")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या आप मेरी मदद करेंगे?", "Will you help me?", listOf("Will", "help")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वह कल गाना गाएगी?", "Will she sing a song tomorrow?", listOf("Will", "sing")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या हम रविवार को चिड़ियाघर जाएंगे?", "Shall we go to the zoo on Sunday?", listOf("Shall", "go")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या भारत यह मैच जीतेगा?", "Will India win this match?", listOf("Will", "win")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुम कल स्कूल नहीं जाओगे?", "Will you not go to school tomorrow?", listOf("Will", "not go")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह समय पर काम पूरा नहीं करेगा?", "Will he not finish the work on time?", listOf("Will", "not finish")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वे हमारी बात नहीं मानेंगे?", "Will they not obey us?", listOf("Will", "not obey")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या प्रिया आज फोन नहीं करेगी?", "Will Priya not call today?", listOf("Will", "not call"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_fut_sim_1",
                        questionHindi = "'वह कल एक पत्र लिखेगी।' का सही अनुवाद चुनें:",
                        questionEnglish = "Translate: वह कल एक पत्र लिखेगी।",
                        options = listOf("She will writing a letter tomorrow.", "She will write a letter tomorrow.", "She writes a letter tomorrow."),
                        correctIndex = 1,
                        explanationHindi = "Simple Future Tense में 'will' के साथ हमेशा Verb की पहली फॉर्म (V1 = write) लगती है।"
                    ),
                    QuizQuestion(
                        id = "q_fut_sim_2",
                        questionHindi = "Simple Future के Negative वाक्य में 'will not' का संक्षिप्त रूप क्या होता है?",
                        questionEnglish = "What is the contraction of 'will not'?",
                        options = listOf("willn't", "won't", "wouldn't"),
                        correctIndex = 1,
                        explanationHindi = "'will not' का सही संक्षिप्त रूप 'won't' होता है।"
                    )
                )
            )
        ),
        Lesson(
            id = "future_continuous",
            numberInSection = 2,
            category = SectionCategory.FUTURE,
            englishTitle = "Future Continuous Tense",
            hindiTitle = "अपूर्ण भविष्य काल",
            shortSummaryHindi = "भविष्य में किसी समय पर लगातार चल रहा कार्य",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'रहा होगा', 'रही होगी', 'रहे होंगे', 'रहा हूँगा' आदि आता है। यह दिखाता है कि भविष्य में किसी समय काम हो रहा होगा।",
                pehchanExamplesHindi = listOf("रहा होगा", "रही होगी", "रहे होंगे"),
                helpingVerbSummary = "Will be / Shall be",
                mainVerbSummary = "V1 + ing",
                usageTipHindi = "याद रखें: Negative में 'not' हमेशा 'will' और 'be' के बीच आता है → will not be।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + will / shall + be + V1 + ing + Object",
                        hindiNote = "will be / shall be के बाद V1 + ing जोड़ें।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + will / shall + not + be + V1 + ing + Object",
                        hindiNote = "will और be के बीच में 'not' लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Will / Shall + Subject + be + V1 + ing + Object + ?",
                        hindiNote = "Will/Shall सबसे आगे और Subject के बाद 'be + V1-ing'।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Will / Shall + Subject + not + be + V1 + ing + Object + ?",
                        hindiNote = "Subject के बाद 'not be' का प्रयोग करें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "कल इस समय मैं यात्रा कर रहा हूँगा।", "I will be travelling at this time tomorrow.", listOf("will be travelling")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह शाम को अपना पाठ याद कर रही होगी।", "She will be memorizing her lesson in the evening.", listOf("will be memorizing")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "किसान खेत में काम कर रहे होंगे।", "The farmers will be working in the field.", listOf("will be working")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "बच्चे पार्क में पतंग उड़ा रहे होंगे।", "Children will be flying kites in the park.", listOf("will be flying")),

                    ExampleItem(FormulaType.NEGATIVE, "वह कल सुबह चाय नहीं पी रहा होगा।", "He will not be drinking tea tomorrow morning.", listOf("will not be drinking")),
                    ExampleItem(FormulaType.NEGATIVE, "हम अगले महीने वहां नहीं रह रहे होंगे।", "We will not be living there next month.", listOf("will not be living")),
                    ExampleItem(FormulaType.NEGATIVE, "तुम उस समय सो नहीं रहे होगे।", "You will not be sleeping at that time.", listOf("will not be sleeping")),
                    ExampleItem(FormulaType.NEGATIVE, "वे टीवी नहीं देख रहे होंगे।", "They will not be watching TV.", listOf("will not be watching")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या आप कल सुबह पढ़ रहे होंगे?", "Will you be studying tomorrow morning?", listOf("Will", "be studying")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या माँ रसोई में खाना पका रही होगी?", "Will mother be cooking food in the kitchen?", listOf("Will", "be cooking")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वे हमारी प्रतीक्षा कर रहे होंगे?", "Will they be waiting for us?", listOf("Will", "be waiting")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या उस समय बारिश हो रही होगी?", "Will it be raining at that time?", listOf("Will", "be raining")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह आज रात नहीं आ रहा होगा?", "Will he not be coming tonight?", listOf("Will", "not be coming")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुम परीक्षा की तैयारी नहीं कर रहे होगे?", "Will you not be preparing for the exam?", listOf("Will", "not be preparing")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या छात्र कक्षा में शोर नहीं मचा रहे होंगे?", "Will students not be making noise in class?", listOf("Will", "not be making")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या मीरा गाना नहीं गा रही होगी?", "Will Meera not be singing a song?", listOf("Will", "not be singing"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_fut_cont_1",
                        questionHindi = "'She _____ (sleep) when you arrive tonight.' में सही विकल्प चुनें:",
                        questionEnglish = "Complete the Future Continuous sentence:",
                        options = listOf("will sleeping", "will be sleeping", "will have sleep"),
                        correctIndex = 1,
                        explanationHindi = "Future Continuous में 'will be + V1-ing' (will be sleeping) का प्रयोग होता है।"
                    ),
                    QuizQuestion(
                        id = "q_fut_cont_2",
                        questionHindi = "निम्न में से सही Negative वाक्य कौन-सा है?",
                        questionEnglish = "Identify the correct Negative Future Continuous sentence:",
                        options = listOf("He will be not playing.", "He will not be playing.", "He not will be playing."),
                        correctIndex = 1,
                        explanationHindi = "'not' हमेशा 'will' और 'be' के बीच में आता है → will not be playing।"
                    )
                )
            )
        ),
        Lesson(
            id = "future_perfect",
            numberInSection = 3,
            category = SectionCategory.FUTURE,
            englishTitle = "Future Perfect Tense",
            hindiTitle = "पूर्ण भविष्य काल",
            shortSummaryHindi = "भविष्य में किसी निश्चित समय से पहले पूरा हो चुका होने वाला कार्य",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'चुका होगा', 'चुकी होगी', 'चुके होंगे', 'लिया होगा', 'दिया होगा' आदि आता है। इससे भविष्य में काम के पूर्ण होने का बोध होता है।",
                pehchanExamplesHindi = listOf("चुका होगा", "चुकी होगी", "लिया होगा", "कर चुके होंगे"),
                helpingVerbSummary = "Will have / Shall have",
                mainVerbSummary = "V3 (Past Participle)",
                usageTipHindi = "ध्यान दें: Future Perfect में 'has' का प्रयोग कभी नहीं होता — सभी Subjects (He, She, It भी) के साथ हमेशा 'will have + V3' लगता है!",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + will / shall + have + V3 + Object",
                        hindiNote = "हर Subject के साथ will have + V3 (has का उपयोग न करें)।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + will / shall + not + have + V3 + Object",
                        hindiNote = "will और have के बीच 'not' लगाएं → will not have + V3।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Will / Shall + Subject + have + V3 + Object + ?",
                        hindiNote = "Will को पहले रखें, फिर Subject + have + V3।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Will / Shall + Subject + not + have + V3 + Object + ?",
                        hindiNote = "Subject के बाद 'not have + V3' का उपयोग करें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "शाम 5 बजे तक मैं अपना काम पूरा कर चुका हूँगा।", "I will have finished my work by 5 PM.", listOf("will have finished")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह अगले महीने तक नया कोर्स सीख चुकी होगी।", "She will have learned the new course by next month.", listOf("will have learned")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "हमारे पहुंचने से पहले ट्रेन छूट चुकी होगी।", "The train will have left before we arrive.", listOf("will have left")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वे कल तक यह घर बना चुके होंगे।", "They will have built this house by tomorrow.", listOf("will have built")),

                    ExampleItem(FormulaType.NEGATIVE, "उसने सोमवार तक रिपोर्ट जमा नहीं की होगी।", "He will not have submitted the report by Monday.", listOf("will not have submitted")),
                    ExampleItem(FormulaType.NEGATIVE, "हम दोपहर तक खाना नहीं खा चुके होंगे।", "We will not have eaten lunch by noon.", listOf("will not have eaten")),
                    ExampleItem(FormulaType.NEGATIVE, "वे अभी तक घर नहीं पहुंचे होंगे।", "They will not have reached home yet.", listOf("will not have reached")),
                    ExampleItem(FormulaType.NEGATIVE, "तुमने यह किताब समाप्त नहीं की होगी।", "You will not have finished this book.", listOf("will not have finished")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या तुम कल तक सभी प्रश्न हल कर चुके होगे?", "Will you have solved all questions by tomorrow?", listOf("Will", "have solved")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वह तब तक जाग चुकी होगी?", "Will she have woken up by then?", listOf("Will", "have woken")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या टीम मैच जीत चुकी होगी?", "Will the team have won the match?", listOf("Will", "have won")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या मेहमान रात से पहले आ चुके होंगे?", "Will the guests have arrived before night?", listOf("Will", "have arrived")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह शाम तक पत्र नहीं लिख चुका होगा?", "Will he not have written the letter by evening?", listOf("Will", "not have written")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या आप तब तक पैसे जमा नहीं कर चुके होंगे?", "Will you not have saved money by then?", listOf("Will", "not have saved")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वे स्टेशन नहीं पहुंच चुके होंगे?", "Will they not have reached the station?", listOf("Will", "not have reached")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या अनीता ने खाना नहीं बनाया होगा?", "Will Anita not have cooked the food?", listOf("Will", "not have cooked"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_fut_perf_1",
                        questionHindi = "'She _____ (complete) her degree by June.' का सही रूप चुनें:",
                        questionEnglish = "Choose the correct Future Perfect verb phrase:",
                        options = listOf("will has completed", "will have completed", "will have completing"),
                        correctIndex = 1,
                        explanationHindi = "Future Perfect में हमेशा 'will have + V3' लगता है ('will has' कभी नहीं होता)।"
                    ),
                    QuizQuestion(
                        id = "q_fut_perf_2",
                        questionHindi = "'वे 6 बजे तक घर पहुंच चुके होंगे।' का सही अनुवाद क्या है?",
                        questionEnglish = "Translate into Future Perfect:",
                        options = listOf("They will be reaching home by 6 PM.", "They will have reached home by 6 PM.", "They have reached home by 6 PM."),
                        correctIndex = 1,
                        explanationHindi = "'पहुंच चुके होंगे' (पूर्ण भविष्य) के लिए 'will have reached' सही है।"
                    )
                )
            )
        ),
        Lesson(
            id = "future_perfect_continuous",
            numberInSection = 4,
            category = SectionCategory.FUTURE,
            englishTitle = "Future Perfect Continuous",
            hindiTitle = "पूर्ण निरंतर भविष्य काल",
            shortSummaryHindi = "भविष्य में किसी समय तक लगातार चलता रहने वाला कार्य",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों में काम के जारी रहने का समय दिया होता है और अंत में 'रहा होगा', 'रही होगी', 'रहे होंगे' आता है (जैसे: वह दो घंटे से पढ़ रहा होगा)।",
                pehchanExamplesHindi = listOf("सुबह से... रहा होगा", "2 घंटे से... रही होगी", "दो साल से... रहे होंगे"),
                helpingVerbSummary = "Will have been / Shall have been",
                mainVerbSummary = "V1 + ing + since / for (या from) + Time",
                usageTipHindi = "ध्यान दें: Future में निश्चित समय से शुरुआत दिखाने के लिए 'since' या 'from' तथा अवधि के लिए 'for' का उपयोग किया जाता है।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + will/shall + have been + V1 + ing + Obj + for/since + Time",
                        hindiNote = "सभी Subjects के साथ 'will have been' और V1 + ing का उपयोग करें।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + will/shall + not + have been + V1 + ing + Obj + for/since + Time",
                        hindiNote = "'not' हमेशा will के ठीक बाद और have been से पहले लगता है।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Will/Shall + Subject + have been + V1 + ing + Obj + for/since + Time + ?",
                        hindiNote = "Will को आगे लाएं और Subject के बाद 'have been' रखें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Will/Shall + Subject + not + have been + V1 + ing + Obj + for/since + Time + ?",
                        hindiNote = "Subject के बाद 'not have been' लिखें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "अगले महीने मुझे इस कंपनी में काम करते हुए पाँच साल हो रहे होंगे।", "Next month I will have been working in this company for five years.", listOf("will have been working")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह दो घंटे से किताब पढ़ रही होगी।", "She will have been reading a book for two hours.", listOf("will have been reading")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वे सुबह से क्रिकेट खेल रहे होंगे।", "They will have been playing cricket since morning.", listOf("will have been playing")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "शाम तक दो घंटे से बारिश हो रही होगी।", "It will have been raining for two hours by evening.", listOf("will have been raining")),

                    ExampleItem(FormulaType.NEGATIVE, "वह दो दिनों से अभ्यास नहीं कर रहा होगा।", "He will not have been practicing for two days.", listOf("will not have been practicing")),
                    ExampleItem(FormulaType.NEGATIVE, "हम सुबह से आपका इंतज़ार नहीं कर रहे होंगे।", "We will not have been waiting for you since morning.", listOf("will not have been waiting")),
                    ExampleItem(FormulaType.NEGATIVE, "बच्चे एक घंटे से शोर नहीं मचा रहे होंगे।", "The children will not have been making noise for an hour.", listOf("will not have been making")),
                    ExampleItem(FormulaType.NEGATIVE, "वह तीन बजे से खाना नहीं बना रही होगी।", "She will not have been cooking food since 3 o'clock.", listOf("will not have been cooking")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या आप तीन घंटे से गाड़ी चला रहे होंगे?", "Will you have been driving the car for three hours?", listOf("Will", "have been driving")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या मोहन सुबह से पढ़ाई कर रहा होगा?", "Will Mohan have been studying since morning?", listOf("Will", "have been studying")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वे दो साल से इस शहर में रह रहे होंगे?", "Will they have been living in this city for two years?", listOf("Will", "have been living")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या संगीत एक घंटे से बज रहा होगा?", "Will the music have been playing for an hour?", listOf("Will", "have been playing")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह चार दिनों से ऑफिस नहीं जा रहा होगा?", "Will he not have been going to the office for four days?", listOf("Will", "not have been going")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुम सुबह से काम नहीं कर रहे होंगे?", "Will you not have been working since morning?", listOf("Will", "not have been working")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वे आधे घंटे से दौड़ नहीं रहे होंगे?", "Will they not have been running for half an hour?", listOf("Will", "not have been running")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या सीमा सोमवार से गाना नहीं सीख रही होगी?", "Will Seema not have been learning singing since Monday?", listOf("Will", "not have been learning"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_fut_pc_1",
                        questionHindi = "'By 8 PM, she _____ (study) for four hours.' का सही रूप चुनें:",
                        questionEnglish = "Complete the Future Perfect Continuous sentence:",
                        options = listOf("will have been studying", "will be studying", "has been studying"),
                        correctIndex = 0,
                        explanationHindi = "भविष्य के समय ('By 8 PM') तक लगातार जारी अवधि ('for four hours') के लिए 'will have been studying' सही है।"
                    ),
                    QuizQuestion(
                        id = "q_fut_pc_2",
                        questionHindi = "Future Perfect Continuous में Negative वाक्य में 'not' कहाँ लगता है?",
                        questionEnglish = "Where is 'not' placed in Future Perfect Continuous?",
                        options = listOf("will have not been", "will not have been", "will have been not"),
                        correctIndex = 1,
                        explanationHindi = "सही क्रम हमेशा 'will + not + have + been + V1-ing' होता है।"
                    )
                )
            )
        )
    )
}
