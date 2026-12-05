package com.youdidking.nightlineng.data.local;

import B.C۰۰۱۵l;
import R.v;
import X.d;
import android.content.Context;
import android.database.Cursor;
import androidx.room.h;
import androidx.room.p;
import androidx.room.u;
import androidx.room.y;
import androidx.room.z;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۷۱u2.n;
import p۰۷۷w1.e;
import p۰۸۵y1.a;
import p۰۸۵y1.b;
import p۰۸۹z1.g;

/* JADX INFO: loaded from: classes.dex */
public final class NightLineDatabase_Impl extends NightLineDatabase {
    private volatile ProfileDao _profileDao;
    private volatile SubscriptionDao _subscriptionDao;

    @Override // androidx.room.u
    public void clearAllTables() {
        super.assertNotMainThread();
        a aVarA = ((g) super.getOpenHelper()).a();
        try {
            super.beginTransaction();
            aVarA.o("DELETE FROM `profiles`");
            aVarA.o("DELETE FROM `subscriptions`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            aVarA.M("PRAGMA wal_checkpoint(FULL)").close();
            if (!aVarA.N()) {
                aVarA.o("VACUUM");
            }
        }
    }

    @Override // androidx.room.u
    public p createInvalidationTracker() {
        return new p(this, new HashMap(0), new HashMap(0), "profiles", "subscriptions");
    }

    @Override // androidx.room.u
    public b createOpenHelper(h hVar) {
        y yVar = new y(7) { // from class: com.youdidking.nightlineng.data.local.NightLineDatabase_Impl.1
            @Override // androidx.room.y
            public void createAllTables(a aVar) {
                aVar.o("CREATE TABLE IF NOT EXISTS `profiles` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `protocol` TEXT NOT NULL, `serverAddress` TEXT NOT NULL, `serverPort` INTEGER NOT NULL, `secret` TEXT NOT NULL, `transport` TEXT NOT NULL, `path` TEXT NOT NULL, `host` TEXT NOT NULL, `sni` TEXT NOT NULL, `security` TEXT NOT NULL, `realityPublicKey` TEXT NOT NULL, `realityShortId` TEXT NOT NULL, `spiderX` TEXT NOT NULL, `flow` TEXT NOT NULL, `fingerprint` TEXT NOT NULL, `alpn` TEXT NOT NULL, `cipherSuites` TEXT NOT NULL DEFAULT '', `curvePreferences` TEXT NOT NULL DEFAULT '', `enableSessionResumption` INTEGER NOT NULL DEFAULT 0, `tcpUserTimeout` INTEGER NOT NULL DEFAULT 0, `echConfigList` TEXT NOT NULL DEFAULT '', `targetStrategy` TEXT NOT NULL DEFAULT '', `ssMethod` TEXT NOT NULL, `tuicPassword` TEXT NOT NULL, `username` TEXT NOT NULL, `wgPrivateKey` TEXT NOT NULL, `wgPeerPublicKey` TEXT NOT NULL, `wgLocalAddress` TEXT NOT NULL, `wgReserved` TEXT NOT NULL, `awgEnabled` INTEGER NOT NULL DEFAULT 0, `awgJc` INTEGER NOT NULL DEFAULT 4, `awgJmin` INTEGER NOT NULL DEFAULT 40, `awgJmax` INTEGER NOT NULL DEFAULT 70, `awgS1` INTEGER NOT NULL DEFAULT 0, `awgS2` INTEGER NOT NULL DEFAULT 0, `awgH1` TEXT NOT NULL DEFAULT '1', `awgH2` TEXT NOT NULL DEFAULT '2', `awgH3` TEXT NOT NULL DEFAULT '3', `awgH4` TEXT NOT NULL DEFAULT '4', `alanMethod` TEXT NOT NULL DEFAULT '', `alanStride` INTEGER NOT NULL DEFAULT 0, `aetherProtocol` TEXT NOT NULL DEFAULT 'wg', `aetherTransport` TEXT NOT NULL DEFAULT 'h3', `aetherEndpointOuter` TEXT NOT NULL DEFAULT '', `aetherEndpointInner` TEXT NOT NULL DEFAULT '', `aetherScanMode` TEXT NOT NULL DEFAULT 'balanced', `aetherObfuscation` TEXT NOT NULL DEFAULT 'auto', `aetherFingerprint` TEXT NOT NULL DEFAULT 'chrome', `aetherMasqueSni` TEXT NOT NULL DEFAULT '', `aetherFragment` INTEGER NOT NULL DEFAULT 0, `aetherFragmentSize` TEXT NOT NULL DEFAULT '', `aetherFragmentDelay` TEXT NOT NULL DEFAULT '', `aetherEch` INTEGER NOT NULL DEFAULT 0, `aetherEchDns` TEXT NOT NULL DEFAULT '', `aetherEchDomain` TEXT NOT NULL DEFAULT '', `aetherIpVersion` TEXT NOT NULL DEFAULT 'v4', `aetherDns` TEXT NOT NULL DEFAULT '', `aetherExitLoc` TEXT NOT NULL DEFAULT '', `aetherExitNodeName` TEXT NOT NULL DEFAULT '', `aetherListenPort` INTEGER NOT NULL DEFAULT 0, `aetherCommand` TEXT NOT NULL DEFAULT '', `aetherPsiphon` TEXT NOT NULL DEFAULT 'off', `aetherPsiphonMode` TEXT NOT NULL DEFAULT 'auto', `aetherPsiphonCdnSets` TEXT NOT NULL DEFAULT '', `aetherPsiphonCdnIps` TEXT NOT NULL DEFAULT '', `aetherPsiphonCdnSni` TEXT NOT NULL DEFAULT '', `aetherPsiphonRegion` TEXT NOT NULL DEFAULT '', `aetherPsiphonBundledList` INTEGER NOT NULL DEFAULT 1, `aetherTor` TEXT NOT NULL DEFAULT 'off', `aetherTorBridges` TEXT NOT NULL DEFAULT 'auto', `aetherTorBridgeLines` TEXT NOT NULL DEFAULT '', `aetherTorRelays` TEXT NOT NULL DEFAULT 'auto', `mtu` INTEGER NOT NULL, `subscriptionId` TEXT, `rawConfigJson` TEXT, `lastTcpPingMs` INTEGER, `lastDelayMs` INTEGER, PRIMARY KEY(`id`))");
                aVar.o("CREATE TABLE IF NOT EXISTS `subscriptions` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `urlEncrypted` TEXT NOT NULL, `isNightLinePanel` INTEGER NOT NULL, `lastUpdatedEpochMs` INTEGER, `etag` TEXT, `infoUploadBytes` INTEGER, `infoDownloadBytes` INTEGER, `infoTotalBytes` INTEGER, `infoExpireEpochSeconds` INTEGER, `profileTitle` TEXT, `inactive` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                aVar.o("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                aVar.o("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9cd30118c965738b27b628073e09e56a')");
            }

            @Override // androidx.room.y
            public void dropAllTables(a aVar) {
                aVar.o("DROP TABLE IF EXISTS `profiles`");
                aVar.o("DROP TABLE IF EXISTS `subscriptions`");
                List list = ((u) NightLineDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        H.h(it.next());
                        throw null;
                    }
                }
            }

            @Override // androidx.room.y
            public void onCreate(a aVar) {
                List list = ((u) NightLineDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        H.h(it.next());
                        throw null;
                    }
                }
            }

            @Override // androidx.room.y
            public void onOpen(a aVar) {
                ((u) NightLineDatabase_Impl.this).mDatabase = aVar;
                NightLineDatabase_Impl.this.internalInitInvalidationTracker(aVar);
                List list = ((u) NightLineDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        H.h(it.next());
                        throw null;
                    }
                }
            }

            @Override // androidx.room.y
            public void onPreMigrate(a aVar) throws IllegalAccessException, IOException, InvocationTargetException {
                j.f(aVar, "db");
                p۰۰۲a2.b bVarU = d.u();
                Cursor cursorM = aVar.M("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (cursorM.moveToNext()) {
                    try {
                        bVarU.add(cursorM.getString(0));
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            d.q(cursorM, th);
                            throw th2;
                        }
                    }
                }
                d.q(cursorM, null);
                ListIterator listIterator = d.m(bVarU).listIterator(0);
                while (true) {
                    v vVar = (v) listIterator;
                    if (!vVar.hasNext()) {
                        return;
                    }
                    String str = (String) vVar.next();
                    j.e(str, "triggerName");
                    if (n.u(str, "room_fts_content_sync_", false)) {
                        aVar.o("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
            }

            @Override // androidx.room.y
            public z onValidateSchema(a aVar) throws IllegalAccessException, IOException, InvocationTargetException {
                HashMap map = new HashMap(78);
                map.put("id", new p۰۷۷w1.a("id", "TEXT", true, 1, null, 1));
                map.put("name", new p۰۷۷w1.a("name", "TEXT", true, 0, null, 1));
                map.put("protocol", new p۰۷۷w1.a("protocol", "TEXT", true, 0, null, 1));
                map.put("serverAddress", new p۰۷۷w1.a("serverAddress", "TEXT", true, 0, null, 1));
                map.put("serverPort", new p۰۷۷w1.a("serverPort", "INTEGER", true, 0, null, 1));
                map.put("secret", new p۰۷۷w1.a("secret", "TEXT", true, 0, null, 1));
                map.put("transport", new p۰۷۷w1.a("transport", "TEXT", true, 0, null, 1));
                map.put("path", new p۰۷۷w1.a("path", "TEXT", true, 0, null, 1));
                map.put("host", new p۰۷۷w1.a("host", "TEXT", true, 0, null, 1));
                map.put("sni", new p۰۷۷w1.a("sni", "TEXT", true, 0, null, 1));
                map.put("security", new p۰۷۷w1.a("security", "TEXT", true, 0, null, 1));
                map.put("realityPublicKey", new p۰۷۷w1.a("realityPublicKey", "TEXT", true, 0, null, 1));
                map.put("realityShortId", new p۰۷۷w1.a("realityShortId", "TEXT", true, 0, null, 1));
                map.put("spiderX", new p۰۷۷w1.a("spiderX", "TEXT", true, 0, null, 1));
                map.put("flow", new p۰۷۷w1.a("flow", "TEXT", true, 0, null, 1));
                map.put("fingerprint", new p۰۷۷w1.a("fingerprint", "TEXT", true, 0, null, 1));
                map.put("alpn", new p۰۷۷w1.a("alpn", "TEXT", true, 0, null, 1));
                map.put("cipherSuites", new p۰۷۷w1.a("cipherSuites", "TEXT", true, 0, "''", 1));
                map.put("curvePreferences", new p۰۷۷w1.a("curvePreferences", "TEXT", true, 0, "''", 1));
                map.put("enableSessionResumption", new p۰۷۷w1.a("enableSessionResumption", "INTEGER", true, 0, "0", 1));
                map.put("tcpUserTimeout", new p۰۷۷w1.a("tcpUserTimeout", "INTEGER", true, 0, "0", 1));
                map.put("echConfigList", new p۰۷۷w1.a("echConfigList", "TEXT", true, 0, "''", 1));
                map.put("targetStrategy", new p۰۷۷w1.a("targetStrategy", "TEXT", true, 0, "''", 1));
                map.put("ssMethod", new p۰۷۷w1.a("ssMethod", "TEXT", true, 0, null, 1));
                map.put("tuicPassword", new p۰۷۷w1.a("tuicPassword", "TEXT", true, 0, null, 1));
                map.put("username", new p۰۷۷w1.a("username", "TEXT", true, 0, null, 1));
                map.put("wgPrivateKey", new p۰۷۷w1.a("wgPrivateKey", "TEXT", true, 0, null, 1));
                map.put("wgPeerPublicKey", new p۰۷۷w1.a("wgPeerPublicKey", "TEXT", true, 0, null, 1));
                map.put("wgLocalAddress", new p۰۷۷w1.a("wgLocalAddress", "TEXT", true, 0, null, 1));
                map.put("wgReserved", new p۰۷۷w1.a("wgReserved", "TEXT", true, 0, null, 1));
                map.put("awgEnabled", new p۰۷۷w1.a("awgEnabled", "INTEGER", true, 0, "0", 1));
                map.put("awgJc", new p۰۷۷w1.a("awgJc", "INTEGER", true, 0, "4", 1));
                map.put("awgJmin", new p۰۷۷w1.a("awgJmin", "INTEGER", true, 0, "40", 1));
                map.put("awgJmax", new p۰۷۷w1.a("awgJmax", "INTEGER", true, 0, "70", 1));
                map.put("awgS1", new p۰۷۷w1.a("awgS1", "INTEGER", true, 0, "0", 1));
                map.put("awgS2", new p۰۷۷w1.a("awgS2", "INTEGER", true, 0, "0", 1));
                map.put("awgH1", new p۰۷۷w1.a("awgH1", "TEXT", true, 0, "'1'", 1));
                map.put("awgH2", new p۰۷۷w1.a("awgH2", "TEXT", true, 0, "'2'", 1));
                map.put("awgH3", new p۰۷۷w1.a("awgH3", "TEXT", true, 0, "'3'", 1));
                map.put("awgH4", new p۰۷۷w1.a("awgH4", "TEXT", true, 0, "'4'", 1));
                map.put("alanMethod", new p۰۷۷w1.a("alanMethod", "TEXT", true, 0, "''", 1));
                map.put("alanStride", new p۰۷۷w1.a("alanStride", "INTEGER", true, 0, "0", 1));
                map.put("aetherProtocol", new p۰۷۷w1.a("aetherProtocol", "TEXT", true, 0, "'wg'", 1));
                map.put("aetherTransport", new p۰۷۷w1.a("aetherTransport", "TEXT", true, 0, "'h3'", 1));
                map.put("aetherEndpointOuter", new p۰۷۷w1.a("aetherEndpointOuter", "TEXT", true, 0, "''", 1));
                map.put("aetherEndpointInner", new p۰۷۷w1.a("aetherEndpointInner", "TEXT", true, 0, "''", 1));
                map.put("aetherScanMode", new p۰۷۷w1.a("aetherScanMode", "TEXT", true, 0, "'balanced'", 1));
                map.put("aetherObfuscation", new p۰۷۷w1.a("aetherObfuscation", "TEXT", true, 0, "'auto'", 1));
                map.put("aetherFingerprint", new p۰۷۷w1.a("aetherFingerprint", "TEXT", true, 0, "'chrome'", 1));
                map.put("aetherMasqueSni", new p۰۷۷w1.a("aetherMasqueSni", "TEXT", true, 0, "''", 1));
                map.put("aetherFragment", new p۰۷۷w1.a("aetherFragment", "INTEGER", true, 0, "0", 1));
                map.put("aetherFragmentSize", new p۰۷۷w1.a("aetherFragmentSize", "TEXT", true, 0, "''", 1));
                map.put("aetherFragmentDelay", new p۰۷۷w1.a("aetherFragmentDelay", "TEXT", true, 0, "''", 1));
                map.put("aetherEch", new p۰۷۷w1.a("aetherEch", "INTEGER", true, 0, "0", 1));
                map.put("aetherEchDns", new p۰۷۷w1.a("aetherEchDns", "TEXT", true, 0, "''", 1));
                map.put("aetherEchDomain", new p۰۷۷w1.a("aetherEchDomain", "TEXT", true, 0, "''", 1));
                map.put("aetherIpVersion", new p۰۷۷w1.a("aetherIpVersion", "TEXT", true, 0, "'v4'", 1));
                map.put("aetherDns", new p۰۷۷w1.a("aetherDns", "TEXT", true, 0, "''", 1));
                map.put("aetherExitLoc", new p۰۷۷w1.a("aetherExitLoc", "TEXT", true, 0, "''", 1));
                map.put("aetherExitNodeName", new p۰۷۷w1.a("aetherExitNodeName", "TEXT", true, 0, "''", 1));
                map.put("aetherListenPort", new p۰۷۷w1.a("aetherListenPort", "INTEGER", true, 0, "0", 1));
                map.put("aetherCommand", new p۰۷۷w1.a("aetherCommand", "TEXT", true, 0, "''", 1));
                map.put("aetherPsiphon", new p۰۷۷w1.a("aetherPsiphon", "TEXT", true, 0, "'off'", 1));
                map.put("aetherPsiphonMode", new p۰۷۷w1.a("aetherPsiphonMode", "TEXT", true, 0, "'auto'", 1));
                map.put("aetherPsiphonCdnSets", new p۰۷۷w1.a("aetherPsiphonCdnSets", "TEXT", true, 0, "''", 1));
                map.put("aetherPsiphonCdnIps", new p۰۷۷w1.a("aetherPsiphonCdnIps", "TEXT", true, 0, "''", 1));
                map.put("aetherPsiphonCdnSni", new p۰۷۷w1.a("aetherPsiphonCdnSni", "TEXT", true, 0, "''", 1));
                map.put("aetherPsiphonRegion", new p۰۷۷w1.a("aetherPsiphonRegion", "TEXT", true, 0, "''", 1));
                map.put("aetherPsiphonBundledList", new p۰۷۷w1.a("aetherPsiphonBundledList", "INTEGER", true, 0, "1", 1));
                map.put("aetherTor", new p۰۷۷w1.a("aetherTor", "TEXT", true, 0, "'off'", 1));
                map.put("aetherTorBridges", new p۰۷۷w1.a("aetherTorBridges", "TEXT", true, 0, "'auto'", 1));
                map.put("aetherTorBridgeLines", new p۰۷۷w1.a("aetherTorBridgeLines", "TEXT", true, 0, "''", 1));
                map.put("aetherTorRelays", new p۰۷۷w1.a("aetherTorRelays", "TEXT", true, 0, "'auto'", 1));
                map.put("mtu", new p۰۷۷w1.a("mtu", "INTEGER", true, 0, null, 1));
                map.put("subscriptionId", new p۰۷۷w1.a("subscriptionId", "TEXT", false, 0, null, 1));
                map.put("rawConfigJson", new p۰۷۷w1.a("rawConfigJson", "TEXT", false, 0, null, 1));
                map.put("lastTcpPingMs", new p۰۷۷w1.a("lastTcpPingMs", "INTEGER", false, 0, null, 1));
                map.put("lastDelayMs", new p۰۷۷w1.a("lastDelayMs", "INTEGER", false, 0, null, 1));
                e eVar = new e("profiles", map, new HashSet(0), new HashSet(0));
                e eVarA = e.a(aVar, "profiles");
                if (!eVar.equals(eVarA)) {
                    return new z("profiles(com.youdidking.nightlineng.data.local.ProfileEntity).\n Expected:\n" + eVar + "\n Found:\n" + eVarA, false);
                }
                HashMap map2 = new HashMap(12);
                map2.put("id", new p۰۷۷w1.a("id", "TEXT", true, 1, null, 1));
                map2.put("name", new p۰۷۷w1.a("name", "TEXT", true, 0, null, 1));
                map2.put("urlEncrypted", new p۰۷۷w1.a("urlEncrypted", "TEXT", true, 0, null, 1));
                map2.put("isNightLinePanel", new p۰۷۷w1.a("isNightLinePanel", "INTEGER", true, 0, null, 1));
                map2.put("lastUpdatedEpochMs", new p۰۷۷w1.a("lastUpdatedEpochMs", "INTEGER", false, 0, null, 1));
                map2.put("etag", new p۰۷۷w1.a("etag", "TEXT", false, 0, null, 1));
                map2.put("infoUploadBytes", new p۰۷۷w1.a("infoUploadBytes", "INTEGER", false, 0, null, 1));
                map2.put("infoDownloadBytes", new p۰۷۷w1.a("infoDownloadBytes", "INTEGER", false, 0, null, 1));
                map2.put("infoTotalBytes", new p۰۷۷w1.a("infoTotalBytes", "INTEGER", false, 0, null, 1));
                map2.put("infoExpireEpochSeconds", new p۰۷۷w1.a("infoExpireEpochSeconds", "INTEGER", false, 0, null, 1));
                map2.put("profileTitle", new p۰۷۷w1.a("profileTitle", "TEXT", false, 0, null, 1));
                map2.put("inactive", new p۰۷۷w1.a("inactive", "INTEGER", true, 0, null, 1));
                e eVar2 = new e("subscriptions", map2, new HashSet(0), new HashSet(0));
                e eVarA2 = e.a(aVar, "subscriptions");
                if (eVar2.equals(eVarA2)) {
                    return new z(null, true);
                }
                return new z("subscriptions(com.youdidking.nightlineng.data.local.SubscriptionEntity).\n Expected:\n" + eVar2 + "\n Found:\n" + eVarA2, false);
            }

            @Override // androidx.room.y
            public void onPostMigrate(a aVar) {
            }
        };
        j.f(hVar, "configuration");
        int i3 = yVar.version;
        C۰۰۱۵l r3 = new C۰۰۱۵l();
        r3.f۳۲۰a = i3;
        r3.f۳۲۱b = hVar;
        r3.f۳۲۲c = yVar;
        Context context = hVar.f۷۵۶۸a;
        j.f(context, "context");
        hVar.f۷۵۷۰c.getClass();
        return new g(context, hVar.f۷۵۶۹b, r3);
    }

    @Override // androidx.room.u
    public List<v1.a> getAutoMigrations(Map<Class<Object>, Object> map) {
        return new ArrayList();
    }

    @Override // androidx.room.u
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.u
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(ProfileDao.class, ProfileDao_Impl.getRequiredConverters());
        map.put(SubscriptionDao.class, SubscriptionDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.youdidking.nightlineng.data.local.NightLineDatabase
    public ProfileDao profileDao() {
        ProfileDao profileDao;
        if (this._profileDao != null) {
            return this._profileDao;
        }
        synchronized (this) {
            try {
                if (this._profileDao == null) {
                    this._profileDao = new ProfileDao_Impl(this);
                }
                profileDao = this._profileDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return profileDao;
    }

    @Override // com.youdidking.nightlineng.data.local.NightLineDatabase
    public SubscriptionDao subscriptionDao() {
        SubscriptionDao subscriptionDao;
        if (this._subscriptionDao != null) {
            return this._subscriptionDao;
        }
        synchronized (this) {
            try {
                if (this._subscriptionDao == null) {
                    this._subscriptionDao = new SubscriptionDao_Impl(this);
                }
                subscriptionDao = this._subscriptionDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return subscriptionDao;
    }
}
