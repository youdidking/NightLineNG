package com.youdidking.nightlineng.data.local;

import Y1.n;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.A;
import androidx.room.C;
import androidx.room.C۰۵۱۴e;
import androidx.room.i;
import androidx.room.j;
import androidx.room.u;
import c2.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import p۰۴۲m.q0;
import p۰۶۸u.k;
import p۰۸۵y1.e;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileDao_Impl implements ProfileDao {
    private final u __db;
    private final i __deletionAdapterOfProfileEntity;
    private final j __insertionAdapterOfProfileEntity;
    private final C __preparedStmtOfClearAll;
    private final C __preparedStmtOfDeleteById;
    private final C __preparedStmtOfDeleteBySubscription;

    public ProfileDao_Impl(u uVar) {
        this.__db = uVar;
        this.__insertionAdapterOfProfileEntity = new j(uVar) { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.1
            @Override // androidx.room.j
            public void bind(e eVar, ProfileEntity profileEntity) {
                eVar.p(1, profileEntity.getId());
                eVar.p(2, profileEntity.getName());
                eVar.p(3, profileEntity.getProtocol());
                eVar.p(4, profileEntity.getServerAddress());
                eVar.s(5, profileEntity.getServerPort());
                eVar.p(6, profileEntity.getSecret());
                eVar.p(7, profileEntity.getTransport());
                eVar.p(8, profileEntity.getPath());
                eVar.p(9, profileEntity.getHost());
                eVar.p(10, profileEntity.getSni());
                eVar.p(11, profileEntity.getSecurity());
                eVar.p(12, profileEntity.getRealityPublicKey());
                eVar.p(13, profileEntity.getRealityShortId());
                eVar.p(14, profileEntity.getSpiderX());
                eVar.p(15, profileEntity.getFlow());
                eVar.p(16, profileEntity.getFingerprint());
                eVar.p(17, profileEntity.getAlpn());
                eVar.p(18, profileEntity.getCipherSuites());
                eVar.p(19, profileEntity.getCurvePreferences());
                eVar.s(20, profileEntity.getEnableSessionResumption() ? 1L : 0L);
                eVar.s(21, profileEntity.getTcpUserTimeout());
                eVar.p(22, profileEntity.getEchConfigList());
                eVar.p(23, profileEntity.getTargetStrategy());
                eVar.p(24, profileEntity.getSsMethod());
                eVar.p(25, profileEntity.getTuicPassword());
                eVar.p(26, profileEntity.getUsername());
                eVar.p(27, profileEntity.getWgPrivateKey());
                eVar.p(28, profileEntity.getWgPeerPublicKey());
                eVar.p(29, profileEntity.getWgLocalAddress());
                eVar.p(30, profileEntity.getWgReserved());
                eVar.s(31, profileEntity.getAwgEnabled() ? 1L : 0L);
                eVar.s(32, profileEntity.getAwgJc());
                eVar.s(33, profileEntity.getAwgJmin());
                eVar.s(34, profileEntity.getAwgJmax());
                eVar.s(35, profileEntity.getAwgS1());
                eVar.s(36, profileEntity.getAwgS2());
                eVar.p(37, profileEntity.getAwgH1());
                eVar.p(38, profileEntity.getAwgH2());
                eVar.p(39, profileEntity.getAwgH3());
                eVar.p(40, profileEntity.getAwgH4());
                eVar.p(41, profileEntity.getAlanMethod());
                eVar.s(42, profileEntity.getAlanStride());
                eVar.p(43, profileEntity.getAetherProtocol());
                eVar.p(44, profileEntity.getAetherTransport());
                eVar.p(45, profileEntity.getAetherEndpointOuter());
                eVar.p(46, profileEntity.getAetherEndpointInner());
                eVar.p(47, profileEntity.getAetherScanMode());
                eVar.p(48, profileEntity.getAetherObfuscation());
                eVar.p(49, profileEntity.getAetherFingerprint());
                eVar.p(50, profileEntity.getAetherMasqueSni());
                eVar.s(51, profileEntity.getAetherFragment() ? 1L : 0L);
                eVar.p(52, profileEntity.getAetherFragmentSize());
                eVar.p(53, profileEntity.getAetherFragmentDelay());
                eVar.s(54, profileEntity.getAetherEch() ? 1L : 0L);
                eVar.p(55, profileEntity.getAetherEchDns());
                eVar.p(56, profileEntity.getAetherEchDomain());
                eVar.p(57, profileEntity.getAetherIpVersion());
                eVar.p(58, profileEntity.getAetherDns());
                eVar.p(59, profileEntity.getAetherExitLoc());
                eVar.p(60, profileEntity.getAetherExitNodeName());
                eVar.s(61, profileEntity.getAetherListenPort());
                eVar.p(62, profileEntity.getAetherCommand());
                eVar.p(63, profileEntity.getAetherPsiphon());
                eVar.p(64, profileEntity.getAetherPsiphonMode());
                eVar.p(65, profileEntity.getAetherPsiphonCdnSets());
                eVar.p(66, profileEntity.getAetherPsiphonCdnIps());
                eVar.p(67, profileEntity.getAetherPsiphonCdnSni());
                eVar.p(68, profileEntity.getAetherPsiphonRegion());
                eVar.s(69, profileEntity.getAetherPsiphonBundledList() ? 1L : 0L);
                eVar.p(70, profileEntity.getAetherTor());
                eVar.p(71, profileEntity.getAetherTorBridges());
                eVar.p(72, profileEntity.getAetherTorBridgeLines());
                eVar.p(73, profileEntity.getAetherTorRelays());
                eVar.s(74, profileEntity.getMtu());
                if (profileEntity.getSubscriptionId() == null) {
                    eVar.F(75);
                } else {
                    eVar.p(75, profileEntity.getSubscriptionId());
                }
                if (profileEntity.getRawConfigJson() == null) {
                    eVar.F(76);
                } else {
                    eVar.p(76, profileEntity.getRawConfigJson());
                }
                if (profileEntity.getLastTcpPingMs() == null) {
                    eVar.F(77);
                } else {
                    eVar.s(77, profileEntity.getLastTcpPingMs().longValue());
                }
                if (profileEntity.getLastDelayMs() == null) {
                    eVar.F(78);
                } else {
                    eVar.s(78, profileEntity.getLastDelayMs().longValue());
                }
            }

            @Override // androidx.room.C
            public String createQuery() {
                return "INSERT OR REPLACE INTO `profiles` (`id`,`name`,`protocol`,`serverAddress`,`serverPort`,`secret`,`transport`,`path`,`host`,`sni`,`security`,`realityPublicKey`,`realityShortId`,`spiderX`,`flow`,`fingerprint`,`alpn`,`cipherSuites`,`curvePreferences`,`enableSessionResumption`,`tcpUserTimeout`,`echConfigList`,`targetStrategy`,`ssMethod`,`tuicPassword`,`username`,`wgPrivateKey`,`wgPeerPublicKey`,`wgLocalAddress`,`wgReserved`,`awgEnabled`,`awgJc`,`awgJmin`,`awgJmax`,`awgS1`,`awgS2`,`awgH1`,`awgH2`,`awgH3`,`awgH4`,`alanMethod`,`alanStride`,`aetherProtocol`,`aetherTransport`,`aetherEndpointOuter`,`aetherEndpointInner`,`aetherScanMode`,`aetherObfuscation`,`aetherFingerprint`,`aetherMasqueSni`,`aetherFragment`,`aetherFragmentSize`,`aetherFragmentDelay`,`aetherEch`,`aetherEchDns`,`aetherEchDomain`,`aetherIpVersion`,`aetherDns`,`aetherExitLoc`,`aetherExitNodeName`,`aetherListenPort`,`aetherCommand`,`aetherPsiphon`,`aetherPsiphonMode`,`aetherPsiphonCdnSets`,`aetherPsiphonCdnIps`,`aetherPsiphonCdnSni`,`aetherPsiphonRegion`,`aetherPsiphonBundledList`,`aetherTor`,`aetherTorBridges`,`aetherTorBridgeLines`,`aetherTorRelays`,`mtu`,`subscriptionId`,`rawConfigJson`,`lastTcpPingMs`,`lastDelayMs`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deletionAdapterOfProfileEntity = new i(uVar) { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(uVar);
                p۰۴۵m2.j.f(uVar, "database");
            }

            @Override // androidx.room.i
            public void bind(e eVar, ProfileEntity profileEntity) {
                eVar.p(1, profileEntity.getId());
            }

            @Override // androidx.room.C
            public String createQuery() {
                return "DELETE FROM `profiles` WHERE `id` = ?";
            }
        };
        this.__preparedStmtOfDeleteById = new C(uVar) { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.3
            @Override // androidx.room.C
            public String createQuery() {
                return "DELETE FROM profiles WHERE id = ?";
            }
        };
        this.__preparedStmtOfDeleteBySubscription = new C(uVar) { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.4
            @Override // androidx.room.C
            public String createQuery() {
                return "DELETE FROM profiles WHERE subscriptionId = ?";
            }
        };
        this.__preparedStmtOfClearAll = new C(uVar) { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.5
            @Override // androidx.room.C
            public String createQuery() {
                return "DELETE FROM profiles";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.youdidking.nightlineng.data.local.ProfileDao
    public Object clearAll(d dVar) {
        return Y0.d.y(this.__db, new Callable<n>() { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public n call() {
                e eVarAcquire = ProfileDao_Impl.this.__preparedStmtOfClearAll.acquire();
                try {
                    ProfileDao_Impl.this.__db.beginTransaction();
                    try {
                        eVarAcquire.v();
                        ProfileDao_Impl.this.__db.setTransactionSuccessful();
                        n nVar = n.f۶۷۷۲a;
                        ProfileDao_Impl.this.__db.endTransaction();
                        ProfileDao_Impl.this.__preparedStmtOfClearAll.release(eVarAcquire);
                        return nVar;
                    } catch (Throwable th) {
                        ProfileDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProfileDao_Impl.this.__preparedStmtOfClearAll.release(eVarAcquire);
                    throw th2;
                }
            }
        }, dVar);
    }

    @Override // com.youdidking.nightlineng.data.local.ProfileDao
    public Object delete(final ProfileEntity profileEntity, d dVar) {
        return Y0.d.y(this.__db, new Callable<n>() { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public n call() {
                ProfileDao_Impl.this.__db.beginTransaction();
                try {
                    ProfileDao_Impl.this.__deletionAdapterOfProfileEntity.handle(profileEntity);
                    ProfileDao_Impl.this.__db.setTransactionSuccessful();
                    return n.f۶۷۷۲a;
                } finally {
                    ProfileDao_Impl.this.__db.endTransaction();
                }
            }
        }, dVar);
    }

    @Override // com.youdidking.nightlineng.data.local.ProfileDao
    public Object deleteById(final String str, d dVar) {
        return Y0.d.y(this.__db, new Callable<n>() { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public n call() {
                e eVarAcquire = ProfileDao_Impl.this.__preparedStmtOfDeleteById.acquire();
                eVarAcquire.p(1, str);
                try {
                    ProfileDao_Impl.this.__db.beginTransaction();
                    try {
                        eVarAcquire.v();
                        ProfileDao_Impl.this.__db.setTransactionSuccessful();
                        n nVar = n.f۶۷۷۲a;
                        ProfileDao_Impl.this.__db.endTransaction();
                        ProfileDao_Impl.this.__preparedStmtOfDeleteById.release(eVarAcquire);
                        return nVar;
                    } catch (Throwable th) {
                        ProfileDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProfileDao_Impl.this.__preparedStmtOfDeleteById.release(eVarAcquire);
                    throw th2;
                }
            }
        }, dVar);
    }

    @Override // com.youdidking.nightlineng.data.local.ProfileDao
    public Object deleteBySubscription(final String str, d dVar) {
        return Y0.d.y(this.__db, new Callable<n>() { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public n call() {
                e eVarAcquire = ProfileDao_Impl.this.__preparedStmtOfDeleteBySubscription.acquire();
                eVarAcquire.p(1, str);
                try {
                    ProfileDao_Impl.this.__db.beginTransaction();
                    try {
                        eVarAcquire.v();
                        ProfileDao_Impl.this.__db.setTransactionSuccessful();
                        n nVar = n.f۶۷۷۲a;
                        ProfileDao_Impl.this.__db.endTransaction();
                        ProfileDao_Impl.this.__preparedStmtOfDeleteBySubscription.release(eVarAcquire);
                        return nVar;
                    } catch (Throwable th) {
                        ProfileDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProfileDao_Impl.this.__preparedStmtOfDeleteBySubscription.release(eVarAcquire);
                    throw th2;
                }
            }
        }, dVar);
    }

    @Override // com.youdidking.nightlineng.data.local.ProfileDao
    public Object getAllOnce(d dVar) {
        final A a3 = A.a(0, "SELECT * FROM profiles");
        return Y0.d.x(this.__db, new CancellationSignal(), new Callable<List<ProfileEntity>>() { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.12
            @Override // java.util.concurrent.Callable
            public List<ProfileEntity> call() throws Throwable {
                AnonymousClass12 anonymousClass12;
                Cursor cursorJ = k.j(ProfileDao_Impl.this.__db, a3);
                try {
                    int iE = p۰۶۷t2.i.e(cursorJ, "id");
                    int iE2 = p۰۶۷t2.i.e(cursorJ, "name");
                    int iE3 = p۰۶۷t2.i.e(cursorJ, "protocol");
                    int iE4 = p۰۶۷t2.i.e(cursorJ, "serverAddress");
                    int iE5 = p۰۶۷t2.i.e(cursorJ, "serverPort");
                    int iE6 = p۰۶۷t2.i.e(cursorJ, "secret");
                    int iE7 = p۰۶۷t2.i.e(cursorJ, "transport");
                    int iE8 = p۰۶۷t2.i.e(cursorJ, "path");
                    int iE9 = p۰۶۷t2.i.e(cursorJ, "host");
                    int iE10 = p۰۶۷t2.i.e(cursorJ, "sni");
                    int iE11 = p۰۶۷t2.i.e(cursorJ, "security");
                    int iE12 = p۰۶۷t2.i.e(cursorJ, "realityPublicKey");
                    int iE13 = p۰۶۷t2.i.e(cursorJ, "realityShortId");
                    int iE14 = p۰۶۷t2.i.e(cursorJ, "spiderX");
                    try {
                        int iE15 = p۰۶۷t2.i.e(cursorJ, "flow");
                        int iE16 = p۰۶۷t2.i.e(cursorJ, "fingerprint");
                        int iE17 = p۰۶۷t2.i.e(cursorJ, "alpn");
                        int iE18 = p۰۶۷t2.i.e(cursorJ, "cipherSuites");
                        int iE19 = p۰۶۷t2.i.e(cursorJ, "curvePreferences");
                        int iE20 = p۰۶۷t2.i.e(cursorJ, "enableSessionResumption");
                        int iE21 = p۰۶۷t2.i.e(cursorJ, "tcpUserTimeout");
                        int iE22 = p۰۶۷t2.i.e(cursorJ, "echConfigList");
                        int iE23 = p۰۶۷t2.i.e(cursorJ, "targetStrategy");
                        int iE24 = p۰۶۷t2.i.e(cursorJ, "ssMethod");
                        int iE25 = p۰۶۷t2.i.e(cursorJ, "tuicPassword");
                        int iE26 = p۰۶۷t2.i.e(cursorJ, "username");
                        int iE27 = p۰۶۷t2.i.e(cursorJ, "wgPrivateKey");
                        int iE28 = p۰۶۷t2.i.e(cursorJ, "wgPeerPublicKey");
                        int iE29 = p۰۶۷t2.i.e(cursorJ, "wgLocalAddress");
                        int iE30 = p۰۶۷t2.i.e(cursorJ, "wgReserved");
                        int iE31 = p۰۶۷t2.i.e(cursorJ, "awgEnabled");
                        int iE32 = p۰۶۷t2.i.e(cursorJ, "awgJc");
                        int iE33 = p۰۶۷t2.i.e(cursorJ, "awgJmin");
                        int iE34 = p۰۶۷t2.i.e(cursorJ, "awgJmax");
                        int iE35 = p۰۶۷t2.i.e(cursorJ, "awgS1");
                        int iE36 = p۰۶۷t2.i.e(cursorJ, "awgS2");
                        int iE37 = p۰۶۷t2.i.e(cursorJ, "awgH1");
                        int iE38 = p۰۶۷t2.i.e(cursorJ, "awgH2");
                        int iE39 = p۰۶۷t2.i.e(cursorJ, "awgH3");
                        int iE40 = p۰۶۷t2.i.e(cursorJ, "awgH4");
                        int iE41 = p۰۶۷t2.i.e(cursorJ, "alanMethod");
                        int iE42 = p۰۶۷t2.i.e(cursorJ, "alanStride");
                        int iE43 = p۰۶۷t2.i.e(cursorJ, "aetherProtocol");
                        int iE44 = p۰۶۷t2.i.e(cursorJ, "aetherTransport");
                        int iE45 = p۰۶۷t2.i.e(cursorJ, "aetherEndpointOuter");
                        int iE46 = p۰۶۷t2.i.e(cursorJ, "aetherEndpointInner");
                        int iE47 = p۰۶۷t2.i.e(cursorJ, "aetherScanMode");
                        int iE48 = p۰۶۷t2.i.e(cursorJ, "aetherObfuscation");
                        int iE49 = p۰۶۷t2.i.e(cursorJ, "aetherFingerprint");
                        int iE50 = p۰۶۷t2.i.e(cursorJ, "aetherMasqueSni");
                        int iE51 = p۰۶۷t2.i.e(cursorJ, "aetherFragment");
                        int iE52 = p۰۶۷t2.i.e(cursorJ, "aetherFragmentSize");
                        int iE53 = p۰۶۷t2.i.e(cursorJ, "aetherFragmentDelay");
                        int iE54 = p۰۶۷t2.i.e(cursorJ, "aetherEch");
                        int iE55 = p۰۶۷t2.i.e(cursorJ, "aetherEchDns");
                        int iE56 = p۰۶۷t2.i.e(cursorJ, "aetherEchDomain");
                        int iE57 = p۰۶۷t2.i.e(cursorJ, "aetherIpVersion");
                        int iE58 = p۰۶۷t2.i.e(cursorJ, "aetherDns");
                        int iE59 = p۰۶۷t2.i.e(cursorJ, "aetherExitLoc");
                        int iE60 = p۰۶۷t2.i.e(cursorJ, "aetherExitNodeName");
                        int iE61 = p۰۶۷t2.i.e(cursorJ, "aetherListenPort");
                        int iE62 = p۰۶۷t2.i.e(cursorJ, "aetherCommand");
                        int iE63 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphon");
                        int iE64 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonMode");
                        int iE65 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonCdnSets");
                        int iE66 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonCdnIps");
                        int iE67 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonCdnSni");
                        int iE68 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonRegion");
                        int iE69 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonBundledList");
                        int iE70 = p۰۶۷t2.i.e(cursorJ, "aetherTor");
                        int iE71 = p۰۶۷t2.i.e(cursorJ, "aetherTorBridges");
                        int iE72 = p۰۶۷t2.i.e(cursorJ, "aetherTorBridgeLines");
                        int iE73 = p۰۶۷t2.i.e(cursorJ, "aetherTorRelays");
                        int iE74 = p۰۶۷t2.i.e(cursorJ, "mtu");
                        int iE75 = p۰۶۷t2.i.e(cursorJ, "subscriptionId");
                        int iE76 = p۰۶۷t2.i.e(cursorJ, "rawConfigJson");
                        int iE77 = p۰۶۷t2.i.e(cursorJ, "lastTcpPingMs");
                        int iE78 = p۰۶۷t2.i.e(cursorJ, "lastDelayMs");
                        int i3 = iE14;
                        ArrayList arrayList = new ArrayList(cursorJ.getCount());
                        while (cursorJ.moveToNext()) {
                            String string = cursorJ.getString(iE);
                            String string2 = cursorJ.getString(iE2);
                            String string3 = cursorJ.getString(iE3);
                            String string4 = cursorJ.getString(iE4);
                            int i4 = cursorJ.getInt(iE5);
                            String string5 = cursorJ.getString(iE6);
                            String string6 = cursorJ.getString(iE7);
                            String string7 = cursorJ.getString(iE8);
                            String string8 = cursorJ.getString(iE9);
                            String string9 = cursorJ.getString(iE10);
                            String string10 = cursorJ.getString(iE11);
                            String string11 = cursorJ.getString(iE12);
                            String string12 = cursorJ.getString(iE13);
                            int i5 = i3;
                            String string13 = cursorJ.getString(i5);
                            int i6 = iE;
                            int i7 = iE15;
                            String string14 = cursorJ.getString(i7);
                            iE15 = i7;
                            int i8 = iE16;
                            String string15 = cursorJ.getString(i8);
                            iE16 = i8;
                            int i9 = iE17;
                            String string16 = cursorJ.getString(i9);
                            iE17 = i9;
                            int i10 = iE18;
                            String string17 = cursorJ.getString(i10);
                            iE18 = i10;
                            int i11 = iE19;
                            String string18 = cursorJ.getString(i11);
                            iE19 = i11;
                            int i12 = iE20;
                            boolean z3 = cursorJ.getInt(i12) != 0;
                            int i13 = iE21;
                            int i14 = cursorJ.getInt(i13);
                            int i15 = iE22;
                            String string19 = cursorJ.getString(i15);
                            iE22 = i15;
                            int i16 = iE23;
                            String string20 = cursorJ.getString(i16);
                            iE23 = i16;
                            int i17 = iE24;
                            String string21 = cursorJ.getString(i17);
                            iE24 = i17;
                            int i18 = iE25;
                            String string22 = cursorJ.getString(i18);
                            iE25 = i18;
                            int i19 = iE26;
                            String string23 = cursorJ.getString(i19);
                            iE26 = i19;
                            int i20 = iE27;
                            String string24 = cursorJ.getString(i20);
                            iE27 = i20;
                            int i21 = iE28;
                            String string25 = cursorJ.getString(i21);
                            iE28 = i21;
                            int i22 = iE29;
                            String string26 = cursorJ.getString(i22);
                            iE29 = i22;
                            int i23 = iE30;
                            String string27 = cursorJ.getString(i23);
                            iE30 = i23;
                            iE31 = iE31;
                            boolean z4 = cursorJ.getInt(iE31) != 0;
                            int i24 = cursorJ.getInt(iE32);
                            iE32 = iE32;
                            int i25 = iE33;
                            int i26 = cursorJ.getInt(i25);
                            iE33 = i25;
                            int i27 = iE34;
                            int i28 = cursorJ.getInt(i27);
                            iE34 = i27;
                            int i29 = iE35;
                            int i30 = cursorJ.getInt(i29);
                            iE35 = i29;
                            int i31 = iE36;
                            int i32 = cursorJ.getInt(i31);
                            iE36 = i31;
                            int i33 = iE37;
                            String string28 = cursorJ.getString(i33);
                            iE37 = i33;
                            int i34 = iE38;
                            String string29 = cursorJ.getString(i34);
                            iE38 = i34;
                            int i35 = iE39;
                            String string30 = cursorJ.getString(i35);
                            iE39 = i35;
                            int i36 = iE40;
                            String string31 = cursorJ.getString(i36);
                            iE40 = i36;
                            int i37 = iE41;
                            String string32 = cursorJ.getString(i37);
                            iE41 = i37;
                            int i38 = iE42;
                            int i39 = cursorJ.getInt(i38);
                            iE42 = i38;
                            int i40 = iE43;
                            String string33 = cursorJ.getString(i40);
                            iE43 = i40;
                            int i41 = iE44;
                            String string34 = cursorJ.getString(i41);
                            iE44 = i41;
                            int i42 = iE45;
                            String string35 = cursorJ.getString(i42);
                            iE45 = i42;
                            int i43 = iE46;
                            String string36 = cursorJ.getString(i43);
                            iE46 = i43;
                            int i44 = iE47;
                            String string37 = cursorJ.getString(i44);
                            iE47 = i44;
                            int i45 = iE48;
                            String string38 = cursorJ.getString(i45);
                            iE48 = i45;
                            int i46 = iE49;
                            String string39 = cursorJ.getString(i46);
                            iE49 = i46;
                            int i47 = iE50;
                            String string40 = cursorJ.getString(i47);
                            iE50 = i47;
                            iE51 = iE51;
                            boolean z5 = cursorJ.getInt(iE51) != 0;
                            String string41 = cursorJ.getString(iE52);
                            iE52 = iE52;
                            int i48 = iE53;
                            String string42 = cursorJ.getString(i48);
                            iE53 = i48;
                            iE54 = iE54;
                            boolean z6 = cursorJ.getInt(iE54) != 0;
                            String string43 = cursorJ.getString(iE55);
                            iE55 = iE55;
                            int i49 = iE56;
                            String string44 = cursorJ.getString(i49);
                            iE56 = i49;
                            int i50 = iE57;
                            String string45 = cursorJ.getString(i50);
                            iE57 = i50;
                            int i51 = iE58;
                            String string46 = cursorJ.getString(i51);
                            iE58 = i51;
                            int i52 = iE59;
                            String string47 = cursorJ.getString(i52);
                            iE59 = i52;
                            int i53 = iE60;
                            String string48 = cursorJ.getString(i53);
                            iE60 = i53;
                            int i54 = iE61;
                            int i55 = cursorJ.getInt(i54);
                            iE61 = i54;
                            int i56 = iE62;
                            String string49 = cursorJ.getString(i56);
                            iE62 = i56;
                            int i57 = iE63;
                            String string50 = cursorJ.getString(i57);
                            iE63 = i57;
                            int i58 = iE64;
                            String string51 = cursorJ.getString(i58);
                            iE64 = i58;
                            int i59 = iE65;
                            String string52 = cursorJ.getString(i59);
                            iE65 = i59;
                            int i60 = iE66;
                            String string53 = cursorJ.getString(i60);
                            iE66 = i60;
                            int i61 = iE67;
                            String string54 = cursorJ.getString(i61);
                            iE67 = i61;
                            int i62 = iE68;
                            String string55 = cursorJ.getString(i62);
                            iE68 = i62;
                            iE69 = iE69;
                            boolean z7 = cursorJ.getInt(iE69) != 0;
                            String string56 = cursorJ.getString(iE70);
                            iE70 = iE70;
                            int i63 = iE71;
                            String string57 = cursorJ.getString(i63);
                            iE71 = i63;
                            int i64 = iE72;
                            String string58 = cursorJ.getString(i64);
                            iE72 = i64;
                            int i65 = iE73;
                            String string59 = cursorJ.getString(i65);
                            iE73 = i65;
                            int i66 = iE74;
                            int i67 = cursorJ.getInt(i66);
                            iE74 = i66;
                            iE75 = iE75;
                            arrayList.add(new ProfileEntity(string, string2, string3, string4, i4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, z3, i14, string19, string20, string21, string22, string23, string24, string25, string26, string27, z4, i24, i26, i28, i30, i32, string28, string29, string30, string31, string32, i39, string33, string34, string35, string36, string37, string38, string39, string40, z5, string41, string42, z6, string43, string44, string45, string46, string47, string48, i55, string49, string50, string51, string52, string53, string54, string55, z7, string56, string57, string58, string59, i67, cursorJ.isNull(iE75) ? null : cursorJ.getString(iE75), cursorJ.isNull(iE76) ? null : cursorJ.getString(iE76), cursorJ.isNull(iE77) ? null : Long.valueOf(cursorJ.getLong(iE77)), cursorJ.isNull(iE78) ? null : Long.valueOf(cursorJ.getLong(iE78))));
                            iE20 = i12;
                            iE = i6;
                            iE21 = i13;
                            i3 = i5;
                        }
                        cursorJ.close();
                        a3.b();
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass12 = this;
                        cursorJ.close();
                        a3.b();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass12 = this;
                }
            }
        }, dVar);
    }

    @Override // com.youdidking.nightlineng.data.local.ProfileDao
    public InterfaceC۰۹۱۶e observeAll() {
        final A a3 = A.a(0, "SELECT * FROM profiles ORDER BY name");
        return new q0(new C۰۵۱۴e(this.__db, new String[]{"profiles"}, new Callable<List<ProfileEntity>>() { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.11
            public void finalize() {
                a3.b();
            }

            @Override // java.util.concurrent.Callable
            public List<ProfileEntity> call() {
                Cursor cursorJ = k.j(ProfileDao_Impl.this.__db, a3);
                try {
                    int iE = p۰۶۷t2.i.e(cursorJ, "id");
                    int iE2 = p۰۶۷t2.i.e(cursorJ, "name");
                    int iE3 = p۰۶۷t2.i.e(cursorJ, "protocol");
                    int iE4 = p۰۶۷t2.i.e(cursorJ, "serverAddress");
                    int iE5 = p۰۶۷t2.i.e(cursorJ, "serverPort");
                    int iE6 = p۰۶۷t2.i.e(cursorJ, "secret");
                    int iE7 = p۰۶۷t2.i.e(cursorJ, "transport");
                    int iE8 = p۰۶۷t2.i.e(cursorJ, "path");
                    int iE9 = p۰۶۷t2.i.e(cursorJ, "host");
                    int iE10 = p۰۶۷t2.i.e(cursorJ, "sni");
                    int iE11 = p۰۶۷t2.i.e(cursorJ, "security");
                    int iE12 = p۰۶۷t2.i.e(cursorJ, "realityPublicKey");
                    int iE13 = p۰۶۷t2.i.e(cursorJ, "realityShortId");
                    int iE14 = p۰۶۷t2.i.e(cursorJ, "spiderX");
                    int iE15 = p۰۶۷t2.i.e(cursorJ, "flow");
                    int iE16 = p۰۶۷t2.i.e(cursorJ, "fingerprint");
                    int iE17 = p۰۶۷t2.i.e(cursorJ, "alpn");
                    int iE18 = p۰۶۷t2.i.e(cursorJ, "cipherSuites");
                    int iE19 = p۰۶۷t2.i.e(cursorJ, "curvePreferences");
                    int iE20 = p۰۶۷t2.i.e(cursorJ, "enableSessionResumption");
                    int iE21 = p۰۶۷t2.i.e(cursorJ, "tcpUserTimeout");
                    int iE22 = p۰۶۷t2.i.e(cursorJ, "echConfigList");
                    int iE23 = p۰۶۷t2.i.e(cursorJ, "targetStrategy");
                    int iE24 = p۰۶۷t2.i.e(cursorJ, "ssMethod");
                    int iE25 = p۰۶۷t2.i.e(cursorJ, "tuicPassword");
                    int iE26 = p۰۶۷t2.i.e(cursorJ, "username");
                    int iE27 = p۰۶۷t2.i.e(cursorJ, "wgPrivateKey");
                    int iE28 = p۰۶۷t2.i.e(cursorJ, "wgPeerPublicKey");
                    int iE29 = p۰۶۷t2.i.e(cursorJ, "wgLocalAddress");
                    int iE30 = p۰۶۷t2.i.e(cursorJ, "wgReserved");
                    int iE31 = p۰۶۷t2.i.e(cursorJ, "awgEnabled");
                    int iE32 = p۰۶۷t2.i.e(cursorJ, "awgJc");
                    int iE33 = p۰۶۷t2.i.e(cursorJ, "awgJmin");
                    int iE34 = p۰۶۷t2.i.e(cursorJ, "awgJmax");
                    int iE35 = p۰۶۷t2.i.e(cursorJ, "awgS1");
                    int iE36 = p۰۶۷t2.i.e(cursorJ, "awgS2");
                    int iE37 = p۰۶۷t2.i.e(cursorJ, "awgH1");
                    int iE38 = p۰۶۷t2.i.e(cursorJ, "awgH2");
                    int iE39 = p۰۶۷t2.i.e(cursorJ, "awgH3");
                    int iE40 = p۰۶۷t2.i.e(cursorJ, "awgH4");
                    int iE41 = p۰۶۷t2.i.e(cursorJ, "alanMethod");
                    int iE42 = p۰۶۷t2.i.e(cursorJ, "alanStride");
                    int iE43 = p۰۶۷t2.i.e(cursorJ, "aetherProtocol");
                    int iE44 = p۰۶۷t2.i.e(cursorJ, "aetherTransport");
                    int iE45 = p۰۶۷t2.i.e(cursorJ, "aetherEndpointOuter");
                    int iE46 = p۰۶۷t2.i.e(cursorJ, "aetherEndpointInner");
                    int iE47 = p۰۶۷t2.i.e(cursorJ, "aetherScanMode");
                    int iE48 = p۰۶۷t2.i.e(cursorJ, "aetherObfuscation");
                    int iE49 = p۰۶۷t2.i.e(cursorJ, "aetherFingerprint");
                    int iE50 = p۰۶۷t2.i.e(cursorJ, "aetherMasqueSni");
                    int iE51 = p۰۶۷t2.i.e(cursorJ, "aetherFragment");
                    int iE52 = p۰۶۷t2.i.e(cursorJ, "aetherFragmentSize");
                    int iE53 = p۰۶۷t2.i.e(cursorJ, "aetherFragmentDelay");
                    int iE54 = p۰۶۷t2.i.e(cursorJ, "aetherEch");
                    int iE55 = p۰۶۷t2.i.e(cursorJ, "aetherEchDns");
                    int iE56 = p۰۶۷t2.i.e(cursorJ, "aetherEchDomain");
                    int iE57 = p۰۶۷t2.i.e(cursorJ, "aetherIpVersion");
                    int iE58 = p۰۶۷t2.i.e(cursorJ, "aetherDns");
                    int iE59 = p۰۶۷t2.i.e(cursorJ, "aetherExitLoc");
                    int iE60 = p۰۶۷t2.i.e(cursorJ, "aetherExitNodeName");
                    int iE61 = p۰۶۷t2.i.e(cursorJ, "aetherListenPort");
                    int iE62 = p۰۶۷t2.i.e(cursorJ, "aetherCommand");
                    int iE63 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphon");
                    int iE64 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonMode");
                    int iE65 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonCdnSets");
                    int iE66 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonCdnIps");
                    int iE67 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonCdnSni");
                    int iE68 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonRegion");
                    int iE69 = p۰۶۷t2.i.e(cursorJ, "aetherPsiphonBundledList");
                    int iE70 = p۰۶۷t2.i.e(cursorJ, "aetherTor");
                    int iE71 = p۰۶۷t2.i.e(cursorJ, "aetherTorBridges");
                    int iE72 = p۰۶۷t2.i.e(cursorJ, "aetherTorBridgeLines");
                    int iE73 = p۰۶۷t2.i.e(cursorJ, "aetherTorRelays");
                    int iE74 = p۰۶۷t2.i.e(cursorJ, "mtu");
                    int iE75 = p۰۶۷t2.i.e(cursorJ, "subscriptionId");
                    int iE76 = p۰۶۷t2.i.e(cursorJ, "rawConfigJson");
                    int iE77 = p۰۶۷t2.i.e(cursorJ, "lastTcpPingMs");
                    int iE78 = p۰۶۷t2.i.e(cursorJ, "lastDelayMs");
                    int i3 = iE14;
                    ArrayList arrayList = new ArrayList(cursorJ.getCount());
                    while (cursorJ.moveToNext()) {
                        String string = cursorJ.getString(iE);
                        String string2 = cursorJ.getString(iE2);
                        String string3 = cursorJ.getString(iE3);
                        String string4 = cursorJ.getString(iE4);
                        int i4 = cursorJ.getInt(iE5);
                        String string5 = cursorJ.getString(iE6);
                        String string6 = cursorJ.getString(iE7);
                        String string7 = cursorJ.getString(iE8);
                        String string8 = cursorJ.getString(iE9);
                        String string9 = cursorJ.getString(iE10);
                        String string10 = cursorJ.getString(iE11);
                        String string11 = cursorJ.getString(iE12);
                        String string12 = cursorJ.getString(iE13);
                        int i5 = i3;
                        String string13 = cursorJ.getString(i5);
                        int i6 = iE;
                        int i7 = iE15;
                        String string14 = cursorJ.getString(i7);
                        iE15 = i7;
                        int i8 = iE16;
                        String string15 = cursorJ.getString(i8);
                        iE16 = i8;
                        int i9 = iE17;
                        String string16 = cursorJ.getString(i9);
                        iE17 = i9;
                        int i10 = iE18;
                        String string17 = cursorJ.getString(i10);
                        iE18 = i10;
                        int i11 = iE19;
                        String string18 = cursorJ.getString(i11);
                        iE19 = i11;
                        int i12 = iE20;
                        boolean z3 = cursorJ.getInt(i12) != 0;
                        int i13 = iE21;
                        int i14 = cursorJ.getInt(i13);
                        int i15 = iE22;
                        String string19 = cursorJ.getString(i15);
                        iE22 = i15;
                        int i16 = iE23;
                        String string20 = cursorJ.getString(i16);
                        iE23 = i16;
                        int i17 = iE24;
                        String string21 = cursorJ.getString(i17);
                        iE24 = i17;
                        int i18 = iE25;
                        String string22 = cursorJ.getString(i18);
                        iE25 = i18;
                        int i19 = iE26;
                        String string23 = cursorJ.getString(i19);
                        iE26 = i19;
                        int i20 = iE27;
                        String string24 = cursorJ.getString(i20);
                        iE27 = i20;
                        int i21 = iE28;
                        String string25 = cursorJ.getString(i21);
                        iE28 = i21;
                        int i22 = iE29;
                        String string26 = cursorJ.getString(i22);
                        iE29 = i22;
                        int i23 = iE30;
                        String string27 = cursorJ.getString(i23);
                        iE30 = i23;
                        iE31 = iE31;
                        boolean z4 = cursorJ.getInt(iE31) != 0;
                        int i24 = cursorJ.getInt(iE32);
                        iE32 = iE32;
                        int i25 = iE33;
                        int i26 = cursorJ.getInt(i25);
                        iE33 = i25;
                        int i27 = iE34;
                        int i28 = cursorJ.getInt(i27);
                        iE34 = i27;
                        int i29 = iE35;
                        int i30 = cursorJ.getInt(i29);
                        iE35 = i29;
                        int i31 = iE36;
                        int i32 = cursorJ.getInt(i31);
                        iE36 = i31;
                        int i33 = iE37;
                        String string28 = cursorJ.getString(i33);
                        iE37 = i33;
                        int i34 = iE38;
                        String string29 = cursorJ.getString(i34);
                        iE38 = i34;
                        int i35 = iE39;
                        String string30 = cursorJ.getString(i35);
                        iE39 = i35;
                        int i36 = iE40;
                        String string31 = cursorJ.getString(i36);
                        iE40 = i36;
                        int i37 = iE41;
                        String string32 = cursorJ.getString(i37);
                        iE41 = i37;
                        int i38 = iE42;
                        int i39 = cursorJ.getInt(i38);
                        iE42 = i38;
                        int i40 = iE43;
                        String string33 = cursorJ.getString(i40);
                        iE43 = i40;
                        int i41 = iE44;
                        String string34 = cursorJ.getString(i41);
                        iE44 = i41;
                        int i42 = iE45;
                        String string35 = cursorJ.getString(i42);
                        iE45 = i42;
                        int i43 = iE46;
                        String string36 = cursorJ.getString(i43);
                        iE46 = i43;
                        int i44 = iE47;
                        String string37 = cursorJ.getString(i44);
                        iE47 = i44;
                        int i45 = iE48;
                        String string38 = cursorJ.getString(i45);
                        iE48 = i45;
                        int i46 = iE49;
                        String string39 = cursorJ.getString(i46);
                        iE49 = i46;
                        int i47 = iE50;
                        String string40 = cursorJ.getString(i47);
                        iE50 = i47;
                        iE51 = iE51;
                        boolean z5 = cursorJ.getInt(iE51) != 0;
                        String string41 = cursorJ.getString(iE52);
                        iE52 = iE52;
                        int i48 = iE53;
                        String string42 = cursorJ.getString(i48);
                        iE53 = i48;
                        iE54 = iE54;
                        boolean z6 = cursorJ.getInt(iE54) != 0;
                        String string43 = cursorJ.getString(iE55);
                        iE55 = iE55;
                        int i49 = iE56;
                        String string44 = cursorJ.getString(i49);
                        iE56 = i49;
                        int i50 = iE57;
                        String string45 = cursorJ.getString(i50);
                        iE57 = i50;
                        int i51 = iE58;
                        String string46 = cursorJ.getString(i51);
                        iE58 = i51;
                        int i52 = iE59;
                        String string47 = cursorJ.getString(i52);
                        iE59 = i52;
                        int i53 = iE60;
                        String string48 = cursorJ.getString(i53);
                        iE60 = i53;
                        int i54 = iE61;
                        int i55 = cursorJ.getInt(i54);
                        iE61 = i54;
                        int i56 = iE62;
                        String string49 = cursorJ.getString(i56);
                        iE62 = i56;
                        int i57 = iE63;
                        String string50 = cursorJ.getString(i57);
                        iE63 = i57;
                        int i58 = iE64;
                        String string51 = cursorJ.getString(i58);
                        iE64 = i58;
                        int i59 = iE65;
                        String string52 = cursorJ.getString(i59);
                        iE65 = i59;
                        int i60 = iE66;
                        String string53 = cursorJ.getString(i60);
                        iE66 = i60;
                        int i61 = iE67;
                        String string54 = cursorJ.getString(i61);
                        iE67 = i61;
                        int i62 = iE68;
                        String string55 = cursorJ.getString(i62);
                        iE68 = i62;
                        iE69 = iE69;
                        boolean z7 = cursorJ.getInt(iE69) != 0;
                        String string56 = cursorJ.getString(iE70);
                        iE70 = iE70;
                        int i63 = iE71;
                        String string57 = cursorJ.getString(i63);
                        iE71 = i63;
                        int i64 = iE72;
                        String string58 = cursorJ.getString(i64);
                        iE72 = i64;
                        int i65 = iE73;
                        String string59 = cursorJ.getString(i65);
                        iE73 = i65;
                        int i66 = iE74;
                        int i67 = cursorJ.getInt(i66);
                        iE74 = i66;
                        iE75 = iE75;
                        arrayList.add(new ProfileEntity(string, string2, string3, string4, i4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, z3, i14, string19, string20, string21, string22, string23, string24, string25, string26, string27, z4, i24, i26, i28, i30, i32, string28, string29, string30, string31, string32, i39, string33, string34, string35, string36, string37, string38, string39, string40, z5, string41, string42, z6, string43, string44, string45, string46, string47, string48, i55, string49, string50, string51, string52, string53, string54, string55, z7, string56, string57, string58, string59, i67, cursorJ.isNull(iE75) ? null : cursorJ.getString(iE75), cursorJ.isNull(iE76) ? null : cursorJ.getString(iE76), cursorJ.isNull(iE77) ? null : Long.valueOf(cursorJ.getLong(iE77)), cursorJ.isNull(iE78) ? null : Long.valueOf(cursorJ.getLong(iE78))));
                        iE20 = i12;
                        iE = i6;
                        iE21 = i13;
                        i3 = i5;
                    }
                    return arrayList;
                } finally {
                    cursorJ.close();
                }
            }
        }, null));
    }

    @Override // com.youdidking.nightlineng.data.local.ProfileDao
    public Object upsert(final ProfileEntity profileEntity, d dVar) {
        return Y0.d.y(this.__db, new Callable<n>() { // from class: com.youdidking.nightlineng.data.local.ProfileDao_Impl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public n call() {
                ProfileDao_Impl.this.__db.beginTransaction();
                try {
                    ProfileDao_Impl.this.__insertionAdapterOfProfileEntity.insert(profileEntity);
                    ProfileDao_Impl.this.__db.setTransactionSuccessful();
                    return n.f۶۷۷۲a;
                } finally {
                    ProfileDao_Impl.this.__db.endTransaction();
                }
            }
        }, dVar);
    }
}
