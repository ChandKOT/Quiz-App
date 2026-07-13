package com.example.quizzapp.utils

import com.example.quizzapp.R
import com.example.quizzapp.model.Questions

object Constants {

    const val USER_NAME: String = "user_name"
    const val TOTAL_QUESTIONS: String = "total_questions"
    const val Score: String = "correct_answers"

    fun getQuestions(): MutableList<Questions> {
        val questions = mutableListOf<Questions>()

        // Structure: Pair(CountryName to DrawableResourceId) to List(3 similar alternative options)
        val rawData = listOf(
            ("Afghanistan" to R.drawable.af) to listOf("Australia", "Armenia", "Austria"),
            ("Albania" to R.drawable.al) to listOf("Andorra", "Algeria", "Angola"),
            ("Algeria" to R.drawable.dz) to listOf("Angola", "Andorra", "Azerbaijan"),
            ("Bahamas" to R.drawable.bs) to listOf("Bahrain", "Angola", "Bolivia"),
            ("Belgium" to R.drawable.be) to listOf("Botswana", "Brunei", "Bhutan"),
            ("Austria" to R.drawable.at) to listOf("Barbados", "Belarus", "Czechia"),
            ("Argentina" to R.drawable.ar) to listOf("Africa", "Finland", "Estonia"),
            ("Armenia" to R.drawable.am) to listOf("Australia", "Azerbaijan", "Sweden"),
            ("Suriname" to R.drawable.sr) to listOf("Syria", "Bahrain", "Sri Lanka"),
            ("Syria" to R.drawable.sy) to listOf("Vanuatu", "Yemen", "Zambia")
            // Easily copy-paste additional countries down here following the exact same rhythm
        )

        rawData.forEachIndexed { index, (countryData, alternatives) ->
            val (countryName, drawableId) = countryData

            // Combine the right answer with wrong ones, then randomize positions
            val options = (alternatives + countryName).shuffled()
            val correctIndex = options.indexOf(countryName) + 1 // 1-indexed matching your system

            questions.add(
                Questions(
                    id = index + 1,
                    question = "Which country does this flag belong to?",
                    image = drawableId,
                    optionOne = options[0],
                    optionTwo = options[1],
                    optionThree = options[2],
                    optionFour = options[3],
                    correctAnswer = correctIndex
                )
            )
        }

        return questions
    }
}