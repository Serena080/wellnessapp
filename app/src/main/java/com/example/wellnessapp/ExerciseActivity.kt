package com.example.wellnessapp

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.os.CountDownTimer
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class ExerciseActivity : AppCompatActivity(), SensorEventListener {

    // Sensor variables
    private lateinit var sensorManager: SensorManager
    private var stepSensor: Sensor? = null

    // TextToSpeech variable
    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_exercise)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Step sensor setup
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

        if (stepSensor != null) {
            sensorManager.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_UI)
        }

        // Fat calculator
        findViewById<Button>(R.id.calculateFat).setOnClickListener {
            val weight = findViewById<EditText>(R.id.weightInput).text.toString().toDoubleOrNull()
            val height = findViewById<EditText>(R.id.heightInput).text.toString().toDoubleOrNull()

            if (weight != null && height != null && height > 0) {
                val bmi = weight / (height * height)
                findViewById<TextView>(R.id.fatResult).text =
                    "Estimated BMI: %.2f".format(bmi)
            } else {
                findViewById<TextView>(R.id.fatResult).text = "Enter valid values"
            }
        }

        // Workout timer
        findViewById<Button>(R.id.startTimer).setOnClickListener {

            object : CountDownTimer(30000, 1000) {

                override fun onTick(millisUntilFinished: Long) {
                    findViewById<TextView>(R.id.timerText).text =
                        "${millisUntilFinished / 1000}"
                }

                override fun onFinish() {
                    findViewById<TextView>(R.id.timerText).text = "Done!"
                }

            }.start()
        }

        // TextToSpeech initialization
        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts.language = Locale.US
            }
        }

        // AI Coach button
        findViewById<Button>(R.id.coachButton).setOnClickListener {
            tts.speak(
                "Start with stretching for five minutes, then do squats and push ups",
                TextToSpeech.QUEUE_FLUSH,
                null,
                null
            )
        }
    }

    // Step counter update
    override fun onSensorChanged(event: SensorEvent?) {
        val steps = event?.values?.get(0)?.toInt() ?: 0
        findViewById<TextView>(R.id.liveSteps).text = "$steps steps"
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    // Release TextToSpeech when activity closes
    override fun onDestroy() {
        super.onDestroy()
        tts.stop()
        tts.shutdown()
    }
}