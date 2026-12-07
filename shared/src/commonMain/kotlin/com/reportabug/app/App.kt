
package com.reportabug.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.reportabug.app.model.BugReport
import com.reportabug.app.domain.ReportGenerator
import com.reportabug.app.ui.screens.*
import com.reportabug.app.ui.theme.RealityTheme

private enum class Screen {
    WELCOME,
    DASHBOARD,
    NEW_REPORT,
    DETAILS,
    ARCHIVE
}

@Composable
@Preview
fun App() {
    var currentScreen by remember { mutableStateOf(Screen.WELCOME) }
    var selectedReport by remember { mutableStateOf<BugReport?>(null) }
    val reports = remember { mutableStateListOf<BugReport>() }

    RealityTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .safeContentPadding()
            ) {
                when (currentScreen) {
                    Screen.WELCOME -> {
                        WelcomeScreen(onStart = { currentScreen = Screen.DASHBOARD })
                    }
                    Screen.DASHBOARD -> {
                        DashboardScreen(reports = reports,
                            onNewReport = { currentScreen = Screen.NEW_REPORT },
                            onArchive = { currentScreen = Screen.ARCHIVE }
                        )
                    }

                    Screen.NEW_REPORT -> {
                        NewReportScreen(
                            onBack = { currentScreen = Screen.DASHBOARD },
                            onSubmit = { category, description, severity ->
                                val report = ReportGenerator.generate(
                                    reportNumber = reports.size + 1,
                                    category = category,
                                    description = description,
                                    severity = severity
                                )

                                reports.add(report)
                                selectedReport = report

                                currentScreen = Screen.DETAILS
                            }
                        )
                    }

                    Screen.DETAILS -> {
                        selectedReport?.let { report ->
                            ReportDetailsScreen(
                                report = report,
                                onArchive = { currentScreen = Screen.ARCHIVE },
                                onBack = { currentScreen = Screen.DASHBOARD }
                            )
                        }
                    }

                    Screen.ARCHIVE -> {
                        ArchiveScreen(
                            reports = reports,
                            onSelect = { report ->
                                selectedReport = report
                                currentScreen = Screen.DETAILS
                            },
                            onNewReport = { currentScreen = Screen.NEW_REPORT },
                            onBack = { currentScreen = Screen.DASHBOARD }
                        )
                    }
                }
            }
        }
    }
}