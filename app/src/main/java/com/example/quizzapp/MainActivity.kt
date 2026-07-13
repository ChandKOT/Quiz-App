package com.example.quizzapp

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizzapp.ui.QuestionActivity
import kotlin.jvm.java
import android.view.View
import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.animation.ValueAnimator
import android.graphics.Color
import android.os.Build
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.AnimationUtils
import android.widget.TextView
import androidx.annotation.RequiresApi
import com.example.quizzapp.utils.Constants
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView
    private lateinit var textWelcome: TextView

    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val startButton: Button = findViewById(R.id.button_start)
        val editTextName: EditText = findViewById(R.id.name)
        textView = findViewById(R.id.text_main)
        textWelcome = findViewById(R.id.text_welcome)
        val cardView = findViewById<MaterialCardView>(R.id.floatingCard)

        textView.setShadowLayer(6f, 0f, 6f, Color.parseColor("#80000000"))
        textWelcome.setShadowLayer(0.7f, 0f, 2.5f, Color.parseColor("#80000000"))


//        startButton.setShadowLayer(6f, 0f, 4f, Color.parseColor("#80000000"))


//
//        val floatY = PropertyValuesHolder.ofFloat("translationY", -16f, 13f)
//
//        val rotate = PropertyValuesHolder.ofFloat("rotation", -1.0f, 0.6f)

//        val floatingAnimation = ObjectAnimator.ofPropertyValuesHolder(cardView, floatY, rotate).apply {
//            // A long duration (e.g., 3000ms = 3 seconds) keeps it calm and slow
//            duration = 3000
//
//            // AccelerateDecelerate makes the transitions smooth at the turning points
//            interpolator = AccelerateDecelerateInterpolator()
//
//            // Loop infinitely
//            repeatCount = ValueAnimator.INFINITE
//
//            // Reverse the animation direction when it reaches the end (creates the wave cycle)
//            repeatMode = ValueAnimator.REVERSE
//        }

//        floatingAnimation.start()


        startButton.setOnTouchListener { view, event ->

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

        startButton.setOnClickListener {
            if(!editTextName.text.isNullOrEmpty()){
                Intent(this@MainActivity, QuestionActivity::class.java).also{
                    it.putExtra(Constants.USER_NAME, editTextName.text.toString())
                    startActivity(it)
                    finish()
                }
            }else{
                Toast.makeText(this@MainActivity, "Please enter your name", Toast.LENGTH_SHORT).show()
                val shake = AnimationUtils.loadAnimation(this, R.anim.shake_anim)

                cardView.startAnimation(shake)
                textView.requestFocus()
                cardView.performHapticFeedback(android.view.HapticFeedbackConstants.CONFIRM)
            }
        }

    }
}