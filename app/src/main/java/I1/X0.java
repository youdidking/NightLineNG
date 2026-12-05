package I1;

import android.content.Context;
import java.io.IOException;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONObject;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X0 f۳۶۳۵a = new X0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f۳۶۳۶b = Z1.o.S("geosite-ir.srs", "geoip-ir.srs");

    public static final HttpURLConnection a(String str) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setRequestProperty("User-Agent", "NightLineNG");
        return httpURLConnection;
    }

    public static final String b(String str) {
        C0 c0N = n(str);
        if (c0N != null) {
            long j3 = c0N.f۳۴۱۹e;
            Long lValueOf = Long.valueOf(j3);
            if (j3 <= 0) {
                lValueOf = null;
            }
            String str2 = lValueOf != null ? "AS" + lValueOf.longValue() : null;
            String str3 = c0N.f۳۴۲۱g;
            if (str3 == null) {
                str3 = c0N.f۳۴۲۰f;
            }
            List listS = Z1.o.S(c0N.f۳۴۱۶b, c0N.f۳۴۱۵a, str2, str3);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listS) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (!p۰۷۱u2.g.H((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            List listZ0 = Z1.n.z0(new LinkedHashSet(arrayList2));
            if (!listZ0.isEmpty()) {
                return Z1.n.k0(listZ0, " · ", null, null, null, 62);
            }
        }
        return p۰۷۱u2.g.c0(80, str);
    }

    public static C0 n(String str) {
        Object objS;
        JSONObject jSONObjectOptJSONObject;
        try {
            objS = new JSONObject(str);
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        JSONObject jSONObject = (JSONObject) objS;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("cf")) == null) {
            return null;
        }
        String strO = o(jSONObjectOptJSONObject, "country");
        String strO2 = o(jSONObjectOptJSONObject, "countryNameEn");
        String strO3 = o(jSONObjectOptJSONObject, "countryNameFa");
        String strO4 = o(jSONObjectOptJSONObject, "city");
        long jOptLong = jSONObjectOptJSONObject.optLong("asn", 0L);
        String strO5 = o(jSONObjectOptJSONObject, "asOrganization");
        if (strO5 == null) {
            strO5 = o(jSONObjectOptJSONObject, "ispRaw");
        }
        return new C0(strO, strO2, strO3, strO4, jOptLong, strO5, o(jSONObjectOptJSONObject, "ispEn"), o(jSONObjectOptJSONObject, "ispFa"), jSONObjectOptJSONObject.optBoolean("isIranIsp", false), o(jSONObjectOptJSONObject, "colo"), o(jSONObjectOptJSONObject, "httpProtocol"));
    }

    public static final String o(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString(str);
        p۰۴۵m2.j.c(strOptString);
        if (!p۰۷۱u2.g.H(strOptString)) {
            return strOptString;
        }
        return null;
    }

    public static String p(String str) {
        Object objS;
        JSONObject jSONObjectOptJSONObject;
        try {
            objS = new JSONObject(str);
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        JSONObject jSONObject = (JSONObject) objS;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("cf")) == null) {
            return null;
        }
        String strOptString = jSONObjectOptJSONObject.optString("clientIp");
        p۰۴۵m2.j.c(strOptString);
        if (!(!p۰۷۱u2.g.H(strOptString)) || strOptString.length() > 45) {
            return null;
        }
        for (int i3 = 0; i3 < strOptString.length(); i3++) {
            if (p۰۶۷t2.i.g(strOptString.charAt(i3))) {
                return null;
            }
        }
        return strOptString;
    }

    public static B0 q(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String strR = r(jSONObject, "city");
        String strR2 = r(jSONObject, "country_name");
        String strR3 = r(jSONObject, "org");
        String strR4 = r(jSONObject, "ip");
        if (strR4 == null || strR4.length() > 45) {
            strR4 = null;
            break;
        }
        for (int i3 = 0; i3 < strR4.length(); i3++) {
            if (p۰۶۷t2.i.g(strR4.charAt(i3))) {
                strR4 = null;
                break;
            }
        }
        return new B0(strR, strR2, strR3, strR4);
    }

    public static final String r(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString(str);
        p۰۴۵m2.j.c(strOptString);
        if (!p۰۷۱u2.g.H(strOptString)) {
            return strOptString;
        }
        return null;
    }

    public static String s(String str) {
        String strConcat;
        URI uri = new URI(str);
        String rawQuery = uri.getRawQuery();
        if (rawQuery != null && !p۰۷۱u2.g.H(rawQuery)) {
            List listS = p۰۷۱u2.g.S(rawQuery, new char[]{'&'}, 0, 6);
            if (!listS.isEmpty()) {
                Iterator it = listS.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        strConcat = rawQuery.concat("&format=html");
                        break;
                    }
                    if (p۰۷۱u2.g.b0((String) it.next(), '=').equals("format")) {
                        strConcat = Z1.n.k0(p۰۷۱u2.g.S(rawQuery, new char[]{'&'}, 0, 6), "&", null, null, new C۰۳۱۷w(7), 30);
                        break;
                    }
                }
            } else {
                strConcat = rawQuery.concat("&format=html");
                break;
            }
        } else {
            strConcat = "format=html";
        }
        String string = new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), uri.getRawPath(), strConcat, null).toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(c2.d dVar) throws Throwable {
        D0 d3;
        if (dVar instanceof D0) {
            d3 = (D0) dVar;
            int i3 = d3.f۳۴۳۲j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d3.f۳۴۳۲j = i3 - Integer.MIN_VALUE;
            } else {
                d3 = new D0(this, dVar);
            }
        } else {
            d3 = new D0(this, dVar);
        }
        Object objZ = d3.f۳۴۳۰h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = d3.f۳۴۳۲j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            E0 e3 = new E0(2, null);
            d3.f۳۴۳۲j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, e3, d3);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, c2.d dVar) throws Throwable {
        F0 f3;
        if (dVar instanceof F0) {
            f3 = (F0) dVar;
            int i3 = f3.f۳۴۶۳j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                f3.f۳۴۶۳j = i3 - Integer.MIN_VALUE;
            } else {
                f3 = new F0(this, dVar);
            }
        } else {
            f3 = new F0(this, dVar);
        }
        Object objZ = f3.f۳۴۶۱h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = f3.f۳۴۶۳j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            G0 g3 = new G0(str, null);
            f3.f۳۴۶۳j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, g3, f3);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, c2.d dVar) throws Throwable {
        H0 h1;
        if (dVar instanceof H0) {
            h1 = (H0) dVar;
            int i3 = h1.f۳۴۸۸j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                h1.f۳۴۸۸j = i3 - Integer.MIN_VALUE;
            } else {
                h1 = new H0(this, dVar);
            }
        } else {
            h1 = new H0(this, dVar);
        }
        Object objZ = h1.f۳۴۸۶h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = h1.f۳۴۸۸j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            I0 i5 = new I0(str, null);
            h1.f۳۴۸۸j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, i5, h1);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, boolean z3, c2.d dVar) throws Throwable {
        J0 j3;
        if (dVar instanceof J0) {
            j3 = (J0) dVar;
            int i3 = j3.f۳۵۱۰j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                j3.f۳۵۱۰j = i3 - Integer.MIN_VALUE;
            } else {
                j3 = new J0(this, dVar);
            }
        } else {
            j3 = new J0(this, dVar);
        }
        Object objZ = j3.f۳۵۰۸h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = j3.f۳۵۱۰j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            K0 k2 = new K0(str, z3, null);
            j3.f۳۵۱۰j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, k2, j3);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, c2.d dVar) throws Throwable {
        L0 l3;
        if (dVar instanceof L0) {
            l3 = (L0) dVar;
            int i3 = l3.f۳۵۳۳j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                l3.f۳۵۳۳j = i3 - Integer.MIN_VALUE;
            } else {
                l3 = new L0(this, dVar);
            }
        } else {
            l3 = new L0(this, dVar);
        }
        Object objZ = l3.f۳۵۳۱h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = l3.f۳۵۳۳j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            M0 m3 = new M0(str, null);
            l3.f۳۵۳۳j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, m3, l3);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Context context, c2.d dVar) throws Throwable {
        N0 n3;
        if (dVar instanceof N0) {
            n3 = (N0) dVar;
            int i3 = n3.f۳۵۴۷j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                n3.f۳۵۴۷j = i3 - Integer.MIN_VALUE;
            } else {
                n3 = new N0(this, dVar);
            }
        } else {
            n3 = new N0(this, dVar);
        }
        Object objZ = n3.f۳۵۴۵h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = n3.f۳۵۴۷j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            O0 o3 = new O0(context, null);
            n3.f۳۵۴۷j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, o3, n3);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(int i3, c2.d dVar) throws Throwable {
        P0 p0;
        if (dVar instanceof P0) {
            p0 = (P0) dVar;
            int i4 = p0.f۳۵۶۶j;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                p0.f۳۵۶۶j = i4 - Integer.MIN_VALUE;
            } else {
                p0 = new P0(this, dVar);
            }
        } else {
            p0 = new P0(this, dVar);
        }
        Object obj = p0.f۳۵۶۴h;
        Object obj2 = p۰۱۱d2.a.f۸۰۵۰h;
        int i5 = p0.f۳۵۶۶j;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            return ((Y1.j) obj).f۶۷۶۴h;
        }
        Y0.d.T(obj);
        p0.f۳۵۶۶j = 1;
        Object objG = g("https://speed.cloudflare.com/__down?bytes=" + i3, p0);
        return objG == obj2 ? obj2 : objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, c2.d dVar) throws Throwable {
        Q0 q3;
        if (dVar instanceof Q0) {
            q3 = (Q0) dVar;
            int i3 = q3.f۳۵۷۶j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                q3.f۳۵۷۶j = i3 - Integer.MIN_VALUE;
            } else {
                q3 = new Q0(this, dVar);
            }
        } else {
            q3 = new Q0(this, dVar);
        }
        Object objZ = q3.f۳۵۷۴h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = q3.f۳۵۷۶j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            R0 r3 = new R0(str, null);
            q3.f۳۵۷۶j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, r3, q3);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(c2.d dVar) throws Throwable {
        S0 s3;
        if (dVar instanceof S0) {
            s3 = (S0) dVar;
            int i3 = s3.f۳۵۸۶j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s3.f۳۵۸۶j = i3 - Integer.MIN_VALUE;
            } else {
                s3 = new S0(this, dVar);
            }
        } else {
            s3 = new S0(this, dVar);
        }
        Object objZ = s3.f۳۵۸۴h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = s3.f۳۵۸۶j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            T0 t3 = new T0(2, null);
            s3.f۳۵۸۶j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, t3, s3);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(int i3, String str, c2.d dVar) throws Throwable {
        U0 u3;
        if (dVar instanceof U0) {
            u3 = (U0) dVar;
            int i4 = u3.f۳۶۰۴j;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                u3.f۳۶۰۴j = i4 - Integer.MIN_VALUE;
            } else {
                u3 = new U0(this, dVar);
            }
        } else {
            u3 = new U0(this, dVar);
        }
        Object obj = u3.f۳۶۰۲h;
        Object obj2 = p۰۱۱d2.a.f۸۰۵۰h;
        int i5 = u3.f۳۶۰۴j;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
            return ((Y1.j) obj).f۶۷۶۴h;
        }
        Y0.d.T(obj);
        u3.f۳۶۰۴j = 1;
        Object objG = g(str + "/api/speed-probe?bytes=" + i3, u3);
        return objG == obj2 ? obj2 : objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable m(c2.d dVar) throws Throwable {
        V0 v3;
        Object next;
        Serializable serializableS;
        String str;
        if (dVar instanceof V0) {
            v3 = (V0) dVar;
            int i3 = v3.f۳۶۱۰j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                v3.f۳۶۱۰j = i3 - Integer.MIN_VALUE;
            } else {
                v3 = new V0(this, dVar);
            }
        } else {
            v3 = new V0(this, dVar);
        }
        Object objB = v3.f۳۶۰۸h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = v3.f۳۶۱۰j;
        if (i4 == 0) {
            Y0.d.T(objB);
            Iterator it = ((Iterable) H1.H.f۳۰۵۳d.getValue()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((H1.z) next).f۳۳۰۵c);
            H1.z zVar = (H1.z) next;
            if (zVar == null) {
                return null;
            }
            H1.H h3 = H1.H.f۳۰۵۰a;
            v3.getClass();
            v3.f۳۶۱۰j = 1;
            objB = h3.b(zVar.f۳۳۰۳a, v3);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(objB);
        }
        String str2 = (String) objB;
        if (str2 == null) {
            return null;
        }
        try {
            URI uri = new URI(str2);
            if (uri.getPort() > 0) {
                str = ":" + uri.getPort();
            } else {
                str = "";
            }
            serializableS = uri.getScheme() + "://" + uri.getHost() + str;
        } catch (Throwable th) {
            serializableS = Y0.d.s(th);
        }
        if (serializableS instanceof Y1.i) {
            return null;
        }
        return serializableS;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(c2.d dVar) throws Throwable {
        W0 w3;
        boolean z3;
        X0 x3;
        Object objS;
        X0 x4;
        B0 b3;
        Object objF;
        Object objK;
        Y1.n nVar;
        if (dVar instanceof W0) {
            w3 = (W0) dVar;
            int i3 = w3.f۳۶۲۸l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                w3.f۳۶۲۸l = i3 - Integer.MIN_VALUE;
            } else {
                w3 = new W0(this, dVar);
            }
        } else {
            w3 = new W0(this, dVar);
        }
        Object objM = w3.f۳۶۲۶j;
        Object obj = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = w3.f۳۶۲۸l;
        if (i4 != 0) {
            if (i4 == 1) {
                z3 = w3.f۳۶۲۴h;
                x3 = w3.f۳۶۲۵i;
                try {
                    Y0.d.T(objM);
                } catch (Throwable th) {
                    th = th;
                    objS = Y0.d.s(th);
                }
            } else {
                if (i4 == 2) {
                    x4 = w3.f۳۶۲۵i;
                    Y0.d.T(objM);
                    objF = ((Y1.j) objM).f۶۷۶۴h;
                    if (objF instanceof Y1.i) {
                        objF = null;
                    }
                    b3 = (B0) objF;
                    if (b3 == null) {
                        w3.f۳۶۲۵i = null;
                        w3.f۳۶۲۸l = 3;
                        objK = x4.k(w3);
                        if (objK == obj) {
                            return obj;
                        }
                    }
                    nVar = Y1.n.f۶۷۷۲a;
                    if (b3 == null) {
                        return nVar;
                    }
                    if (b3.f۳۴۰۶a != null && b3.f۳۴۰۷b == null && b3.f۳۴۰۸c == null && b3.f۳۴۰۹d == null) {
                        return nVar;
                    }
                    H1.m.e(new A0(b3, System.currentTimeMillis() / 86400000));
                    return nVar;
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(objM);
                objK = ((Y1.j) objM).f۶۷۶۴h;
            }
            b3 = (B0) (objK instanceof Y1.i ? null : objK);
            nVar = Y1.n.f۶۷۷۲a;
            if (b3 == null) {
                return nVar;
            }
            if (b3.f۳۴۰۶a != null) {
            }
            H1.m.e(new A0(b3, System.currentTimeMillis() / 86400000));
            return nVar;
        }
        Y0.d.T(objM);
        z3 = H1.m.a().f۳۲۱۵b;
        try {
            w3.f۳۶۲۵i = this;
            w3.f۳۶۲۴h = z3;
            w3.f۳۶۲۸l = 1;
            objM = m(w3);
            if (objM == obj) {
                return obj;
            }
            x3 = this;
        } catch (Throwable th2) {
            th = th2;
            x3 = this;
            objS = Y0.d.s(th);
        }
        objS = (String) objM;
        X0 x5 = x3;
        boolean z4 = z3;
        x4 = x5;
        if (objS instanceof Y1.i) {
            objS = null;
        }
        String str = (String) objS;
        if (str != null) {
            w3.f۳۶۲۵i = x4;
            w3.f۳۶۲۸l = 2;
            objF = x4.f(str, z4, w3);
            if (objF == obj) {
                return obj;
            }
            if (objF instanceof Y1.i) {
                objF = null;
            }
            b3 = (B0) objF;
        } else {
            b3 = null;
        }
        if (b3 == null) {
            w3.f۳۶۲۵i = null;
            w3.f۳۶۲۸l = 3;
            objK = x4.k(w3);
            if (objK == obj) {
                return obj;
            }
            b3 = (B0) (objK instanceof Y1.i ? null : objK);
        }
        nVar = Y1.n.f۶۷۷۲a;
        if (b3 == null) {
            return nVar;
        }
        if (b3.f۳۴۰۶a != null) {
        }
        H1.m.e(new A0(b3, System.currentTimeMillis() / 86400000));
        return nVar;
    }
}
