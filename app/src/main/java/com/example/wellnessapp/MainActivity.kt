package com.example.wellnessapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Bind buttons using IDs
        val healthButton = findViewById<Button>(R.id.health_recipes)
        val nutritionButton = findViewById<Button>(R.id.nutrition_advice)
        val exerciseButton = findViewById<Button>(R.id.start_exercise)
        val meditationButton = findViewById<Button>(R.id.meditation)
        val motivationButton = findViewById<Button>(R.id.daily_motivation)
        val hydrationButton = findViewById<Button>(R.id.hydration_alert)
        val progressButton = findViewById<Button>(R.id.check_progress)
        val weeklyGoalsButton = findViewById<Button>(R.id.weekly_goals)
//        val learnMoreButton = findViewById<Button>(R.id.learn_more)

        // Explicit intents
        healthButton.setOnClickListener {
            val intent = Intent(applicationContext, HealthActivity::class.java)
            startActivity(intent)
        }

        nutritionButton.setOnClickListener {
            val intent = Intent(applicationContext, NutritionActivity::class.java)
            startActivity(intent)
        }

        exerciseButton.setOnClickListener {
            val intent = Intent(applicationContext, ExerciseActivity::class.java)
            startActivity(intent)
        }

        meditationButton.setOnClickListener {
            val intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)
        }

        motivationButton.setOnClickListener {
            val intent = Intent(applicationContext, MotivationActivity::class.java)
            startActivity(intent)
        }

        hydrationButton.setOnClickListener {
            val intent = Intent(applicationContext, HydrationActivity::class.java)
            startActivity(intent)
        }

        progressButton.setOnClickListener {
            val intent = Intent(applicationContext, ProgressActivity::class.java)
            startActivity(intent)
        }

        weeklyGoalsButton.setOnClickListener {
            val intent = Intent(applicationContext, WeeklyGoalsActivity::class.java)
            startActivity(intent)
        }

        // Implicit intent → open browser
//        learnMoreButton.setOnClickListener {
//            val intent = Intent(
//                Intent.ACTION_VIEW,
//                Uri.parse("https://www.healthline.com/health/how-to-maintain-a-healthy-lifestyle")
//            )
//            startActivity(intent)
//        }

        val titleText = findViewById<TextView>(R.id.titleText)
        val mainImage = findViewById<ImageView>(R.id.mainImage)

        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up)

        titleText.startAnimation(fadeIn)
        mainImage.startAnimation(slideUp)

        healthButton.startAnimation(slideUp)
        nutritionButton.startAnimation(slideUp)
        exerciseButton.startAnimation(slideUp)
        meditationButton.startAnimation(slideUp)
        hydrationButton.startAnimation(slideUp)
        motivationButton.startAnimation(slideUp)
        weeklyGoalsButton.startAnimation(slideUp)
        progressButton.startAnimation(slideUp)




    }
}