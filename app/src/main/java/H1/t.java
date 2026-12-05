package H1;

import I1.C۰۲۶۵e0;
import I1.C۰۲۹۰m1;
import I1.EnumC۰۲۶۸f0;
import I1.T;
import I1.U;
import I1.Y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f۳۲۸۵a = new t();

    public static C۰۲۹۰m1 c(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("id");
        if (p۰۷۱u2.g.H(strOptString)) {
            strOptString = UUID.randomUUID().toString();
        }
        String str = strOptString;
        String strH = A.k.h(str, "ifBlank(...)", jSONObject, "name", "optString(...)");
        String strOptString2 = jSONObject.optString("protocol");
        String strH2 = A.k.h(strOptString2, "optString(...)", jSONObject, "address", "optString(...)");
        int iOptInt = jSONObject.optInt("port");
        String strOptString3 = jSONObject.optString("secret");
        p۰۴۵m2.j.e(strOptString3, "optString(...)");
        String strOptString4 = jSONObject.optString("transport", "ws");
        p۰۴۵m2.j.e(strOptString4, "optString(...)");
        String strOptString5 = jSONObject.optString("path", "/");
        String strH3 = A.k.h(strOptString5, "optString(...)", jSONObject, "host", "optString(...)");
        String strOptString6 = jSONObject.optString("sni");
        p۰۴۵m2.j.e(strOptString6, "optString(...)");
        String strOptString7 = jSONObject.optString("security", "tls");
        String strH4 = A.k.h(strOptString7, "optString(...)", jSONObject, "realityPublicKey", "optString(...)");
        String strOptString8 = jSONObject.optString("realityShortId");
        String strH5 = A.k.h(strOptString8, "optString(...)", jSONObject, "spiderX", "optString(...)");
        String strOptString9 = jSONObject.optString("flow");
        String strH6 = A.k.h(strOptString9, "optString(...)", jSONObject, "fingerprint", "optString(...)");
        String strOptString10 = jSONObject.optString("alpn");
        String strH7 = A.k.h(strOptString10, "optString(...)", jSONObject, "cipherSuites", "optString(...)");
        String strOptString11 = jSONObject.optString("curvePreferences");
        p۰۴۵m2.j.e(strOptString11, "optString(...)");
        boolean zOptBoolean = jSONObject.optBoolean("enableSessionResumption", false);
        int iOptInt2 = jSONObject.optInt("tcpUserTimeout");
        String strOptString12 = jSONObject.optString("echConfigList");
        String strH8 = A.k.h(strOptString12, "optString(...)", jSONObject, "targetStrategy", "optString(...)");
        String strOptString13 = jSONObject.optString("ssMethod");
        String strH9 = A.k.h(strOptString13, "optString(...)", jSONObject, "tuicPassword", "optString(...)");
        String strOptString14 = jSONObject.optString("username");
        p۰۴۵m2.j.e(strOptString14, "optString(...)");
        String strOptString15 = jSONObject.optString("rawConfigJson");
        p۰۴۵m2.j.c(strOptString15);
        String str2 = strOptString15.length() > 0 ? strOptString15 : null;
        String strOptString16 = jSONObject.optString("wgPrivateKey");
        String strH10 = A.k.h(strOptString16, "optString(...)", jSONObject, "wgPeerPublicKey", "optString(...)");
        String strOptString17 = jSONObject.optString("wgLocalAddress");
        String strH11 = A.k.h(strOptString17, "optString(...)", jSONObject, "wgReserved", "optString(...)");
        boolean zOptBoolean2 = jSONObject.optBoolean("awgEnabled", false);
        int iOptInt3 = jSONObject.has("awgJc") ? jSONObject.optInt("awgJc") : 4;
        int iOptInt4 = jSONObject.has("awgJmin") ? jSONObject.optInt("awgJmin") : 40;
        int iOptInt5 = jSONObject.has("awgJmax") ? jSONObject.optInt("awgJmax") : 70;
        int iOptInt6 = jSONObject.has("awgS1") ? jSONObject.optInt("awgS1") : 0;
        int iOptInt7 = jSONObject.has("awgS2") ? jSONObject.optInt("awgS2") : 0;
        String strOptString18 = jSONObject.optString("awgH1");
        if (strOptString18.length() == 0) {
            strOptString18 = "1";
        }
        String str3 = strOptString18;
        String strOptString19 = jSONObject.optString("awgH2");
        if (strOptString19.length() == 0) {
            strOptString19 = "2";
        }
        String str4 = strOptString19;
        String strOptString20 = jSONObject.optString("awgH3");
        if (strOptString20.length() == 0) {
            strOptString20 = "3";
        }
        String str5 = strOptString20;
        String strOptString21 = jSONObject.optString("awgH4");
        if (strOptString21.length() == 0) {
            strOptString21 = "4";
        }
        String str6 = strOptString21;
        String strOptString22 = jSONObject.optString("alanMethod");
        p۰۴۵m2.j.e(strOptString22, "optString(...)");
        int iOptInt8 = jSONObject.optInt("alanStride");
        String strOptString23 = jSONObject.optString("aetherProtocol", "wg");
        p۰۴۵m2.j.e(strOptString23, "optString(...)");
        String strOptString24 = jSONObject.optString("aetherTransport", "h3");
        String strH12 = A.k.h(strOptString24, "optString(...)", jSONObject, "aetherEndpointOuter", "optString(...)");
        String strOptString25 = jSONObject.optString("aetherEndpointInner");
        p۰۴۵m2.j.e(strOptString25, "optString(...)");
        String strOptString26 = jSONObject.optString("aetherScanMode", "balanced");
        p۰۴۵m2.j.e(strOptString26, "optString(...)");
        String strOptString27 = jSONObject.optString("aetherObfuscation", "auto");
        p۰۴۵m2.j.e(strOptString27, "optString(...)");
        String strOptString28 = jSONObject.optString("aetherFingerprint", "chrome");
        String strH13 = A.k.h(strOptString28, "optString(...)", jSONObject, "aetherMasqueSni", "optString(...)");
        boolean zOptBoolean3 = jSONObject.optBoolean("aetherFragment", false);
        String strOptString29 = jSONObject.optString("aetherFragmentSize");
        String strH14 = A.k.h(strOptString29, "optString(...)", jSONObject, "aetherFragmentDelay", "optString(...)");
        boolean zOptBoolean4 = jSONObject.optBoolean("aetherEch", false);
        String strOptString30 = jSONObject.optString("aetherEchDns");
        String strH15 = A.k.h(strOptString30, "optString(...)", jSONObject, "aetherEchDomain", "optString(...)");
        String strOptString31 = jSONObject.optString("aetherIpVersion", "v4");
        String strH16 = A.k.h(strOptString31, "optString(...)", jSONObject, "aetherDns", "optString(...)");
        String strOptString32 = jSONObject.optString("aetherExitLoc");
        String strH17 = A.k.h(strOptString32, "optString(...)", jSONObject, "aetherExitNodeName", "optString(...)");
        int iOptInt9 = jSONObject.optInt("aetherListenPort");
        String strOptString33 = jSONObject.optString("aetherCommand");
        p۰۴۵m2.j.e(strOptString33, "optString(...)");
        String strOptString34 = jSONObject.optString("aetherPsiphon", "off");
        p۰۴۵m2.j.e(strOptString34, "optString(...)");
        String strOptString35 = jSONObject.optString("aetherPsiphonMode", "auto");
        String strH18 = A.k.h(strOptString35, "optString(...)", jSONObject, "aetherPsiphonCdnSets", "optString(...)");
        String strOptString36 = jSONObject.optString("aetherPsiphonCdnIps");
        String strH19 = A.k.h(strOptString36, "optString(...)", jSONObject, "aetherPsiphonCdnSni", "optString(...)");
        String strOptString37 = jSONObject.optString("aetherPsiphonRegion");
        p۰۴۵m2.j.e(strOptString37, "optString(...)");
        boolean zOptBoolean5 = jSONObject.optBoolean("aetherPsiphonBundledList", true);
        String strOptString38 = jSONObject.optString("aetherTor", "off");
        p۰۴۵m2.j.e(strOptString38, "optString(...)");
        String strOptString39 = jSONObject.optString("aetherTorBridges", "auto");
        String strH20 = A.k.h(strOptString39, "optString(...)", jSONObject, "aetherTorBridgeLines", "optString(...)");
        String strOptString40 = jSONObject.optString("aetherTorRelays", "auto");
        p۰۴۵m2.j.e(strOptString40, "optString(...)");
        int iOptInt10 = jSONObject.optInt("mtu");
        String strOptString41 = jSONObject.optString("subscriptionId");
        p۰۴۵m2.j.c(strOptString41);
        if (strOptString41.length() <= 0) {
            strOptString41 = null;
        }
        return new C۰۲۹۰m1(str, strH, strOptString2, strH2, iOptInt, strOptString3, strOptString4, strOptString5, strH3, strOptString6, strOptString7, strH4, strOptString8, strH5, strOptString9, strH6, strOptString10, strH7, strOptString11, zOptBoolean, iOptInt2, strOptString12, strH8, strOptString13, strH9, strOptString14, str2, strOptString16, strH10, strOptString17, strH11, zOptBoolean2, iOptInt3, iOptInt4, iOptInt5, iOptInt6, iOptInt7, str3, str4, str5, str6, strOptString22, iOptInt8, strOptString23, strOptString24, strH12, strOptString25, strOptString26, strOptString27, strOptString28, strH13, zOptBoolean3, strOptString29, strH14, zOptBoolean4, strOptString30, strH15, strOptString31, strH16, strOptString32, strH17, iOptInt9, strOptString33, strOptString34, strOptString35, strH18, strOptString36, strH19, strOptString37, zOptBoolean5, strOptString38, strOptString39, strH20, strOptString40, iOptInt10, strOptString41);
    }

    public static JSONObject d(C۰۲۹۰m1 r3) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("id", r3.f۳۷۸۹a).put("name", r3.f۳۷۹۱b).put("protocol", r3.f۳۷۹۳c).put("address", r3.f۳۷۹۵d).put("port", r3.f۳۷۹۷e).put("secret", r3.f۳۷۹۹f).put("transport", r3.f۳۸۰۱g).put("path", r3.f۳۸۰۳h).put("host", r3.f۳۸۰۵i).put("sni", r3.f۳۸۰۷j).put("security", r3.f۳۸۰۹k).put("realityPublicKey", r3.f۳۸۱۱l).put("realityShortId", r3.f۳۸۱۳m).put("spiderX", r3.f۳۸۱۵n).put("flow", r3.f۳۸۱۷o).put("fingerprint", r3.f۳۸۱۹p).put("alpn", r3.f۳۸۲۰q).put("cipherSuites", r3.f۳۸۲۲r).put("curvePreferences", r3.f۳۸۲۴s).put("enableSessionResumption", r3.f۳۸۲۶t).put("tcpUserTimeout", r3.f۳۸۲۸u).put("echConfigList", r3.f۳۸۳۰v).put("targetStrategy", r3.f۳۸۳۲w).put("ssMethod", r3.f۳۸۳۴x).put("tuicPassword", r3.f۳۸۳۶y).put("username", r3.f۳۸۳۷z);
        Object obj = r3.f۳۷۶۴A;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("rawConfigJson", obj).put("wgPrivateKey", r3.f۳۷۶۵B).put("wgPeerPublicKey", r3.C).put("wgLocalAddress", r3.f۳۷۶۶D).put("wgReserved", r3.f۳۷۶۷E).put("awgEnabled", r3.f۳۷۶۸F).put("awgJc", r3.f۳۷۶۹G).put("awgJmin", r3.f۳۷۷۰H).put("awgJmax", r3.f۳۷۷۱I).put("awgS1", r3.f۳۷۷۲J).put("awgS2", r3.f۳۷۷۳K).put("awgH1", r3.f۳۷۷۴L).put("awgH2", r3.f۳۷۷۵M).put("awgH3", r3.f۳۷۷۶N).put("awgH4", r3.f۳۷۷۷O).put("alanMethod", r3.f۳۷۷۸P).put("alanStride", r3.f۳۷۷۹Q).put("aetherProtocol", r3.f۳۷۸۰R).put("aetherTransport", r3.f۳۷۸۱S).put("aetherEndpointOuter", r3.f۳۷۸۲T).put("aetherEndpointInner", r3.f۳۷۸۳U).put("aetherScanMode", r3.f۳۷۸۴V).put("aetherObfuscation", r3.f۳۷۸۵W).put("aetherFingerprint", r3.f۳۷۸۶X).put("aetherMasqueSni", r3.f۳۷۸۷Y).put("aetherFragment", r3.f۳۷۸۸Z).put("aetherFragmentSize", r3.f۳۷۹۰a0).put("aetherFragmentDelay", r3.f۳۷۹۲b0).put("aetherEch", r3.f۳۷۹۴c0).put("aetherEchDns", r3.f۳۷۹۶d0).put("aetherEchDomain", r3.f۳۷۹۸e0).put("aetherIpVersion", r3.f۳۸۰۰f0).put("aetherDns", r3.f۳۸۰۲g0).put("aetherExitLoc", r3.f۳۸۰۴h0).put("aetherExitNodeName", r3.f۳۸۰۶i0).put("aetherListenPort", r3.f۳۸۰۸j0).put("aetherCommand", r3.f۳۸۱۰k0).put("aetherPsiphon", r3.f۳۸۱۲l0).put("aetherPsiphonMode", r3.f۳۸۱۴m0).put("aetherPsiphonCdnSets", r3.f۳۸۱۶n0).put("aetherPsiphonCdnIps", r3.f۳۸۱۸o0).put("aetherPsiphonCdnSni", r3.p0).put("aetherPsiphonRegion", r3.f۳۸۲۱q0).put("aetherPsiphonBundledList", r3.f۳۸۲۳r0).put("aetherTor", r3.f۳۸۲۵s0).put("aetherTorBridges", r3.f۳۸۲۷t0).put("aetherTorBridgeLines", r3.f۳۸۲۹u0).put("aetherTorRelays", r3.f۳۸۳۱v0).put("mtu", r3.f۳۸۳۳w0);
        Object obj2 = r3.f۳۸۳۵x0;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("subscriptionId", obj2);
        p۰۴۵m2.j.e(jSONObjectPut3, "put(...)");
        return jSONObjectPut3;
    }

    public static o e(JSONObject jSONObject, o oVar) {
        Object objS;
        Object objS2;
        Object objS3;
        C۰۲۶۵e0 r58;
        Set setC0;
        Object objS4;
        p۰۴۵m2.j.f(oVar, "base");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("masque");
        C۰۲۶۵e0 r6 = oVar.f۳۲۱۶b0;
        if (jSONObjectOptJSONObject == null) {
            r58 = r6;
        } else {
            try {
                String strOptString = jSONObjectOptJSONObject.optString("transport");
                p۰۴۵m2.j.e(strOptString, "optString(...)");
                objS = EnumC۰۲۶۸f0.valueOf(strOptString);
            } catch (Throwable th) {
                objS = Y0.d.s(th);
            }
            Object obj = r6.f۳۶۹۶a;
            if (objS instanceof Y1.i) {
                objS = obj;
            }
            EnumC۰۲۶۸f0 r8 = (EnumC۰۲۶۸f0) objS;
            try {
                String strOptString2 = jSONObjectOptJSONObject.optString("endpointSet");
                p۰۴۵m2.j.e(strOptString2, "optString(...)");
                objS2 = U.valueOf(strOptString2);
            } catch (Throwable th2) {
                objS2 = Y0.d.s(th2);
            }
            if (objS2 instanceof Y1.i) {
                objS2 = r6.f۳۶۹۷b;
            }
            U u3 = (U) objS2;
            int iOptInt = jSONObjectOptJSONObject.optInt("port", r6.f۳۶۹۸c);
            String strOptString3 = jSONObjectOptJSONObject.optString("sni", r6.f۳۶۹۹d);
            p۰۴۵m2.j.e(strOptString3, "optString(...)");
            try {
                String strOptString4 = jSONObjectOptJSONObject.optString("dnsPreset");
                p۰۴۵m2.j.e(strOptString4, "optString(...)");
                objS3 = T.valueOf(strOptString4);
            } catch (Throwable th3) {
                objS3 = Y0.d.s(th3);
            }
            if (objS3 instanceof Y1.i) {
                objS3 = r6.f۳۷۰۰e;
            }
            r58 = new C۰۲۶۵e0(r8, u3, iOptInt, strOptString3, (T) objS3, jSONObjectOptJSONObject.optBoolean("tunnelIpv6", r6.f۳۷۰۱f), jSONObjectOptJSONObject.optInt("mtu", r6.f۳۷۰۲g), jSONObjectOptJSONObject.optInt("keepaliveSeconds", r6.f۳۷۰۳h), jSONObjectOptJSONObject.optInt("nodeCount", r6.f۳۷۰۴i));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("perAppPackages");
        if (jSONArrayOptJSONArray != null) {
            p۰۶۰r2.d dVarP = X.k.P(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = dVarP.iterator();
            while (((p۰۶۰r2.c) it).f۱۰۳۰۶j) {
                String strOptString5 = jSONArrayOptJSONArray.optString(((Z1.C) it).a());
                p۰۴۵m2.j.c(strOptString5);
                if (strOptString5.length() <= 0) {
                    strOptString5 = null;
                }
                if (strOptString5 != null) {
                    arrayList.add(strOptString5);
                }
            }
            setC0 = Z1.n.C0(arrayList);
        } else {
            setC0 = oVar.f۳۱۹۲F;
        }
        Set set = setC0;
        boolean zF = f(jSONObject, "darkEdition", oVar.f۳۲۱۳a);
        boolean zF2 = f(jSONObject, "languageFa", oVar.f۳۲۱۵b);
        int iG = g(jSONObject, "enginePref", oVar.f۳۲۵۰t);
        try {
            String strOptString6 = jSONObject.optString("panelProfile");
            p۰۴۵m2.j.e(strOptString6, "optString(...)");
            objS4 = Y0.valueOf(strOptString6);
        } catch (Throwable th4) {
            objS4 = Y0.d.s(th4);
        }
        if (objS4 instanceof Y1.i) {
            objS4 = oVar.f۳۲۵۲u;
        }
        boolean zF3 = f(jSONObject, "proxyOnly", oVar.f۳۲۵۴v);
        int iG2 = g(jSONObject, "iranMode", oVar.f۳۲۵۶w);
        String strH = h(jSONObject, "customDirect", oVar.f۳۲۵۸x);
        p۰۴۵m2.j.e(strH, "settingsFromJson$str(...)");
        String strH2 = h(jSONObject, "customProxy", oVar.f۳۲۶۰y);
        p۰۴۵m2.j.e(strH2, "settingsFromJson$str(...)");
        String strH3 = h(jSONObject, "customBlock", oVar.f۳۲۶۲z);
        p۰۴۵m2.j.e(strH3, "settingsFromJson$str(...)");
        boolean zF4 = f(jSONObject, "lanBypass", oVar.f۳۱۸۸A);
        int iG3 = g(jSONObject, "mtu", oVar.f۳۱۸۹B);
        boolean zF5 = f(jSONObject, "autoReconnect", oVar.C);
        boolean zF6 = f(jSONObject, "netChange", oVar.f۳۱۹۰D);
        int iG4 = g(jSONObject, "perAppMode", oVar.f۳۱۹۱E);
        String strH4 = h(jSONObject, "remoteDns", oVar.f۳۱۹۳G);
        p۰۴۵m2.j.e(strH4, "settingsFromJson$str(...)");
        String strH5 = h(jSONObject, "directDns", oVar.f۳۱۹۴H);
        p۰۴۵m2.j.e(strH5, "settingsFromJson$str(...)");
        boolean zF7 = f(jSONObject, "privateDoh", oVar.f۳۱۹۵I);
        boolean zF8 = f(jSONObject, "blockAds", oVar.f۳۱۹۶J);
        boolean zF9 = f(jSONObject, "blockQuic", oVar.f۳۱۹۷K);
        int iG5 = g(jSONObject, "socksPort", oVar.f۳۱۹۸L);
        int iG6 = g(jSONObject, "httpPort", oVar.f۳۱۹۹M);
        boolean zF10 = f(jSONObject, "allowLan", oVar.f۳۲۰۰N);
        int iG7 = g(jSONObject, "xrayDefaultTransport", oVar.f۳۲۰۱O);
        int iG8 = g(jSONObject, "xrayDefaultSecurity", oVar.f۳۲۰۲P);
        String strH6 = h(jSONObject, "xrayDefaultSni", oVar.f۳۲۰۳Q);
        p۰۴۵m2.j.e(strH6, "settingsFromJson$str(...)");
        boolean zF11 = f(jSONObject, "xrayMux", oVar.f۳۲۰۴R);
        boolean zF12 = f(jSONObject, "xraySniffing", oVar.f۳۲۰۵S);
        boolean zF13 = f(jSONObject, "xrayFakeDns", oVar.f۳۲۰۶T);
        boolean zF14 = f(jSONObject, "xrayStats", oVar.f۳۲۰۷U);
        String strH7 = h(jSONObject, "logLevel", oVar.f۳۲۰۸V);
        p۰۴۵m2.j.e(strH7, "settingsFromJson$str(...)");
        int iG9 = g(jSONObject, "sbTunStack", oVar.f۳۲۰۹W);
        boolean zF15 = f(jSONObject, "sbAutoRoute", oVar.f۳۲۱۰X);
        boolean zF16 = f(jSONObject, "sbStrictRoute", oVar.f۳۲۱۱Y);
        boolean zF17 = f(jSONObject, "sbUrltest", oVar.f۳۲۱۲Z);
        int iG10 = g(jSONObject, "sortMode", oVar.f۳۲۱۴a0);
        boolean zF18 = f(jSONObject, "confirmRemove", oVar.f۳۲۱۸c0);
        boolean zF19 = f(jSONObject, "startOnBoot", oVar.f۳۲۲۰d0);
        boolean zF20 = f(jSONObject, "appendHttpProxy", oVar.f۳۲۲۲e0);
        boolean zF21 = f(jSONObject, "ipv6Enabled", oVar.f۳۲۲۴f0);
        String strH8 = h(jSONObject, "socksUsername", oVar.f۳۲۲۶g0);
        p۰۴۵m2.j.e(strH8, "settingsFromJson$str(...)");
        String strH9 = h(jSONObject, "socksPassword", oVar.f۳۲۲۸h0);
        p۰۴۵m2.j.e(strH9, "settingsFromJson$str(...)");
        int iG11 = g(jSONObject, "xrayMuxConcurrency", oVar.f۳۲۳۰i0);
        int iG12 = g(jSONObject, "xrayMuxXudpConcurrency", oVar.f۳۲۳۲j0);
        boolean zF22 = f(jSONObject, "xrayMuxXudpQuicReject", oVar.f۳۲۳۴k0);
        boolean zF23 = f(jSONObject, "xrayRouteOnly", oVar.f۳۲۳۶l0);
        int iG13 = g(jSONObject, "xrayDomainStrategy", oVar.f۳۲۳۸m0);
        String strH10 = h(jSONObject, "xrayDnsHosts", oVar.f۳۲۴۰n0);
        p۰۴۵m2.j.e(strH10, "settingsFromJson$str(...)");
        boolean zF24 = f(jSONObject, "xrayDnsServeStale", oVar.f۳۲۴۲o0);
        boolean zF25 = f(jSONObject, "xrayDnsParallelQuery", oVar.p0);
        String strH11 = h(jSONObject, "hevLogLevel", oVar.f۳۲۴۵q0);
        p۰۴۵m2.j.e(strH11, "settingsFromJson$str(...)");
        int iG14 = g(jSONObject, "hevTcpTimeoutSec", oVar.f۳۲۴۷r0);
        int iG15 = g(jSONObject, "hevUdpTimeoutSec", oVar.f۳۲۴۹s0);
        int iG16 = g(jSONObject, "sbDnsStrategy", oVar.f۳۲۵۱t0);
        boolean zF26 = f(jSONObject, "sbFakeDns", oVar.f۳۲۵۳u0);
        boolean zF27 = f(jSONObject, "sbSniffing", oVar.f۳۲۵۵v0);
        boolean zF28 = f(jSONObject, "alanEnabled", oVar.f۳۲۵۷w0);
        String strH12 = h(jSONObject, "alanDefaultMethod", oVar.f۳۲۵۹x0);
        p۰۴۵m2.j.e(strH12, "settingsFromJson$str(...)");
        return o.a(oVar, zF, zF2, null, null, null, null, 0L, 0, 0, 0, null, null, 0L, null, null, null, false, 0, 0L, iG, (Y0) objS4, zF3, iG2, strH, strH2, strH3, zF4, iG3, zF5, zF6, iG4, set, strH4, strH5, zF7, zF8, zF9, iG5, iG6, zF10, iG7, iG8, strH6, zF11, zF12, zF13, zF14, strH7, iG9, zF15, zF16, zF17, iG10, r58, zF18, zF19, zF20, zF21, strH8, strH9, iG11, iG12, zF22, zF23, iG13, strH10, zF24, zF25, strH11, iG14, iG15, iG16, zF26, zF27, zF28, strH12, g(jSONObject, "alanMemoryGuardMinutes", oVar.f۳۲۶۱y0), g(jSONObject, "aetherListenPort", oVar.f۳۲۶۳z0), 524284, 0, 0);
    }

    public static final boolean f(JSONObject jSONObject, String str, boolean z3) {
        return jSONObject.has(str) ? jSONObject.optBoolean(str, z3) : z3;
    }

    public static final int g(JSONObject jSONObject, String str, int i3) {
        return jSONObject.has(str) ? jSONObject.optInt(str, i3) : i3;
    }

    public static final String h(JSONObject jSONObject, String str, String str2) {
        return jSONObject.has(str) ? jSONObject.optString(str, str2) : str2;
    }

    public static JSONObject i(o oVar) throws JSONException {
        p۰۴۵m2.j.f(oVar, "s");
        JSONObject jSONObject = new JSONObject();
        C۰۲۶۵e0 r3 = oVar.f۳۲۱۶b0;
        JSONObject jSONObjectPut = new JSONObject().put("darkEdition", oVar.f۳۲۱۳a).put("languageFa", oVar.f۳۲۱۵b).put("enginePref", oVar.f۳۲۵۰t).put("panelProfile", oVar.f۳۲۵۲u.name()).put("proxyOnly", oVar.f۳۲۵۴v).put("iranMode", oVar.f۳۲۵۶w).put("customDirect", oVar.f۳۲۵۸x).put("customProxy", oVar.f۳۲۶۰y).put("customBlock", oVar.f۳۲۶۲z).put("lanBypass", oVar.f۳۱۸۸A).put("mtu", oVar.f۳۱۸۹B).put("autoReconnect", oVar.C).put("netChange", oVar.f۳۱۹۰D).put("perAppMode", oVar.f۳۱۹۱E).put("perAppPackages", new JSONArray((Collection) Z1.n.z0(oVar.f۳۱۹۲F))).put("remoteDns", oVar.f۳۱۹۳G).put("directDns", oVar.f۳۱۹۴H).put("privateDoh", oVar.f۳۱۹۵I).put("blockAds", oVar.f۳۱۹۶J).put("blockQuic", oVar.f۳۱۹۷K).put("socksPort", oVar.f۳۱۹۸L).put("httpPort", oVar.f۳۱۹۹M).put("allowLan", oVar.f۳۲۰۰N).put("xrayDefaultTransport", oVar.f۳۲۰۱O).put("xrayDefaultSecurity", oVar.f۳۲۰۲P).put("xrayDefaultSni", oVar.f۳۲۰۳Q).put("xrayMux", oVar.f۳۲۰۴R).put("xraySniffing", oVar.f۳۲۰۵S).put("xrayFakeDns", oVar.f۳۲۰۶T).put("xrayStats", oVar.f۳۲۰۷U).put("logLevel", oVar.f۳۲۰۸V).put("sbTunStack", oVar.f۳۲۰۹W).put("sbAutoRoute", oVar.f۳۲۱۰X).put("sbStrictRoute", oVar.f۳۲۱۱Y).put("sbUrltest", oVar.f۳۲۱۲Z).put("sortMode", oVar.f۳۲۱۴a0).put("masque", jSONObject.put("transport", r3.f۳۶۹۶a.name()).put("endpointSet", r3.f۳۶۹۷b.name()).put("port", r3.f۳۶۹۸c).put("sni", r3.f۳۶۹۹d).put("dnsPreset", r3.f۳۷۰۰e.name()).put("tunnelIpv6", r3.f۳۷۰۱f).put("mtu", r3.f۳۷۰۲g).put("keepaliveSeconds", r3.f۳۷۰۳h).put("nodeCount", r3.f۳۷۰۴i)).put("confirmRemove", oVar.f۳۲۱۸c0).put("startOnBoot", oVar.f۳۲۲۰d0).put("appendHttpProxy", oVar.f۳۲۲۲e0).put("ipv6Enabled", oVar.f۳۲۲۴f0).put("socksUsername", oVar.f۳۲۲۶g0).put("socksPassword", oVar.f۳۲۲۸h0).put("xrayMuxConcurrency", oVar.f۳۲۳۰i0).put("xrayMuxXudpConcurrency", oVar.f۳۲۳۲j0).put("xrayMuxXudpQuicReject", oVar.f۳۲۳۴k0).put("xrayRouteOnly", oVar.f۳۲۳۶l0).put("xrayDomainStrategy", oVar.f۳۲۳۸m0).put("xrayDnsHosts", oVar.f۳۲۴۰n0).put("xrayDnsServeStale", oVar.f۳۲۴۲o0).put("xrayDnsParallelQuery", oVar.p0).put("hevLogLevel", oVar.f۳۲۴۵q0).put("hevTcpTimeoutSec", oVar.f۳۲۴۷r0).put("hevUdpTimeoutSec", oVar.f۳۲۴۹s0).put("sbDnsStrategy", oVar.f۳۲۵۱t0).put("sbFakeDns", oVar.f۳۲۵۳u0).put("sbSniffing", oVar.f۳۲۵۵v0).put("alanEnabled", oVar.f۳۲۵۷w0).put("alanDefaultMethod", oVar.f۳۲۵۹x0).put("alanMemoryGuardMinutes", oVar.f۳۲۶۱y0).put("aetherListenPort", oVar.f۳۲۶۳z0);
        p۰۴۵m2.j.e(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c2.d dVar) throws Throwable {
        p pVar;
        if (dVar instanceof p) {
            pVar = (p) dVar;
            int i3 = pVar.f۳۲۶۶j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pVar.f۳۲۶۶j = i3 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, dVar);
            }
        } else {
            pVar = new p(this, dVar);
        }
        Object objZ = pVar.f۳۲۶۴h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = pVar.f۳۲۶۶j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            q qVar = new q(2, null);
            pVar.f۳۲۶۶j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, qVar, pVar);
            if (objZ == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(objZ);
        }
        p۰۴۵m2.j.e(objZ, "withContext(...)");
        return objZ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, c2.d dVar) {
        r rVar;
        if (dVar instanceof r) {
            rVar = (r) dVar;
            int i3 = rVar.f۳۲۷۴j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rVar.f۳۲۷۴j = i3 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, dVar);
            }
        } else {
            rVar = new r(this, dVar);
        }
        Object objZ = rVar.f۳۲۷۲h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = rVar.f۳۲۷۴j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            s sVar = new s(str, null);
            rVar.f۳۲۷۴j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, sVar, rVar);
            if (objZ == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(objZ);
        }
        return ((Y1.j) objZ).f۶۷۶۴h;
    }
}
