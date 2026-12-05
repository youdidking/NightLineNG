package I1;

import J1.C۰۳۲۷c;
import J1.EnumC۰۳۲۶b;
import J1.EnumC۰۳۲۸d;
import J1.EnumC۰۳۳۲h;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Base64;
import com.youdidking.nightlineng.engine.MihomoVpnService;
import com.youdidking.nightlineng.engine.SingBoxVpnService;
import com.youdidking.nightlineng.engine.XrayVpnService;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class C1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۲۸۰j0 f۳۴۲۶a = new C۰۲۸۰j0(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f۳۴۲۷b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Context f۳۴۲۸c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f۳۴۲۹d = "";

    public static boolean A(String str) {
        p۰۶۷t2.f fVarJ = p۰۷۱u2.g.J(str);
        for (String str2 : fVarJ instanceof p۰۶۷t2.b ? ((p۰۶۷t2.b) fVarJ).a() : new p۰۶۷t2.l(fVarJ)) {
            Pattern patternCompile = Pattern.compile("^proxies\\s*:.*$");
            p۰۴۵m2.j.e(patternCompile, "compile(...)");
            p۰۴۵m2.j.f(str2, "input");
            if (patternCompile.matcher(str2).matches()) {
                return true;
            }
        }
        return false;
    }

    public static List A0(C۰۲۹۰m1 r22, boolean z3) {
        Y1.g gVar = new Y1.g("security", r22.f۳۸۰۹k);
        String str = r22.f۳۸۰۱g;
        Y1.g gVar2 = new Y1.g("type", str);
        boolean zContains = Z1.o.S("ws", "xhttp", "httpupgrade").contains(str);
        String str2 = r22.f۳۸۰۳h;
        Y1.g gVar3 = new Y1.g("path", zContains ? str2 : "");
        Y1.g gVar4 = new Y1.g("seed", p۰۴۵m2.j.a(str, "kcp") ? str2 : "");
        Y1.g gVar5 = new Y1.g("serviceName", p۰۴۵m2.j.a(str, "grpc") ? p۰۷۱u2.g.e0(str2, '/') : "");
        Y1.g gVar6 = new Y1.g("host", Z1.o.S("ws", "xhttp", "httpupgrade").contains(str) ? r22.f۳۸۰۵i : "");
        Y1.g gVar7 = new Y1.g("sni", r22.f۳۸۰۷j);
        Y1.g gVar8 = new Y1.g("fp", r22.f۳۸۱۹p);
        Y1.g gVar9 = new Y1.g("alpn", r22.f۳۸۲۰q);
        Y1.g gVar10 = new Y1.g("cs", r22.f۳۸۲۲r);
        Y1.g gVar11 = new Y1.g("cp", r22.f۳۸۲۴s);
        Y1.g gVar12 = new Y1.g("esr", r22.f۳۸۲۶t ? "1" : "");
        int i3 = r22.f۳۸۲۸u;
        Y1.g gVar13 = new Y1.g("tut", i3 > 0 ? String.valueOf(i3) : "");
        Y1.g gVar14 = new Y1.g("echConfigList", r22.f۳۸۳۰v);
        String str3 = r22.f۳۸۰۹k;
        return Z1.o.S(gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11, gVar12, gVar13, gVar14, new Y1.g("pbk", p۰۴۵m2.j.a(str3, "reality") ? r22.f۳۸۱۱l : ""), new Y1.g("sid", p۰۴۵m2.j.a(str3, "reality") ? r22.f۳۸۱۳m : ""), new Y1.g("spx", p۰۴۵m2.j.a(str3, "reality") ? r22.f۳۸۱۵n : ""), new Y1.g("flow", z3 ? r22.f۳۸۱۷o : ""));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String B(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1041340268:
                    if (lowerCase.equals("httpupgrade")) {
                        return "httpupgrade";
                    }
                    break;
                case 3804:
                    if (lowerCase.equals("ws")) {
                        return "ws";
                    }
                    break;
                case 106008:
                    if (lowerCase.equals("kcp")) {
                        return "kcp";
                    }
                    break;
                case 3181598:
                    if (lowerCase.equals("grpc")) {
                        return "grpc";
                    }
                    break;
                case 114035968:
                    if (lowerCase.equals("xhttp")) {
                        return "xhttp";
                    }
                    break;
            }
        }
        return "tcp";
    }

    public static JSONObject B0(C۰۲۹۰m1 r8) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        boolean zA = p۰۴۵m2.j.a(r8.f۳۸۰۹k, "tls");
        String str = r8.f۳۸۰۹k;
        JSONObject jSONObjectPut = jSONObject.put("enabled", zA || p۰۴۵m2.j.a(str, "reality"));
        String str2 = r8.f۳۸۰۷j;
        if (p۰۷۱u2.g.H(str2)) {
            str2 = r8.f۳۷۹۵d;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("server_name", str2);
        if (p۰۴۵m2.j.a(str, "reality")) {
            jSONObjectPut2.put("reality", new JSONObject().put("enabled", true).put("public_key", r8.f۳۸۱۱l).put("short_id", r8.f۳۸۱۳m));
        }
        String str3 = r8.f۳۸۱۹p;
        if (!p۰۷۱u2.g.H(str3)) {
            jSONObjectPut2.put("utls", new JSONObject().put("enabled", true).put("fingerprint", str3));
        }
        List listS = p۰۷۱u2.g.S(r8.f۳۸۲۰q, new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList(Z1.p.W(listS));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add(p۰۷۱u2.g.d0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (true ^ arrayList2.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                jSONArray.put((String) it2.next());
            }
            jSONObjectPut2.put("alpn", jSONArray);
        }
        p۰۴۵m2.j.c(jSONObjectPut2);
        return jSONObjectPut2;
    }

    public static final void C(ArrayList arrayList, String str, String str2) {
        arrayList.add("    " + str + ": " + str2);
    }

    public static void C0(C۰۲۹۰m1 r5, ArrayList arrayList, p۰۴۱l2.e eVar) {
        String str = r5.f۳۸۰۹k;
        if (p۰۴۵m2.j.a(str, "reality")) {
            eVar.invoke("tls", "true");
            arrayList.add("    reality-opts:");
            arrayList.add("      public-key: ".concat(u0(o0(r5.f۳۸۱۱l))));
            String str2 = r5.f۳۸۱۳m;
            if (!p۰۷۱u2.g.H(str2)) {
                arrayList.add("      short-id: ".concat(u0(str2)));
            }
        } else if (p۰۴۵m2.j.a(str, "tls")) {
            eVar.invoke("tls", "true");
        } else {
            eVar.invoke("tls", "false");
        }
        String str3 = r5.f۳۸۰۷j;
        if (p۰۷۱u2.g.H(str3)) {
            str3 = r5.f۳۷۹۵d;
        }
        String str4 = r5.f۳۸۰۹k;
        if (p۰۴۵m2.j.a(str4, "tls") || p۰۴۵m2.j.a(str4, "reality")) {
            eVar.invoke("servername", u0(str3));
        }
        a(r5, arrayList);
        String str5 = r5.f۳۸۱۹p;
        if (p۰۷۱u2.g.H(str5)) {
            str5 = "chrome";
        }
        eVar.invoke("client-fingerprint", u0(str5));
    }

    public static void D(JSONObject jSONObject) throws JSONException {
        String str;
        JSONArray jSONArray;
        int i3;
        Object objS;
        String host;
        String strSubstring;
        String str2;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dns");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String str3 = "fakeip";
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("fakeip");
        String str4 = "198.18.0.0/15";
        String str5 = "2001:2::/48";
        if (jSONObjectOptJSONObject2 != null) {
            String strOptString = jSONObjectOptJSONObject2.optString("inet4_range");
            str4 = p۰۷۱u2.g.H(strOptString) ? "198.18.0.0/15" : strOptString;
            String strOptString2 = jSONObjectOptJSONObject2.optString("inet6_range");
            str5 = p۰۷۱u2.g.H(strOptString2) ? "2001:2::/48" : strOptString2;
            jSONObjectOptJSONObject.remove("fakeip");
        }
        String str6 = "servers";
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("servers");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = jSONArrayOptJSONArray.length();
        int i4 = 0;
        while (i4 < length) {
            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i4);
            if (jSONObjectOptJSONObject3 == null) {
                jSONArray = jSONArrayOptJSONArray;
                i3 = length;
            } else {
                String strOptString3 = jSONObjectOptJSONObject3.optString("type");
                jSONArray = jSONArrayOptJSONArray;
                p۰۴۵m2.j.e(strOptString3, "optString(...)");
                i3 = length;
                if (!p۰۷۱u2.g.H(strOptString3)) {
                    jSONArray2.put(jSONObjectOptJSONObject3);
                } else {
                    String strOptString4 = jSONObjectOptJSONObject3.optString("address");
                    p۰۴۵m2.j.e(strOptString4, "optString(...)");
                    String string = p۰۷۱u2.g.d0(strOptString4).toString();
                    JSONObject jSONObject2 = new JSONObject();
                    Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                    while (true) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                        if (!itKeys.hasNext()) {
                            break;
                        }
                        String str7 = str6;
                        String next = itKeys.next();
                        if (!p۰۴۵m2.j.a(next, "address") && !p۰۴۵m2.j.a(next, "address_resolver")) {
                            jSONObject2.put(next, jSONObjectOptJSONObject3.get(next));
                        }
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                        str6 = str7;
                    }
                    str6 = str6;
                    if (jSONObjectOptJSONObject3.has("address_resolver")) {
                        jSONObject2.put("domain_resolver", jSONObjectOptJSONObject3.get("address_resolver"));
                    }
                    if (p۰۷۱u2.g.H(string) || string.equalsIgnoreCase("local")) {
                        str3 = str3;
                        jSONObjectOptJSONObject3 = jSONObject2.put("type", "local");
                    } else if (string.equalsIgnoreCase(str3)) {
                        jSONObjectOptJSONObject3 = jSONObject2.put("type", str3).put("inet4_range", str4).put("inet6_range", str5);
                        str3 = str3;
                    } else if (p۰۷۱u2.n.u(string, "rcode://", true)) {
                        String strOptString5 = jSONObjectOptJSONObject3.optString("tag");
                        String strSubstring2 = string.substring(8);
                        p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                        String upperCase = p۰۷۱u2.g.d0(p۰۷۱u2.g.b0(strSubstring2, '/')).toString().toUpperCase(Locale.ROOT);
                        p۰۴۵m2.j.e(upperCase, "toUpperCase(...)");
                        p۰۴۵m2.j.c(strOptString5);
                        if ((!p۰۷۱u2.g.H(strOptString5)) && (!p۰۷۱u2.g.H(upperCase))) {
                            linkedHashMap.put(strOptString5, upperCase);
                        }
                        str3 = str3;
                        jSONObjectOptJSONObject3 = null;
                    } else {
                        str3 = str3;
                        if (p۰۷۱u2.n.u(string, "https://", true) || p۰۷۱u2.n.u(string, "h3://", true)) {
                            String str8 = p۰۷۱u2.n.u(string, "h3://", true) ? "h3" : "https";
                            try {
                                objS = new URI(string);
                            } catch (Throwable th) {
                                objS = Y0.d.s(th);
                            }
                            if (objS instanceof Y1.i) {
                                objS = null;
                            }
                            URI uri = (URI) objS;
                            if (uri != null && (host = uri.getHost()) != null && !p۰۷۱u2.g.H(host)) {
                                jSONObject2.put("type", str8);
                                jSONObject2.put("server", uri.getHost());
                                if (uri.getPort() > 0) {
                                    jSONObject2.put("server_port", uri.getPort());
                                }
                                String rawPath = uri.getRawPath();
                                if (rawPath != null && !p۰۷۱u2.g.H(rawPath)) {
                                    jSONObject2.put("path", rawPath);
                                }
                                jSONObjectOptJSONObject3 = jSONObject2;
                            }
                        } else {
                            if (p۰۷۱u2.n.u(string, "tls://", true)) {
                                strSubstring = string.substring(6);
                                p۰۴۵m2.j.e(strSubstring, "substring(...)");
                                str2 = "tls";
                            } else if (p۰۷۱u2.n.u(string, "quic://", true)) {
                                strSubstring = string.substring(7);
                                p۰۴۵m2.j.e(strSubstring, "substring(...)");
                                str2 = "quic";
                            } else if (p۰۷۱u2.n.u(string, "tcp://", true)) {
                                strSubstring = string.substring(6);
                                p۰۴۵m2.j.e(strSubstring, "substring(...)");
                                str2 = "tcp";
                            } else if (p۰۷۱u2.n.u(string, "udp://", true)) {
                                String strSubstring3 = string.substring(6);
                                p۰۴۵m2.j.e(strSubstring3, "substring(...)");
                                F(jSONObject2, strSubstring3, "udp");
                                jSONObjectOptJSONObject3 = jSONObject2;
                            } else {
                                if (p۰۷۱u2.n.u(string, "dhcp://", true)) {
                                    jSONObject2.put("type", "dhcp");
                                    String strSubstring4 = string.substring(7);
                                    p۰۴۵m2.j.e(strSubstring4, "substring(...)");
                                    String string2 = p۰۷۱u2.g.d0(strSubstring4).toString();
                                    if ((true ^ p۰۷۱u2.g.H(string2)) && !string2.equalsIgnoreCase("auto")) {
                                        jSONObject2.put("interface", string2);
                                    }
                                } else if (!p۰۷۱u2.g.y(string, "://", false)) {
                                    F(jSONObject2, string, "udp");
                                }
                                jSONObjectOptJSONObject3 = jSONObject2;
                            }
                            F(jSONObject2, strSubstring, str2);
                            jSONObjectOptJSONObject3 = jSONObject2;
                        }
                    }
                    if (jSONObjectOptJSONObject3 != null) {
                        jSONArray2.put(jSONObjectOptJSONObject3);
                    }
                }
                i4++;
                jSONArrayOptJSONArray = jSONArray;
                length = i3;
                str3 = str3;
                jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                str6 = str6;
            }
            i4++;
            jSONArrayOptJSONArray = jSONArray;
            length = i3;
            str3 = str3;
            jSONObjectOptJSONObject = jSONObjectOptJSONObject;
            str6 = str6;
        }
        jSONObjectOptJSONObject.put(str6, jSONArray2);
        if (linkedHashMap.isEmpty()) {
            return;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("rules");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i5 = 0; i5 < length2; i5++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i5);
                if (jSONObjectOptJSONObject4 != null && (str = (String) linkedHashMap.get(jSONObjectOptJSONObject4.optString("server"))) != null) {
                    jSONObjectOptJSONObject4.remove("server");
                    jSONObjectOptJSONObject4.put("action", "predefined");
                    jSONObjectOptJSONObject4.put("rcode", str);
                }
            }
        }
        String str9 = (String) linkedHashMap.get(jSONObjectOptJSONObject.optString("final"));
        if (str9 != null) {
            jSONObjectOptJSONObject.remove("final");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
                jSONObjectOptJSONObject.put("rules", jSONArrayOptJSONArray2);
            }
            jSONArrayOptJSONArray2.put(new JSONObject().put("action", "predefined").put("rcode", str9));
        }
    }

    public static C۰۳۱۰t1 D0(C۰۳۰۴r1 r15) {
        String lowerCase;
        Integer numW;
        Map map = r15.f۳۹۰۰d;
        String strL = L(map, "security");
        if (strL != null) {
            lowerCase = strL.toLowerCase(Locale.ROOT);
            p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        String str = "none";
        if (!p۰۴۵m2.j.a(lowerCase, "none")) {
            str = "reality";
            if (!p۰۴۵m2.j.a(lowerCase, "reality")) {
                str = "tls";
            }
        }
        String str2 = str;
        String strM = M(map, "pbk");
        String str3 = strM == null ? "" : strM;
        String strL2 = L(map, "sid");
        String str4 = strL2 == null ? "" : strL2;
        String strL3 = L(map, "spx");
        String str5 = strL3 == null ? "" : strL3;
        String strL4 = L(map, "flow");
        String str6 = strL4 == null ? "" : strL4;
        String strL5 = L(map, "fp");
        String str7 = strL5 == null ? "" : strL5;
        String strL6 = L(map, "alpn");
        String str8 = strL6 == null ? "" : strL6;
        String strL7 = L(map, "cs");
        String str9 = strL7 == null ? "" : strL7;
        String strL8 = L(map, "cp");
        String str10 = strL8 == null ? "" : strL8;
        boolean zA = p۰۴۵m2.j.a(L(map, "esr"), "1");
        String strL9 = L(map, "tut");
        int iIntValue = (strL9 == null || (numW = p۰۷۱u2.n.w(strL9)) == null) ? 0 : numW.intValue();
        String strM2 = M(map, "echConfigList");
        return new C۰۳۱۰t1(str2, str3, str4, str5, str6, str7, str8, str9, str10, zA, iIntValue, strM2 == null ? "" : strM2);
    }

    public static void E(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("inbounds");
        if (jSONArrayOptJSONArray2 == null) {
            return;
        }
        int length = jSONArrayOptJSONArray2.length();
        boolean z3 = false;
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i3);
            if (jSONObjectOptJSONObject2 != null) {
                if (jSONObjectOptJSONObject2.optBoolean("sniff", false)) {
                    z3 = true;
                }
                jSONObjectOptJSONObject2.remove("sniff");
                jSONObjectOptJSONObject2.remove("sniff_override_destination");
                jSONObjectOptJSONObject2.remove("sniff_timeout");
            }
        }
        if (!z3 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("route")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("rules")) == null) {
            return;
        }
        int length2 = jSONArrayOptJSONArray.length();
        for (int i4 = 0; i4 < length2; i4++) {
            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i4);
            if (p۰۴۵m2.j.a(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("action") : null, "sniff")) {
                return;
            }
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(new JSONObject().put("action", "sniff"));
        int length3 = jSONArrayOptJSONArray.length();
        for (int i5 = 0; i5 < length3; i5++) {
            jSONArray.put(jSONArrayOptJSONArray.get(i5));
        }
        jSONObjectOptJSONObject.put("rules", jSONArray);
    }

    public static JSONObject E0(C۰۲۹۰m1 r8) throws JSONException {
        String str = r8.f۳۸۰۱g;
        int iHashCode = str.hashCode();
        String str2 = r8.f۳۷۹۵d;
        String str3 = r8.f۳۸۰۵i;
        String str4 = r8.f۳۸۰۳h;
        if (iHashCode != -1041340268) {
            if (iHashCode != 3804) {
                if (iHashCode == 3181598 && str.equals("grpc")) {
                    return new JSONObject().put("type", "grpc").put("service_name", p۰۷۱u2.g.e0(str4, '/'));
                }
            } else if (str.equals("ws")) {
                JSONObject jSONObjectPut = new JSONObject().put("type", "ws").put("path", p۰۷۱u2.g.H(str4) ? "/" : str4);
                JSONObject jSONObject = new JSONObject();
                if (!p۰۷۱u2.g.H(str3)) {
                    str2 = str3;
                }
                return jSONObjectPut.put("headers", jSONObject.put("Host", str2));
            }
        } else if (str.equals("httpupgrade")) {
            JSONObject jSONObjectPut2 = new JSONObject().put("type", "httpupgrade");
            if (!p۰۷۱u2.g.H(str3)) {
                str2 = str3;
            }
            return jSONObjectPut2.put("host", str2).put("path", p۰۷۱u2.g.H(str4) ? "/" : str4);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    public static final void F(JSONObject jSONObject, String str, String str2) throws JSONException {
        Y1.g gVar;
        String string = p۰۷۱u2.g.d0(str).toString();
        Integer numW = null;
        if (p۰۷۱u2.n.u(string, "[", false)) {
            int iE = p۰۷۱u2.g.E(string, ']', 0, false, 6);
            if (iE < 0) {
                gVar = new Y1.g(string, null);
            } else {
                String strSubstring = string.substring(1, iE);
                p۰۴۵m2.j.e(strSubstring, "substring(...)");
                int i3 = iE + 1;
                Character chValueOf = (i3 < 0 || i3 >= string.length()) ? null : Character.valueOf(string.charAt(i3));
                if (chValueOf != null) {
                    if (chValueOf.charValue() != ':') {
                        chValueOf = null;
                    }
                    if (chValueOf != null) {
                        String strSubstring2 = string.substring(iE + 2);
                        p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                        numW = p۰۷۱u2.n.w(strSubstring2);
                    }
                }
                gVar = new Y1.g(strSubstring, numW);
            }
        } else {
            int I3 = p۰۷۱u2.g.I(string, ':');
            if (I3 <= 0 || p۰۷۱u2.g.E(string, ':', 0, false, 6) != I3) {
                gVar = new Y1.g(string, null);
            } else {
                String strSubstring3 = string.substring(I3 + 1);
                p۰۴۵m2.j.e(strSubstring3, "substring(...)");
                Integer numW2 = p۰۷۱u2.n.w(strSubstring3);
                if (numW2 != null) {
                    String strSubstring4 = string.substring(0, I3);
                    p۰۴۵m2.j.e(strSubstring4, "substring(...)");
                    gVar = new Y1.g(strSubstring4, numW2);
                } else {
                    gVar = new Y1.g(string, null);
                }
            }
        }
        String str3 = (String) gVar.f۶۷۶۱h;
        Integer num = (Integer) gVar.f۶۷۶۲i;
        jSONObject.put("type", str2);
        if (!p۰۷۱u2.g.H(str3)) {
            jSONObject.put("server", str3);
        }
        if (num != null) {
            jSONObject.put("server_port", num.intValue());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void F0(C۰۲۹۰m1 r11, ArrayList arrayList) {
        String strConcat;
        String strU0;
        String str;
        String str2 = r11.f۳۸۰۱g;
        int iHashCode = str2.hashCode();
        String str3 = r11.f۳۷۹۳c;
        String str4 = r11.f۳۷۹۵d;
        String str5 = r11.f۳۸۰۵i;
        String str6 = r11.f۳۸۰۳h;
        switch (iHashCode) {
            case -1041340268:
                if (str2.equals("httpupgrade")) {
                    G0(arrayList, "ws");
                    arrayList.add("    ws-opts:");
                    arrayList.add("      path: ".concat(u0(p۰۷۱u2.g.H(str6) ? "/" : str6)));
                    arrayList.add("      headers:");
                    if (!p۰۷۱u2.g.H(str5)) {
                        str4 = str5;
                    }
                    arrayList.add("        Host: ".concat(u0(str4)));
                    strConcat = "      v2ray-http-upgrade: true";
                    arrayList.add(strConcat);
                    return;
                }
                return;
            case 3804:
                if (str2.equals("ws")) {
                    G0(arrayList, "ws");
                    arrayList.add("    ws-opts:");
                    arrayList.add("      path: ".concat(u0(p۰۷۱u2.g.H(str6) ? "/" : str6)));
                    arrayList.add("      headers:");
                    if (!p۰۷۱u2.g.H(str5)) {
                        str4 = str5;
                    }
                    strConcat = "        Host: ".concat(u0(str4));
                    arrayList.add(strConcat);
                    return;
                }
                return;
            case 106008:
                if (str2.equals("kcp")) {
                    if (!p۰۴۵m2.j.a(str3, "VMESS")) {
                        throw new IllegalArgumentException("mKCP transport is only available for VMess on the Mihomo engine");
                    }
                    G0(arrayList, "mkcp");
                    return;
                }
                return;
            case 3181598:
                if (str2.equals("grpc")) {
                    G0(arrayList, "grpc");
                    arrayList.add("    grpc-opts:");
                    strU0 = u0(p۰۷۱u2.g.e0(str6, '/'));
                    str = "      grpc-service-name: ";
                    strConcat = str.concat(strU0);
                    arrayList.add(strConcat);
                    return;
                }
                return;
            case 114035968:
                if (str2.equals("xhttp")) {
                    if (!p۰۴۵m2.j.a(str3, "VLESS")) {
                        throw new IllegalArgumentException("XHTTP transport is only available for VLESS on the Mihomo engine");
                    }
                    G0(arrayList, "xhttp");
                    arrayList.add("    xhttp-opts:");
                    arrayList.add("      path: ".concat(u0(p۰۷۱u2.g.H(str6) ? "/" : str6)));
                    if (!p۰۷۱u2.g.H(str5)) {
                        str4 = str5;
                    }
                    strU0 = u0(str4);
                    str = "      host: ";
                    strConcat = str.concat(strU0);
                    arrayList.add(strConcat);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x013c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:90:0x0163  */
    public static void G(JSONObject jSONObject) throws JSONException {
        Object obj;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("outbounds");
        if (jSONArrayOptJSONArray2 == null) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        JSONArray jSONArray = new JSONArray();
        int length = jSONArrayOptJSONArray2.length();
        String strOptString = null;
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i3);
            if (jSONObjectOptJSONObject != null) {
                String strOptString2 = jSONObjectOptJSONObject.optString("type");
                if (p۰۴۵m2.j.a(strOptString2, "dns")) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("tag");
                    p۰۴۵m2.j.c(strOptString3);
                    if (!(!p۰۷۱u2.g.H(strOptString3))) {
                        strOptString3 = null;
                    }
                    if (strOptString3 != null) {
                        linkedHashSet.add(strOptString3);
                    }
                } else if (p۰۴۵m2.j.a(strOptString2, "block")) {
                    String strOptString4 = jSONObjectOptJSONObject.optString("tag");
                    p۰۴۵m2.j.c(strOptString4);
                    if (!(!p۰۷۱u2.g.H(strOptString4))) {
                        strOptString4 = null;
                    }
                    if (strOptString4 != null) {
                        linkedHashSet2.add(strOptString4);
                    }
                } else {
                    if (p۰۴۵m2.j.a(jSONObjectOptJSONObject.optString("type"), "direct") && strOptString == null) {
                        strOptString = jSONObjectOptJSONObject.optString("tag");
                        if (p۰۷۱u2.g.H(strOptString)) {
                            strOptString = "direct";
                        }
                    }
                    jSONArray.put(jSONObjectOptJSONObject);
                }
            }
        }
        if (linkedHashSet.isEmpty() && linkedHashSet2.isEmpty()) {
            return;
        }
        int length2 = jSONArray.length();
        for (int i4 = 0; i4 < length2; i4++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i4);
            if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("outbounds")) != null) {
                JSONArray jSONArray2 = new JSONArray();
                int length3 = jSONArrayOptJSONArray.length();
                for (int i5 = 0; i5 < length3; i5++) {
                    String strOptString5 = jSONArrayOptJSONArray.optString(i5);
                    if (!linkedHashSet.contains(strOptString5) && !linkedHashSet2.contains(strOptString5)) {
                        jSONArray2.put(strOptString5);
                    }
                }
                jSONObjectOptJSONObject2.put("outbounds", jSONArray2);
                if (linkedHashSet.contains(jSONObjectOptJSONObject2.optString("default")) || linkedHashSet2.contains(jSONObjectOptJSONObject2.optString("default"))) {
                    jSONObjectOptJSONObject2.remove("default");
                }
            }
        }
        jSONObject.put("outbounds", jSONArray);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("route");
        if (jSONObjectOptJSONObject3 == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("rules");
        if (jSONArrayOptJSONArray3 != null) {
            int length4 = jSONArrayOptJSONArray3.length();
            for (int i6 = 0; i6 < length4; i6++) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(i6);
                if (jSONObjectOptJSONObject4 != null) {
                    String strOptString6 = jSONObjectOptJSONObject4.optString("outbound");
                    String strOptString7 = jSONObjectOptJSONObject4.optString("action");
                    if (linkedHashSet.contains(strOptString6)) {
                        p۰۴۵m2.j.c(strOptString7);
                        if (p۰۷۱u2.g.H(strOptString7) || strOptString7.equals("route")) {
                            jSONObjectOptJSONObject4.remove("outbound");
                            obj = "hijack-dns";
                        } else {
                            if (linkedHashSet2.contains(strOptString6)) {
                                p۰۴۵m2.j.c(strOptString7);
                                if (!p۰۷۱u2.g.H(strOptString7) || strOptString7.equals("route")) {
                                    jSONObjectOptJSONObject4.remove("outbound");
                                    obj = "reject";
                                }
                            }
                            if (linkedHashSet.contains(strOptString6) || linkedHashSet2.contains(strOptString6)) {
                                jSONObjectOptJSONObject4.remove("outbound");
                            }
                        }
                        jSONObjectOptJSONObject4.put("action", obj);
                    } else {
                        if (linkedHashSet2.contains(strOptString6)) {
                            p۰۴۵m2.j.c(strOptString7);
                            if (!p۰۷۱u2.g.H(strOptString7)) {
                            }
                            jSONObjectOptJSONObject4.remove("outbound");
                            obj = "reject";
                            jSONObjectOptJSONObject4.put("action", obj);
                        }
                        if (linkedHashSet.contains(strOptString6)) {
                            jSONObjectOptJSONObject4.remove("outbound");
                        } else {
                            jSONObjectOptJSONObject4.remove("outbound");
                        }
                    }
                }
            }
        }
        String strOptString8 = jSONObjectOptJSONObject3.optString("final");
        if (linkedHashSet.contains(strOptString8) || linkedHashSet2.contains(strOptString8)) {
            if (strOptString != null) {
                jSONObjectOptJSONObject3.put("final", strOptString);
            } else {
                jSONObjectOptJSONObject3.remove("final");
            }
        }
    }

    public static final void G0(ArrayList arrayList, String str) {
        arrayList.add("    network: ".concat(str));
    }

    public static String H(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!x(jSONObject)) {
                return str;
            }
            D(jSONObject);
            G(jSONObject);
            E(jSONObject);
            return jSONObject.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static JSONObject H0(int i3, boolean z3, boolean z4, String str, boolean z5) throws JSONException {
        JSONArray jSONArrayPut = new JSONArray().put("172.19.0.1/30");
        if (z5) {
            jSONArrayPut.put("fdfe:dcba:9876::1/126");
        }
        JSONObject jSONObjectPut = A.k.n("type", "tun", "tag", "tun-in").put("address", jSONArrayPut).put("mtu", H1.n.a(i3)).put("auto_route", z3).put("strict_route", z4).put("stack", str);
        p۰۴۵m2.j.e(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public static String I(Context context) {
        Object objS;
        p۰۴۵m2.j.f(context, "context");
        try {
            File file = new File(context.getFilesDir(), "core-versions");
            file.mkdirs();
            File file2 = new File(file, "mihomo-version.txt");
            if (!file2.isFile()) {
                return null;
            }
            String string = p۰۷۱u2.g.d0(p۰۳۴j2.k.T(file2)).toString();
            int length = string.length();
            objS = string;
            if (length <= 0) {
                objS = null;
            }
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return (String) (objS instanceof Y1.i ? null : objS);
    }

    public static EnumC۰۲۵۸c I0(String str, String str2) {
        ArrayList arrayListD0 = d0(str);
        if (arrayListD0 == null) {
            return EnumC۰۲۵۸c.f۳۶۷۷j;
        }
        ArrayList arrayListD1 = d0(str2);
        if (arrayListD1 == null) {
            return EnumC۰۲۵۸c.f۳۶۷۷j;
        }
        int iMax = Math.max(arrayListD0.size(), arrayListD1.size());
        int i3 = 0;
        while (i3 < iMax) {
            int iIntValue = ((Number) ((i3 < 0 || i3 >= arrayListD0.size()) ? 0 : arrayListD0.get(i3))).intValue();
            int iIntValue2 = ((Number) ((i3 < 0 || i3 >= arrayListD1.size()) ? 0 : arrayListD1.get(i3))).intValue();
            if (iIntValue2 > iIntValue) {
                return EnumC۰۲۵۸c.f۳۶۷۶i;
            }
            if (iIntValue2 < iIntValue) {
                return EnumC۰۲۵۸c.f۳۶۷۵h;
            }
            i3++;
        }
        return EnumC۰۲۵۸c.f۳۶۷۵h;
    }

    public static JSONObject J(int i3, String str, String str2, boolean z3) throws JSONException {
        JSONObject jSONObjectPut = A.k.n("type", "mixed", "tag", "mixed-in").put("listen", z3 ? "0.0.0.0" : "127.0.0.1").put("listen_port", i3);
        if ((!p۰۷۱u2.g.H(str)) && (!p۰۷۱u2.g.H(str2))) {
            jSONObjectPut.put("users", new JSONArray().put(new JSONObject().put("username", str).put("password", str2)));
        }
        p۰۴۵m2.j.c(jSONObjectPut);
        return jSONObjectPut;
    }

    public static A1 J0(int i3, String str, String str2) {
        boolean z3;
        HttpURLConnection httpURLConnection;
        A1 z1Var;
        p۰۴۵m2.j.f(str, "username");
        p۰۴۵m2.j.f(str2, "password");
        if (1 > i3 || i3 >= 65536) {
            return new y1("no local proxy port to verify through");
        }
        Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("127.0.0.1", i3));
        if (str.length() > 0) {
            try {
                Authenticator.setDefault(new B1(i3, str, str2));
                z3 = true;
            } catch (Throwable unused) {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        try {
            httpURLConnection = (HttpURLConnection) f۳۴۲۶a.invoke("https://cp.cloudflare.com/generate_204", proxy);
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("GET");
                if (str.length() > 0) {
                    byte[] bytes = (str + ":" + str2).getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
                    p۰۴۵m2.j.e(bytes, "getBytes(...)");
                    httpURLConnection.setRequestProperty("Proxy-Authorization", "Basic ".concat(b(bytes)));
                }
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        try {
                            Y0.d.J(inputStream);
                            X.d.q(inputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                X.d.q(inputStream, th);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    Y0.d.s(th3);
                }
                if (responseCode == 200 || responseCode == 204) {
                    z1Var = new z1(responseCode);
                } else {
                    z1Var = new y1("connectivity check answered HTTP " + responseCode);
                }
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    Y0.d.s(th4);
                }
                if (!z3) {
                    return z1Var;
                }
                Authenticator.setDefault(null);
                return z1Var;
            } catch (Throwable th5) {
                th = th5;
                try {
                    String message = th.getMessage();
                    if (message == null) {
                        message = th.getClass().getSimpleName();
                    } else {
                        if (!(!p۰۷۱u2.g.H(message))) {
                            message = null;
                        }
                        if (message == null) {
                            message = th.getClass().getSimpleName();
                        }
                    }
                    return new y1(message);
                } finally {
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable th6) {
                            Y0.d.s(th6);
                        }
                    }
                    if (z3) {
                        Authenticator.setDefault(null);
                    }
                }
            }
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
        }
    }

    public static String K() {
        String string = UUID.randomUUID().toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static final void K0(ArrayList arrayList, String str, String str2) {
        arrayList.add("    " + str + ": " + str2);
    }

    public static String L(Map map, String str) {
        String str2 = (String) map.get(str);
        if (str2 == null) {
            return null;
        }
        try {
            return URLDecoder.decode(str2, "UTF-8");
        } catch (Exception unused) {
            return str2;
        }
    }

    public static void L0(Context context, Thread thread, Throwable th) {
        Object objS;
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            objS = packageInfo.versionName + " (" + packageInfo.getLongVersionCode() + ")";
        } catch (Throwable th2) {
            objS = Y0.d.s(th2);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        String str = (String) objS;
        if (str == null) {
            str = "unknown";
        }
        String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.US).format(new Date());
        StringBuilder sb = new StringBuilder("NightLineNG crash\nTime: ");
        sb.append(str2);
        sb.append("\nApp: ");
        sb.append(str);
        sb.append('\n');
        if (f۳۴۲۹d.length() > 0) {
            sb.append("Process: ");
            sb.append(f۳۴۲۹d);
            sb.append('\n');
        }
        sb.append("Thread: ");
        sb.append(thread.getName());
        sb.append("\n\n");
        sb.append(p۰۷۱u2.g.c0(65536, string));
        String string2 = sb.toString();
        p۰۴۵m2.j.e(string2, "toString(...)");
        File file = new File(context.getFilesDir(), "crash");
        file.mkdirs();
        p۰۳۴j2.k.U(new File(file, "last_crash.txt"), string2);
    }

    public static String M(Map map, String str) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            return h0(str2);
        }
        return null;
    }

    public static C۰۲۹۰m1 N(String str) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        p۰۴۵m2.j.f(str, "link");
        String string = p۰۷۱u2.g.d0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
        try {
            if (p۰۷۱u2.n.u(lowerCase, "vless://", false)) {
                String strSubstring4 = string.substring(8);
                p۰۴۵m2.j.e(strSubstring4, "substring(...)");
                return e0(strSubstring4);
            }
            if (p۰۷۱u2.n.u(lowerCase, "trojan://", false)) {
                String strSubstring5 = string.substring(9);
                p۰۴۵m2.j.e(strSubstring5, "substring(...)");
                return b0(strSubstring5);
            }
            if (p۰۷۱u2.n.u(lowerCase, "vmess://", false)) {
                String strSubstring6 = string.substring(8);
                p۰۴۵m2.j.e(strSubstring6, "substring(...)");
                return f0(strSubstring6);
            }
            if (p۰۷۱u2.n.u(lowerCase, "ss://", false)) {
                String strSubstring7 = string.substring(5);
                p۰۴۵m2.j.e(strSubstring7, "substring(...)");
                return X(strSubstring7);
            }
            if (p۰۷۱u2.n.u(lowerCase, "hysteria2://", false)) {
                strSubstring3 = string.substring(12);
            } else {
                if (!p۰۷۱u2.n.u(lowerCase, "hy2://", false)) {
                    if (p۰۷۱u2.n.u(lowerCase, "tuic://", false)) {
                        String strSubstring8 = string.substring(7);
                        p۰۴۵m2.j.e(strSubstring8, "substring(...)");
                        return c0(strSubstring8);
                    }
                    if (p۰۷۱u2.n.u(lowerCase, "wireguard://", false)) {
                        strSubstring2 = string.substring(12);
                    } else {
                        if (!p۰۷۱u2.n.u(lowerCase, "wg://", false)) {
                            if (p۰۷۱u2.n.u(lowerCase, "aether://", false)) {
                                return p۰۳۶k0.c.r0(string);
                            }
                            if (p۰۷۱u2.n.u(lowerCase, "anytls://", false)) {
                                String strSubstring9 = string.substring(9);
                                p۰۴۵m2.j.e(strSubstring9, "substring(...)");
                                return O(strSubstring9);
                            }
                            if (p۰۷۱u2.n.u(lowerCase, "ssh://", false)) {
                                String strSubstring10 = string.substring(6);
                                p۰۴۵m2.j.e(strSubstring10, "substring(...)");
                                return Z(strSubstring10);
                            }
                            if (p۰۷۱u2.n.u(lowerCase, "socks5://", false)) {
                                strSubstring = string.substring(9);
                            } else {
                                if (!p۰۷۱u2.n.u(lowerCase, "socks://", false)) {
                                    if (p۰۷۱u2.n.u(lowerCase, "https://", false)) {
                                        String strSubstring11 = string.substring(8);
                                        p۰۴۵m2.j.e(strSubstring11, "substring(...)");
                                        return R(strSubstring11, true);
                                    }
                                    if (!p۰۷۱u2.n.u(lowerCase, "http://", false)) {
                                        return null;
                                    }
                                    String strSubstring12 = string.substring(7);
                                    p۰۴۵m2.j.e(strSubstring12, "substring(...)");
                                    return R(strSubstring12, false);
                                }
                                strSubstring = string.substring(8);
                            }
                            p۰۴۵m2.j.e(strSubstring, "substring(...)");
                            return Y(strSubstring);
                        }
                        strSubstring2 = string.substring(5);
                    }
                    p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                    return g0(strSubstring2);
                }
                strSubstring3 = string.substring(6);
            }
            p۰۴۵m2.j.e(strSubstring3, "substring(...)");
            return S(strSubstring3);
        } catch (Exception unused) {
            return null;
        }
    }

    public static C۰۲۹۰m1 O(String str) throws IOException {
        C۰۳۰۴r1 r3 = z0(str);
        if (r3 == null) {
            return null;
        }
        String strH0 = h0(r3.f۳۸۹۷a);
        if (strH0.length() == 0) {
            return null;
        }
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "ANYTLS");
        }
        String str2 = strP;
        Map map = r3.f۳۹۰۰d;
        String strL = L(map, "sni");
        String str3 = (strL == null && (strL = L(map, "peer")) == null) ? "" : strL;
        String strL2 = L(map, "fp");
        String str4 = strL2 == null ? "" : strL2;
        String strL3 = L(map, "alpn");
        return new C۰۲۹۰m1(strK, str2, "ANYTLS", r3.f۳۸۹۸b, r3.f۳۸۹۹c, strH0, "tcp", "", null, str3, "tls", null, null, null, null, str4, strL3 == null ? "" : strL3, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -100096, -1, 4095);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x0237  */
    /* JADX WARN: Code duplicated, block: B:113:0x023d  */
    /* JADX WARN: Code duplicated, block: B:114:0x024a  */
    /* JADX WARN: Code duplicated, block: B:116:0x024e  */
    /* JADX WARN: Code duplicated, block: B:181:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:195:0x073d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[PHI: r81 r82
  0x005d: PHI (r81v2 java.util.Iterator) = 
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v0 java.util.Iterator)
  (r81v3 java.util.Iterator)
 binds: [B:145:0x02f6, B:268:0x09ba, B:197:0x07ef, B:193:0x0739, B:183:0x06a8, B:179:0x05fb, B:175:0x0544, B:172:0x053a, B:164:0x047c, B:160:0x03c9, B:157:0x03bf, B:152:0x032c, B:148:0x0301, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]
  0x005d: PHI (r82v2 java.util.ArrayList) = 
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v0 java.util.ArrayList)
  (r82v3 java.util.ArrayList)
 binds: [B:145:0x02f6, B:268:0x09ba, B:197:0x07ef, B:193:0x0739, B:183:0x06a8, B:179:0x05fb, B:175:0x0544, B:172:0x053a, B:164:0x047c, B:160:0x03c9, B:157:0x03bf, B:152:0x032c, B:148:0x0301, B:24:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0153  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Multi-variable type inference failed */
    public static List P(String str) {
        int iIntValue;
        Iterator it;
        String str2;
        String string;
        boolean zA;
        Set setEntrySet;
        Object next;
        Object value;
        ArrayList arrayList;
        String strK0;
        C۰۲۹۰m1 r3;
        Object obj;
        String strK1;
        C۰۲۹۰m1 r23;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i3;
        String str9;
        String strG;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        boolean z3;
        String str22;
        String str23;
        boolean z4;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        int i4;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        boolean z5;
        String str37;
        String str38;
        String str39;
        int i5;
        Z1.w wVar = Z1.w.f۶۸۷۷h;
        try {
            B.X x3 = new B.X();
            x3.f۲۳۱h = new F2.n(18);
            Object objD = new H2.e(new K2.i(x3)).d(str);
            Map map = objD instanceof Map ? (Map) objD : null;
            if (map == null) {
                return wVar;
            }
            Object obj2 = map.get("proxies");
            List list = obj2 instanceof List ? (List) obj2 : null;
            if (list == null) {
                return wVar;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Map map2 = next2 instanceof Map ? (Map) next2 : null;
                if (map2 != null) {
                    String strG2 = g(map2, "name");
                    String lowerCase = g(map2, "type").toLowerCase(Locale.ROOT);
                    p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
                    p۰۴۵m2.u uVar = new p۰۴۵m2.u();
                    uVar.f۹۳۱۲h = g(map2, "server");
                    p۰۴۵m2.s sVar = new p۰۴۵m2.s();
                    Object obj3 = map2.get("port");
                    Number number = obj3 instanceof Number ? (Number) obj3 : null;
                    if (number != null) {
                        iIntValue = number.intValue();
                    } else {
                        Integer numW = p۰۷۱u2.n.w(g(map2, "port"));
                        if (numW != null) {
                            iIntValue = numW.intValue();
                        } else {
                            arrayList = arrayList2;
                            it = it2;
                        }
                        r3 = null;
                    }
                    sVar.f۹۳۱۰h = iIntValue;
                    if (!p۰۷۱u2.g.H(strG2) && !p۰۷۱u2.g.H(lowerCase) && !p۰۷۱u2.g.H((CharSequence) uVar.f۹۳۱۲h)) {
                        List listS = Z1.o.S(strG2, lowerCase, uVar.f۹۳۱۲h);
                        if (!listS.isEmpty()) {
                            Iterator it3 = listS.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    String str40 = (String) it3.next();
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 < str40.length()) {
                                            if (p۰۴۵m2.j.g(str40.charAt(i6), 32) < 0) {
                                                arrayList = arrayList2;
                                                it = it2;
                                                r3 = null;
                                            } else {
                                                i6++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        p۰۴۵m2.u uVar2 = new p۰۴۵m2.u();
                        uVar2.f۹۳۱۲h = "tcp";
                        p۰۴۵m2.u uVar3 = new p۰۴۵m2.u();
                        String str41 = "";
                        uVar3.f۹۳۱۲h = "";
                        p۰۴۵m2.u uVar4 = new p۰۴۵m2.u();
                        uVar4.f۹۳۱۲h = "";
                        String lowerCase2 = g(map2, "network").toLowerCase(Locale.ROOT);
                        p۰۴۵m2.j.e(lowerCase2, "toLowerCase(...)");
                        it = it2;
                        String str42 = "host";
                        switch (lowerCase2) {
                            case "ws":
                                uVar2.f۹۳۱۲h = "ws";
                                Map mapH = h(map2, "ws-opts");
                                uVar3.f۹۳۱۲h = i(mapH, "path");
                                Object obj4 = mapH != null ? mapH.get("headers") : null;
                                Map map3 = obj4 instanceof Map ? (Map) obj4 : null;
                                if (map3 == null || (setEntrySet = map3.entrySet()) == null) {
                                    str2 = "";
                                } else {
                                    Iterator it4 = setEntrySet.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            next = it4.next();
                                            Object key = ((Map.Entry) next).getKey();
                                            if (key != null) {
                                                str2 = str41;
                                                String string2 = key.toString();
                                                if (string2 != null) {
                                                    str42 = str42;
                                                    if (string2.equalsIgnoreCase(str42)) {
                                                    }
                                                }
                                                str42 = str42;
                                                str41 = str2;
                                            } else {
                                                str2 = str41;
                                            }
                                            str42 = str42;
                                            str41 = str2;
                                        } else {
                                            str2 = str41;
                                            next = null;
                                        }
                                    }
                                    Map.Entry entry = (Map.Entry) next;
                                    if (entry != null && (value = entry.getValue()) != null) {
                                        string = value.toString();
                                    }
                                    if (string == null) {
                                        string = str2;
                                    }
                                    uVar4.f۹۳۱۲h = string;
                                    if (mapH != null) {
                                        zA = p۰۴۵m2.j.a(mapH.get("v2ray-http-upgrade"), Boolean.TRUE);
                                    } else {
                                        zA = false;
                                    }
                                    if (zA) {
                                        uVar2.f۹۳۱۲h = "httpupgrade";
                                    }
                                }
                                string = null;
                                if (string == null) {
                                    string = str2;
                                }
                                uVar4.f۹۳۱۲h = string;
                                if (mapH != null) {
                                    zA = p۰۴۵m2.j.a(mapH.get("v2ray-http-upgrade"), Boolean.TRUE);
                                } else {
                                    zA = false;
                                }
                                if (zA) {
                                    uVar2.f۹۳۱۲h = "httpupgrade";
                                }
                                break;
                            case "kcp":
                                uVar2.f۹۳۱۲h = "kcp";
                            case "grpc":
                                uVar2.f۹۳۱۲h = "grpc";
                                uVar3.f۹۳۱۲h = i(h(map2, "grpc-opts"), "grpc-service-name");
                            case "mkcp":
                                uVar2.f۹۳۱۲h = "kcp";
                            case "xhttp":
                                uVar2.f۹۳۱۲h = "xhttp";
                                Map mapH2 = h(map2, "xhttp-opts");
                                uVar3.f۹۳۱۲h = i(mapH2, "path");
                                uVar4.f۹۳۱۲h = i(mapH2, "host");
                            default:
                                str2 = "";
                                break;
                        }
                        Map mapH3 = h(map2, "reality-opts");
                        String str43 = mapH3 != null ? "reality" : j(map2) ? "tls" : str2;
                        String strI = i(mapH3, "public-key");
                        String strI2 = i(mapH3, "short-id");
                        String strG3 = g(map2, "servername", "sni");
                        String strG4 = g(map2, "client-fingerprint");
                        Object obj5 = map2.get("alpn");
                        arrayList = arrayList2;
                        if ((obj5 instanceof List ? (List) obj5 : null) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Iterator it5 = r6.iterator(); it5.hasNext(); it5 = it5) {
                                Object next3 = it5.next();
                                String string3 = next3 != null ? next3.toString() : null;
                                if (string3 != null) {
                                    arrayList3.add(string3);
                                }
                            }
                            strK0 = Z1.n.k0(arrayList3, ",", null, null, null, 62);
                        } else {
                            strK0 = null;
                        }
                        String str44 = strK0 == null ? str2 : strK0;
                        switch (lowerCase) {
                            case "anytls":
                                r3 = new C۰۲۹۰m1(K(), strG2, "ANYTLS", (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, g(map2, "password"), null, null, null, strG3, str43.length() == 0 ? "tls" : str43, null, null, null, null, null, str44, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -67136, -1, 4095);
                                break;
                            case "wireguard":
                                Object obj6 = map2.get("peers");
                                List list2 = obj6 instanceof List ? (List) obj6 : null;
                                Object objF0 = list2 != null ? Z1.n.f0(list2) : null;
                                Map map4 = objF0 instanceof Map ? (Map) objF0 : null;
                                if (map4 != null) {
                                    String strI3 = i(map4, "server");
                                    if (!(!p۰۷۱u2.g.H(strI3))) {
                                        strI3 = null;
                                    }
                                    if (strI3 != null) {
                                        uVar.f۹۳۱۲h = strI3;
                                    }
                                    Object obj7 = map4.get("port");
                                    Number number2 = obj7 instanceof Number ? (Number) obj7 : null;
                                    if (number2 != null) {
                                        sVar.f۹۳۱۰h = number2.intValue();
                                    }
                                }
                                String strI4 = i(map4, "public-key");
                                if (p۰۷۱u2.g.H(strI4)) {
                                    strI4 = g(map2, "public-key");
                                }
                                String str45 = strI4;
                                if (map4 == null || (obj = map4.get("reserved")) == null) {
                                    obj = map2.get("reserved");
                                }
                                List list3 = obj instanceof List ? (List) obj : null;
                                if (list3 != null) {
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj8 : list3) {
                                        Number number3 = obj8 instanceof Number ? (Number) obj8 : null;
                                        Integer numValueOf = number3 != null ? Integer.valueOf(number3.intValue()) : null;
                                        if (numValueOf != null) {
                                            arrayList4.add(numValueOf);
                                        }
                                    }
                                    strK1 = Z1.n.k0(arrayList4, ",", null, null, null, 62);
                                } else {
                                    strK1 = null;
                                }
                                String str46 = strK1 == null ? str2 : strK1;
                                List listS2 = Z1.o.S(g(map2, "ip"), g(map2, "ipv6"));
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj9 : listS2) {
                                    if (!p۰۷۱u2.g.H((String) obj9)) {
                                        arrayList5.add(obj9);
                                    }
                                }
                                String strK2 = Z1.n.k0(arrayList5, ", ", null, null, null, 62);
                                String strK = K();
                                String str47 = (String) uVar.f۹۳۱۲h;
                                int i7 = sVar.f۹۳۱۰h;
                                String strG5 = g(map2, "private-key");
                                String strG6 = g(map2, "private-key");
                                Object obj10 = map2.get("mtu");
                                Number number4 = obj10 instanceof Number ? (Number) obj10 : null;
                                r3 = new C۰۲۹۰m1(strK, strG2, "WIREGUARD", str47, i7, strG5, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, strG6, str45, strK2, str46, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, number4 != null ? number4.intValue() : 0, null, -2013265984, -1, 3071);
                                break;
                            case "socks5":
                                r3 = new C۰۲۹۰m1(K(), strG2, "SOCKS", (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, g(map2, "password"), null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, null, null, g(map2, "username"), null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -33554496, -1, 4095);
                                break;
                            case "trojan":
                                r23 = f(uVar, sVar, uVar2, uVar3, uVar4, strG2, strG3, str43, strI, strI2, strG4, str44, "TROJAN", g(map2, "password"));
                                str3 = str43.length() == 0 ? "tls" : str43;
                                str4 = null;
                                str5 = null;
                                str6 = null;
                                str7 = null;
                                str8 = null;
                                i3 = 0;
                                str9 = null;
                                strG = null;
                                str10 = null;
                                str11 = null;
                                str12 = null;
                                str13 = null;
                                str14 = null;
                                str15 = null;
                                str16 = null;
                                str17 = null;
                                str18 = null;
                                str19 = null;
                                str20 = null;
                                str21 = null;
                                z3 = false;
                                str22 = null;
                                str23 = null;
                                z4 = false;
                                str24 = null;
                                str25 = null;
                                str26 = null;
                                str27 = null;
                                str28 = null;
                                str29 = null;
                                i4 = 0;
                                str30 = null;
                                str31 = null;
                                str32 = null;
                                str33 = null;
                                str34 = null;
                                str35 = null;
                                str36 = null;
                                z5 = false;
                                str37 = null;
                                str38 = null;
                                str39 = null;
                                i5 = -1025;
                                r3 = C۰۲۹۰m1.a(r23, str6, str7, str8, i3, str9, str3, strG, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, z3, str22, str23, z4, str24, str25, str26, str27, str28, str29, i4, str30, str31, str32, str33, str34, str35, str36, z5, str37, str38, str39, str4, str5, i5, -1, 4095);
                                break;
                            case "hysteria2":
                                r3 = new C۰۲۹۰m1(K(), strG2, "HYSTERIA2", (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, g(map2, "password"), null, null, null, strG3, null, null, null, null, null, null, str44, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -66112, -1, 4095);
                                break;
                            case "ss":
                                r3 = new C۰۲۹۰m1(K(), strG2, "SHADOWSOCKS", (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, g(map2, "password"), null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, g(map2, "cipher"), null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -8388672, -1, 4095);
                                break;
                            case "hy2":
                                r3 = new C۰۲۹۰m1(K(), strG2, "HYSTERIA2", (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, g(map2, "password"), null, null, null, strG3, null, null, null, null, null, null, str44, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -66112, -1, 4095);
                                break;
                            case "http":
                                r3 = new C۰۲۹۰m1(K(), strG2, "HTTP", (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, g(map2, "password"), null, null, null, strG3, j(map2) ? "tls" : str2, null, null, null, null, null, null, null, null, false, 0, null, null, null, null, g(map2, "username"), null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -33556032, -1, 4095);
                                break;
                            case "tuic":
                                r3 = new C۰۲۹۰m1(K(), strG2, "TUIC", (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, g(map2, "uuid"), null, null, null, strG3, null, null, null, null, null, null, str44, null, null, false, 0, null, null, null, g(map2, "password"), null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -16843328, -1, 4095);
                                break;
                            case "socks":
                                r3 = new C۰۲۹۰m1(K(), strG2, "SOCKS", (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, g(map2, "password"), null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, null, null, g(map2, "username"), null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -33554496, -1, 4095);
                                break;
                            case "vless":
                                r23 = f(uVar, sVar, uVar2, uVar3, uVar4, strG2, strG3, str43, strI, strI2, strG4, str44, "VLESS", g(map2, "uuid"));
                                strG = g(map2, "flow");
                                str4 = null;
                                str5 = null;
                                str6 = null;
                                str7 = null;
                                str8 = null;
                                i3 = 0;
                                str9 = null;
                                str3 = null;
                                str10 = null;
                                str11 = null;
                                str12 = null;
                                str13 = null;
                                str14 = null;
                                str15 = null;
                                str16 = null;
                                str17 = null;
                                str18 = null;
                                str19 = null;
                                str20 = null;
                                str21 = null;
                                z3 = false;
                                str22 = null;
                                str23 = null;
                                z4 = false;
                                str24 = null;
                                str25 = null;
                                str26 = null;
                                str27 = null;
                                str28 = null;
                                str29 = null;
                                i4 = 0;
                                str30 = null;
                                str31 = null;
                                str32 = null;
                                str33 = null;
                                str34 = null;
                                str35 = null;
                                str36 = null;
                                z5 = false;
                                str37 = null;
                                str38 = null;
                                str39 = null;
                                i5 = -16385;
                                r3 = C۰۲۹۰m1.a(r23, str6, str7, str8, i3, str9, str3, strG, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, z3, str22, str23, z4, str24, str25, str26, str27, str28, str29, i4, str30, str31, str32, str33, str34, str35, str36, z5, str37, str38, str39, str4, str5, i5, -1, 4095);
                                break;
                            case "vmess":
                                r3 = f(uVar, sVar, uVar2, uVar3, uVar4, strG2, strG3, str43, strI, strI2, strG4, str44, "VMESS", g(map2, "uuid"));
                                break;
                            default:
                                r3 = null;
                                break;
                        }
                    } else {
                        arrayList = arrayList2;
                        it = it2;
                        r3 = null;
                    }
                } else {
                    arrayList = arrayList2;
                    it = it2;
                    r3 = null;
                }
                ArrayList arrayList6 = arrayList;
                if (r3 != null) {
                    arrayList6.add(r3);
                }
                arrayList2 = arrayList6;
                it2 = it;
            }
            return arrayList2;
        } catch (Exception unused) {
            return wVar;
        }
    }

    public static Y1.g Q(String str) {
        String strSubstring;
        int i3;
        if (p۰۷۱u2.n.u(str, "[", false)) {
            int iE = p۰۷۱u2.g.E(str, ']', 0, false, 6);
            if (iE >= 0) {
                int i4 = iE + 1;
                Character chValueOf = (i4 < 0 || i4 >= str.length()) ? null : Character.valueOf(str.charAt(i4));
                if (chValueOf != null && chValueOf.charValue() == ':') {
                    strSubstring = str.substring(1, iE);
                    p۰۴۵m2.j.e(strSubstring, "substring(...)");
                    i3 = iE + 2;
                }
            }
            return null;
        }
        int I3 = p۰۷۱u2.g.I(str, ':');
        if (I3 < 0) {
            return null;
        }
        strSubstring = str.substring(0, I3);
        p۰۴۵m2.j.e(strSubstring, "substring(...)");
        i3 = I3 + 1;
        String strSubstring2 = str.substring(i3);
        p۰۴۵m2.j.e(strSubstring2, "substring(...)");
        Integer numW = p۰۷۱u2.n.w(strSubstring2);
        if (numW != null) {
            int iIntValue = numW.intValue();
            if (strSubstring.length() != 0 && 1 <= iIntValue && iIntValue < 65536) {
                return new Y1.g(strSubstring, numW);
            }
        }
        return null;
    }

    public static C۰۲۹۰m1 R(String str, boolean z3) throws IOException {
        C۰۳۰۴r1 r3 = y0(str);
        if (r3 == null) {
            return null;
        }
        Y1.g gVarK0 = k0(r3.f۳۸۹۷a);
        String str2 = (String) gVarK0.f۶۷۶۱h;
        String str3 = (String) gVarK0.f۶۷۶۲i;
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "HTTP");
        }
        String str4 = strP;
        String str5 = r3.f۳۸۹۸b;
        return new C۰۲۹۰m1(strK, str4, "HTTP", str5, r3.f۳۸۹۹c, str3, "tcp", "", null, z3 ? str5 : "", z3 ? "tls" : "none", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, str2, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -33556224, -1, 4095);
    }

    public static C۰۲۹۰m1 S(String str) throws IOException {
        C۰۳۰۴r1 r3 = z0(str);
        if (r3 == null) {
            return null;
        }
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "HYSTERIA2");
        }
        String str2 = strP;
        String strH0 = h0(r3.f۳۸۹۷a);
        String strL = L(r3.f۳۹۰۰d, "sni");
        if (strL == null) {
            strL = "";
        }
        return new C۰۲۹۰m1(strK, str2, "HYSTERIA2", r3.f۳۸۹۸b, r3.f۳۸۹۹c, strH0, "udp", "", null, strL, "tls", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -1792, -1, 4095);
    }

    public static ArrayList T(String str) {
        List listK = p۰۷۱u2.g.K(str);
        ArrayList arrayList = new ArrayList(Z1.p.W(listK));
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(p۰۷۱u2.g.h0(p۰۷۱u2.g.d0((String) it.next()).toString(), 65279));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List listZ0 = Z1.n.z0(new LinkedHashSet(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listZ0.iterator();
        while (it2.hasNext()) {
            C۰۲۹۰m1 r3 = N((String) it2.next());
            if (r3 != null) {
                arrayList3.add(r3);
            }
        }
        return arrayList3;
    }

    public static Map U(String str) throws IOException {
        if (str.length() == 0) {
            return Z1.x.f۶۸۷۸h;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : p۰۷۱u2.g.S(str, new char[]{'&'}, 0, 6)) {
            if (str2.length() != 0) {
                int iE = p۰۷۱u2.g.E(str2, '=', 0, false, 6);
                if (iE < 0) {
                    linkedHashMap.put(h0(str2), "");
                } else {
                    String strSubstring = str2.substring(0, iE);
                    p۰۴۵m2.j.e(strSubstring, "substring(...)");
                    String strH0 = h0(strSubstring);
                    String strSubstring2 = str2.substring(iE + 1);
                    p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                    linkedHashMap.put(strH0, strSubstring2);
                }
            }
        }
        return linkedHashMap;
    }

    public static List V(String str) {
        Z1.w wVar = Z1.w.f۶۸۷۷h;
        try {
            if (p۰۷۱u2.n.u(str, "[", false)) {
                JSONArray jSONArray = new JSONArray(str);
                p۰۶۰r2.d dVarP = X.k.P(0, jSONArray.length());
                ArrayList arrayList = new ArrayList();
                Iterator it = dVarP.iterator();
                while (((p۰۶۰r2.c) it).f۱۰۳۰۶j) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((Z1.C) it).a());
                    Z1.t.Y(arrayList, jSONObjectOptJSONObject != null ? W(jSONObjectOptJSONObject) : wVar);
                }
                return arrayList;
            }
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("inbounds") || jSONObject.has("outbounds")) {
                return W(jSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("singbox");
            if (jSONObjectOptJSONObject2 != null) {
                return W(jSONObjectOptJSONObject2);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("xray");
            if (jSONArrayOptJSONArray != null) {
                p۰۶۰r2.d dVarP2 = X.k.P(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = dVarP2.iterator();
                while (((p۰۶۰r2.c) it2).f۱۰۳۰۶j) {
                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(((Z1.C) it2).a());
                    Z1.t.Y(arrayList2, jSONObjectOptJSONObject3 != null ? W(jSONObjectOptJSONObject3) : wVar);
                }
                return arrayList2;
            }
            List listS = Z1.o.S("vless", "trojan");
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = listS.iterator();
            while (it3.hasNext()) {
                String strOptString = jSONObject.optString((String) it3.next());
                p۰۴۵m2.j.c(strOptString);
                if (!(!p۰۷۱u2.g.H(strOptString))) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    arrayList3.add(strOptString);
                }
            }
            if (!(!arrayList3.isEmpty())) {
                return wVar;
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                C۰۲۹۰m1 r3 = N((String) it4.next());
                if (r3 != null) {
                    arrayList4.add(r3);
                }
            }
            return arrayList4;
        } catch (Exception unused) {
            return wVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:114:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f7 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:119:0x0301  */
    /* JADX WARN: Code duplicated, block: B:122:0x030a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0329  */
    /* JADX WARN: Code duplicated, block: B:127:0x0338  */
    /* JADX WARN: Code duplicated, block: B:128:0x0358  */
    /* JADX WARN: Code duplicated, block: B:131:0x0363  */
    /* JADX WARN: Code duplicated, block: B:135:0x038a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0396 A[PHI: r6 r8
  0x0396: PHI (r6v25 java.lang.String) = 
  (r6v18 java.lang.String)
  (r6v19 java.lang.String)
  (r6v21 java.lang.String)
  (r6v22 java.lang.String)
  (r6v23 java.lang.String)
  (r6v24 java.lang.String)
  (r6v26 java.lang.String)
 binds: [B:161:0x0459, B:157:0x0441, B:152:0x041b, B:148:0x03f0, B:144:0x03d3, B:140:0x03b6, B:136:0x0394] A[DONT_GENERATE, DONT_INLINE]
  0x0396: PHI (r8v18 java.lang.String) = 
  (r8v11 java.lang.String)
  (r8v12 java.lang.String)
  (r8v14 java.lang.String)
  (r8v15 java.lang.String)
  (r8v16 java.lang.String)
  (r8v17 java.lang.String)
  (r8v19 java.lang.String)
 binds: [B:161:0x0459, B:157:0x0441, B:152:0x041b, B:148:0x03f0, B:144:0x03d3, B:140:0x03b6, B:136:0x0394] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x039c  */
    /* JADX WARN: Code duplicated, block: B:139:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:142:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:147:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:150:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:151:0x0411  */
    /* JADX WARN: Code duplicated, block: B:154:0x041e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0437  */
    /* JADX WARN: Code duplicated, block: B:159:0x0445  */
    /* JADX WARN: Code duplicated, block: B:160:0x044f  */
    /* JADX WARN: Code duplicated, block: B:163:0x045d  */
    /* JADX WARN: Code duplicated, block: B:165:0x046b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0492  */
    /* JADX WARN: Code duplicated, block: B:170:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:171:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:173:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:177:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:178:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:181:0x0507  */
    /* JADX WARN: Code duplicated, block: B:182:0x050a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0514  */
    /* JADX WARN: Code duplicated, block: B:187:0x051c  */
    /* JADX WARN: Code duplicated, block: B:189:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:190:0x05da  */
    /* JADX WARN: Code duplicated, block: B:193:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:331:0x04d7 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x02cf, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [boolean, int] */
    public static List W(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        JSONArray jSONArrayOptJSONArray;
        int iOptInt;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        int i3;
        int i4;
        JSONObject jSONObjectOptJSONObject;
        int iOptInt2;
        Object objOptString;
        Object objOptString2;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        ArrayList arrayList;
        C۰۲۹۰m1 r9;
        String str20;
        String str21;
        C۰۲۹۰m1 r3;
        String str22;
        String str23;
        String str24;
        String str25;
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject3;
        String str26;
        String strOptString3;
        String str27;
        C۰۳۰۷s1 r4;
        String strOptString4;
        ?? r11;
        int i5;
        ArrayList arrayList2;
        Iterator it;
        String str28;
        String strOptString5;
        String str29;
        String str30;
        String str31;
        String str32;
        int iE;
        Y1.g gVar;
        String strOptString6;
        String str33;
        String str34;
        String str35;
        p۰۴۱l2.c cVar;
        String strOptString7;
        p۰۴۱l2.c cVar2;
        String strOptString8;
        String str36;
        String str37;
        String strK0;
        ArrayList arrayList3;
        boolean zHas = jSONObject.has("inbounds");
        Z1.w wVar = Z1.w.f۶۸۷۷h;
        if (!zHas || !jSONObject.has("outbounds")) {
            return wVar;
        }
        if (!jSONObject.has("routing") && !jSONObject.has("route")) {
            return wVar;
        }
        String str38 = "uuid";
        String str39 = ":";
        String str40 = " ";
        String str41 = "server_port";
        String str42 = "server";
        Object objOptString3 = null;
        String str43 = "urltest";
        String str44 = "selector";
        String str45 = "direct";
        String str46 = "dns";
        String str47 = "block";
        String str48 = "type";
        if (x(jSONObject)) {
            ArrayList arrayList4 = new ArrayList();
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("outbounds");
            if (jSONArrayOptJSONArray4 != null) {
                int length = jSONArrayOptJSONArray4.length();
                String str49 = "password";
                int i6 = 0;
                while (i6 < length) {
                    int i7 = length;
                    final JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray4.optJSONObject(i6);
                    if (jSONObjectOptJSONObject4 == null) {
                        str41 = str41;
                        str43 = str43;
                        str45 = str45;
                        str47 = str47;
                        str46 = str46;
                        str20 = str38;
                        str40 = str40;
                        str44 = str44;
                        str42 = str42;
                        arrayList3 = arrayList4;
                        str49 = str49;
                        str21 = str39;
                    } else {
                        String strOptString9 = jSONObjectOptJSONObject4.optString("type");
                        p۰۴۵m2.j.e(strOptString9, "optString(...)");
                        String str50 = str38;
                        String lowerCase = strOptString9.toLowerCase(Locale.ROOT);
                        p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
                        if (Z1.H.X(str45, str47, str46, str44, str43).contains(lowerCase)) {
                            r3 = null;
                            str20 = str50;
                            str21 = str39;
                        } else {
                            String strOptString10 = jSONObjectOptJSONObject4.optString("detour");
                            p۰۴۵m2.j.e(strOptString10, "optString(...)");
                            if (!p۰۷۱u2.g.H(strOptString10)) {
                                r3 = null;
                            } else if (lowerCase.equals("wireguard")) {
                                r3 = x0(jSONObjectOptJSONObject4);
                            } else {
                                String strOptString11 = jSONObjectOptJSONObject4.optString(str42);
                                str42 = str42;
                                int iOptInt3 = jSONObjectOptJSONObject4.optInt(str41);
                                p۰۴۵m2.j.c(strOptString11);
                                str41 = str41;
                                if (!p۰۷۱u2.g.H(strOptString11) && 1 <= iOptInt3 && iOptInt3 < 65536) {
                                    str43 = str43;
                                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("tls");
                                    if (jSONObjectOptJSONObject5 != null) {
                                        str45 = str45;
                                        if (jSONObjectOptJSONObject5.optBoolean("enabled", true)) {
                                            String strOptString12 = jSONObjectOptJSONObject5.optString("server_name");
                                            JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject5.optJSONArray("alpn");
                                            str47 = str47;
                                            if (jSONArrayOptJSONArray5 != null) {
                                                p۰۶۰r2.d dVarP = X.k.P(0, jSONArrayOptJSONArray5.length());
                                                ArrayList arrayList5 = new ArrayList(Z1.p.W(dVarP));
                                                Iterator it2 = dVarP.iterator();
                                                while (((p۰۶۰r2.c) it2).f۱۰۳۰۶j) {
                                                    arrayList5.add(jSONArrayOptJSONArray5.optString(((Z1.C) it2).a()));
                                                }
                                                ArrayList arrayList6 = new ArrayList();
                                                for (Object obj : arrayList5) {
                                                    String str51 = (String) obj;
                                                    p۰۴۵m2.j.c(str51);
                                                    if (str51.length() > 0) {
                                                        arrayList6.add(obj);
                                                    }
                                                }
                                                strK0 = Z1.n.k0(arrayList6, ",", null, null, null, 62);
                                            } else {
                                                strK0 = "";
                                            }
                                            JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("utls");
                                            String strOptString13 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optString("fingerprint") : null;
                                            if (strOptString13 == null) {
                                                strOptString13 = "";
                                            }
                                            JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject5.optJSONObject("reality");
                                            if (jSONObjectOptJSONObject7 == null || !jSONObjectOptJSONObject7.optBoolean("enabled", false)) {
                                                str25 = strK0;
                                                str24 = strOptString13;
                                                strOptString = "";
                                                strOptString2 = strOptString;
                                                str23 = strOptString12;
                                                str22 = "tls";
                                            } else {
                                                strOptString = jSONObjectOptJSONObject7.optString("public_key");
                                                strOptString2 = jSONObjectOptJSONObject7.optString("short_id");
                                                str25 = strK0;
                                                str24 = strOptString13;
                                                str23 = strOptString12;
                                                str22 = "reality";
                                            }
                                        }
                                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject4.optJSONObject("transport");
                                        if (jSONObjectOptJSONObject3 == null && (strOptString8 = jSONObjectOptJSONObject3.optString("type")) != null) {
                                            int iHashCode = strOptString8.hashCode();
                                            str26 = "tcp";
                                            if (iHashCode == -1041340268) {
                                                str36 = "httpupgrade";
                                                if (strOptString8.equals("httpupgrade")) {
                                                    String strOptString14 = jSONObjectOptJSONObject3.optString("host");
                                                    String strOptString15 = jSONObjectOptJSONObject3.optString("path");
                                                    str37 = p۰۷۱u2.g.H(strOptString15) ? "/" : strOptString15;
                                                    str27 = strOptString14;
                                                    str26 = str36;
                                                    strOptString3 = str37;
                                                }
                                            } else if (iHashCode == 3804) {
                                                str36 = "ws";
                                                if (strOptString8.equals("ws")) {
                                                    String strOptString16 = jSONObjectOptJSONObject3.optString("path");
                                                    str37 = p۰۷۱u2.g.H(strOptString16) ? "/" : strOptString16;
                                                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject3.optJSONObject("headers");
                                                    if (jSONObjectOptJSONObject8 != null) {
                                                        String strOptString17 = jSONObjectOptJSONObject8.optString("Host");
                                                        if (p۰۷۱u2.g.H(strOptString17)) {
                                                            strOptString17 = jSONObjectOptJSONObject8.optString("host");
                                                        }
                                                        str27 = strOptString17;
                                                        str26 = str36;
                                                    } else {
                                                        str26 = "ws";
                                                        str27 = "";
                                                    }
                                                    strOptString3 = str37;
                                                }
                                            } else if (iHashCode == 3181598 && strOptString8.equals("grpc")) {
                                                strOptString3 = jSONObjectOptJSONObject3.optString("service_name");
                                                str26 = "grpc";
                                                str27 = "";
                                            }
                                            r4 = new C۰۳۰۷s1(str22, str23, str24, str25, strOptString, strOptString2, str26, strOptString3, str27);
                                            strOptString4 = jSONObjectOptJSONObject4.optString("tag");
                                            if (p۰۷۱u2.g.H(strOptString4)) {
                                                String upperCase = lowerCase.toUpperCase(Locale.ROOT);
                                                p۰۴۵m2.j.e(upperCase, "toUpperCase(...)");
                                                strOptString4 = upperCase + str40 + strOptString11 + str39 + iOptInt3;
                                            }
                                            switch (lowerCase.hashCode()) {
                                                case -1972554789:
                                                    str40 = str40;
                                                    str49 = str49;
                                                    str20 = str50;
                                                    str21 = str39;
                                                    if (lowerCase.equals("shadowtls")) {
                                                        String strOptString18 = jSONObjectOptJSONObject4.optString(str49);
                                                        p۰۴۵m2.j.e(strOptString18, "optString(...)");
                                                        r3 = w0(strOptString4, strOptString11, iOptInt3, r4, "SHADOWTLS", strOptString18);
                                                        break;
                                                    }
                                                    break;
                                                case -1545420785:
                                                    str49 = str49;
                                                    str20 = str50;
                                                    if (!lowerCase.equals("shadowsocks")) {
                                                        str21 = str39;
                                                        str40 = str40;
                                                    } else if (p۰۷۱u2.n.p(jSONObjectOptJSONObject4.optString("plugin"), "shadow-tls")) {
                                                        String strOptString19 = jSONObjectOptJSONObject4.optString("plugin_opts");
                                                        p۰۴۵m2.j.e(strOptString19, "optString(...)");
                                                        str21 = str39;
                                                        r11 = 0;
                                                        i5 = 6;
                                                        List listS = p۰۷۱u2.g.S(strOptString19, new char[]{';'}, 0, 6);
                                                        arrayList2 = new ArrayList();
                                                        it = listS.iterator();
                                                        while (it.hasNext()) {
                                                            Iterator it3 = it;
                                                            str32 = (String) it.next();
                                                            String str52 = str40;
                                                            iE = p۰۷۱u2.g.E(str32, '=', r11, r11, i5);
                                                            if (iE < 0) {
                                                                gVar = null;
                                                            } else {
                                                                String strSubstring = str32.substring(r11, iE);
                                                                p۰۴۵m2.j.e(strSubstring, "substring(...)");
                                                                String string = p۰۷۱u2.g.d0(strSubstring).toString();
                                                                String strSubstring2 = str32.substring(iE + 1);
                                                                p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                                                                gVar = new Y1.g(string, p۰۷۱u2.g.d0(strSubstring2).toString());
                                                            }
                                                            if (gVar != null) {
                                                                arrayList2.add(gVar);
                                                            }
                                                            it = it3;
                                                            str40 = str52;
                                                            i5 = 6;
                                                            r11 = 0;
                                                        }
                                                        str40 = str40;
                                                        Map mapU = Z1.D.U(arrayList2);
                                                        String strK = K();
                                                        p۰۴۵m2.j.c(strOptString4);
                                                        str28 = (String) mapU.get(str49);
                                                        if (str28 == null) {
                                                            strOptString5 = jSONObjectOptJSONObject4.optString(str49);
                                                        } else {
                                                            strOptString5 = str28;
                                                        }
                                                        p۰۴۵m2.j.c(strOptString5);
                                                        str29 = (String) mapU.get("host");
                                                        if (str29 == null) {
                                                            str30 = strOptString11;
                                                        } else {
                                                            str30 = str29;
                                                        }
                                                        str31 = (String) mapU.get("host");
                                                        if (str31 == null) {
                                                            str31 = r4.f۳۹۱۱b;
                                                            if (p۰۷۱u2.g.H(str31)) {
                                                                str31 = strOptString11;
                                                            }
                                                        }
                                                        r3 = new C۰۲۹۰m1(strK, strOptString4, "SHADOWTLS", strOptString11, iOptInt3, strOptString5, "tcp", "", str30, str31, "tls", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -2048, -1, 4095);
                                                    } else {
                                                        str21 = str39;
                                                        str40 = str40;
                                                        String strOptString20 = jSONObjectOptJSONObject4.optString(str49);
                                                        p۰۴۵m2.j.e(strOptString20, "optString(...)");
                                                        final int i8 = 1;
                                                        r3 = v0(strOptString4, strOptString11, iOptInt3, r4, "SHADOWSOCKS", strOptString20, new p۰۴۱l2.c() { // from class: I1.q1
                                                            @Override // p۰۴۱l2.c
                                                            public final Object i(Object obj2) {
                                                                C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                                switch (i8) {
                                                                    case 0:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString21 = jSONObjectOptJSONObject4.optString("flow");
                                                                        p۰۴۵m2.j.e(strOptString21, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString21, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                    case 1:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString22 = jSONObjectOptJSONObject4.optString("method");
                                                                        p۰۴۵m2.j.e(strOptString22, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString22, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                    case 2:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString23 = jSONObjectOptJSONObject4.optString("password");
                                                                        p۰۴۵m2.j.e(strOptString23, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString23, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                    case 3:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString24 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString24, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString24, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    case 4:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString25 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString25, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString25, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    default:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString26 = jSONObjectOptJSONObject4.optString("user");
                                                                        p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString26, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                }
                                                            }
                                                        });
                                                    }
                                                    break;
                                                case -1412632689:
                                                    str49 = str49;
                                                    str20 = str50;
                                                    if (lowerCase.equals("anytls")) {
                                                        strOptString6 = jSONObjectOptJSONObject4.optString(str49);
                                                        p۰۴۵m2.j.e(strOptString6, "optString(...)");
                                                        str33 = "ANYTLS";
                                                        r3 = w0(strOptString4, strOptString11, iOptInt3, r4, str33, strOptString6);
                                                        str21 = str39;
                                                        str40 = str40;
                                                    }
                                                    str21 = str39;
                                                    str40 = str40;
                                                    break;
                                                case -865292602:
                                                    str49 = str49;
                                                    str20 = str50;
                                                    if (lowerCase.equals("trojan")) {
                                                        strOptString6 = jSONObjectOptJSONObject4.optString(str49);
                                                        p۰۴۵m2.j.e(strOptString6, "optString(...)");
                                                        str33 = "TROJAN";
                                                        r3 = w0(strOptString4, strOptString11, iOptInt3, r4, str33, strOptString6);
                                                        str21 = str39;
                                                        str40 = str40;
                                                    }
                                                    str21 = str39;
                                                    str40 = str40;
                                                    break;
                                                case -463551909:
                                                    str49 = str49;
                                                    str20 = str50;
                                                    if (lowerCase.equals("hysteria2")) {
                                                        String strOptString21 = jSONObjectOptJSONObject4.optString(str49);
                                                        p۰۴۵m2.j.e(strOptString21, "optString(...)");
                                                        str34 = "HYSTERIA2";
                                                        str35 = strOptString21;
                                                        cVar = new C۰۳۱۷w(8);
                                                        r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                        str21 = str39;
                                                        str40 = str40;
                                                    }
                                                    str21 = str39;
                                                    str40 = str40;
                                                    break;
                                                case 114184:
                                                    str49 = str49;
                                                    str20 = str50;
                                                    if (lowerCase.equals("ssh")) {
                                                        strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                        p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                        final int i9 = 5;
                                                        cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                            @Override // p۰۴۱l2.c
                                                            public final Object i(Object obj2) {
                                                                C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                                switch (i9) {
                                                                    case 0:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString22 = jSONObjectOptJSONObject4.optString("flow");
                                                                        p۰۴۵m2.j.e(strOptString22, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString22, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                    case 1:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString23 = jSONObjectOptJSONObject4.optString("method");
                                                                        p۰۴۵m2.j.e(strOptString23, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString23, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                    case 2:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString24 = jSONObjectOptJSONObject4.optString("password");
                                                                        p۰۴۵m2.j.e(strOptString24, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString24, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                    case 3:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString25 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString25, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString25, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    case 4:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString26 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString26, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    default:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString27 = jSONObjectOptJSONObject4.optString("user");
                                                                        p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                }
                                                            }
                                                        };
                                                        str34 = "SSH";
                                                        str35 = strOptString7;
                                                        cVar = cVar2;
                                                        r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                        str21 = str39;
                                                        str40 = str40;
                                                    }
                                                    str21 = str39;
                                                    str40 = str40;
                                                    break;
                                                case 3213448:
                                                    str49 = str49;
                                                    str20 = str50;
                                                    if (lowerCase.equals("http")) {
                                                        strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                        p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                        final int i10 = 4;
                                                        cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                            @Override // p۰۴۱l2.c
                                                            public final Object i(Object obj2) {
                                                                C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                                switch (i10) {
                                                                    case 0:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString22 = jSONObjectOptJSONObject4.optString("flow");
                                                                        p۰۴۵m2.j.e(strOptString22, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString22, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                    case 1:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString23 = jSONObjectOptJSONObject4.optString("method");
                                                                        p۰۴۵m2.j.e(strOptString23, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString23, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                    case 2:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString24 = jSONObjectOptJSONObject4.optString("password");
                                                                        p۰۴۵m2.j.e(strOptString24, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString24, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                    case 3:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString25 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString25, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString25, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    case 4:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString26 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString26, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    default:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString27 = jSONObjectOptJSONObject4.optString("user");
                                                                        p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                }
                                                            }
                                                        };
                                                        str34 = "HTTP";
                                                        str35 = strOptString7;
                                                        cVar = cVar2;
                                                        r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                        str21 = str39;
                                                        str40 = str40;
                                                    }
                                                    str21 = str39;
                                                    str40 = str40;
                                                    break;
                                                case 3571547:
                                                    str49 = str49;
                                                    str20 = str50;
                                                    if (lowerCase.equals("tuic")) {
                                                        strOptString7 = jSONObjectOptJSONObject4.optString(str20);
                                                        p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                        final int i11 = 2;
                                                        cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                            @Override // p۰۴۱l2.c
                                                            public final Object i(Object obj2) {
                                                                C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                                switch (i11) {
                                                                    case 0:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString22 = jSONObjectOptJSONObject4.optString("flow");
                                                                        p۰۴۵m2.j.e(strOptString22, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString22, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                    case 1:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString23 = jSONObjectOptJSONObject4.optString("method");
                                                                        p۰۴۵m2.j.e(strOptString23, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString23, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                    case 2:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString24 = jSONObjectOptJSONObject4.optString("password");
                                                                        p۰۴۵m2.j.e(strOptString24, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString24, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                    case 3:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString25 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString25, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString25, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    case 4:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString26 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString26, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    default:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString27 = jSONObjectOptJSONObject4.optString("user");
                                                                        p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                }
                                                            }
                                                        };
                                                        str34 = "TUIC";
                                                        str35 = strOptString7;
                                                        cVar = cVar2;
                                                        r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                        str21 = str39;
                                                        str40 = str40;
                                                    }
                                                    str21 = str39;
                                                    str40 = str40;
                                                    break;
                                                case 109610287:
                                                    str20 = str50;
                                                    if (lowerCase.equals("socks")) {
                                                        str49 = str49;
                                                        strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                        p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                        final int i12 = 3;
                                                        cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                            @Override // p۰۴۱l2.c
                                                            public final Object i(Object obj2) {
                                                                C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                                switch (i12) {
                                                                    case 0:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString22 = jSONObjectOptJSONObject4.optString("flow");
                                                                        p۰۴۵m2.j.e(strOptString22, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString22, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                    case 1:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString23 = jSONObjectOptJSONObject4.optString("method");
                                                                        p۰۴۵m2.j.e(strOptString23, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString23, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                    case 2:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString24 = jSONObjectOptJSONObject4.optString("password");
                                                                        p۰۴۵m2.j.e(strOptString24, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString24, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                    case 3:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString25 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString25, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString25, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    case 4:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString26 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString26, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    default:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString27 = jSONObjectOptJSONObject4.optString("user");
                                                                        p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                }
                                                            }
                                                        };
                                                        str34 = "SOCKS";
                                                        str35 = strOptString7;
                                                        cVar = cVar2;
                                                        r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                        str21 = str39;
                                                        str40 = str40;
                                                    }
                                                    str21 = str39;
                                                    break;
                                                case 112293647:
                                                    str20 = str50;
                                                    if (lowerCase.equals("vless")) {
                                                        String strOptString22 = jSONObjectOptJSONObject4.optString(str20);
                                                        p۰۴۵m2.j.e(strOptString22, "optString(...)");
                                                        final int i13 = 0;
                                                        r3 = v0(strOptString4, strOptString11, iOptInt3, r4, "VLESS", strOptString22, new p۰۴۱l2.c() { // from class: I1.q1
                                                            @Override // p۰۴۱l2.c
                                                            public final Object i(Object obj2) {
                                                                C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                                switch (i13) {
                                                                    case 0:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString23 = jSONObjectOptJSONObject4.optString("flow");
                                                                        p۰۴۵m2.j.e(strOptString23, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString23, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                    case 1:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString24 = jSONObjectOptJSONObject4.optString("method");
                                                                        p۰۴۵m2.j.e(strOptString24, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString24, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                    case 2:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString25 = jSONObjectOptJSONObject4.optString("password");
                                                                        p۰۴۵m2.j.e(strOptString25, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString25, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                    case 3:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString26 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString26, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    case 4:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString27 = jSONObjectOptJSONObject4.optString("username");
                                                                        p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                    default:
                                                                        p۰۴۵m2.j.f(r5, "$this$node");
                                                                        String strOptString28 = jSONObjectOptJSONObject4.optString("user");
                                                                        p۰۴۵m2.j.e(strOptString28, "optString(...)");
                                                                        return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString28, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                }
                                                            }
                                                        });
                                                        str40 = str40;
                                                        str21 = str39;
                                                    }
                                                    str21 = str39;
                                                    break;
                                                case 112323438:
                                                    if (lowerCase.equals("vmess")) {
                                                        str20 = str50;
                                                        String strOptString23 = jSONObjectOptJSONObject4.optString(str20);
                                                        p۰۴۵m2.j.e(strOptString23, "optString(...)");
                                                        r3 = w0(strOptString4, strOptString11, iOptInt3, r4, "VMESS", strOptString23);
                                                        str40 = str40;
                                                        str21 = str39;
                                                        break;
                                                    }
                                                default:
                                                    str20 = str50;
                                                    str21 = str39;
                                                    break;
                                            }
                                        } else {
                                            str26 = "tcp";
                                        }
                                        strOptString3 = "";
                                        str27 = strOptString3;
                                        r4 = new C۰۳۰۷s1(str22, str23, str24, str25, strOptString, strOptString2, str26, strOptString3, str27);
                                        strOptString4 = jSONObjectOptJSONObject4.optString("tag");
                                        if (p۰۷۱u2.g.H(strOptString4)) {
                                            String upperCase2 = lowerCase.toUpperCase(Locale.ROOT);
                                            p۰۴۵m2.j.e(upperCase2, "toUpperCase(...)");
                                            strOptString4 = upperCase2 + str40 + strOptString11 + str39 + iOptInt3;
                                        }
                                        switch (lowerCase.hashCode()) {
                                            case -1972554789:
                                                str40 = str40;
                                                str49 = str49;
                                                str20 = str50;
                                                str21 = str39;
                                                if (lowerCase.equals("shadowtls")) {
                                                    String strOptString110 = jSONObjectOptJSONObject4.optString(str49);
                                                    p۰۴۵m2.j.e(strOptString110, "optString(...)");
                                                    r3 = w0(strOptString4, strOptString11, iOptInt3, r4, "SHADOWTLS", strOptString110);
                                                    break;
                                                }
                                                break;
                                            case -1545420785:
                                                str49 = str49;
                                                str20 = str50;
                                                if (!lowerCase.equals("shadowsocks")) {
                                                    str21 = str39;
                                                    str40 = str40;
                                                } else if (p۰۷۱u2.n.p(jSONObjectOptJSONObject4.optString("plugin"), "shadow-tls")) {
                                                    String strOptString111 = jSONObjectOptJSONObject4.optString("plugin_opts");
                                                    p۰۴۵m2.j.e(strOptString111, "optString(...)");
                                                    str21 = str39;
                                                    r11 = 0;
                                                    i5 = 6;
                                                    List listS2 = p۰۷۱u2.g.S(strOptString111, new char[]{';'}, 0, 6);
                                                    arrayList2 = new ArrayList();
                                                    it = listS2.iterator();
                                                    while (it.hasNext()) {
                                                        Iterator it4 = it;
                                                        str32 = (String) it.next();
                                                        String str53 = str40;
                                                        iE = p۰۷۱u2.g.E(str32, '=', r11, r11, i5);
                                                        if (iE < 0) {
                                                            gVar = null;
                                                        } else {
                                                            String strSubstring3 = str32.substring(r11, iE);
                                                            p۰۴۵m2.j.e(strSubstring3, "substring(...)");
                                                            String string2 = p۰۷۱u2.g.d0(strSubstring3).toString();
                                                            String strSubstring4 = str32.substring(iE + 1);
                                                            p۰۴۵m2.j.e(strSubstring4, "substring(...)");
                                                            gVar = new Y1.g(string2, p۰۷۱u2.g.d0(strSubstring4).toString());
                                                        }
                                                        if (gVar != null) {
                                                            arrayList2.add(gVar);
                                                        }
                                                        it = it4;
                                                        str40 = str53;
                                                        i5 = 6;
                                                        r11 = 0;
                                                    }
                                                    str40 = str40;
                                                    Map mapU2 = Z1.D.U(arrayList2);
                                                    String strK2 = K();
                                                    p۰۴۵m2.j.c(strOptString4);
                                                    str28 = (String) mapU2.get(str49);
                                                    if (str28 == null) {
                                                        strOptString5 = jSONObjectOptJSONObject4.optString(str49);
                                                    } else {
                                                        strOptString5 = str28;
                                                    }
                                                    p۰۴۵m2.j.c(strOptString5);
                                                    str29 = (String) mapU2.get("host");
                                                    if (str29 == null) {
                                                        str30 = strOptString11;
                                                    } else {
                                                        str30 = str29;
                                                    }
                                                    str31 = (String) mapU2.get("host");
                                                    if (str31 == null) {
                                                        str31 = r4.f۳۹۱۱b;
                                                        if (p۰۷۱u2.g.H(str31)) {
                                                            str31 = strOptString11;
                                                        }
                                                    }
                                                    r3 = new C۰۲۹۰m1(strK2, strOptString4, "SHADOWTLS", strOptString11, iOptInt3, strOptString5, "tcp", "", str30, str31, "tls", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -2048, -1, 4095);
                                                } else {
                                                    str21 = str39;
                                                    str40 = str40;
                                                    String strOptString24 = jSONObjectOptJSONObject4.optString(str49);
                                                    p۰۴۵m2.j.e(strOptString24, "optString(...)");
                                                    final int i14 = 1;
                                                    r3 = v0(strOptString4, strOptString11, iOptInt3, r4, "SHADOWSOCKS", strOptString24, new p۰۴۱l2.c() { // from class: I1.q1
                                                        @Override // p۰۴۱l2.c
                                                        public final Object i(Object obj2) {
                                                            C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                            switch (i14) {
                                                                case 0:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString25 = jSONObjectOptJSONObject4.optString("flow");
                                                                    p۰۴۵m2.j.e(strOptString25, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString25, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                case 1:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString26 = jSONObjectOptJSONObject4.optString("method");
                                                                    p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString26, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                case 2:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString27 = jSONObjectOptJSONObject4.optString("password");
                                                                    p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                case 3:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString28 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString28, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString28, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                case 4:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString29 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString29, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString29, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                default:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString210 = jSONObjectOptJSONObject4.optString("user");
                                                                    p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString210, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            }
                                                        }
                                                    });
                                                }
                                                break;
                                            case -1412632689:
                                                str49 = str49;
                                                str20 = str50;
                                                if (lowerCase.equals("anytls")) {
                                                    strOptString6 = jSONObjectOptJSONObject4.optString(str49);
                                                    p۰۴۵m2.j.e(strOptString6, "optString(...)");
                                                    str33 = "ANYTLS";
                                                    r3 = w0(strOptString4, strOptString11, iOptInt3, r4, str33, strOptString6);
                                                    str21 = str39;
                                                    str40 = str40;
                                                }
                                                str21 = str39;
                                                str40 = str40;
                                                break;
                                            case -865292602:
                                                str49 = str49;
                                                str20 = str50;
                                                if (lowerCase.equals("trojan")) {
                                                    strOptString6 = jSONObjectOptJSONObject4.optString(str49);
                                                    p۰۴۵m2.j.e(strOptString6, "optString(...)");
                                                    str33 = "TROJAN";
                                                    r3 = w0(strOptString4, strOptString11, iOptInt3, r4, str33, strOptString6);
                                                    str21 = str39;
                                                    str40 = str40;
                                                }
                                                str21 = str39;
                                                str40 = str40;
                                                break;
                                            case -463551909:
                                                str49 = str49;
                                                str20 = str50;
                                                if (lowerCase.equals("hysteria2")) {
                                                    String strOptString25 = jSONObjectOptJSONObject4.optString(str49);
                                                    p۰۴۵m2.j.e(strOptString25, "optString(...)");
                                                    str34 = "HYSTERIA2";
                                                    str35 = strOptString25;
                                                    cVar = new C۰۳۱۷w(8);
                                                    r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                    str21 = str39;
                                                    str40 = str40;
                                                }
                                                str21 = str39;
                                                str40 = str40;
                                                break;
                                            case 114184:
                                                str49 = str49;
                                                str20 = str50;
                                                if (lowerCase.equals("ssh")) {
                                                    strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                    p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                    final int i15 = 5;
                                                    cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                        @Override // p۰۴۱l2.c
                                                        public final Object i(Object obj2) {
                                                            C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                            switch (i15) {
                                                                case 0:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString26 = jSONObjectOptJSONObject4.optString("flow");
                                                                    p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString26, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                case 1:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString27 = jSONObjectOptJSONObject4.optString("method");
                                                                    p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                case 2:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString28 = jSONObjectOptJSONObject4.optString("password");
                                                                    p۰۴۵m2.j.e(strOptString28, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString28, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                case 3:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString29 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString29, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString29, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                case 4:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString210 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString210, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                default:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString211 = jSONObjectOptJSONObject4.optString("user");
                                                                    p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            }
                                                        }
                                                    };
                                                    str34 = "SSH";
                                                    str35 = strOptString7;
                                                    cVar = cVar2;
                                                    r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                    str21 = str39;
                                                    str40 = str40;
                                                }
                                                str21 = str39;
                                                str40 = str40;
                                                break;
                                            case 3213448:
                                                str49 = str49;
                                                str20 = str50;
                                                if (lowerCase.equals("http")) {
                                                    strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                    p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                    final int i16 = 4;
                                                    cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                        @Override // p۰۴۱l2.c
                                                        public final Object i(Object obj2) {
                                                            C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                            switch (i16) {
                                                                case 0:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString26 = jSONObjectOptJSONObject4.optString("flow");
                                                                    p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString26, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                case 1:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString27 = jSONObjectOptJSONObject4.optString("method");
                                                                    p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                case 2:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString28 = jSONObjectOptJSONObject4.optString("password");
                                                                    p۰۴۵m2.j.e(strOptString28, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString28, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                case 3:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString29 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString29, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString29, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                case 4:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString210 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString210, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                default:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString211 = jSONObjectOptJSONObject4.optString("user");
                                                                    p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            }
                                                        }
                                                    };
                                                    str34 = "HTTP";
                                                    str35 = strOptString7;
                                                    cVar = cVar2;
                                                    r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                    str21 = str39;
                                                    str40 = str40;
                                                }
                                                str21 = str39;
                                                str40 = str40;
                                                break;
                                            case 3571547:
                                                str49 = str49;
                                                str20 = str50;
                                                if (lowerCase.equals("tuic")) {
                                                    strOptString7 = jSONObjectOptJSONObject4.optString(str20);
                                                    p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                    final int i17 = 2;
                                                    cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                        @Override // p۰۴۱l2.c
                                                        public final Object i(Object obj2) {
                                                            C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                            switch (i17) {
                                                                case 0:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString26 = jSONObjectOptJSONObject4.optString("flow");
                                                                    p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString26, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                case 1:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString27 = jSONObjectOptJSONObject4.optString("method");
                                                                    p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                case 2:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString28 = jSONObjectOptJSONObject4.optString("password");
                                                                    p۰۴۵m2.j.e(strOptString28, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString28, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                case 3:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString29 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString29, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString29, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                case 4:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString210 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString210, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                default:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString211 = jSONObjectOptJSONObject4.optString("user");
                                                                    p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            }
                                                        }
                                                    };
                                                    str34 = "TUIC";
                                                    str35 = strOptString7;
                                                    cVar = cVar2;
                                                    r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                    str21 = str39;
                                                    str40 = str40;
                                                }
                                                str21 = str39;
                                                str40 = str40;
                                                break;
                                            case 109610287:
                                                str20 = str50;
                                                if (lowerCase.equals("socks")) {
                                                    str49 = str49;
                                                    strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                    p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                    final int i18 = 3;
                                                    cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                        @Override // p۰۴۱l2.c
                                                        public final Object i(Object obj2) {
                                                            C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                            switch (i18) {
                                                                case 0:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString26 = jSONObjectOptJSONObject4.optString("flow");
                                                                    p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString26, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                case 1:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString27 = jSONObjectOptJSONObject4.optString("method");
                                                                    p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString27, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                case 2:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString28 = jSONObjectOptJSONObject4.optString("password");
                                                                    p۰۴۵m2.j.e(strOptString28, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString28, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                case 3:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString29 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString29, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString29, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                case 4:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString210 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString210, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                default:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString211 = jSONObjectOptJSONObject4.optString("user");
                                                                    p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            }
                                                        }
                                                    };
                                                    str34 = "SOCKS";
                                                    str35 = strOptString7;
                                                    cVar = cVar2;
                                                    r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                    str21 = str39;
                                                    str40 = str40;
                                                }
                                                str21 = str39;
                                                break;
                                            case 112293647:
                                                str20 = str50;
                                                if (lowerCase.equals("vless")) {
                                                    String strOptString26 = jSONObjectOptJSONObject4.optString(str20);
                                                    p۰۴۵m2.j.e(strOptString26, "optString(...)");
                                                    final int i19 = 0;
                                                    r3 = v0(strOptString4, strOptString11, iOptInt3, r4, "VLESS", strOptString26, new p۰۴۱l2.c() { // from class: I1.q1
                                                        @Override // p۰۴۱l2.c
                                                        public final Object i(Object obj2) {
                                                            C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                            switch (i19) {
                                                                case 0:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString27 = jSONObjectOptJSONObject4.optString("flow");
                                                                    p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString27, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                                case 1:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString28 = jSONObjectOptJSONObject4.optString("method");
                                                                    p۰۴۵m2.j.e(strOptString28, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString28, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                                case 2:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString29 = jSONObjectOptJSONObject4.optString("password");
                                                                    p۰۴۵m2.j.e(strOptString29, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString29, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                                case 3:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString210 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString210, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                case 4:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString211 = jSONObjectOptJSONObject4.optString("username");
                                                                    p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                                default:
                                                                    p۰۴۵m2.j.f(r5, "$this$node");
                                                                    String strOptString212 = jSONObjectOptJSONObject4.optString("user");
                                                                    p۰۴۵m2.j.e(strOptString212, "optString(...)");
                                                                    return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString212, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            }
                                                        }
                                                    });
                                                    str40 = str40;
                                                    str21 = str39;
                                                }
                                                str21 = str39;
                                                break;
                                            case 112323438:
                                                if (lowerCase.equals("vmess")) {
                                                    str20 = str50;
                                                    String strOptString27 = jSONObjectOptJSONObject4.optString(str20);
                                                    p۰۴۵m2.j.e(strOptString27, "optString(...)");
                                                    r3 = w0(strOptString4, strOptString11, iOptInt3, r4, "VMESS", strOptString27);
                                                    str40 = str40;
                                                    str21 = str39;
                                                    break;
                                                }
                                            default:
                                                str20 = str50;
                                                str21 = str39;
                                                break;
                                        }
                                    } else {
                                        str45 = str45;
                                    }
                                    str47 = str47;
                                    str46 = str46;
                                    str44 = str44;
                                    str22 = "none";
                                    str23 = "";
                                    str24 = str23;
                                    str25 = str24;
                                    strOptString = str25;
                                    strOptString2 = strOptString;
                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject4.optJSONObject("transport");
                                    if (jSONObjectOptJSONObject3 == null) {
                                        str26 = "tcp";
                                        strOptString3 = "";
                                        str27 = strOptString3;
                                    } else {
                                        str26 = "tcp";
                                        strOptString3 = "";
                                        str27 = strOptString3;
                                    }
                                    r4 = new C۰۳۰۷s1(str22, str23, str24, str25, strOptString, strOptString2, str26, strOptString3, str27);
                                    strOptString4 = jSONObjectOptJSONObject4.optString("tag");
                                    if (p۰۷۱u2.g.H(strOptString4)) {
                                        String upperCase3 = lowerCase.toUpperCase(Locale.ROOT);
                                        p۰۴۵m2.j.e(upperCase3, "toUpperCase(...)");
                                        strOptString4 = upperCase3 + str40 + strOptString11 + str39 + iOptInt3;
                                    }
                                    switch (lowerCase.hashCode()) {
                                        case -1972554789:
                                            str40 = str40;
                                            str49 = str49;
                                            str20 = str50;
                                            str21 = str39;
                                            if (lowerCase.equals("shadowtls")) {
                                                String strOptString112 = jSONObjectOptJSONObject4.optString(str49);
                                                p۰۴۵m2.j.e(strOptString112, "optString(...)");
                                                r3 = w0(strOptString4, strOptString11, iOptInt3, r4, "SHADOWTLS", strOptString112);
                                                break;
                                            }
                                            break;
                                        case -1545420785:
                                            str49 = str49;
                                            str20 = str50;
                                            if (!lowerCase.equals("shadowsocks")) {
                                                str21 = str39;
                                                str40 = str40;
                                            } else if (p۰۷۱u2.n.p(jSONObjectOptJSONObject4.optString("plugin"), "shadow-tls")) {
                                                String strOptString113 = jSONObjectOptJSONObject4.optString("plugin_opts");
                                                p۰۴۵m2.j.e(strOptString113, "optString(...)");
                                                str21 = str39;
                                                r11 = 0;
                                                i5 = 6;
                                                List listS3 = p۰۷۱u2.g.S(strOptString113, new char[]{';'}, 0, 6);
                                                arrayList2 = new ArrayList();
                                                it = listS3.iterator();
                                                while (it.hasNext()) {
                                                    Iterator it5 = it;
                                                    str32 = (String) it.next();
                                                    String str54 = str40;
                                                    iE = p۰۷۱u2.g.E(str32, '=', r11, r11, i5);
                                                    if (iE < 0) {
                                                        gVar = null;
                                                    } else {
                                                        String strSubstring5 = str32.substring(r11, iE);
                                                        p۰۴۵m2.j.e(strSubstring5, "substring(...)");
                                                        String string3 = p۰۷۱u2.g.d0(strSubstring5).toString();
                                                        String strSubstring6 = str32.substring(iE + 1);
                                                        p۰۴۵m2.j.e(strSubstring6, "substring(...)");
                                                        gVar = new Y1.g(string3, p۰۷۱u2.g.d0(strSubstring6).toString());
                                                    }
                                                    if (gVar != null) {
                                                        arrayList2.add(gVar);
                                                    }
                                                    it = it5;
                                                    str40 = str54;
                                                    i5 = 6;
                                                    r11 = 0;
                                                }
                                                str40 = str40;
                                                Map mapU3 = Z1.D.U(arrayList2);
                                                String strK3 = K();
                                                p۰۴۵m2.j.c(strOptString4);
                                                str28 = (String) mapU3.get(str49);
                                                if (str28 == null) {
                                                    strOptString5 = jSONObjectOptJSONObject4.optString(str49);
                                                } else {
                                                    strOptString5 = str28;
                                                }
                                                p۰۴۵m2.j.c(strOptString5);
                                                str29 = (String) mapU3.get("host");
                                                if (str29 == null) {
                                                    str30 = strOptString11;
                                                } else {
                                                    str30 = str29;
                                                }
                                                str31 = (String) mapU3.get("host");
                                                if (str31 == null) {
                                                    str31 = r4.f۳۹۱۱b;
                                                    if (p۰۷۱u2.g.H(str31)) {
                                                        str31 = strOptString11;
                                                    }
                                                }
                                                r3 = new C۰۲۹۰m1(strK3, strOptString4, "SHADOWTLS", strOptString11, iOptInt3, strOptString5, "tcp", "", str30, str31, "tls", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -2048, -1, 4095);
                                            } else {
                                                str21 = str39;
                                                str40 = str40;
                                                String strOptString28 = jSONObjectOptJSONObject4.optString(str49);
                                                p۰۴۵m2.j.e(strOptString28, "optString(...)");
                                                final int i110 = 1;
                                                r3 = v0(strOptString4, strOptString11, iOptInt3, r4, "SHADOWSOCKS", strOptString28, new p۰۴۱l2.c() { // from class: I1.q1
                                                    @Override // p۰۴۱l2.c
                                                    public final Object i(Object obj2) {
                                                        C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                        switch (i110) {
                                                            case 0:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString29 = jSONObjectOptJSONObject4.optString("flow");
                                                                p۰۴۵m2.j.e(strOptString29, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString29, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                            case 1:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString210 = jSONObjectOptJSONObject4.optString("method");
                                                                p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString210, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                            case 2:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString211 = jSONObjectOptJSONObject4.optString("password");
                                                                p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                            case 3:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString212 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString212, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString212, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            case 4:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString213 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString213, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString213, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            default:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString214 = jSONObjectOptJSONObject4.optString("user");
                                                                p۰۴۵m2.j.e(strOptString214, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString214, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                        }
                                                    }
                                                });
                                            }
                                            break;
                                        case -1412632689:
                                            str49 = str49;
                                            str20 = str50;
                                            if (lowerCase.equals("anytls")) {
                                                strOptString6 = jSONObjectOptJSONObject4.optString(str49);
                                                p۰۴۵m2.j.e(strOptString6, "optString(...)");
                                                str33 = "ANYTLS";
                                                r3 = w0(strOptString4, strOptString11, iOptInt3, r4, str33, strOptString6);
                                                str21 = str39;
                                                str40 = str40;
                                            }
                                            str21 = str39;
                                            str40 = str40;
                                            break;
                                        case -865292602:
                                            str49 = str49;
                                            str20 = str50;
                                            if (lowerCase.equals("trojan")) {
                                                strOptString6 = jSONObjectOptJSONObject4.optString(str49);
                                                p۰۴۵m2.j.e(strOptString6, "optString(...)");
                                                str33 = "TROJAN";
                                                r3 = w0(strOptString4, strOptString11, iOptInt3, r4, str33, strOptString6);
                                                str21 = str39;
                                                str40 = str40;
                                            }
                                            str21 = str39;
                                            str40 = str40;
                                            break;
                                        case -463551909:
                                            str49 = str49;
                                            str20 = str50;
                                            if (lowerCase.equals("hysteria2")) {
                                                String strOptString29 = jSONObjectOptJSONObject4.optString(str49);
                                                p۰۴۵m2.j.e(strOptString29, "optString(...)");
                                                str34 = "HYSTERIA2";
                                                str35 = strOptString29;
                                                cVar = new C۰۳۱۷w(8);
                                                r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                str21 = str39;
                                                str40 = str40;
                                            }
                                            str21 = str39;
                                            str40 = str40;
                                            break;
                                        case 114184:
                                            str49 = str49;
                                            str20 = str50;
                                            if (lowerCase.equals("ssh")) {
                                                strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                final int i111 = 5;
                                                cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                    @Override // p۰۴۱l2.c
                                                    public final Object i(Object obj2) {
                                                        C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                        switch (i111) {
                                                            case 0:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString210 = jSONObjectOptJSONObject4.optString("flow");
                                                                p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString210, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                            case 1:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString211 = jSONObjectOptJSONObject4.optString("method");
                                                                p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                            case 2:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString212 = jSONObjectOptJSONObject4.optString("password");
                                                                p۰۴۵m2.j.e(strOptString212, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString212, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                            case 3:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString213 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString213, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString213, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            case 4:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString214 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString214, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString214, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            default:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString215 = jSONObjectOptJSONObject4.optString("user");
                                                                p۰۴۵m2.j.e(strOptString215, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString215, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                        }
                                                    }
                                                };
                                                str34 = "SSH";
                                                str35 = strOptString7;
                                                cVar = cVar2;
                                                r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                str21 = str39;
                                                str40 = str40;
                                            }
                                            str21 = str39;
                                            str40 = str40;
                                            break;
                                        case 3213448:
                                            str49 = str49;
                                            str20 = str50;
                                            if (lowerCase.equals("http")) {
                                                strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                final int i112 = 4;
                                                cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                    @Override // p۰۴۱l2.c
                                                    public final Object i(Object obj2) {
                                                        C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                        switch (i112) {
                                                            case 0:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString210 = jSONObjectOptJSONObject4.optString("flow");
                                                                p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString210, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                            case 1:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString211 = jSONObjectOptJSONObject4.optString("method");
                                                                p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                            case 2:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString212 = jSONObjectOptJSONObject4.optString("password");
                                                                p۰۴۵m2.j.e(strOptString212, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString212, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                            case 3:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString213 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString213, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString213, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            case 4:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString214 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString214, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString214, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            default:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString215 = jSONObjectOptJSONObject4.optString("user");
                                                                p۰۴۵m2.j.e(strOptString215, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString215, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                        }
                                                    }
                                                };
                                                str34 = "HTTP";
                                                str35 = strOptString7;
                                                cVar = cVar2;
                                                r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                str21 = str39;
                                                str40 = str40;
                                            }
                                            str21 = str39;
                                            str40 = str40;
                                            break;
                                        case 3571547:
                                            str49 = str49;
                                            str20 = str50;
                                            if (lowerCase.equals("tuic")) {
                                                strOptString7 = jSONObjectOptJSONObject4.optString(str20);
                                                p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                final int i113 = 2;
                                                cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                    @Override // p۰۴۱l2.c
                                                    public final Object i(Object obj2) {
                                                        C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                        switch (i113) {
                                                            case 0:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString210 = jSONObjectOptJSONObject4.optString("flow");
                                                                p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString210, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                            case 1:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString211 = jSONObjectOptJSONObject4.optString("method");
                                                                p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                            case 2:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString212 = jSONObjectOptJSONObject4.optString("password");
                                                                p۰۴۵m2.j.e(strOptString212, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString212, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                            case 3:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString213 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString213, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString213, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            case 4:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString214 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString214, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString214, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            default:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString215 = jSONObjectOptJSONObject4.optString("user");
                                                                p۰۴۵m2.j.e(strOptString215, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString215, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                        }
                                                    }
                                                };
                                                str34 = "TUIC";
                                                str35 = strOptString7;
                                                cVar = cVar2;
                                                r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                str21 = str39;
                                                str40 = str40;
                                            }
                                            str21 = str39;
                                            str40 = str40;
                                            break;
                                        case 109610287:
                                            str20 = str50;
                                            if (lowerCase.equals("socks")) {
                                                str49 = str49;
                                                strOptString7 = jSONObjectOptJSONObject4.optString(str49);
                                                p۰۴۵m2.j.e(strOptString7, "optString(...)");
                                                final int i114 = 3;
                                                cVar2 = new p۰۴۱l2.c() { // from class: I1.q1
                                                    @Override // p۰۴۱l2.c
                                                    public final Object i(Object obj2) {
                                                        C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                        switch (i114) {
                                                            case 0:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString210 = jSONObjectOptJSONObject4.optString("flow");
                                                                p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString210, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                            case 1:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString211 = jSONObjectOptJSONObject4.optString("method");
                                                                p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString211, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                            case 2:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString212 = jSONObjectOptJSONObject4.optString("password");
                                                                p۰۴۵m2.j.e(strOptString212, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString212, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                            case 3:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString213 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString213, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString213, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            case 4:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString214 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString214, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString214, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            default:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString215 = jSONObjectOptJSONObject4.optString("user");
                                                                p۰۴۵m2.j.e(strOptString215, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString215, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                        }
                                                    }
                                                };
                                                str34 = "SOCKS";
                                                str35 = strOptString7;
                                                cVar = cVar2;
                                                r3 = v0(strOptString4, strOptString11, iOptInt3, r4, str34, str35, cVar);
                                                str21 = str39;
                                                str40 = str40;
                                            }
                                            str21 = str39;
                                            break;
                                        case 112293647:
                                            str20 = str50;
                                            if (lowerCase.equals("vless")) {
                                                String strOptString210 = jSONObjectOptJSONObject4.optString(str20);
                                                p۰۴۵m2.j.e(strOptString210, "optString(...)");
                                                final int i115 = 0;
                                                r3 = v0(strOptString4, strOptString11, iOptInt3, r4, "VLESS", strOptString210, new p۰۴۱l2.c() { // from class: I1.q1
                                                    @Override // p۰۴۱l2.c
                                                    public final Object i(Object obj2) {
                                                        C۰۲۹۰m1 r5 = (C۰۲۹۰m1) obj2;
                                                        switch (i115) {
                                                            case 0:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString211 = jSONObjectOptJSONObject4.optString("flow");
                                                                p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, strOptString211, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16385, -1, 4095);
                                                            case 1:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString212 = jSONObjectOptJSONObject4.optString("method");
                                                                p۰۴۵m2.j.e(strOptString212, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, strOptString212, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -8388609, -1, 4095);
                                                            case 2:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString213 = jSONObjectOptJSONObject4.optString("password");
                                                                p۰۴۵m2.j.e(strOptString213, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, "udp", null, null, null, strOptString213, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -16777281, -1, 4095);
                                                            case 3:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString214 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString214, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString214, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            case 4:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString215 = jSONObjectOptJSONObject4.optString("username");
                                                                p۰۴۵m2.j.e(strOptString215, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString215, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                            default:
                                                                p۰۴۵m2.j.f(r5, "$this$node");
                                                                String strOptString216 = jSONObjectOptJSONObject4.optString("user");
                                                                p۰۴۵m2.j.e(strOptString216, "optString(...)");
                                                                return C۰۲۹۰m1.a(r5, null, null, null, 0, null, null, null, null, null, strOptString216, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -33554433, -1, 4095);
                                                        }
                                                    }
                                                });
                                                str40 = str40;
                                                str21 = str39;
                                            }
                                            str21 = str39;
                                            break;
                                        case 112323438:
                                            if (lowerCase.equals("vmess")) {
                                                str20 = str50;
                                                String strOptString211 = jSONObjectOptJSONObject4.optString(str20);
                                                p۰۴۵m2.j.e(strOptString211, "optString(...)");
                                                r3 = w0(strOptString4, strOptString11, iOptInt3, r4, "VMESS", strOptString211);
                                                str40 = str40;
                                                str21 = str39;
                                                break;
                                            }
                                        default:
                                            str20 = str50;
                                            str21 = str39;
                                            break;
                                    }
                                } else {
                                    str43 = str43;
                                    str45 = str45;
                                    str47 = str47;
                                    str46 = str46;
                                    str40 = str40;
                                    str44 = str44;
                                    str49 = str49;
                                    str20 = str50;
                                    str21 = str39;
                                }
                                r3 = null;
                            }
                            str20 = str50;
                            str21 = str39;
                        }
                        arrayList3 = arrayList4;
                        if (r3 != null) {
                            arrayList3.add(r3);
                        }
                    }
                    i6++;
                    arrayList4 = arrayList3;
                    str38 = str20;
                    str39 = str21;
                    length = i7;
                    jSONArrayOptJSONArray4 = jSONArrayOptJSONArray4;
                    str42 = str42;
                    str41 = str41;
                    str43 = str43;
                    str45 = str45;
                    str47 = str47;
                    str44 = str44;
                    str40 = str40;
                    str49 = str49;
                    str46 = str46;
                }
                str = str41;
                str2 = str43;
                str3 = str45;
                str4 = str47;
                str5 = str46;
                str7 = str38;
                str9 = str40;
                str10 = str44;
                str11 = str42;
                arrayList = arrayList4;
                str6 = str49;
                str8 = str39;
            } else {
                str = "server_port";
                str2 = "urltest";
                str3 = "direct";
                str4 = "block";
                str5 = "dns";
                str6 = "password";
                str7 = "uuid";
                str8 = ":";
                str9 = " ";
                str10 = "selector";
                str11 = "server";
                arrayList = arrayList4;
            }
            JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("endpoints");
            if (jSONArrayOptJSONArray6 != null) {
                int length2 = jSONArrayOptJSONArray6.length();
                for (int i20 = 0; i20 < length2; i20++) {
                    JSONObject jSONObjectOptJSONObject9 = jSONArrayOptJSONArray6.optJSONObject(i20);
                    if (jSONObjectOptJSONObject9 != null && p۰۴۵m2.j.a(jSONObjectOptJSONObject9.optString("type"), "wireguard") && (r9 = x0(jSONObjectOptJSONObject9)) != null) {
                        arrayList.add(r9);
                    }
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : arrayList) {
                C۰۲۹۰m1 r7 = (C۰۲۹۰m1) obj2;
                if (hashSet.add(Z1.o.S(r7.f۳۷۹۳c, r7.f۳۷۹۵d, Integer.valueOf(r7.f۳۷۹۷e), r7.f۳۷۹۹f))) {
                    arrayList7.add(obj2);
                }
            }
            if (!arrayList7.isEmpty()) {
                return arrayList7;
            }
        } else {
            str = "server_port";
            str2 = "urltest";
            str3 = "direct";
            str4 = "block";
            str5 = "dns";
            str6 = "password";
            str7 = "uuid";
            str8 = ":";
            str9 = " ";
            str10 = "selector";
            str11 = "server";
        }
        String string4 = jSONObject.toString();
        p۰۴۵m2.j.e(string4, "toString(...)");
        try {
            JSONObject jSONObject2 = new JSONObject(string4);
            if (jSONObject2.has("inbounds") && jSONObject2.has("outbounds") && ((jSONObject2.has("routing") || jSONObject2.has("route")) && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("outbounds")) != null)) {
                int length3 = jSONArrayOptJSONArray.length();
                int i21 = 0;
                while (true) {
                    if (i21 >= length3) {
                        iOptInt = 0;
                        String str55 = "";
                        String str56 = str55;
                        str12 = str56;
                        str14 = str55;
                        str13 = str56;
                    } else {
                        JSONObject jSONObjectOptJSONObject10 = jSONArrayOptJSONArray.optJSONObject(i21);
                        if (jSONObjectOptJSONObject10 == null) {
                            str15 = str2;
                            str16 = str3;
                            str17 = str4;
                            str18 = str5;
                            str19 = str10;
                        } else {
                            String strOptString30 = jSONObjectOptJSONObject10.optString(str48);
                            p۰۴۵m2.j.c(strOptString30);
                            if (strOptString30.length() > 0) {
                                str15 = str2;
                                str16 = str3;
                                str17 = str4;
                                str18 = str5;
                                str19 = str10;
                                if (!Z1.o.S(str16, str17, str18, str19, str15).contains(strOptString30)) {
                                    String upperCase4 = strOptString30.toUpperCase(Locale.ROOT);
                                    p۰۴۵m2.j.e(upperCase4, "toUpperCase(...)");
                                    String strOptString31 = jSONObjectOptJSONObject10.optString(str11);
                                    iOptInt = jSONObjectOptJSONObject10.optInt(str);
                                    String strOptString32 = jSONObjectOptJSONObject10.optString(str7);
                                    if (strOptString32.length() == 0) {
                                        strOptString32 = jSONObjectOptJSONObject10.optString(str6);
                                    }
                                    str12 = strOptString32;
                                    str14 = strOptString31;
                                    str13 = upperCase4;
                                }
                            } else {
                                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                str = str;
                                str15 = str2;
                                str16 = str3;
                                str17 = str4;
                                str18 = str5;
                                str19 = str10;
                                String strOptString33 = jSONObjectOptJSONObject10.optString("protocol");
                                p۰۴۵m2.j.c(strOptString33);
                                if (strOptString33.length() > 0 && !Z1.o.S("freedom", "blackhole", str18).contains(strOptString33)) {
                                    String upperCase5 = strOptString33.toUpperCase(Locale.ROOT);
                                    p۰۴۵m2.j.e(upperCase5, "toUpperCase(...)");
                                    JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject10.optJSONObject("settings");
                                    if (jSONObjectOptJSONObject11 == null || (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject11.optJSONArray("vnext")) == null) {
                                        i4 = 0;
                                        jSONObjectOptJSONObject = null;
                                    } else {
                                        i4 = 0;
                                        jSONObjectOptJSONObject = jSONArrayOptJSONArray3.optJSONObject(0);
                                    }
                                    JSONObject jSONObjectOptJSONObject12 = (jSONObjectOptJSONObject11 == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject11.optJSONArray("servers")) == null) ? null : jSONArrayOptJSONArray2.optJSONObject(i4);
                                    if (jSONObjectOptJSONObject != null) {
                                        String strOptString34 = jSONObjectOptJSONObject.optString("address");
                                        int iOptInt4 = jSONObjectOptJSONObject.optInt("port");
                                        JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject.optJSONArray("users");
                                        if (jSONArrayOptJSONArray7 != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray7.optJSONObject(0)) != null) {
                                            objOptString3 = jSONObjectOptJSONObject2.optString("id");
                                        }
                                        iOptInt2 = iOptInt4;
                                        objOptString2 = strOptString34;
                                        objOptString = objOptString3 == null ? "" : objOptString3;
                                    } else if (jSONObjectOptJSONObject12 != null) {
                                        objOptString2 = jSONObjectOptJSONObject12.optString("address");
                                        iOptInt2 = jSONObjectOptJSONObject12.optInt("port");
                                        objOptString = jSONObjectOptJSONObject12.optString(str6);
                                    } else {
                                        iOptInt2 = 0;
                                        objOptString = "";
                                        objOptString2 = objOptString;
                                    }
                                    str12 = objOptString;
                                    iOptInt = iOptInt2;
                                    Object obj3 = objOptString2;
                                    str13 = upperCase5;
                                    str14 = obj3;
                                }
                                i3 = 1;
                                i21 += i3;
                                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                str = str;
                                str2 = str15;
                                str10 = str19;
                                str3 = str16;
                                str5 = str18;
                                str4 = str17;
                                str48 = str48;
                                length3 = length3;
                            }
                        }
                        i3 = 1;
                        i21 += i3;
                        jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                        str = str;
                        str2 = str15;
                        str10 = str19;
                        str3 = str16;
                        str5 = str18;
                        str4 = str17;
                        str48 = str48;
                        length3 = length3;
                    }
                }
                int length4 = str13.length();
                String str57 = str13;
                if (length4 == 0) {
                    str57 = "VLESS";
                }
                if (x(jSONObject2)) {
                    string4 = H(string4);
                }
                String str58 = string4;
                String strK4 = K();
                String strConcat = (str14.length() <= 0 || 1 > iOptInt || iOptInt >= 65536) ? str57.concat(" config") : str57 + str9 + str14 + str8 + iOptInt;
                if (1 > iOptInt || iOptInt >= 65536) {
                    iOptInt = 443;
                }
                objOptString3 = new C۰۲۹۰m1(strK4, strConcat, str57, str14, iOptInt, str12, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, str58, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -67108928, -1, 4095);
            }
        } catch (Exception unused) {
        }
        return objOptString3 != null ? X.d.F(objOptString3) : wVar;
    }

    public static C۰۲۹۰m1 X(String str) throws IOException {
        String strSubstring;
        String str2;
        int I3;
        int iIntValue;
        String str3;
        String str4;
        String strL;
        String str5;
        String lowerCase;
        Y1.g gVar;
        String string;
        String strSubstring2 = str;
        int iE = p۰۷۱u2.g.E(strSubstring2, '#', 0, false, 6);
        if (iE >= 0) {
            strSubstring = strSubstring2.substring(iE + 1);
            p۰۴۵m2.j.e(strSubstring, "substring(...)");
            try {
                strSubstring = URLDecoder.decode(strSubstring, "UTF-8");
            } catch (Exception unused) {
            }
        } else {
            strSubstring = "";
        }
        if (iE >= 0) {
            strSubstring2 = strSubstring2.substring(0, iE);
            p۰۴۵m2.j.e(strSubstring2, "substring(...)");
        }
        if (p۰۷۱u2.g.z(strSubstring2, '@')) {
            C۰۳۰۴r1 r3 = z0(strSubstring2);
            if (r3 == null) {
                return null;
            }
            String str6 = r3.f۳۸۹۷a;
            byte[] bArrO = o(str6);
            String str7 = bArrO != null ? new String(bArrO, p۰۷۱u2.a.f۱۱۶۰۰a) : null;
            if (str7 == null || !p۰۷۱u2.g.z(str7, ':')) {
                str7 = h0(str6);
            }
            if (!p۰۷۱u2.g.z(str7, ':')) {
                return null;
            }
            String strB0 = p۰۷۱u2.g.b0(str7, ':');
            String strX = p۰۷۱u2.g.X(str7, ':', str7);
            strL = L(r3.f۳۹۰۰d, "plugin");
            String str8 = r3.f۳۸۹۸b;
            iIntValue = r3.f۳۸۹۹c;
            str5 = strB0;
            str3 = strX;
            str4 = str8;
        } else {
            byte[] bArrO2 = o(strSubstring2);
            if (bArrO2 == null || (I3 = p۰۷۱u2.g.I((str2 = new String(bArrO2, p۰۷۱u2.a.f۱۱۶۰۰a)), '@')) < 0) {
                return null;
            }
            String strSubstring3 = str2.substring(0, I3);
            p۰۴۵m2.j.e(strSubstring3, "substring(...)");
            if (!p۰۷۱u2.g.z(strSubstring3, ':')) {
                return null;
            }
            String strB1 = p۰۷۱u2.g.b0(strSubstring3, ':');
            String strX2 = p۰۷۱u2.g.X(strSubstring3, ':', strSubstring3);
            String strSubstring4 = str2.substring(I3 + 1);
            p۰۴۵m2.j.e(strSubstring4, "substring(...)");
            Y1.g gVarQ = Q(strSubstring4);
            if (gVarQ == null) {
                return null;
            }
            String str9 = (String) gVarQ.f۶۷۶۱h;
            iIntValue = ((Number) gVarQ.f۶۷۶۲i).intValue();
            str3 = strX2;
            str4 = str9;
            strL = null;
            str5 = strB1;
        }
        if (str3.length() == 0) {
            return null;
        }
        if (strL == null || (string = p۰۷۱u2.g.d0(p۰۷۱u2.g.b0(strL, ';')).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
        }
        if (!p۰۴۵m2.j.a(lowerCase, "shadow-tls")) {
            String strK = K();
            if (p۰۷۱u2.g.H(strSubstring)) {
                strSubstring = "SHADOWSOCKS " + str4 + ":" + iIntValue;
            }
            return new C۰۲۹۰m1(strK, strSubstring, "SHADOWSOCKS", str4, iIntValue, str3, "tcp", "", null, null, "none", null, null, null, null, null, null, null, null, false, 0, null, null, str5, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -8389888, -1, 4095);
        }
        List<String> listC0 = Z1.n.c0(1, p۰۷۱u2.g.S(strL, new char[]{';'}, 0, 6));
        ArrayList arrayList = new ArrayList();
        for (String str10 : listC0) {
            int iE2 = p۰۷۱u2.g.E(str10, '=', 0, false, 6);
            if (iE2 < 0) {
                gVar = null;
            } else {
                String strSubstring5 = str10.substring(0, iE2);
                p۰۴۵m2.j.e(strSubstring5, "substring(...)");
                String string2 = p۰۷۱u2.g.d0(strSubstring5).toString();
                String strSubstring6 = str10.substring(iE2 + 1);
                p۰۴۵m2.j.e(strSubstring6, "substring(...)");
                gVar = new Y1.g(string2, p۰۷۱u2.g.d0(strSubstring6).toString());
            }
            if (gVar != null) {
                arrayList.add(gVar);
            }
        }
        Map mapU = Z1.D.U(arrayList);
        String str11 = (String) mapU.get("password");
        if (str11 != null) {
            str3 = str11;
        }
        String str12 = (String) mapU.get("host");
        String str13 = str12 == null ? str4 : str12;
        String strK2 = K();
        if (p۰۷۱u2.g.H(strSubstring)) {
            strSubstring = "SHADOWTLS " + str4 + ":" + iIntValue;
        }
        return new C۰۲۹۰m1(strK2, strSubstring, "SHADOWTLS", str4, iIntValue, str3, "tcp", "", str13, str13, "tls", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -2048, -1, 4095);
    }

    public static C۰۲۹۰m1 Y(String str) throws IOException {
        C۰۳۰۴r1 r3 = y0(str);
        if (r3 == null) {
            return null;
        }
        Y1.g gVarK0 = k0(r3.f۳۸۹۷a);
        String str2 = (String) gVarK0.f۶۷۶۱h;
        String str3 = (String) gVarK0.f۶۷۶۲i;
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "SOCKS");
        }
        return new C۰۲۹۰m1(strK, strP, "SOCKS", r3.f۳۸۹۸b, r3.f۳۸۹۹c, str3, "tcp", "", null, null, "none", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, str2, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -33555712, -1, 4095);
    }

    public static C۰۲۹۰m1 Z(String str) throws IOException {
        C۰۳۰۴r1 r3 = z0(str);
        if (r3 == null) {
            return null;
        }
        String strH0 = h0(r3.f۳۸۹۷a);
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "SSH");
        }
        return new C۰۲۹۰m1(strK, strP, "SSH", r3.f۳۸۹۸b, r3.f۳۸۹۹c, p۰۷۱u2.g.X(strH0, ':', ""), "tcp", "", null, null, "none", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, p۰۷۱u2.g.b0(strH0, ':'), null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -33555712, -1, 4095);
    }

    public static void a(C۰۲۹۰m1 r9, ArrayList arrayList) {
        int i3 = 0;
        List listS = p۰۷۱u2.g.S(r9.f۳۸۲۰q, new char[]{','}, 0, 6);
        ArrayList arrayList2 = new ArrayList(Z1.p.W(listS));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList2.add(p۰۷۱u2.g.d0((String) it.next()).toString());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((String) obj).length() > 0) {
                arrayList3.add(obj);
            }
        }
        if (arrayList3.isEmpty()) {
            return;
        }
        arrayList.add("    alpn: [" + Z1.n.k0(arrayList3, ", ", null, null, new C۰۳۱۷w(i3), 30) + "]");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0047 A[PHI: r4
  0x0047: PHI (r4v2 java.util.List) = (r4v1 java.util.List), (r4v9 java.util.List) binds: [B:10:0x0045, B:15:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    public static List a0(String str) {
        List listV;
        List listT;
        byte[] bArrO;
        String string;
        List list;
        boolean z3;
        boolean z4;
        String string2;
        String strH0;
        p۰۴۵m2.j.f(str, "body");
        String string3 = p۰۷۱u2.g.d0(p۰۷۱u2.g.h0(p۰۷۱u2.g.d0(str).toString(), 65279)).toString();
        if (string3.length() == 0) {
            listT = Z1.w.f۶۸۷۷h;
        } else if (p۰۷۱u2.n.u(string3, "{", false) || p۰۷۱u2.n.u(string3, "[", false)) {
            listV = V(string3);
            if (!listV.isEmpty()) {
                listT = listV;
            } else {
                if (A(string3)) {
                    listV = P(string3);
                    if (!listV.isEmpty()) {
                        listT = listV;
                    }
                }
                bArrO = o(string3);
                if (bArrO != null || (string2 = p۰۷۱u2.g.d0(new String(bArrO, p۰۷۱u2.a.f۱۱۶۰۰a)).toString()) == null || (strH0 = p۰۷۱u2.g.h0(string2, 65279)) == null) {
                    string = null;
                } else {
                    string = p۰۷۱u2.g.d0(strH0).toString();
                }
                if (string != null || string.length() == 0 || string.equals(string3)) {
                    listT = T(string3);
                } else {
                    if (p۰۷۱u2.n.u(string, "{", false) || p۰۷۱u2.n.u(string, "[", false)) {
                        List listV2 = V(string);
                        boolean z5 = !listV2.isEmpty();
                        list = listV2;
                        if (!z5) {
                            if (A(string)) {
                                List listP = P(string);
                                z4 = !listP.isEmpty();
                                list = listP;
                                if (!z4) {
                                    ArrayList arrayListT = T(string);
                                    z3 = !arrayListT.isEmpty();
                                    list = arrayListT;
                                    if (z3) {
                                        listT = T(string3);
                                    }
                                }
                            } else {
                                ArrayList arrayListT2 = T(string);
                                z3 = !arrayListT2.isEmpty();
                                list = arrayListT2;
                                if (z3) {
                                    listT = T(string3);
                                }
                            }
                        }
                    } else if (A(string)) {
                        List listP2 = P(string);
                        z4 = !listP2.isEmpty();
                        list = listP2;
                        if (!z4) {
                            ArrayList arrayListT3 = T(string);
                            z3 = !arrayListT3.isEmpty();
                            list = arrayListT3;
                            if (z3) {
                                listT = T(string3);
                            }
                        }
                    } else {
                        ArrayList arrayListT4 = T(string);
                        z3 = !arrayListT4.isEmpty();
                        list = arrayListT4;
                        if (z3) {
                            listT = T(string3);
                        }
                    }
                    listT = list;
                }
            }
        } else {
            if (A(string3)) {
                listV = P(string3);
                if (!listV.isEmpty()) {
                    listT = listV;
                }
            }
            bArrO = o(string3);
            if (bArrO != null) {
                string = null;
            } else {
                string = null;
            }
            if (string != null) {
                listT = T(string3);
            } else {
                listT = T(string3);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            C۰۲۹۰m1 r4 = (C۰۲۹۰m1) obj;
            p۰۴۵m2.j.f(r4, "config");
            if (!p۰۴۵m2.j.a(r4.f۳۷۹۳c, "VLESS") || !p۰۴۵m2.j.a(r4.f۳۷۹۹f, "00000000-0000-0000-0000-000000000000") || !p۰۴۵m2.j.a(r4.f۳۷۹۵d, "127.0.0.1")) {
                arrayList.add(obj);
            }
        }
        return true ^ arrayList.isEmpty() ? arrayList : listT;
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(((bArr.length + 2) / 3) * 4);
        for (int i3 = 0; i3 < bArr.length; i3 += 3) {
            byte b3 = bArr[i3];
            int i4 = b3 & 255;
            int i5 = i3 + 1;
            int i6 = i5 < bArr.length ? bArr[i5] & 255 : 0;
            int i7 = i3 + 2;
            int i8 = i7 < bArr.length ? bArr[i7] & 255 : 0;
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(i4 >> 2));
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(((b3 & 3) << 4) | (i6 >> 4)));
            char cCharAt = '=';
            sb.append(i5 < bArr.length ? "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(((i6 & 15) << 2) | (i8 >> 6)) : '=');
            if (i7 < bArr.length) {
                cCharAt = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(i8 & 63);
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static C۰۲۹۰m1 b0(String str) throws IOException {
        String str2;
        C۰۳۰۴r1 r3 = z0(str);
        if (r3 == null) {
            return null;
        }
        Map map = r3.f۳۹۰۰d;
        String strB = B(L(map, "type"));
        C۰۳۱۰t1 r4 = D0(r3);
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "TROJAN");
        }
        String str3 = strP;
        String strH0 = h0(r3.f۳۸۹۷a);
        String strY = y(r3, strB);
        String strL = L(map, "host");
        String str4 = strL == null ? "" : strL;
        String strL2 = L(map, "sni");
        if (strL2 == null) {
            String strL3 = L(map, "peer");
            str2 = strL3 == null ? "" : strL3;
        } else {
            str2 = strL2;
        }
        return new C۰۲۹۰m1(strK, str3, "TROJAN", r3.f۳۸۹۸b, r3.f۳۸۹۹c, strH0, strB, strY, str4, str2, r4.f۳۹۲۳a, r4.f۳۹۲۴b, r4.f۳۹۲۵c, r4.f۳۹۲۶d, null, r4.f۳۹۲۸f, r4.f۳۹۲۹g, r4.f۳۹۳۰h, r4.f۳۹۳۱i, r4.f۳۹۳۲j, r4.f۳۹۳۳k, r4.f۳۹۳۴l, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -4177920, -1, 4095);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x048d A[PHI: r0 r6
  0x048d: PHI (r0v39 org.json.JSONObject) = (r0v38 org.json.JSONObject), (r0v49 org.json.JSONObject) binds: [B:117:0x04ce, B:107:0x048b] A[DONT_GENERATE, DONT_INLINE]
  0x048d: PHI (r6v17 boolean) = (r6v15 boolean), (r6v18 boolean) binds: [B:117:0x04ce, B:107:0x048b] A[DONT_GENERATE, DONT_INLINE]] */
    public static String c(C۰۲۹۰m1 r49, int i3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i4, String str, boolean z3, boolean z4, boolean z5, String str2, String str3, String str4, boolean z6, String str5, boolean z7, boolean z8, boolean z9, int i5, boolean z10, String str6, boolean z11, boolean z12, boolean z13, String str7, String str8, boolean z14) throws JSONException {
        String str9;
        Object obj;
        String str10;
        boolean z15;
        boolean z16;
        boolean z17;
        JSONObject jSONObjectE0;
        JSONObject jSONObjectPut;
        String str11;
        String str12;
        JSONArray jSONArray;
        p۰۴۵m2.j.f(r49, "server");
        p۰۴۵m2.j.f(str2, "logLevel");
        p۰۴۵m2.j.f(str7, "mixedUser");
        p۰۴۵m2.j.f(str8, "mixedPass");
        String str13 = r49.f۳۷۹۳c;
        boolean zA = p۰۴۵m2.j.a(str13, "MASQUE");
        String str14 = r49.f۳۷۹۵d;
        if (zA) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log", new JSONObject().put("level", str2).put("timestamp", true));
            jSONObject.put("dns", q(str3, str4, z6, str6, z11, str5));
            JSONArray jSONArray2 = new JSONArray();
            if (z14) {
                jSONArray2.put(H0(i4, z3, z4, str, z13));
            }
            jSONArray2.put(J(i5, str7, str8, z10));
            jSONObject.put("inbounds", jSONArray2);
            jSONObject.put("outbounds", new JSONArray().put(A.k.n("type", "socks", "tag", "proxy").put("version", "5").put("server", "127.0.0.1").put("server_port", 11080)).put(new JSONObject().put("type", "direct").put("tag", "direct")));
            JSONObject jSONObjectQ0 = q0(i3, arrayList, arrayList2, arrayList3, z9, z7, z8, z12);
            JSONArray jSONArray3 = jSONObjectQ0.getJSONArray("rules");
            JSONObject jSONObjectPut2 = new JSONObject().put("ip_cidr", new JSONArray().put(str14.concat(p۰۷۱u2.g.z(str14, ':') ? "/128" : "/32"))).put("outbound", "direct");
            int i6 = (jSONArray3.length() <= 1 || !jSONArray3.getJSONObject(1).has("ip_is_private")) ? 1 : 2;
            JSONArray jSONArray4 = new JSONArray();
            for (int i7 = 0; i7 < i6; i7++) {
                jSONArray4.put(jSONArray3.get(i7));
            }
            jSONArray4.put(jSONObjectPut2);
            int length = jSONArray3.length();
            while (i6 < length) {
                jSONArray4.put(jSONArray3.get(i6));
                i6++;
            }
            jSONObjectQ0.put("rules", jSONArray4);
            jSONObject.put("route", jSONObjectQ0);
            String string = jSONObject.toString();
            p۰۴۵m2.j.e(string, "toString(...)");
            return string;
        }
        String str15 = r49.f۳۷۶۴A;
        if (str15 != null && !p۰۷۱u2.g.H(str15)) {
            return str15;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("log", new JSONObject().put("level", str2).put("timestamp", true));
        jSONObject2.put("dns", q(str3, str4, z6, str6, z11, str5));
        JSONArray jSONArray5 = new JSONArray();
        if (z14) {
            jSONArray5.put(H0(i4, z3, z4, str, z13));
        }
        jSONArray5.put(J(i5, str7, str8, z10));
        jSONObject2.put("inbounds", jSONArray5);
        JSONArray jSONArray6 = new JSONArray();
        boolean zA2 = p۰۴۵m2.j.a(str13, "WIREGUARD");
        String str16 = r49.f۳۷۹۹f;
        int i8 = r49.f۳۷۹۷e;
        if (!zA2) {
            str9 = "type";
            JSONObject jSONObjectPut3 = new JSONObject().put("tag", "proxy");
            int iHashCode = str13.hashCode();
            obj = "proxy";
            str10 = "tag";
            String str17 = r49.f۳۸۳۷z;
            switch (iHashCode) {
                case -1971924389:
                    z15 = false;
                    if (str13.equals("HYSTERIA2")) {
                        JSONObject jSONObjectPut4 = jSONObjectPut3.put(str9, "hysteria2").put("server", str14).put("server_port", i8).put("password", str16);
                        z16 = true;
                        JSONObject jSONObjectPut5 = new JSONObject().put("enabled", true);
                        String str18 = r49.f۳۸۰۷j;
                        jSONObjectPut4.put("tls", jSONObjectPut5.put("server_name", p۰۷۱u2.g.H(str18) ? str14 : str18));
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case -1811963194:
                    z15 = false;
                    if (str13.equals("TROJAN")) {
                        jSONObjectPut3.put(str9, "trojan").put("server", str14).put("server_port", i8).put("password", str16).put("tls", B0(r49));
                        JSONObject jSONObjectE1 = E0(r49);
                        if (jSONObjectE1 != null) {
                            jSONObjectPut3.put("transport", jSONObjectE1);
                        }
                        z16 = true;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 82408:
                    z15 = false;
                    if (str13.equals("SSH")) {
                        jSONObjectPut3.put(str9, "ssh").put("server", str14).put("server_port", i8);
                        if (!p۰۷۱u2.g.H(str17)) {
                            jSONObjectPut3.put("user", str17);
                        }
                        if (!p۰۷۱u2.g.H(str16)) {
                            jSONObjectPut3.put("password", str16);
                        }
                        z16 = true;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 2228360:
                    z15 = false;
                    if (str13.equals("HTTP")) {
                        jSONObjectPut3.put(str9, "http").put("server", str14).put("server_port", i8);
                        if (!p۰۷۱u2.g.H(str17)) {
                            jSONObjectPut3.put("username", str17);
                            jSONObjectPut3.put("password", str16);
                        }
                        if (p۰۴۵m2.j.a(r49.f۳۸۰۹k, "tls")) {
                            jSONObjectPut3.put("tls", B0(r49));
                        }
                        z16 = true;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 2586459:
                    z15 = false;
                    if (str13.equals("TUIC")) {
                        jSONObjectPut3.put(str9, "tuic").put("server", str14).put("server_port", i8).put("uuid", str16).put("congestion_control", "bbr").put("tls", B0(r49).put("enabled", true));
                        String str19 = r49.f۳۸۳۶y;
                        if (!p۰۷۱u2.g.H(str19)) {
                            jSONObjectPut3.put("password", str19);
                        }
                        z16 = true;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 79072527:
                    z17 = false;
                    if (str13.equals("SOCKS")) {
                        jSONObjectPut3.put(str9, "socks").put("server", str14).put("server_port", i8).put("version", "5");
                        if (!p۰۷۱u2.g.H(str17)) {
                            jSONObjectPut3.put("username", str17);
                            jSONObjectPut3.put("password", str16);
                        }
                        z15 = z17;
                        z16 = true;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 81755887:
                    z17 = false;
                    if (str13.equals("VLESS")) {
                        jSONObjectPut3.put(str9, "vless").put("server", str14).put("server_port", i8).put("uuid", str16).put("tls", B0(r49));
                        String str20 = r49.f۳۸۱۷o;
                        if (!p۰۷۱u2.g.H(str20)) {
                            jSONObjectPut3.put("flow", str20);
                        }
                        jSONObjectE0 = E0(r49);
                        if (jSONObjectE0 != null) {
                            jSONObjectPut3.put("transport", jSONObjectE0);
                        }
                        z15 = z17;
                        z16 = true;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 81785678:
                    if (str13.equals("VMESS")) {
                        JSONObject jSONObjectPut6 = jSONObjectPut3.put(str9, "vmess").put("server", str14).put("server_port", i8).put("uuid", str16);
                        z17 = false;
                        jSONObjectPut6.put("alter_id", 0).put("security", "auto").put("tls", B0(r49));
                        jSONObjectE0 = E0(r49);
                        if (jSONObjectE0 != null) {
                            jSONObjectPut3.put("transport", jSONObjectE0);
                        }
                        z15 = z17;
                        z16 = true;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 607540207:
                    if (str13.equals("SHADOWSOCKS")) {
                        JSONObject jSONObjectPut7 = jSONObjectPut3.put(str9, "shadowsocks").put("server", str14).put("server_port", i8);
                        String str21 = r49.f۳۸۳۴x;
                        if (p۰۷۱u2.g.H(str21)) {
                            str21 = "chacha20-ietf-poly1305";
                        }
                        jSONObjectPut7.put("method", str21).put("password", str16);
                        z16 = true;
                        z15 = false;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 814039995:
                    if (str13.equals("SHADOWTLS")) {
                        jSONObjectPut = jSONObjectPut3.put(str9, "shadowtls").put("server", str14).put("server_port", i8).put("version", 3);
                        jSONObjectPut.put("password", str16).put("tls", B0(r49).put("enabled", true));
                        z16 = true;
                        z15 = false;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                case 1935664015:
                    if (str13.equals("ANYTLS")) {
                        jSONObjectPut = jSONObjectPut3.put(str9, "anytls").put("server", str14).put("server_port", i8);
                        jSONObjectPut.put("password", str16).put("tls", B0(r49).put("enabled", true));
                        z16 = true;
                        z15 = false;
                        p۰۴۵m2.j.c(jSONObjectPut3);
                        jSONArray6 = jSONArray6;
                        jSONArray6.put(jSONObjectPut3);
                        break;
                    }
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
                default:
                    throw new IllegalArgumentException(A.k.g("Protocol ", str13, " is not supported by the sing-box engine"));
            }
        }
        JSONArray jSONArray7 = new JSONArray();
        JSONObject jSONObjectPut8 = new JSONObject().put("address", str14).put("port", i8).put("public_key", r49.C).put("allowed_ips", new JSONArray().put("0.0.0.0/0").put("::/0"));
        List listS = p۰۷۱u2.g.S(r49.f۳۷۶۷E, new char[]{','}, 0, 6);
        ArrayList arrayList4 = new ArrayList(Z1.p.W(listS));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList4.add(p۰۷۱u2.n.w(p۰۷۱u2.g.d0((String) it.next()).toString()));
        }
        if (arrayList4.size() != 3) {
            jSONArray = null;
        } else {
            if (!arrayList4.isEmpty()) {
                Iterator it2 = arrayList4.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Integer num = (Integer) it2.next();
                        if (num != null) {
                            Iterator it3 = it2;
                            if (new p۰۶۰r2.d(0, 255, 1).b(num.intValue())) {
                                it2 = it3;
                            }
                        }
                        jSONArray = null;
                    }
                }
            }
            jSONArray = new JSONArray();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                jSONArray.put((Integer) it4.next());
            }
        }
        if (jSONArray != null) {
            jSONObjectPut8.put("reserved", jSONArray);
        }
        str9 = "type";
        JSONObject jSONObjectN = A.k.n(str9, "wireguard", "tag", "proxy");
        String str22 = r49.f۳۷۶۵B;
        if (!p۰۷۱u2.g.H(str22)) {
            str16 = str22;
        }
        JSONObject jSONObjectPut9 = jSONObjectN.put("private_key", str16).put("peers", new JSONArray().put(jSONObjectPut8));
        JSONArray jSONArray8 = new JSONArray();
        List listS2 = p۰۷۱u2.g.S(r49.f۳۷۶۶D, new char[]{','}, 0, 6);
        ArrayList arrayList5 = new ArrayList(Z1.p.W(listS2));
        Iterator it5 = listS2.iterator();
        while (it5.hasNext()) {
            arrayList5.add(p۰۷۱u2.g.d0((String) it5.next()).toString());
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : arrayList5) {
            if (((String) obj2).length() > 0) {
                arrayList6.add(obj2);
            }
        }
        Iterator it6 = arrayList6.iterator();
        while (it6.hasNext()) {
            jSONArray8.put((String) it6.next());
        }
        if (jSONArray8.length() > 0) {
            jSONObjectPut9.put("address", jSONArray8);
        }
        int i9 = r49.f۳۸۳۳w0;
        if (i9 > 0) {
            jSONObjectPut9.put("mtu", H1.n.a(i9));
        }
        p۰۴۵m2.j.c(jSONObjectPut9);
        jSONObject2.put("endpoints", jSONArray7.put(jSONObjectPut9));
        obj = "proxy";
        str10 = "tag";
        z16 = true;
        z15 = false;
        boolean z18 = (!z5 || p۰۴۵m2.j.a(str13, "WIREGUARD")) ? z15 : z16;
        if (z18) {
            str11 = str10;
            str12 = "outbounds";
            jSONArray6.put(A.k.n(str9, "urltest", str11, "auto").put(str12, new JSONArray().put(obj)).put("url", "https://cp.cloudflare.com/generate_204").put("interval", "3m").put("tolerance", 50));
        } else {
            str11 = str10;
            str12 = "outbounds";
        }
        jSONArray6.put(new JSONObject().put(str9, "direct").put(str11, "direct"));
        jSONObject2.put(str12, jSONArray6);
        JSONObject jSONObjectQ1 = q0(i3, arrayList, arrayList2, arrayList3, z9, z7, z8, z12);
        if (z18) {
            jSONObjectQ1.put("final", "auto");
        }
        jSONObject2.put("route", jSONObjectQ1);
        String string2 = jSONObject2.toString();
        p۰۴۵m2.j.e(string2, "toString(...)");
        return string2;
    }

    public static C۰۲۹۰m1 c0(String str) throws IOException {
        C۰۳۰۴r1 r3 = z0(str);
        if (r3 == null) {
            return null;
        }
        String strH0 = h0(r3.f۳۸۹۷a);
        String strB0 = p۰۷۱u2.g.b0(strH0, ':');
        if (strB0.length() == 0) {
            return null;
        }
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "TUIC");
        }
        String str2 = strP;
        Map map = r3.f۳۹۰۰d;
        String strL = L(map, "sni");
        String str3 = strL == null ? "" : strL;
        String strX = p۰۷۱u2.g.X(strH0, ':', "");
        String strL2 = L(map, "alpn");
        return new C۰۲۹۰m1(strK, str2, "TUIC", r3.f۳۸۹۸b, r3.f۳۸۹۹c, strB0, "udp", "", null, str3, "tls", null, null, null, null, null, strL2 == null ? "" : strL2, null, null, false, 0, null, null, null, strX, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -16844544, -1, 4095);
    }

    public static String d(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((CharSequence) ((Y1.g) obj).f۶۷۶۲i).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList.isEmpty() ? "" : Z1.n.k0(arrayList, "&", "?", null, new C۰۳۱۷w(10), 28);
    }

    public static ArrayList d0(String str) {
        String string;
        if (str == null || (string = p۰۷۱u2.g.d0(str).toString()) == null) {
            return null;
        }
        String strN = p۰۷۱u2.g.N(p۰۷۱u2.g.N(string, "v"), "V");
        if (strN.length() == 0) {
            return null;
        }
        List<String> listS = p۰۷۱u2.g.S(strN, new char[]{'.'}, 0, 6);
        if (!listS.isEmpty()) {
            for (String str2 : listS) {
                if (str2.length() != 0) {
                    for (int i3 = 0; i3 < str2.length(); i3++) {
                        if (Character.isDigit(str2.charAt(i3))) {
                        }
                    }
                }
                return null;
            }
        }
        ArrayList arrayList = new ArrayList(Z1.p.W(listS));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            Integer numW = p۰۷۱u2.n.w((String) it.next());
            if (numW == null) {
                return null;
            }
            arrayList.add(numW);
        }
        return arrayList;
    }

    public static C۰۲۹۰m1 e(final C۰۲۹۰m1 r11, List list) {
        Object next;
        final int i3 = 4;
        final int i4 = 3;
        final int i5 = 2;
        final int i6 = 1;
        final int i7 = 0;
        if (list.isEmpty()) {
            return null;
        }
        for (p۰۴۱l2.c cVar : Z1.o.S(new p۰۴۱l2.c() { // from class: I1.l1
            @Override // p۰۴۱l2.c
            public final Object i(Object obj) {
                C۰۲۹۰m1 r4 = (C۰۲۹۰m1) obj;
                switch (i7) {
                    case 0:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r3 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r3.f۳۷۹۱b) && p۰۴۵m2.j.a(r4.f۳۷۹۵d, r3.f۳۷۹۵d) && r4.f۳۷۹۷e == r3.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r3.f۳۷۹۹f));
                    case 1:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r11.f۳۷۹۱b));
                    case 2:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r5 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r5.f۳۷۹۵d) && r4.f۳۷۹۷e == r5.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r5.f۳۷۹۹f));
                    case 3:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r6 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r6.f۳۷۹۵d) && r4.f۳۷۹۷e == r6.f۳۷۹۷e);
                    default:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r11.f۳۷۹۵d));
                }
            }
        }, new p۰۴۱l2.c() { // from class: I1.l1
            @Override // p۰۴۱l2.c
            public final Object i(Object obj) {
                C۰۲۹۰m1 r4 = (C۰۲۹۰m1) obj;
                switch (i6) {
                    case 0:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r3 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r3.f۳۷۹۱b) && p۰۴۵m2.j.a(r4.f۳۷۹۵d, r3.f۳۷۹۵d) && r4.f۳۷۹۷e == r3.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r3.f۳۷۹۹f));
                    case 1:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r11.f۳۷۹۱b));
                    case 2:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r5 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r5.f۳۷۹۵d) && r4.f۳۷۹۷e == r5.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r5.f۳۷۹۹f));
                    case 3:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r6 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r6.f۳۷۹۵d) && r4.f۳۷۹۷e == r6.f۳۷۹۷e);
                    default:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r11.f۳۷۹۵d));
                }
            }
        }, new p۰۴۱l2.c() { // from class: I1.l1
            @Override // p۰۴۱l2.c
            public final Object i(Object obj) {
                C۰۲۹۰m1 r4 = (C۰۲۹۰m1) obj;
                switch (i5) {
                    case 0:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r3 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r3.f۳۷۹۱b) && p۰۴۵m2.j.a(r4.f۳۷۹۵d, r3.f۳۷۹۵d) && r4.f۳۷۹۷e == r3.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r3.f۳۷۹۹f));
                    case 1:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r11.f۳۷۹۱b));
                    case 2:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r5 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r5.f۳۷۹۵d) && r4.f۳۷۹۷e == r5.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r5.f۳۷۹۹f));
                    case 3:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r6 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r6.f۳۷۹۵d) && r4.f۳۷۹۷e == r6.f۳۷۹۷e);
                    default:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r11.f۳۷۹۵d));
                }
            }
        }, new p۰۴۱l2.c() { // from class: I1.l1
            @Override // p۰۴۱l2.c
            public final Object i(Object obj) {
                C۰۲۹۰m1 r4 = (C۰۲۹۰m1) obj;
                switch (i4) {
                    case 0:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r3 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r3.f۳۷۹۱b) && p۰۴۵m2.j.a(r4.f۳۷۹۵d, r3.f۳۷۹۵d) && r4.f۳۷۹۷e == r3.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r3.f۳۷۹۹f));
                    case 1:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r11.f۳۷۹۱b));
                    case 2:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r5 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r5.f۳۷۹۵d) && r4.f۳۷۹۷e == r5.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r5.f۳۷۹۹f));
                    case 3:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r6 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r6.f۳۷۹۵d) && r4.f۳۷۹۷e == r6.f۳۷۹۷e);
                    default:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r11.f۳۷۹۵d));
                }
            }
        }, new p۰۴۱l2.c() { // from class: I1.l1
            @Override // p۰۴۱l2.c
            public final Object i(Object obj) {
                C۰۲۹۰m1 r4 = (C۰۲۹۰m1) obj;
                switch (i3) {
                    case 0:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r3 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r3.f۳۷۹۱b) && p۰۴۵m2.j.a(r4.f۳۷۹۵d, r3.f۳۷۹۵d) && r4.f۳۷۹۷e == r3.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r3.f۳۷۹۹f));
                    case 1:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۱b, r11.f۳۷۹۱b));
                    case 2:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r5 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r5.f۳۷۹۵d) && r4.f۳۷۹۷e == r5.f۳۷۹۷e && p۰۴۵m2.j.a(r4.f۳۷۹۹f, r5.f۳۷۹۹f));
                    case 3:
                        p۰۴۵m2.j.f(r4, "it");
                        C۰۲۹۰m1 r6 = r11;
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r6.f۳۷۹۵d) && r4.f۳۷۹۷e == r6.f۳۷۹۷e);
                    default:
                        p۰۴۵m2.j.f(r4, "it");
                        return Boolean.valueOf(p۰۴۵m2.j.a(r4.f۳۷۹۵d, r11.f۳۷۹۵d));
                }
            }
        })) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((Boolean) cVar.i(next)).booleanValue());
            C۰۲۹۰m1 r3 = (C۰۲۹۰m1) next;
            if (r3 != null) {
                return r3;
            }
        }
        return null;
    }

    public static C۰۲۹۰m1 e0(String str) throws IOException {
        String str2;
        C۰۳۰۴r1 r3 = z0(str);
        if (r3 == null) {
            return null;
        }
        Map map = r3.f۳۹۰۰d;
        String strB = B(L(map, "type"));
        C۰۳۱۰t1 r4 = D0(r3);
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "VLESS");
        }
        String str3 = strP;
        String strH0 = h0(r3.f۳۸۹۷a);
        String strY = y(r3, strB);
        String strL = L(map, "host");
        String str4 = strL == null ? "" : strL;
        String strL2 = L(map, "sni");
        if (strL2 == null) {
            String strL3 = L(map, "peer");
            str2 = strL3 == null ? "" : strL3;
        } else {
            str2 = strL2;
        }
        return new C۰۲۹۰m1(strK, str3, "VLESS", r3.f۳۸۹۸b, r3.f۳۸۹۹c, strH0, strB, strY, str4, str2, r4.f۳۹۲۳a, r4.f۳۹۲۴b, r4.f۳۹۲۵c, r4.f۳۹۲۶d, r4.f۳۹۲۷e, r4.f۳۹۲۸f, r4.f۳۹۲۹g, r4.f۳۹۳۰h, r4.f۳۹۳۱i, r4.f۳۹۳۲j, r4.f۳۹۳۳k, r4.f۳۹۳۴l, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -4194304, -1, 4095);
    }

    public static final C۰۲۹۰m1 f(p۰۴۵m2.u uVar, p۰۴۵m2.s sVar, p۰۴۵m2.u uVar2, p۰۴۵m2.u uVar3, p۰۴۵m2.u uVar4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        return new C۰۲۹۰m1(K(), str, str8, (String) uVar.f۹۳۱۲h, sVar.f۹۳۱۰h, str9, (String) uVar2.f۹۳۱۲h, (String) uVar3.f۹۳۱۲h, (String) uVar4.f۹۳۱۲h, str2, str3, str4, str5, null, null, str6, str7, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -106496, -1, 4095);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0175  */
    public static C۰۲۹۰m1 f0(String str) {
        String strOptString;
        boolean z3;
        boolean z4;
        Integer numW;
        int iOptInt;
        byte[] bArrO = o(p۰۷۱u2.g.b0(str, '#'));
        if (bArrO == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(new String(bArrO, p۰۷۱u2.a.f۱۱۶۰۰a));
        String strOptString2 = jSONObject.optString("add");
        String strOptString3 = jSONObject.optString("port");
        p۰۴۵m2.j.e(strOptString3, "optString(...)");
        Integer numW2 = p۰۷۱u2.n.w(strOptString3);
        int iIntValue = numW2 != null ? numW2.intValue() : jSONObject.optInt("port", -1);
        String strOptString4 = jSONObject.optString("id");
        p۰۴۵m2.j.c(strOptString2);
        if (strOptString2.length() != 0 && 1 <= iIntValue && iIntValue < 65536) {
            p۰۴۵m2.j.c(strOptString4);
            if (strOptString4.length() != 0) {
                String strB = B(jSONObject.optString("net"));
                String strK = K();
                String strOptString5 = jSONObject.optString("ps");
                if (p۰۷۱u2.g.H(strOptString5)) {
                    strOptString5 = "VMESS " + strOptString2 + ":" + iIntValue;
                }
                String str2 = strOptString5;
                p۰۴۵m2.j.e(str2, "ifBlank(...)");
                switch (strB) {
                    case "httpupgrade":
                    case "ws":
                        strOptString = jSONObject.optString("path");
                        if (p۰۷۱u2.g.H(strOptString)) {
                            strOptString = "/";
                        }
                        break;
                    case "kcp":
                        strOptString = jSONObject.optString("seed");
                        break;
                    case "grpc":
                        strOptString = jSONObject.optString("path");
                        break;
                    case "xhttp":
                        strOptString = jSONObject.optString("path");
                        if (p۰۷۱u2.g.H(strOptString)) {
                            strOptString = "/";
                        }
                        break;
                    default:
                        strOptString = "";
                        break;
                }
                String str3 = strOptString;
                p۰۴۵m2.j.c(str3);
                String strOptString6 = jSONObject.optString("host");
                p۰۴۵m2.j.e(strOptString6, "optString(...)");
                String strOptString7 = jSONObject.optString("sni");
                p۰۴۵m2.j.e(strOptString7, "optString(...)");
                String str4 = "tls";
                String strOptString8 = jSONObject.optString("tls");
                if (!p۰۴۵m2.j.a(strOptString8, "tls")) {
                    str4 = "reality";
                    if (!p۰۴۵m2.j.a(strOptString8, "reality")) {
                        str4 = "none";
                    }
                }
                String str5 = str4;
                String strOptString9 = jSONObject.optString("pbk");
                String strH = A.k.h(strOptString9, "optString(...)", jSONObject, "sid", "optString(...)");
                String strOptString10 = jSONObject.optString("fp");
                String strH2 = A.k.h(strOptString10, "optString(...)", jSONObject, "alpn", "optString(...)");
                String strOptString11 = jSONObject.optString("cs");
                String strH3 = A.k.h(strOptString11, "optString(...)", jSONObject, "cp", "optString(...)");
                if (!p۰۴۵m2.j.a(jSONObject.optString("esr"), "1")) {
                    z3 = true;
                    if (jSONObject.optInt("esr", 0) != 1) {
                        z4 = false;
                    }
                    String strOptString12 = jSONObject.optString("tut");
                    p۰۴۵m2.j.e(strOptString12, "optString(...)");
                    numW = p۰۷۱u2.n.w(strOptString12);
                    if (numW != null) {
                        iOptInt = numW.intValue();
                    } else {
                        iOptInt = jSONObject.optInt("tut", 0);
                    }
                    int i3 = iOptInt;
                    String strOptString13 = jSONObject.optString("echConfigList");
                    p۰۴۵m2.j.e(strOptString13, "optString(...)");
                    return new C۰۲۹۰m1(strK, str2, "VMESS", strOptString2, iIntValue, strOptString4, strB, str3, strOptString6, strOptString7, str5, strOptString9, strH, null, null, strOptString10, strH2, strOptString11, strH3, z4, i3, strOptString13, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -4169728, -1, 4095);
                }
                z3 = true;
                z4 = z3;
                String strOptString14 = jSONObject.optString("tut");
                p۰۴۵m2.j.e(strOptString14, "optString(...)");
                numW = p۰۷۱u2.n.w(strOptString14);
                if (numW != null) {
                    iOptInt = numW.intValue();
                } else {
                    iOptInt = jSONObject.optInt("tut", 0);
                }
                int i4 = iOptInt;
                String strOptString15 = jSONObject.optString("echConfigList");
                p۰۴۵m2.j.e(strOptString15, "optString(...)");
                return new C۰۲۹۰m1(strK, str2, "VMESS", strOptString2, iIntValue, strOptString4, strB, str3, strOptString6, strOptString7, str5, strOptString9, strH, null, null, strOptString10, strH2, strOptString11, strH3, z4, i4, strOptString15, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -4169728, -1, 4095);
            }
        }
        return null;
    }

    public static final String g(Map map, String... strArr) {
        for (String str : strArr) {
            Object obj = map.get(str);
            if (obj != null) {
                return obj.toString();
            }
        }
        return "";
    }

    public static C۰۲۹۰m1 g0(String str) throws IOException {
        Integer numW;
        C۰۳۰۴r1 r3 = z0(str);
        if (r3 == null) {
            return null;
        }
        String strH0 = h0(r3.f۳۸۹۷a);
        if (strH0.length() == 0) {
            return null;
        }
        String strK = K();
        String strP = r3.f۳۹۰۱e;
        if (p۰۷۱u2.g.H(strP)) {
            strP = p(r3, "WIREGUARD");
        }
        String str2 = strP;
        Map map = r3.f۳۹۰۰d;
        String strM = M(map, "publickey");
        String str3 = strM == null ? "" : strM;
        String strM2 = M(map, "address");
        String str4 = strM2 == null ? "" : strM2;
        String strM3 = M(map, "reserved");
        String str5 = strM3 == null ? "" : strM3;
        String strM4 = M(map, "mtu");
        return new C۰۲۹۰m1(strK, str2, "WIREGUARD", r3.f۳۸۹۸b, r3.f۳۸۹۹c, strH0, "udp", "", null, null, "none", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, strH0, str3, str4, str5, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, (strM4 == null || (numW = p۰۷۱u2.n.w(strM4)) == null) ? 0 : numW.intValue(), null, -2013267200, -1, 3071);
    }

    public static final Map h(Map map, String str) {
        Object obj = map.get(str);
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public static String h0(String str) throws IOException {
        if (!p۰۷۱u2.g.z(str, '%')) {
            return str;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        int i3 = 0;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' && i3 + 2 < str.length()) {
                int i4 = i3 + 3;
                String strSubstring = str.substring(i3 + 1, i4);
                p۰۴۵m2.j.e(strSubstring, "substring(...)");
                Integer numV = p۰۷۱u2.n.v(16, strSubstring);
                if (numV != null) {
                    byteArrayOutputStream.write(numV.intValue());
                    i3 = i4;
                }
            }
            if (cCharAt < 128) {
                byteArrayOutputStream.write(cCharAt);
            } else {
                byte[] bytes = String.valueOf(cCharAt).getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
                p۰۴۵m2.j.e(bytes, "getBytes(...)");
                byteArrayOutputStream.write(bytes);
            }
            i3++;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        p۰۴۵m2.j.e(byteArray, "toByteArray(...)");
        return new String(byteArray, p۰۷۱u2.a.f۱۱۶۰۰a);
    }

    public static final String i(Map map, String... strArr) {
        if (map == null) {
            return "";
        }
        for (String str : strArr) {
            Object obj = map.get(str);
            if (obj != null) {
                return obj.toString();
            }
        }
        return "";
    }

    public static String i0(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        byte[] bytes = str.getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
        p۰۴۵m2.j.e(bytes, "getBytes(...)");
        for (byte b3 : bytes) {
            int i3 = b3 & 255;
            char c3 = (char) i3;
            if (('A' > c3 || c3 >= '[') && (('a' > c3 || c3 >= '{') && (('0' > c3 || c3 >= ':') && !p۰۷۱u2.g.z("-._~", c3)))) {
                sb.append('%');
                sb.append(String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1)));
            } else {
                sb.append(c3);
            }
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static final boolean j(Map map) {
        Object obj = map.get("tls");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return p۰۷۱u2.n.p((String) obj, "true");
        }
        return false;
    }

    public static void j0(Socket socket) {
        AbstractC۰۳۲۴z0 r3 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
        if (r3 == null) {
            return;
        }
        try {
            r3.protect(socket);
        } catch (Throwable unused) {
        }
    }

    public static void k(Context context, K k2) {
        Object objS;
        p۰۴۵m2.j.f(context, "context");
        p۰۴۵m2.j.f(k2, "engine");
        try {
            objS = new JSONObject(p۰۳۴j2.k.T(t(context))).optString("engine");
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        String str = (String) objS;
        if (str == null || str.equals(k2.name())) {
            try {
                t(context).delete();
            } catch (Throwable th2) {
                Y0.d.s(th2);
            }
        }
    }

    public static Y1.g k0(String str) throws IOException {
        if (str.length() == 0) {
            return new Y1.g("", "");
        }
        String strH0 = h0(str);
        if (p۰۷۱u2.g.z(strH0, ':')) {
            return new Y1.g(p۰۷۱u2.g.b0(strH0, ':'), p۰۷۱u2.g.X(strH0, ':', strH0));
        }
        byte[] bArrO = o(str);
        String str2 = bArrO != null ? new String(bArrO, p۰۷۱u2.a.f۱۱۶۰۰a) : null;
        return (str2 == null || !p۰۷۱u2.g.z(str2, ':')) ? new Y1.g(strH0, "") : new Y1.g(p۰۷۱u2.g.b0(str2, ':'), p۰۷۱u2.g.X(str2, ':', str2));
    }

    public static Class l(K k2) {
        p۰۴۵m2.j.f(k2, "engine");
        int iOrdinal = k2.ordinal();
        if (iOrdinal == 0) {
            return XrayVpnService.class;
        }
        if (iOrdinal == 1) {
            return SingBoxVpnService.class;
        }
        if (iOrdinal == 2) {
            return MihomoVpnService.class;
        }
        throw new B1.c();
    }

    public static final void l0(ArrayList arrayList, String str, String str2) {
        arrayList.add("    " + str + ": " + str2);
    }

    public static String m(Context context) {
        Object objS;
        String processName;
        p۰۴۵m2.j.f(context, "context");
        if (Build.VERSION.SDK_INT >= 28 && (processName = Application.getProcessName()) != null) {
            if (processName.length() <= 0) {
                processName = null;
            }
            if (processName != null) {
                return processName;
            }
        }
        try {
            String str = new String(p۰۳۴j2.k.S(new File("/proc/self/cmdline")), p۰۷۱u2.a.f۱۱۶۰۰a);
            int length = str.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length) {
                char cCharAt = str.charAt(!z3 ? i3 : length);
                boolean z4 = p۰۴۵m2.j.g(cCharAt, 32) <= 0 || cCharAt == 0;
                if (z3) {
                    if (!z4) {
                        break;
                    }
                    length--;
                } else if (z4) {
                    i3++;
                } else {
                    z3 = true;
                }
            }
            objS = str.subSequence(i3, length + 1).toString();
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        String str2 = (String) objS;
        if (str2 != null) {
            String str3 = str2.length() > 0 ? str2 : null;
            if (str3 != null) {
                return str3;
            }
        }
        String packageName = context.getPackageName();
        p۰۴۵m2.j.e(packageName, "getPackageName(...)");
        return packageName;
    }

    public static final void m0(ArrayList arrayList, String str, String str2) {
        arrayList.add("    " + str + ": " + str2);
    }

    public static C۰۲۹۳n1 n(String str) {
        Object objS;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("engine");
            p۰۴۵m2.j.e(string, "getString(...)");
            K kValueOf = K.valueOf(string);
            String string2 = jSONObject.getString("config");
            p۰۴۵m2.j.c(string2);
            if (p۰۷۱u2.g.H(string2)) {
                return null;
            }
            String strOptString = jSONObject.optString("name", "");
            p۰۴۵m2.j.e(strOptString, "optString(...)");
            boolean zOptBoolean = jSONObject.optBoolean("proxyOnly", false);
            String strOptString2 = jSONObject.optString("serverJson", "");
            p۰۴۵m2.j.c(strOptString2);
            String str2 = strOptString2.length() > 0 ? strOptString2 : null;
            String strOptString3 = jSONObject.optString("settingsJson", "");
            p۰۴۵m2.j.c(strOptString3);
            String str3 = strOptString3.length() > 0 ? strOptString3 : null;
            String strOptString4 = jSONObject.optString("panelDohUrl", "");
            p۰۴۵m2.j.c(strOptString4);
            String str4 = strOptString4.length() > 0 ? strOptString4 : null;
            boolean zOptBoolean2 = jSONObject.optBoolean("panelDohOverridden", false);
            int iOptInt = jSONObject.optInt("socksPort", -1);
            int iOptInt2 = jSONObject.optInt("httpPort", -1);
            String strOptString5 = jSONObject.optString("aetherExitJson", "");
            p۰۴۵m2.j.c(strOptString5);
            objS = new C۰۲۹۳n1(kValueOf, string2, strOptString, zOptBoolean, str2, str3, str4, zOptBoolean2, iOptInt, iOptInt2, strOptString5.length() > 0 ? strOptString5 : null);
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return (C۰۲۹۳n1) (objS instanceof Y1.i ? null : objS);
    }

    public static String n0(C۰۲۹۰m1 r4) {
        int length = r4.f۳۸۳۷z.length();
        String str = r4.f۳۸۳۷z;
        String str2 = r4.f۳۷۹۹f;
        if (length <= 0 || str2.length() <= 0) {
            if (str.length() > 0) {
                return i0(str).concat("@");
            }
            return str2.length() > 0 ? A.k.g(":", i0(str2), "@") : "";
        }
        return i0(str) + ":" + i0(str2) + "@";
    }

    public static byte[] o(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = str.charAt(i3);
            if (!p۰۶۷t2.i.g(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        String strS = p۰۷۱u2.n.s(p۰۷۱u2.n.s(string, '-', '+'), '_', '/');
        byte[] bArrDecode = null;
        if (strS.length() == 0) {
            return null;
        }
        try {
            try {
                return Base64.decode(strS + p۰۷۱u2.n.r((4 - (strS.length() % 4)) % 4, "="), 2);
            } catch (IllegalArgumentException unused) {
                bArrDecode = Base64.decode(p۰۷۱u2.g.f0(strS, '='), 2);
                return bArrDecode;
            }
        } catch (IllegalArgumentException unused2) {
            return bArrDecode;
        }
    }

    public static String o0(String str) {
        String string = p۰۷۱u2.g.d0(str).toString();
        for (int i3 = 0; i3 < string.length(); i3++) {
            char cCharAt = string.charAt(i3);
            if (cCharAt == '+' || cCharAt == '/' || cCharAt == '=') {
                try {
                    byte[] bArrDecode = Base64.decode(string, 2);
                    if (bArrDecode.length != 32) {
                        return string;
                    }
                    String strEncodeToString = Base64.encodeToString(bArrDecode, 11);
                    p۰۴۵m2.j.e(strEncodeToString, "encodeToString(...)");
                    return strEncodeToString;
                } catch (IllegalArgumentException unused) {
                    return string;
                }
            }
        }
        return string;
    }

    public static String p(C۰۳۰۴r1 r3, String str) {
        return str + " " + r3.f۳۸۹۸b + ":" + r3.f۳۸۹۹c;
    }

    public static void p0(Throwable th) {
        Context context = f۳۴۲۸c;
        if (context == null) {
            return;
        }
        try {
            Thread threadCurrentThread = Thread.currentThread();
            p۰۴۵m2.j.e(threadCurrentThread, "currentThread(...)");
            L0(context, threadCurrentThread, th);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    public static JSONObject q(String str, String str2, boolean z3, String str3, boolean z4, String str4) throws JSONException {
        Object objS;
        String str5;
        JSONObject jSONObjectPut;
        String rawPath;
        String host;
        String str6 = str4 == null ? p۰۷۱u2.n.u(str, "https://", false) ? str : null : str4;
        String str7 = "dns.google";
        if (str6 != null) {
            try {
                objS = new URI(str6);
            } catch (Throwable th) {
                objS = Y0.d.s(th);
            }
            if (objS instanceof Y1.i) {
                objS = null;
            }
            URI uri = (URI) objS;
            if (uri != null && (host = uri.getHost()) != null) {
                str7 = host;
            }
            JSONObject jSONObjectPut2 = A.k.n("type", "https", "tag", "remote").put("server", str7);
            if (uri == null || (rawPath = uri.getRawPath()) == null) {
                str5 = "/dns-query";
            } else {
                str5 = p۰۷۱u2.g.H(rawPath) ^ true ? rawPath : null;
                if (str5 == null) {
                    str5 = "/dns-query";
                }
            }
            jSONObjectPut = jSONObjectPut2.put("path", str5);
            if (uri != null && uri.getPort() > 0) {
                jSONObjectPut.put("server_port", uri.getPort());
            }
            for (int i3 = 0; i3 < str7.length(); i3++) {
                if (Character.isLetter(str7.charAt(i3))) {
                    jSONObjectPut.put("domain_resolver", "local");
                    break;
                }
            }
        } else {
            jSONObjectPut = z3 ? A.k.n("type", "https", "tag", "remote").put("server", "dns.google").put("domain_resolver", "local") : A.k.n("type", "udp", "tag", "remote").put("server", str);
        }
        JSONArray jSONArrayPut = new JSONArray().put(jSONObjectPut).put(A.k.n("type", "udp", "tag", "local").put("server", str2));
        JSONObject jSONObjectPut3 = new JSONObject().put("servers", jSONArrayPut);
        if (z4) {
            jSONArrayPut.put(A.k.n("type", "fakeip", "tag", "fakeip").put("inet4_range", "198.18.0.0/15").put("inet6_range", "2001:2::/48"));
            jSONObjectPut3.put("rules", new JSONArray().put(new JSONObject().put("action", "route").put("server", "fakeip")));
        }
        jSONObjectPut3.put("final", "remote");
        if (str3 != null) {
            jSONObjectPut3.put("strategy", str3);
        }
        return jSONObjectPut3;
    }

    public static JSONObject q0(int i3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z3, boolean z4, boolean z5, boolean z6) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        if (z6) {
            jSONArray.put(new JSONObject().put("action", "sniff"));
        }
        jSONArray.put(new JSONObject().put("protocol", "dns").put("action", "hijack-dns"));
        if (z3) {
            jSONArray.put(new JSONObject().put("ip_is_private", true).put("outbound", "direct"));
        }
        if (z5) {
            jSONArray.put(new JSONObject().put("network", "udp").put("port", 443).put("action", "reject"));
        }
        if (z4) {
            jSONArray2.put(s0("geosite-category-ads-all", "geosite-category-ads-all.srs", "https://raw.githubusercontent.com/SagerNet/sing-geosite/rule-set/geosite-category-ads-all.srs"));
            jSONArray.put(new JSONObject().put("rule_set", "geosite-category-ads-all").put("action", "reject"));
        }
        JSONObject jSONObject = new JSONObject();
        if (i3 == 3) {
            r0(jSONArray, arrayList, "direct");
            r0(jSONArray, arrayList2, "proxy");
            r0(jSONArray, arrayList3, "block");
        } else {
            JSONObject jSONObjectPut = new JSONObject().put("rule_set", new JSONArray().put("geosite-ir").put("geoip-ir"));
            if (i3 == 1) {
                jSONObjectPut.put("outbound", "proxy");
            } else if (i3 != 2) {
                jSONObjectPut.put("outbound", "direct");
            } else {
                jSONObjectPut.put("action", "reject");
            }
            jSONArray.put(jSONObjectPut);
            jSONArray2.put(s0("geosite-ir", "geosite-ir.srs", "https://raw.githubusercontent.com/Chocolate4U/Iran-sing-box-rules/rule-set/geosite-ir.srs")).put(s0("geoip-ir", "geoip-ir.srs", "https://raw.githubusercontent.com/Chocolate4U/Iran-sing-box-rules/rule-set/geoip-ir.srs"));
        }
        if (jSONArray2.length() > 0) {
            jSONObject.put("rule_set", jSONArray2);
        }
        jSONObject.put("rules", jSONArray);
        jSONObject.put("final", "proxy");
        jSONObject.put("auto_detect_interface", true);
        jSONObject.put("default_domain_resolver", "local");
        return jSONObject;
    }

    public static String r(C۰۲۹۳n1 r3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("engine", r3.f۳۸۵۴a.name());
        jSONObject.put("config", r3.f۳۸۵۵b);
        jSONObject.put("name", r3.f۳۸۵۶c);
        jSONObject.put("proxyOnly", r3.f۳۸۵۷d);
        Object obj = r3.f۳۸۵۸e;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("serverJson", obj);
        Object obj2 = r3.f۳۸۵۹f;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("settingsJson", obj2);
        Object obj3 = r3.f۳۸۶۰g;
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        jSONObject.put("panelDohUrl", obj3);
        jSONObject.put("panelDohOverridden", r3.f۳۸۶۱h);
        jSONObject.put("socksPort", r3.f۳۸۶۲i);
        jSONObject.put("httpPort", r3.f۳۸۶۳j);
        Object obj4 = r3.f۳۸۶۴k;
        if (obj4 == null) {
            obj4 = JSONObject.NULL;
        }
        jSONObject.put("aetherExitJson", obj4);
        String string = jSONObject.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static final void r0(JSONArray jSONArray, ArrayList arrayList, String str) throws JSONException {
        if (arrayList.isEmpty()) {
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray2.put((String) it.next());
        }
        JSONObject jSONObjectPut = new JSONObject().put("domain", jSONArray2);
        if (str.equals("block")) {
            jSONObjectPut.put("action", "reject");
        } else {
            jSONObjectPut.put("outbound", str);
        }
        jSONArray.put(jSONObjectPut);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String s(C۰۲۹۰m1 r25) throws JSONException, IOException {
        String strI0;
        StringBuilder sb;
        p۰۴۵m2.j.f(r25, "config");
        String str = r25.f۳۷۹۳c;
        boolean zA = p۰۴۵m2.j.a(str, "MASQUE");
        String str2 = "";
        String str3 = r25.f۳۷۶۴A;
        if (zA) {
            return str3 == null ? "" : str3;
        }
        boolean zA2 = p۰۴۵m2.j.a(str, "AETHER");
        String str4 = r25.f۳۷۹۵d;
        int i3 = r25.f۳۷۹۷e;
        String str5 = r25.f۳۷۹۱b;
        if (zA2) {
            J1.x.f۴۲۲۶j.getClass();
            J1.x xVarK = F2.n.k(r25.f۳۷۸۰R);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("protocol", xVarK.f۴۲۳۴h);
            J1.C.f۴۰۶۴i.getClass();
            linkedHashMap.put("scan", F2.n.m(r25.f۳۷۸۴V).f۴۰۶۹h);
            J1.q.f۴۱۹۷i.getClass();
            String str6 = r25.f۳۷۸۵W;
            if (F2.n.j(str6) != J1.q.f۴۱۹۸j) {
                linkedHashMap.put("noize", F2.n.j(str6).f۴۲۰۱h);
            }
            EnumC۰۳۳۲h.f۴۱۵۴i.getClass();
            linkedHashMap.put("ip", F2.n.i(r25.f۳۸۰۰f0).f۴۱۵۸h);
            String str7 = r25.f۳۸۰۲g0;
            if (!p۰۷۱u2.g.H(str7)) {
                linkedHashMap.put("dns", p۰۷۱u2.g.d0(str7).toString());
            }
            String strE0 = p۰۰۰a.a.e0(r25.f۳۸۰۴h0);
            if (strE0 != null) {
                if (strE0.length() <= 0) {
                    strE0 = null;
                }
                if (strE0 != null) {
                    linkedHashMap.put("exit_loc", strE0);
                }
            }
            if (xVarK.a()) {
                J1.G.f۴۰۸۴i.getClass();
                linkedHashMap.put("transport", F2.n.p(r25.f۳۷۸۱S).f۴۰۸۹h);
                String str8 = r25.f۳۷۸۷Y;
                if (!p۰۷۱u2.g.H(str8)) {
                    linkedHashMap.put("sni", p۰۷۱u2.g.d0(str8).toString());
                }
                if (r25.f۳۷۸۸Z) {
                    linkedHashMap.put("fragment", "1");
                    J1.A aS0 = p۰۳۶k0.c.s0(r25.f۳۷۹۰a0, J1.A.f۴۰۵۷c);
                    if (aS0 != null) {
                        linkedHashMap.put("fragment_size", aS0.toString());
                    }
                    J1.A aS1 = p۰۳۶k0.c.s0(r25.f۳۷۹۲b0, J1.A.f۴۰۵۸d);
                    if (aS1 != null) {
                        linkedHashMap.put("fragment_delay", aS1.toString());
                    }
                }
                if (r25.f۳۷۹۴c0) {
                    linkedHashMap.put("ech", "1");
                    String str9 = r25.f۳۷۹۶d0;
                    if (!p۰۷۱u2.g.H(str9)) {
                        linkedHashMap.put("ech_dns", p۰۷۱u2.g.d0(str9).toString());
                    }
                    String str10 = r25.f۳۷۹۸e0;
                    if (!p۰۷۱u2.g.H(str10)) {
                        linkedHashMap.put("ech_domain", p۰۷۱u2.g.d0(str10).toString());
                    }
                }
                EnumC۰۳۲۸d.f۴۱۲۸y.getClass();
                linkedHashMap.put("fingerprint", F2.n.h(r25.f۳۷۸۶X).f۴۱۳۰h);
            }
            if (xVarK.b()) {
                C۰۳۲۷c r4 = p۰۰۰a.a.g0(r25.f۳۷۸۲T);
                if (r4 != null) {
                    linkedHashMap.put("outer", r4.toString());
                }
                C۰۳۲۷c r5 = p۰۰۰a.a.g0(r25.f۳۷۸۳U);
                if (r5 != null) {
                    linkedHashMap.put("inner", r5.toString());
                }
            }
            EnumC۰۳۲۶b.f۴۱۱۶i.getClass();
            EnumC۰۳۲۶b r6 = F2.n.g(r25.f۳۸۱۲l0);
            EnumC۰۳۲۶b r7 = EnumC۰۳۲۶b.f۴۱۱۷j;
            if (r6 != r7) {
                linkedHashMap.put("psiphon", r6.f۴۱۲۳h);
                J1.z.f۴۲۴۰i.getClass();
                linkedHashMap.put("psiphon_mode", F2.n.l(r25.f۳۸۱۴m0).f۴۲۴۵h);
                String str11 = r25.f۳۸۱۸o0;
                if (!p۰۷۱u2.g.H(str11)) {
                    linkedHashMap.put("cdn_ips", p۰۷۱u2.g.d0(str11).toString());
                }
                String str12 = r25.p0;
                if (!p۰۷۱u2.g.H(str12)) {
                    linkedHashMap.put("cdn_sni", p۰۷۱u2.g.d0(str12).toString());
                }
                J1.y.f۴۲۳۶i.getClass();
                String strS = F2.n.s(F2.n.t(r25.f۳۸۱۶n0));
                if (strS != null) {
                    if (strS.length() <= 0) {
                        strS = null;
                    }
                    if (strS != null) {
                        linkedHashMap.put("cdn_sets", strS);
                    }
                }
                String str13 = r25.f۳۸۲۱q0;
                if (!p۰۷۱u2.g.H(str13)) {
                    linkedHashMap.put("region", p۰۷۱u2.g.d0(str13).toString());
                }
                if (!r25.f۳۸۲۳r0) {
                    linkedHashMap.put("psiphon_bundled", "0");
                }
            }
            EnumC۰۳۲۶b r8 = F2.n.g(r25.f۳۸۲۵s0);
            if (r8 != r7) {
                linkedHashMap.put("tor", r8.f۴۱۲۳h);
                J1.E.f۴۰۷۲i.getClass();
                linkedHashMap.put("tor_bridges", F2.n.n(r25.f۳۸۲۷t0).f۴۰۷۸h);
                List listK = p۰۷۱u2.g.K(r25.f۳۸۲۹u0);
                ArrayList arrayList = new ArrayList(Z1.p.W(listK));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList.add(p۰۷۱u2.g.d0((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    linkedHashMap.put("bridges", Z1.n.k0(arrayList2, ";", null, null, null, 62));
                }
                J1.F.f۴۰۷۹i.getClass();
                linkedHashMap.put("tor_relays", F2.n.o(r25.f۳۸۳۱v0).f۴۰۸۳h);
            }
            String str14 = r25.f۳۸۰۶i0;
            if (!p۰۷۱u2.g.H(str14)) {
                linkedHashMap.put("exit_node", p۰۷۱u2.g.d0(str14).toString());
            }
            if (!xVarK.b()) {
                Integer numValueOf = Integer.valueOf(i3);
                if (i3 <= 0) {
                    numValueOf = null;
                }
                C۰۳۲۷c r3 = p۰۰۰a.a.f0(str4, numValueOf != null ? numValueOf.toString() : null);
                String string = r3 != null ? r3.toString() : null;
                if (string != null) {
                    str2 = string;
                }
            }
            Set setEntrySet = linkedHashMap.entrySet();
            p۰۴۵m2.j.e(setEntrySet, "<get-entries>(...)");
            String strK0 = Z1.n.k0(setEntrySet, "&", null, null, new C۰۳۱۷w(11), 30);
            StringBuilder sb2 = new StringBuilder("aether://");
            sb2.append(str2);
            if (strK0.length() > 0) {
                sb2.append('?');
                sb2.append(strK0);
            }
            sb2.append('#');
            sb2.append(p۰۳۶k0.c.v0(str5));
            String string2 = sb2.toString();
            p۰۴۵m2.j.e(string2, "toString(...)");
            return string2;
        }
        if (str3 != null && !p۰۷۱u2.g.H(str3)) {
            return str3;
        }
        int iHashCode = str.hashCode();
        String str15 = r25.f۳۸۰۹k;
        String str16 = r25.f۳۸۱۹p;
        String str17 = r25.f۳۸۲۰q;
        String str18 = r25.f۳۸۰۷j;
        String str19 = r25.f۳۷۹۹f;
        switch (iHashCode) {
            case -1971924389:
                if (!str.equals("HYSTERIA2")) {
                    return "";
                }
                String strD = d(X.d.F(new Y1.g("sni", str18)));
                String strI1 = i0(str19);
                String strV = v(r25);
                strI0 = i0(str5);
                sb = new StringBuilder("hysteria2://");
                sb.append(strI1);
                sb.append("@");
                sb.append(strV);
                sb.append(strD);
                break;
                break;
            case -1811963194:
                if (!str.equals("TROJAN")) {
                    return "";
                }
                String strD2 = d(A0(r25, false));
                String strI2 = i0(str19);
                String strV2 = v(r25);
                strI0 = i0(str5);
                sb = new StringBuilder("trojan://");
                sb.append(strI2);
                sb.append("@");
                sb.append(strV2);
                sb.append(strD2);
                break;
                break;
            case 82408:
                if (!str.equals("SSH")) {
                    return "";
                }
                return "ssh://" + n0(r25) + v(r25) + "#" + i0(str5);
            case 2228360:
                if (!str.equals("HTTP")) {
                    return "";
                }
                return (p۰۴۵m2.j.a(str15, "tls") ? "https" : "http") + "://" + n0(r25) + v(r25) + "#" + i0(str5);
            case 2586459:
                if (!str.equals("TUIC")) {
                    return "";
                }
                String strD3 = d(Z1.o.S(new Y1.g("sni", str18), new Y1.g("congestion_control", "bbr"), new Y1.g("alpn", str17)));
                String str20 = r25.f۳۸۳۶y;
                String strI3 = str20.length() > 0 ? i0(str19) + ":" + i0(str20) : i0(str19);
                String strV3 = v(r25);
                strI0 = i0(str5);
                sb = new StringBuilder("tuic://");
                sb.append(strI3);
                sb.append("@");
                sb.append(strV3);
                sb.append(strD3);
                break;
                break;
            case 79072527:
                if (!str.equals("SOCKS")) {
                    return "";
                }
                return "socks://" + n0(r25) + v(r25) + "#" + i0(str5);
            case 81755887:
                if (!str.equals("VLESS")) {
                    return "";
                }
                String strD4 = d(Z1.n.q0(X.d.F(new Y1.g("encryption", "none")), A0(r25, true)));
                String strI4 = i0(str19);
                String strV4 = v(r25);
                strI0 = i0(str5);
                sb = new StringBuilder("vless://");
                sb.append(strI4);
                sb.append("@");
                sb.append(strV4);
                sb.append(strD4);
                break;
                break;
            case 81785678:
                if (!str.equals("VMESS")) {
                    return "";
                }
                JSONObject jSONObjectPut = A.k.n("v", "2", "ps", str5).put("add", str4).put("port", String.valueOf(i3)).put("id", str19).put("aid", "0").put("scy", "auto").put("net", r25.f۳۸۰۱g).put("type", "none").put("host", r25.f۳۸۰۵i).put("path", r25.f۳۸۰۳h);
                String str21 = str15;
                if (p۰۴۵m2.j.a(str21, "none")) {
                    str21 = "";
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("tls", str21).put("sni", str18).put("fp", str16).put("alpn", str17).put("cs", r25.f۳۸۲۲r).put("cp", r25.f۳۸۲۴s).put("esr", r25.f۳۸۲۶t ? "1" : "");
                int i4 = r25.f۳۸۲۸u;
                String string3 = jSONObjectPut2.put("tut", i4 > 0 ? String.valueOf(i4) : "").put("echConfigList", r25.f۳۸۳۰v).put("pbk", r25.f۳۸۱۱l).put("sid", r25.f۳۸۱۳m).toString();
                p۰۴۵m2.j.e(string3, "toString(...)");
                byte[] bytes = string3.getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
                p۰۴۵m2.j.e(bytes, "getBytes(...)");
                return "vmess://" + Base64.encodeToString(bytes, 2);
            case 607540207:
                if (!str.equals("SHADOWSOCKS")) {
                    return "";
                }
                String str22 = r25.f۳۸۳۴x;
                if (p۰۷۱u2.g.H(str22)) {
                    str22 = "chacha20-ietf-poly1305";
                }
                byte[] bytes2 = (str22 + ":" + str19).getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
                p۰۴۵m2.j.e(bytes2, "getBytes(...)");
                return "ss://" + Base64.encodeToString(bytes2, 11) + "@" + v(r25) + "#" + i0(str5);
            case 1845823776:
                if (!str.equals("WIREGUARD")) {
                    return "";
                }
                Y1.g gVar = new Y1.g("publickey", r25.C);
                Y1.g gVar2 = new Y1.g("address", r25.f۳۷۶۶D);
                Y1.g gVar3 = new Y1.g("reserved", r25.f۳۷۶۷E);
                int i5 = r25.f۳۸۳۳w0;
                String strD5 = d(Z1.o.S(gVar, gVar2, gVar3, new Y1.g("mtu", i5 > 0 ? String.valueOf(i5) : "")));
                String strI5 = i0(r25.f۳۷۶۵B);
                String strV5 = v(r25);
                strI0 = i0(str5);
                sb = new StringBuilder("wireguard://");
                sb.append(strI5);
                sb.append("@");
                sb.append(strV5);
                sb.append(strD5);
                break;
                break;
            case 1935664015:
                if (!str.equals("ANYTLS")) {
                    return "";
                }
                String strD6 = d(Z1.o.S(new Y1.g("sni", str18), new Y1.g("fp", str16), new Y1.g("alpn", str17)));
                String strI6 = i0(str19);
                String strV6 = v(r25);
                strI0 = i0(str5);
                sb = new StringBuilder("anytls://");
                sb.append(strI6);
                sb.append("@");
                sb.append(strV6);
                sb.append(strD6);
                break;
                break;
            default:
                return "";
        }
        return A.k.k(sb, "#", strI0);
    }

    public static JSONObject s0(String str, String str2, String str3) {
        List list = AbstractC۰۲۷۲g1.f۳۷۲۳a;
        File file = AbstractC۰۲۷۲g1.f۳۷۲۴b;
        String absolutePath = null;
        if (file != null) {
            File file2 = new File(file, str2);
            if (file2.isFile() && file2.length() > 0) {
                absolutePath = file2.getAbsolutePath();
            }
        }
        JSONObject jSONObjectPut = absolutePath != null ? A.k.n("type", "local", "tag", str).put("format", "binary").put("path", absolutePath) : A.k.n("type", "remote", "tag", str).put("format", "binary").put("url", str3).put("download_detour", "direct");
        p۰۴۵m2.j.c(jSONObjectPut);
        return jSONObjectPut;
    }

    public static File t(Context context) {
        return new File(context.getApplicationContext().getFilesDir(), "session-payload.json");
    }

    public static final void t0(ArrayList arrayList, ArrayList arrayList2, String str) {
        StringBuilder sb;
        String string;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            String string2 = p۰۷۱u2.g.d0((String) it.next()).toString();
            if (string2.length() != 0) {
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= string2.length()) {
                        if (p۰۷۱u2.g.z(string2, '/')) {
                            string = "IP-CIDR," + string2 + "," + str + ",no-resolve";
                        } else {
                            if (string2.length() <= 0) {
                                sb = new StringBuilder("DOMAIN-SUFFIX,");
                                sb.append(string2);
                                sb.append(",");
                                sb.append(str);
                                break;
                            }
                            while (true) {
                                if (i3 >= string2.length()) {
                                    if (p۰۷۱u2.g.z(string2, '.') || p۰۷۱u2.g.z(string2, ':')) {
                                        sb = new StringBuilder("IP-CIDR,");
                                        sb.append(string2);
                                        sb.append("/32,");
                                        sb.append(str);
                                        sb.append(",no-resolve");
                                        break;
                                    }
                                } else {
                                    char cCharAt = string2.charAt(i3);
                                    if (Character.isDigit(cCharAt) || p۰۷۱u2.g.z(".:abcdefABCDEF", cCharAt)) {
                                        i3++;
                                    }
                                }
                                sb = new StringBuilder("DOMAIN-SUFFIX,");
                                sb.append(string2);
                                sb.append(",");
                                sb.append(str);
                                break;
                            }
                            string = sb.toString();
                        }
                        arrayList.add(string);
                        break;
                    }
                    char cCharAt2 = string2.charAt(i4);
                    if (cCharAt2 == ',' || p۰۶۷t2.i.g(cCharAt2)) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
    }

    public static void u(C۰۲۹۰m1 r3, boolean z3, ArrayList arrayList) {
        if (z3 && p۰۴۵m2.j.a(r3.f۳۸۰۹k, "tls") && Z1.o.S("VLESS", "TROJAN", "VMESS").contains(r3.f۳۷۹۳c)) {
            arrayList.add("    fragment:");
            arrayList.add("      packets: tlshello");
            arrayList.add("      length: \"100-200\"");
            arrayList.add("      interval: \"10-20\"");
        }
    }

    public static String u0(String str) {
        String string;
        Object objSubSequence;
        if (str.length() > 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= str.length()) {
                    if (!p۰۷۱u2.n.u(str, "-", false) && !p۰۷۱u2.n.u(str, "?", false)) {
                        Set setX = Z1.H.X("true", "false", "null", "yes", "no", "on", "off", "~", ".inf", ".nan");
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
                        if (!setX.contains(lowerCase)) {
                            Double dValueOf = null;
                            try {
                                p۰۷۱u2.e eVar = p۰۷۱u2.f.f۱۱۶۱۷a;
                                eVar.getClass();
                                if (eVar.f۱۱۶۱۶h.matcher(str).matches()) {
                                    dValueOf = Double.valueOf(Double.parseDouble(str));
                                }
                            } catch (NumberFormatException unused) {
                            }
                            if (dValueOf != null) {
                                break;
                            }
                            return str;
                        }
                        break;
                    }
                    break;
                    break;
                }
                if (p۰۷۱u2.g.z(" \t\r\n:#{}[],&*!|>'\"%@`", str.charAt(i3))) {
                    break;
                }
                i3++;
            }
        }
        StringBuilder sb = new StringBuilder("\"");
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '\t') {
                string = "\\t";
            } else if (cCharAt == '\n') {
                string = "\\n";
            } else if (cCharAt == '\r') {
                string = "\\r";
            } else if (cCharAt == '\"') {
                string = "\\\"";
            } else if (cCharAt != '\\') {
                if (p۰۴۵m2.j.g(cCharAt, 32) < 0) {
                    sb.append("\\u");
                    p۰۶۷t2.i.b(16);
                    String string2 = Integer.toString(cCharAt, 16);
                    p۰۴۵m2.j.e(string2, "toString(...)");
                    if (4 <= string2.length()) {
                        objSubSequence = string2.subSequence(0, string2.length());
                    } else {
                        StringBuilder sb2 = new StringBuilder(4);
                        int length2 = 4 - string2.length();
                        int i5 = 1;
                        if (1 <= length2) {
                            while (true) {
                                sb2.append('0');
                                if (i5 == length2) {
                                    break;
                                }
                                i5++;
                            }
                        }
                        sb2.append((CharSequence) string2);
                        objSubSequence = sb2;
                    }
                    string = objSubSequence.toString();
                } else {
                    sb.append(cCharAt);
                }
            } else {
                string = "\\\\";
            }
            sb.append(string);
        }
        sb.append('\"');
        String string3 = sb.toString();
        p۰۴۵m2.j.e(string3, "toString(...)");
        return string3;
    }

    public static String v(C۰۲۹۰m1 r3) {
        StringBuilder sb;
        String str;
        boolean z3 = p۰۷۱u2.g.z(r3.f۳۷۹۵d, ':');
        int i3 = r3.f۳۷۹۷e;
        String str2 = r3.f۳۷۹۵d;
        if (!z3 || p۰۷۱u2.n.u(str2, "[", false)) {
            sb = new StringBuilder();
            sb.append(str2);
            str = ":";
        } else {
            sb = new StringBuilder("[");
            sb.append(str2);
            str = "]:";
        }
        sb.append(str);
        sb.append(i3);
        return sb.toString();
    }

    public static final C۰۲۹۰m1 v0(String str, String str2, int i3, C۰۳۰۷s1 r80, String str3, String str4, p۰۴۱l2.c cVar) {
        String strK = K();
        p۰۴۵m2.j.c(str);
        return (C۰۲۹۰m1) cVar.i(new C۰۲۹۰m1(strK, str, str3, str2, i3, str4, r80.f۳۹۱۶g, r80.f۳۹۱۷h, r80.f۳۹۱۸i, r80.f۳۹۱۱b, r80.f۳۹۱۰a, r80.f۳۹۱۴e, r80.f۳۹۱۵f, null, null, r80.f۳۹۱۲c, r80.f۳۹۱۳d, null, null, false, 0, null, null, null, null, null, null, null, null, null, null, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, -106496, -1, 4095));
    }

    public static int w(List list, int i3, List list2) {
        p۰۴۵m2.j.f(list, "oldList");
        p۰۴۵m2.j.f(list2, "newList");
        if (list2.isEmpty()) {
            return 0;
        }
        C۰۲۹۰m1 r6 = (C۰۲۹۰m1) Z1.n.g0(i3, list);
        if (r6 == null) {
            return X.k.s(i3, 0, Z1.o.R(list2));
        }
        Iterator it = list2.iterator();
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                i4 = -1;
                break;
            }
            if (p۰۴۵m2.j.a(((C۰۲۹۰m1) it.next()).f۳۷۸۹a, r6.f۳۷۸۹a)) {
                break;
            }
            i4++;
        }
        if (i4 >= 0) {
            return i4;
        }
        String str = r6.f۳۸۳۵x0;
        if (str != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (p۰۴۵m2.j.a(((C۰۲۹۰m1) obj).f۳۸۳۵x0, str)) {
                    arrayList.add(obj);
                }
            }
            C۰۲۹۰m1 r3 = e(r6, arrayList);
            if (r3 != null) {
                return list2.indexOf(r3);
            }
        }
        C۰۲۹۰m1 r7 = e(r6, list2);
        return r7 != null ? list2.indexOf(r7) : X.k.s(i3, 0, Z1.o.R(list2));
    }

    public static /* synthetic */ C۰۲۹۰m1 w0(String str, String str2, int i3, C۰۳۰۷s1 r10, String str3, String str4) {
        return v0(str, str2, i3, r10, str3, str4, new C۰۳۱۷w(9));
    }

    public static boolean x(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("outbounds");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("type")) {
                        return true;
                    }
                    if (jSONObjectOptJSONObject.has("protocol")) {
                        return false;
                    }
                }
            }
        }
        if (jSONObject.has("endpoints")) {
            return true;
        }
        return jSONObject.has("route") && jSONObject.optJSONObject("dns") != null;
    }

    public static C۰۲۹۰m1 x0(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("peers");
        if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return null;
        }
        String strOptString = jSONObjectOptJSONObject.optString("address");
        int iOptInt = jSONObjectOptJSONObject.optInt("port");
        String strOptString2 = jSONObject.optString("private_key");
        p۰۴۵m2.j.c(strOptString);
        if (p۰۷۱u2.g.H(strOptString) || 1 > iOptInt || iOptInt >= 65536) {
            return null;
        }
        p۰۴۵m2.j.c(strOptString2);
        if (p۰۷۱u2.g.H(strOptString2)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("address");
        if (jSONArrayOptJSONArray2 != null) {
            int length = jSONArrayOptJSONArray2.length();
            for (int i3 = 0; i3 < length; i3++) {
                String strOptString3 = jSONArrayOptJSONArray2.optString(i3);
                p۰۴۵m2.j.c(strOptString3);
                if (!(!p۰۷۱u2.g.H(strOptString3))) {
                    strOptString3 = null;
                }
                if (strOptString3 != null) {
                    arrayList.add(strOptString3);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("reserved");
        String strK0 = jSONArrayOptJSONArray3 != null ? Z1.n.k0(X.k.P(0, jSONArrayOptJSONArray3.length()), ",", null, null, new C۰۲۹۹p1(jSONArrayOptJSONArray3, 0), 30) : null;
        if (strK0 == null) {
            strK0 = "";
        }
        String str = strK0;
        String strOptString4 = jSONObject.optString("tag");
        if (p۰۷۱u2.g.H(strOptString4)) {
            strOptString4 = "WIREGUARD " + strOptString + ":" + iOptInt;
        }
        String str2 = strOptString4;
        String strK = K();
        p۰۴۵m2.j.c(str2);
        String strOptString5 = jSONObjectOptJSONObject.optString("public_key");
        p۰۴۵m2.j.e(strOptString5, "optString(...)");
        return new C۰۲۹۰m1(strK, str2, "WIREGUARD", strOptString, iOptInt, strOptString2, "udp", "", null, null, "none", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, strOptString2, strOptString5, Z1.n.k0(arrayList, ", ", null, null, null, 62), str, false, 0, 0, 0, 0, 0, null, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, jSONObject.optInt("mtu"), null, -2013267200, -1, 3071);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String y(C۰۳۰۴r1 r3, String str) {
        int iHashCode = str.hashCode();
        Map map = r3.f۳۹۰۰d;
        switch (iHashCode) {
            case -1041340268:
                if (!str.equals("httpupgrade")) {
                    return "";
                }
                break;
            case 3804:
                if (!str.equals("ws")) {
                    return "";
                }
                break;
            case 106008:
                if (!str.equals("kcp") || (strL = L(map, "seed")) == null) {
                    return "";
                }
                return strL;
            case 3181598:
                if (!str.equals("grpc")) {
                    return "";
                }
                String strL = L(map, "serviceName");
                if (strL != null) {
                    return strL;
                }
                String strL2 = L(map, "path");
                if (strL2 == null) {
                    return "";
                }
                return strL2;
            case 114035968:
                if (!str.equals("xhttp")) {
                    return "";
                }
                break;
            default:
                return "";
        }
        String strL3 = L(map, "path");
        return strL3 == null ? "/" : strL3;
    }

    public static C۰۳۰۴r1 y0(String str) throws IOException {
        String str2;
        int iE = p۰۷۱u2.g.E(str, '#', 0, false, 6);
        String strSubstring = "";
        if (iE >= 0) {
            String strSubstring2 = str.substring(iE + 1);
            p۰۴۵m2.j.e(strSubstring2, "substring(...)");
            try {
                strSubstring2 = URLDecoder.decode(strSubstring2, "UTF-8");
            } catch (Exception unused) {
            }
            str = str.substring(0, iE);
            p۰۴۵m2.j.e(str, "substring(...)");
            str2 = strSubstring2;
        } else {
            str2 = "";
        }
        Map mapU = Z1.x.f۶۸۷۸h;
        int iE2 = p۰۷۱u2.g.E(str, '?', 0, false, 6);
        if (iE2 >= 0) {
            String strSubstring3 = str.substring(iE2 + 1);
            p۰۴۵m2.j.e(strSubstring3, "substring(...)");
            mapU = U(strSubstring3);
            str = str.substring(0, iE2);
            p۰۴۵m2.j.e(str, "substring(...)");
        }
        Map map = mapU;
        if (p۰۷۱u2.g.z(str, '/')) {
            return null;
        }
        int I3 = p۰۷۱u2.g.I(str, '@');
        if (I3 >= 0) {
            strSubstring = str.substring(0, I3);
            p۰۴۵m2.j.e(strSubstring, "substring(...)");
        }
        String str3 = strSubstring;
        if (I3 >= 0) {
            str = str.substring(I3 + 1);
            p۰۴۵m2.j.e(str, "substring(...)");
        }
        Y1.g gVarQ = Q(str);
        if (gVarQ == null) {
            return null;
        }
        return new C۰۳۰۴r1(str3, (String) gVarQ.f۶۷۶۱h, ((Number) gVarQ.f۶۷۶۲i).intValue(), map, str2);
    }

    public static C۰۲۹۳n1 z(Context context) {
        Object objS;
        p۰۴۵m2.j.f(context, "context");
        File fileT = t(context);
        if (!fileT.exists()) {
            return null;
        }
        try {
            objS = n(p۰۳۴j2.k.T(fileT));
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        return (C۰۲۹۳n1) (objS instanceof Y1.i ? null : objS);
    }

    public static C۰۳۰۴r1 z0(String str) throws IOException {
        String strSubstring;
        int iE = p۰۷۱u2.g.E(str, '#', 0, false, 6);
        if (iE >= 0) {
            strSubstring = str.substring(iE + 1);
            p۰۴۵m2.j.e(strSubstring, "substring(...)");
            try {
                strSubstring = URLDecoder.decode(strSubstring, "UTF-8");
            } catch (Exception unused) {
            }
            str = str.substring(0, iE);
            p۰۴۵m2.j.e(str, "substring(...)");
        } else {
            strSubstring = "";
        }
        String str2 = strSubstring;
        Map mapU = Z1.x.f۶۸۷۸h;
        int iE2 = p۰۷۱u2.g.E(str, '?', 0, false, 6);
        if (iE2 >= 0) {
            String strSubstring2 = str.substring(iE2 + 1);
            p۰۴۵m2.j.e(strSubstring2, "substring(...)");
            mapU = U(strSubstring2);
            str = str.substring(0, iE2);
            p۰۴۵m2.j.e(str, "substring(...)");
        }
        Map map = mapU;
        int I3 = p۰۷۱u2.g.I(str, '@');
        if (I3 < 0) {
            return null;
        }
        String strSubstring3 = str.substring(I3 + 1);
        p۰۴۵m2.j.e(strSubstring3, "substring(...)");
        Y1.g gVarQ = Q(strSubstring3);
        if (gVarQ == null) {
            return null;
        }
        String str3 = (String) gVarQ.f۶۷۶۱h;
        int iIntValue = ((Number) gVarQ.f۶۷۶۲i).intValue();
        String strSubstring4 = str.substring(0, I3);
        p۰۴۵m2.j.e(strSubstring4, "substring(...)");
        return new C۰۳۰۴r1(strSubstring4, str3, iIntValue, map, str2);
    }
}
