package com.devwithzachary.mineserve.model

import kotlinx.serialization.Serializable

@Serializable
enum class ServerType(
    val displayName: String,
    val description: String,
    val defaultJavaVersion: Int,
    val supportsPlugins: Boolean,
    val supportsMods: Boolean,
    val isProxy: Boolean = false,
    val isBedrockNative: Boolean = false
) {
    PAPER(
        displayName = "PaperMC",
        description = "著重執行效能並支援外掛的 Minecraft 伺服器分支",
        defaultJavaVersion = 21,
        supportsPlugins = true,
        supportsMods = false
    ),
    PURPUR(
        displayName = "Purpur",
        description = "可直接替代 Paper，提供豐富的遊戲自訂選項",
        defaultJavaVersion = 21,
        supportsPlugins = true,
        supportsMods = false
    ),
    FOLIA(
        displayName = "Folia",
        description = "採用區域多執行緒設計，適合大量玩家的伺服器",
        defaultJavaVersion = 21,
        supportsPlugins = true,
        supportsMods = false
    ),
    VANILLA(
        displayName = "原版",
        description = "Mojang 官方 Minecraft 原版伺服器",
        defaultJavaVersion = 21,
        supportsPlugins = false,
        supportsMods = false
    ),
    FABRIC(
        displayName = "Fabric",
        description = "輕量化、模組化的開發工具與伺服器",
        defaultJavaVersion = 21,
        supportsPlugins = false,
        supportsMods = true
    ),
    FORGE(
        displayName = "Forge",
        description = "支援數千款模組的經典 Minecraft 模組平台",
        defaultJavaVersion = 21,
        supportsPlugins = false,
        supportsMods = true
    ),
    NEOFORGE(
        displayName = "NeoForge",
        description = "由社群維護的 Minecraft 模組 API 與伺服器",
        defaultJavaVersion = 21,
        supportsPlugins = false,
        supportsMods = true
    ),
    BEDROCK_GEYSER(
        displayName = "Paper ＋ Geyser（跨平台連線）",
        description = "搭配 GeyserMC 的 Paper Java 伺服器，支援手機、遊戲主機與電腦跨平台遊玩",
        defaultJavaVersion = 21,
        supportsPlugins = true,
        supportsMods = false
    ),
    VELOCITY(
        displayName = "Velocity 代理伺服器",
        description = "高效能 Minecraft 代理，可將多台伺服器連成網路",
        defaultJavaVersion = 25,
        supportsPlugins = true,
        supportsMods = false,
        isProxy = true
    ),
    BUNGEECORD(
        displayName = "BungeeCord 代理伺服器",
        description = "可串接 Spigot 與 Paper 伺服器的經典 Minecraft 代理",
        defaultJavaVersion = 21,
        supportsPlugins = true,
        supportsMods = false,
        isProxy = true
    ),
    BEDROCK_BDS(
        displayName = "基岩版專用伺服器（測試版）",
        description = "Mojang 官方 Minecraft 基岩版伺服器（測試版，在 ARM64 使用 qemu-x86_64，可能遇到相容性問題）",
        defaultJavaVersion = 21,
        supportsPlugins = false,
        supportsMods = false,
        isBedrockNative = true
    ),
    CUSTOM(
        displayName = "自訂 JAR",
        description = "使用自行提供的 server.jar 執行檔",
        defaultJavaVersion = 21,
        supportsPlugins = true,
        supportsMods = true
    )
}

@Serializable
enum class ServerStatus {
    STOPPED,
    STARTING,
    RUNNING,
    STOPPING,
    ERROR,
    STANDBY
}
