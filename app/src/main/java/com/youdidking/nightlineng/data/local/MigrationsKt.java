package com.youdidking.nightlineng.data.local;

import p۰۴۵m2.j;
import v1.a;

/* JADX INFO: loaded from: classes.dex */
public final class MigrationsKt {
    private static final a MIGRATION_1_2 = new a() { // from class: com.youdidking.nightlineng.data.local.MigrationsKt$MIGRATION_1_2$1
        @Override // v1.a
        public void migrate(p۰۸۵y1.a aVar) {
            j.f(aVar, "db");
            MigrationsKt.addColumns(aVar, "profiles", "secret TEXT NOT NULL DEFAULT ''", "transport TEXT NOT NULL DEFAULT ''", "path TEXT NOT NULL DEFAULT ''", "host TEXT NOT NULL DEFAULT ''", "sni TEXT NOT NULL DEFAULT ''", "security TEXT NOT NULL DEFAULT ''", "wgPrivateKey TEXT NOT NULL DEFAULT ''", "wgPeerPublicKey TEXT NOT NULL DEFAULT ''", "wgLocalAddress TEXT NOT NULL DEFAULT ''", "wgReserved TEXT NOT NULL DEFAULT ''", "mtu INTEGER NOT NULL DEFAULT 0", "lastTcpPingMs INTEGER", "lastDelayMs INTEGER");
        }
    };
    private static final a MIGRATION_2_3 = new a() { // from class: com.youdidking.nightlineng.data.local.MigrationsKt$MIGRATION_2_3$1
        @Override // v1.a
        public void migrate(p۰۸۵y1.a aVar) {
            j.f(aVar, "db");
            MigrationsKt.addColumns(aVar, "profiles", "realityPublicKey TEXT NOT NULL DEFAULT ''", "realityShortId TEXT NOT NULL DEFAULT ''", "spiderX TEXT NOT NULL DEFAULT ''", "flow TEXT NOT NULL DEFAULT ''", "fingerprint TEXT NOT NULL DEFAULT ''", "alpn TEXT NOT NULL DEFAULT ''", "ssMethod TEXT NOT NULL DEFAULT ''", "tuicPassword TEXT NOT NULL DEFAULT ''", "username TEXT NOT NULL DEFAULT ''");
            MigrationsKt.addColumns(aVar, "subscriptions", "etag TEXT", "infoUploadBytes INTEGER", "infoDownloadBytes INTEGER", "infoTotalBytes INTEGER", "infoExpireEpochSeconds INTEGER", "profileTitle TEXT", "inactive INTEGER NOT NULL DEFAULT 0");
        }
    };
    private static final a MIGRATION_3_4 = new a() { // from class: com.youdidking.nightlineng.data.local.MigrationsKt$MIGRATION_3_4$1
        @Override // v1.a
        public void migrate(p۰۸۵y1.a aVar) {
            j.f(aVar, "db");
            MigrationsKt.addColumns(aVar, "profiles", "awgEnabled INTEGER NOT NULL DEFAULT 0", "awgJc INTEGER NOT NULL DEFAULT 4", "awgJmin INTEGER NOT NULL DEFAULT 40", "awgJmax INTEGER NOT NULL DEFAULT 70", "awgS1 INTEGER NOT NULL DEFAULT 0", "awgS2 INTEGER NOT NULL DEFAULT 0", "awgH1 TEXT NOT NULL DEFAULT '1'", "awgH2 TEXT NOT NULL DEFAULT '2'", "awgH3 TEXT NOT NULL DEFAULT '3'", "awgH4 TEXT NOT NULL DEFAULT '4'");
        }
    };
    private static final a MIGRATION_4_5 = new a() { // from class: com.youdidking.nightlineng.data.local.MigrationsKt$MIGRATION_4_5$1
        @Override // v1.a
        public void migrate(p۰۸۵y1.a aVar) {
            j.f(aVar, "db");
            MigrationsKt.addColumns(aVar, "profiles", "alanMethod TEXT NOT NULL DEFAULT ''", "alanStride INTEGER NOT NULL DEFAULT 0");
        }
    };
    private static final a MIGRATION_5_6 = new a() { // from class: com.youdidking.nightlineng.data.local.MigrationsKt$MIGRATION_5_6$1
        @Override // v1.a
        public void migrate(p۰۸۵y1.a aVar) {
            j.f(aVar, "db");
            MigrationsKt.addColumns(aVar, "profiles", "aetherProtocol TEXT NOT NULL DEFAULT 'wg'", "aetherTransport TEXT NOT NULL DEFAULT 'h3'", "aetherEndpointOuter TEXT NOT NULL DEFAULT ''", "aetherEndpointInner TEXT NOT NULL DEFAULT ''", "aetherScanMode TEXT NOT NULL DEFAULT 'balanced'", "aetherObfuscation TEXT NOT NULL DEFAULT 'auto'", "aetherFingerprint TEXT NOT NULL DEFAULT 'chrome'", "aetherMasqueSni TEXT NOT NULL DEFAULT ''", "aetherFragment INTEGER NOT NULL DEFAULT 0", "aetherFragmentSize TEXT NOT NULL DEFAULT ''", "aetherFragmentDelay TEXT NOT NULL DEFAULT ''", "aetherEch INTEGER NOT NULL DEFAULT 0", "aetherEchDns TEXT NOT NULL DEFAULT ''", "aetherEchDomain TEXT NOT NULL DEFAULT ''", "aetherIpVersion TEXT NOT NULL DEFAULT 'v4'", "aetherDns TEXT NOT NULL DEFAULT ''", "aetherExitLoc TEXT NOT NULL DEFAULT ''", "aetherExitNodeName TEXT NOT NULL DEFAULT ''", "aetherListenPort INTEGER NOT NULL DEFAULT 0", "aetherCommand TEXT NOT NULL DEFAULT ''", "aetherPsiphon TEXT NOT NULL DEFAULT 'off'", "aetherPsiphonMode TEXT NOT NULL DEFAULT 'auto'", "aetherPsiphonCdnSets TEXT NOT NULL DEFAULT ''", "aetherPsiphonCdnIps TEXT NOT NULL DEFAULT ''", "aetherPsiphonCdnSni TEXT NOT NULL DEFAULT ''", "aetherPsiphonRegion TEXT NOT NULL DEFAULT ''", "aetherPsiphonBundledList INTEGER NOT NULL DEFAULT 1", "aetherTor TEXT NOT NULL DEFAULT 'off'", "aetherTorBridges TEXT NOT NULL DEFAULT 'auto'", "aetherTorBridgeLines TEXT NOT NULL DEFAULT ''", "aetherTorRelays TEXT NOT NULL DEFAULT 'auto'");
        }
    };
    private static final a MIGRATION_6_7 = new a() { // from class: com.youdidking.nightlineng.data.local.MigrationsKt$MIGRATION_6_7$1
        @Override // v1.a
        public void migrate(p۰۸۵y1.a aVar) {
            j.f(aVar, "db");
            MigrationsKt.addColumns(aVar, "profiles", "cipherSuites TEXT NOT NULL DEFAULT ''", "curvePreferences TEXT NOT NULL DEFAULT ''", "enableSessionResumption INTEGER NOT NULL DEFAULT 0", "tcpUserTimeout INTEGER NOT NULL DEFAULT 0", "echConfigList TEXT NOT NULL DEFAULT ''", "targetStrategy TEXT NOT NULL DEFAULT ''");
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addColumns(p۰۸۵y1.a aVar, String str, String... strArr) {
        for (String str2 : strArr) {
            aVar.o("ALTER TABLE " + str + " ADD COLUMN " + str2);
        }
    }

    public static final a getMIGRATION_1_2() {
        return MIGRATION_1_2;
    }

    public static final a getMIGRATION_2_3() {
        return MIGRATION_2_3;
    }

    public static final a getMIGRATION_3_4() {
        return MIGRATION_3_4;
    }

    public static final a getMIGRATION_4_5() {
        return MIGRATION_4_5;
    }

    public static final a getMIGRATION_5_6() {
        return MIGRATION_5_6;
    }

    public static final a getMIGRATION_6_7() {
        return MIGRATION_6_7;
    }
}
