<div align="center">
  <img src="app/src/main/res/drawable/ic_launcher_logo.png" width="88" height="88" alt="MineServe 標誌" />
  <h1>MineServe 繁體中文版</h1>
  <p><strong>用 Android 手機執行 Minecraft 伺服器，再透過手機 App 或電腦瀏覽器管理。</strong></p>
  <p>
    <a href="https://github.com/gujiu502/MineServe/releases/download/v1.10.0/MineServe-1.10.0-android.apk"><strong>下載 Android APK</strong></a> ·
    <a href="https://github.com/gujiu502/MineServe/releases/tag/v1.10.0">版本資訊</a> ·
    <a href="#快速開始">快速開始</a> ·
    <a href="#介面圖輯">介面圖輯</a>
  </p>
</div>

這個分支以 Android 開服和區域網路管理為主。1.10.0 更新了手機與網頁的繁體中文介面，首頁可直接查看和複製區域網路 IP、網頁管理網址。關於頁面保留開源致謝，並移除了付費支持者區塊。

## 快速開始

### 在手機上開服

1. 下載並安裝上方的 APK。建議使用 **Android 8.0 以上的 64 位元裝置**，無需 root。
2. 第一次開啟時，依 App 指示設定執行環境。
3. 按 **建立伺服器**，選擇核心與 Minecraft 版本，依提示完成設定後按 **啟動伺服器**。
4. 在 Minecraft 的多人遊戲中加入 App 顯示的遊戲位址。Java 版預設遊戲連接埠是 `25565`。

> 如果手機上已有使用不同簽章的測試版，請先把伺服器備份及世界匯出到手機公用資料夾或電腦，確認檔案可讀後再換裝正式版。版本頁提供完整換裝步驟。

### 用電腦瀏覽器管理

1. 讓手機與電腦連上同一個區域網路。
2. 在手機開啟 **應用程式設定 → 網頁遠端管理**，啟用服務並設定管理員密碼。
3. 將手機顯示的 **網頁管理網址** 輸入電腦瀏覽器，再登入面板。預設管理連接埠是 `8080`，例如 `http://192.168.1.24:8080`。

網頁面板可查看即時控制台、啟停伺服器、管理玩家與檔案。手機繼續執行伺服器。

[![MineServe 1.10.0 網頁管理實測畫面，顯示測試世界、連線位址和即時控制台](docs/images/web-console.webp)](docs/images/web-console.webp)

<p align="center"><sub>1.10.0 網頁管理實測截圖 · 畫面中的位址來自測試環境</sub></p>

## 主要功能

| 功能 | 可以做什麼 |
| --- | --- |
| **伺服器核心** | 建立原版 Java、Paper、Purpur、Fabric、Forge、NeoForge 等伺服器，也支援基岩版、跨平台遊玩與代理核心。 |
| **控制台與效能** | 啟動、停止或重新啟動伺服器，查看即時日誌與效能，傳送 Minecraft 指令。 |
| **玩家與內容** | 管理玩家、白名單和權限，安裝模組或外掛，編輯伺服器檔案。 |
| **世界與地圖** | 匯入或匯出世界。受支援的伺服器可搭配 Squaremap 查看地圖。 |
| **備份與排程** | 建立和還原備份，安排例行備份或重新啟動。 |
| **網頁存取權限** | 為管理面板建立帳戶、指定角色與可管理的伺服器，查看操作紀錄。 |

## 介面圖輯

以下 15 張是繁體中文版的手機與網頁設計稿。點擊圖片可開啟原尺寸，實際介面以發布版為準。

### 登入、開服與效能

<p align="center">
  <a href="docs/images/design/01-login-and-setup.webp"><img src="docs/images/design/01-login-and-setup.webp" width="48%" alt="登入與初始化設計稿" /></a>
  <a href="docs/images/design/02-dashboard-and-console.webp"><img src="docs/images/design/02-dashboard-and-console.webp" width="48%" alt="首頁與控制台設計稿" /></a>
</p>
<p align="center">
  <a href="docs/images/design/03-create-and-import.webp"><img src="docs/images/design/03-create-and-import.webp" width="48%" alt="建立與匯入伺服器設計稿" /></a>
  <a href="docs/images/design/04-console-and-performance.webp"><img src="docs/images/design/04-console-and-performance.webp" width="48%" alt="控制台與效能設計稿" /></a>
</p>

### 玩家、內容與世界

<p align="center">
  <a href="docs/images/design/05-players-and-permissions.webp"><img src="docs/images/design/05-players-and-permissions.webp" width="48%" alt="玩家與權限設計稿" /></a>
  <a href="docs/images/design/06-mods-plugins-and-files.webp"><img src="docs/images/design/06-mods-plugins-and-files.webp" width="48%" alt="模組、外掛與檔案設計稿" /></a>
</p>
<p align="center">
  <a href="docs/images/design/07-world-and-map.webp"><img src="docs/images/design/07-world-and-map.webp" width="48%" alt="世界與即時地圖設計稿" /></a>
  <a href="docs/images/design/08-server-settings-and-network.webp"><img src="docs/images/design/08-server-settings-and-network.webp" width="48%" alt="伺服器設定與網路設計稿" /></a>
</p>

### 備份、權限與診斷

<p align="center">
  <a href="docs/images/design/09-backups-and-automation.webp"><img src="docs/images/design/09-backups-and-automation.webp" width="48%" alt="備份與自動化設計稿" /></a>
  <a href="docs/images/design/10-app-settings-and-permissions.webp"><img src="docs/images/design/10-app-settings-and-permissions.webp" width="48%" alt="應用程式設定與權限設計稿" /></a>
</p>
<p align="center">
  <a href="docs/images/design/11-diagnostics-and-credits.webp"><img src="docs/images/design/11-diagnostics-and-credits.webp" width="48%" alt="主機診斷與開源資訊設計稿" /></a>
  <a href="docs/images/design/12-cloud-and-changelog.webp"><img src="docs/images/design/12-cloud-and-changelog.webp" width="48%" alt="雲端登入與版本紀錄設計稿" /></a>
</p>

### 遠端管理與核心更新

<p align="center">
  <a href="docs/images/design/13-remote-access-and-connection.webp"><img src="docs/images/design/13-remote-access-and-connection.webp" width="48%" alt="遠端管理與連線狀態設計稿" /></a>
  <a href="docs/images/design/15-game-settings-and-core-upgrade.webp"><img src="docs/images/design/15-game-settings-and-core-upgrade.webp" width="48%" alt="遊戲設定與核心更新設計稿" /></a>
</p>
<p align="center">
  <a href="docs/images/design/14-android-management.webp"><img src="docs/images/design/14-android-management.webp" width="80%" alt="手機效能、外掛、地圖與排程設計稿" /></a>
</p>

<details>
<summary>查看上游 Android 截圖（13 張，英文介面）</summary>

這些是上游專案的商店截圖，可參考原有功能與操作流程。

<p align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/01_dashboard.png" width="31%" alt="上游 Android 首頁" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/02_server_detail.png" width="31%" alt="上游伺服器詳情與效能" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/03_console.png" width="31%" alt="上游伺服器控制台" />
</p>
<p align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/04_plugins_tab.png" width="31%" alt="上游外掛管理" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/05_plugins_search.png" width="31%" alt="上游 Modrinth 搜尋" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/06_wizard_step1.png" width="31%" alt="上游建立伺服器精靈，第一步" />
</p>
<p align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/07_wizard_step2.png" width="31%" alt="上游建立伺服器精靈，第二步" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/08_wizard_step3.png" width="31%" alt="上游建立伺服器精靈，第三步" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/09_wizard_step4.png" width="31%" alt="上游建立伺服器精靈，第四步" />
</p>
<p align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/10_settings_tab.png" width="31%" alt="上游伺服器設定" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/11_settings.png" width="31%" alt="上游應用程式設定" />
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/12_about.png" width="31%" alt="上游關於頁面" />
</p>
<p align="center">
  <img src="fastlane/metadata/android/en-US/images/phoneScreenshots/13_credits.png" width="31%" alt="上游開源致謝" />
</p>

</details>

## 文件與原始碼

- [使用手冊（英文）](USER_GUIDE.md)收錄各平台的安裝方式、完整管理功能及原始碼建置步驟。
- [版本紀錄](CHANGELOG.md)和[開發路線圖](ROADMAP.md)收錄上游專案的變更與規劃。
- [上游 MineServe](https://github.com/devwithzachary/MineServe)也提供 Linux、Docker，以及 Windows 和 macOS 測試版。桌面安裝包與容器映像請從上游取得。
- 本分支沿用 [GNU GPL v3.0](LICENSE) 授權。
