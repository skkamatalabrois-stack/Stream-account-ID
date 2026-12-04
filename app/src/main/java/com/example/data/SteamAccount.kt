package com.example.data

const val REQUIRED_WATCH_COUNT = 48

data class SteamAccount(
    val id: Int,
    val title: String,
    val tierTag: String,
    val accountId: String,
    val password: String
)

enum class AdFormat(val badgeLabel: String) {
    TOP_BANNER("BANNER AD"),
    HERO_SPONSOR("SPONSOR AD"),
    NATIVE_FEED("NATIVE AD"),
    INTERSTITIAL("INTERSTITIAL AD"),
    REWARDED("REWARDED AD"),
    BOTTOM_STICKY("STICKY BANNER")
}

data class AdSlot(
    val unitNumber: Int,
    val format: AdFormat,
    val headline: String,
    val description: String,
    val ctaLabel: String,
    val sponsorDomain: String
)

object VaultCatalog {
    val steamAccounts: List<SteamAccount> = listOf(
        SteamAccount(1, "Steam Account #1", "Tier S • Active", "Uw9Qs6Ps6Sx0", "Y17Tr0Uf8Ry8"),
        SteamAccount(2, "Steam Account #2", "Tier A • Shared", "kauoy17421", "esqa74870W"),
        SteamAccount(3, "Steam Account #3", "Tier A • Verified", "beer085944", "0860529240Zx"),
        SteamAccount(4, "Steam Account #4", "Tier S • Popular", "kostya_plays", "pr23r09Sfj234f"),
        SteamAccount(5, "Steam Account #5", "Tier A • Shared", "sahurks1", "Sahuriks846010"),
        SteamAccount(6, "Steam Account #6", "Tier B • Community", "chupepsi2akk", "chupacabra12"),
        SteamAccount(7, "Steam Account #7", "Tier S • Verified", "toferresident1", "Resident@1122"),
        SteamAccount(8, "Steam Account #8", "Tier A • Shared", "73nfpm37", "eYRvY1_s7y"),
        SteamAccount(9, "Steam Account #9", "Tier S • Active", "paparys411", "qF7mnP2qEKE1RGJ"),
        SteamAccount(10, "Steam Account #10", "Tier A • Verified", "ufinaya812", "5MEWW7AMG4DY"),
        SteamAccount(11, "Steam Account #11", "Tier B • Community", "kenzotakagi3", "kaquhysibezo7599"),
        SteamAccount(12, "Steam Account #12", "Tier S • Vault Pick", "lemonka2224", "PENZA2324#1")
    )

    // 12 active ad placements (exceeding the minimum 10 ads requirement)
    val adSlots: List<AdSlot> = listOf(
        AdSlot(
            unitNumber = 1,
            format = AdFormat.TOP_BANNER,
            headline = "CloudPing Booster — Low Latency Gaming",
            description = "Tap to watch sponsor clip & earn +1 Watch",
            ctaLabel = "Watch +1",
            sponsorDomain = "cloudping.gg"
        ),
        AdSlot(
            unitNumber = 2,
            format = AdFormat.HERO_SPONSOR,
            headline = "TurboRig GPU Deals — Upgrade Your FPS",
            description = "Featured partner spotlight • Counts toward your 48 Watch goal",
            ctaLabel = "View Ad (+1)",
            sponsorDomain = "turborig.store"
        ),
        AdSlot(
            unitNumber = 3,
            format = AdFormat.NATIVE_FEED,
            headline = "HyperKey Skins & Battle Pass Drops",
            description = "Weekly tactical bundles for PC gamers • Tap to watch ad",
            ctaLabel = "Watch Ad (+1)",
            sponsorDomain = "hyperkey.io"
        ),
        AdSlot(
            unitNumber = 4,
            format = AdFormat.NATIVE_FEED,
            headline = "Vortex VPN — DDoS Protected Gaming Routes",
            description = "Zero packet loss servers across 40+ regions",
            ctaLabel = "Watch Ad (+1)",
            sponsorDomain = "vortexvpn.net"
        ),
        AdSlot(
            unitNumber = 5,
            format = AdFormat.INTERSTITIAL,
            headline = "Mid-Vault Sponsor Spotlight: NovaChair Pro",
            description = "Full-screen interstitial ad preview • Instant +1 Watch credit",
            ctaLabel = "Open Interstitial (+1)",
            sponsorDomain = "novachair.co"
        ),
        AdSlot(
            unitNumber = 6,
            format = AdFormat.NATIVE_FEED,
            headline = "ApexAudio 7.1 Wireless Gaming Headset",
            description = "Ultra-low latency spatial audio for competitive FPS",
            ctaLabel = "Watch Ad (+1)",
            sponsorDomain = "apexaudio.tech"
        ),
        AdSlot(
            unitNumber = 7,
            format = AdFormat.NATIVE_FEED,
            headline = "PixelCloud Save Sync & Game Launcher",
            description = "Back up your indie saves and mod profiles automatically",
            ctaLabel = "Watch Ad (+1)",
            sponsorDomain = "pixelcloud.app"
        ),
        AdSlot(
            unitNumber = 8,
            format = AdFormat.HERO_SPONSOR,
            headline = "ArenaPass Esports Tournaments Live",
            description = "Join daily community brackets & custom lobby rewards",
            ctaLabel = "View Ad (+1)",
            sponsorDomain = "arenapass.gg"
        ),
        AdSlot(
            unitNumber = 9,
            format = AdFormat.BOTTOM_STICKY,
            headline = "NitroStore — Instant Wallet Top-Ups",
            description = "Sticky banner slot • Tap to watch & add +1",
            ctaLabel = "Watch +1",
            sponsorDomain = "nitrostore.gg"
        ),
        AdSlot(
            unitNumber = 10,
            format = AdFormat.REWARDED,
            headline = "Rewarded Video Unit — Fast Unlock Progress",
            description = "Dedicated rewarded ad inside the 48-Watch unlock screen",
            ctaLabel = "Watch Ad / Count (+1)",
            sponsorDomain = "rewarded.ads.vault"
        ),
        AdSlot(
            unitNumber = 11,
            format = AdFormat.INTERSTITIAL,
            headline = "Checkpoint Interstitial — CyberGear 2026",
            description = "Interstitial checkpoint ad unit active in unlock flow",
            ctaLabel = "Watch Interstitial (+1)",
            sponsorDomain = "cybergear.gg"
        ),
        AdSlot(
            unitNumber = 12,
            format = AdFormat.NATIVE_FEED,
            headline = "FrameBoost Overlay — Real-Time FPS Meter",
            description = "Lightweight telemetry sponsor inside account unlock view",
            ctaLabel = "Watch Sponsor (+1)",
            sponsorDomain = "frameboost.dev"
        )
    )

    fun adSlot(unitNumber: Int): AdSlot = adSlots.first { it.unitNumber == unitNumber }
}
