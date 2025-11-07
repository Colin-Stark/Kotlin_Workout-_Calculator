package com.collins.a2_collins

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.collins.a2_collins.databinding.ActivitySummaryBinding
import com.google.android.material.snackbar.Snackbar

class Summary : AppCompatActivity() {
    lateinit var binding: ActivitySummaryBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        binding = ActivitySummaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if(intent == null){
            Snackbar.make(
                binding.root,
                "No workout data available",
                Snackbar.LENGTH_INDEFINITE
            ).show()
        }
        else{



            val workoutSummary : Workout = intent.getSerializableExtra("WORKOUT") as Workout
            binding.caloriesBurnedTextView.text = String.format("%.2f kcal", workoutSummary.caloriesBurned())
            binding.workoutTypeTextView.text = "Workout Type: " + workoutSummary.workoutType.toString().lowercase()
            binding.durationTextView.text = "Duration: " + workoutSummary.duration.toString() + " minutes"
            binding.intensityTextView.text = "Intensity: " + workoutSummary.intensity.toString().lowercase()


            when (workoutSummary) {
                is CardioWorkout -> {
                    binding.stretchLayout.visibility = if (workoutSummary.stretching) View.VISIBLE else View.GONE
                    binding.warmUpLayout.visibility = if (workoutSummary.warmUp) View.VISIBLE else View.GONE
                    binding.coolDownLayout.visibility = if (workoutSummary.coolDown) View.VISIBLE else View.GONE
                    binding.bonusLayout.visibility = if (workoutSummary.bonusWorkout) View.VISIBLE else View.GONE
                }
                is StrengthWorkout -> {
                    binding.stretchLayout.visibility = if (workoutSummary.stretching) View.VISIBLE else View.GONE
                    binding.warmUpLayout.visibility = if (workoutSummary.warmUp) View.VISIBLE else View.GONE
                    binding.coolDownLayout.visibility = if (workoutSummary.coolDown) View.VISIBLE else View.GONE
                    binding.bonusLayout.visibility = if (workoutSummary.bonusWorkout) View.VISIBLE else View.GONE
                }
                is FlexibilityWorkout -> {
                    binding.stretchLayout.visibility = if (workoutSummary.stretching) View.VISIBLE else View.GONE
                    binding.warmUpLayout.visibility = if (workoutSummary.warmUp) View.VISIBLE else View.GONE
                    binding.coolDownLayout.visibility = if (workoutSummary.coolDown) View.VISIBLE else View.GONE
                    binding.bonusLayout.visibility = if (workoutSummary.bonusWorkout) View.VISIBLE else View.GONE
                }
                else -> {
                    binding.stretchLayout.visibility = View.GONE
                    binding.warmUpLayout.visibility = View.GONE
                    binding.coolDownLayout.visibility = View.GONE
                    binding.bonusLayout.visibility = View.GONE
                }
            }



        }

    }
}