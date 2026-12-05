package I1;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1 f۳۹۷۰a = new x1();

    public static final H2.e a(x1 x1Var, String str, String str2) {
        H2.e eVar;
        x1Var.getClass();
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        try {
            try {
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setRequestProperty("User-Agent", "NightLineNG");
                if (str2 != null && !p۰۷۱u2.g.H(str2)) {
                    httpURLConnection.setRequestProperty("If-None-Match", str2);
                }
                int responseCode = httpURLConnection.getResponseCode();
                String headerField = httpURLConnection.getHeaderField("ETag");
                Map mapC = c(httpURLConnection.getHeaderField("subscription-userinfo"));
                String strB = b(httpURLConnection.getHeaderField("profile-title"));
                if (responseCode == 304) {
                    eVar = new H2.e(null, headerField, mapC, strB);
                } else {
                    if (200 > responseCode || responseCode >= 300) {
                        throw new IOException("Subscription update failed (HTTP " + responseCode + ")");
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        byte[] bArr = new byte[16384];
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        int i3 = 0;
                        while (true) {
                            int i4 = inputStream.read(bArr);
                            if (i4 < 0) {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                p۰۴۵m2.j.e(byteArray, "toByteArray(...)");
                                String str3 = new String(byteArray, p۰۷۱u2.a.f۱۱۶۰۰a);
                                X.d.q(inputStream, null);
                                eVar = new H2.e(str3, headerField, mapC, strB);
                                break;
                            }
                            i3 += i4;
                            if (i3 > 5242880) {
                                throw new IOException("Subscription update failed (response too large)");
                            }
                            byteArrayOutputStream.write(bArr, 0, i4);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            X.d.q(inputStream, th);
                            throw th2;
                        }
                    }
                }
                httpURLConnection.disconnect();
                return eVar;
            } catch (IOException e3) {
                String message = e3.getMessage();
                if ((message == null || !p۰۷۱u2.n.u(message, "Subscription update failed", false)) && !p۰۴۵m2.j.a(e3.getMessage(), "Subscription address unavailable")) {
                    throw new IOException("Subscription update failed (network error)");
                }
                throw e3;
            }
        } catch (Throwable th3) {
            httpURLConnection.disconnect();
            throw th3;
        }
    }

    public static String b(String str) {
        String string;
        Object objS;
        if (str != null && (string = p۰۷۱u2.g.d0(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                if (!p۰۷۱u2.n.u(string, "base64:", true)) {
                    return string;
                }
                try {
                    String strSubstring = string.substring(7);
                    p۰۴۵m2.j.e(strSubstring, "substring(...)");
                    String strS = p۰۷۱u2.n.s(p۰۷۱u2.n.s(p۰۷۱u2.g.d0(strSubstring).toString(), '-', '+'), '_', '/');
                    byte[] bArrDecode = Base64.decode(strS + p۰۷۱u2.n.r((4 - (strS.length() % 4)) % 4, "="), 2);
                    p۰۴۵m2.j.e(bArrDecode, "decode(...)");
                    objS = new String(bArrDecode, p۰۷۱u2.a.f۱۱۶۰۰a);
                } catch (Throwable th) {
                    objS = Y0.d.s(th);
                }
                if (objS instanceof Y1.i) {
                    objS = null;
                }
                String str2 = (String) objS;
                if (str2 == null) {
                    return string;
                }
                String str3 = p۰۷۱u2.g.H(str2) ^ true ? str2 : null;
                return str3 == null ? string : str3;
            }
        }
        return null;
    }

    public static Map c(String str) {
        if (str == null || p۰۷۱u2.g.H(str)) {
            return Z1.x.f۶۸۷۸h;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : p۰۷۱u2.g.S(str, new char[]{';'}, 0, 6)) {
            int iE = p۰۷۱u2.g.E(str2, '=', 0, false, 6);
            if (iE >= 0) {
                String strSubstring = str2.substring(0, iE);
                p۰۴۵m2.j.e(strSubstring, "substring(...)");
                String lowerCase = p۰۷۱u2.g.d0(strSubstring).toString().toLowerCase(Locale.ROOT);
                p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
                String strSubstring2 = str2.substring(iE + 1);
                p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                Long lX = p۰۷۱u2.n.x(p۰۷۱u2.g.d0(strSubstring2).toString());
                if (lX != null && Z1.H.X("upload", "download", "total", "expire").contains(lowerCase)) {
                    linkedHashMap.put(lowerCase, lX);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(H1.z zVar, c2.d dVar) {
        C۰۳۱۶v1 r3;
        if (dVar instanceof C۰۳۱۶v1) {
            r3 = (C۰۳۱۶v1) dVar;
            int i3 = r3.f۳۹۵۷j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۳۹۵۷j = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۳۱۶v1(this, dVar);
            }
        } else {
            r3 = new C۰۳۱۶v1(this, dVar);
        }
        Object objZ = r3.f۳۹۵۵h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۳۹۵۷j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            w1 w1Var = new w1(zVar, null);
            r3.f۳۹۵۷j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, w1Var, r3);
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
