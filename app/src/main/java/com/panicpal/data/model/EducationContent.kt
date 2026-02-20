package com.panicpal.data.model

data class Lesson(val title: String, val content: String)

object EducationContent {
    val lessons = listOf(
        Lesson(
            "What is a panic attack?",
            "Your fight-or-flight system misfiring. Your brain detects danger that isn't there and floods your body with adrenaline. The result? Racing heart, shortness of breath, dizziness, tingling.\n\nIt's not dangerous — just deeply uncomfortable. Your body is doing exactly what it's designed to do... just at the wrong time."
        ),
        Lesson(
            "Why your heart races",
            "When your brain triggers fight-or-flight, adrenaline surges through your bloodstream. Your heart pumps faster to send blood to your muscles — preparing you to run from a tiger.\n\nThe problem? There's no tiger. But your body doesn't know that. The racing heart is your body doing its job. It's strong, and it's protecting you."
        ),
        Lesson(
            "The panic cycle",
            "Here's how panic feeds itself:\n\n1. You notice a body sensation (heart racing, dizziness)\n2. You interpret it as dangerous (\"Am I having a heart attack?\")\n3. Fear response kicks in, making symptoms worse\n4. Worse symptoms = more fear = more symptoms\n\nUnderstanding this cycle is the first step to breaking it. When you know what's happening, the fear loses its power."
        ),
        Lesson(
            "Why panic attacks always end",
            "Your body physically cannot sustain a panic attack. Here's why:\n\n• Adrenaline is metabolized in 10-20 minutes\n• Your parasympathetic nervous system eventually kicks in\n• Your body has a built-in \"brake pedal\"\n\nNo matter how intense it feels, it will peak and then subside. Usually within 10-20 minutes. Always."
        ),
        Lesson(
            "Panic attack vs heart attack",
            "PANIC ATTACK:\n• Tingling in hands/feet\n• Racing thoughts\n• Feeling of unreality\n• Peaks in ~10 minutes\n• Often happens at rest\n\nHEART ATTACK:\n• Crushing chest pressure\n• Pain in left arm/jaw\n• Cold sweat\n• Symptoms worsen over time\n• Often during exertion\n\nWhen in doubt, call 911. But if you're reading this clearly and thinking rationally, it's very likely panic."
        ),
        Lesson(
            "Common triggers",
            "• Caffeine — stimulates your nervous system\n• Poor sleep — lowers your threshold for anxiety\n• Stress accumulation — the \"straw that breaks the camel's back\"\n• Hyperventilation — breathing too fast changes blood CO₂\n• Health anxiety — Googling symptoms fuels fear\n• Major life changes — even positive ones\n• Hormonal changes\n• Dehydration\n\nTracking your attacks in the journal can help identify YOUR specific triggers."
        ),
        Lesson(
            "Why avoidance makes it worse",
            "When you avoid a situation because of panic, your brain learns: \"That was dangerous. Good thing we escaped.\"\n\nBut it wasn't dangerous. By avoiding it, you confirmed the false alarm.\n\nEach avoidance makes the next panic attack more likely in that situation. The way out? Gentle, gradual exposure. Face it, survive it, and your brain updates: \"Oh, that was actually fine.\""
        ),
        Lesson(
            "The role of breathing",
            "During panic, most people hyperventilate — fast, shallow breathing. This drops CO₂ levels in your blood, causing:\n\n• Dizziness\n• Tingling in hands and feet\n• Feeling of suffocation (even though you're getting plenty of oxygen)\n\nSlow, controlled breathing reverses all of these. The 4-7-8 technique is especially effective because the long exhale activates your vagus nerve — your body's natural calm-down signal."
        ),
        Lesson(
            "Your nervous system explained",
            "You have two \"modes\":\n\n🔴 Sympathetic (\"Gas pedal\")\n• Fight or flight\n• Heart races, pupils dilate, muscles tense\n• Active during panic\n\n🟢 Parasympathetic (\"Brake pedal\")\n• Rest and digest\n• Heart slows, muscles relax, digestion resumes\n• Activated by slow breathing, cold exposure\n\nPanic = gas pedal stuck on. Breathing exercises = pressing the brake. Your body WILL respond — it just takes a minute or two."
        ),
        Lesson(
            "You're not going crazy",
            "During panic, you might experience:\n\n• Depersonalization — feeling detached from yourself\n• Derealization — the world feels \"unreal\" or dreamlike\n• Intrusive thoughts — scary, unwanted ideas\n• Fear of losing control\n\nAll of these are NORMAL panic symptoms. They're caused by adrenaline and hyperventilation, not mental illness. They always pass when the panic subsides.\n\nYou're not going crazy. Your brain is just very, very good at trying to protect you."
        )
    )
}
