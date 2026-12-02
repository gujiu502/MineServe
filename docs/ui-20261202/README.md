# MineServe 介面更新

從 zh-Hant 公開基線 `bddde3254a8d683bed59da007d99391816d370fe` 更新。Android、共用 Compose 元件與網頁管理採用同系列的深色層級和對比色。網頁管理六個分頁支援左右鍵、Home、End，鍵盤焦點會略過依原有權限隱藏的分頁。行動版側欄可用 Escape 關閉，並將焦點交還到開啟選單的按鈕。

| ImgGen 設計稿 | 主要狀態 |
| --- | --- |
| [Android 首次啟動](mine-first-run.png) | 通知、初始化、錯誤與匯入 |
| [Android 主頁](mine-android-home.png) | 啟動畫面、空清單、伺服器清單與導航 |
| [Android 詳細資訊](mine-android-detail.png) | 伺服器摘要、日誌、效能、設定 |
| [Android 精靈](mine-android-wizard.png) | 身分、軟體、組態、檢查與進度 |
| [Android 設定](mine-android-settings.png) | 外觀、診斷、管理入口、雲端、版本、鳴謝 |
| [網頁工作區](mine-web-core.png) | 登入、過期、清單、控制台、效能、玩家與內容 |
| [網頁世界與管理](mine-web-world.png) | 世界、地圖、設定、備份 |
| [網頁對話框](mine-web-dialogs.png) | 建立、匯入、主機設定、雲端、帳號與確認 |

功能依實際平台、權限和既有狀態呈現，圖稿上的導覽和樣本資訊為合成示意。

## 驗收

- 完整 `:app:assembleDebug` 在 Windows 使用 OpenJDK 21、Android SDK 36、NDK 完成。
- Android 15 隔離模擬器啟動，測試首次啟動、系統通知設定往返與取消匯入。見 [Android 實測畫面](qa/android-first-run.png)。
- Windows Edge 並行測試只使用離線 HTTP 夾具。覆蓋登入、六個分頁、鍵盤調整、隱藏分頁、手機大小側欄、焦點交還和會話過期。見 [網頁實測畫面](qa/)。
- 原生 Minecraft 運行時安裝、真實伺服器、跨機連線、雲端資料、真機及正式簽名未驗證。
