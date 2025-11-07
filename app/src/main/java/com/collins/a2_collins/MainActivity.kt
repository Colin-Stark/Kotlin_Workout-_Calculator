package com.collins.a2_collins

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.collins.a2_collins.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var workoutType: WorkoutType = WorkoutType.CARDIO
        var intensityLevel: IntensityType = IntensityType.LOW


        binding.toggleButton.check(binding.cardioBtn.id)
        binding.intensityToggleButton.check(binding.lowIntensityBtn.id)


        binding.toggleButton.addOnButtonCheckedListener {
            group, checkedId, isChecked ->
            if (isChecked) {

                when (checkedId) {
                    binding.cardioBtn.id -> workoutType = WorkoutType.CARDIO
                    binding.strengthBtn.id -> workoutType = WorkoutType.STRENGTH
                    binding.flexibilityBtn.id -> workoutType = WorkoutType.FLEXIBILITY
                }
            }
//            else {
//                if (group.checkedButtonId == View.NO_ID) {
//                    Log.d("ToggleButton", "No button selected")
//                }
//            }
        }
        binding.intensityToggleButton.addOnButtonCheckedListener {
            group, checkedId, isChecked ->
            if (isChecked) {
                when (checkedId) {
                    binding.lowIntensityBtn.id -> intensityLevel = IntensityType.LOW
                   binding.mediumIntensityBtn.id -> intensityLevel = IntensityType.MEDIUM
                    binding.highIntensityBtn.id -> intensityLevel = IntensityType.HIGH
                }
            }
//            else {
//                if (group.checkedButtonId == View.NO_ID) { //Gotten from AI
//                    Log.d("IntensityToggleButton", "No button selected")
//                }
//            }
        }

        binding.resetFormBtn.setOnClickListener {
            binding.workOutNameTextField.editText?.setText("")
            binding.durationTextField.editText?.setText("")
            binding.stretchSwitch.isChecked = false
            binding.warmUpSwitch.isChecked = false
            binding.coolDownSwitch.isChecked = false
            binding.bonusWorkoutSwitch.isChecked = false
            binding.toggleButton.check(binding.cardioBtn.id)
            binding.intensityToggleButton.check(binding.lowIntensityBtn.id)
            binding.workOutNameTextField.error = null
            binding.durationTextField.error = null
        }

        binding.logWorkoutBtn.setOnClickListener {

            val workoutName = binding.workOutNameTextField.editText?.text.toString()
            val duration = binding.durationTextField.editText?.text.toString()
            val stretching = binding.stretchSwitch.isChecked
            val warmUp = binding.warmUpSwitch.isChecked
            val coolDown = binding.coolDownSwitch.isChecked
            val bonusWorkout = binding.bonusWorkoutSwitch.isChecked

            if (
                workoutName.isEmpty() ||
                workoutName.trim() == "" ||
                workoutName.length < 3
            ) {
                binding.workOutNameTextField.error = "Workout name is required and must be at least 3 characters"
            }
            else{
                binding.workOutNameTextField.error = null
            }

            if (
                duration.isEmpty() ||
                duration.toIntOrNull() == null ||
                duration.toInt() <= 0
                ) {
                binding.durationTextField.error = "Duration is required and must be a positive number"
            }
            else{
                binding.durationTextField.error = null
            }

            // if cardioBtn is checked then We initialize a cardio workout class
            //else if strengthBtn is checked we initialize a strength workout class
            //else we initialize a flexibility workout class
            if (
                workoutName.isNotEmpty() &&
                workoutName.trim() != "" &&
                workoutName.length >= 3 &&
                duration.isNotEmpty() &&
                duration.toIntOrNull() != null &&
                duration.toInt() > 0
            ) {
                val workout: Workout = when (workoutType) {
                    WorkoutType.CARDIO -> CardioWorkout(
                        workoutName,
                        duration.toInt(),
                        intensityLevel,
                        stretching,
                        warmUp,
                        coolDown,
                        bonusWorkout
                    )
                    WorkoutType.STRENGTH -> StrengthWorkout(
                        workoutName,
                        duration.toInt(),
                        intensityLevel,
                        stretching,
                        warmUp,
                        coolDown,
                        bonusWorkout
                    )
                    WorkoutType.FLEXIBILITY -> FlexibilityWorkout(
                        workoutName,
                        duration.toInt(),
                        intensityLevel,
                        stretching,
                        warmUp,
                        coolDown,
                        bonusWorkout
                    )
                }

                val summaryIntent = Intent(this, Summary::class.java)
                summaryIntent.putExtra("WORKOUT", workout)
                startActivity(summaryIntent)

            }


        }
    }
}