package I1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۳۵۷۷a = Z1.o.S("AsIs", "UseIP", "UseIPv4", "UseIPv6", "UseIPv4v6", "UseIPv6v4", "ForceIP", "ForceIPv4", "ForceIPv6", "ForceIPv4v6", "ForceIPv6v4");

    public static String a(C۰۲۹۰m1 r27, int i3, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z3, String str, boolean z4, boolean z5, boolean z6, boolean z7, String str2, String str3, boolean z8, String str4, boolean z9, boolean z10, boolean z11, int i4, int i5, boolean z12, int i6, int i7, boolean z13, boolean z14, String str5, Map map, boolean z15, boolean z16, String str6, String str7, K1.f fVar, Integer num, int i8, int i9, C۰۲۹۰m1 r62) {
        boolean z17;
        int i10;
        String str8;
        String str9;
        JSONObject jSONObjectPut;
        String str10;
        String str11;
        String str12;
        int i11;
        JSONObject jSONObjectC;
        JSONObject jSONObjectPut2;
        p۰۴۵m2.j.f(r27, "server");
        p۰۴۵m2.j.f(str, "logLevel");
        p۰۴۵m2.j.f(str6, "socksUser");
        p۰۴۵m2.j.f(str7, "socksPass");
        String str13 = r27.f۳۷۶۴A;
        if (str13 != null && !p۰۷۱u2.g.H(str13)) {
            try {
                if (new JSONObject(str13).has("outbounds")) {
                    return str13;
                }
                throw new IllegalStateException("Stored Xray config has no outbounds; it does not look like an Xray config");
            } catch (Exception e3) {
                throw new IllegalStateException("Stored Xray config is not valid JSON: " + e3.getMessage(), e3);
            }
        }
        String str14 = r27.f۳۷۹۳c;
        String str15 = r27.f۳۸۰۹k;
        boolean z18 = num == null && fVar != null && p۰۴۵m2.j.a(fVar.f۴۲۷۲c, "FRAGMENT") && fVar.f۴۲۸۲m > 0 && p۰۴۵m2.j.a(str15, "tls") && Z1.o.S("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS").contains(str14);
        boolean z19 = z18 || (num == null && z4 && p۰۴۵m2.j.a(str15, "tls") && Z1.o.S("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS").contains(str14));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("log", new JSONObject().put("loglevel", str));
        JSONObject jSONObjectPut3 = new JSONObject().put("levels", new JSONObject().put("8", new JSONObject().put("handshake", 4).put("connIdle", 300).put("uplinkOnly", 1).put("downlinkOnly", 1)));
        if (z6) {
            jSONObject.put("stats", new JSONObject());
            jSONObjectPut3.put("system", new JSONObject().put("statsOutboundUplink", true).put("statsOutboundDownlink", true));
        }
        jSONObject.put("policy", jSONObjectPut3);
        String str16 = str4 == null ? z8 ? "https://dns.google/dns-query" : str2 : str4;
        JSONArray jSONArray = new JSONArray();
        if (z7) {
            jSONObject.put("fakedns", new JSONObject());
            jSONArray.put("fakedns");
        }
        jSONArray.put(str16);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str17 = r27.f۳۷۹۵d;
        if (!p۰۷۱u2.g.H(str17)) {
            if (str17.length() <= 0) {
                linkedHashSet.add(str17);
                break;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= str17.length()) {
                    if (!p۰۷۱u2.g.z(str17, '.') && !p۰۷۱u2.g.z(str17, ':')) {
                        break;
                    }
                    break;
                    break;
                }
                char cCharAt = str17.charAt(i12);
                if (Character.isDigit(cCharAt) || p۰۷۱u2.g.z(".:abcdefABCDEF", cCharAt)) {
                    i12++;
                }
                linkedHashSet.add(str17);
                break;
            }
        }
        if (i3 == 3) {
            ArrayList arrayList4 = new ArrayList(Z1.p.W(arrayList2));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList4.add(p۰۷۱u2.g.d0((String) it.next()).toString());
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : arrayList4) {
                if (((String) obj).length() > 0) {
                    arrayList5.add(obj);
                }
            }
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                linkedHashSet.add((String) it2.next());
            }
        }
        if (!linkedHashSet.isEmpty()) {
            JSONObject jSONObjectPut4 = new JSONObject().put("address", str16);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                jSONArray2.put((String) it3.next());
            }
            jSONArray.put(jSONObjectPut4.put("domains", jSONArray2));
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        if (z11) {
            linkedHashSet2.add("geosite:private");
        }
        if (i3 == 0) {
            linkedHashSet2.add("domain:ir");
            linkedHashSet2.add("geosite:category-ir");
        } else if (i3 == 3) {
            ArrayList arrayList6 = new ArrayList(Z1.p.W(arrayList));
            for (Iterator it4 = arrayList.iterator(); it4.hasNext(); it4 = it4) {
                arrayList6.add(p۰۷۱u2.g.d0((String) it4.next()).toString());
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj2 : arrayList6) {
                if (((String) obj2).length() > 0) {
                    arrayList7.add(obj2);
                }
            }
            Iterator it5 = arrayList7.iterator();
            while (it5.hasNext()) {
                linkedHashSet2.add((String) it5.next());
            }
        }
        if (!linkedHashSet2.isEmpty()) {
            JSONObject jSONObjectPut5 = new JSONObject().put("address", str3);
            JSONArray jSONArray3 = new JSONArray();
            Iterator it6 = linkedHashSet2.iterator();
            while (it6.hasNext()) {
                jSONArray3.put((String) it6.next());
            }
            jSONArray.put(jSONObjectPut5.put("domains", jSONArray3).put("skipFallback", true).put("tag", "direct-dns"));
        } else {
            jSONArray.put(str3);
        }
        JSONObject jSONObjectPut6 = new JSONObject().put("servers", jSONArray);
        if (!map.isEmpty()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
            }
            jSONObjectPut6.put("hosts", jSONObject2);
        }
        if (z15) {
            z17 = true;
            jSONObjectPut6.put("serveStale", true);
        } else {
            z17 = true;
        }
        if (z16) {
            jSONObjectPut6.put("enableParallelQuery", z17);
        }
        jSONObject.put("dns", jSONObjectPut6);
        boolean z20 = r27.b() && i8 > 0;
        String str18 = z12 ? "0.0.0.0" : "127.0.0.1";
        JSONArray jSONArray4 = new JSONArray();
        boolean z21 = z18;
        boolean z22 = z19;
        if ((!p۰۷۱u2.g.H(str6)) && (!p۰۷۱u2.g.H(str7))) {
            str8 = str6;
            str9 = str7;
            jSONObjectPut = new JSONObject().put("auth", "password").put("accounts", new JSONArray().put(new JSONObject().put("user", str8).put("pass", str9))).put("udp", true);
            i10 = 8;
        } else {
            i10 = 8;
            str8 = str6;
            str9 = str7;
            jSONObjectPut = new JSONObject().put("auth", "noauth").put("udp", true);
        }
        JSONObject jSONObjectPut7 = A.k.n("tag", "socks-in", "listen", str18).put("port", i4).put("protocol", "socks").put("settings", jSONObjectPut.put("userLevel", i10));
        if (z5) {
            jSONObjectPut7.put("sniffing", e(z14, z7));
        }
        p۰۴۵m2.j.c(jSONObjectPut7);
        JSONArray jSONArrayPut = jSONArray4.put(jSONObjectPut7);
        JSONObject jSONObjectPut8 = new JSONObject().put("userLevel", 8);
        if ((!p۰۷۱u2.g.H(str6)) && (!p۰۷۱u2.g.H(str7))) {
            jSONObjectPut8.put("accounts", new JSONArray().put(new JSONObject().put("user", str8).put("pass", str9)));
        }
        JSONObject jSONObjectPut9 = A.k.n("tag", "http-in", "listen", str18).put("port", i5).put("protocol", "http").put("settings", jSONObjectPut8);
        if (z5) {
            jSONObjectPut9.put("sniffing", e(z14, z7));
        }
        p۰۴۵m2.j.c(jSONObjectPut9);
        JSONArray jSONArrayPut2 = jSONArrayPut.put(jSONObjectPut9);
        if (z20 != 0) {
            i11 = i9;
            if (i11 > 0) {
                str10 = "127.0.0.1";
                str11 = "socks";
                str12 = "udp";
                jSONArrayPut2.put(A.k.n("tag", "aether-egress", "listen", str10).put("port", i11).put("protocol", str11).put("settings", new JSONObject().put("auth", "noauth").put(str12, true)));
            } else {
                str10 = r8;
                str11 = "socks";
                str12 = "udp";
            }
        } else {
            str10 = r8;
            str11 = "socks";
            str12 = "udp";
            i11 = i9;
        }
        jSONObject.put("inbounds", jSONArrayPut2);
        JSONArray jSONArray5 = new JSONArray();
        if (z20 != 0) {
            jSONObjectC = A.k.n("tag", "proxy", "protocol", str11).put("settings", new JSONObject().put("servers", new JSONArray().put(new JSONObject().put("address", str10).put("port", i8)))).put("streamSettings", new JSONObject().put("sockopt", new JSONObject().put("mark", 255)));
            p۰۴۵m2.j.e(jSONObjectC, "put(...)");
        } else {
            jSONObjectC = c(r27, z3, z22, i6, i7, z13, num);
        }
        JSONArray jSONArrayPut3 = jSONArray5.put(jSONObjectC).put(A.k.n("tag", "direct", "protocol", "freedom").put("streamSettings", new JSONObject().put("sockopt", new JSONObject().put("domainStrategy", "UseIP").put("happyEyeballs", new JSONObject().put("tryDelayMs", 250).put("interleave", 2))))).put(A.k.n("tag", "block", "protocol", "blackhole").put("settings", new JSONObject().put("response", new JSONObject().put("type", "http")))).put(new JSONObject().put("tag", "dns-out").put("protocol", "dns"));
        if (z22) {
            K1.f fVar2 = z21 ? fVar : null;
            jSONArrayPut3.put(fVar2 != null ? b(fVar2.f۴۲۸۱l + "-" + fVar2.f۴۲۸۲m, fVar2.f۴۲۸۳n + "-" + fVar2.f۴۲۸۴o) : b("100-200", "10-20"));
        }
        if (z20 != 0 && i11 > 0) {
            if (r62 == null) {
                jSONObjectPut2 = A.k.n("tag", "aether-exit", "protocol", "freedom").put("targetStrategy", "ForceIPv4v6");
                p۰۴۵m2.j.e(jSONObjectPut2, "put(...)");
            } else {
                jSONObjectPut2 = c(r62, false, false, 8, 8, true, null).put("tag", "aether-exit");
                if (!jSONObjectPut2.has("targetStrategy")) {
                    jSONObjectPut2.put("targetStrategy", "ForceIPv4v6");
                }
            }
            jSONArrayPut3.put(jSONObjectPut2);
        }
        jSONObject.put("outbounds", jSONArrayPut3);
        JSONArray jSONArray6 = new JSONArray();
        jSONArray6.put(new JSONObject().put("type", "field").put("inboundTag", new JSONArray().put("socks-in")).put("port", "53").put("outboundTag", "dns-out"));
        String str19 = "direct";
        if (z11) {
            jSONArray6.put(new JSONObject().put("type", "field").put("ip", new JSONArray().put("geoip:private")).put("outboundTag", "direct"));
            jSONArray6.put(new JSONObject().put("type", "field").put("domain", new JSONArray().put("geosite:private")).put("outboundTag", "direct"));
        }
        if (z10) {
            jSONArray6.put(A.k.n("type", "field", "network", str12).put("port", "443").put("outboundTag", "block"));
        }
        if (z9) {
            jSONArray6.put(new JSONObject().put("type", "field").put("domain", new JSONArray().put("geosite:category-ads-all")).put("outboundTag", "block"));
        }
        if (i3 == 3) {
            d(jSONArray6, arrayList, "direct");
            d(jSONArray6, arrayList2, "proxy");
            d(jSONArray6, arrayList3, "block");
        } else {
            if (i3 == 1) {
                str19 = "proxy";
            } else if (i3 == 2) {
                str19 = "block";
            }
            jSONArray6.put(new JSONObject().put("type", "field").put("domain", new JSONArray().put("domain:ir").put("geosite:category-ir")).put("outboundTag", str19));
            jSONArray6.put(new JSONObject().put("type", "field").put("ip", new JSONArray().put("geoip:ir")).put("outboundTag", str19));
        }
        JSONObject jSONObjectPut10 = new JSONObject().put("domainStrategy", str5).put("rules", jSONArray6);
        p۰۴۵m2.j.e(jSONObjectPut10, "put(...)");
        if (z20 && i11 > 0) {
            JSONArray jSONArrayOptJSONArray = jSONObjectPut10.optJSONArray("rules");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            JSONArray jSONArrayPut4 = new JSONArray().put(new JSONObject().put("type", "field").put("inboundTag", new JSONArray().put("aether-egress")).put("outboundTag", "aether-exit"));
            int length = jSONArrayOptJSONArray.length();
            for (int i13 = 0; i13 < length; i13++) {
                jSONArrayPut4.put(jSONArrayOptJSONArray.get(i13));
            }
            jSONObjectPut10.put("rules", jSONArrayPut4);
        }
        jSONObject.put("routing", jSONObjectPut10);
        String string = jSONObject.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static JSONObject b(String str, String str2) throws JSONException {
        JSONObject jSONObjectPut = A.k.n("tag", "fragment", "protocol", "freedom").put("settings", new JSONObject().put("fragment", A.k.n("packets", "tlshello", "length", str).put("interval", str2)));
        p۰۴۵m2.j.e(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0416  */
    /* JADX WARN: Code duplicated, block: B:103:0x0433  */
    /* JADX WARN: Code duplicated, block: B:105:0x043e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0441  */
    /* JADX WARN: Code duplicated, block: B:109:0x0453  */
    /* JADX WARN: Code duplicated, block: B:110:0x0455  */
    /* JADX WARN: Code duplicated, block: B:114:0x047c A[LOOP:6: B:112:0x0476->B:114:0x047c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x049d  */
    /* JADX WARN: Code duplicated, block: B:123:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:127:0x04cf A[LOOP:8: B:125:0x04c9->B:127:0x04cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:134:0x0516 A[LOOP:9: B:132:0x0510->B:134:0x0516, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x0537  */
    /* JADX WARN: Code duplicated, block: B:143:0x0550  */
    /* JADX WARN: Code duplicated, block: B:146:0x055f A[LOOP:11: B:144:0x0559->B:146:0x055f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x0572  */
    /* JADX WARN: Code duplicated, block: B:151:0x0579  */
    /* JADX WARN: Code duplicated, block: B:154:0x0583  */
    /* JADX WARN: Code duplicated, block: B:156:0x0596  */
    /* JADX WARN: Code duplicated, block: B:159:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:161:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:164:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:165:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:168:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:173:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:176:0x0602  */
    /* JADX WARN: Code duplicated, block: B:179:0x060e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0619  */
    /* JADX WARN: Code duplicated, block: B:183:0x061c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0628  */
    /* JADX WARN: Code duplicated, block: B:189:0x0632  */
    /* JADX WARN: Code duplicated, block: B:190:0x064c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0654  */
    /* JADX WARN: Code duplicated, block: B:195:0x069b  */
    /* JADX WARN: Code duplicated, block: B:199:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:202:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:205:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:208:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:209:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:211:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:214:0x06df  */
    /* JADX WARN: Code duplicated, block: B:217:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:220:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:221:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:225:0x0709  */
    /* JADX WARN: Code duplicated, block: B:228:0x0714  */
    /* JADX WARN: Code duplicated, block: B:233:0x0725  */
    /* JADX WARN: Code duplicated, block: B:238:0x0745  */
    /* JADX WARN: Code duplicated, block: B:240:0x074d  */
    /* JADX WARN: Code duplicated, block: B:244:0x075b  */
    /* JADX WARN: Code duplicated, block: B:250:0x076f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0776  */
    /* JADX WARN: Code duplicated, block: B:256:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:257:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:278:0x04aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0544 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x0531 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x076a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x0768 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[LOOP:12: B:242:0x0755->B:292:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0404  */
    /* JADX WARN: Code duplicated, block: B:99:0x0413  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static JSONObject c(C۰۲۹۰m1 r30, boolean z3, boolean z4, int i3, int i4, boolean z5, Integer num) throws JSONException {
        String str;
        String str2;
        String str3;
        String string;
        Object obj;
        String str4;
        Iterator it;
        Object obj2;
        Object next;
        JSONObject jSONObject;
        String str5;
        Object obj3;
        Object obj4;
        boolean zA;
        String str6;
        String str7;
        int iHashCode;
        String str8;
        String str9;
        JSONObject jSONObject2;
        int i5;
        String str10;
        JSONObject jSONObjectPut;
        String str11;
        String str12;
        String str13;
        String str14;
        JSONObject jSONObjectPut2;
        String str15;
        String str16;
        JSONObject jSONObjectPut3;
        String str17;
        ArrayList arrayList;
        Iterator it2;
        ArrayList arrayList2;
        JSONArray jSONArray;
        boolean zIsEmpty;
        List listS;
        Iterator it3;
        String str18;
        ArrayList arrayList3;
        Iterator it4;
        ArrayList arrayList4;
        boolean z6;
        String str19;
        JSONArray jSONArray2;
        Iterator it5;
        JSONArray jSONArray3;
        boolean zA2 = p۰۴۵m2.j.a(r30.f۳۷۹۳c, "WIREGUARD");
        int iIntValue = r30.f۳۷۹۷e;
        String str20 = r30.f۳۷۹۵d;
        String str21 = r30.f۳۷۹۹f;
        if (zA2) {
            JSONObject jSONObject3 = new JSONObject();
            String str22 = r30.f۳۷۶۵B;
            if (!p۰۷۱u2.g.H(str22)) {
                str21 = str22;
            }
            JSONObject jSONObjectPut4 = jSONObject3.put("secretKey", str21);
            JSONArray jSONArray4 = new JSONArray();
            List listS2 = p۰۷۱u2.g.S(r30.f۳۷۶۶D, new char[]{','}, 0, 6);
            ArrayList arrayList5 = new ArrayList(Z1.p.W(listS2));
            Iterator it6 = listS2.iterator();
            while (it6.hasNext()) {
                arrayList5.add(p۰۷۱u2.g.d0((String) it6.next()).toString());
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj5 : arrayList5) {
                if (((String) obj5).length() > 0) {
                    arrayList6.add(obj5);
                }
            }
            Iterator it7 = arrayList6.iterator();
            while (it7.hasNext()) {
                jSONArray4.put((String) it7.next());
            }
            if (jSONArray4.length() > 0) {
                jSONObjectPut4.put("address", jSONArray4);
            }
            jSONObjectPut4.put("peers", new JSONArray().put(new JSONObject().put("publicKey", r30.C).put("endpoint", str20 + ":" + iIntValue).put("allowedIPs", new JSONArray().put("0.0.0.0/0").put("::/0"))));
            int i6 = r30.f۳۸۳۳w0;
            if (i6 > 0) {
                jSONObjectPut4.put("mtu", H1.n.a(i6));
            }
            List listS3 = p۰۷۱u2.g.S(r30.f۳۷۶۷E, new char[]{','}, 0, 6);
            ArrayList arrayList7 = new ArrayList(Z1.p.W(listS3));
            Iterator it8 = listS3.iterator();
            while (it8.hasNext()) {
                arrayList7.add(p۰۷۱u2.n.w(p۰۷۱u2.g.d0((String) it8.next()).toString()));
            }
            if (arrayList7.size() != 3) {
                jSONArray3 = null;
            } else {
                if (!arrayList7.isEmpty()) {
                    Iterator it9 = arrayList7.iterator();
                    while (true) {
                        if (it9.hasNext()) {
                            Integer num2 = (Integer) it9.next();
                            if (num2 == null || !new p۰۶۰r2.d(0, 255, 1).b(num2.intValue())) {
                                jSONArray3 = null;
                            }
                        }
                    }
                }
                jSONArray3 = new JSONArray();
                Iterator it10 = arrayList7.iterator();
                while (it10.hasNext()) {
                    jSONArray3.put((Integer) it10.next());
                }
            }
            if (jSONArray3 != null) {
                jSONObjectPut4.put("reserved", jSONArray3);
            }
            JSONObject jSONObjectPut5 = A.k.n("tag", "proxy", "protocol", "wireguard").put("settings", jSONObjectPut4);
            p۰۴۵m2.j.e(jSONObjectPut5, "put(...)");
            return jSONObjectPut5;
        }
        String str23 = num != null ? "127.0.0.1" : str20;
        if (num != null) {
            iIntValue = num.intValue();
        }
        JSONObject jSONObjectPut6 = new JSONObject().put("tag", "proxy");
        String str24 = r30.f۳۷۹۳c;
        int iHashCode2 = str24.hashCode();
        String str25 = "VMESS";
        Object obj6 = "none";
        String str26 = "VLESS";
        String str27 = r30.f۳۸۳۷z;
        switch (iHashCode2) {
            case -1811963194:
                str25 = "VMESS";
                str = str26;
                str2 = "security";
                if (str24.equals("TROJAN")) {
                    jSONObjectPut6.put("protocol", "trojan");
                    jSONObjectPut6.put("settings", new JSONObject().put("servers", new JSONArray().put(new JSONObject().put("address", str23).put("port", iIntValue).put("password", str21))));
                    if (Z1.o.S("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP").contains(str24)) {
                        jSONObject = new JSONObject();
                        str5 = r30.f۳۸۰۱g;
                        if (p۰۴۵m2.j.a(str5, "udp")) {
                            obj3 = "tcp";
                        } else {
                            obj3 = str5;
                        }
                        jSONObject.put("network", obj3);
                        obj4 = r30.f۳۸۰۹k;
                        jSONObject.put(str2, obj4);
                        zA = p۰۴۵m2.j.a(obj4, "tls");
                        str6 = r30.f۳۸۱۹p;
                        str7 = r30.f۳۸۰۷j;
                        if (zA) {
                            JSONObject jSONObject4 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str16 = str20;
                            } else {
                                str16 = str7;
                            }
                            jSONObjectPut3 = jSONObject4.put("serverName", str16).put("allowInsecure", false);
                            if (p۰۷۱u2.g.H(str6)) {
                                str17 = "chrome";
                            } else {
                                str17 = str6;
                            }
                            jSONObjectPut3.put("fingerprint", str17);
                            List listS4 = p۰۷۱u2.g.S(r30.f۳۸۲۰q, new char[]{','}, 0, 6);
                            arrayList = new ArrayList(Z1.p.W(listS4));
                            it2 = listS4.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(p۰۷۱u2.g.d0((String) it2.next()).toString());
                            }
                            arrayList2 = new ArrayList();
                            for (Object obj7 : arrayList) {
                                if (((String) obj7).length() > 0) {
                                    arrayList2.add(obj7);
                                }
                            }
                            jSONArray = new JSONArray();
                            zIsEmpty = arrayList2.isEmpty();
                            listS = arrayList2;
                            if (zIsEmpty) {
                                listS = Z1.o.S("h2", "http/1.1");
                            }
                            it3 = listS.iterator();
                            while (it3.hasNext()) {
                                jSONArray.put((String) it3.next());
                            }
                            jSONObjectPut3.put("alpn", jSONArray);
                            str18 = r30.f۳۸۲۲r;
                            if (!p۰۷۱u2.g.H(str18)) {
                                jSONObjectPut3.put("cipherSuites", p۰۷۱u2.g.d0(str18).toString());
                            }
                            List listS5 = p۰۷۱u2.g.S(r30.f۳۸۲۴s, new char[]{','}, 0, 6);
                            arrayList3 = new ArrayList(Z1.p.W(listS5));
                            it4 = listS5.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(p۰۷۱u2.g.d0((String) it4.next()).toString());
                            }
                            arrayList4 = new ArrayList();
                            for (Object obj8 : arrayList3) {
                                if (((String) obj8).length() > 0) {
                                    arrayList4.add(obj8);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                jSONArray2 = new JSONArray();
                                it5 = arrayList4.iterator();
                                while (it5.hasNext()) {
                                    jSONArray2.put((String) it5.next());
                                }
                                jSONObjectPut3.put("curvePreferences", jSONArray2);
                            }
                            if (r30.f۳۸۲۶t) {
                                z6 = true;
                                jSONObjectPut3.put("enableSessionResumption", true);
                            } else {
                                z6 = true;
                            }
                            str19 = r30.f۳۸۳۰v;
                            if (p۰۷۱u2.g.H(str19) ^ z6) {
                                jSONObjectPut3.put("echConfigList", p۰۷۱u2.g.d0(str19).toString());
                            }
                            jSONObject.put("tlsSettings", jSONObjectPut3);
                        }
                        if (p۰۴۵m2.j.a(obj4, "reality")) {
                            JSONObject jSONObject5 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str7 = str20;
                            }
                            JSONObject jSONObjectPut7 = jSONObject5.put("serverName", str7);
                            if (p۰۷۱u2.g.H(str6)) {
                                str14 = "chrome";
                            } else {
                                str14 = str6;
                            }
                            jSONObjectPut2 = jSONObjectPut7.put("fingerprint", str14).put("publicKey", r30.f۳۸۱۱l).put("shortId", r30.f۳۸۱۳m);
                            str15 = r30.f۳۸۱۵n;
                            if (!p۰۷۱u2.g.H(str15)) {
                                jSONObjectPut2.put("spiderX", str15);
                            }
                            jSONObject.put("realitySettings", jSONObjectPut2);
                        }
                        iHashCode = str5.hashCode();
                        str8 = r30.f۳۸۰۵i;
                        str9 = r30.f۳۸۰۳h;
                        switch (iHashCode) {
                            case -1041340268:
                                if (str5.equals("httpupgrade")) {
                                    JSONObject jSONObjectPut8 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str10 = str20;
                                    } else {
                                        str10 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut8.put("host", str10);
                                    str11 = "httpupgradeSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3804:
                                if (str5.equals("ws")) {
                                    JSONObject jSONObjectPut9 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str12 = str20;
                                    } else {
                                        str12 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut9.put("host", str12);
                                    str11 = "wsSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 106008:
                                if (str5.equals("kcp")) {
                                    jSONObjectPut = new JSONObject().put("mtu", 1350).put("tti", 50).put("uplinkCapacity", 12).put("downlinkCapacity", 100).put("congestion", false).put("header", new JSONObject().put("type", obj6));
                                    if ((!p۰۷۱u2.g.H(str9)) && !str9.equals("/")) {
                                        jSONObjectPut.put("seed", str9);
                                    }
                                    str11 = "kcpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3181598:
                                if (str5.equals("grpc")) {
                                    jSONObjectPut = new JSONObject().put("serviceName", p۰۷۱u2.g.e0(str9, '/'));
                                    str11 = "grpcSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 114035968:
                                if (str5.equals("xhttp")) {
                                    JSONObject jSONObjectPut10 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str13 = str20;
                                    } else {
                                        str13 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut10.put("host", str13);
                                    str11 = "xhttpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                        }
                        jSONObject2 = new JSONObject();
                        if (z4) {
                            jSONObject2.put("dialerProxy", "fragment");
                        }
                        i5 = r30.f۳۸۲۸u;
                        if (i5 > 0 && !str5.equals("kcp")) {
                            jSONObject2.put("tcpUserTimeout", i5);
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.put("sockopt", jSONObject2);
                        }
                        jSONObjectPut6.put("streamSettings", jSONObject);
                    }
                    String str28 = r30.f۳۸۳۲w;
                    p۰۴۵m2.j.f(str28, "word");
                    string = p۰۷۱u2.g.d0(str28).toString();
                    if (string.length() == 0 && !string.equalsIgnoreCase("AsIs")) {
                        it = f۳۵۷۷a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (p۰۷۱u2.n.p((String) next, string)) {
                                    obj2 = next;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        obj = (String) obj2;
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                        jSONObjectPut6.put("targetStrategy", obj);
                    }
                    if (z3 && Z1.o.S(str, str25).contains(str24)) {
                        JSONObject jSONObjectPut11 = new JSONObject().put("enabled", true).put("concurrency", i3).put("xudpConcurrency", i4);
                        if (z5) {
                            str4 = "reject";
                        } else {
                            str4 = "allow";
                        }
                        jSONObjectPut6.put("mux", jSONObjectPut11.put("xudpProxyUDP443", str4));
                    }
                    p۰۴۵m2.j.c(jSONObjectPut6);
                    return jSONObjectPut6;
                }
                throw new IllegalArgumentException(A.k.g("Protocol ", str24, " is not supported by the Xray engine"));
            case 2228360:
                if (str24.equals("HTTP")) {
                    jSONObjectPut6.put("protocol", "http");
                    JSONObject jSONObjectPut12 = new JSONObject().put("address", str23).put("port", iIntValue);
                    if (!p۰۷۱u2.g.H(str27)) {
                        jSONObjectPut12.put("users", new JSONArray().put(new JSONObject().put("user", str27).put("pass", str21)));
                    }
                    jSONObjectPut6.put("settings", new JSONObject().put("servers", new JSONArray().put(jSONObjectPut12)));
                    str = str26;
                    str2 = "security";
                    if (Z1.o.S("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP").contains(str24)) {
                        jSONObject = new JSONObject();
                        str5 = r30.f۳۸۰۱g;
                        if (p۰۴۵m2.j.a(str5, "udp")) {
                            obj3 = "tcp";
                        } else {
                            obj3 = str5;
                        }
                        jSONObject.put("network", obj3);
                        obj4 = r30.f۳۸۰۹k;
                        jSONObject.put(str2, obj4);
                        zA = p۰۴۵m2.j.a(obj4, "tls");
                        str6 = r30.f۳۸۱۹p;
                        str7 = r30.f۳۸۰۷j;
                        if (zA) {
                            JSONObject jSONObject6 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str16 = str20;
                            } else {
                                str16 = str7;
                            }
                            jSONObjectPut3 = jSONObject6.put("serverName", str16).put("allowInsecure", false);
                            if (p۰۷۱u2.g.H(str6)) {
                                str17 = "chrome";
                            } else {
                                str17 = str6;
                            }
                            jSONObjectPut3.put("fingerprint", str17);
                            List listS6 = p۰۷۱u2.g.S(r30.f۳۸۲۰q, new char[]{','}, 0, 6);
                            arrayList = new ArrayList(Z1.p.W(listS6));
                            it2 = listS6.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(p۰۷۱u2.g.d0((String) it2.next()).toString());
                            }
                            arrayList2 = new ArrayList();
                            while (r8.hasNext()) {
                                if (((String) obj7).length() > 0) {
                                    arrayList2.add(obj7);
                                }
                            }
                            jSONArray = new JSONArray();
                            zIsEmpty = arrayList2.isEmpty();
                            listS = arrayList2;
                            if (zIsEmpty) {
                                listS = Z1.o.S("h2", "http/1.1");
                            }
                            it3 = listS.iterator();
                            while (it3.hasNext()) {
                                jSONArray.put((String) it3.next());
                            }
                            jSONObjectPut3.put("alpn", jSONArray);
                            str18 = r30.f۳۸۲۲r;
                            if (!p۰۷۱u2.g.H(str18)) {
                                jSONObjectPut3.put("cipherSuites", p۰۷۱u2.g.d0(str18).toString());
                            }
                            List listS7 = p۰۷۱u2.g.S(r30.f۳۸۲۴s, new char[]{','}, 0, 6);
                            arrayList3 = new ArrayList(Z1.p.W(listS7));
                            it4 = listS7.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(p۰۷۱u2.g.d0((String) it4.next()).toString());
                            }
                            arrayList4 = new ArrayList();
                            while (r13.hasNext()) {
                                if (((String) obj8).length() > 0) {
                                    arrayList4.add(obj8);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                jSONArray2 = new JSONArray();
                                it5 = arrayList4.iterator();
                                while (it5.hasNext()) {
                                    jSONArray2.put((String) it5.next());
                                }
                                jSONObjectPut3.put("curvePreferences", jSONArray2);
                            }
                            if (r30.f۳۸۲۶t) {
                                z6 = true;
                                jSONObjectPut3.put("enableSessionResumption", true);
                            } else {
                                z6 = true;
                            }
                            str19 = r30.f۳۸۳۰v;
                            if (p۰۷۱u2.g.H(str19) ^ z6) {
                                jSONObjectPut3.put("echConfigList", p۰۷۱u2.g.d0(str19).toString());
                            }
                            jSONObject.put("tlsSettings", jSONObjectPut3);
                        }
                        if (p۰۴۵m2.j.a(obj4, "reality")) {
                            JSONObject jSONObject7 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str7 = str20;
                            }
                            JSONObject jSONObjectPut13 = jSONObject7.put("serverName", str7);
                            if (p۰۷۱u2.g.H(str6)) {
                                str14 = "chrome";
                            } else {
                                str14 = str6;
                            }
                            jSONObjectPut2 = jSONObjectPut13.put("fingerprint", str14).put("publicKey", r30.f۳۸۱۱l).put("shortId", r30.f۳۸۱۳m);
                            str15 = r30.f۳۸۱۵n;
                            if (!p۰۷۱u2.g.H(str15)) {
                                jSONObjectPut2.put("spiderX", str15);
                            }
                            jSONObject.put("realitySettings", jSONObjectPut2);
                        }
                        iHashCode = str5.hashCode();
                        str8 = r30.f۳۸۰۵i;
                        str9 = r30.f۳۸۰۳h;
                        switch (iHashCode) {
                            case -1041340268:
                                if (str5.equals("httpupgrade")) {
                                    JSONObject jSONObjectPut14 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str10 = str20;
                                    } else {
                                        str10 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut14.put("host", str10);
                                    str11 = "httpupgradeSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3804:
                                if (str5.equals("ws")) {
                                    JSONObject jSONObjectPut15 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str12 = str20;
                                    } else {
                                        str12 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut15.put("host", str12);
                                    str11 = "wsSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 106008:
                                if (str5.equals("kcp")) {
                                    jSONObjectPut = new JSONObject().put("mtu", 1350).put("tti", 50).put("uplinkCapacity", 12).put("downlinkCapacity", 100).put("congestion", false).put("header", new JSONObject().put("type", obj6));
                                    if (!p۰۷۱u2.g.H(str9)) {
                                        jSONObjectPut.put("seed", str9);
                                    }
                                    str11 = "kcpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3181598:
                                if (str5.equals("grpc")) {
                                    jSONObjectPut = new JSONObject().put("serviceName", p۰۷۱u2.g.e0(str9, '/'));
                                    str11 = "grpcSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 114035968:
                                if (str5.equals("xhttp")) {
                                    JSONObject jSONObjectPut16 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str13 = str20;
                                    } else {
                                        str13 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut16.put("host", str13);
                                    str11 = "xhttpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                        }
                        jSONObject2 = new JSONObject();
                        if (z4) {
                            jSONObject2.put("dialerProxy", "fragment");
                        }
                        i5 = r30.f۳۸۲۸u;
                        if (i5 > 0) {
                            jSONObject2.put("tcpUserTimeout", i5);
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.put("sockopt", jSONObject2);
                        }
                        jSONObjectPut6.put("streamSettings", jSONObject);
                    }
                    String str29 = r30.f۳۸۳۲w;
                    p۰۴۵m2.j.f(str29, "word");
                    string = p۰۷۱u2.g.d0(str29).toString();
                    if (string.length() == 0) {
                        obj = null;
                    } else {
                        it = f۳۵۷۷a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (p۰۷۱u2.n.p((String) next, string)) {
                                    obj2 = next;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        obj = (String) obj2;
                    }
                    if (obj != null) {
                        jSONObjectPut6.put("targetStrategy", obj);
                    }
                    if (z3) {
                        JSONObject jSONObjectPut17 = new JSONObject().put("enabled", true).put("concurrency", i3).put("xudpConcurrency", i4);
                        if (z5) {
                            str4 = "reject";
                        } else {
                            str4 = "allow";
                        }
                        jSONObjectPut6.put("mux", jSONObjectPut17.put("xudpProxyUDP443", str4));
                    }
                    p۰۴۵m2.j.c(jSONObjectPut6);
                    return jSONObjectPut6;
                }
                throw new IllegalArgumentException(A.k.g("Protocol ", str24, " is not supported by the Xray engine"));
            case 79072527:
                if (str24.equals("SOCKS")) {
                    jSONObjectPut6.put("protocol", "socks");
                    JSONObject jSONObjectPut18 = new JSONObject().put("address", str23).put("port", iIntValue);
                    if (!p۰۷۱u2.g.H(str27)) {
                        jSONObjectPut18.put("users", new JSONArray().put(new JSONObject().put("user", str27).put("pass", str21)));
                    }
                    jSONObjectPut6.put("settings", new JSONObject().put("servers", new JSONArray().put(jSONObjectPut18)));
                    obj6 = obj6;
                    str = str26;
                    str2 = "security";
                    if (Z1.o.S("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP").contains(str24)) {
                        jSONObject = new JSONObject();
                        str5 = r30.f۳۸۰۱g;
                        if (p۰۴۵m2.j.a(str5, "udp")) {
                            obj3 = "tcp";
                        } else {
                            obj3 = str5;
                        }
                        jSONObject.put("network", obj3);
                        obj4 = r30.f۳۸۰۹k;
                        jSONObject.put(str2, obj4);
                        zA = p۰۴۵m2.j.a(obj4, "tls");
                        str6 = r30.f۳۸۱۹p;
                        str7 = r30.f۳۸۰۷j;
                        if (zA) {
                            JSONObject jSONObject8 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str16 = str20;
                            } else {
                                str16 = str7;
                            }
                            jSONObjectPut3 = jSONObject8.put("serverName", str16).put("allowInsecure", false);
                            if (p۰۷۱u2.g.H(str6)) {
                                str17 = "chrome";
                            } else {
                                str17 = str6;
                            }
                            jSONObjectPut3.put("fingerprint", str17);
                            List listS8 = p۰۷۱u2.g.S(r30.f۳۸۲۰q, new char[]{','}, 0, 6);
                            arrayList = new ArrayList(Z1.p.W(listS8));
                            it2 = listS8.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(p۰۷۱u2.g.d0((String) it2.next()).toString());
                            }
                            arrayList2 = new ArrayList();
                            while (r8.hasNext()) {
                                if (((String) obj7).length() > 0) {
                                    arrayList2.add(obj7);
                                }
                            }
                            jSONArray = new JSONArray();
                            zIsEmpty = arrayList2.isEmpty();
                            listS = arrayList2;
                            if (zIsEmpty) {
                                listS = Z1.o.S("h2", "http/1.1");
                            }
                            it3 = listS.iterator();
                            while (it3.hasNext()) {
                                jSONArray.put((String) it3.next());
                            }
                            jSONObjectPut3.put("alpn", jSONArray);
                            str18 = r30.f۳۸۲۲r;
                            if (!p۰۷۱u2.g.H(str18)) {
                                jSONObjectPut3.put("cipherSuites", p۰۷۱u2.g.d0(str18).toString());
                            }
                            List listS9 = p۰۷۱u2.g.S(r30.f۳۸۲۴s, new char[]{','}, 0, 6);
                            arrayList3 = new ArrayList(Z1.p.W(listS9));
                            it4 = listS9.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(p۰۷۱u2.g.d0((String) it4.next()).toString());
                            }
                            arrayList4 = new ArrayList();
                            while (r13.hasNext()) {
                                if (((String) obj8).length() > 0) {
                                    arrayList4.add(obj8);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                jSONArray2 = new JSONArray();
                                it5 = arrayList4.iterator();
                                while (it5.hasNext()) {
                                    jSONArray2.put((String) it5.next());
                                }
                                jSONObjectPut3.put("curvePreferences", jSONArray2);
                            }
                            if (r30.f۳۸۲۶t) {
                                z6 = true;
                                jSONObjectPut3.put("enableSessionResumption", true);
                            } else {
                                z6 = true;
                            }
                            str19 = r30.f۳۸۳۰v;
                            if (p۰۷۱u2.g.H(str19) ^ z6) {
                                jSONObjectPut3.put("echConfigList", p۰۷۱u2.g.d0(str19).toString());
                            }
                            jSONObject.put("tlsSettings", jSONObjectPut3);
                        }
                        if (p۰۴۵m2.j.a(obj4, "reality")) {
                            JSONObject jSONObject9 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str7 = str20;
                            }
                            JSONObject jSONObjectPut19 = jSONObject9.put("serverName", str7);
                            if (p۰۷۱u2.g.H(str6)) {
                                str14 = "chrome";
                            } else {
                                str14 = str6;
                            }
                            jSONObjectPut2 = jSONObjectPut19.put("fingerprint", str14).put("publicKey", r30.f۳۸۱۱l).put("shortId", r30.f۳۸۱۳m);
                            str15 = r30.f۳۸۱۵n;
                            if (!p۰۷۱u2.g.H(str15)) {
                                jSONObjectPut2.put("spiderX", str15);
                            }
                            jSONObject.put("realitySettings", jSONObjectPut2);
                        }
                        iHashCode = str5.hashCode();
                        str8 = r30.f۳۸۰۵i;
                        str9 = r30.f۳۸۰۳h;
                        switch (iHashCode) {
                            case -1041340268:
                                if (str5.equals("httpupgrade")) {
                                    JSONObject jSONObjectPut110 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str10 = str20;
                                    } else {
                                        str10 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut110.put("host", str10);
                                    str11 = "httpupgradeSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3804:
                                if (str5.equals("ws")) {
                                    JSONObject jSONObjectPut111 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str12 = str20;
                                    } else {
                                        str12 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut111.put("host", str12);
                                    str11 = "wsSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 106008:
                                if (str5.equals("kcp")) {
                                    jSONObjectPut = new JSONObject().put("mtu", 1350).put("tti", 50).put("uplinkCapacity", 12).put("downlinkCapacity", 100).put("congestion", false).put("header", new JSONObject().put("type", obj6));
                                    if (!p۰۷۱u2.g.H(str9)) {
                                        jSONObjectPut.put("seed", str9);
                                    }
                                    str11 = "kcpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3181598:
                                if (str5.equals("grpc")) {
                                    jSONObjectPut = new JSONObject().put("serviceName", p۰۷۱u2.g.e0(str9, '/'));
                                    str11 = "grpcSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 114035968:
                                if (str5.equals("xhttp")) {
                                    JSONObject jSONObjectPut112 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str13 = str20;
                                    } else {
                                        str13 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut112.put("host", str13);
                                    str11 = "xhttpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                        }
                        jSONObject2 = new JSONObject();
                        if (z4) {
                            jSONObject2.put("dialerProxy", "fragment");
                        }
                        i5 = r30.f۳۸۲۸u;
                        if (i5 > 0) {
                            jSONObject2.put("tcpUserTimeout", i5);
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.put("sockopt", jSONObject2);
                        }
                        jSONObjectPut6.put("streamSettings", jSONObject);
                    }
                    String str210 = r30.f۳۸۳۲w;
                    p۰۴۵m2.j.f(str210, "word");
                    string = p۰۷۱u2.g.d0(str210).toString();
                    if (string.length() == 0) {
                        obj = null;
                    } else {
                        it = f۳۵۷۷a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (p۰۷۱u2.n.p((String) next, string)) {
                                    obj2 = next;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        obj = (String) obj2;
                    }
                    if (obj != null) {
                        jSONObjectPut6.put("targetStrategy", obj);
                    }
                    if (z3) {
                        JSONObject jSONObjectPut113 = new JSONObject().put("enabled", true).put("concurrency", i3).put("xudpConcurrency", i4);
                        if (z5) {
                            str4 = "reject";
                        } else {
                            str4 = "allow";
                        }
                        jSONObjectPut6.put("mux", jSONObjectPut113.put("xudpProxyUDP443", str4));
                    }
                    p۰۴۵m2.j.c(jSONObjectPut6);
                    return jSONObjectPut6;
                }
                throw new IllegalArgumentException(A.k.g("Protocol ", str24, " is not supported by the Xray engine"));
            case 81755887:
                str3 = "security";
                if (str24.equals(str26)) {
                    str26 = str26;
                    jSONObjectPut6.put("protocol", "vless");
                    JSONObject jSONObjectPut20 = new JSONObject().put("id", str21).put("encryption", obj6);
                    String str30 = r30.f۳۸۱۷o;
                    if (!p۰۷۱u2.g.H(str30)) {
                        jSONObjectPut20.put("flow", str30);
                    }
                    jSONObjectPut6.put("settings", new JSONObject().put("vnext", new JSONArray().put(new JSONObject().put("address", str23).put("port", iIntValue).put("users", new JSONArray().put(jSONObjectPut20)))));
                    obj6 = obj6;
                    str2 = str3;
                    str25 = "VMESS";
                    str = str26;
                    if (Z1.o.S("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP").contains(str24)) {
                        jSONObject = new JSONObject();
                        str5 = r30.f۳۸۰۱g;
                        if (p۰۴۵m2.j.a(str5, "udp")) {
                            obj3 = "tcp";
                        } else {
                            obj3 = str5;
                        }
                        jSONObject.put("network", obj3);
                        obj4 = r30.f۳۸۰۹k;
                        jSONObject.put(str2, obj4);
                        zA = p۰۴۵m2.j.a(obj4, "tls");
                        str6 = r30.f۳۸۱۹p;
                        str7 = r30.f۳۸۰۷j;
                        if (zA) {
                            JSONObject jSONObject10 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str16 = str20;
                            } else {
                                str16 = str7;
                            }
                            jSONObjectPut3 = jSONObject10.put("serverName", str16).put("allowInsecure", false);
                            if (p۰۷۱u2.g.H(str6)) {
                                str17 = "chrome";
                            } else {
                                str17 = str6;
                            }
                            jSONObjectPut3.put("fingerprint", str17);
                            List listS10 = p۰۷۱u2.g.S(r30.f۳۸۲۰q, new char[]{','}, 0, 6);
                            arrayList = new ArrayList(Z1.p.W(listS10));
                            it2 = listS10.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(p۰۷۱u2.g.d0((String) it2.next()).toString());
                            }
                            arrayList2 = new ArrayList();
                            while (r8.hasNext()) {
                                if (((String) obj7).length() > 0) {
                                    arrayList2.add(obj7);
                                }
                            }
                            jSONArray = new JSONArray();
                            zIsEmpty = arrayList2.isEmpty();
                            listS = arrayList2;
                            if (zIsEmpty) {
                                listS = Z1.o.S("h2", "http/1.1");
                            }
                            it3 = listS.iterator();
                            while (it3.hasNext()) {
                                jSONArray.put((String) it3.next());
                            }
                            jSONObjectPut3.put("alpn", jSONArray);
                            str18 = r30.f۳۸۲۲r;
                            if (!p۰۷۱u2.g.H(str18)) {
                                jSONObjectPut3.put("cipherSuites", p۰۷۱u2.g.d0(str18).toString());
                            }
                            List listS11 = p۰۷۱u2.g.S(r30.f۳۸۲۴s, new char[]{','}, 0, 6);
                            arrayList3 = new ArrayList(Z1.p.W(listS11));
                            it4 = listS11.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(p۰۷۱u2.g.d0((String) it4.next()).toString());
                            }
                            arrayList4 = new ArrayList();
                            while (r13.hasNext()) {
                                if (((String) obj8).length() > 0) {
                                    arrayList4.add(obj8);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                jSONArray2 = new JSONArray();
                                it5 = arrayList4.iterator();
                                while (it5.hasNext()) {
                                    jSONArray2.put((String) it5.next());
                                }
                                jSONObjectPut3.put("curvePreferences", jSONArray2);
                            }
                            if (r30.f۳۸۲۶t) {
                                z6 = true;
                                jSONObjectPut3.put("enableSessionResumption", true);
                            } else {
                                z6 = true;
                            }
                            str19 = r30.f۳۸۳۰v;
                            if (p۰۷۱u2.g.H(str19) ^ z6) {
                                jSONObjectPut3.put("echConfigList", p۰۷۱u2.g.d0(str19).toString());
                            }
                            jSONObject.put("tlsSettings", jSONObjectPut3);
                        }
                        if (p۰۴۵m2.j.a(obj4, "reality")) {
                            JSONObject jSONObject11 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str7 = str20;
                            }
                            JSONObject jSONObjectPut114 = jSONObject11.put("serverName", str7);
                            if (p۰۷۱u2.g.H(str6)) {
                                str14 = "chrome";
                            } else {
                                str14 = str6;
                            }
                            jSONObjectPut2 = jSONObjectPut114.put("fingerprint", str14).put("publicKey", r30.f۳۸۱۱l).put("shortId", r30.f۳۸۱۳m);
                            str15 = r30.f۳۸۱۵n;
                            if (!p۰۷۱u2.g.H(str15)) {
                                jSONObjectPut2.put("spiderX", str15);
                            }
                            jSONObject.put("realitySettings", jSONObjectPut2);
                        }
                        iHashCode = str5.hashCode();
                        str8 = r30.f۳۸۰۵i;
                        str9 = r30.f۳۸۰۳h;
                        switch (iHashCode) {
                            case -1041340268:
                                if (str5.equals("httpupgrade")) {
                                    JSONObject jSONObjectPut115 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str10 = str20;
                                    } else {
                                        str10 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut115.put("host", str10);
                                    str11 = "httpupgradeSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3804:
                                if (str5.equals("ws")) {
                                    JSONObject jSONObjectPut116 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str12 = str20;
                                    } else {
                                        str12 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut116.put("host", str12);
                                    str11 = "wsSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 106008:
                                if (str5.equals("kcp")) {
                                    jSONObjectPut = new JSONObject().put("mtu", 1350).put("tti", 50).put("uplinkCapacity", 12).put("downlinkCapacity", 100).put("congestion", false).put("header", new JSONObject().put("type", obj6));
                                    if (!p۰۷۱u2.g.H(str9)) {
                                        jSONObjectPut.put("seed", str9);
                                    }
                                    str11 = "kcpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3181598:
                                if (str5.equals("grpc")) {
                                    jSONObjectPut = new JSONObject().put("serviceName", p۰۷۱u2.g.e0(str9, '/'));
                                    str11 = "grpcSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 114035968:
                                if (str5.equals("xhttp")) {
                                    JSONObject jSONObjectPut117 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str13 = str20;
                                    } else {
                                        str13 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut117.put("host", str13);
                                    str11 = "xhttpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                        }
                        jSONObject2 = new JSONObject();
                        if (z4) {
                            jSONObject2.put("dialerProxy", "fragment");
                        }
                        i5 = r30.f۳۸۲۸u;
                        if (i5 > 0) {
                            jSONObject2.put("tcpUserTimeout", i5);
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.put("sockopt", jSONObject2);
                        }
                        jSONObjectPut6.put("streamSettings", jSONObject);
                    }
                    String str211 = r30.f۳۸۳۲w;
                    p۰۴۵m2.j.f(str211, "word");
                    string = p۰۷۱u2.g.d0(str211).toString();
                    if (string.length() == 0) {
                        obj = null;
                    } else {
                        it = f۳۵۷۷a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (p۰۷۱u2.n.p((String) next, string)) {
                                    obj2 = next;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        obj = (String) obj2;
                    }
                    if (obj != null) {
                        jSONObjectPut6.put("targetStrategy", obj);
                    }
                    if (z3) {
                        JSONObject jSONObjectPut118 = new JSONObject().put("enabled", true).put("concurrency", i3).put("xudpConcurrency", i4);
                        if (z5) {
                            str4 = "reject";
                        } else {
                            str4 = "allow";
                        }
                        jSONObjectPut6.put("mux", jSONObjectPut118.put("xudpProxyUDP443", str4));
                    }
                    p۰۴۵m2.j.c(jSONObjectPut6);
                    return jSONObjectPut6;
                }
                throw new IllegalArgumentException(A.k.g("Protocol ", str24, " is not supported by the Xray engine"));
            case 81785678:
                if (str24.equals("VMESS")) {
                    jSONObjectPut6.put("protocol", "vmess");
                    str3 = "security";
                    jSONObjectPut6.put("settings", new JSONObject().put("vnext", new JSONArray().put(new JSONObject().put("address", str23).put("port", iIntValue).put("users", new JSONArray().put(new JSONObject().put("id", str21).put("alterId", 0).put(str3, "auto"))))));
                    str2 = str3;
                    str25 = "VMESS";
                    str = str26;
                    if (Z1.o.S("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP").contains(str24)) {
                        jSONObject = new JSONObject();
                        str5 = r30.f۳۸۰۱g;
                        if (p۰۴۵m2.j.a(str5, "udp")) {
                            obj3 = "tcp";
                        } else {
                            obj3 = str5;
                        }
                        jSONObject.put("network", obj3);
                        obj4 = r30.f۳۸۰۹k;
                        jSONObject.put(str2, obj4);
                        zA = p۰۴۵m2.j.a(obj4, "tls");
                        str6 = r30.f۳۸۱۹p;
                        str7 = r30.f۳۸۰۷j;
                        if (zA) {
                            JSONObject jSONObject12 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str16 = str20;
                            } else {
                                str16 = str7;
                            }
                            jSONObjectPut3 = jSONObject12.put("serverName", str16).put("allowInsecure", false);
                            if (p۰۷۱u2.g.H(str6)) {
                                str17 = "chrome";
                            } else {
                                str17 = str6;
                            }
                            jSONObjectPut3.put("fingerprint", str17);
                            List listS12 = p۰۷۱u2.g.S(r30.f۳۸۲۰q, new char[]{','}, 0, 6);
                            arrayList = new ArrayList(Z1.p.W(listS12));
                            it2 = listS12.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(p۰۷۱u2.g.d0((String) it2.next()).toString());
                            }
                            arrayList2 = new ArrayList();
                            while (r8.hasNext()) {
                                if (((String) obj7).length() > 0) {
                                    arrayList2.add(obj7);
                                }
                            }
                            jSONArray = new JSONArray();
                            zIsEmpty = arrayList2.isEmpty();
                            listS = arrayList2;
                            if (zIsEmpty) {
                                listS = Z1.o.S("h2", "http/1.1");
                            }
                            it3 = listS.iterator();
                            while (it3.hasNext()) {
                                jSONArray.put((String) it3.next());
                            }
                            jSONObjectPut3.put("alpn", jSONArray);
                            str18 = r30.f۳۸۲۲r;
                            if (!p۰۷۱u2.g.H(str18)) {
                                jSONObjectPut3.put("cipherSuites", p۰۷۱u2.g.d0(str18).toString());
                            }
                            List listS13 = p۰۷۱u2.g.S(r30.f۳۸۲۴s, new char[]{','}, 0, 6);
                            arrayList3 = new ArrayList(Z1.p.W(listS13));
                            it4 = listS13.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(p۰۷۱u2.g.d0((String) it4.next()).toString());
                            }
                            arrayList4 = new ArrayList();
                            while (r13.hasNext()) {
                                if (((String) obj8).length() > 0) {
                                    arrayList4.add(obj8);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                jSONArray2 = new JSONArray();
                                it5 = arrayList4.iterator();
                                while (it5.hasNext()) {
                                    jSONArray2.put((String) it5.next());
                                }
                                jSONObjectPut3.put("curvePreferences", jSONArray2);
                            }
                            if (r30.f۳۸۲۶t) {
                                z6 = true;
                                jSONObjectPut3.put("enableSessionResumption", true);
                            } else {
                                z6 = true;
                            }
                            str19 = r30.f۳۸۳۰v;
                            if (p۰۷۱u2.g.H(str19) ^ z6) {
                                jSONObjectPut3.put("echConfigList", p۰۷۱u2.g.d0(str19).toString());
                            }
                            jSONObject.put("tlsSettings", jSONObjectPut3);
                        }
                        if (p۰۴۵m2.j.a(obj4, "reality")) {
                            JSONObject jSONObject13 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str7 = str20;
                            }
                            JSONObject jSONObjectPut119 = jSONObject13.put("serverName", str7);
                            if (p۰۷۱u2.g.H(str6)) {
                                str14 = "chrome";
                            } else {
                                str14 = str6;
                            }
                            jSONObjectPut2 = jSONObjectPut119.put("fingerprint", str14).put("publicKey", r30.f۳۸۱۱l).put("shortId", r30.f۳۸۱۳m);
                            str15 = r30.f۳۸۱۵n;
                            if (!p۰۷۱u2.g.H(str15)) {
                                jSONObjectPut2.put("spiderX", str15);
                            }
                            jSONObject.put("realitySettings", jSONObjectPut2);
                        }
                        iHashCode = str5.hashCode();
                        str8 = r30.f۳۸۰۵i;
                        str9 = r30.f۳۸۰۳h;
                        switch (iHashCode) {
                            case -1041340268:
                                if (str5.equals("httpupgrade")) {
                                    JSONObject jSONObjectPut1110 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str10 = str20;
                                    } else {
                                        str10 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut1110.put("host", str10);
                                    str11 = "httpupgradeSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3804:
                                if (str5.equals("ws")) {
                                    JSONObject jSONObjectPut1111 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str12 = str20;
                                    } else {
                                        str12 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut1111.put("host", str12);
                                    str11 = "wsSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 106008:
                                if (str5.equals("kcp")) {
                                    jSONObjectPut = new JSONObject().put("mtu", 1350).put("tti", 50).put("uplinkCapacity", 12).put("downlinkCapacity", 100).put("congestion", false).put("header", new JSONObject().put("type", obj6));
                                    if (!p۰۷۱u2.g.H(str9)) {
                                        jSONObjectPut.put("seed", str9);
                                    }
                                    str11 = "kcpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3181598:
                                if (str5.equals("grpc")) {
                                    jSONObjectPut = new JSONObject().put("serviceName", p۰۷۱u2.g.e0(str9, '/'));
                                    str11 = "grpcSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 114035968:
                                if (str5.equals("xhttp")) {
                                    JSONObject jSONObjectPut1112 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str13 = str20;
                                    } else {
                                        str13 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut1112.put("host", str13);
                                    str11 = "xhttpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                        }
                        jSONObject2 = new JSONObject();
                        if (z4) {
                            jSONObject2.put("dialerProxy", "fragment");
                        }
                        i5 = r30.f۳۸۲۸u;
                        if (i5 > 0) {
                            jSONObject2.put("tcpUserTimeout", i5);
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.put("sockopt", jSONObject2);
                        }
                        jSONObjectPut6.put("streamSettings", jSONObject);
                    }
                    String str212 = r30.f۳۸۳۲w;
                    p۰۴۵m2.j.f(str212, "word");
                    string = p۰۷۱u2.g.d0(str212).toString();
                    if (string.length() == 0) {
                        obj = null;
                    } else {
                        it = f۳۵۷۷a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (p۰۷۱u2.n.p((String) next, string)) {
                                    obj2 = next;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        obj = (String) obj2;
                    }
                    if (obj != null) {
                        jSONObjectPut6.put("targetStrategy", obj);
                    }
                    if (z3) {
                        JSONObject jSONObjectPut1113 = new JSONObject().put("enabled", true).put("concurrency", i3).put("xudpConcurrency", i4);
                        if (z5) {
                            str4 = "reject";
                        } else {
                            str4 = "allow";
                        }
                        jSONObjectPut6.put("mux", jSONObjectPut1113.put("xudpProxyUDP443", str4));
                    }
                    p۰۴۵m2.j.c(jSONObjectPut6);
                    return jSONObjectPut6;
                }
                throw new IllegalArgumentException(A.k.g("Protocol ", str24, " is not supported by the Xray engine"));
            case 607540207:
                if (str24.equals("SHADOWSOCKS")) {
                    jSONObjectPut6.put("protocol", "shadowsocks");
                    JSONObject jSONObjectPut21 = new JSONObject().put("address", str23).put("port", iIntValue);
                    String str31 = r30.f۳۸۳۴x;
                    if (p۰۷۱u2.g.H(str31)) {
                        str31 = "chacha20-ietf-poly1305";
                    }
                    jSONObjectPut6.put("settings", new JSONObject().put("servers", new JSONArray().put(jSONObjectPut21.put("method", str31).put("password", str21))));
                    str = str26;
                    str2 = "security";
                    if (Z1.o.S("VLESS", "VMESS", "TROJAN", "SHADOWSOCKS", "SOCKS", "HTTP").contains(str24)) {
                        jSONObject = new JSONObject();
                        str5 = r30.f۳۸۰۱g;
                        if (p۰۴۵m2.j.a(str5, "udp")) {
                            obj3 = "tcp";
                        } else {
                            obj3 = str5;
                        }
                        jSONObject.put("network", obj3);
                        obj4 = r30.f۳۸۰۹k;
                        jSONObject.put(str2, obj4);
                        zA = p۰۴۵m2.j.a(obj4, "tls");
                        str6 = r30.f۳۸۱۹p;
                        str7 = r30.f۳۸۰۷j;
                        if (zA) {
                            JSONObject jSONObject14 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str16 = str20;
                            } else {
                                str16 = str7;
                            }
                            jSONObjectPut3 = jSONObject14.put("serverName", str16).put("allowInsecure", false);
                            if (p۰۷۱u2.g.H(str6)) {
                                str17 = "chrome";
                            } else {
                                str17 = str6;
                            }
                            jSONObjectPut3.put("fingerprint", str17);
                            List listS14 = p۰۷۱u2.g.S(r30.f۳۸۲۰q, new char[]{','}, 0, 6);
                            arrayList = new ArrayList(Z1.p.W(listS14));
                            it2 = listS14.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(p۰۷۱u2.g.d0((String) it2.next()).toString());
                            }
                            arrayList2 = new ArrayList();
                            while (r8.hasNext()) {
                                if (((String) obj7).length() > 0) {
                                    arrayList2.add(obj7);
                                }
                            }
                            jSONArray = new JSONArray();
                            zIsEmpty = arrayList2.isEmpty();
                            listS = arrayList2;
                            if (zIsEmpty) {
                                listS = Z1.o.S("h2", "http/1.1");
                            }
                            it3 = listS.iterator();
                            while (it3.hasNext()) {
                                jSONArray.put((String) it3.next());
                            }
                            jSONObjectPut3.put("alpn", jSONArray);
                            str18 = r30.f۳۸۲۲r;
                            if (!p۰۷۱u2.g.H(str18)) {
                                jSONObjectPut3.put("cipherSuites", p۰۷۱u2.g.d0(str18).toString());
                            }
                            List listS15 = p۰۷۱u2.g.S(r30.f۳۸۲۴s, new char[]{','}, 0, 6);
                            arrayList3 = new ArrayList(Z1.p.W(listS15));
                            it4 = listS15.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(p۰۷۱u2.g.d0((String) it4.next()).toString());
                            }
                            arrayList4 = new ArrayList();
                            while (r13.hasNext()) {
                                if (((String) obj8).length() > 0) {
                                    arrayList4.add(obj8);
                                }
                            }
                            if (!arrayList4.isEmpty()) {
                                jSONArray2 = new JSONArray();
                                it5 = arrayList4.iterator();
                                while (it5.hasNext()) {
                                    jSONArray2.put((String) it5.next());
                                }
                                jSONObjectPut3.put("curvePreferences", jSONArray2);
                            }
                            if (r30.f۳۸۲۶t) {
                                z6 = true;
                                jSONObjectPut3.put("enableSessionResumption", true);
                            } else {
                                z6 = true;
                            }
                            str19 = r30.f۳۸۳۰v;
                            if (p۰۷۱u2.g.H(str19) ^ z6) {
                                jSONObjectPut3.put("echConfigList", p۰۷۱u2.g.d0(str19).toString());
                            }
                            jSONObject.put("tlsSettings", jSONObjectPut3);
                        }
                        if (p۰۴۵m2.j.a(obj4, "reality")) {
                            JSONObject jSONObject15 = new JSONObject();
                            if (p۰۷۱u2.g.H(str7)) {
                                str7 = str20;
                            }
                            JSONObject jSONObjectPut1114 = jSONObject15.put("serverName", str7);
                            if (p۰۷۱u2.g.H(str6)) {
                                str14 = "chrome";
                            } else {
                                str14 = str6;
                            }
                            jSONObjectPut2 = jSONObjectPut1114.put("fingerprint", str14).put("publicKey", r30.f۳۸۱۱l).put("shortId", r30.f۳۸۱۳m);
                            str15 = r30.f۳۸۱۵n;
                            if (!p۰۷۱u2.g.H(str15)) {
                                jSONObjectPut2.put("spiderX", str15);
                            }
                            jSONObject.put("realitySettings", jSONObjectPut2);
                        }
                        iHashCode = str5.hashCode();
                        str8 = r30.f۳۸۰۵i;
                        str9 = r30.f۳۸۰۳h;
                        switch (iHashCode) {
                            case -1041340268:
                                if (str5.equals("httpupgrade")) {
                                    JSONObject jSONObjectPut1115 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str10 = str20;
                                    } else {
                                        str10 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut1115.put("host", str10);
                                    str11 = "httpupgradeSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3804:
                                if (str5.equals("ws")) {
                                    JSONObject jSONObjectPut1116 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str12 = str20;
                                    } else {
                                        str12 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut1116.put("host", str12);
                                    str11 = "wsSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 106008:
                                if (str5.equals("kcp")) {
                                    jSONObjectPut = new JSONObject().put("mtu", 1350).put("tti", 50).put("uplinkCapacity", 12).put("downlinkCapacity", 100).put("congestion", false).put("header", new JSONObject().put("type", obj6));
                                    if (!p۰۷۱u2.g.H(str9)) {
                                        jSONObjectPut.put("seed", str9);
                                    }
                                    str11 = "kcpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 3181598:
                                if (str5.equals("grpc")) {
                                    jSONObjectPut = new JSONObject().put("serviceName", p۰۷۱u2.g.e0(str9, '/'));
                                    str11 = "grpcSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                            case 114035968:
                                if (str5.equals("xhttp")) {
                                    JSONObject jSONObjectPut1117 = new JSONObject().put("path", p۰۷۱u2.g.H(str9) ? "/" : str9);
                                    if (p۰۷۱u2.g.H(str8)) {
                                        str13 = str20;
                                    } else {
                                        str13 = str8;
                                    }
                                    jSONObjectPut = jSONObjectPut1117.put("host", str13);
                                    str11 = "xhttpSettings";
                                    jSONObject.put(str11, jSONObjectPut);
                                }
                                break;
                        }
                        jSONObject2 = new JSONObject();
                        if (z4) {
                            jSONObject2.put("dialerProxy", "fragment");
                        }
                        i5 = r30.f۳۸۲۸u;
                        if (i5 > 0) {
                            jSONObject2.put("tcpUserTimeout", i5);
                        }
                        if (jSONObject2.length() > 0) {
                            jSONObject.put("sockopt", jSONObject2);
                        }
                        jSONObjectPut6.put("streamSettings", jSONObject);
                    }
                    String str213 = r30.f۳۸۳۲w;
                    p۰۴۵m2.j.f(str213, "word");
                    string = p۰۷۱u2.g.d0(str213).toString();
                    if (string.length() == 0) {
                        obj = null;
                    } else {
                        it = f۳۵۷۷a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (p۰۷۱u2.n.p((String) next, string)) {
                                    obj2 = next;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        obj = (String) obj2;
                    }
                    if (obj != null) {
                        jSONObjectPut6.put("targetStrategy", obj);
                    }
                    if (z3) {
                        JSONObject jSONObjectPut1118 = new JSONObject().put("enabled", true).put("concurrency", i3).put("xudpConcurrency", i4);
                        if (z5) {
                            str4 = "reject";
                        } else {
                            str4 = "allow";
                        }
                        jSONObjectPut6.put("mux", jSONObjectPut1118.put("xudpProxyUDP443", str4));
                    }
                    p۰۴۵m2.j.c(jSONObjectPut6);
                    return jSONObjectPut6;
                }
                throw new IllegalArgumentException(A.k.g("Protocol ", str24, " is not supported by the Xray engine"));
            default:
                throw new IllegalArgumentException(A.k.g("Protocol ", str24, " is not supported by the Xray engine"));
        }
    }

    public static final void d(JSONArray jSONArray, ArrayList arrayList, String str) {
        if (arrayList.isEmpty()) {
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray2.put((String) it.next());
        }
        jSONArray.put(new JSONObject().put("type", "field").put("domain", jSONArray2).put("outboundTag", str));
    }

    public static JSONObject e(boolean z3, boolean z4) throws JSONException {
        JSONArray jSONArrayPut = new JSONArray().put("http").put("tls").put("quic");
        if (z4) {
            jSONArrayPut.put("fakedns");
        }
        JSONObject jSONObjectPut = new JSONObject().put("enabled", true).put("destOverride", jSONArrayPut).put("routeOnly", z3);
        p۰۴۵m2.j.e(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
