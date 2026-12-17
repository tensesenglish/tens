package com.example.data

import com.example.model.ExampleItem
import com.example.model.FormulaItem
import com.example.model.FormulaType
import com.example.model.Lesson
import com.example.model.LessonContent
import com.example.model.QuizQuestion
import com.example.model.SectionCategory

object CurriculumPast {

    val lessons: List<Lesson> = listOf(
        Lesson(
            id = "past_simple",
            numberInSection = 1,
            category = SectionCategory.PAST,
            englishTitle = "Simple Past Tense",
            hindiTitle = "सामान्य भूतकाल",
            shortSummaryHindi = "बीते हुए समय में घटित सामान्य घटनाएं और पुरानी आदतें",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'आ', 'ई', 'ए', 'या', 'यी', 'ये' (जैसे: गया, खाया, देखा) या 'ता था', 'ती थी', 'ते थे' आता है।",
                pehchanExamplesHindi = listOf("गया / खाया", "ली / दी", "ता था", "ती थी"),
                helpingVerbSummary = "Did (सभी Subjects के साथ — केवल Negative और Interrogative में)",
                mainVerbSummary = "V2 (केवल Affirmative में) • V1 (Negative और Interrogative में)",
                usageTipHindi = "महत्वपूर्ण नियम: पूरे English Grammar में केवल Simple Past Affirmative में ही V2 लगता है। 'Did' आते ही वापस V1 हो जाता है!",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + V2 + Object",
                        hindiNote = "सभी Subjects (I, He, She, They आदि) के साथ सीधे Verb की 2nd Form (V2) लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + did + not + V1 + Object",
                        hindiNote = "'did not' के साथ हमेशा V1 आती है, V2 नहीं।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Did + Subject + V1 + Object + ?",
                        hindiNote = "'Did' वाक्य के प्रारंभ में और मुख्य क्रिया V1 रूप में रहेगी।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Did + Subject + not + V1 + Object + ?",
                        hindiNote = "Subject के बाद 'not' और फिर V1 का उपयोग करें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "मैंने कल एक नया फोन खरीदा।", "I bought a new phone yesterday.", listOf("bought")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह दो घंटे पहले घर चली गई।", "She went home two hours ago.", listOf("went")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "उन्होंने मंच पर एक सुंदर गीत गाया।", "They sang a beautiful song on stage.", listOf("sang")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "रोहन ने परीक्षा में अच्छे अंक प्राप्त किए।", "Rohan scored good marks in the exam.", listOf("scored")),

                    ExampleItem(FormulaType.NEGATIVE, "उसने कल शाम खाना नहीं खाया।", "He did not eat food yesterday evening.", listOf("did not eat")),
                    ExampleItem(FormulaType.NEGATIVE, "हम पिछले रविवार को पिकनिक पर नहीं गए।", "We did not go for a picnic last Sunday.", listOf("did not go")),
                    ExampleItem(FormulaType.NEGATIVE, "तुमने मुझे सच नहीं बताया।", "You did not tell me the truth.", listOf("did not tell")),
                    ExampleItem(FormulaType.NEGATIVE, "अध्यापक ने आज कोई गृहकार्य नहीं दिया।", "The teacher did not give any homework today.", listOf("did not give")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या आपने कल मैच देखा?", "Did you watch the match yesterday?", listOf("Did", "watch")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वह समय पर स्टेशन पहुंची?", "Did she reach the station on time?", listOf("Did", "reach")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या बच्चों ने पौधों को पानी दिया?", "Did the children water the plants?", listOf("Did", "water")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या अमित ने तुम्हें फोन किया?", "Did Amit call you?", listOf("Did", "call")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या उसने तुम्हारी मदद नहीं की?", "Did he not help you?", listOf("Did", "not help")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुमने दरवाज़ा बंद नहीं किया?", "Did you not close the door?", listOf("Did", "not close")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वे मीटिंग में शामिल नहीं हुए?", "Did they not attend the meeting?", listOf("Did", "not attend")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या रिया ने निबंध नहीं लिखा?", "Did Riya not write the essay?", listOf("Did", "not write"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_past_sim_1",
                        questionHindi = "'She did not _____ (go) to office yesterday.' में सही रूप चुनें:",
                        questionEnglish = "Fill in the blank after 'did not':",
                        options = listOf("went", "go", "gone"),
                        correctIndex = 1,
                        explanationHindi = "'did not' के बाद हमेशा Verb की पहली फॉर्म (V1) आती है, इसलिए 'go' सही है।"
                    ),
                    QuizQuestion(
                        id = "q_past_sim_2",
                        questionHindi = "'मैंने कल एक किताब पढ़ी।' का सही अनुवाद क्या है?",
                        questionEnglish = "Translate: मैंने कल एक किताब पढ़ी।",
                        options = listOf("I read a book yesterday.", "I am reading a book yesterday.", "I was read a book yesterday."),
                        correctIndex = 0,
                        explanationHindi = "Simple Past Affirmative में V2 लगती है। 'read' की V2 स्पेलिंग 'read' (उच्चारण: रेड) ही होती है।"
                    )
                )
            )
        ),
        Lesson(
            id = "past_continuous",
            numberInSection = 2,
            category = SectionCategory.PAST,
            englishTitle = "Past Continuous Tense",
            hindiTitle = "अपूर्ण भूतकाल",
            shortSummaryHindi = "भूतकाल में किसी समय लगातार चल रहा कार्य",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'रहा था', 'रही थी', 'रहे थे' शब्द आते हैं। यह दिखाता है कि बीते समय में कोई काम जारी था।",
                pehchanExamplesHindi = listOf("रहा था", "रही थी", "रहे थे"),
                helpingVerbSummary = "Was (I, He, She, It, Singular) / Were (You, We, They, Plural)",
                mainVerbSummary = "V1 + ing",
                usageTipHindi = "ध्यान दें: Past Continuous में 'I' के साथ 'was' का प्रयोग होता है (were नहीं, सिवाय काल्पनिक वाक्यों के)।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + was / were + V1 + ing + Object",
                        hindiNote = "एकवचन और I के साथ was; बहुवचन और You के साथ were लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + was / were + not + V1 + ing + Object",
                        hindiNote = "was/were के बाद 'not' और फिर V1 + ing का प्रयोग करें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Was / Were + Subject + V1 + ing + Object + ?",
                        hindiNote = "Was या Were को वाक्य के आरंभ में रखें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Was / Were + Subject + not + V1 + ing + Object + ?",
                        hindiNote = "Subject के तुरंत बाद 'not' और फिर V1 + ing लगाएं।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "मैं कल शाम अपनी किताब पढ़ रहा था।", "I was reading my book yesterday evening.", listOf("was reading")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह कमरे में पेंटिंग बना रही थी।", "She was making a painting in the room.", listOf("was making")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "लड़के नदी में तैर रहे थे।", "The boys were swimming in the river.", listOf("were swimming")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "ठंडी हवा चल रही थी।", "A cool breeze was blowing.", listOf("was blowing")),

                    ExampleItem(FormulaType.NEGATIVE, "हम सड़क पर नहीं दौड़ रहे थे।", "We were not running on the road.", listOf("were not running")),
                    ExampleItem(FormulaType.NEGATIVE, "वह अपना समय खराब नहीं कर रहा था।", "He was not wasting his time.", listOf("was not wasting")),
                    ExampleItem(FormulaType.NEGATIVE, "तुम मेरी ओर नहीं देख रहे थे।", "You were not looking at me.", listOf("were not looking")),
                    ExampleItem(FormulaType.NEGATIVE, "मैं उस समय सो नहीं रहा था।", "I was not sleeping at that time.", listOf("was not sleeping")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या तुम बाजार से फल ला रहे थे?", "Were you bringing fruits from the market?", listOf("Were", "bringing")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वह बस का इंतज़ार कर रही थी?", "Was she waiting for the bus?", listOf("Was", "waiting")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या छात्र परीक्षा लिख रहे थे?", "Were the students writing the exam?", listOf("Were", "writing")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या बारिश हो रही थी?", "Was it raining?", listOf("Was", "raining")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह सच नहीं बोल रहा था?", "Was he not speaking the truth?", listOf("Was", "not speaking")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या आप मेरी बात नहीं समझ रहे थे?", "Were you not understanding my point?", listOf("Were", "not understanding")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वे हमारी मदद नहीं कर रहे थे?", "Were they not helping us?", listOf("Were", "not helping")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या नीतू घर साफ नहीं कर रही थी?", "Was Neetu not cleaning the house?", listOf("Was", "not cleaning"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_past_cont_1",
                        questionHindi = "'I _____ driving carefully when it started raining.' में सही Helping Verb चुनें:",
                        questionEnglish = "Choose the correct helping verb for 'I':",
                        options = listOf("were", "was", "am"),
                        correctIndex = 1,
                        explanationHindi = "Past Continuous में 'I' एकवचन कर्ता के रूप में 'was' लेता है।"
                    ),
                    QuizQuestion(
                        id = "q_past_cont_2",
                        questionHindi = "'वे शाम को पार्क में टहल रहे थे।' का सही अनुवाद चुनें:",
                        questionEnglish = "Translate into Past Continuous:",
                        options = listOf("They was walking in the park.", "They were walking in the park in the evening.", "They walked in the park."),
                        correctIndex = 1,
                        explanationHindi = "'रहे थे' के लिए 'They + were + V1-ing (walking)' का प्रयोग होगा।"
                    )
                )
            )
        ),
        Lesson(
            id = "past_perfect",
            numberInSection = 3,
            category = SectionCategory.PAST,
            englishTitle = "Past Perfect Tense",
            hindiTitle = "पूर्ण भूतकाल",
            shortSummaryHindi = "भूतकाल में किसी दूसरे कार्य से पहले ही पूरा हो चुका कार्य",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों के अंत में 'चुका था', 'चुकी थी', 'चुके थे', 'लिया था', 'दिया था', 'गया था' आदि आता है। अक्सर दो कामों में जो काम पहले पूरा हो, उसमें Past Perfect लगता है।",
                pehchanExamplesHindi = listOf("चुका था", "चुकी थी", "लिया था", "गया था"),
                helpingVerbSummary = "Had (सभी Subjects — Singular व Plural दोनों के साथ)",
                mainVerbSummary = "V3 (Past Participle)",
                usageTipHindi = "विशेष टिप: 'मेरे स्टेशन पहुंचने से पहले ट्रेन जा चुकी थी।' → The train had left (पहले हुआ काम) before I reached the station (बाद में हुआ काम = V2)।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + had + V3 + Object",
                        hindiNote = "हर Subject के साथ 'had' और Verb की 3rd Form (V3) लगाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + had + not + V3 + Object",
                        hindiNote = "'had' के तुरंत बाद 'not' और फिर V3 जोड़ें।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Had + Subject + V3 + Object + ?",
                        hindiNote = "'Had' को सबसे पहले लिखें, फिर Subject और V3।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Had + Subject + not + V3 + Object + ?",
                        hindiNote = "Subject के बाद 'not' और फिर V3 लगाएं।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "मेरे आने से पहले वह जा चुका था।", "He had left before I arrived.", listOf("had left")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "हमने शाम तक अपना प्रोजेक्ट पूरा कर लिया था।", "We had completed our project by evening.", listOf("had completed")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "डॉक्टर के आने से पहले मरीज़ सो चुका था।", "The patient had slept before the doctor came.", listOf("had slept")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "उसने पहले ही टिकट बुक कर लिए थे।", "She had already booked the tickets.", listOf("had", "booked")),

                    ExampleItem(FormulaType.NEGATIVE, "मैंने पहले कभी इतना बड़ा पहाड़ नहीं देखा था।", "I had never seen such a big mountain before.", listOf("had", "seen")),
                    ExampleItem(FormulaType.NEGATIVE, "उसने परीक्षा की तैयारी नहीं की थी।", "He had not prepared for the exam.", listOf("had not prepared")),
                    ExampleItem(FormulaType.NEGATIVE, "सूरज निकलने से पहले वे नहीं उठे थे।", "They had not woken up before sunrise.", listOf("had not woken")),
                    ExampleItem(FormulaType.NEGATIVE, "सीमा ने मुझे अपनी समस्या नहीं बताई थी।", "Seema had not told me her problem.", listOf("had not told")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या घंटी बजने से पहले तुम स्कूल पहुंच चुके थे?", "Had you reached school before the bell rang?", listOf("Had", "reached")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या उसने दरवाज़ा बंद कर लिया था?", "Had she locked the door?", listOf("Had", "locked")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या सभी मेहमान खाना खा चुके थे?", "Had all the guests eaten food?", listOf("Had", "eaten")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या बारिश शुरू होने से पहले फसल कट चुकी थी?", "Had the crops been harvested before it rained?", listOf("Had", "harvested")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुमने अपना गृहकार्य समाप्त नहीं किया था?", "Had you not finished your homework?", listOf("Had", "not finished")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या उसने तुम्हें संदेश नहीं भेजा था?", "Had he not sent you a message?", listOf("Had", "not sent")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वे समय पर नहीं पहुंचे थे?", "Had they not arrived on time?", listOf("Had", "not arrived")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या पूजा ने नया गाना नहीं सुना था?", "Had Pooja not heard the new song?", listOf("Had", "not heard"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_past_perf_1",
                        questionHindi = "'The train _____ (leave) before we reached.' में सही रूप भरें:",
                        questionEnglish = "Complete the Past Perfect sentence:",
                        options = listOf("has left", "had left", "was leaving"),
                        correctIndex = 1,
                        explanationHindi = "भूतकाल में दो कार्यों में जो पहले पूरा हो चुका हो, वहां 'had + V3' (had left) का प्रयोग होता है।"
                    ),
                    QuizQuestion(
                        id = "q_past_perf_2",
                        questionHindi = "Past Perfect में 'They' के साथ कौन-सी Helping Verb लगती है?",
                        questionEnglish = "Which helping verb is used with 'They' in Past Perfect?",
                        options = listOf("have", "had", "was"),
                        correctIndex = 1,
                        explanationHindi = "Past Perfect Tense में एकवचन और बहुवचन सभी Subjects के साथ 'had' लगता है।"
                    )
                )
            )
        ),
        Lesson(
            id = "past_perfect_continuous",
            numberInSection = 4,
            category = SectionCategory.PAST,
            englishTitle = "Past Perfect Continuous",
            hindiTitle = "पूर्ण निरंतर भूतकाल",
            shortSummaryHindi = "भूतकाल में किसी समय से शुरू होकर कुछ अवधि तक लगातार चला कार्य",
            content = LessonContent.TenseLessonContent(
                pehchanHindi = "इस टेंस के हिंदी वाक्यों में काम के होने का समय दिया रहता है और अंत में 'रहा था', 'रही थी', 'रहे थे' आता है (जैसे: वह दो घंटे से पढ़ रहा था)।",
                pehchanExamplesHindi = listOf("सुबह से... रहा था", "2 घंटे से... रही थी", "कई दिनों से... रहे थे"),
                helpingVerbSummary = "Had been (सभी Subjects के साथ)",
                mainVerbSummary = "V1 + ing + since / for + Time",
                usageTipHindi = "ध्यान दें: निश्चित समय (morning, 2015, Monday) के लिए 'since' और अवधि (2 hours, 5 days) के लिए 'for' का प्रयोग करें।",
                formulas = listOf(
                    FormulaItem(
                        type = FormulaType.AFFIRMATIVE,
                        formula = "Subject + had been + V1 + ing + Obj + since/for + Time",
                        hindiNote = "सभी Subjects के साथ 'had been' और V1 + ing का उपयोग करें।"
                    ),
                    FormulaItem(
                        type = FormulaType.NEGATIVE,
                        formula = "Subject + had + not + been + V1 + ing + Obj + since/for + Time",
                        hindiNote = "'not' को 'had' और 'been' के बीच रखें (had not been)।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE,
                        formula = "Had + Subject + been + V1 + ing + Obj + since/for + Time + ?",
                        hindiNote = "केवल 'Had' को वाक्य के शुरू में लाएं।"
                    ),
                    FormulaItem(
                        type = FormulaType.INTERROGATIVE_NEGATIVE,
                        formula = "Had + Subject + not + been + V1 + ing + Obj + since/for + Time + ?",
                        hindiNote = "Subject के बाद 'not been' का प्रयोग करें।"
                    )
                ),
                examples = listOf(
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह सुबह से बगीचे में काम कर रहा था।", "He had been working in the garden since morning.", listOf("had been working")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "हम तीन साल से इस कॉलेज में पढ़ रहे थे।", "We had been studying in this college for three years.", listOf("had been studying")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "रात भर से तेज़ बारिश हो रही थी।", "It had been raining heavily all night.", listOf("had been raining")),
                    ExampleItem(FormulaType.AFFIRMATIVE, "वह एक घंटे से गिटार बजा रही थी।", "She had been playing the guitar for an hour.", listOf("had been playing")),

                    ExampleItem(FormulaType.NEGATIVE, "मैं दो दिनों से अभ्यास नहीं कर रहा था।", "I had not been practicing for two days.", listOf("had not been practicing")),
                    ExampleItem(FormulaType.NEGATIVE, "वह दोपहर से टीवी नहीं देख रही थी।", "She had not been watching TV since afternoon.", listOf("had not been watching")),
                    ExampleItem(FormulaType.NEGATIVE, "लड़के सुबह से शोर नहीं मचा रहे थे।", "The boys had not been making noise since morning.", listOf("had not been making")),
                    ExampleItem(FormulaType.NEGATIVE, "वे पिछले महीने से किराया नहीं दे रहे थे।", "They had not been paying rent since last month.", listOf("had not been paying")),

                    ExampleItem(FormulaType.INTERROGATIVE, "क्या आप दो घंटे से बस का इंतज़ार कर रहे थे?", "Had you been waiting for the bus for two hours?", listOf("Had", "been waiting")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या किसान सुबह से खेत जोत रहा था?", "Had the farmer been ploughing the field since morning?", listOf("Had", "been ploughing")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या वे बचपन से इसी गांव में रह रहे थे?", "Had they been living in this village since childhood?", listOf("Had", "been living")),
                    ExampleItem(FormulaType.INTERROGATIVE, "क्या रीना पांच बजे से नाच रही थी?", "Had Reena been dancing since 5 o'clock?", listOf("Had", "been dancing")),

                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह कई दिनों से दवाई नहीं खा रहा था?", "Had he not been taking medicine for many days?", listOf("Had", "not been taking")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या तुम सुबह से पढ़ाई नहीं कर रहे थे?", "Had you not been studying since morning?", listOf("Had", "not been studying")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या हम एक हफ्ते से कोशिश नहीं कर रहे थे?", "Had we not been trying for a week?", listOf("Had", "not been trying")),
                    ExampleItem(FormulaType.INTERROGATIVE_NEGATIVE, "क्या वह सोमवार से स्कूल नहीं आ रही थी?", "Had she not been coming to school since Monday?", listOf("Had", "not been coming"))
                ),
                quiz = listOf(
                    QuizQuestion(
                        id = "q_past_pc_1",
                        questionHindi = "'They _____ (live) here for ten years before moving.' का सही रूप चुनें:",
                        questionEnglish = "Complete the Past Perfect Continuous sentence:",
                        options = listOf("have been living", "had been living", "were living"),
                        correctIndex = 1,
                        explanationHindi = "समय अवधि ('for ten years') और भूतकाल की निरंतरता के लिए 'had been living' सही है।"
                    ),
                    QuizQuestion(
                        id = "q_past_pc_2",
                        questionHindi = "'for two hours' और 'since 2 o'clock' में सही पहचान क्या है?",
                        questionEnglish = "Which pairing is correct?",
                        options = listOf("since = अवधि, for = निश्चित समय", "for = अवधि, since = निश्चित शुरुआती समय", "दोनों हमेशा एक जैसे हैं"),
                        correctIndex = 1,
                        explanationHindi = "'for' समय की मात्रा/अवधि (2 hours) के लिए और 'since' निश्चित बिंदु (2 o'clock) के लिए आता है।"
                    )
                )
            )
        )
    )
}
