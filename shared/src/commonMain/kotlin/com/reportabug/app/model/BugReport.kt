package com.reportabug.app.model

enum class Severity(val displayName: String) {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High"),
    CRITICAL("Critical")
}

enum class BugStatus(val displayName: String) {
    OPEN("Open"),
    INVESTIGATING("Investigating"),
    WONT_FIX("Won't fix"),
    WORKING_AS_INTENDED("Working as intended")
}

data class BugReport(
    val id: String,
    val title: String,
    val category: BugCategory,
    val severity: Severity,
    val description: String,
    val expectedBehavior: String,
    val actualBehavior: String,
    val developerName: String,
    val developerResponse: String,
    val status: BugStatus
)