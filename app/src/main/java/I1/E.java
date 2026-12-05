package I1;

import J1.AbstractC۰۳۲۵a;
import io.nekohasekai.libbox.Libbox;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile p۰۴۱l2.c f۳۴۳۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۳۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۳۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile p۰۴۱l2.c f۳۴۳۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۳۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۴۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۴۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۴۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile long f۳۴۴۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile int f۳۴۴۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile p۰۴۱l2.f f۳۴۴۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile long f۳۴۴۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile long f۳۴۴۷m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile K f۳۴۴۸n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۴۹o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۵۰p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final p۰۹۰z2.V f۳۴۵۱q;

    static {
        p۰۹۰z2.V vC = p۰۹۰z2.H.c(Z1.w.f۶۸۷۷h);
        f۳۴۳۶b = vC;
        f۳۴۳۷c = vC;
        f۳۴۳۹e = p۰۹۰z2.H.c(0);
        p۰۹۰z2.V vC2 = p۰۹۰z2.H.c(B.f۳۴۰۵a);
        f۳۴۴۰f = vC2;
        f۳۴۴۱g = vC2;
        f۳۴۴۲h = p۰۹۰z2.H.c(new Y1.g(0L, 0L));
        f۳۴۴۹o = p۰۹۰z2.H.c(Boolean.FALSE);
        p۰۹۰z2.V vC3 = p۰۹۰z2.H.c(null);
        f۳۴۵۰p = vC3;
        f۳۴۵۱q = vC3;
    }

    public static void a(C۰۲۹۰m1 r6) {
        p۰۴۵m2.j.f(r6, "server");
        p۰۹۰z2.V v3 = f۳۴۳۶b;
        ArrayList arrayListA0 = Z1.n.A0((Collection) v3.getValue());
        Iterator it = arrayListA0.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (p۰۴۵m2.j.a(((C۰۲۹۰m1) it.next()).f۳۷۸۹a, r6.f۳۷۸۹a)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            arrayListA0.set(i3, r6);
        } else {
            arrayListA0.add(r6);
        }
        v3.getClass();
        v3.l(null, arrayListA0);
        g();
    }

    public static Integer b(C۰۲۹۰m1 r3, List list) {
        p۰۴۵m2.j.f(r3, "server");
        p۰۴۵m2.j.f(list, "arguments");
        Map map = AbstractC۰۳۲۵a.f۴۱۱۴a;
        if (list.contains("--upstream")) {
            return null;
        }
        return Integer.valueOf(AbstractC۰۳۲۵a.b(r3, H1.m.a().f۳۲۶۳z0) + 3);
    }

    public static void c() {
        f۳۴۵۰p.j(null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:300:0x09f1 A[LOOP:7: B:298:0x09eb->B:300:0x09f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:303:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:306:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:309:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:312:0x0a8a A[LOOP:8: B:310:0x0a84->B:312:0x0a8a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:314:0x0aa9  */
    /* JADX WARN: Code duplicated, block: B:317:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:320:0x0ac2  */
    /* JADX WARN: Code duplicated, block: B:323:0x0ada  */
    /* JADX WARN: Code duplicated, block: B:324:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:326:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:328:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:329:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:330:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:334:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:337:0x0b56 A[LOOP:9: B:335:0x0b50->B:337:0x0b56, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:341:0x0bde A[LOOP:10: B:339:0x0bd8->B:341:0x0bde, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:491:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:303:0x0a1b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:312:0x0a8a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:337:0x0b56, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:341:0x0bde, please report this as an issue */
    public static Y1.g d(C۰۲۹۰m1 r44, Integer num, Integer num2, String str, boolean z3, Integer num3, C۰۲۹۰m1 r50, Integer num4, boolean z4, K k2, int i3) throws JSONException {
        String str2;
        int iB;
        C۰۲۹۰m1 r35;
        K k3;
        Map map;
        int i4;
        int i5;
        List listS;
        String strA;
        String str3;
        String str4;
        boolean z5;
        boolean z6;
        String strU0;
        StringBuilder sb;
        Iterator it;
        boolean z7;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        int i6;
        String str5;
        Iterator it2;
        Iterator it3;
        Object next;
        Object next2;
        ArrayList arrayList2;
        Iterator it4;
        Object next3;
        C۰۲۹۰m1 r11;
        C۰۲۹۰m1 r13;
        String strE = (i3 & 8) != 0 ? null : str;
        boolean z8 = (i3 & 16) != 0 ? false : z3;
        Integer num5 = (i3 & 32) != 0 ? null : num3;
        C۰۲۹۰m1 r14 = (i3 & 64) != 0 ? null : r50;
        Integer num6 = (i3 & 128) != 0 ? null : num4;
        boolean z9 = (i3 & 256) != 0 ? false : z4;
        K k4 = (i3 & 512) != 0 ? null : k2;
        p۰۴۵m2.j.f(r44, "server");
        H1.o oVarA = H1.m.a();
        if (k4 == null) {
            k4 = k(r44);
        }
        if (z8) {
            str2 = strE;
        } else if (oVarA.f۳۱۹۵I) {
            H1.H h3 = H1.H.f۳۰۵۰a;
            strE = H1.H.e();
            str2 = strE;
        } else {
            str2 = null;
        }
        K1.d dVarC = K1.e.c(r44, oVarA);
        boolean zB = r44.b();
        int i7 = oVarA.f۳۲۶۳z0;
        AbstractList abstractListA = zB ? AbstractC۰۳۲۵a.a(r44, i7) : null;
        int iD = abstractListA != null ? AbstractC۰۳۲۵a.d(abstractListA) : 0;
        if (abstractListA != null) {
            Map map2 = AbstractC۰۳۲۵a.f۴۱۱۴a;
            if (abstractListA.contains("--upstream")) {
                iB = 0;
            } else {
                iB = AbstractC۰۳۲۵a.b(r44, i7) + 3;
            }
        } else {
            iB = 0;
        }
        if (r44.b()) {
            String str6 = r44.f۳۸۰۶i0;
            if (!(!p۰۷۱u2.g.H(str6))) {
                r35 = null;
            } else if (r14 == null) {
                it4 = ((Iterable) f۳۴۳۶b.getValue()).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it4.next();
                    r13 = (C۰۲۹۰m1) next3;
                    if (!p۰۴۵m2.j.a(r13.f۳۷۹۱b, str6) && !r13.b()) {
                        break;
                    }
                }
                r11 = (C۰۲۹۰m1) next3;
                if (r11 != null) {
                    throw new IllegalArgumentException("Aether exit node not found: ".concat(str6));
                }
                r35 = r11;
            } else {
                if (!p۰۴۵m2.j.a(r14.f۳۷۹۱b, str6) || r14.b()) {
                    r14 = null;
                }
                if (r14 != null) {
                    r35 = r14;
                } else {
                    it4 = ((Iterable) f۳۴۳۶b.getValue()).iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                        r13 = (C۰۲۹۰m1) next3;
                        if (!p۰۴۵m2.j.a(r13.f۳۷۹۱b, str6)) {
                        }
                    }
                    r11 = (C۰۲۹۰m1) next3;
                    if (r11 != null) {
                        throw new IllegalArgumentException("Aether exit node not found: ".concat(str6));
                    }
                    r35 = r11;
                }
            }
        } else {
            r35 = null;
        }
        int iOrdinal = k4.ordinal();
        String str7 = oVarA.f۳۲۲۸h0;
        String str8 = oVarA.f۳۲۲۶g0;
        int i8 = oVarA.f۳۱۹۸L;
        Y0 y3 = oVarA.f۳۲۵۲u;
        String str9 = oVarA.f۳۲۵۸x;
        String str10 = oVarA.f۳۲۶۰y;
        String str11 = oVarA.f۳۲۶۲z;
        K k5 = k4;
        String str12 = oVarA.f۳۱۹۳G;
        int iIntValue = i8;
        String str13 = oVarA.f۳۱۹۴H;
        if (iOrdinal != 0) {
            String str14 = oVarA.f۳۲۰۸V;
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new B1.c();
                }
                ArrayList arrayListE = e(str9);
                ArrayList arrayListE2 = e(str10);
                ArrayList arrayListE3 = e(str11);
                if (p۰۷۱u2.g.H(str12)) {
                    str12 = "1.1.1.1";
                }
                if (p۰۷۱u2.g.H(str13)) {
                    str13 = "8.8.8.8";
                }
                boolean z10 = y3 == Y0.f۳۶۴۱i;
                p۰۴۵m2.j.f(str14, "logLevel");
                C۰۲۶۵e0 r8 = oVarA.f۳۲۱۶b0;
                p۰۴۵m2.j.f(r8, "masqueSettings");
                String str15 = r44.f۳۷۹۳c;
                boolean zA = p۰۴۵m2.j.a(str15, "MASQUE");
                String str16 = r44.f۳۷۶۴A;
                if (!zA && str16 != null && !p۰۷۱u2.g.H(str16)) {
                    throw new IllegalArgumentException("Raw-config servers cannot be converted to a Mihomo config");
                }
                Pattern patternCompile = Pattern.compile("[\\r\\n\\t]");
                p۰۴۵m2.j.e(patternCompile, "compile(...)");
                String str17 = str12;
                String str18 = r44.f۳۷۹۱b;
                p۰۴۵m2.j.f(str18, "input");
                String strReplaceAll = patternCompile.matcher(str18).replaceAll(" ");
                p۰۴۵m2.j.e(strReplaceAll, "replaceAll(...)");
                String string = p۰۷۱u2.g.d0(strReplaceAll).toString();
                int length = string.length();
                int i9 = r44.f۳۷۹۷e;
                String str19 = r44.f۳۷۹۵d;
                String strConcat = length == 0 ? str15 + " " + str19 + ":" + i9 : string;
                Set setX = Z1.H.X("DIRECT", "REJECT", "PASS", "GLOBAL");
                String upperCase = strConcat.toUpperCase(Locale.ROOT);
                p۰۴۵m2.j.e(upperCase, "toUpperCase(...)");
                if (setX.contains(upperCase)) {
                    strConcat = "NL ".concat(strConcat);
                }
                StringBuilder sb2 = new StringBuilder("mixed-port: 2080\n");
                StringBuilder sb3 = new StringBuilder("allow-lan: ");
                boolean z11 = oVarA.f۳۲۰۰N;
                sb3.append(z11);
                sb3.append("\n");
                sb2.append(sb3.toString());
                if (z11) {
                    sb2.append("bind-address: \"*\"\n");
                }
                sb2.append("mode: rule\n");
                sb2.append("log-level: " + C1.u0(str14) + "\n");
                StringBuilder sb4 = new StringBuilder("ipv6: ");
                boolean z12 = oVarA.f۳۲۲۴f0;
                sb4.append(z12);
                sb4.append("\n");
                sb2.append(sb4.toString());
                sb2.append("external-controller: \"127.0.0.1:__NL_CONTROLLER_PORT__\"\nsecret: \"__NL_CONTROLLER_SECRET__\"\ntun:\n  enable: false\n");
                sb2.append("  auto-route: " + oVarA.f۳۲۱۰X + "\n");
                sb2.append("  strict-route: " + oVarA.f۳۲۱۱Y + "\n");
                if (oVarA.f۳۲۵۵v0) {
                    sb2.append("sniffer:\n  enable: true\n  parse-pure-ip: true\n");
                }
                if (str2 == null) {
                    str2 = oVarA.f۳۱۹۵I ? "https://dns.google/dns-query" : str17;
                }
                StringBuilder sb5 = new StringBuilder("dns:\n  enable: true\n  listen: 127.0.0.1:1053\n");
                sb5.append("  ipv6: " + z12 + "\n");
                sb5.append("  respect-rules: true\n");
                sb5.append(oVarA.f۳۲۵۳u0 ? "  enhanced-mode: fake-ip\n  fake-ip-range: 198.18.0.1/16\n" : "  enhanced-mode: redir-host\n");
                sb5.append("  default-nameserver:\n");
                sb5.append("    - " + C1.u0(str13) + "\n");
                sb5.append("  nameserver:\n");
                sb5.append("    - " + C1.u0(str2) + "\n");
                sb5.append("  direct-nameserver:\n");
                sb5.append("    - " + C1.u0(str13) + "\n");
                sb5.append("  proxy-server-nameserver:\n");
                sb5.append("    - " + C1.u0(str13) + "\n");
                String string2 = sb5.toString();
                p۰۴۵m2.j.e(string2, "toString(...)");
                sb2.append(string2);
                sb2.append("proxies:\n");
                ArrayList arrayList3 = new ArrayList();
                C1.l0(arrayList3, "name", C1.u0(strConcat));
                int iHashCode = str15.hashCode();
                String str20 = r44.f۳۸۰۹k;
                String str21 = strConcat;
                boolean z13 = z10;
                int i10 = r44.f۳۸۳۳w0;
                String str22 = r44.f۳۸۳۷z;
                String str23 = r44.f۳۸۰۷j;
                String str24 = r44.f۳۷۹۹f;
                switch (iHashCode) {
                    case -2027940606:
                        if (str15.equals("MASQUE")) {
                            try {
                                if (str16 == null) {
                                    throw new IllegalArgumentException("missing account");
                                }
                                JSONObject jSONObject = new JSONObject(str16);
                                String strOptString = jSONObject.optString("private_key");
                                String strOptString2 = jSONObject.optString("endpoint_pub_key");
                                String strOptString3 = jSONObject.optString("ipv4");
                                p۰۴۵m2.j.c(strOptString);
                                if (!p۰۷۱u2.g.H(strOptString)) {
                                    p۰۴۵m2.j.c(strOptString2);
                                    if (!p۰۷۱u2.g.H(strOptString2)) {
                                        p۰۴۵m2.j.c(strOptString3);
                                        if (!p۰۷۱u2.g.H(strOptString3)) {
                                            String strT = p۰۷۱u2.n.t(p۰۷۱u2.n.t(strOptString2, "-----BEGIN PUBLIC KEY-----", ""), "-----END PUBLIC KEY-----", "");
                                            Pattern patternCompile2 = Pattern.compile("\\s");
                                            p۰۴۵m2.j.e(patternCompile2, "compile(...)");
                                            String strReplaceAll2 = patternCompile2.matcher(strT).replaceAll("");
                                            p۰۴۵m2.j.e(strReplaceAll2, "replaceAll(...)");
                                            C1.C(arrayList3, "type", "masque");
                                            C1.C(arrayList3, "server", C1.u0(str19));
                                            arrayList3.add("    port: " + i9);
                                            C1.C(arrayList3, "private-key", C1.u0(strOptString));
                                            C1.C(arrayList3, "public-key", C1.u0(strReplaceAll2));
                                            C1.C(arrayList3, "ip", C1.u0(strOptString3));
                                            String strOptString4 = jSONObject.optString("ipv6");
                                            if (r8.f۳۷۰۱f) {
                                                p۰۴۵m2.j.c(strOptString4);
                                                z5 = true;
                                                if (!p۰۷۱u2.g.H(strOptString4)) {
                                                    C1.C(arrayList3, "ipv6", C1.u0(strOptString4));
                                                }
                                            } else {
                                                z5 = true;
                                            }
                                            if (p۰۷۱u2.g.H(str23) ^ z5) {
                                                C1.C(arrayList3, "sni", C1.u0(str23));
                                            }
                                            arrayList3.add("    mtu: " + H1.n.a(i10 > 0 ? i10 : r8.f۳۷۰۲g));
                                            C1.C(arrayList3, "udp", "true");
                                            C1.C(arrayList3, "network", r8.f۳۶۹۶a == EnumC۰۲۶۸f0.f۳۷۰۹i ? "h2" : "h3");
                                            arrayList3.add("    dns: [" + Z1.n.k0(r8.f۳۷۰۰e.f۳۵۹۴h, ", ", null, null, new C۰۳۱۷w(1), 30) + "]");
                                            sb = new StringBuilder();
                                            sb.append("  - name: " + C1.u0(str21) + "\n");
                                            it = Z1.n.c0(1, arrayList3).iterator();
                                            while (it.hasNext()) {
                                                sb.append((String) it.next());
                                                sb.append('\n');
                                            }
                                            String string3 = sb.toString();
                                            p۰۴۵m2.j.e(string3, "toString(...)");
                                            sb2.append(string3);
                                            sb2.append("proxy-groups:\n");
                                            z7 = oVarA.f۳۲۱۲Z;
                                            if (z7) {
                                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                                sb2.append("      - " + C1.u0(str21) + "\n");
                                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                                            }
                                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                                            if (z7) {
                                                sb2.append("      - AUTO\n");
                                            }
                                            sb2.append("      - " + C1.u0(str21) + "\n");
                                            sb2.append("      - DIRECT\n");
                                            linkedHashMap = new LinkedHashMap();
                                            arrayList = new ArrayList();
                                            if (oVarA.f۳۱۸۸A) {
                                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                                while (it3.hasNext()) {
                                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                                }
                                                if (z12) {
                                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                                }
                                            }
                                            if (oVarA.f۳۱۹۷K) {
                                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                                            }
                                            if (oVarA.f۳۱۹۶J) {
                                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                                arrayList.add("RULE-SET,ads,REJECT");
                                            }
                                            i6 = oVarA.f۳۲۵۶w;
                                            if (i6 == 3) {
                                                C1.t0(arrayList, arrayListE, "DIRECT");
                                                C1.t0(arrayList, arrayListE2, "SELECT");
                                                C1.t0(arrayList, arrayListE3, "REJECT");
                                            } else {
                                                if (i6 != 1) {
                                                    str5 = "SELECT";
                                                } else if (i6 != 2) {
                                                    str5 = "DIRECT";
                                                } else {
                                                    str5 = "REJECT";
                                                }
                                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                                arrayList.add("RULE-SET,ir,".concat(str5));
                                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                                            }
                                            arrayList.add("MATCH,SELECT");
                                            if (!linkedHashMap.isEmpty()) {
                                                sb2.append("rule-providers:\n");
                                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                    String str25 = (String) entry.getKey();
                                                    C۰۳۱۹x r5 = (C۰۳۱۹x) entry.getValue();
                                                    sb2.append("  " + str25 + ":\n");
                                                    sb2.append("    type: http\n    format: text\n");
                                                    sb2.append("    behavior: " + r5.f۳۹۶۷a + "\n");
                                                    sb2.append("    url: " + C1.u0(r5.f۳۹۶۸b) + "\n");
                                                    sb2.append("    path: ./ruleset/" + str25 + ".txt\n");
                                                    sb2.append("    interval: 86400\n");
                                                }
                                            }
                                            sb2.append("rules:\n");
                                            it2 = arrayList.iterator();
                                            while (it2.hasNext()) {
                                                sb2.append("  - " + ((String) it2.next()) + "\n");
                                            }
                                            strA = sb2.toString();
                                            p۰۴۵m2.j.e(strA, "toString(...)");
                                            k3 = k5;
                                        }
                                    }
                                    break;
                                }
                                throw new IllegalArgumentException("MASQUE account data is incomplete");
                            } catch (Exception unused) {
                                throw new IllegalArgumentException("MASQUE account data is missing or unreadable");
                            }
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case -1971924389:
                        if (str15.equals("HYSTERIA2")) {
                            C1.l0(arrayList3, "type", "hysteria2");
                            C1.l0(arrayList3, "server", C1.u0(str19));
                            C1.m0(arrayList3, "port", String.valueOf(i9));
                            C1.l0(arrayList3, "password", C1.u0(str24));
                            if (!p۰۷۱u2.g.H(str23)) {
                                str19 = str23;
                            }
                            C1.l0(arrayList3, "sni", C1.u0(str19));
                            C1.a(r44, arrayList3);
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string4 = sb.toString();
                            p۰۴۵m2.j.e(string4, "toString(...)");
                            sb2.append(string4);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str26 = (String) entry.getKey();
                                    C۰۳۱۹x r6 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str26 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r6.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r6.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str26 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case -1811963194:
                        if (str15.equals("TROJAN")) {
                            C1.l0(arrayList3, "type", "trojan");
                            C1.l0(arrayList3, "server", C1.u0(str19));
                            C1.m0(arrayList3, "port", String.valueOf(i9));
                            C1.l0(arrayList3, "password", C1.u0(str24));
                            C1.m0(arrayList3, "udp", "true");
                            if (p۰۴۵m2.j.a(str20, "reality")) {
                                C1.m0(arrayList3, "tls", "true");
                                arrayList3.add("    reality-opts:");
                                arrayList3.add("      public-key: ".concat(C1.u0(C1.o0(r44.f۳۸۱۱l))));
                                String str27 = r44.f۳۸۱۳m;
                                z6 = true;
                                if (!p۰۷۱u2.g.H(str27)) {
                                    arrayList3.add("      short-id: ".concat(C1.u0(str27)));
                                }
                            } else {
                                z6 = true;
                            }
                            if (p۰۷۱u2.g.H(str23) ^ z6) {
                                C1.l0(arrayList3, "sni", C1.u0(str23));
                            }
                            C1.a(r44, arrayList3);
                            String str28 = r44.f۳۸۱۹p;
                            if (p۰۷۱u2.g.H(str28)) {
                                str28 = "chrome";
                            }
                            C1.l0(arrayList3, "client-fingerprint", C1.u0(str28));
                            C1.F0(r44, arrayList3);
                            C1.u(r44, z13, arrayList3);
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string5 = sb.toString();
                            p۰۴۵m2.j.e(string5, "toString(...)");
                            sb2.append(string5);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str29 = (String) entry.getKey();
                                    C۰۳۱۹x r7 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str29 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r7.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r7.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str29 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case 2228360:
                        if (str15.equals("HTTP")) {
                            C1.l0(arrayList3, "type", "http");
                            C1.l0(arrayList3, "server", C1.u0(str19));
                            C1.m0(arrayList3, "port", String.valueOf(i9));
                            if (!p۰۷۱u2.g.H(str22)) {
                                C1.l0(arrayList3, "username", C1.u0(str22));
                                C1.l0(arrayList3, "password", C1.u0(str24));
                            }
                            if (p۰۴۵m2.j.a(str20, "tls")) {
                                C1.m0(arrayList3, "tls", "true");
                                if (!p۰۷۱u2.g.H(str23)) {
                                    str19 = str23;
                                }
                                C1.l0(arrayList3, "sni", C1.u0(str19));
                            }
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string6 = sb.toString();
                            p۰۴۵m2.j.e(string6, "toString(...)");
                            sb2.append(string6);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str210 = (String) entry.getKey();
                                    C۰۳۱۹x r9 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str210 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r9.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r9.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str210 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case 2586459:
                        if (str15.equals("TUIC")) {
                            C1.l0(arrayList3, "type", "tuic");
                            C1.l0(arrayList3, "server", C1.u0(str19));
                            C1.m0(arrayList3, "port", String.valueOf(i9));
                            C1.l0(arrayList3, "uuid", C1.u0(str24));
                            String str30 = r44.f۳۸۳۶y;
                            if (!p۰۷۱u2.g.H(str30)) {
                                C1.l0(arrayList3, "password", C1.u0(str30));
                            }
                            if (!p۰۷۱u2.g.H(str23)) {
                                str19 = str23;
                            }
                            C1.l0(arrayList3, "sni", C1.u0(str19));
                            C1.l0(arrayList3, "congestion-controller", "bbr");
                            C1.m0(arrayList3, "udp-relay-mode", Libbox.DNSModeNative);
                            C1.a(r44, arrayList3);
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string7 = sb.toString();
                            p۰۴۵m2.j.e(string7, "toString(...)");
                            sb2.append(string7);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str211 = (String) entry.getKey();
                                    C۰۳۱۹x r10 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str211 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r10.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r10.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str211 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case 79072527:
                        if (str15.equals("SOCKS")) {
                            C1.l0(arrayList3, "type", "socks5");
                            C1.l0(arrayList3, "server", C1.u0(str19));
                            C1.m0(arrayList3, "port", String.valueOf(i9));
                            if (!p۰۷۱u2.g.H(str22)) {
                                C1.l0(arrayList3, "username", C1.u0(str22));
                                strU0 = C1.u0(str24);
                                C1.l0(arrayList3, "password", strU0);
                            }
                            C1.m0(arrayList3, "udp", "true");
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string8 = sb.toString();
                            p۰۴۵m2.j.e(string8, "toString(...)");
                            sb2.append(string8);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str212 = (String) entry.getKey();
                                    C۰۳۱۹x r12 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str212 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r12.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r12.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str212 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case 81755887:
                        if (str15.equals("VLESS")) {
                            C1.l0(arrayList3, "type", "vless");
                            C1.l0(arrayList3, "server", C1.u0(str19));
                            C1.m0(arrayList3, "port", String.valueOf(i9));
                            C1.l0(arrayList3, "uuid", C1.u0(str24));
                            C1.m0(arrayList3, "udp", "true");
                            C1.C0(r44, arrayList3, new C۰۳۲۱y(arrayList3, 0));
                            String str31 = r44.f۳۸۱۷o;
                            if (!p۰۷۱u2.g.H(str31)) {
                                C1.l0(arrayList3, "flow", C1.u0(str31));
                            }
                            C1.F0(r44, arrayList3);
                            C1.u(r44, z13, arrayList3);
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string9 = sb.toString();
                            p۰۴۵m2.j.e(string9, "toString(...)");
                            sb2.append(string9);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str213 = (String) entry.getKey();
                                    C۰۳۱۹x r15 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str213 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r15.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r15.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str213 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case 81785678:
                        if (str15.equals("VMESS")) {
                            C1.l0(arrayList3, "type", "vmess");
                            C1.l0(arrayList3, "server", C1.u0(str19));
                            C1.m0(arrayList3, "port", String.valueOf(i9));
                            C1.l0(arrayList3, "uuid", C1.u0(str24));
                            C1.m0(arrayList3, "alterId", "0");
                            C1.l0(arrayList3, "cipher", "auto");
                            C1.m0(arrayList3, "udp", "true");
                            C1.C0(r44, arrayList3, new C۰۳۲۱y(arrayList3, 1));
                            C1.F0(r44, arrayList3);
                            C1.u(r44, z13, arrayList3);
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string10 = sb.toString();
                            p۰۴۵m2.j.e(string10, "toString(...)");
                            sb2.append(string10);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str214 = (String) entry.getKey();
                                    C۰۳۱۹x r16 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str214 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r16.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r16.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str214 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case 607540207:
                        if (str15.equals("SHADOWSOCKS")) {
                            C1.l0(arrayList3, "type", "ss");
                            C1.l0(arrayList3, "server", C1.u0(str19));
                            C1.m0(arrayList3, "port", String.valueOf(i9));
                            String str32 = r44.f۳۸۳۴x;
                            if (p۰۷۱u2.g.H(str32)) {
                                str32 = "chacha20-ietf-poly1305";
                            }
                            C1.l0(arrayList3, "cipher", C1.u0(str32));
                            strU0 = C1.u0(str24);
                            C1.l0(arrayList3, "password", strU0);
                            C1.m0(arrayList3, "udp", "true");
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string11 = sb.toString();
                            p۰۴۵m2.j.e(string11, "toString(...)");
                            sb2.append(string11);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str215 = (String) entry.getKey();
                                    C۰۳۱۹x r17 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str215 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r17.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r17.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str215 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    case 1845823776:
                        if (str15.equals("WIREGUARD")) {
                            C1.K0(arrayList3, "type", "wireguard");
                            List listS2 = p۰۷۱u2.g.S(r44.f۳۷۶۶D, new char[]{','}, 0, 6);
                            ArrayList arrayList4 = new ArrayList(Z1.p.W(listS2));
                            Iterator it5 = listS2.iterator();
                            while (it5.hasNext()) {
                                arrayList4.add(p۰۷۱u2.g.d0((String) it5.next()).toString());
                            }
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj : arrayList4) {
                                if (((String) obj).length() > 0) {
                                    arrayList5.add(obj);
                                }
                            }
                            Iterator it6 = arrayList5.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next = it6.next();
                                    Iterator it7 = it6;
                                    if (!(!p۰۷۱u2.g.z((String) next, ':'))) {
                                        it6 = it7;
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            String str33 = (String) next;
                            Iterator it8 = arrayList5.iterator();
                            while (true) {
                                if (it8.hasNext()) {
                                    next2 = it8.next();
                                    Iterator it9 = it8;
                                    if (!p۰۷۱u2.g.z((String) next2, ':')) {
                                        it8 = it9;
                                    }
                                } else {
                                    next2 = null;
                                }
                            }
                            String str34 = (String) next2;
                            if (str33 != null) {
                                C1.K0(arrayList3, "ip", C1.u0(str33));
                            }
                            if (str34 != null) {
                                C1.K0(arrayList3, "ipv6", C1.u0(str34));
                            }
                            String str35 = r44.f۳۷۶۵B;
                            if (!p۰۷۱u2.g.H(str35)) {
                                str24 = str35;
                            }
                            C1.K0(arrayList3, "private-key", C1.u0(str24));
                            C1.K0(arrayList3, "udp", "true");
                            if (i10 > 0) {
                                C1.K0(arrayList3, "mtu", String.valueOf(H1.n.a(i10)));
                            }
                            arrayList3.add("    peers:");
                            arrayList3.add("      - server: ".concat(C1.u0(str19)));
                            arrayList3.add("        port: " + i9);
                            arrayList3.add("        public-key: ".concat(C1.u0(r44.C)));
                            arrayList3.add("        allowed-ips: [\"0.0.0.0/0\", \"::/0\"]");
                            List listS3 = p۰۷۱u2.g.S(r44.f۳۷۶۷E, new char[]{','}, 0, 6);
                            ArrayList arrayList6 = new ArrayList(Z1.p.W(listS3));
                            Iterator it10 = listS3.iterator();
                            while (it10.hasNext()) {
                                arrayList6.add(p۰۷۱u2.n.w(p۰۷۱u2.g.d0((String) it10.next()).toString()));
                            }
                            if (arrayList6.size() != 3) {
                                arrayList2 = null;
                            } else {
                                if (!arrayList6.isEmpty()) {
                                    Iterator it11 = arrayList6.iterator();
                                    while (true) {
                                        if (it11.hasNext()) {
                                            Integer num7 = (Integer) it11.next();
                                            if (num7 == null || !new p۰۶۰r2.d(0, 255, 1).b(num7.intValue())) {
                                                arrayList2 = null;
                                            }
                                        }
                                    }
                                }
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj2 : arrayList6) {
                                    if (obj2 != null) {
                                        arrayList7.add(obj2);
                                    }
                                }
                                arrayList2 = arrayList7;
                            }
                            if (arrayList2 != null) {
                                arrayList3.add("        reserved: [" + Z1.n.k0(arrayList2, ", ", null, null, null, 62) + "]");
                            }
                            if (r44.f۳۷۶۸F) {
                                arrayList3.add("    amnezia-wg-option:");
                                arrayList3.add("      jc: " + r44.f۳۷۶۹G);
                                arrayList3.add("      jmin: " + r44.f۳۷۷۰H);
                                arrayList3.add("      jmax: " + r44.f۳۷۷۱I);
                                arrayList3.add("      s1: " + r44.f۳۷۷۲J);
                                arrayList3.add("      s2: " + r44.f۳۷۷۳K);
                                arrayList3.add("      h1: ".concat(C1.u0(r44.f۳۷۷۴L)));
                                arrayList3.add("      h2: ".concat(C1.u0(r44.f۳۷۷۵M)));
                                arrayList3.add("      h3: ".concat(C1.u0(r44.f۳۷۷۶N)));
                                arrayList3.add("      h4: ".concat(C1.u0(r44.f۳۷۷۷O)));
                            }
                            sb = new StringBuilder();
                            sb.append("  - name: " + C1.u0(str21) + "\n");
                            it = Z1.n.c0(1, arrayList3).iterator();
                            while (it.hasNext()) {
                                sb.append((String) it.next());
                                sb.append('\n');
                            }
                            String string12 = sb.toString();
                            p۰۴۵m2.j.e(string12, "toString(...)");
                            sb2.append(string12);
                            sb2.append("proxy-groups:\n");
                            z7 = oVarA.f۳۲۱۲Z;
                            if (z7) {
                                sb2.append("  - name: AUTO\n    type: url-test\n    proxies:\n");
                                sb2.append("      - " + C1.u0(str21) + "\n");
                                sb2.append("    url: https://cp.cloudflare.com/generate_204\n    interval: 180\n    tolerance: 50\n");
                            }
                            sb2.append("  - name: SELECT\n    type: select\n    proxies:\n");
                            if (z7) {
                                sb2.append("      - AUTO\n");
                            }
                            sb2.append("      - " + C1.u0(str21) + "\n");
                            sb2.append("      - DIRECT\n");
                            linkedHashMap = new LinkedHashMap();
                            arrayList = new ArrayList();
                            if (oVarA.f۳۱۸۸A) {
                                it3 = Z1.o.S("10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16", "127.0.0.0/8").iterator();
                                while (it3.hasNext()) {
                                    arrayList.add("IP-CIDR," + ((String) it3.next()) + ",DIRECT,no-resolve");
                                }
                                if (z12) {
                                    arrayList.add("IP-CIDR6,fc00::/7,DIRECT,no-resolve");
                                    arrayList.add("IP-CIDR6,fe80::/10,DIRECT,no-resolve");
                                }
                            }
                            if (oVarA.f۳۱۹۷K) {
                                arrayList.add("AND,((NETWORK,UDP),(DST-PORT,443)),REJECT");
                            }
                            if (oVarA.f۳۱۹۶J) {
                                linkedHashMap.put("ads", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ads.txt"));
                                arrayList.add("RULE-SET,ads,REJECT");
                            }
                            i6 = oVarA.f۳۲۵۶w;
                            if (i6 == 3) {
                                C1.t0(arrayList, arrayListE, "DIRECT");
                                C1.t0(arrayList, arrayListE2, "SELECT");
                                C1.t0(arrayList, arrayListE3, "REJECT");
                            } else {
                                if (i6 != 1) {
                                    str5 = "SELECT";
                                } else if (i6 != 2) {
                                    str5 = "DIRECT";
                                } else {
                                    str5 = "REJECT";
                                }
                                linkedHashMap.put("ir", new C۰۳۱۹x("domain", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ir.txt"));
                                linkedHashMap.put("ircidr", new C۰۳۱۹x("ipcidr", "https://raw.githubusercontent.com/Chocolate4U/Iran-clash-rules/release/ircidr.txt"));
                                arrayList.add("RULE-SET,ir,".concat(str5));
                                arrayList.add("RULE-SET,ircidr," + str5 + ",no-resolve");
                            }
                            arrayList.add("MATCH,SELECT");
                            if (!linkedHashMap.isEmpty()) {
                                sb2.append("rule-providers:\n");
                                while (r0.hasNext()) {
                                    String str216 = (String) entry.getKey();
                                    C۰۳۱۹x r18 = (C۰۳۱۹x) entry.getValue();
                                    sb2.append("  " + str216 + ":\n");
                                    sb2.append("    type: http\n    format: text\n");
                                    sb2.append("    behavior: " + r18.f۳۹۶۷a + "\n");
                                    sb2.append("    url: " + C1.u0(r18.f۳۹۶۸b) + "\n");
                                    sb2.append("    path: ./ruleset/" + str216 + ".txt\n");
                                    sb2.append("    interval: 86400\n");
                                }
                            }
                            sb2.append("rules:\n");
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb2.append("  - " + ((String) it2.next()) + "\n");
                            }
                            strA = sb2.toString();
                            p۰۴۵m2.j.e(strA, "toString(...)");
                            k3 = k5;
                            break;
                        }
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                    default:
                        throw new IllegalArgumentException(A.k.g("Protocol ", str15, " is not supported by the Mihomo engine"));
                }
            }
            ArrayList arrayListE4 = e(str9);
            ArrayList arrayListE5 = e(str10);
            ArrayList arrayListE6 = e(str11);
            int i11 = oVarA.f۳۲۰۹W;
            String str36 = i11 != 1 ? i11 != 2 ? "mixed" : "gvisor" : "system";
            String str37 = p۰۴۵m2.j.a(str14, "warning") ? "warn" : str14;
            String str38 = p۰۷۱u2.g.H(str12) ? "1.1.1.1" : str12;
            String str39 = p۰۷۱u2.g.H(str13) ? "8.8.8.8" : str13;
            if (num6 != null) {
                iIntValue = num6.intValue();
            }
            int i12 = oVarA.f۳۲۵۱t0;
            if (i12 == 1) {
                str3 = "prefer_ipv4";
            } else if (i12 == 2) {
                str3 = "prefer_ipv6";
            } else if (i12 != 3) {
                if (i12 != 4) {
                    str4 = null;
                } else {
                    str3 = "ipv6_only";
                }
                k3 = k5;
                strA = C1.c(r44, oVarA.f۳۲۵۶w, arrayListE4, arrayListE5, arrayListE6, oVarA.f۳۱۸۹B, str36, oVarA.f۳۲۱۰X, oVarA.f۳۲۱۱Y, oVarA.f۳۲۱۲Z, str37, str38, str39, oVarA.f۳۱۹۵I, str2, oVarA.f۳۱۹۶J, oVarA.f۳۱۹۷K, oVarA.f۳۱۸۸A, iIntValue, oVarA.f۳۲۰۰N, str4, oVarA.f۳۲۵۳u0, oVarA.f۳۲۵۵v0, oVarA.f۳۲۲۴f0, p۰۷۱u2.g.d0(str8).toString(), p۰۷۱u2.g.d0(str7).toString(), !z9);
            } else {
                str3 = "ipv4_only";
            }
            str4 = str3;
            k3 = k5;
            strA = C1.c(r44, oVarA.f۳۲۵۶w, arrayListE4, arrayListE5, arrayListE6, oVarA.f۳۱۸۹B, str36, oVarA.f۳۲۱۰X, oVarA.f۳۲۱۱Y, oVarA.f۳۲۱۲Z, str37, str38, str39, oVarA.f۳۱۹۵I, str2, oVarA.f۳۱۹۶J, oVarA.f۳۱۹۷K, oVarA.f۳۱۸۸A, iIntValue, oVarA.f۳۲۰۰N, str4, oVarA.f۳۲۵۳u0, oVarA.f۳۲۵۵v0, oVarA.f۳۲۲۴f0, p۰۷۱u2.g.d0(str8).toString(), p۰۷۱u2.g.d0(str7).toString(), !z9);
        } else {
            k3 = k5;
            List list = Q1.f۳۵۷۷a;
            ArrayList arrayListE7 = e(str9);
            ArrayList arrayListE8 = e(str10);
            ArrayList arrayListE9 = e(str11);
            boolean z14 = y3 == Y0.f۳۶۴۱i;
            String str40 = p۰۷۱u2.g.H(str12) ? "1.1.1.1" : str12;
            String str41 = p۰۷۱u2.g.H(str13) ? "8.8.8.8" : str13;
            if (num != null) {
                iIntValue = num.intValue();
            }
            int iIntValue2 = num2 != null ? num2.intValue() : oVarA.f۳۱۹۹M;
            int i13 = oVarA.f۳۲۳۸m0;
            String str42 = i13 != 0 ? i13 != 2 ? "IPIfNonMatch" : "IPOnDemand" : "AsIs";
            String str43 = oVarA.f۳۲۴۰n0;
            if (p۰۷۱u2.g.H(str43)) {
                map = Z1.x.f۶۸۷۸h;
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it12 = p۰۷۱u2.g.S(str43, new char[]{'\n', ','}, 0, 6).iterator();
                while (it12.hasNext()) {
                    String string13 = p۰۷۱u2.g.d0((String) it12.next()).toString();
                    if (string13.length() != 0) {
                        int i14 = 0;
                        while (true) {
                            if (i14 >= string13.length()) {
                                i4 = 2;
                                if (p۰۷۱u2.g.z(string13, ':')) {
                                    i5 = 0;
                                    listS = p۰۷۱u2.g.S(string13, new char[]{':'}, 2, 2);
                                }
                            } else if (p۰۶۷t2.i.g(string13.charAt(i14))) {
                                i4 = 2;
                                listS = new p۰۷۱u2.e("\\s+").d(string13, 2);
                                i5 = 0;
                            } else {
                                i14++;
                            }
                            if (listS.size() == i4) {
                                String string14 = p۰۷۱u2.g.d0((String) listS.get(i5)).toString();
                                String string15 = p۰۷۱u2.g.d0((String) listS.get(1)).toString();
                                if (string14.length() > 0 && string15.length() > 0) {
                                    linkedHashMap2.put(string14, string15);
                                }
                            }
                        }
                    }
                }
                map = linkedHashMap2;
            }
            String string16 = p۰۷۱u2.g.d0(str8).toString();
            String string17 = p۰۷۱u2.g.d0(str7).toString();
            K1.b bVar = dVarC instanceof K1.b ? (K1.b) dVarC : null;
            strA = Q1.a(r44, oVarA.f۳۲۵۶w, arrayListE7, arrayListE8, arrayListE9, oVarA.f۳۲۰۴R, oVarA.f۳۲۰۸V, z14, oVarA.f۳۲۰۵S, oVarA.f۳۲۰۷U, oVarA.f۳۲۰۶T, str40, str41, oVarA.f۳۱۹۵I, str2, oVarA.f۳۱۹۶J, oVarA.f۳۱۹۷K, oVarA.f۳۱۸۸A, iIntValue, iIntValue2, oVarA.f۳۲۰۰N, oVarA.f۳۲۳۰i0, oVarA.f۳۲۳۲j0, oVarA.f۳۲۳۴k0, oVarA.f۳۲۳۶l0, str42, map, oVarA.f۳۲۴۲o0, oVarA.p0, string16, string17, bVar != null ? bVar.f۴۲۶۷a : null, dVarC instanceof K1.a ? num5 : null, iD, iB, r35);
        }
        return new Y1.g(k3, strA);
    }

    public static ArrayList e(String str) {
        List listK = p۰۷۱u2.g.K(str);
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
        return arrayList2;
    }

    public static void f() {
        p۰۴۱l2.f fVar = f۳۴۴۵k;
        if (fVar == null) {
            return;
        }
        try {
            fVar.f(f۳۴۴۰f.getValue(), f۳۴۴۲h.getValue(), Long.valueOf(f۳۴۴۳i));
        } catch (Throwable th) {
            Y0.d.s(th);
        }
    }

    public static void g() {
        Object objS;
        try {
            p۰۴۱l2.c cVar = f۳۴۳۸d;
            if (cVar != null) {
                cVar.i(f۳۴۳۶b.getValue());
                objS = Y1.n.f۶۷۷۲a;
            } else {
                objS = null;
            }
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("Persistence hook failed: ", thA.getMessage(), L.f۳۵۲۶a, "STORE");
        }
    }

    public static K h(C۰۲۹۰m1 r5) {
        p۰۴۵m2.j.f(r5, "server");
        String str = r5.f۳۷۶۴A;
        if (str != null) {
            if (!(!p۰۷۱u2.g.H(str))) {
                str = null;
            }
            if (str != null) {
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("outbounds");
                    if (jSONArrayOptJSONArray == null) {
                        return null;
                    }
                    int length = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.has("type")) {
                                return K.f۳۵۱۴i;
                            }
                            if (jSONObjectOptJSONObject.has("protocol")) {
                                return K.f۳۵۱۳h;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public static void i(List list) {
        p۰۴۵m2.j.f(list, "list");
        p۰۹۰z2.V v3 = f۳۴۳۶b;
        List list2 = (List) v3.getValue();
        p۰۹۰z2.V v4 = f۳۴۳۹e;
        int iW = C1.w(list2, ((Number) v4.getValue()).intValue(), list);
        v3.getClass();
        v3.l(null, list);
        Integer numValueOf = Integer.valueOf(iW);
        v4.getClass();
        v4.l(null, numValueOf);
    }

    public static void j(String str, List list) {
        p۰۴۵m2.j.f(str, "subscriptionId");
        p۰۹۰z2.V v3 = f۳۴۳۶b;
        Iterable iterable = (Iterable) v3.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!p۰۴۵m2.j.a(((C۰۲۹۰m1) obj).f۳۸۳۵x0, str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayListQ0 = Z1.n.q0(arrayList, list);
        List list2 = (List) v3.getValue();
        p۰۹۰z2.V v4 = f۳۴۳۹e;
        int iW = C1.w(list2, ((Number) v4.getValue()).intValue(), arrayListQ0);
        v3.getClass();
        v3.l(null, arrayListQ0);
        Integer numValueOf = Integer.valueOf(iW);
        v4.getClass();
        v4.l(null, numValueOf);
        g();
    }

    public static K k(C۰۲۹۰m1 r8) {
        p۰۴۵m2.j.f(r8, "server");
        if (r8.b()) {
            return K.f۳۵۱۳h;
        }
        String str = r8.f۳۷۹۳c;
        if (p۰۴۵m2.j.a(str, "MASQUE")) {
            return H1.m.a().f۳۲۵۰t == 3 ? K.f۳۵۱۵j : K.f۳۵۱۴i;
        }
        K kH = h(r8);
        if (kH != null) {
            return kH;
        }
        if (Z1.o.S("ANYTLS", "SHADOWTLS", "SSH").contains(str)) {
            return K.f۳۵۱۴i;
        }
        Set set = K1.e.f۴۲۶۹a;
        if (!(K1.e.c(r8, H1.m.a()) instanceof K1.c)) {
            return K.f۳۵۱۳h;
        }
        String str2 = r8.f۳۸۰۱g;
        if (p۰۴۵m2.j.a(str2, "xhttp") || p۰۴۵m2.j.a(str2, "kcp")) {
            return K.f۳۵۱۳h;
        }
        int i3 = H1.m.a().f۳۲۵۰t;
        if (i3 == 1) {
            return K.f۳۵۱۳h;
        }
        if (i3 == 2) {
            return K.f۳۵۱۴i;
        }
        if (i3 != 3) {
            return (r8.b() || p۰۴۵m2.j.a(str2, "xhttp") || p۰۴۵m2.j.a(str2, "kcp") || !Z1.o.S("HYSTERIA2", "TUIC", "WIREGUARD", "ANYTLS", "SHADOWTLS", "SSH", "MASQUE").contains(str)) ? K.f۳۵۱۳h : K.f۳۵۱۴i;
        }
        return K.f۳۵۱۵j;
    }

    public static C۰۲۹۰m1 l() {
        p۰۹۰z2.V v3 = f۳۴۳۶b;
        C۰۲۹۰m1 r3 = (C۰۲۹۰m1) Z1.n.g0(((Number) f۳۴۳۹e.getValue()).intValue(), (List) v3.getValue());
        return r3 == null ? (C۰۲۹۰m1) Z1.n.f0((List) v3.getValue()) : r3;
    }

    public static void m(D d3) {
        p۰۹۰z2.V v3 = f۳۴۴۰f;
        v3.getClass();
        v3.l(null, d3);
        if ((d3 instanceof C۰۳۲۳z) && f۳۴۴۳i == 0) {
            f۳۴۴۳i = System.currentTimeMillis();
        }
        if ((d3 instanceof B) || (d3 instanceof C)) {
            p۰۹۰z2.V v4 = f۳۴۴۲h;
            Y1.g gVar = new Y1.g(0L, 0L);
            v4.getClass();
            v4.l(null, gVar);
            f۳۴۴۳i = 0L;
        }
        f();
    }

    public static void n(long j3, long j4) {
        Y1.g gVar = new Y1.g(Long.valueOf(j3), Long.valueOf(j4));
        p۰۹۰z2.V v3 = f۳۴۴۲h;
        v3.getClass();
        v3.l(null, gVar);
        f();
    }

    public static void o(C۰۲۹۰m1 r6) {
        p۰۹۰z2.V v3 = f۳۴۳۶b;
        ArrayList arrayListA0 = Z1.n.A0((Collection) v3.getValue());
        Iterator it = arrayListA0.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (p۰۴۵m2.j.a(((C۰۲۹۰m1) it.next()).f۳۷۸۹a, r6.f۳۷۸۹a)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            return;
        }
        arrayListA0.set(i3, r6);
        v3.getClass();
        v3.l(null, arrayListA0);
        g();
    }
}
