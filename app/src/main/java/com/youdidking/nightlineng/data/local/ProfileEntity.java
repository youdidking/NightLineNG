package com.youdidking.nightlineng.data.local;

import A.k;
import p۰۳۸l.H;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.e;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class ProfileEntity {
    public static final int $stable = 0;
    private final String aetherCommand;
    private final String aetherDns;
    private final boolean aetherEch;
    private final String aetherEchDns;
    private final String aetherEchDomain;
    private final String aetherEndpointInner;
    private final String aetherEndpointOuter;
    private final String aetherExitLoc;
    private final String aetherExitNodeName;
    private final String aetherFingerprint;
    private final boolean aetherFragment;
    private final String aetherFragmentDelay;
    private final String aetherFragmentSize;
    private final String aetherIpVersion;
    private final int aetherListenPort;
    private final String aetherMasqueSni;
    private final String aetherObfuscation;
    private final String aetherProtocol;
    private final String aetherPsiphon;
    private final boolean aetherPsiphonBundledList;
    private final String aetherPsiphonCdnIps;
    private final String aetherPsiphonCdnSets;
    private final String aetherPsiphonCdnSni;
    private final String aetherPsiphonMode;
    private final String aetherPsiphonRegion;
    private final String aetherScanMode;
    private final String aetherTor;
    private final String aetherTorBridgeLines;
    private final String aetherTorBridges;
    private final String aetherTorRelays;
    private final String aetherTransport;
    private final String alanMethod;
    private final int alanStride;
    private final String alpn;
    private final boolean awgEnabled;
    private final String awgH1;
    private final String awgH2;
    private final String awgH3;
    private final String awgH4;
    private final int awgJc;
    private final int awgJmax;
    private final int awgJmin;
    private final int awgS1;
    private final int awgS2;
    private final String cipherSuites;
    private final String curvePreferences;
    private final String echConfigList;
    private final boolean enableSessionResumption;
    private final String fingerprint;
    private final String flow;
    private final String host;
    private final String id;
    private final Long lastDelayMs;
    private final Long lastTcpPingMs;
    private final int mtu;
    private final String name;
    private final String path;
    private final String protocol;
    private final String rawConfigJson;
    private final String realityPublicKey;
    private final String realityShortId;
    private final String secret;
    private final String security;
    private final String serverAddress;
    private final int serverPort;
    private final String sni;
    private final String spiderX;
    private final String ssMethod;
    private final String subscriptionId;
    private final String targetStrategy;
    private final int tcpUserTimeout;
    private final String transport;
    private final String tuicPassword;
    private final String username;
    private final String wgLocalAddress;
    private final String wgPeerPublicKey;
    private final String wgPrivateKey;
    private final String wgReserved;

    public ProfileEntity(String str, String str2, String str3, String str4, int i3, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, boolean z3, int i4, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, boolean z4, int i5, int i6, int i7, int i8, int i9, String str28, String str29, String str30, String str31, String str32, int i10, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, boolean z5, String str41, String str42, boolean z6, String str43, String str44, String str45, String str46, String str47, String str48, int i11, String str49, String str50, String str51, String str52, String str53, String str54, String str55, boolean z7, String str56, String str57, String str58, String str59, int i12, String str60, String str61, Long l3, Long l4) {
        j.f(str, "id");
        j.f(str2, "name");
        j.f(str3, "protocol");
        j.f(str4, "serverAddress");
        j.f(str5, "secret");
        j.f(str6, "transport");
        j.f(str7, "path");
        j.f(str8, "host");
        j.f(str9, "sni");
        j.f(str10, "security");
        j.f(str11, "realityPublicKey");
        j.f(str12, "realityShortId");
        j.f(str13, "spiderX");
        j.f(str14, "flow");
        j.f(str15, "fingerprint");
        j.f(str16, "alpn");
        j.f(str17, "cipherSuites");
        j.f(str18, "curvePreferences");
        j.f(str19, "echConfigList");
        j.f(str20, "targetStrategy");
        j.f(str21, "ssMethod");
        j.f(str22, "tuicPassword");
        j.f(str23, "username");
        j.f(str24, "wgPrivateKey");
        j.f(str25, "wgPeerPublicKey");
        j.f(str26, "wgLocalAddress");
        j.f(str27, "wgReserved");
        j.f(str28, "awgH1");
        j.f(str29, "awgH2");
        j.f(str30, "awgH3");
        j.f(str31, "awgH4");
        j.f(str32, "alanMethod");
        j.f(str33, "aetherProtocol");
        j.f(str34, "aetherTransport");
        j.f(str35, "aetherEndpointOuter");
        j.f(str36, "aetherEndpointInner");
        j.f(str37, "aetherScanMode");
        j.f(str38, "aetherObfuscation");
        j.f(str39, "aetherFingerprint");
        j.f(str40, "aetherMasqueSni");
        j.f(str41, "aetherFragmentSize");
        j.f(str42, "aetherFragmentDelay");
        j.f(str43, "aetherEchDns");
        j.f(str44, "aetherEchDomain");
        j.f(str45, "aetherIpVersion");
        j.f(str46, "aetherDns");
        j.f(str47, "aetherExitLoc");
        j.f(str48, "aetherExitNodeName");
        j.f(str49, "aetherCommand");
        j.f(str50, "aetherPsiphon");
        j.f(str51, "aetherPsiphonMode");
        j.f(str52, "aetherPsiphonCdnSets");
        j.f(str53, "aetherPsiphonCdnIps");
        j.f(str54, "aetherPsiphonCdnSni");
        j.f(str55, "aetherPsiphonRegion");
        j.f(str56, "aetherTor");
        j.f(str57, "aetherTorBridges");
        j.f(str58, "aetherTorBridgeLines");
        j.f(str59, "aetherTorRelays");
        this.id = str;
        this.name = str2;
        this.protocol = str3;
        this.serverAddress = str4;
        this.serverPort = i3;
        this.secret = str5;
        this.transport = str6;
        this.path = str7;
        this.host = str8;
        this.sni = str9;
        this.security = str10;
        this.realityPublicKey = str11;
        this.realityShortId = str12;
        this.spiderX = str13;
        this.flow = str14;
        this.fingerprint = str15;
        this.alpn = str16;
        this.cipherSuites = str17;
        this.curvePreferences = str18;
        this.enableSessionResumption = z3;
        this.tcpUserTimeout = i4;
        this.echConfigList = str19;
        this.targetStrategy = str20;
        this.ssMethod = str21;
        this.tuicPassword = str22;
        this.username = str23;
        this.wgPrivateKey = str24;
        this.wgPeerPublicKey = str25;
        this.wgLocalAddress = str26;
        this.wgReserved = str27;
        this.awgEnabled = z4;
        this.awgJc = i5;
        this.awgJmin = i6;
        this.awgJmax = i7;
        this.awgS1 = i8;
        this.awgS2 = i9;
        this.awgH1 = str28;
        this.awgH2 = str29;
        this.awgH3 = str30;
        this.awgH4 = str31;
        this.alanMethod = str32;
        this.alanStride = i10;
        this.aetherProtocol = str33;
        this.aetherTransport = str34;
        this.aetherEndpointOuter = str35;
        this.aetherEndpointInner = str36;
        this.aetherScanMode = str37;
        this.aetherObfuscation = str38;
        this.aetherFingerprint = str39;
        this.aetherMasqueSni = str40;
        this.aetherFragment = z5;
        this.aetherFragmentSize = str41;
        this.aetherFragmentDelay = str42;
        this.aetherEch = z6;
        this.aetherEchDns = str43;
        this.aetherEchDomain = str44;
        this.aetherIpVersion = str45;
        this.aetherDns = str46;
        this.aetherExitLoc = str47;
        this.aetherExitNodeName = str48;
        this.aetherListenPort = i11;
        this.aetherCommand = str49;
        this.aetherPsiphon = str50;
        this.aetherPsiphonMode = str51;
        this.aetherPsiphonCdnSets = str52;
        this.aetherPsiphonCdnIps = str53;
        this.aetherPsiphonCdnSni = str54;
        this.aetherPsiphonRegion = str55;
        this.aetherPsiphonBundledList = z7;
        this.aetherTor = str56;
        this.aetherTorBridges = str57;
        this.aetherTorBridgeLines = str58;
        this.aetherTorRelays = str59;
        this.mtu = i12;
        this.subscriptionId = str60;
        this.rawConfigJson = str61;
        this.lastTcpPingMs = l3;
        this.lastDelayMs = l4;
    }

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.sni;
    }

    public final String component11() {
        return this.security;
    }

    public final String component12() {
        return this.realityPublicKey;
    }

    public final String component13() {
        return this.realityShortId;
    }

    public final String component14() {
        return this.spiderX;
    }

    public final String component15() {
        return this.flow;
    }

    public final String component16() {
        return this.fingerprint;
    }

    public final String component17() {
        return this.alpn;
    }

    public final String component18() {
        return this.cipherSuites;
    }

    public final String component19() {
        return this.curvePreferences;
    }

    public final String component2() {
        return this.name;
    }

    public final boolean component20() {
        return this.enableSessionResumption;
    }

    public final int component21() {
        return this.tcpUserTimeout;
    }

    public final String component22() {
        return this.echConfigList;
    }

    public final String component23() {
        return this.targetStrategy;
    }

    public final String component24() {
        return this.ssMethod;
    }

    public final String component25() {
        return this.tuicPassword;
    }

    public final String component26() {
        return this.username;
    }

    public final String component27() {
        return this.wgPrivateKey;
    }

    public final String component28() {
        return this.wgPeerPublicKey;
    }

    public final String component29() {
        return this.wgLocalAddress;
    }

    public final String component3() {
        return this.protocol;
    }

    public final String component30() {
        return this.wgReserved;
    }

    public final boolean component31() {
        return this.awgEnabled;
    }

    public final int component32() {
        return this.awgJc;
    }

    public final int component33() {
        return this.awgJmin;
    }

    public final int component34() {
        return this.awgJmax;
    }

    public final int component35() {
        return this.awgS1;
    }

    public final int component36() {
        return this.awgS2;
    }

    public final String component37() {
        return this.awgH1;
    }

    public final String component38() {
        return this.awgH2;
    }

    public final String component39() {
        return this.awgH3;
    }

    public final String component4() {
        return this.serverAddress;
    }

    public final String component40() {
        return this.awgH4;
    }

    public final String component41() {
        return this.alanMethod;
    }

    public final int component42() {
        return this.alanStride;
    }

    public final String component43() {
        return this.aetherProtocol;
    }

    public final String component44() {
        return this.aetherTransport;
    }

    public final String component45() {
        return this.aetherEndpointOuter;
    }

    public final String component46() {
        return this.aetherEndpointInner;
    }

    public final String component47() {
        return this.aetherScanMode;
    }

    public final String component48() {
        return this.aetherObfuscation;
    }

    public final String component49() {
        return this.aetherFingerprint;
    }

    public final int component5() {
        return this.serverPort;
    }

    public final String component50() {
        return this.aetherMasqueSni;
    }

    public final boolean component51() {
        return this.aetherFragment;
    }

    public final String component52() {
        return this.aetherFragmentSize;
    }

    public final String component53() {
        return this.aetherFragmentDelay;
    }

    public final boolean component54() {
        return this.aetherEch;
    }

    public final String component55() {
        return this.aetherEchDns;
    }

    public final String component56() {
        return this.aetherEchDomain;
    }

    public final String component57() {
        return this.aetherIpVersion;
    }

    public final String component58() {
        return this.aetherDns;
    }

    public final String component59() {
        return this.aetherExitLoc;
    }

    public final String component6() {
        return this.secret;
    }

    public final String component60() {
        return this.aetherExitNodeName;
    }

    public final int component61() {
        return this.aetherListenPort;
    }

    public final String component62() {
        return this.aetherCommand;
    }

    public final String component63() {
        return this.aetherPsiphon;
    }

    public final String component64() {
        return this.aetherPsiphonMode;
    }

    public final String component65() {
        return this.aetherPsiphonCdnSets;
    }

    public final String component66() {
        return this.aetherPsiphonCdnIps;
    }

    public final String component67() {
        return this.aetherPsiphonCdnSni;
    }

    public final String component68() {
        return this.aetherPsiphonRegion;
    }

    public final boolean component69() {
        return this.aetherPsiphonBundledList;
    }

    public final String component7() {
        return this.transport;
    }

    public final String component70() {
        return this.aetherTor;
    }

    public final String component71() {
        return this.aetherTorBridges;
    }

    public final String component72() {
        return this.aetherTorBridgeLines;
    }

    public final String component73() {
        return this.aetherTorRelays;
    }

    public final int component74() {
        return this.mtu;
    }

    public final String component75() {
        return this.subscriptionId;
    }

    public final String component76() {
        return this.rawConfigJson;
    }

    public final Long component77() {
        return this.lastTcpPingMs;
    }

    public final Long component78() {
        return this.lastDelayMs;
    }

    public final String component8() {
        return this.path;
    }

    public final String component9() {
        return this.host;
    }

    public final ProfileEntity copy(String str, String str2, String str3, String str4, int i3, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, boolean z3, int i4, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, boolean z4, int i5, int i6, int i7, int i8, int i9, String str28, String str29, String str30, String str31, String str32, int i10, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, boolean z5, String str41, String str42, boolean z6, String str43, String str44, String str45, String str46, String str47, String str48, int i11, String str49, String str50, String str51, String str52, String str53, String str54, String str55, boolean z7, String str56, String str57, String str58, String str59, int i12, String str60, String str61, Long l3, Long l4) {
        j.f(str, "id");
        j.f(str2, "name");
        j.f(str3, "protocol");
        j.f(str4, "serverAddress");
        j.f(str5, "secret");
        j.f(str6, "transport");
        j.f(str7, "path");
        j.f(str8, "host");
        j.f(str9, "sni");
        j.f(str10, "security");
        j.f(str11, "realityPublicKey");
        j.f(str12, "realityShortId");
        j.f(str13, "spiderX");
        j.f(str14, "flow");
        j.f(str15, "fingerprint");
        j.f(str16, "alpn");
        j.f(str17, "cipherSuites");
        j.f(str18, "curvePreferences");
        j.f(str19, "echConfigList");
        j.f(str20, "targetStrategy");
        j.f(str21, "ssMethod");
        j.f(str22, "tuicPassword");
        j.f(str23, "username");
        j.f(str24, "wgPrivateKey");
        j.f(str25, "wgPeerPublicKey");
        j.f(str26, "wgLocalAddress");
        j.f(str27, "wgReserved");
        j.f(str28, "awgH1");
        j.f(str29, "awgH2");
        j.f(str30, "awgH3");
        j.f(str31, "awgH4");
        j.f(str32, "alanMethod");
        j.f(str33, "aetherProtocol");
        j.f(str34, "aetherTransport");
        j.f(str35, "aetherEndpointOuter");
        j.f(str36, "aetherEndpointInner");
        j.f(str37, "aetherScanMode");
        j.f(str38, "aetherObfuscation");
        j.f(str39, "aetherFingerprint");
        j.f(str40, "aetherMasqueSni");
        j.f(str41, "aetherFragmentSize");
        j.f(str42, "aetherFragmentDelay");
        j.f(str43, "aetherEchDns");
        j.f(str44, "aetherEchDomain");
        j.f(str45, "aetherIpVersion");
        j.f(str46, "aetherDns");
        j.f(str47, "aetherExitLoc");
        j.f(str48, "aetherExitNodeName");
        j.f(str49, "aetherCommand");
        j.f(str50, "aetherPsiphon");
        j.f(str51, "aetherPsiphonMode");
        j.f(str52, "aetherPsiphonCdnSets");
        j.f(str53, "aetherPsiphonCdnIps");
        j.f(str54, "aetherPsiphonCdnSni");
        j.f(str55, "aetherPsiphonRegion");
        j.f(str56, "aetherTor");
        j.f(str57, "aetherTorBridges");
        j.f(str58, "aetherTorBridgeLines");
        j.f(str59, "aetherTorRelays");
        return new ProfileEntity(str, str2, str3, str4, i3, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, z3, i4, str19, str20, str21, str22, str23, str24, str25, str26, str27, z4, i5, i6, i7, i8, i9, str28, str29, str30, str31, str32, i10, str33, str34, str35, str36, str37, str38, str39, str40, z5, str41, str42, z6, str43, str44, str45, str46, str47, str48, i11, str49, str50, str51, str52, str53, str54, str55, z7, str56, str57, str58, str59, i12, str60, str61, l3, l4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileEntity)) {
            return false;
        }
        ProfileEntity profileEntity = (ProfileEntity) obj;
        return j.a(this.id, profileEntity.id) && j.a(this.name, profileEntity.name) && j.a(this.protocol, profileEntity.protocol) && j.a(this.serverAddress, profileEntity.serverAddress) && this.serverPort == profileEntity.serverPort && j.a(this.secret, profileEntity.secret) && j.a(this.transport, profileEntity.transport) && j.a(this.path, profileEntity.path) && j.a(this.host, profileEntity.host) && j.a(this.sni, profileEntity.sni) && j.a(this.security, profileEntity.security) && j.a(this.realityPublicKey, profileEntity.realityPublicKey) && j.a(this.realityShortId, profileEntity.realityShortId) && j.a(this.spiderX, profileEntity.spiderX) && j.a(this.flow, profileEntity.flow) && j.a(this.fingerprint, profileEntity.fingerprint) && j.a(this.alpn, profileEntity.alpn) && j.a(this.cipherSuites, profileEntity.cipherSuites) && j.a(this.curvePreferences, profileEntity.curvePreferences) && this.enableSessionResumption == profileEntity.enableSessionResumption && this.tcpUserTimeout == profileEntity.tcpUserTimeout && j.a(this.echConfigList, profileEntity.echConfigList) && j.a(this.targetStrategy, profileEntity.targetStrategy) && j.a(this.ssMethod, profileEntity.ssMethod) && j.a(this.tuicPassword, profileEntity.tuicPassword) && j.a(this.username, profileEntity.username) && j.a(this.wgPrivateKey, profileEntity.wgPrivateKey) && j.a(this.wgPeerPublicKey, profileEntity.wgPeerPublicKey) && j.a(this.wgLocalAddress, profileEntity.wgLocalAddress) && j.a(this.wgReserved, profileEntity.wgReserved) && this.awgEnabled == profileEntity.awgEnabled && this.awgJc == profileEntity.awgJc && this.awgJmin == profileEntity.awgJmin && this.awgJmax == profileEntity.awgJmax && this.awgS1 == profileEntity.awgS1 && this.awgS2 == profileEntity.awgS2 && j.a(this.awgH1, profileEntity.awgH1) && j.a(this.awgH2, profileEntity.awgH2) && j.a(this.awgH3, profileEntity.awgH3) && j.a(this.awgH4, profileEntity.awgH4) && j.a(this.alanMethod, profileEntity.alanMethod) && this.alanStride == profileEntity.alanStride && j.a(this.aetherProtocol, profileEntity.aetherProtocol) && j.a(this.aetherTransport, profileEntity.aetherTransport) && j.a(this.aetherEndpointOuter, profileEntity.aetherEndpointOuter) && j.a(this.aetherEndpointInner, profileEntity.aetherEndpointInner) && j.a(this.aetherScanMode, profileEntity.aetherScanMode) && j.a(this.aetherObfuscation, profileEntity.aetherObfuscation) && j.a(this.aetherFingerprint, profileEntity.aetherFingerprint) && j.a(this.aetherMasqueSni, profileEntity.aetherMasqueSni) && this.aetherFragment == profileEntity.aetherFragment && j.a(this.aetherFragmentSize, profileEntity.aetherFragmentSize) && j.a(this.aetherFragmentDelay, profileEntity.aetherFragmentDelay) && this.aetherEch == profileEntity.aetherEch && j.a(this.aetherEchDns, profileEntity.aetherEchDns) && j.a(this.aetherEchDomain, profileEntity.aetherEchDomain) && j.a(this.aetherIpVersion, profileEntity.aetherIpVersion) && j.a(this.aetherDns, profileEntity.aetherDns) && j.a(this.aetherExitLoc, profileEntity.aetherExitLoc) && j.a(this.aetherExitNodeName, profileEntity.aetherExitNodeName) && this.aetherListenPort == profileEntity.aetherListenPort && j.a(this.aetherCommand, profileEntity.aetherCommand) && j.a(this.aetherPsiphon, profileEntity.aetherPsiphon) && j.a(this.aetherPsiphonMode, profileEntity.aetherPsiphonMode) && j.a(this.aetherPsiphonCdnSets, profileEntity.aetherPsiphonCdnSets) && j.a(this.aetherPsiphonCdnIps, profileEntity.aetherPsiphonCdnIps) && j.a(this.aetherPsiphonCdnSni, profileEntity.aetherPsiphonCdnSni) && j.a(this.aetherPsiphonRegion, profileEntity.aetherPsiphonRegion) && this.aetherPsiphonBundledList == profileEntity.aetherPsiphonBundledList && j.a(this.aetherTor, profileEntity.aetherTor) && j.a(this.aetherTorBridges, profileEntity.aetherTorBridges) && j.a(this.aetherTorBridgeLines, profileEntity.aetherTorBridgeLines) && j.a(this.aetherTorRelays, profileEntity.aetherTorRelays) && this.mtu == profileEntity.mtu && j.a(this.subscriptionId, profileEntity.subscriptionId) && j.a(this.rawConfigJson, profileEntity.rawConfigJson) && j.a(this.lastTcpPingMs, profileEntity.lastTcpPingMs) && j.a(this.lastDelayMs, profileEntity.lastDelayMs);
    }

    public final String getAetherCommand() {
        return this.aetherCommand;
    }

    public final String getAetherDns() {
        return this.aetherDns;
    }

    public final boolean getAetherEch() {
        return this.aetherEch;
    }

    public final String getAetherEchDns() {
        return this.aetherEchDns;
    }

    public final String getAetherEchDomain() {
        return this.aetherEchDomain;
    }

    public final String getAetherEndpointInner() {
        return this.aetherEndpointInner;
    }

    public final String getAetherEndpointOuter() {
        return this.aetherEndpointOuter;
    }

    public final String getAetherExitLoc() {
        return this.aetherExitLoc;
    }

    public final String getAetherExitNodeName() {
        return this.aetherExitNodeName;
    }

    public final String getAetherFingerprint() {
        return this.aetherFingerprint;
    }

    public final boolean getAetherFragment() {
        return this.aetherFragment;
    }

    public final String getAetherFragmentDelay() {
        return this.aetherFragmentDelay;
    }

    public final String getAetherFragmentSize() {
        return this.aetherFragmentSize;
    }

    public final String getAetherIpVersion() {
        return this.aetherIpVersion;
    }

    public final int getAetherListenPort() {
        return this.aetherListenPort;
    }

    public final String getAetherMasqueSni() {
        return this.aetherMasqueSni;
    }

    public final String getAetherObfuscation() {
        return this.aetherObfuscation;
    }

    public final String getAetherProtocol() {
        return this.aetherProtocol;
    }

    public final String getAetherPsiphon() {
        return this.aetherPsiphon;
    }

    public final boolean getAetherPsiphonBundledList() {
        return this.aetherPsiphonBundledList;
    }

    public final String getAetherPsiphonCdnIps() {
        return this.aetherPsiphonCdnIps;
    }

    public final String getAetherPsiphonCdnSets() {
        return this.aetherPsiphonCdnSets;
    }

    public final String getAetherPsiphonCdnSni() {
        return this.aetherPsiphonCdnSni;
    }

    public final String getAetherPsiphonMode() {
        return this.aetherPsiphonMode;
    }

    public final String getAetherPsiphonRegion() {
        return this.aetherPsiphonRegion;
    }

    public final String getAetherScanMode() {
        return this.aetherScanMode;
    }

    public final String getAetherTor() {
        return this.aetherTor;
    }

    public final String getAetherTorBridgeLines() {
        return this.aetherTorBridgeLines;
    }

    public final String getAetherTorBridges() {
        return this.aetherTorBridges;
    }

    public final String getAetherTorRelays() {
        return this.aetherTorRelays;
    }

    public final String getAetherTransport() {
        return this.aetherTransport;
    }

    public final String getAlanMethod() {
        return this.alanMethod;
    }

    public final int getAlanStride() {
        return this.alanStride;
    }

    public final String getAlpn() {
        return this.alpn;
    }

    public final boolean getAwgEnabled() {
        return this.awgEnabled;
    }

    public final String getAwgH1() {
        return this.awgH1;
    }

    public final String getAwgH2() {
        return this.awgH2;
    }

    public final String getAwgH3() {
        return this.awgH3;
    }

    public final String getAwgH4() {
        return this.awgH4;
    }

    public final int getAwgJc() {
        return this.awgJc;
    }

    public final int getAwgJmax() {
        return this.awgJmax;
    }

    public final int getAwgJmin() {
        return this.awgJmin;
    }

    public final int getAwgS1() {
        return this.awgS1;
    }

    public final int getAwgS2() {
        return this.awgS2;
    }

    public final String getCipherSuites() {
        return this.cipherSuites;
    }

    public final String getCurvePreferences() {
        return this.curvePreferences;
    }

    public final String getEchConfigList() {
        return this.echConfigList;
    }

    public final boolean getEnableSessionResumption() {
        return this.enableSessionResumption;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final String getFlow() {
        return this.flow;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getId() {
        return this.id;
    }

    public final Long getLastDelayMs() {
        return this.lastDelayMs;
    }

    public final Long getLastTcpPingMs() {
        return this.lastTcpPingMs;
    }

    public final int getMtu() {
        return this.mtu;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final String getRawConfigJson() {
        return this.rawConfigJson;
    }

    public final String getRealityPublicKey() {
        return this.realityPublicKey;
    }

    public final String getRealityShortId() {
        return this.realityShortId;
    }

    public final String getSecret() {
        return this.secret;
    }

    public final String getSecurity() {
        return this.security;
    }

    public final String getServerAddress() {
        return this.serverAddress;
    }

    public final int getServerPort() {
        return this.serverPort;
    }

    public final String getSni() {
        return this.sni;
    }

    public final String getSpiderX() {
        return this.spiderX;
    }

    public final String getSsMethod() {
        return this.ssMethod;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public final String getTargetStrategy() {
        return this.targetStrategy;
    }

    public final int getTcpUserTimeout() {
        return this.tcpUserTimeout;
    }

    public final String getTransport() {
        return this.transport;
    }

    public final String getTuicPassword() {
        return this.tuicPassword;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getWgLocalAddress() {
        return this.wgLocalAddress;
    }

    public final String getWgPeerPublicKey() {
        return this.wgPeerPublicKey;
    }

    public final String getWgPrivateKey() {
        return this.wgPrivateKey;
    }

    public final String getWgReserved() {
        return this.wgReserved;
    }

    public int hashCode() {
        int iA = AbstractC۰۶۲۱j.a(this.mtu, k.b(k.b(k.b(k.b(H.c(k.b(k.b(k.b(k.b(k.b(k.b(k.b(AbstractC۰۶۲۱j.a(this.aetherListenPort, k.b(k.b(k.b(k.b(k.b(k.b(H.c(k.b(k.b(H.c(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(AbstractC۰۶۲۱j.a(this.alanStride, k.b(k.b(k.b(k.b(k.b(AbstractC۰۶۲۱j.a(this.awgS2, AbstractC۰۶۲۱j.a(this.awgS1, AbstractC۰۶۲۱j.a(this.awgJmax, AbstractC۰۶۲۱j.a(this.awgJmin, AbstractC۰۶۲۱j.a(this.awgJc, H.c(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(AbstractC۰۶۲۱j.a(this.tcpUserTimeout, H.c(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(k.b(AbstractC۰۶۲۱j.a(this.serverPort, k.b(k.b(k.b(this.id.hashCode() * 31, 31, this.name), 31, this.protocol), 31, this.serverAddress), 31), 31, this.secret), 31, this.transport), 31, this.path), 31, this.host), 31, this.sni), 31, this.security), 31, this.realityPublicKey), 31, this.realityShortId), 31, this.spiderX), 31, this.flow), 31, this.fingerprint), 31, this.alpn), 31, this.cipherSuites), 31, this.curvePreferences), 31, this.enableSessionResumption), 31), 31, this.echConfigList), 31, this.targetStrategy), 31, this.ssMethod), 31, this.tuicPassword), 31, this.username), 31, this.wgPrivateKey), 31, this.wgPeerPublicKey), 31, this.wgLocalAddress), 31, this.wgReserved), 31, this.awgEnabled), 31), 31), 31), 31), 31), 31, this.awgH1), 31, this.awgH2), 31, this.awgH3), 31, this.awgH4), 31, this.alanMethod), 31), 31, this.aetherProtocol), 31, this.aetherTransport), 31, this.aetherEndpointOuter), 31, this.aetherEndpointInner), 31, this.aetherScanMode), 31, this.aetherObfuscation), 31, this.aetherFingerprint), 31, this.aetherMasqueSni), 31, this.aetherFragment), 31, this.aetherFragmentSize), 31, this.aetherFragmentDelay), 31, this.aetherEch), 31, this.aetherEchDns), 31, this.aetherEchDomain), 31, this.aetherIpVersion), 31, this.aetherDns), 31, this.aetherExitLoc), 31, this.aetherExitNodeName), 31), 31, this.aetherCommand), 31, this.aetherPsiphon), 31, this.aetherPsiphonMode), 31, this.aetherPsiphonCdnSets), 31, this.aetherPsiphonCdnIps), 31, this.aetherPsiphonCdnSni), 31, this.aetherPsiphonRegion), 31, this.aetherPsiphonBundledList), 31, this.aetherTor), 31, this.aetherTorBridges), 31, this.aetherTorBridgeLines), 31, this.aetherTorRelays), 31);
        String str = this.subscriptionId;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rawConfigJson;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l3 = this.lastTcpPingMs;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.lastDelayMs;
        return iHashCode3 + (l4 != null ? l4.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.protocol;
        String str4 = this.serverAddress;
        int i3 = this.serverPort;
        String str5 = this.secret;
        String str6 = this.transport;
        String str7 = this.path;
        String str8 = this.host;
        String str9 = this.sni;
        String str10 = this.security;
        String str11 = this.realityPublicKey;
        String str12 = this.realityShortId;
        String str13 = this.spiderX;
        String str14 = this.flow;
        String str15 = this.fingerprint;
        String str16 = this.alpn;
        String str17 = this.cipherSuites;
        String str18 = this.curvePreferences;
        boolean z3 = this.enableSessionResumption;
        int i4 = this.tcpUserTimeout;
        String str19 = this.echConfigList;
        String str20 = this.targetStrategy;
        String str21 = this.ssMethod;
        String str22 = this.tuicPassword;
        String str23 = this.username;
        String str24 = this.wgPrivateKey;
        String str25 = this.wgPeerPublicKey;
        String str26 = this.wgLocalAddress;
        String str27 = this.wgReserved;
        boolean z4 = this.awgEnabled;
        int i5 = this.awgJc;
        int i6 = this.awgJmin;
        int i7 = this.awgJmax;
        int i8 = this.awgS1;
        int i9 = this.awgS2;
        String str28 = this.awgH1;
        String str29 = this.awgH2;
        String str30 = this.awgH3;
        String str31 = this.awgH4;
        String str32 = this.alanMethod;
        int i10 = this.alanStride;
        String str33 = this.aetherProtocol;
        String str34 = this.aetherTransport;
        String str35 = this.aetherEndpointOuter;
        String str36 = this.aetherEndpointInner;
        String str37 = this.aetherScanMode;
        String str38 = this.aetherObfuscation;
        String str39 = this.aetherFingerprint;
        String str40 = this.aetherMasqueSni;
        boolean z5 = this.aetherFragment;
        String str41 = this.aetherFragmentSize;
        String str42 = this.aetherFragmentDelay;
        boolean z6 = this.aetherEch;
        String str43 = this.aetherEchDns;
        String str44 = this.aetherEchDomain;
        String str45 = this.aetherIpVersion;
        String str46 = this.aetherDns;
        String str47 = this.aetherExitLoc;
        String str48 = this.aetherExitNodeName;
        int i11 = this.aetherListenPort;
        String str49 = this.aetherCommand;
        String str50 = this.aetherPsiphon;
        String str51 = this.aetherPsiphonMode;
        String str52 = this.aetherPsiphonCdnSets;
        String str53 = this.aetherPsiphonCdnIps;
        String str54 = this.aetherPsiphonCdnSni;
        String str55 = this.aetherPsiphonRegion;
        boolean z7 = this.aetherPsiphonBundledList;
        String str56 = this.aetherTor;
        String str57 = this.aetherTorBridges;
        String str58 = this.aetherTorBridgeLines;
        String str59 = this.aetherTorRelays;
        int i12 = this.mtu;
        String str60 = this.subscriptionId;
        String str61 = this.rawConfigJson;
        Long l3 = this.lastTcpPingMs;
        Long l4 = this.lastDelayMs;
        StringBuilder sb = new StringBuilder("ProfileEntity(id=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", protocol=");
        k.s(sb, str3, ", serverAddress=", str4, ", serverPort=");
        k.r(sb, i3, ", secret=", str5, ", transport=");
        k.s(sb, str6, ", path=", str7, ", host=");
        k.s(sb, str8, ", sni=", str9, ", security=");
        k.s(sb, str10, ", realityPublicKey=", str11, ", realityShortId=");
        k.s(sb, str12, ", spiderX=", str13, ", flow=");
        k.s(sb, str14, ", fingerprint=", str15, ", alpn=");
        k.s(sb, str16, ", cipherSuites=", str17, ", curvePreferences=");
        sb.append(str18);
        sb.append(", enableSessionResumption=");
        sb.append(z3);
        sb.append(", tcpUserTimeout=");
        k.r(sb, i4, ", echConfigList=", str19, ", targetStrategy=");
        k.s(sb, str20, ", ssMethod=", str21, ", tuicPassword=");
        k.s(sb, str22, ", username=", str23, ", wgPrivateKey=");
        k.s(sb, str24, ", wgPeerPublicKey=", str25, ", wgLocalAddress=");
        k.s(sb, str26, ", wgReserved=", str27, ", awgEnabled=");
        sb.append(z4);
        sb.append(", awgJc=");
        sb.append(i5);
        sb.append(", awgJmin=");
        sb.append(i6);
        sb.append(", awgJmax=");
        sb.append(i7);
        sb.append(", awgS1=");
        sb.append(i8);
        sb.append(", awgS2=");
        sb.append(i9);
        sb.append(", awgH1=");
        k.s(sb, str28, ", awgH2=", str29, ", awgH3=");
        k.s(sb, str30, ", awgH4=", str31, ", alanMethod=");
        sb.append(str32);
        sb.append(", alanStride=");
        sb.append(i10);
        sb.append(", aetherProtocol=");
        k.s(sb, str33, ", aetherTransport=", str34, ", aetherEndpointOuter=");
        k.s(sb, str35, ", aetherEndpointInner=", str36, ", aetherScanMode=");
        k.s(sb, str37, ", aetherObfuscation=", str38, ", aetherFingerprint=");
        k.s(sb, str39, ", aetherMasqueSni=", str40, ", aetherFragment=");
        sb.append(z5);
        sb.append(", aetherFragmentSize=");
        sb.append(str41);
        sb.append(", aetherFragmentDelay=");
        sb.append(str42);
        sb.append(", aetherEch=");
        sb.append(z6);
        sb.append(", aetherEchDns=");
        k.s(sb, str43, ", aetherEchDomain=", str44, ", aetherIpVersion=");
        k.s(sb, str45, ", aetherDns=", str46, ", aetherExitLoc=");
        k.s(sb, str47, ", aetherExitNodeName=", str48, ", aetherListenPort=");
        k.r(sb, i11, ", aetherCommand=", str49, ", aetherPsiphon=");
        k.s(sb, str50, ", aetherPsiphonMode=", str51, ", aetherPsiphonCdnSets=");
        k.s(sb, str52, ", aetherPsiphonCdnIps=", str53, ", aetherPsiphonCdnSni=");
        k.s(sb, str54, ", aetherPsiphonRegion=", str55, ", aetherPsiphonBundledList=");
        sb.append(z7);
        sb.append(", aetherTor=");
        sb.append(str56);
        sb.append(", aetherTorBridges=");
        k.s(sb, str57, ", aetherTorBridgeLines=", str58, ", aetherTorRelays=");
        sb.append(str59);
        sb.append(", mtu=");
        sb.append(i12);
        sb.append(", subscriptionId=");
        k.s(sb, str60, ", rawConfigJson=", str61, ", lastTcpPingMs=");
        sb.append(l3);
        sb.append(", lastDelayMs=");
        sb.append(l4);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ ProfileEntity(String str, String str2, String str3, String str4, int i3, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, boolean z3, int i4, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, boolean z4, int i5, int i6, int i7, int i8, int i9, String str28, String str29, String str30, String str31, String str32, int i10, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, boolean z5, String str41, String str42, boolean z6, String str43, String str44, String str45, String str46, String str47, String str48, int i11, String str49, String str50, String str51, String str52, String str53, String str54, String str55, boolean z7, String str56, String str57, String str58, String str59, int i12, String str60, String str61, Long l3, Long l4, int i13, int i14, int i15, e eVar) {
        this(str, str2, str3, str4, i3, (i13 & 32) != 0 ? "" : str5, (i13 & 64) != 0 ? "ws" : str6, (i13 & 128) != 0 ? "/" : str7, (i13 & 256) != 0 ? "" : str8, (i13 & 512) != 0 ? "" : str9, (i13 & 1024) != 0 ? "tls" : str10, (i13 & 2048) != 0 ? "" : str11, (i13 & 4096) != 0 ? "" : str12, (i13 & 8192) != 0 ? "" : str13, (i13 & 16384) != 0 ? "" : str14, (i13 & 32768) != 0 ? "" : str15, (i13 & 65536) != 0 ? "" : str16, (i13 & 131072) != 0 ? "" : str17, (i13 & 262144) != 0 ? "" : str18, (i13 & 524288) != 0 ? false : z3, (i13 & 1048576) != 0 ? 0 : i4, (i13 & 2097152) != 0 ? "" : str19, (i13 & 4194304) != 0 ? "" : str20, (i13 & 8388608) != 0 ? "" : str21, (i13 & 16777216) != 0 ? "" : str22, (i13 & 33554432) != 0 ? "" : str23, (i13 & 67108864) != 0 ? "" : str24, (i13 & 134217728) != 0 ? "" : str25, (i13 & 268435456) != 0 ? "" : str26, (i13 & 536870912) != 0 ? "" : str27, (i13 & 1073741824) != 0 ? false : z4, (i13 & Integer.MIN_VALUE) != 0 ? 4 : i5, (i14 & 1) != 0 ? 40 : i6, (i14 & 2) != 0 ? 70 : i7, (i14 & 4) != 0 ? 0 : i8, (i14 & 8) != 0 ? 0 : i9, (i14 & 16) != 0 ? "1" : str28, (i14 & 32) != 0 ? "2" : str29, (i14 & 64) != 0 ? "3" : str30, (i14 & 128) != 0 ? "4" : str31, (i14 & 256) != 0 ? "" : str32, (i14 & 512) != 0 ? 0 : i10, (i14 & 1024) != 0 ? "wg" : str33, (i14 & 2048) != 0 ? "h3" : str34, (i14 & 4096) != 0 ? "" : str35, (i14 & 8192) != 0 ? "" : str36, (i14 & 16384) != 0 ? "balanced" : str37, (32768 & i14) != 0 ? "auto" : str38, (i14 & 65536) != 0 ? "chrome" : str39, (i14 & 131072) != 0 ? "" : str40, (i14 & 262144) != 0 ? false : z5, (i14 & 524288) != 0 ? "" : str41, (i14 & 1048576) != 0 ? "" : str42, (i14 & 2097152) != 0 ? false : z6, (4194304 & i14) != 0 ? "" : str43, (8388608 & i14) != 0 ? "" : str44, (16777216 & i14) != 0 ? "v4" : str45, (33554432 & i14) != 0 ? "" : str46, (67108864 & i14) != 0 ? "" : str47, (134217728 & i14) != 0 ? "" : str48, (268435456 & i14) != 0 ? 0 : i11, (536870912 & i14) != 0 ? "" : str49, (1073741824 & i14) != 0 ? "off" : str50, (i14 & Integer.MIN_VALUE) != 0 ? "auto" : str51, (i15 & 1) != 0 ? "" : str52, (i15 & 2) != 0 ? "" : str53, (i15 & 4) != 0 ? "" : str54, (i15 & 8) != 0 ? "" : str55, (i15 & 16) != 0 ? true : z7, (i15 & 32) != 0 ? "off" : str56, (i15 & 64) != 0 ? "auto" : str57, (i15 & 128) != 0 ? "" : str58, (i15 & 256) != 0 ? "auto" : str59, (i15 & 512) != 0 ? 0 : i12, str60, str61, (i15 & 4096) != 0 ? null : l3, (i15 & 8192) != 0 ? null : l4);
    }
}
