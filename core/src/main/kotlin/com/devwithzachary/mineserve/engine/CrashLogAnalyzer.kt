package com.devwithzachary.mineserve.engine

import com.devwithzachary.mineserve.model.CrashDiagnosticReport
import com.devwithzachary.mineserve.model.CrashIssueType
import com.devwithzachary.mineserve.model.CrashSeverity
import com.devwithzachary.mineserve.model.QuickFixAction
import com.devwithzachary.mineserve.model.QuickFixType
import java.io.File

object CrashLogAnalyzer {

    private val JAVA_VER_REGEX = Regex(
        "UnsupportedClassVersionError: .* has been compiled by a more recent version of the Java Runtime \\(class file version (\\d+\\.\\d+)\\), this version of the Java Runtime only recognizes class file versions up to (\\d+\\.\\d+)",
        RegexOption.IGNORE_CASE
    )

    fun analyzeServer(serverDir: File): CrashDiagnosticReport? {
        if (!serverDir.exists()) return null

        // 1. Check crash-reports folder first for latest crash report
        val crashReportsDir = File(serverDir, "crash-reports")
        if (crashReportsDir.exists() && crashReportsDir.isDirectory) {
            val latestReport = crashReportsDir.listFiles()
                ?.filter { it.isFile && (it.name.startsWith("crash-") || it.name.endsWith(".txt")) }
                ?.maxByOrNull { it.lastModified() }

            if (latestReport != null && latestReport.length() > 0) {
                try {
                    val content = latestReport.readText()
                    val parsed = parseLogContent(content, sourceFile = "crash-reports/${latestReport.name}")
                    if (parsed != null) return parsed
                } catch (_: Exception) {}
            }
        }

        // 2. Check logs/latest.log
        val latestLog = File(serverDir, "logs/latest.log")
        if (latestLog.exists() && latestLog.isFile && latestLog.length() > 0) {
            try {
                val content = latestLog.readText()
                val parsed = parseLogContent(content, sourceFile = "logs/latest.log")
                if (parsed != null) return parsed
            } catch (_: Exception) {}
        }

        // 3. Fallback: check logs/debug.log
        val debugLog = File(serverDir, "logs/debug.log")
        if (debugLog.exists() && debugLog.isFile && debugLog.length() > 0) {
            try {
                val content = debugLog.readText()
                return parseLogContent(content, sourceFile = "logs/debug.log")
            } catch (_: Exception) {}
        }

        return null
    }

    fun parseLogContent(content: String, sourceFile: String = "Console Log"): CrashDiagnosticReport? {
        if (content.isBlank()) return null

        val lines = content.lines()
        val tailLines = if (lines.size > 200) lines.takeLast(200) else lines
        val fullSnippet = tailLines.joinToString("\n")

        // 1. Incompatible Java Version (UnsupportedClassVersionError)
        val javaMatch = JAVA_VER_REGEX.find(content)
        if (javaMatch != null || content.contains("UnsupportedClassVersionError", ignoreCase = true)) {
            val reqClassVer = javaMatch?.groupValues?.getOrNull(1)?.toDoubleOrNull() ?: 65.0
            val reqJava = when {
                reqClassVer >= 69.0 -> "25"
                reqClassVer >= 65.0 -> "21"
                reqClassVer >= 61.0 -> "17"
                else -> "17"
            }
            val snippet = extractSnippetAround(lines, "UnsupportedClassVersionError")
            return CrashDiagnosticReport(
                title = "不兼容 Java 版本",
                severity = CrashSeverity.CRITICAL,
                issueType = CrashIssueType.INCOMPATIBLE_JAVA_VERSION,
                summary = "Minecraft 引擎或其模組需要 Java $reqJava，但伺服器正在運行較舊的 Java 運行時。",
                explanation = "Java class files compiled for newer Minecraft versions require OpenJDK $reqJava or newer. MineServe can automatically switch this server to Java $reqJava.",
                suggestedFixes = listOf(
                    QuickFixAction(
                        label = "切換至 Java $reqJava",
                        description = "更改伺服器 Java 執行環境為 Java $reqJava",
                        actionType = QuickFixType.CHANGE_JAVA_VERSION,
                        payload = reqJava
                    )
                ),
                logSnippet = snippet.ifBlank { fullSnippet.takeLast(1000) },
                sourceFile = sourceFile
            )
        }

        // 2. Out of Memory (OOM)
        if (content.contains("OutOfMemoryError", ignoreCase = true) ||
            content.contains("insufficient memory for the Java Runtime", ignoreCase = true) ||
            content.contains("Java heap space", ignoreCase = true)
        ) {
            val snippet = extractSnippetAround(lines, "OutOfMemoryError", "Java heap space", "insufficient memory")
            return CrashDiagnosticReport(
                title = "記憶體不足 (OOM)",
                severity = CrashSeverity.CRITICAL,
                issueType = CrashIssueType.OUT_OF_MEMORY,
                summary = "伺服器已耗盡分配的 RAM 記憶體，並因 JVM 而被終止。",
                explanation = "Minecraft servers with mods, plugins, or large view distances need more RAM. Increasing RAM allocation prevents garbage collection freezes and crashes.",
                suggestedFixes = listOf(
                    QuickFixAction(
                        label = "增加 RAM 至 3072 MB",
                        description = "為伺服器過程分配更多記憶體",
                        actionType = QuickFixType.INCREASE_RAM,
                        payload = "3072"
                    )
                ),
                logSnippet = snippet.ifBlank { fullSnippet.takeLast(1000) },
                sourceFile = sourceFile
            )
        }

        // 3. EULA Rejection
        if (content.contains("You need to agree to the EULA", ignoreCase = true) ||
            content.contains("eula.txt", ignoreCase = true) && content.contains("false", ignoreCase = true)
        ) {
            val snippet = extractSnippetAround(lines, "agree to the EULA", "eula.txt")
            return CrashDiagnosticReport(
                title = "Minecraft EULA 沒有接受",
                severity = CrashSeverity.CRITICAL,
                issueType = CrashIssueType.EULA_NOT_ACCEPTED,
                summary = "伺服器已停止，因為 Mojang 結尾使用者授權協議 (EULA) 沒有被接受。",
                explanation = "Mojang requires server owners to agree to the EULA before starting. MineServe can set eula=true in eula.txt for you.",
                suggestedFixes = listOf(
                    QuickFixAction(
                        label = "接受 EULA (eula=true)",
                        description = "自動接受 Mojang EULA 在 eula.txt",
                        actionType = QuickFixType.ACCEPT_EULA,
                        payload = "eula.txt"
                    )
                ),
                logSnippet = snippet.ifBlank { fullSnippet.takeLast(1000) },
                sourceFile = sourceFile
            )
        }

        // 4. Port In Use / BindException
        if (content.contains("BindException", ignoreCase = true) ||
            content.contains("FAILED TO BIND TO PORT", ignoreCase = true) ||
            content.contains("Address already in use", ignoreCase = true) ||
            content.contains("Perhaps a server is already running on that port", ignoreCase = true)
        ) {
            val snippet = extractSnippetAround(lines, "BindException", "FAILED TO BIND TO PORT", "Address already in use")
            return CrashDiagnosticReport(
                title = "端口已佔用",
                severity = CrashSeverity.CRITICAL,
                issueType = CrashIssueType.PORT_ALREADY_IN_USE,
                summary = "配置的伺服器端口已被另一個正在運行的伺服器或系統進程所佔用。",
                explanation = "Two servers cannot listen on the same port at the same time. Assigning an unused port resolves the conflict immediately.",
                suggestedFixes = listOf(
                    QuickFixAction(
                        label = "自動分配開放端口",
                        description = "分配下一可用端口號碼",
                        actionType = QuickFixType.CHANGE_PORT,
                        payload = ""
                    )
                ),
                logSnippet = snippet.ifBlank { fullSnippet.takeLast(1000) },
                sourceFile = sourceFile
            )
        }

        // 5. Mod ID Conflict / Duplicate Mods / Missing Dependency
        if (content.contains("DuplicateModsFoundException", ignoreCase = true) ||
            content.contains("ModResolutionException", ignoreCase = true) ||
            content.contains("IncompatibleModException", ignoreCase = true) ||
            content.contains("Some of your mods are incompatible", ignoreCase = true) ||
            content.contains("requires version", ignoreCase = true) && content.contains("mod", ignoreCase = true)
        ) {
            val snippet = extractSnippetAround(lines, "DuplicateModsFoundException", "ModResolutionException", "incompatible", "requires version")
            return CrashDiagnosticReport(
                title = "模組衝突或缺少依賴",
                severity = CrashSeverity.CRITICAL,
                issueType = CrashIssueType.MOD_CONFLICT_OR_MISSING_DEP,
                summary = "Fabric/Forge 被檢測到不兼容、重複或缺少所需模組的依賴。",
                explanation = "Check your mods directory for duplicate version jars or missing library dependencies required by your installed mods.",
                suggestedFixes = listOf(
                    QuickFixAction(
                        label = "開啟模組資料夾",
                        description = "瀏覽並管理模組檔案",
                        actionType = QuickFixType.OPEN_FILE_EDITOR,
                        payload = "mods"
                    )
                ),
                logSnippet = snippet.ifBlank { fullSnippet.takeLast(1000) },
                sourceFile = sourceFile
            )
        }

        // 6. Corrupted Region / Chunk
        if (content.contains("Corrupted region file", ignoreCase = true) ||
            content.contains("Chunk coordinate", ignoreCase = true) && content.contains("out of bounds", ignoreCase = true) ||
            content.contains("Wrong location!", ignoreCase = true)
        ) {
            val snippet = extractSnippetAround(lines, "Corrupted region file", "out of bounds", "Wrong location!")
            return CrashDiagnosticReport(
                title = "毀損的世界區域或方塊",
                severity = CrashSeverity.WARNING,
                issueType = CrashIssueType.CORRUPTED_WORLD_CHUNK,
                summary = "Minecraft世界載入器偵測到異常的區域或方塊數據錯誤。",
                explanation = "Restoring a recent backup or inspecting the world region files in the world folder can recover the corrupt data.",
                suggestedFixes = listOf(
                    QuickFixAction(
                        label = "開啟世界資料夾",
                        description = "探索世界資料與備份",
                        actionType = QuickFixType.OPEN_FILE_EDITOR,
                        payload = "world"
                    )
                ),
                logSnippet = snippet.ifBlank { fullSnippet.takeLast(1000) },
                sourceFile = sourceFile
            )
        }

        // 7. Config / YAML Syntax Error
        if (content.contains("ScannerException", ignoreCase = true) ||
            content.contains("ParserException", ignoreCase = true) ||
            content.contains("Cannot load configuration from stream", ignoreCase = true) ||
            content.contains("Invalid YAML", ignoreCase = true)
        ) {
            val snippet = extractSnippetAround(lines, "ScannerException", "ParserException", "Cannot load configuration", "Invalid YAML")
            return CrashDiagnosticReport(
                title = "配置語法錯誤",
                severity = CrashSeverity.WARNING,
                issueType = CrashIssueType.SYNTAX_ERROR_CONFIG,
                summary = "外掛或伺服器設定檔包含不合法的YAML、JSON或格式化語法。",
                explanation = "Review the syntax error in the configuration file using the built-in syntax-highlighted editor to fix misplaced indentation or quotes.",
                suggestedFixes = listOf(
                    QuickFixAction(
                        label = "開啟檔案管理員",
                        description = "定位並編輯設定檔",
                        actionType = QuickFixType.OPEN_FILE_EDITOR,
                        payload = ""
                    )
                ),
                logSnippet = snippet.ifBlank { fullSnippet.takeLast(1000) },
                sourceFile = sourceFile
            )
        }

        // 8. General Fatal Error / Stack Trace
        if (content.contains("Exception in thread", ignoreCase = true) ||
            content.contains("FATAL", ignoreCase = true) ||
            content.contains("CRITICAL", ignoreCase = true)
        ) {
            val snippet = extractSnippetAround(lines, "Exception in thread", "FATAL", "CRITICAL")
            return CrashDiagnosticReport(
                title = "伺服器運行時例外",
                severity = CrashSeverity.WARNING,
                issueType = CrashIssueType.UNKNOWN_CRASH,
                summary = "Minecraft伺服器在啟動或執行期間遭遇未處理的異常。",
                explanation = "Inspect the log output below to identify the failing component, mod, or plugin.",
                suggestedFixes = listOf(
                    QuickFixAction(
                        label = "查看最新日誌",
                        description = "開啟logs/latest.log於編輯器中",
                        actionType = QuickFixType.OPEN_FILE_EDITOR,
                        payload = "logs/latest.log"
                    )
                ),
                logSnippet = snippet.ifBlank { fullSnippet.takeLast(1000) },
                sourceFile = sourceFile
            )
        }

        return null
    }

    private fun extractSnippetAround(lines: List<String>, vararg keywords: String): String {
        val matchingIndices = lines.mapIndexedNotNull { index, line ->
            if (keywords.any { line.contains(it, ignoreCase = true) }) index else null
        }
        if (matchingIndices.isEmpty()) return ""

        val firstMatch = matchingIndices.first()
        val start = (firstMatch - 5).coerceAtLeast(0)
        val end = (matchingIndices.last() + 15).coerceAtMost(lines.size)
        return lines.subList(start, end).joinToString("\n")
    }
}
