
package com.reportabug.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.reportabug.app.model.*
import com.reportabug.app.ui.theme.*

@Composable
private fun SystemHeader(title: String) {
    Text(
        text = "UNIVERSE OS // v13.8",
        color = MutedText,
        fontFamily = FontFamily.Monospace,
        fontSize = 12.sp
    )

    Text(
        text = title,
        color = TerminalGreen,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold
    )
    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
}

@Composable
private fun ScreenContainer(content: @Composable ColumnScope.() -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            content = content
        )
    }
}

// SCREEN 1: Welcome
@Composable
fun WelcomeScreen(onStart: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "[ SYSTEM ONLINE ]", color = TerminalGreen, fontFamily = FontFamily.Monospace)
        Spacer(Modifier.height(32.dp))
        Text(text = "🐛", fontSize = 72.sp)
        Text(
            text = "REPORT A BUG",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            color = TerminalGreen,
            textAlign = TextAlign.Center
        )
        Text(text = "The universe is still in beta.", color = MutedText, textAlign = TextAlign.Center)
        Spacer(Modifier.height(32.dp))
        Card(modifier = Modifier.widthIn(max = 480.dp)) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(text = "> SYSTEM MESSAGE", color = TerminalGreen, fontFamily = FontFamily.Monospace)
                Text("Reality was released without proper testing.")
                Text("Find anomalies. Collect evidence. Report bugs.")
                Text("Good luck, new QA Engineer.", color = MutedText)
            }
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onStart,
            modifier = Modifier
                .widthIn(max = 480.dp)
                .fillMaxWidth()
                .height(52.dp)
        ) { Text("INITIALIZE DEBUGGER") }
        Spacer(Modifier.height(24.dp))
        Text(
            text = "Universe Development Team",
            color = MutedText,
            fontSize = 12.sp
        )
    }
}

// SCREEN 2: Dashboard
@Composable
fun DashboardScreen(reports: List<BugReport>, onNewReport: () -> Unit, onArchive: () -> Unit) {
    ScreenContainer {
        SystemHeader("Control Center")
        Text(
            "● SYSTEM STATUS: UNSTABLE",
            color = WarningOrange,
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp
        )
        Text("Welcome, Reality Tester.")
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp)) {
                Text("ANOMALIES REPORTED", color = MutedText, fontSize = 12.sp)
                Text(
                    text = reports.size.toString()
                        .padStart(2, '0'),
                    fontSize = 48.sp,
                    color = TerminalGreen,
                    fontFamily = FontFamily.Monospace
                )
                Text("Categories discovered: " + reports.map { it.category }.distinct().size + "/${BugCategory.entries.size}")
            }
        }

        Button(
            onClick = onNewReport,
            modifier = Modifier.fillMaxWidth()
        ) { Text("+ REPORT A BUG") }
        OutlinedButton(
            onClick = onArchive,
            modifier = Modifier.fillMaxWidth()
        ) { Text("KNOWN ISSUES / ARCHIVE") }
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("FIELD ASSIGNMENT", color = WarningOrange, fontFamily = FontFamily.Monospace)
                Text("Find something in the real world that looks like a software bug.")
                Text("Reality is your testing environment.", color = MutedText)
            }
        }
    }
}

// SCREEN 3: New report
@Composable
fun NewReportScreen(onBack: () -> Unit, onSubmit: (BugCategory, String, Severity) -> Unit) {
    var category by remember { mutableStateOf(BugCategory.PHYSICS) }
    var description by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf(Severity.MEDIUM) }
    var categoryExpanded by remember { mutableStateOf(false) }
    var severityExpanded by remember { mutableStateOf(false) }

    ScreenContainer {
        SystemHeader("New anomaly")
        Text("Select the affected universe module.")
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { categoryExpanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("${category.symbol} " + "${category.displayName} ▾")
            }
            DropdownMenu(
                expanded = categoryExpanded,
                onDismissRequest = {
                    categoryExpanded = false
                }
            ) {
                BugCategory.entries.forEach { item ->
                    DropdownMenuItem(
                        text = { Text("${item.symbol} " + item.displayName) },
                        onClick = {
                            category = item
                            categoryExpanded = false
                        }
                    )
                }
            }
        }
        Text(category.description, color = MutedText, fontSize = 13.sp)

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Observed behavior") },
            placeholder = { Text("What went wrong in reality?") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4,
            maxLines = 8
        )

        Text("Severity")
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { severityExpanded = true },
                modifier = Modifier.fillMaxWidth()
            ) { Text("${severity.displayName} ▾") }

            DropdownMenu(
                expanded = severityExpanded,
                onDismissRequest = { severityExpanded = false }
            ) {
                Severity.entries.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item.displayName) },
                        onClick = {
                            severity = item
                            severityExpanded = false
                        }
                    )
                }
            }
        }

        Button(
            onClick = {
                onSubmit(
                    category,
                    description,
                    severity
                )
            },
            enabled = description.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) { Text("GENERATE REPORT") }
        TextButton(onClick = onBack) { Text("← Back to Control Center") }
    }
}

// SCREEN 4: Report details
@Composable
fun ReportDetailsScreen(report: BugReport, onArchive: () -> Unit, onBack: () -> Unit) {
    ScreenContainer {
        SystemHeader(report.id)
        Text(
            report.title,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = TerminalGreen
        )
        Text("${report.category.symbol} " + report.category.displayName, color = MutedText)
        Text("Severity: ${report.severity.displayName}",
            color = if (report.severity == Severity.CRITICAL) ErrorRed else WarningOrange)

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "EXPECTED BEHAVIOR",
                    color = TerminalGreen,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp
                )
                Text(report.expectedBehavior)
                HorizontalDivider()
                Text(
                    "ACTUAL BEHAVIOR",
                    color = WarningOrange,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp
                )
                Text(report.actualBehavior)
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "DEVELOPER RESPONSE",
                    color = MutedText,
                    fontSize = 12.sp
                )
                Text(
                    "@${report.developerName}",
                    color = TerminalGreen,
                    fontWeight = FontWeight.Bold
                )
                Text(report.developerResponse)
            }
        }
        Text(
            "STATUS: ${report.status.displayName}",
            color = WarningOrange,
            fontFamily = FontFamily.Monospace
        )
        Button(onClick = onArchive, modifier = Modifier.fillMaxWidth()) { Text("VIEW ARCHIVE") }
        TextButton(onClick = onBack) { Text("← Control Center") }
    }
}

// SCREEN 5: Archive
@Composable
fun ArchiveScreen(reports: List<BugReport>, onSelect: (BugReport) -> Unit, onNewReport: () -> Unit, onBack: () -> Unit) {
    ScreenContainer {
        SystemHeader("Known Issues")
        Text("${reports.size} anomalies documented.")

        if (reports.isEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(24.dp)) {
                    Text("No bugs reported yet.")
                    Text("The universe is suspiciously stable.", color = MutedText)
                }
            }
        }

        reports.asReversed().forEach { report ->
            Card(onClick = { onSelect(report) }, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        report.id,
                        color = MutedText,
                        fontSize = 12.sp
                    )
                    Text("${report.category.symbol} " + report.title,
                        fontWeight = FontWeight.Bold,
                        color = TerminalGreen
                    )
                    Text(report.description, maxLines = 2)
                    Text(
                        report.status.displayName,
                        color = WarningOrange,
                        fontSize = 12.sp
                    )
                }
            }
        }
        Button(onClick = onNewReport, modifier = Modifier.fillMaxWidth()) { Text("+ NEW REPORT") }
        TextButton(onClick = onBack) { Text("← Control Center") }
    }
}