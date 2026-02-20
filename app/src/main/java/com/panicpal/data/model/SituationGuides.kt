package com.panicpal.data.model

data class SituationGuide(val title: String, val emoji: String, val steps: List<String>, val affirmation: String)

object SituationGuides {
    val guides = listOf(
        SituationGuide(
            "Panic while driving", "🚗",
            listOf(
                "Pull over safely if possible",
                "If you can't pull over: grip the wheel, focus on the road line",
                "4-count breathing: inhale 4, exhale 4 — keep it simple",
                "Turn on the A/C or open a window for fresh air"
            ),
            "You are in control of this car. The panic is a passenger, not the driver."
        ),
        SituationGuide(
            "Panic at work or school", "💼",
            listOf(
                "Excuse yourself to the restroom if possible",
                "If you can't leave: cold water on wrists, discrete breathing",
                "Ground: feel your feet on the floor, hands on the desk",
                "Remember: this will pass in minutes"
            ),
            "No one can tell you're panicking. You look normal."
        ),
        SituationGuide(
            "Panic in a store or public place", "🏪",
            listOf(
                "Find a wall to lean against (physical anchor)",
                "Count items: \"5 red things, 4 blue things...\"",
                "Slow your breathing: inhale 4 counts, exhale 6 counts",
                "You can leave anytime — but try staying"
            ),
            "You can leave anytime. But try staying — the panic will pass."
        ),
        SituationGuide(
            "Panic at night in bed", "🌙",
            listOf(
                "Get out of bed. Sit in a chair. Change the environment.",
                "Splash cold water on your face (dive reflex)",
                "Try a body scan lying down",
                "Don't watch the clock — it increases anxiety"
            ),
            "Nighttime panic is scary but harmless. Your body is safe."
        ),
        SituationGuide(
            "Panic during a social event", "🎉",
            listOf(
                "Step outside for 2 minutes (fresh air)",
                "Text your emergency contact",
                "Physiological sigh: double inhale through nose, long exhale",
                "Splash cold water on your wrists in the restroom"
            ),
            "You don't have to explain. Just take a moment."
        ),
        SituationGuide(
            "Health anxiety panic", "🏥",
            listOf(
                "Remember: Panic vs Heart Attack — if you're reading this clearly, it's likely panic",
                "Ask yourself: \"Am I catastrophizing a normal body sensation?\"",
                "Stop Googling symptoms — it fuels the cycle",
                "Schedule a doctor visit for peace of mind — but right now, breathe"
            ),
            "If you're reading this, you're conscious and thinking clearly — that's a good sign."
        )
    )
}
