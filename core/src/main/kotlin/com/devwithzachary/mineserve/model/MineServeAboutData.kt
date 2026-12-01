package com.devwithzachary.mineserve.model

/**
 * Target platform filter for changelog highlights and software credits.
 */
enum class ChangelogPlatform {
    ALL,
    ANDROID,
    LINUX,
    MACOS,
    WINDOWS;

    val isDesktop: Boolean
        get() = this == LINUX || this == MACOS || this == WINDOWS

    fun matches(target: ChangelogPlatform): Boolean {
        return this == ALL || target == ALL || this == target
    }
}

data class PlatformChangelogHighlight(
    val text: String,
    val platform: ChangelogPlatform = ChangelogPlatform.ALL
)

data class PlatformReleaseChangelog(
    val version: String,
    val date: String,
    val initialExpanded: Boolean = false,
    val highlights: List<PlatformChangelogHighlight>
)

data class FilteredReleaseChangelog(
    val version: String,
    val date: String,
    val initialExpanded: Boolean = false,
    val highlights: List<String>
)

enum class SharedCreditCategory(val label: String) {
    ALL("全部"),
    SERVERS("伺服器軟體"),
    SYSTEM("執行環境與系統"),
    TUNNELING("隧道"),
    LIBRARIES("API 與程式庫")
}

data class SharedSoftwareCredit(
    val name: String,
    val category: SharedCreditCategory,
    val description: String,
    val url: String,
    val license: String,
    val tag: String,
    val platform: ChangelogPlatform = ChangelogPlatform.ALL
)

data class SharedSupporter(
    val name: String,
    val tier: String
)

/**
 * Single source of truth for MineServe version numbers, platform-filtered changelogs,
 * open-source software credits, and project supporters across Android, Linux Desktop, and Web UI.
 */
object MineServeAboutData {
    /**
     * Unified release version shared across Android, Linux Desktop, and Web Remote Admin.
     * Always kept in lockstep with `versionName` in `app/build.gradle.kts`.
     */
    const val APP_VERSION = "1.10.0"
    const val VERSION_CODE = 15

    const val WEBSITE_URL = "https://mineserve.app"
    const val GITHUB_REPO_URL = "https://github.com/devwithzachary/MineServe"
    const val GITHUB_ISSUES_URL = "https://github.com/devwithzachary/MineServe/issues"
    const val GITHUB_RELEASES_URL = "https://github.com/gujiu502/MineServe/releases"
    const val DISCORD_URL = "https://discord.gg/QdT9yCrKmV"
    const val PATREON_URL = "https://patreon.com/devwithzachary"
    const val BUYMEACOFFEE_URL = "https://www.buymeacoffee.com/devwithzachary"
    const val PRIVACY_URL = "https://mineserve.app/privacy.html"
    const val LICENSE_NAME = "GNU General Public License v3.0 (GPL-3.0)"

    val SUPPORTERS: List<SharedSupporter> = listOf(
        SharedSupporter(name = "Alen", tier = "贊助者（BuyMeACoffee）"),
        SharedSupporter(name = "Many Fun Adventures", tier = "贊助者（BuyMeACoffee）"),
        SharedSupporter(name = "Old PC Gunk (and stuff)", tier = "贊助者（Patreon）"),
        SharedSupporter(name = "ShoaffSquatch", tier = "贊助者（YouTube）"),
        SharedSupporter(name = "Swamp Gaming Network", tier = "贊助者（Patreon）"),
        SharedSupporter(name = "насэр Хорр", tier = "贊助者（Patreon）"),
        SharedSupporter(name = "Alcove Electronics Workshop", tier = "贊助者（YouTube）"),
        SharedSupporter(name = "Ian Scales", tier = "贊助者（YouTube）")
    )

    val SOFTWARE_CREDITS: List<SharedSoftwareCredit> = listOf(
        SharedSoftwareCredit(
            name = "PaperMC",
            category = SharedCreditCategory.SERVERS,
            description = "高效能、安全的Minecraft伺服器引擎，專為速度與廣泛外掛API支援設計。",
            url = "https://papermc.io",
            license = "GPL-3.0",
            tag = "核心引擎"
        ),
        SharedSoftwareCredit(
            name = "PurpurMC",
            category = SharedCreditCategory.SERVERS,
            description = "Drop-in取代Paper，提供遊戲玩法自訂與性能優化功能。",
            url = "https://purpurmc.org",
            license = "MIT",
            tag = "可自訂"
        ),
        SharedSoftwareCredit(
            name = "Folia",
            category = SharedCreditCategory.SERVERS,
            description = "由PaperMC團隊開發的區域化多線程Minecraft伺服器軟體，適用於高玩家數量。",
            url = "https://papermc.io/software/folia",
            license = "GPL-3.0",
            tag = "多執行緒"
        ),
        SharedSoftwareCredit(
            name = "Mojang Vanilla Server",
            category = SharedCreditCategory.SERVERS,
            description = "官方獨立的 Minecraft 伺服器軟體，由 Mojang Studios / Microsoft 開發。",
            url = "https://www.minecraft.net",
            license = "Proprietary",
            tag = "官方"
        ),
        SharedSoftwareCredit(
            name = "FabricMC",
            category = SharedCreditCategory.SERVERS,
            description = "輕量級、模組化的工具鏈與伺服器環境，支援快速快照與發布。",
            url = "https://fabricmc.net",
            license = "Apache-2.0",
            tag = "模組化設計"
        ),
        SharedSoftwareCredit(
            name = "NeoForged",
            category = SharedCreditCategory.SERVERS,
            description = "社群驅動、現代模組 API 與伺服器平臺，支援當代 Minecraft 版本。",
            url = "https://neoforged.net",
            license = "LGPL-2.1",
            tag = "模組平台"
        ),
        SharedSoftwareCredit(
            name = "Minecraft Forge",
            category = SharedCreditCategory.SERVERS,
            description = "經典模組 API 與伺服器載入工具，支援歷史及現代 Minecraft 模組生態系統。",
            url = "https://files.minecraftforge.net",
            license = "LGPL-2.1",
            tag = "新舊版模組"
        ),
        SharedSoftwareCredit(
            name = "Velocity & BungeeCord",
            category = SharedCreditCategory.SERVERS,
            description = "高性能的 Minecraft 中繼伺服器，支援多伺服器網路與順暢切換伺服器。",
            url = "https://papermc.io/software/velocity",
            license = "GPL-3.0 / BSD-3-Clause",
            tag = "代理網路"
        ),
        SharedSoftwareCredit(
            name = "GeyserMC & Floodgate",
            category = SharedCreditCategory.SERVERS,
            description = "協議轉換中繼伺服器，讓 Bedrock 版本玩家能無障礙連接到 Java 伺服器。",
            url = "https://geysermc.org",
            license = "MIT",
            tag = "跨平台遊玩"
        ),
        SharedSoftwareCredit(
            name = "Squaremap",
            category = SharedCreditCategory.SERVERS,
            description = "輕量級、極速的 2D 生態活網頁地圖，支援實時玩家追蹤與低資源開銷。",
            url = "https://github.com/jpenilla/squaremap",
            license = "MIT",
            tag = "即時網頁地圖"
        ),
        SharedSoftwareCredit(
            name = "Adoptium Temurin OpenJDK",
            category = SharedCreditCategory.SYSTEM,
            description = "開放源碼、TCK 認證的 OpenJDK 8, 17, 21 和 25 執行環境，由 Eclipse Adoptium 工作組開發。",
            url = "https://adoptium.net",
            license = "GPL-2.0-with-classpath-exception",
            tag = "Java 執行環境"
        ),
        SharedSoftwareCredit(
            name = "Ubuntu Rootfs",
            category = SharedCreditCategory.SYSTEM,
            description = "官方 Ubuntu 基底根目錄系統，提供隔離的 Linux 檔案空間與 APT 包管理生態系統。",
            url = "https://ubuntu.com",
            license = "Canonical",
            tag = "Linux 環境",
            platform = ChangelogPlatform.ANDROID
        ),
        SharedSoftwareCredit(
            name = "LinuxOnAndroid Project",
            category = SharedCreditCategory.SYSTEM,
            description = "PRoot 虛擬化引擎、終端機模組架構及 Android 兼容基礎架構。",
            url = "https://github.com/devwithzachary/LinuxOnAndroid",
            license = "GPL-3.0",
            tag = "虛擬化執行環境",
            platform = ChangelogPlatform.ANDROID
        ),
        SharedSoftwareCredit(
            name = "PRoot",
            category = SharedCreditCategory.SYSTEM,
            description = "無需 root 權限的使用者空間實現 chroot, mount --bind 和 binfmt_misc 的套件。",
            url = "https://proot-me.github.io",
            license = "GPL-2.0",
            tag = "免 Root 沙箱",
            platform = ChangelogPlatform.ANDROID
        ),
        SharedSoftwareCredit(
            name = "bore (bore.pub)",
            category = SharedCreditCategory.TUNNELING,
            description = "現代、簡單的 TCP 隧道，將本地 Minecraft 伺服器端口公開至 Internet，無需配置。",
            url = "https://github.com/ekzhang/bore",
            license = "MIT",
            tag = "TCP 隧道"
        ),
        SharedSoftwareCredit(
            name = "Playit.gg",
            category = SharedCreditCategory.TUNNELING,
            description = "全球隧道代理網路，支援持久子域名與零端口轉發的多人遊戲。",
            url = "https://playit.gg",
            license = "MIT / AGPL-3.0",
            tag = "全球代理"
        ),
        SharedSoftwareCredit(
            name = "Modrinth",
            category = SharedCreditCategory.LIBRARIES,
            description = "開放源碼社群平臺及公共 REST API，用於發現和下載模組與模組外掛。",
            url = "https://modrinth.com",
            license = "AGPL-3.0",
            tag = "外掛目錄"
        ),
        SharedSoftwareCredit(
            name = "Jetpack Compose & Compose Multiplatform",
            category = SharedCreditCategory.LIBRARIES,
            description = "由 Google 和 JetBrains 提供的聲明式 UI 框架，驅動 MineServe 在 Android 與 Linux 電腦上運行。",
            url = "https://www.jetbrains.com/compose-multiplatform/",
            license = "Apache-2.0",
            tag = "介面框架"
        ),
        SharedSoftwareCredit(
            name = "OkHttp",
            category = SharedCreditCategory.LIBRARIES,
            description = "Square 創建的 HTTP 及 HTTP/2 客戶端，支援 Android 與 Java 應用程式。",
            url = "https://square.github.io/okhttp",
            license = "Apache-2.0",
            tag = "網路通訊"
        ),
        SharedSoftwareCredit(
            name = "Coil Compose",
            category = SharedCreditCategory.LIBRARIES,
            description = "Android 和 Jetpack Compose 中快速、輕量級圖像載入庫。",
            url = "https://coil-kt.github.io/coil",
            license = "Apache-2.0",
            tag = "圖片載入",
            platform = ChangelogPlatform.ANDROID
        ),
        SharedSoftwareCredit(
            name = "KotlinX Coroutines & Serialization",
            category = SharedCreditCategory.LIBRARIES,
            description = "由 JetBrains 提供的異步併發庫與跨平臺 JSON 轉換，支援 Kotlin 程式語言。",
            url = "https://github.com/Kotlin",
            license = "Apache-2.0",
            tag = "Kotlin 生態系"
        )
    )

    val FULL_CHANGELOG_HISTORY: List<PlatformReleaseChangelog> = listOf(
        PlatformReleaseChangelog(
            version = "v1.10.0",
            date = "2026-12-01",
            initialExpanded = true,
            highlights = listOf(
                PlatformChangelogHighlight(
                    text = "重新設計 Android 與區域網路管理面板，統一伺服器狀態、主要操作和管理分頁。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "分別顯示並複製遊戲連線位址與網頁管理網址。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "瀏覽器與面板失去連線時，可直接重試。",
                    platform = ChangelogPlatform.ALL
                )
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.9.0",
            date = "進行中",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight(
                    text = "已添加 beta 版本，支援 macOS (Apple Silicon 和 Intel) 及 Windows (x64)，包含桌面應用程式和無頭模式。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "新增了計劃任務、空閒睡眠自動喚起於 Ping 操作、自動隧道與端口轉發，以及 Discord webhook 警告訊息功能。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "新增了區塊預生成、自動GeyserMC設定、崩潰日誌快速修復、WebDAV備份同步及Velocity/BungeeCord代理路由功能，支援桌面端。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "在Android 12及以上版本中，新增可選的Material You動態顏色切換功能。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "為桌面面板使用者新增按伺服器設定權限控制、自定義伺服器資料與Java目錄設定，並支援CSV格式的審計日誌導出。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "重新設計了Android、桌面及網頁管理面板，採用統一的Material Design 3風格和暗色/亮色主題。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "將伺服器管理分為六個一致的標籤頁，並簡化伺服器創建流程，在所有平臺均使用兩步驟操作。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "更新網頁管理面板，支援本地打包字型以供離線LAN使用、內建對話框及桌面匹配設定佈局。",
                    platform = ChangelogPlatform.ALL
                )
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.8.1",
            date = "2026年11月24日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight(
                    text = "Play Store符合性與Android可靠性：在Google Play Store版本中隱藏外部捐款連結和GitHub APK自動更新提示（保留於直接APK及F-Droid版本），修復Bore和MineServe Cloud隧道，支援Android 6至12版本，啟用Keep Screen Awake功能於實時控制台，保持前景服務運行同時Web遠程管理正在執行，並遵從自定義JVM參數。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "Linux桌面、無頭模式與包裝修復：解決Arch/CachyOS及Debian/Ubuntu系統的0755可執行權限和512x512/pixmap桌面圖示問題，新增關閉伺服器時的平滑關機處理（Quit/SIGTERM），修正Playit.gg端口偵測，增加在運行daemon時的Live --reset-admin重載功能，支援systemd sysusers/StateDirectory配置，解決Docker構建(-PexcludeAndroid=true)問題，改善桌面UI響應性、系統圖示安全性和Web管理面板一致性。",
                    platform = ChangelogPlatform.LINUX
                ),
                PlatformChangelogHighlight(
                    text = "安全性、世界與網頁管理硬體加固：在Minecraft 1.20.5+ LZ4和外部.mcc檔案中啟用Chunk Pruner的失效保護，修正Forge vs NeoForge及代理Modrinth搜尋問題，加強文件/上傳/模組包路徑封鎖與RBAC會話重置，並修復Web UI統計圖表填充、雲端備份載入和錯誤提示。",
                    platform = ChangelogPlatform.ALL
                )
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.8.0",
            date = "2026年11月23日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight(
                    text = "MineServe for Linux（桌面GUI及無頭測試版）：新增原生Linux伺服器引擎，支援多面板Compose Desktop GUI（:desktop），具備HiDPI UI縮放、移動式Adoptium OpenJDK 8/17/21/25提供，/proc監控資訊、主動防火牆偵測、僅限客戶端模組包篩選、Crash Watchdog自動重啟、systemd單元生成及內建Web管理面板。",
                    platform = ChangelogPlatform.LINUX
                ),
                PlatformChangelogHighlight(
                    text = "多使用者 Web 管理員、RBAC 與稽核日誌：建立並管理多個面板使用者帳戶，具備所有者、管理員、 Moderator 或觀眾角色，限制使用者至特定伺服器，查看與撤銷活躍會話，更改密碼，以及從應用程式和 Web 界面檢視實時稽核日誌。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "內建雲端登入與本地化價格：於 MineServe 雲端直接透過六位數郵件碼登入，並提供針對直接建造的區域性貨幣估價預測。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "平滑首次安裝進度：重新加權初始運行設定，使下載、解壓縮及 Live OpenJDK 包安裝步驟的進度條穩定移動，而非停滯在 98% 的狀態。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "端到端 Web 遠程管理更新：新增實時 SSE 生態活體控制台流（2,000 行滾動），全螢幕搜尋式稽核日誌與 CSV 下載，拖放檔案管理器（上傳、下載、創建、重命名、解壓縮），Java 運行環境管理器（8/17/21/25），在地點伺服器版本升級器，支援已存檔伺服器 (.zip) 進項，實時公開連線地址欄，設備感知 RAM 滑桿，以及修正重啟。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "自動客戶端專用模組篩選 (.mrpack)：自動偵測並禁用客戶端僅渲染/UI 模組（如 Sodium、Iris、ImmediatelyFast、EntityCulling）及重複 JAR 檔案，在匯入 Modrinth .mrpack 廣播檔案或啟動模擬伺服器時自動執行。",
                    platform = ChangelogPlatform.ALL
                ),
                PlatformChangelogHighlight(
                    text = "網路與可靠性修復：將 Squaremap Live 地圖的預設端口更換為 8081，以避免與 Web 遠程管理在 port 8080 上衝突；修正 Squaremap 卸載狀態刷新問題，防止已連接 MineServe Cloud 的隧道在伺服器啟動時重連，並設定清潔的端口回收重試限制；改善反向代理後面的登入速率限制，以及確保面板隧道能正常關閉。",
                    platform = ChangelogPlatform.ALL
                )
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.7.0",
            date = "2026 年 11 月 19 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("MineServe Cloud 賬戶連結：在 App 選項中連接可選 MineServe Cloud 賬戶以查看套餐、備份配額及自訂伺服器地址。"),
                PlatformChangelogHighlight("MineServe Cloud 備份：選擇伺服器的備份 tab，上傳世界備份至加密雲端儲存，自動同步新備份，並支援從雲端恢復或刪除雲端快照。"),
                PlatformChangelogHighlight("MineServe Cloud 隧道：預約並連接自定義 *.play.mineserve.app（以及 Pro *.playms.uk）伺服器地址和區域性中繼站，直接於伺服器設定中進行操作。"),
                PlatformChangelogHighlight("專屬 MineServe Cloud 頁面：透過應用程式直接訪問您的 MineServe Cloud 賬戶、儲存使用情況及透明套餐價格。"),
                PlatformChangelogHighlight("內建診斷與日誌導出：捕獲紅色標記的應用程式/引擎日誌，執行一次鍵隧道與 DNS 網路自我測試，並從 App 選項中匯出診斷 .zip 檔案包。"),
                PlatformChangelogHighlight(
                    text = "可重啟下載與本地匯入：初始 Ubuntu rootfs 與伺服器 JAR 下載現已透過背景服務安全進行，支援斷續下載並能從部分下載處繼續，同時支持本地 .tar.gz / .jar / .zip 文件的匯入。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "Android 主螢幕小工具與快速設定圖示：於主螢幕或 Quick Settings 面板中單擊即可監控主要伺服器狀態並啟動或停止伺服器。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "電池與溫度安全機制：在 App 設置中配置自動關機，當電池低於指定百分比（插拔時）或設備溫度超過安全閾值時自動關機。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "最新功能指南：首次啟動重大更新 (1.x) 時新增友善的「What's New」畫面，提供步驟式指引說明新功能位置，並在 App 設置中可隨時查看或禁用未來更新提示。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight("Web 遠程管理 v1.7.0：透過 Web 界面直接管理 MineServe Cloud 拉鍵與 R2 數據快照、截取紅標日誌，並執行網路自我測試。"),
                PlatformChangelogHighlight("世界預生成與區域檢視器：透過 Chunky 或原生 / forceload 方式在啟動時預生成周邊塊體，並可在 App 與 Web 界面中檢查或刪除過於臃腫的 .mca 匯出檔案。"),
                PlatformChangelogHighlight("效能與架構：新增全寬可響應終端列重排功能，並將共用核心網路與引擎模組提取至獨立的 :core 模塊。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.6.1",
            date = "2026年11月16日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight(
                    text = "F-Droid 包裝符合性：啟用 R8 範圍壓縮與優化，並配合完整的 ProGuard 規則，針對 JNI、Kotlinx 序列化及 Compose 做出全面的優化。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight(
                    text = "二進制優化：在維持完整運行穩定性與原生執行能力的前提下，減少釋放 APK 的大小。",
                    platform = ChangelogPlatform.ANDROID
                )
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.6.0",
            date = "2026年11月12日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("全功能對等 Web 界面：可建立或刪除伺服器、管理玩家（白名單、操作員、封禁），配置自動化與排程任務，並直接於瀏覽器編輯所有伺服器設定。"),
                PlatformChangelogHighlight("Web 性能、世界與實時地圖：新增長期 CPU/ RAM/ TPS 資訊圖表，一鍵 Aikar 的旗標，世界導入/匯出，可配置塊體壓縮，以及 Squaremap 生態系統的活躍地圖整合，並自動保護端口衝突。"),
                PlatformChangelogHighlight("Web 備份、模組與網路：新增瀏覽器基於備份創建/恢復下載功能，Modrinth 模組搜尋與安裝，自定義 .jar 上傳，.mrpack 模組包匯入器，以及 Bore/Playit.gg 隧道和 UPnP/NAT-PMP 端口前導控制。"),
                PlatformChangelogHighlight("Discord Webhook 與事件橋梁：在設定或 Web UI 中配置伺服器的 Discord webhook，用於傳播伺服器通訊狀態（上線/下線/崩潰）、玩家加入離開通知（附皮膚），以及完成備份時的零外掛自動通知。"),
                PlatformChangelogHighlight("代理與多伺服器網路（Velocity 與 BungeeCord）：建立 Velocity 或 BungeeCord 代理，將多個後端伺服器整合至一個統一網路中，並嚴格綁定至 127.0.0.1。"),
                PlatformChangelogHighlight("原生 Bedrock 獨立伺服器（BDS - 預覽版）：實驗性支援 Mojang 官方的 Bedrock 獨立伺服器，並搭配 Bedrock 裝置專屬診斷工具。"),
                PlatformChangelogHighlight("NeoForge Java 迴譯修正：正確將 NeoForge 21.x 映射至 Java 21，新增手動 Java 版本選項（8, 17, 21, 25），位於伺服器設定中。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.5.1",
            date = "2026 年 11 月 11 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("項目支持者與社群連結：更新了 Patreon、YouTube 及 Buy Me a Coffee 成員在「Credits」與「關於」頁面的認可，新增直接購買咖啡的按鈕於 Credits 頁面，並統一 Discord 社群邀請連結。"),
                PlatformChangelogHighlight("UI 與佈局精修：更新了 About 頁面支持者區塊，使芯片能順利橫向排列在行內，並優化支援按鈕間的間距。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.5.0",
            date = "2026 年 10 月 29 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("通用端口映射：無需設定 UPnP 或 NAT-PMP 的路由器，讓朋友可直接透過 WAN IP 連接伺服器，無第三方隧道代理。"),
                PlatformChangelogHighlight("網頁遠端管理面板：透過桌面瀏覽器或平板電腦，在 Wi-Fi 或公共隧道上，從安全認證方式管理伺服器、終端機控制台與檔案。"),
                PlatformChangelogHighlight("雲端備份同步（F-Droid 許可）：自動化離機世界備份同步至 Nextcloud、ownCloud、WebDAV 或雲端資料夾，無需專屬 SDK。"),
                PlatformChangelogHighlight("Modrinth 模組包匯入器：一鍵下載與安裝官方 Modrinth .mrpack 模組包，自動解析依賴關係並提取配置檔。"),
                PlatformChangelogHighlight("實時遙測與診斷：滾動 Canvas TPS 與 MSPT 的性能圖表、主動式 lag 診斷功能，以及一鍵啟用 Aikar 的優化 G1GC 指令。"),
                PlatformChangelogHighlight("UI 與佈局精修：加強 Wizard EULA 的響應性，高對比度模組開關，並動態調整圖表顏色。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.4.2",
            date = "2026 年 10 月 29 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight(
                    text = "x86_64 運行器與 PRoot 可靠性：解決 OpenJDK 安裝失敗問題，並在 Android x86_64 模擬器及設備上消除 SELinux 內容拒絕洪流於 PRoot 中。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight("運行設定與控制台診斷：首次安裝時已開始直播 OpenJDK 安裝日誌，並顯示任何錯誤訊息，提供重試控制；伺服器控制台緩衝區在啟動或錯誤期間仍可保留。"),
                PlatformChangelogHighlight("設備感知式 RAM 分配：伺服器創建介面現在自動調整預設與最大 RAM 預選值，以確保宿主 OS 有足夠的記憶體空間。"),
                PlatformChangelogHighlight("架構與效能：優化程式碼庫模組化結構，針對大型可複製元件與儲存庫進行精簡，並提升實時控制台解析效率。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.4.1",
            date = "2026 年 10 月 20 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("Minecraft EULA 許可：伺服器創建向導現在需要明確同意《Minecraft 終極使用者授權條款》才能建立伺服器。"),
                PlatformChangelogHighlight(
                    text = "安全與備份保護：Android 自動雲端備份已關閉，並配置了防止伺服器世界資料及敏感憑證被備份的提取規則。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight("網路與啟動隱私：自動 GitHub 版本更新檢查在啟動時已預設關閉，可按需透過應用程式設定開啟。"),
                PlatformChangelogHighlight("原生隧道子模組：整合 Playit 和 Bore 的原生 Rust 源碼庫作為 pinned git 子模組，以提升編譯重複性。"),
                PlatformChangelogHighlight("F-Droid 審核合規：已移除 Mojang 版本解析中的非官方鏡像回退選項，並統一標準化了授權方式為 GPL-3.0。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.4.0",
            date = "2026 年 10 月 2 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("高效能原生隧道：Playit.gg 和 Bore 隧道代理以原生主機程式運行，減少公共隧道的延遲。"),
                PlatformChangelogHighlight("Minecraft Forge 與歷史版本支援：可自動執行 Forge 模組伺服器安裝程序，並提供對從 1.0 版本至所有歷史 Minecraft 版本的支持，同時自動映射 Java 8 迴調環境。"),
                PlatformChangelogHighlight("內建 ZIP 解壓與批量匯入：可在檔案管理器中直接解壓 ZIP 壓縮檔，支援分類路徑及可選的檔案清理功能，並支持多文件批量匯入模組和擴充包。"),
                PlatformChangelogHighlight("視覺玩家與白名單管理：完整管理白名單、操作員、被禁玩家以及被禁止 IP 的設定。"),
                PlatformChangelogHighlight("伺服器設定與 RAM 分配：可在設定中直接調整現有伺服器的分配記憶體，並支援實時記憶體指導，同時自動偵測端口衝突。"),
                PlatformChangelogHighlight("引擎可靠性與架構：模組化的 ServerSoftwareManager 生態系統、自動化活躍地圖更新以及統一 OkHttp 網路協議。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.3.1",
            date = "2026 年 9 月 17 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("備份自動啟動於 Ping：伺服器在玩家 ping 訊息跨越 Java 版本（TCP）與基岩版（RakNet）時，會自動啟動並使用動態端口綁定。"),
                PlatformChangelogHighlight("世界備份刪除與保留：可在應用程式中直接刪除個別備份，並設定定期備份任務的自動保留期限以自動清理較舊備份。"),
                PlatformChangelogHighlight("實時 Web 地圖完整世界渲染：在所有維度（主世界、地獄和終界）上渲染完整的地圖切片。"),
                PlatformChangelogHighlight("效能與可靠性：集中式網路客戶端，O(1) 的終端滾動記憶體緩衝區以及範圍限定的檔案描述符。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.3.0",
            date = "2026 年 9 月 10 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("智能空閒自動關機：在連續 N 分鐘無玩家連接時，自動停止運行中的 Minecraft 伺服器。"),
                PlatformChangelogHighlight("自動喚醒於 Ping：伺服器端的備用套件監聽器（TCP 為 Java，UDP RakNet 為 Bedrock）。當玩家從 Minecraft 伺服器列表中查詢或加入時，伺服器會自動啟動。"),
                PlatformChangelogHighlight("專屬自動化標籤：在伺服器詳細資訊頁面新增的 tab，提供 Smart Sleep、Auto-Wake on Ping 與活躍排程管理的設定配置。"),
                PlatformChangelogHighlight("靈活的計劃任務與 Cron 時間引擎：支援間隔時間、每日計畫、週期性計畫以及五欄式 cron 組合語法的自動化背景計時器。"),
                PlatformChangelogHighlight("上游伺服器版本更新與原地升級：可從設定中直接將現有伺服器升級至新版本或 Build，並自動備份安全存檔。"),
                PlatformChangelogHighlight("世界導入/導出、維度重置與塊體修剪：純 Kotlin Anvil (.mca) 優化工具，刪除無人居住的塊體以縮減世界儲存空間。"),
                PlatformChangelogHighlight("內建活躍網頁地圖（Squaremap）：專用的地圖頁面，支援一鍵安裝與移除 Squaremap 軟體。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.2.0",
            date = "2026 年 9 月 2 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("完整內建檔案夾瀏覽器與程式碼編輯器：資料夾導航及內置配置編輯器，支援 YAML、JSON、TOML 和 properties 檔案。"),
                PlatformChangelogHighlight("實時 TPS 與引擎健康診斷：結合實時 CPU 核心利用率、tick 時間（MSPT）、tick 預算頭部空間與靜態過載偵測的活躍監控。"),
                PlatformChangelogHighlight("Playit.gg 獎勵與連線可靠性：自動檢測 URL，ANSI 腳本碼濾除，以及可靠的公開地址解析功能。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.1.0",
            date = "2026 年 8 月 28 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("公有隧道與零端口轉發支援：支援瞬間免費隧道（bore.pub）及 Playit.gg 持久隧道。"),
                PlatformChangelogHighlight("GitHub 版本更新檢查器：實時比對 GitHub 推出的版本更新資訊。"),
                PlatformChangelogHighlight("Patreon 支持者認可：在 Credits 與 About 頁面新增專屬支持者認可功能。")
            )
        ),
        PlatformReleaseChangelog(
            version = "v1.0.0",
            date = "2026 年 8 月 26 日",
            initialExpanded = false,
            highlights = listOf(
                PlatformChangelogHighlight("多引擎 Minecraft 伺服器創建與管理：支援 PaperMC、PurpurMC、Folia、FabricMC、NeoForged、Mojang Vanilla 及 Bedrock Geyser / Floodgate 等多種伺服器架構。"),
                PlatformChangelogHighlight(
                    text = "無根 PRoot 虛擬化與容器架構：在非 rooting 的 Android 運行設備上，使用最小 Ubuntu 24.04 LTS 根文件系統容器進行 100% rootless 操作。",
                    platform = ChangelogPlatform.ANDROID
                ),
                PlatformChangelogHighlight("多版本 OpenJDK 分離：自動安裝並綁定 Java 25、21、17 及 8 的版本。"),
                PlatformChangelogHighlight("情境感知外掛與模組管理：Modrinth API 集成，支援搜尋、篩選、資料架構資訊及直接 .jar 模組安裝/匯入功能。"),
                PlatformChangelogHighlight("互動式活躍終端與效能監測：實時控制台輸出流，包含命令提示符、實時 CPU 百分比、駐留 RAM、活躍玩家數量以及磁碟佔用情況。")
            )
        )
    )

    fun getChangelogForPlatform(platform: ChangelogPlatform): List<FilteredReleaseChangelog> {
        val entries = if (platform.isDesktop) {
            // Desktop & Headless launched in v1.8.0; omit pre-1.8.0 Android-only releases
            FULL_CHANGELOG_HISTORY.takeWhile { it.version != "v1.7.0" }
        } else {
            FULL_CHANGELOG_HISTORY
        }
        return entries.mapNotNull { release ->
            val matching = release.highlights
                .filter { it.platform.matches(platform) }
                .map { it.text }
            if (matching.isEmpty()) {
                null
            } else {
                FilteredReleaseChangelog(
                    version = release.version,
                    date = release.date,
                    initialExpanded = release.initialExpanded,
                    highlights = matching
                )
            }
        }
    }

    fun getCreditsForPlatform(
        platform: ChangelogPlatform,
        category: SharedCreditCategory = SharedCreditCategory.ALL
    ): List<SharedSoftwareCredit> {
        return SOFTWARE_CREDITS.filter { credit ->
            credit.platform.matches(platform) &&
                (category == SharedCreditCategory.ALL || credit.category == category)
        }
    }
}
