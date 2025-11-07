package com.collins.a2_collins

class FlexibilityWorkout: Workout {
    // Properties
    var baseRate=5.0

    var stretching: Boolean=false
    var warmUp : Boolean=false
    var coolDown : Boolean=false
    var bonusWorkout: Boolean = false
    var totalCalorieBurned: Double=0.0

    // Constructor
    constructor(
        workoutName: String,
        duration: Int,
        intensity: IntensityType,
        stretching: Boolean=false,
        warmUp: Boolean=false,
        coolDown: Boolean=false,
        bonusWorkout: Boolean=false

    ): super(
        workoutName,
        WorkoutType.FLEXIBILITY,
        duration,
        intensity)
    {
        this.duration = duration
        this.stretching = stretching
        this.warmUp = warmUp
        this.coolDown = coolDown
        this.bonusWorkout= bonusWorkout

    }

    // Methods
    fun calculateExtraCalories(): Double {
        if (stretching) {
            totalCalorieBurned += 20
        }
        if (warmUp) {
            totalCalorieBurned += 30
        }
        if (coolDown) {
            totalCalorieBurned += 15
        }
        if (bonusWorkout) {
            totalCalorieBurned *= 1.10 // Increase total by 10%
        }
        return totalCalorieBurned
    }

    override fun caloriesBurned(): Double {
        totalCalorieBurned = baseRate * intensityFactor() * duration
        calculateExtraCalories()
        return totalCalorieBurned
    }

    override fun toString(): String {
        return """
            Workout Name: $workoutName
            Workout Type: $workoutType
            Duration: $duration minutes
            Intensity: $intensity
            Stretching: $stretching
            Warm-up: $warmUp
            Cool-down: $coolDown
            Bonus Workout: $bonusWorkout
            Total Calories Burned: ${"%.2f".format(caloriesBurned())} calories
        """.trimIndent()
    }

}