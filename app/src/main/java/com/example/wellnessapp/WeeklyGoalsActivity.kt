package com.example.wellnessapp

import android.animation.ObjectAnimator
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class WeeklyGoalsActivity : AppCompatActivity() {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weekly_goals)

        val mondayHeader = findViewById<TextView>(R.id.mondayHeader)
        val mondayContent = findViewById<TextView>(R.id.mondayContent)

        val tuesdayHeader = findViewById<TextView>(R.id.tuesdayHeader)
        val tuesdayContent = findViewById<TextView>(R.id.tuesdayContent)

        val wednesdayHeader = findViewById<TextView>(R.id.wednesdayHeader)
        val wednesdayContent = findViewById<TextView>(R.id.wednesdayContent)

        val thursdayHeader = findViewById<TextView>(R.id.thursdayHeader)
        val thursdayContent = findViewById<TextView>(R.id.thursdayContent)

        val fridayHeader = findViewById<TextView>(R.id.fridayHeader)
        val fridayContent = findViewById<TextView>(R.id.fridayContent)

        val saturdayHeader = findViewById<TextView>(R.id.saturdayHeader)
        val saturdayContent = findViewById<TextView>(R.id.saturdayContent)

        val sundayHeader = findViewById<TextView>(R.id.sundayHeader)
        val sundayContent = findViewById<TextView>(R.id.sundayContent)

        val aiCoachButton = findViewById<Button>(R.id.aiCoachButton)

        val date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())

        mondayHeader.text = "Monday • $date • 20°C Cloudy"
        mondayContent.text = """
Wellness:
• 30 min yoga
• 2L water

Fitness:
• 20 squats
• 15 pushups

Diet:
• Oatmeal + fruits
• Grilled chicken lunch

Rest:
• 8 hours sleep

Meditation:
• 10 min breathing

Quote:
• Progress is progress
        """.trimIndent()

        tuesdayHeader.text = "Tuesday • $date • 22°C Sunny"
        tuesdayContent.text = """
Wellness:
• 15 min stretching

Fitness:
• Core workout

Diet:
• Smoothie breakfast
• Fish + vegetables

Rest:
• 7 hours sleep

Meditation:
• Gratitude breathing

Quote:
• Stay consistent
        """.trimIndent()

        wednesdayHeader.text = "Wednesday • $date • 21°C Rainy"
        wednesdayContent.text = """
Wellness:
• 20 min walking

Fitness:
• Leg workout

Diet:
• Avocado toast
• Brown rice + beans

Rest:
• 8 hours sleep

Meditation:
• Calm breathing

Quote:
• Keep showing up
""".trimIndent()

        thursdayHeader.text = "Thursday • $date • 23°C Sunny"
        thursdayContent.text = """
Wellness:
• Stretch shoulders

Fitness:
• Arm exercises

Diet:
• Eggs + fruits
• Chicken salad

Rest:
• 7 hours sleep

Meditation:
• Gratitude focus

Quote:
• Small wins matter
""".trimIndent()

        fridayHeader.text = "Friday • $date • 24°C Clear"
        fridayContent.text = """
Wellness:
• Hydrate often

Fitness:
• Full body workout

Diet:
• Smoothie bowl
• Fish + greens

Rest:
• 8 hours sleep

Meditation:
• Silent breathing

Quote:
• Finish strong
""".trimIndent()

        saturdayHeader.text = "Saturday • $date • 20°C Rainy"
        saturdayContent.text = """
Wellness:
• Light stretching

Fitness:
• Cardio session

Diet:
• Oats + berries
• Vegetable soup

Rest:
• 9 hours sleep

Meditation:
• Slow breathing

Quote:
• Recharge today
""".trimIndent()

        sundayHeader.text = "Sunday • $date • 19°C Cloudy"
        sundayContent.text = """
Wellness:
• Deep relaxation

Fitness:
• Recovery walk

Diet:
• Fresh fruits
• Light proteins

Rest:
• 9 hours sleep

Meditation:
• Reflection practice

Quote:
• Prepare for a new week
""".trimIndent()
        mondayHeader.setOnClickListener {
            toggleCard(mondayContent)
        }

        tuesdayHeader.setOnClickListener {
            toggleCard(tuesdayContent)
        }

        wednesdayHeader.setOnClickListener {
            toggleCard(wednesdayContent) }
        thursdayHeader.setOnClickListener {
            toggleCard(thursdayContent) }
        fridayHeader.setOnClickListener {
            toggleCard(fridayContent) }
        saturdayHeader.setOnClickListener {
            toggleCard(saturdayContent) }
        sundayHeader.setOnClickListener {
            toggleCard(sundayContent) }

        tts = TextToSpeech(this) {
            tts.language = Locale.US
        }

        aiCoachButton.setOnClickListener {
            tts.speak(
                "Today's specialist advice: hydrate early, stretch before exercise, and avoid late heavy meals.",
                TextToSpeech.QUEUE_FLUSH,
                null,
                null
            )
        }

        animateCard(findViewById(R.id.mondayCard))
        animateCard(findViewById(R.id.tuesdayCard))
        animateCard(findViewById(R.id.wednesdayCard))
        animateCard(findViewById(R.id.thursdayCard))
        animateCard(findViewById(R.id.fridayCard))
        animateCard(findViewById(R.id.saturdayCard))
        animateCard(findViewById(R.id.sundayCard))
    }

    private fun toggleCard(view: View) {
        if (view.visibility == View.GONE) {
            view.visibility = View.VISIBLE
        } else {
            view.visibility = View.GONE
        }
    }

    private fun animateCard(view: View) {
        ObjectAnimator.ofFloat(view, "translationX", -200f, 0f).apply {
            duration = 1200
            start()
        }
    }
}