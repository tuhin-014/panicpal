package com.panicpal.data.model

object CompanionMessages {
    val defaultMessages = listOf(
        "Hey there! I'm Pal. I'm right here with you. 💚",
        "Rough day? I'm right here.",
        "Remember: you've survived 100% of your worst days.",
        "Fun fact: slow exhales activate your vagus nerve. Science is cool.",
        "Just checking in. How are you today?",
        "You're building a toolkit for tough moments. That's brave.",
        "Take a deep breath with me. Ready?",
        "You don't have to be okay all the time. That's okay."
    )

    fun messageForDaysSinceAttack(days: Int): String? {
        return if (days > 0) "You haven't logged an attack in $days day${if (days > 1) "s" else ""}. That's progress! 🎉" else null
    }

    fun messageForSessionCount(count: Int): String? {
        return if (count > 0) "You've used PanicPal $count time${if (count > 1) "s" else ""}. You're building a toolkit." else null
    }
}
