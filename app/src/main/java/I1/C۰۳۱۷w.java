package I1;

import J1.AbstractC۰۳۲۵a;
import io.nekohasekai.libbox.Libbox;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p۰۳۸l.C۰۶۰۷l;
import p۰۴۲m.AbstractC۰۶۱۶e;

/* JADX INFO: renamed from: I1.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۱۷w implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۹۵۸h;

    public /* synthetic */ C۰۳۱۷w(int i3) {
        this.f۳۹۵۸h = i3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) throws JSONException, IOException {
        JSONObject jSONObjectOptJSONObject;
        String str;
        int i3 = 3;
        String str2 = null;
        switch (this.f۳۹۵۸h) {
            case 0:
                String str3 = (String) obj;
                p۰۴۵m2.j.f(str3, "it");
                return C1.u0(str3);
            case 1:
                String str4 = (String) obj;
                p۰۴۵m2.j.f(str4, "it");
                return C1.u0(str4);
            case 2:
                String str5 = (String) obj;
                p۰۴۵m2.j.f(str5, "line");
                if (!p۰۷۱u2.g.H(str5)) {
                    String strB = Z.f۳۶۴۸f.b(Z.f۳۶۴۹g.c(str5, new C۰۳۱۷w(i3)), "<redacted>");
                    ArrayList arrayList = Z.f۳۶۴۵c;
                    synchronized (arrayList) {
                        arrayList.add(strB);
                        while (true) {
                            ArrayList arrayList2 = Z.f۳۶۴۵c;
                            if (arrayList2.size() > 60) {
                                arrayList2.remove(0);
                            }
                        }
                    }
                    L.f۳۵۲۶a.b("MASQUE", strB);
                }
                return Y1.n.f۶۷۷۲a;
            case 3:
                p۰۷۱u2.d dVar = (p۰۷۱u2.d) obj;
                p۰۴۵m2.j.f(dVar, "it");
                return dVar.a().get(1) + dVar.a().get(2) + "<redacted>";
            case 4:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b3}, 1));
            case 5:
                final C۰۲۶۰c1 r3 = (C۰۲۶۰c1) obj;
                String str6 = (String) P1.c().f۶۷۶۲i;
                byte[] bArr = new byte[8];
                new SecureRandom().nextBytes(bArr);
                String strI0 = Z1.m.i0(bArr, "", null, null, new C۰۳۱۷w(4), 30);
                JSONObject jSONObjectPut = A.k.n("key", str6, "install_id", "").put("fcm_token", "");
                String str7 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US).format(Long.valueOf(System.currentTimeMillis()));
                p۰۴۵m2.j.e(str7, "format(...)");
                final JSONObject jSONObjectPut2 = jSONObjectPut.put("tos", str7).put("model", "PC").put("serial_number", strI0).put("os_version", "").put("key_type", "curve25519").put("tunnel_type", "wireguard").put("locale", "en_US");
                p۰۴۵m2.j.c(jSONObjectPut2);
                final String str8 = "POST";
                final String str9 = "/reg";
                final String str10 = null;
                JSONObject jSONObject = (JSONObject) r3.a(new p۰۴۱l2.c() { // from class: I1.a0
                    @Override // p۰۴۱l2.c
                    public final Object i(Object obj2) {
                        String str11 = str8;
                        JSONObject jSONObject2 = jSONObjectPut2;
                        String str12 = (String) obj2;
                        p۰۴۵m2.j.f(str12, "base");
                        HttpURLConnection httpURLConnectionB = r3.b(str12 + "/v0a4471" + str9);
                        try {
                            httpURLConnectionB.setRequestMethod(str11);
                            httpURLConnectionB.setRequestProperty("User-Agent", "WARP for Android");
                            httpURLConnectionB.setRequestProperty("CF-Client-Version", "a-6.35-4471");
                            httpURLConnectionB.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                            String str13 = str10;
                            if (str13 != null) {
                                httpURLConnectionB.setRequestProperty("Authorization", "Bearer ".concat(str13));
                            }
                            httpURLConnectionB.setConnectTimeout(20000);
                            httpURLConnectionB.setReadTimeout(20000);
                            httpURLConnectionB.setDoOutput(true);
                            OutputStream outputStream = httpURLConnectionB.getOutputStream();
                            try {
                                String string = jSONObject2.toString();
                                p۰۴۵m2.j.e(string, "toString(...)");
                                Charset charset = p۰۷۱u2.a.f۱۱۶۰۰a;
                                byte[] bytes = string.getBytes(charset);
                                p۰۴۵m2.j.e(bytes, "getBytes(...)");
                                outputStream.write(bytes);
                                X.d.q(outputStream, null);
                                int responseCode = httpURLConnectionB.getResponseCode();
                                if (200 > responseCode || responseCode >= 300) {
                                    throw new IOException("MASQUE registration failed (HTTP " + responseCode + ")");
                                }
                                InputStream inputStream = httpURLConnectionB.getInputStream();
                                p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                                try {
                                    String strK = Y0.d.K(bufferedReader);
                                    X.d.q(bufferedReader, null);
                                    try {
                                        JSONObject jSONObject3 = new JSONObject(strK);
                                        httpURLConnectionB.disconnect();
                                        return jSONObject3;
                                    } catch (Exception unused) {
                                        throw new IOException("MASQUE registration failed (invalid response)");
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        X.d.q(bufferedReader, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    X.d.q(outputStream, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            httpURLConnectionB.disconnect();
                            throw th5;
                        }
                    }
                });
                String strOptString = jSONObject.optString("id");
                final String strOptString2 = jSONObject.optString("token");
                p۰۴۵m2.j.c(strOptString);
                if (!p۰۷۱u2.g.H(strOptString)) {
                    p۰۴۵m2.j.c(strOptString2);
                    if (!p۰۷۱u2.g.H(strOptString2)) {
                        try {
                            p۰۸۷z.s sVarC = X.c();
                            final JSONObject jSONObjectPut3 = new JSONObject().put("key", P1.b((byte[]) sVarC.f۱۲۳۰۵i)).put("key_type", "secp256r1").put("tunnel_type", "masque");
                            final String strConcat = "/reg/".concat(strOptString);
                            p۰۴۵m2.j.c(jSONObjectPut3);
                            final String str11 = "PATCH";
                            JSONObject jSONObject2 = (JSONObject) r3.a(new p۰۴۱l2.c() { // from class: I1.a0
                                @Override // p۰۴۱l2.c
                                public final Object i(Object obj2) {
                                    String str12 = str11;
                                    JSONObject jSONObject3 = jSONObjectPut3;
                                    String str13 = (String) obj2;
                                    p۰۴۵m2.j.f(str13, "base");
                                    HttpURLConnection httpURLConnectionB = r3.b(str13 + "/v0a4471" + strConcat);
                                    try {
                                        httpURLConnectionB.setRequestMethod(str12);
                                        httpURLConnectionB.setRequestProperty("User-Agent", "WARP for Android");
                                        httpURLConnectionB.setRequestProperty("CF-Client-Version", "a-6.35-4471");
                                        httpURLConnectionB.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                                        String str14 = strOptString2;
                                        if (str14 != null) {
                                            httpURLConnectionB.setRequestProperty("Authorization", "Bearer ".concat(str14));
                                        }
                                        httpURLConnectionB.setConnectTimeout(20000);
                                        httpURLConnectionB.setReadTimeout(20000);
                                        httpURLConnectionB.setDoOutput(true);
                                        OutputStream outputStream = httpURLConnectionB.getOutputStream();
                                        try {
                                            String string = jSONObject3.toString();
                                            p۰۴۵m2.j.e(string, "toString(...)");
                                            Charset charset = p۰۷۱u2.a.f۱۱۶۰۰a;
                                            byte[] bytes = string.getBytes(charset);
                                            p۰۴۵m2.j.e(bytes, "getBytes(...)");
                                            outputStream.write(bytes);
                                            X.d.q(outputStream, null);
                                            int responseCode = httpURLConnectionB.getResponseCode();
                                            if (200 > responseCode || responseCode >= 300) {
                                                throw new IOException("MASQUE registration failed (HTTP " + responseCode + ")");
                                            }
                                            InputStream inputStream = httpURLConnectionB.getInputStream();
                                            p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
                                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
                                            try {
                                                String strK = Y0.d.K(bufferedReader);
                                                X.d.q(bufferedReader, null);
                                                try {
                                                    JSONObject jSONObject4 = new JSONObject(strK);
                                                    httpURLConnectionB.disconnect();
                                                    return jSONObject4;
                                                } catch (Exception unused) {
                                                    throw new IOException("MASQUE registration failed (invalid response)");
                                                }
                                            } catch (Throwable th) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    X.d.q(bufferedReader, th);
                                                    throw th2;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                X.d.q(outputStream, th3);
                                                throw th4;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        httpURLConnectionB.disconnect();
                                        throw th5;
                                    }
                                }
                            });
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("config");
                            if (jSONObjectOptJSONObject2 == null) {
                                throw new IOException("MASQUE registration failed (invalid response)");
                            }
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("peers");
                            if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                                throw new IOException("MASQUE registration failed (invalid response)");
                            }
                            String strOptString3 = jSONObjectOptJSONObject.optString("public_key");
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("endpoint");
                            String strOptString4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("v4") : null;
                            if (strOptString4 == null) {
                                strOptString4 = "";
                            }
                            String string = p۰۷۱u2.g.d0(strOptString4).toString();
                            int I3 = p۰۷۱u2.g.I(string, ':');
                            if (I3 > 0) {
                                string = string.substring(0, I3);
                                p۰۴۵m2.j.e(string, "substring(...)");
                            }
                            String strOptString5 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("v6") : null;
                            if (strOptString5 == null) {
                                strOptString5 = "";
                            }
                            String strN = p۰۷۱u2.g.N(p۰۷۱u2.g.d0(strOptString5).toString(), "[");
                            int iE = p۰۷۱u2.g.E(strN, ']', 0, false, 6);
                            if (iE >= 0) {
                                strN = strN.substring(0, iE);
                                p۰۴۵m2.j.e(strN, "substring(...)");
                            }
                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("interface");
                            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("addresses") : null;
                            String strOptString6 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("v4") : null;
                            if (strOptString6 == null) {
                                strOptString6 = "";
                            }
                            String strOptString7 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("v6") : null;
                            String str12 = strOptString7 == null ? "" : strOptString7;
                            p۰۴۵m2.j.c(strOptString3);
                            if (p۰۷۱u2.g.H(strOptString3) || p۰۷۱u2.g.H(strOptString6)) {
                                throw new IOException("MASQUE registration failed (incomplete response)");
                            }
                            JSONObject jSONObjectPut4 = new JSONObject().put("private_key", P1.b((byte[]) sVarC.f۱۲۳۰۶j)).put("endpoint_v4", string).put("endpoint_v6", strN).put("endpoint_h2_v4", "162.159.198.2").put("endpoint_h2_v6", "").put("endpoint_pub_key", strOptString3);
                            String strOptString8 = jSONObject2.optString("id");
                            if (p۰۷۱u2.g.H(strOptString8)) {
                                strOptString8 = strOptString;
                            }
                            String string2 = jSONObjectPut4.put("id", strOptString8).put("access_token", strOptString2).put("ipv4", strOptString6).put("ipv6", str12).toString();
                            p۰۴۵m2.j.e(string2, "toString(...)");
                            return new C۰۲۵۶b0(string2, strOptString6, str12);
                        } catch (Exception e3) {
                            throw new IOException("MASQUE registration failed (key generation)", e3);
                        }
                    }
                }
                throw new IOException("MASQUE registration failed (incomplete response)");
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                String str13 = (String) obj;
                p۰۴۵m2.j.f(str13, "msg");
                L.f۳۵۲۶a.b("ALAN", str13);
                return Y1.n.f۶۷۷۲a;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                String str14 = (String) obj;
                p۰۴۵m2.j.f(str14, "it");
                return p۰۷۱u2.g.b0(str14, '=').equals("format") ? "format=html" : str14;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                C۰۲۹۰m1 r10 = (C۰۲۹۰m1) obj;
                p۰۴۵m2.j.f(r10, "$this$node");
                return C۰۲۹۰m1.a(r10, null, null, null, 0, "udp", null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, -65, -1, 4095);
            case 9:
                C۰۲۹۰m1 r4 = (C۰۲۹۰m1) obj;
                p۰۴۵m2.j.f(r4, "<this>");
                return r4;
            case 10:
                Y1.g gVar = (Y1.g) obj;
                p۰۴۵m2.j.f(gVar, "it");
                return gVar.f۶۷۶۱h + "=" + C1.i0((String) gVar.f۶۷۶۲i);
            case 11:
                Map.Entry entry = (Map.Entry) obj;
                p۰۴۵m2.j.f(entry, "<destruct>");
                Object key = entry.getKey();
                p۰۴۵m2.j.e(key, "component1(...)");
                Object value = entry.getValue();
                p۰۴۵m2.j.e(value, "component2(...)");
                return ((String) key) + "=" + p۰۳۶k0.c.v0((String) value);
            case 12:
                String str15 = (String) obj;
                p۰۴۵m2.j.f(str15, "it");
                return AbstractC۰۳۲۵a.i(str15);
            case 13:
                p۰۷۱u2.d dVar2 = (p۰۷۱u2.d) obj;
                p۰۴۵m2.j.f(dVar2, "it");
                return dVar2.a().get(1) + "<redacted>";
            case 14:
                String str16 = (String) obj;
                p۰۴۵m2.j.f(str16, "it");
                return AbstractC۰۳۲۵a.i(str16);
            case 15:
                IOException iOException = (IOException) obj;
                p۰۴۵m2.j.f(iOException, "problem");
                A.k.q("Bundled Psiphon list unusable: ", iOException.getMessage(), L.f۳۵۲۶a, "AETHER");
                return Y1.n.f۶۷۷۲a;
            case 16:
                String str17 = (String) obj;
                p۰۴۵m2.j.f(str17, "line");
                if (!p۰۷۱u2.g.H(str17)) {
                    J1.w wVar = J1.w.f۴۲۱۰a;
                    String strB2 = J1.w.f۴۲۲۳n.b(J1.w.f۴۲۲۲m.c(p۰۷۱u2.g.d0(str17).toString(), new C۰۳۱۷w(13)), "<redacted>");
                    p۰۷۱u2.e eVar = J1.w.f۴۲۱۱b;
                    eVar.getClass();
                    if (eVar.f۱۱۶۱۶h.matcher(strB2).find()) {
                        J1.w.f۴۲۱۸i = true;
                    }
                    p۰۷۱u2.e eVar2 = J1.D.f۴۰۷۰a;
                    List list = J1.w.f۴۲۱۴e;
                    p۰۴۵m2.j.f(list, "arguments");
                    p۰۷۱u2.e eVar3 = J1.D.f۴۰۷۰a;
                    eVar3.getClass();
                    Matcher matcher = eVar3.f۱۱۶۱۶h.matcher(strB2);
                    p۰۴۵m2.j.e(matcher, "matcher(...)");
                    p۰۷۱u2.d dVar3 = !matcher.matches() ? null : new p۰۷۱u2.d(matcher, strB2);
                    if (dVar3 != null && p۰۴۵m2.j.a(((Z1.E) dVar3.a()).get(1), "ERROR") && p۰۴۵m2.j.a(((Z1.E) dVar3.a()).get(2), "aether")) {
                        String strE = AbstractC۰۳۲۵a.e(list);
                        if (!strE.equals("--tor-bind")) {
                            str = strE.equals("--psiphon-bind") ? "psiphon" : "tor";
                        }
                        String strG = A.k.g("[-] ", str, ": ");
                        String str18 = (String) ((Z1.E) dVar3.a()).get(3);
                        if (p۰۷۱u2.n.u(str18, strG, false)) {
                            String strN2 = p۰۷۱u2.g.N(str18, strG);
                            for (String str19 : J1.D.f۴۰۷۱b) {
                                if (p۰۷۱u2.n.u(strN2, str19, false)) {
                                    strN2 = p۰۷۱u2.g.N(strN2, str19);
                                    str2 = str + ": " + strN2;
                                }
                            }
                            str2 = str + ": " + strN2;
                        }
                    }
                    if (str2 != null) {
                        J1.w.f۴۲۲۰k = str2;
                    }
                    J1.w wVar2 = J1.w.f۴۲۱۰a;
                    J1.w.g(strB2);
                    ArrayList arrayList3 = J1.w.f۴۲۱۶g;
                    synchronized (arrayList3) {
                        arrayList3.add(strB2);
                        while (true) {
                            ArrayList arrayList4 = J1.w.f۴۲۱۶g;
                            if (arrayList4.size() > 60) {
                                arrayList4.remove(0);
                            }
                        }
                    }
                    L.f۳۵۲۶a.b("AETHER", strB2);
                }
                return Y1.n.f۶۷۷۲a;
            case 17:
                J1.y yVar = (J1.y) obj;
                p۰۴۵m2.j.f(yVar, "it");
                return yVar.f۴۲۳۹h;
            case 18:
                Byte b4 = (Byte) obj;
                b4.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b4}, 1));
            case 19:
                Byte b5 = (Byte) obj;
                b5.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b5}, 1));
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                Byte b6 = (Byte) obj;
                b6.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b6}, 1));
            case 21:
                Byte b7 = (Byte) obj;
                b7.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b7}, 1));
            case 22:
                C۰۶۰۷l r5 = (C۰۶۰۷l) obj;
                p۰۴۵m2.j.f(r5, "$this$NavHost");
                return Z1.n.b0(M1.s.f۴۵۵۲b, ((s1.h) r5.c()).f۱۰۷۸۶i.f۱۰۸۵۰o) ? p۰۳۸l.z.a(AbstractC۰۶۱۶e.i(150, 0, null, 6)) : p۰۳۸l.z.a(AbstractC۰۶۱۶e.i(220, 0, null, 6)).a(p۰۳۸l.z.c(new C۰۳۱۷w(28), AbstractC۰۶۱۶e.i(220, 0, null, 6)));
            case 23:
                C۰۶۰۷l r6 = (C۰۶۰۷l) obj;
                p۰۴۵m2.j.f(r6, "$this$NavHost");
                return Z1.n.b0(M1.s.f۴۵۵۲b, ((s1.h) r6.c()).f۱۰۷۸۶i.f۱۰۸۵۰o) ? p۰۳۸l.z.b(AbstractC۰۶۱۶e.i(150, 0, null, 6)) : p۰۳۸l.z.b(AbstractC۰۶۱۶e.i(220, 0, null, 6)).a(p۰۳۸l.z.d(new C۰۳۱۷w(27), AbstractC۰۶۱۶e.i(220, 0, null, 6)));
            case 24:
                p۰۴۵m2.j.f((C۰۶۰۷l) obj, "$this$NavHost");
                return p۰۳۸l.z.a(AbstractC۰۶۱۶e.i(220, 0, null, 6)).a(p۰۳۸l.z.c(new C۰۳۱۷w(26), AbstractC۰۶۱۶e.i(220, 0, null, 6)));
            case 25:
                p۰۴۵m2.j.f((C۰۶۰۷l) obj, "$this$NavHost");
                return p۰۳۸l.z.b(AbstractC۰۶۱۶e.i(220, 0, null, 6)).a(p۰۳۸l.z.d(new C۰۳۱۷w(29), AbstractC۰۶۱۶e.i(220, 0, null, 6)));
            case 26:
                return Integer.valueOf((-((Integer) obj).intValue()) / 25);
            case 27:
                return Integer.valueOf((-((Integer) obj).intValue()) / 25);
            case 28:
                return Integer.valueOf(((Integer) obj).intValue() / 25);
            default:
                return Integer.valueOf(((Integer) obj).intValue() / 25);
        }
    }
}
