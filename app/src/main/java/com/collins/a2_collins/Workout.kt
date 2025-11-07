package com.collins.a2_collins

import java.io.Serializable

open class Workout: Serializable {

    // Properties
    var workoutName: String
    var workoutType: WorkoutType
    var duration: Int
    var intensity: IntensityType


    // Constructor
    constructor(
        workoutName: String,
        workoutType: WorkoutType,
        duration: Int,
        intensity: IntensityType
    ) {
        this.workoutName = workoutName
        this.workoutType = workoutType
        this.duration = duration
        this.intensity = intensity
    }

    // Methods
    open fun caloriesBurned(): Double {

        return 0.0
    }

    open fun intensityFactor(): Double {
        return when (intensity) {
            IntensityType.LOW -> 0.8
            IntensityType.MEDIUM -> 1.0
            IntensityType.HIGH -> 1.2
        }
    }

    override fun toString(): String {
        return "Workout(workoutName='$workoutName', workoutType=$workoutType, duration=$duration, intensity=$intensity)"
    }


}