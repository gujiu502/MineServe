package com.devwithzachary.mineserve.model

data class SharedWhatsNewFeature(
    val badge: String,
    val title: String,
    val summary: String,
    val stepsToFind: List<String>,
    val iconKey: String,
    val platform: ChangelogPlatform = ChangelogPlatform.ALL
)

data class SharedWhatsNewRelease(
    val majorVersion: String,
    val displayVersion: String,
    val headline: String,
    val subtitle: String,
    val features: List<SharedWhatsNewFeature>
)

/**
 * Single source of truth for the "What's New" major release feature guide across
 * Android, Linux Desktop, and the Web Remote Admin UI.
 */
object MineServeWhatsNewCatalog {
    const val CURRENT_MAJOR_VERSION = "1.9"
    const val CURRENT_DISPLAY_VERSION = "v1.9"

    private val ALL_FEATURES_1_9 = listOf(
        SharedWhatsNewFeature(
            badge = "新平臺",
            title = "macOS 與 Windows 桌面測試版",
            summary = "MineServe 現已支援 macOS (Apple Silicon 及 Intel)、Windows x64，以及 Linux 和 Android，提供桌面應用程式、系統 tray 控制、自動 Java 設置與無頭網頁管理模組。",
            stepsToFind = listOf(
                "macOS: 開啟 MineServe.app 的 .dmg 安裝檔，或在 Terminal 中執行 mineserve --headless 命令。",
                "Windows: 使用 .msi 或 .exe 安裝程式安裝，或從可攜式 ZIP 檔案中執行 mineserve.bat --headless 命令。"
            ),
            iconKey = "desktop",
            platform = ChangelogPlatform.ALL
        ),
        SharedWhatsNewFeature(
            badge = "桌面配對",
            title = "桌面自動化、異常快速修復與完整配對",
            summary = "在 Linux、macOS 和 Windows 上，桌面伺服器支援預設備份和重啟，閒置時自動睡眠並在 Ping 時自動醒來，自動隧道及端口前導，Discord 預告訊息通知，WebDAV 備份同步，塊預生成，自動 GeyserMC 設置，異常日誌快速修復，以及 Velocity 或 BungeeCord 代理路由。",
            stepsToFind = listOf(
                "在桌面伺服器管理頁面中開啟設定，配置自動化時間表、Discord Webhooks 或代理路由。",
                "前往世界與地圖進行塊預生成，備份以測試或同步 WebDAV，或在異常後使用控制台執行一鍵修復。"
            ),
            iconKey = "desktop",
            platform = ChangelogPlatform.ALL
        ),
        SharedWhatsNewFeature(
            badge = "材料設計 3",
            title = "材料設計 3 重構",
            summary = "MineServe 現已提供統一的 Material Design 3 風格，在 Android、桌面和網頁管理面板中皆適用，包含暗色與亮色主題，並支援 Android 12+ 的 Material You 動態顏色切換功能。",
            stepsToFind = listOf(
                "Open App Settings -> Appearance to switch between Dark, Light, or System themes.",
                "在 Android 12+ 上，啟用應用程式設定中的「使用牆紙動態色彩」以匹配您的設備背景圖案。"
            ),
            iconKey = "palette",
            platform = ChangelogPlatform.ALL
        ),
        SharedWhatsNewFeature(
            badge = "桌面與網頁介面",
            title = "統一的六個工作區和離線支援的網頁管理面板",
            summary = "桌面及無頭網頁面板共享一致的導航側邊欄，六個伺服器標籤（控制台、效能、玩家、內容、世界與地圖、管理），本地打包字型以供離線 LAN 使用，以及內建對話框。",
            stepsToFind = listOf(
                "在桌面應用程式或遠端網頁管理面板中選擇任一伺服器，探索統一的六個標籤工作區。",
                "在 WebUI 中開啟設定，切換主題或管理 Java 運行時與伺服器診斷工具。"
            ),
            iconKey = "web",
            platform = ChangelogPlatform.ALL
        ),
        SharedWhatsNewFeature(
            badge = "伺服器創建",
            title = "簡化兩步驟伺服器建立流程",
            summary = "新建伺服器現在遵循每種平臺相同的兩步驅程：在第 1 步選擇 Minecraft 版本和伺服器軟體，然後在第 2 步配置伺服器名稱、端口、MOTD、RAM 和 EULA。",
            stepsToFind = listOf(
                "在 Android、桌面或遠端網頁管理面板側邊欄點擊 + 創建伺服器。",
                "選擇 Minecraft 版本和軟體類型於第 1 步，然後點擊下一步以配置伺服器。"
            ),
            iconKey = "mods",
            platform = ChangelogPlatform.ALL
        ),
        SharedWhatsNewFeature(
            badge = "團隊與主機控制",
            title = "審計日誌 CSV 集成、伺服器範圍使用者及自訂路徑",
            summary = "在 Android、桌面或網頁管理面板中，將面板審計日誌導出為 CSV，限制桌面使用者帳戶至特定伺服器，並從 App 設定中選擇自訂資料夾和 Java 運行時",
            stepsToFind = listOf(
                "開啟使用者與審計（或 Android 上的管理員與角色）並點擊匯出 CSV。",
                "On Desktop or Desktop WebUI, open App Settings -> Appearance & Host to change Server Data or Java Runtimes directories."
            ),
            iconKey = "security",
            platform = ChangelogPlatform.ALL
        )
    )

    fun getForPlatform(platform: ChangelogPlatform): SharedWhatsNewRelease {
        return SharedWhatsNewRelease(
            majorVersion = CURRENT_MAJOR_VERSION,
            displayVersion = CURRENT_DISPLAY_VERSION,
            headline = "MineServe 1.9 新功能",
            subtitle = "此更新的主要新增內容及位置說明。",
            features = ALL_FEATURES_1_9.filter { it.platform.matches(platform) }
        )
    }
}
