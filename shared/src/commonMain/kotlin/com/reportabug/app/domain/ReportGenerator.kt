package com.reportabug.app.domain

import com.reportabug.app.model.*

object ReportGenerator {
    private data class Template(
        val expected: String,
        val developer: String,
        val responses: List<String>
    )
    private val templates = mapOf(
        BugCategory.PHYSICS to Template(
            "All entities should respect the laws of physics",
            "Newton",
            listOf("Gravity is currently an experimental feature",
                "We tried turning gravity off and on again",
                "This entity appears to have administration privileges")
        ),
        BugCategory.COLLISION to Template(
            "Solid objecys should not occupy the same space",
            "Archimedes",
            listOf("Collision detection was disabled to improve performance",
                "The objects have agreed to share memory",
                "This intersection was not part of the original design")
        ),
        BugCategory.PATHFINDING to Template(
            "Every path should lead to a valid destination",
            "Euler",
            listOf("The destination exists in another dimension",
                "Our pathfinding algorithm is having an existential crisis",
                "The map was generated randomnly")
        ),
        BugCategory.DUPLICATION to Template(
            "Each entity should have an independent instance",
            "Lovelace",
            listOf("Someone forgot to increment the loop counter",
                "Copy and paste is our primary development strategy",
                "Memory allocation is apparently optional")
        ),
        BugCategory.ENTITY to Template(
            "Inanimate objects should remain inanimate",
            "UniverseDev",
            listOf("Please do not make eye contact with the furniture",
                "The object has achieved unexpected self-awareness",
                "Facial expressions were not included in the specification")
        ),
        BugCategory.NPC to Template(
            "Non-player characters should follow their behavior scripts",
            "Turing",
            listOf("The NPC has failed its own Turing test",
                "Cats refused to install the latest behavior update",
                "The artificial intelligence has become artificially confused")
        ),
        BugCategory.RENDERING to Template(
            "Reality should be rendered consistently",
            "Gauss",
            listOf("The Universe is running on low graphics settings",
                "Please update your reality drivers",
                "The renderer is experiencing artistics differences")
        ),
        BugCategory.PROCEDURAL to Template(
            "Internal generation algorithms should remain hidden",
            "Fibonnacci",
            listOf("Someone has exposed our recursive functions",
                "This is not a bug. Mathematics is a feature",
                "The source code was accidentally deployed to production")
        ),
        BugCategory.UNKNOWN to Template(
            "Reality should behave as documented",
            "UniverseDev",
            listOf("We have no documentation for this",
                "An intern probably knows what happened",
                "Please submit another report in the next universe")
        )
    )

    fun generate(reportNumber: Int, category: BugCategory, description: String, severity: Severity): BugReport {
        require(description.isNotBlank()) {
            "An anomaly description is required"
        }
        val template = templates.getValue(category)
        val status = when (category) {
            BugCategory.PROCEDURAL -> BugStatus.WORKING_AS_INTENDED
            BugCategory.NPC -> BugStatus.WONT_FIX
            else -> BugStatus.INVESTIGATING
        }
        return BugReport(
            id = "UNIV7-" + reportNumber.toString().padStart(4, '0'),
            title = category.errorCode,
            category = category,
            severity = severity,
            description = description.trim(),
            expectedBehavior = template.expected,
            actualBehavior = description.trim(),
            developerName = template.developer,
            developerResponse = template.responses.random(),
            status = status)
    }
}