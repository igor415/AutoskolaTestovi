package com.varivoda.igor.autokola_testovi2019.ui.firstaid


import android.content.Context
import org.json.JSONArray

enum class FirstAidCategory(val title: String) {
    BASICS("Osnove prve pomoći"),
    TRAFFIC_ACCIDENT("Prometna nesreća"),
    UNCONSCIOUSNESS("Gubitak svijesti"),
    RESUSCITATION("Oživljavanje"),
    BLEEDING("Krvarenje"),
    SHOCK("Šok"),
    WOUNDS("Rane i ozljede"),
    FRACTURES("Prijelomi i imobilizacija"),
    BURNS("Opekline"),
    CHOKING("Gušenje"),
    POISONING("Otrovanja"),
    TRANSPORT("Transport unesrećenih"),
    EQUIPMENT("Oprema prve pomoći")
}

data class FirstAidQuestion(
    val id: Int,
    val category: FirstAidCategory,
    val question: String,
    val answer: String
)

object FirstAidData {

    private var cachedQuestions: List<FirstAidQuestion>? = null

    @Synchronized
    fun getQuestions(context: Context): List<FirstAidQuestion> {

        cachedQuestions?.let { return it }

        val json = context.assets
            .open("first_aid/questions.json")
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }

        val jsonArray = JSONArray(json)

        val questions = List(jsonArray.length()) { index ->

            val item = jsonArray.getJSONObject(index)

            FirstAidQuestion(
                id = item.getInt("id"),
                category = FirstAidCategory.valueOf(
                    item.getString("category")
                ),
                question = item.getString("question"),
                answer = item.getString("answer")
            )
        }

        cachedQuestions = questions

        return questions
    }
    private var cachedProcedures: List<FirstAidProcedure>? = null

    @Synchronized
    fun getProcedures(context: Context): List<FirstAidProcedure> {

        cachedProcedures?.let { return it }

        val json = context.assets
            .open("first_aid/procedures.json")
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }

        val jsonArray = JSONArray(json)

        val procedures = List(jsonArray.length()) { index ->

            val item = jsonArray.getJSONObject(index)
            val stepsArray = item.getJSONArray("steps")

            FirstAidProcedure(
                id = item.getInt("id"),
                title = item.getString("title"),
                icon = item.getString("icon"),
                description = item.getString("description"),
                steps = List(stepsArray.length()) { stepIndex ->
                    stepsArray.getString(stepIndex)
                },
                warning = item.getString("warning"),
                imageResource = if (item.isNull("imageResource")) {
                    null
                } else {
                    item.optString("imageResource")
                        .takeIf { it.isNotBlank() }
                }
            )
        }

        cachedProcedures = procedures

        return procedures
    }

    private var cachedQuizQuestions: List<FirstAidQuizQuestion>? = null

    @Synchronized
    fun getQuizQuestions(
        context: Context
    ): List<FirstAidQuizQuestion> {

        cachedQuizQuestions?.let { return it }

        val json = context.assets
            .open("first_aid/quiz_questions.json")
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }

        val jsonArray = JSONArray(json)

        val questions = List(jsonArray.length()) { index ->

            val item = jsonArray.getJSONObject(index)
            val choicesArray = item.getJSONArray("choices")

            FirstAidQuizQuestion(
                id = item.getInt("id"),
                category = FirstAidCategory.valueOf(
                    item.getString("category")
                ),
                question = item.getString("question"),
                choices = List(choicesArray.length()) {
                    choicesArray.getString(it)
                },
                correctAnswer = item.getInt("correctAnswer"),
                explanation = item.getString("explanation")
            )
        }

        require(questions.all {
            it.choices.size == 3 &&
                    it.correctAnswer in it.choices.indices
        })

        cachedQuizQuestions = questions

        return questions
    }
}
data class FirstAidProcedure(
    val id: Int,
    val title: String,
    val icon: String,
    val description: String,
    val steps: List<String>,
    val warning: String,
    val imageResource: String? = null
)

data class FirstAidQuizQuestion(
    val id: Int,
    val category: FirstAidCategory,
    val question: String,
    val choices: List<String>,
    val correctAnswer: Int,
    val explanation: String
) {

    fun shuffleChoices(): FirstAidQuizQuestion {

        val shuffled = choices
            .withIndex()
            .shuffled()

        return copy(
            choices = shuffled.map { it.value },
            correctAnswer = shuffled.indexOfFirst {
                it.index == correctAnswer
            }
        )
    }
}


enum class FirstAidTipCategory(val title: String) {
    PREPARATION("Prije ispita"),
    EXAM("Tijekom ispita"),
    AFTER_EXAM("Nakon ispita")
}

data class FirstAidTip(
    val id: Int,
    val title: String,
    val description: String,
    val category: FirstAidTipCategory
)

object FirstAidTipsData {

    val tips = listOf(

        FirstAidTip(
            id = 1,
            title = "Provjeri termin i dokumente",
            description = "Na vrijeme provjeri mjesto i termin održavanja ispita te potrebnu dokumentaciju kod svoje autoškole ili organizatora ispita.",
            category = FirstAidTipCategory.PREPARATION
        ),

        FirstAidTip(
            id = 2,
            title = "Uči s razumijevanjem",
            description = "Nemoj samo pamtiti odgovore napamet. Pokušaj razumjeti svrhu svakog postupka i zašto je važan njegov pravilan redoslijed.",
            category = FirstAidTipCategory.PREPARATION
        ),

        FirstAidTip(
            id = 3,
            title = "Vježbaj praktične postupke",
            description = "Ponovi postupke koje si učio tijekom praktične obuke. Ako nisi siguran u izvođenje pojedinog postupka, zatraži pomoć predavača.",
            category = FirstAidTipCategory.PREPARATION
        ),

        FirstAidTip(
            id = 4,
            title = "Redovito rješavaj kvizove",
            description = "Rješavaj kvizove znanja i obrati posebnu pozornost na pitanja na koja nisi točno odgovorio.",
            category = FirstAidTipCategory.PREPARATION
        ),

        FirstAidTip(
            id = 5,
            title = "Nemoj učiti u posljednji trenutak",
            description = "Rasporedi učenje na nekoliko dana. Večer prije ispita kratko ponovi gradivo i dovoljno se naspavaj.",
            category = FirstAidTipCategory.PREPARATION
        ),

        FirstAidTip(
            id = 6,
            title = "Pažljivo poslušaj pitanje",
            description = "Prije odgovaranja saslušaj cijelo pitanje. Ako ti nešto nije jasno, zamoli ispitivača da ponovi ili pojasni pitanje.",
            category = FirstAidTipCategory.EXAM
        ),

        FirstAidTip(
            id = 7,
            title = "Odgovaraj svojim riječima",
            description = "Govori jasno i razumljivo. Važno je pokazati da razumiješ postupak, a ne samo ponoviti naučenu definiciju.",
            category = FirstAidTipCategory.EXAM
        ),

        FirstAidTip(
            id = 8,
            title = "Pazi na redoslijed postupaka",
            description = "Prilikom praktičnog zadatka slijedi redoslijed koraka koji si naučio na obuci. Nemoj žuriti niti preskakati važne korake.",
            category = FirstAidTipCategory.EXAM
        ),

        FirstAidTip(
            id = 9,
            title = "Ne zaboravi sigurnost",
            description = "Kod pružanja prve pomoći uvijek uzmi u obzir opasnosti na mjestu nesreće te vlastitu sigurnost i sigurnost drugih.",
            category = FirstAidTipCategory.EXAM
        ),

        FirstAidTip(
            id = 10,
            title = "Ostani smiren",
            description = "Ako se ne možeš odmah sjetiti odgovora, razmisli o situaciji i svrsi postupka. Nemoj dopustiti da te jedno teško pitanje obeshrabri.",
            category = FirstAidTipCategory.EXAM
        ),

        FirstAidTip(
            id = 11,
            title = "Ako ne položiš, nastavi vježbati",
            description = "Pokušaj saznati u kojem dijelu gradiva trebaš dodatnu pripremu. Provjeri s organizatorom uvjete ponovnog izlaska na ispit.",
            category = FirstAidTipCategory.AFTER_EXAM
        ),

        FirstAidTip(
            id = 12,
            title = "Redovito obnavljaj znanje",
            description = "Znanje prve pomoći korisno je i nakon položenog ispita. Povremeno ponovi gradivo i sudjeluj u praktičnim edukacijama.",
            category = FirstAidTipCategory.AFTER_EXAM
        )
    )
}