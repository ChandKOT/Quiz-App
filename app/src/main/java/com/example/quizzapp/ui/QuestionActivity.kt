package com.example.quizzapp.ui

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.quizzapp.R
import com.example.quizzapp.model.Questions
import com.example.quizzapp.utils.Constants
import androidx.core.graphics.toColorInt

class QuestionActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var progressBar: ProgressBar
    private lateinit var textViewProgress: TextView
    private lateinit var textViewQuestion: TextView
    private lateinit var flagImage: ImageView

    private lateinit var textViewOptionOne: TextView
    private lateinit var textViewOptionTwo: TextView
    private lateinit var textViewOptionThree: TextView
    private lateinit var textViewOptionFour: TextView
    private lateinit var checkButton: Button
    private var questionsCounter = 0
    private lateinit var questionsList: MutableList<Questions>
    private var selectedAnswer = 0
    private lateinit var currentQuestion: Questions
    private var answered = false
    private lateinit var name: String
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_question)

        progressBar = findViewById(R.id.progress_bar)
        textViewProgress = findViewById(R.id.text_view_progress)
        textViewQuestion = findViewById(R.id.question_text_view)
        flagImage = findViewById(R.id.image_flag)
        checkButton = findViewById(R.id.button_check)

        textViewOptionOne = findViewById(R.id.text_view_option_one)
        textViewOptionTwo = findViewById(R.id.text_view_option_two)
        textViewOptionThree = findViewById(R.id.text_view_option_three)
        textViewOptionFour = findViewById(R.id.text_view_option_four)

        textViewOptionOne.setOnClickListener(this)
        textViewOptionTwo.setOnClickListener(this)
        textViewOptionThree.setOnClickListener(this)
        textViewOptionFour.setOnClickListener(this)
        checkButton.setOnClickListener(this)


        val toolbar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        checkButton.setShadowLayer(6f, 0f, 4f, "#80000000".toColorInt())
        textViewQuestion.setShadowLayer(1f, 0f, 2f, "#80000000".toColorInt())

        checkButton.setOnTouchListener { view, event ->

            when (event.action) {

                MotionEvent.ACTION_DOWN -> {

                    view.animate()
                        .scaleX(0.95f)
                        .scaleY(0.95f)
                        .setDuration(30)
                        .start()
                }

                MotionEvent.ACTION_UP,
                MotionEvent.ACTION_CANCEL -> {

                    view.animate()
                        .scaleX(1.0f)
                        .scaleY(1.0f)
                        .setDuration(100)
                        .start()
                }
            }
            false
        }


        questionsList = Constants.getQuestions()
        Log.d("QuestionSize", "${questionsList.size}")

        showNextQuestion()

        if(intent.hasExtra(Constants.USER_NAME)){
            name = intent.getStringExtra(Constants.USER_NAME)!!
        }
    }

    private fun showNextQuestion(){
        if(questionsCounter < questionsList.size){
            currentQuestion = questionsList[questionsCounter]
            checkButton.text = "CHECK"

            resetOptions()
            val question = questionsList[questionsCounter]
            flagImage.setImageResource(question.image)
            progressBar.progress = questionsCounter
            textViewProgress.text = "$questionsCounter/${progressBar.max}"
            textViewQuestion.text = question.question
            textViewOptionOne.text = question.optionOne
            textViewOptionTwo.text = question.optionTwo
            textViewOptionThree.text = question.optionThree
            textViewOptionFour.text = question.optionFour

        }else{
            checkButton.text = "FINISH"
            Intent(this, ResultActivity::class.java).also{
                it.putExtra(Constants.USER_NAME, name)
                it.putExtra(Constants.TOTAL_QUESTIONS, questionsList.size)
                it.putExtra(Constants.Score, score)
                startActivity(it)
            }
        }

        questionsCounter++
        answered = false
    }

    fun resetOptions(){
        val options = mutableListOf<TextView>()
        options.add(textViewOptionOne)
        options.add(textViewOptionTwo)
        options.add(textViewOptionThree)
        options.add(textViewOptionFour)

        for(option in options){
            option.setTextColor("#7A8089".toColorInt())
            option.typeface = Typeface.DEFAULT
            option.background = ContextCompat.getDrawable(
                this,
                R.drawable.default_option_border_bg
            )
        }
    }

    private fun selectedOption(textView: TextView, selectedOptionNum: Int){
        resetOptions()

        selectedAnswer = selectedOptionNum

        textView.setTextColor("#363A43".toColorInt())
        textView.setTypeface(textView.typeface, Typeface.BOLD)
        textView.background = ContextCompat.getDrawable(
            this,
            R.drawable.selected_option_border_bg
        )
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun onClick(view: View?) {
        when(view?.id){
            R.id.text_view_option_one -> {
                selectedOption(textViewOptionOne, 1)
            }
            R.id.text_view_option_two -> {
                selectedOption(textViewOptionTwo, 2)
            }
            R.id.text_view_option_three -> {
                selectedOption(textViewOptionThree, 3)
            }
            R.id.text_view_option_four -> {
                selectedOption(textViewOptionFour, 4)
            }
            R.id.button_check ->{
                if(!answered){
                    checkAnswer()
                }else{
                    showNextQuestion()
                }
                selectedAnswer = 0
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.R)
    private fun checkAnswer(){
        answered = true

        if(selectedAnswer == currentQuestion.correctAnswer){
            score++
            highlightAnswer(selectedAnswer)
        }
        else{
            val shake = AnimationUtils.loadAnimation(this, R.anim.shake_anim)
            when(selectedAnswer){
                1->{
                    textViewOptionOne.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_option_border_bg
                    );
                    textViewOptionOne.startAnimation(shake);
                    textViewOptionOne.performHapticFeedback(android.view.HapticFeedbackConstants.CONFIRM)
                }
                2->{
                    textViewOptionTwo.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_option_border_bg
                    );
                    textViewOptionTwo.startAnimation(shake);
                    textViewOptionTwo.performHapticFeedback(android.view.HapticFeedbackConstants.CONFIRM)
                }
                3->{
                    textViewOptionThree.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_option_border_bg
                    );
                    textViewOptionThree.startAnimation(shake);
                    textViewOptionThree.performHapticFeedback(android.view.HapticFeedbackConstants.CONFIRM)
                }
                4->{
                    textViewOptionFour.background = ContextCompat.getDrawable(
                        this,
                        R.drawable.wrong_option_border_bg
                    );
                    textViewOptionFour.startAnimation(shake);
                    textViewOptionFour.performHapticFeedback(android.view.HapticFeedbackConstants.CONFIRM)
                }
            }
        }
        checkButton.text = "NEXT"
        showSolution()
    }

    private fun showSolution(){
        selectedAnswer = currentQuestion.correctAnswer
        highlightAnswer(selectedAnswer)
    }

    private fun highlightAnswer(answer: Int){
        when(answer){
            1->{
                textViewOptionOne.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_option_border_bg
                )
            }
            2->{
                textViewOptionTwo.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_option_border_bg
                )
            }
            3->{
                textViewOptionThree.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_option_border_bg
                )
            }
            4->{
                textViewOptionFour.background = ContextCompat.getDrawable(
                    this,
                    R.drawable.correct_option_border_bg
                )
            }
        }
    }

}