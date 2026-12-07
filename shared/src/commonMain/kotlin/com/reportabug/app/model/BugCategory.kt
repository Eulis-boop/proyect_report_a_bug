package com.reportabug.app.model

enum class BugCategory(
    val displayName: String,
    val errorCode: String,
    val description: String,
    val symbol: String
) {
    PHYSICS(
        "Physics Engine",
        "GravityException",
        "Unexpected physical behavior",
        "⚡️"
    ),
    COLLISION(
        "Collision Detection",
        "CollisionNoDetected",
        "Objects intersecting unexpectedly",
        "💥"
    ),
    PATHFINDING(
        "Pathfinding",
        "DestinationNoFound",
        "Paths leading to nowhere",
        "🧭"
    ),
    DUPLICATION(
        "Copy-Paste Errors",
        "DuplicateEntity",
        "Suspiciously repeated objects",
        "📑"
    ),
    ENTITY(
        "Unexpected Entities",
        "UnexpectedEntitySpawn",
        "Faces and creatures hiding in objects",
        "🪬"
    ),
    NPC(
        "NPC Behavior",
        "NPCBehaviorLoop",
        "Unexpected animal behavior",
        "🤨"
    ),
    RENDERING(
        "Rendering Engine",
        "RenderingException",
        "Strange shadows and optical illusions",
        "👾"
    ),
    PROCEDURAL(
        "Procedural Generation",
        "SourceCodeExposed",
        "Mathematical patterns in reality",
        "🧮"
    ),
    UNKNOWN(
        "Unknown Anomaly",
        "UnhandledException",
        "Something we cannot explain",
        "⁉️"
    )
}