package p۰۸۷z;

import A.k;
import B.C۰۰۲۶x;
import B.K;
import B.T;
import B.X;
import B0.C۰۰۳۴f;
import B0.I;
import C0.AbstractC۰۰۴۸d;
import D0.e;
import F.C۰۱۵۵s;
import F.r;
import F0.b;
import G0.F;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H0.A;
import H0.C۰۲۳۵j;
import H0.G;
import H0.InterfaceC۰۲۳۴i;
import I1.AbstractC۰۳۲۴z0;
import I1.C۰۲۹۹p1;
import I1.C۰۳۱۷w;
import I1.J;
import I1.L;
import I1.P;
import L1.c;
import O1.C۰۳۴۵c1;
import Q.m;
import T.p;
import Y1.g;
import Z1.D;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.RouteInfo;
import android.net.VpnService;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import c1.h;
import c1.j;
import io.nekohasekai.libbox.BridgeOptions;
import io.nekohasekai.libbox.BridgeSession;
import io.nekohasekai.libbox.ConnectionOwner;
import io.nekohasekai.libbox.InterfaceUpdateListener;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.LocalDNSTransport;
import io.nekohasekai.libbox.NeighborUpdateListener;
import io.nekohasekai.libbox.NetworkInterfaceIterator;
import io.nekohasekai.libbox.Notification;
import io.nekohasekai.libbox.PlatformInterface;
import io.nekohasekai.libbox.PlatformUser;
import io.nekohasekai.libbox.RoutePrefix;
import io.nekohasekai.libbox.RoutePrefixIterator;
import io.nekohasekai.libbox.ShellSession;
import io.nekohasekai.libbox.StringBox;
import io.nekohasekai.libbox.StringIterator;
import io.nekohasekai.libbox.TunOptions;
import io.nekohasekai.libbox.WIFIState;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p۰۳۳j1.i;
import p۰۴۰l1.n;
import p۰۴۰l1.t;
import p۰۴۰l1.w;
import p۰۴۱l2.f;
import p۰۴۵m2.u;
import p۰۵۶q0.H;
import p۰۵۶q0.a0;
import p۰۵۶q0.b0;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.E;
import p۰۶۲s0.InterfaceC۰۷۸۲q;
import p۰۶۲s0.M;
import p۰۶۲s0.N;
import p۰۶۲s0.s0;
import p۰۶۴t.q;
import p۰۷۱u2.a;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۸۵y1.d;
import p۰۹۰z2.InterfaceC۰۹۱۶e;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class s implements e, InterfaceC۰۹۱۶e, PlatformInterface, m, n, b0, d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۳۰۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۱۲۳۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f۱۲۳۰۶j;

    public s(int i3) {
        this.f۱۲۳۰۴h = i3;
        switch (i3) {
            case i.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f۱۲۳۰۵i = new F2.n(4);
                this.f۱۲۳۰۶j = new b();
                break;
            case i.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case i.BYTES_FIELD_NUMBER /* 8 */:
                this.f۱۲۳۰۵i = new HashMap();
                break;
            case 21:
                this.f۱۲۳۰۵i = new T(2);
                this.f۱۲۳۰۶j = new T(2);
                break;
            case 24:
                this.f۱۲۳۰۵i = new J.d(new E[16]);
                break;
            case 26:
                this.f۱۲۳۰۵i = Build.VERSION.SDK_INT >= 26 ? new j(this) : new c1.i(this);
                break;
            case 27:
                this.f۱۲۳۰۵i = new J.d(new Reference[16]);
                this.f۱۲۳۰۶j = new ReferenceQueue();
                break;
            default:
                this.f۱۲۳۰۵i = new LinkedHashMap();
                this.f۱۲۳۰۶j = new LinkedHashMap();
                break;
        }
    }

    public static final void D(u uVar, p۰۴۵m2.s sVar, s sVar2, String str, String str2, int i3) {
        uVar.f۹۳۱۲h = str;
        sVar.f۹۳۱۰h = i3;
        ((f) sVar2.f۱۲۳۰۵i).f(str, str2, Integer.valueOf(i3));
    }

    public static g F(L1.d... dVarArr) throws IOException {
        String string = UUID.randomUUID().toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        String strConcat = "----NightLineNG".concat(p۰۷۱u2.n.t(string, "-", ""));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (L1.d dVar : dVarArr) {
            String strG = k.g("--", strConcat, "\r\n");
            Charset charset = a.f۱۱۶۰۰a;
            byte[] bytes = strG.getBytes(charset);
            p۰۴۵m2.j.e(bytes, "getBytes(...)");
            byteArrayOutputStream.write(bytes);
            StringBuilder sb = new StringBuilder("Content-Disposition: form-data; name=\"");
            sb.append(dVar.f۴۴۱۳a);
            sb.append('\"');
            String str = dVar.f۴۴۱۴b;
            if (str != null) {
                sb.append("; filename=\"");
                sb.append(str);
                sb.append('\"');
            }
            String string2 = sb.toString();
            p۰۴۵m2.j.e(string2, "toString(...)");
            byte[] bytes2 = string2.concat("\r\n").getBytes(charset);
            p۰۴۵m2.j.e(bytes2, "getBytes(...)");
            byteArrayOutputStream.write(bytes2);
            String str2 = dVar.f۴۴۱۵c;
            if (str2 != null) {
                byte[] bytes3 = ("Content-Type: " + str2 + "\r\n").getBytes(charset);
                p۰۴۵m2.j.e(bytes3, "getBytes(...)");
                byteArrayOutputStream.write(bytes3);
            }
            byte[] bytes4 = "\r\n".getBytes(charset);
            p۰۴۵m2.j.e(bytes4, "getBytes(...)");
            byteArrayOutputStream.write(bytes4);
            byteArrayOutputStream.write(dVar.f۴۴۱۶d);
            byte[] bytes5 = "\r\n".getBytes(charset);
            p۰۴۵m2.j.e(bytes5, "getBytes(...)");
            byteArrayOutputStream.write(bytes5);
        }
        byte[] bytes6 = k.g("--", strConcat, "--\r\n").getBytes(a.f۱۱۶۰۰a);
        p۰۴۵m2.j.e(bytes6, "getBytes(...)");
        byteArrayOutputStream.write(bytes6);
        return new g(byteArrayOutputStream.toByteArray(), "multipart/form-data; boundary=" + strConcat);
    }

    public static final ArrayList J(RoutePrefixIterator routePrefixIterator) {
        ArrayList arrayList = new ArrayList();
        if (routePrefixIterator != null) {
            while (routePrefixIterator.hasNext()) {
                RoutePrefix next = routePrefixIterator.next();
                arrayList.add(new g(next.address(), Integer.valueOf(next.prefix())));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    public static boolean L(String str, String str2) throws InterruptedException {
        Object objS;
        boolean z3;
        Object objS2;
        for (int i3 = 0; i3 < 3; i3++) {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(str + "/health?_install=" + UUID.randomUUID()).openConnection();
                p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setConnectTimeout(3500);
                httpURLConnection.setReadTimeout(3500);
                httpURLConnection.setRequestProperty("Cache-Control", "no-store");
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    if (200 > responseCode || responseCode >= 300) {
                        z3 = false;
                    } else {
                        try {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
                            objS2 = new JSONObject(new String(Y0.d.J(inputStream), a.f۱۱۶۰۰a));
                        } catch (Throwable th) {
                            objS2 = Y0.d.s(th);
                        }
                        if (objS2 instanceof Y1.i) {
                            objS2 = null;
                        }
                        JSONObject jSONObject = (JSONObject) objS2;
                        if (jSONObject != null && jSONObject.optBoolean("ok") && p۰۴۵m2.j.a(jSONObject.optString("version"), str2) && jSONObject.optBoolean("initialized")) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                    httpURLConnection.disconnect();
                    objS = Boolean.valueOf(z3);
                } catch (Throwable th2) {
                    httpURLConnection.disconnect();
                    throw th2;
                }
            } catch (Throwable th3) {
                objS = Y0.d.s(th3);
            }
            Object obj = Boolean.FALSE;
            if (objS instanceof Y1.i) {
                objS = obj;
            }
            if (((Boolean) objS).booleanValue()) {
                return true;
            }
            if (i3 < 2) {
                Thread.sleep(700L);
            }
        }
        return false;
    }

    public static Object t(s sVar, String str, String str2, JSONObject jSONObject, String str3, byte[] bArr, String str4, boolean z3, int i3) throws IOException {
        OutputStream outputStream;
        Object objS;
        JSONArray jSONArrayOptJSONArray;
        String str5 = (i3 & 2) != 0 ? "GET" : str2;
        Object obj = null;
        JSONObject jSONObject2 = (i3 & 4) != 0 ? null : jSONObject;
        String str6 = (i3 & 8) != 0 ? null : str3;
        byte[] bArr2 = (i3 & 16) != 0 ? null : bArr;
        String str7 = (i3 & 32) != 0 ? null : str4;
        boolean z4 = (i3 & 64) != 0 ? false : z3;
        sVar.getClass();
        URLConnection uRLConnectionOpenConnection = new URL("https://api.cloudflare.com/client/v4" + str).openConnection();
        p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestMethod(str5);
        httpURLConnection.setConnectTimeout(20000);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setRequestProperty("Authorization", "Bearer " + ((String) sVar.f۱۲۳۰۶j));
        if (jSONObject2 != null) {
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
        }
        if (str6 != null) {
            httpURLConnection.setRequestProperty("Content-Type", "text/plain; charset=utf-8");
        }
        if (str7 != null) {
            httpURLConnection.setRequestProperty("Content-Type", str7);
        }
        if (jSONObject2 != null || str6 != null || bArr2 != null) {
            httpURLConnection.setDoOutput(true);
        }
        try {
            if (jSONObject2 != null) {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), a.f۱۱۶۰۰a);
                try {
                    outputStreamWriter.write(jSONObject2.toString());
                    X.d.q(outputStreamWriter, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        X.d.q(outputStreamWriter, th);
                        throw th2;
                    }
                }
            } else {
                if (str6 == null) {
                    if (bArr2 != null) {
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            outputStream.write(bArr2);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                X.d.q(outputStream, th3);
                                throw th4;
                            }
                        }
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
                outputStream = httpURLConnection.getOutputStream();
                try {
                    byte[] bytes = str6.getBytes(a.f۱۱۶۰۰a);
                    p۰۴۵m2.j.e(bytes, "getBytes(...)");
                    outputStream.write(bytes);
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        X.d.q(outputStream, th5);
                        throw th6;
                    }
                }
                X.d.q(outputStream, null);
            }
            int responseCode = httpURLConnection.getResponseCode();
            InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            String str8 = "";
            String str9 = errorStream != null ? new String(Y0.d.J(errorStream), a.f۱۱۶۰۰a) : "";
            if (!z4 || responseCode != 404) {
                try {
                    objS = new JSONObject(str9);
                } catch (Throwable th7) {
                    objS = Y0.d.s(th7);
                }
                if (objS instanceof Y1.i) {
                    objS = null;
                }
                JSONObject jSONObject3 = (JSONObject) objS;
                if (200 <= responseCode && responseCode < 300 && jSONObject3 != null && jSONObject3.optBoolean("success")) {
                    Object objOpt = jSONObject3.opt("result");
                    obj = p۰۴۵m2.j.a(objOpt, JSONObject.NULL) ? null : objOpt;
                    httpURLConnection.disconnect();
                }
                Map mapS = D.S(new g(401, "Token rejected; use a valid, active Cloudflare token."), new g(403, "Insufficient permissions; check the selected template's permissions and account scope."), new g(429, "Cloudflare rate/quota reached; try again later."));
                String strC0 = (jSONObject3 == null || (jSONArrayOptJSONArray = jSONObject3.optJSONArray("errors")) == null) ? "" : p۰۷۱u2.g.c0(220, p۰۷۱u2.n.t(Z1.n.k0(X.k.P(0, Math.min(2, jSONArrayOptJSONArray.length())), " · ", null, null, new C۰۲۹۹p1(jSONArrayOptJSONArray, 1), 30), (String) sVar.f۱۲۳۰۶j, "[REDACTED]"));
                String str10 = (String) mapS.get(Integer.valueOf(responseCode));
                if (str10 == null) {
                    str10 = "Check permissions, quota and account status.";
                }
                if (strC0.length() > 0) {
                    str8 = " (" + strC0 + ")";
                }
                throw new c("Cloudflare HTTP " + responseCode + " — " + str10 + str8);
            }
            httpURLConnection.disconnect();
            return obj;
        } catch (Throwable th8) {
            httpURLConnection.disconnect();
            throw th8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [T.p] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void w(E e3) {
        N n3 = e3.f۱۰۴۷۰D;
        int i3 = 0;
        if (n3.f۱۰۵۶۸c == 5 && !n3.f۱۰۵۷۰e && !n3.f۱۰۵۶۹d && !e3.f۱۰۴۷۷K && e3.E()) {
            p pVar = (p) e3.C.f۲۸۵۶f;
            if ((pVar.f۶۴۷۳k & 256) != 0) {
                while (pVar != null) {
                    if ((pVar.f۶۴۷۲j & 256) != 0) {
                        ?? F3 = pVar;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof InterfaceC۰۷۸۲q) {
                                InterfaceC۰۷۸۲q r5 = (InterfaceC۰۷۸۲q) F3;
                                r5.z(AbstractC۰۷۷۲g.r(r5, 256));
                            } else if ((F3.f۶۴۷۲j & 256) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                p pVar2 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                int i4 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar2 != null) {
                                    if ((pVar2.f۶۴۷۲j & 256) != 0) {
                                        i4++;
                                        dVar = dVar;
                                        if (i4 == 1) {
                                            F3 = pVar2;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new J.d(new p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.b(F3);
                                                F3 = 0;
                                            }
                                            dVar.b(pVar2);
                                        }
                                    }
                                    pVar2 = pVar2.f۶۴۷۵m;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i4 == 1) {
                                }
                            }
                            F3 = AbstractC۰۷۷۲g.f(dVar);
                        }
                    }
                    if ((pVar.f۶۴۷۳k & 256) == 0) {
                        break;
                    } else {
                        pVar = pVar.f۶۴۷۵m;
                    }
                }
            }
        }
        e3.f۱۰۴۷۶J = false;
        J.d dVarV = e3.v();
        int i5 = dVarV.f۴۰۱۵j;
        if (i5 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            do {
                w((E) objArr[i3]);
                i3++;
            } while (i3 < i5);
        }
    }

    public static L1.b x(L1.a aVar) throws c, IOException {
        URLConnection uRLConnectionOpenConnection = new URL("https://raw.githubusercontent.com/youdidking/NightLine/main/worker-single-file.js?nl_install=" + UUID.randomUUID()).openConnection();
        p۰۴۵m2.j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout(25000);
        httpURLConnection.setReadTimeout(25000);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("Accept", "application/javascript");
        httpURLConnection.setRequestProperty("User-Agent", "NIGHTLINE-Official-Installer");
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                throw new c("Downloading the official bundle failed: HTTP " + httpURLConnection.getResponseCode() + "; that answer is from the download origin, not the Cloudflare token check.");
            }
            String headerField = httpURLConnection.getHeaderField("Content-Type");
            if (headerField == null) {
                headerField = "";
            }
            if (p۰۷۱u2.g.y(headerField, "text/html", true)) {
                throw new c("Download origin returned HTML instead of the panel code; install stopped.");
            }
            if (httpURLConnection.getContentLengthLong() > 8388608) {
                throw new c("The official bundle exceeds the size limit.");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[65536];
            InputStream inputStream = httpURLConnection.getInputStream();
            while (true) {
                try {
                    int i3 = inputStream.read(bArr);
                    if (i3 < 0) {
                        X.d.q(inputStream, null);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        httpURLConnection.disconnect();
                        aVar.invoke();
                        if (byteArray.length < 1000) {
                            throw new c("The downloaded file lacks the panel's basic structure; install stopped.");
                        }
                        String str = new String(byteArray, a.f۱۱۶۰۰a);
                        if (p۰۷۱u2.n.u(p۰۷۱u2.g.g0(str).toString(), "<!doctype", true) || p۰۷۱u2.n.u(p۰۷۱u2.g.g0(str).toString(), "<html", true)) {
                            throw new c("The downloaded file lacks the panel's basic structure; install stopped.");
                        }
                        Pattern patternCompile = Pattern.compile("\\bexport\\s+(?:default\\b|\\{[^}]{0,1000}\\bdefault\\b[^}]*})");
                        p۰۴۵m2.j.e(patternCompile, "compile(...)");
                        int length = str.length();
                        String strSubstring = str.substring(length - (5000 > length ? length : 5000));
                        p۰۴۵m2.j.e(strSubstring, "substring(...)");
                        if (!patternCompile.matcher(strSubstring).find()) {
                            throw new c("The downloaded file lacks the panel's basic structure; install stopped.");
                        }
                        p۰۷۱u2.d dVarA = p۰۷۱u2.e.a(new p۰۷۱u2.e("^// NIGHTLINE v(\\d+\\.\\d+\\.\\d+(?:-[\\w.-]+)?) — Cloudflare Workers Standalone Edition(?:\\r?\\n|$)"), p۰۷۱u2.g.c0(250, str));
                        if (dVarA == null) {
                            throw new c("The official bundle's header/version is invalid; install stopped.");
                        }
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
                        p۰۴۵m2.j.e(bArrDigest, "digest(...)");
                        return new L1.b((String) ((Z1.E) dVarA.a()).get(1), Z1.m.i0(bArrDigest, "", null, null, new C۰۳۱۷w(20), 30), byteArray);
                    }
                    if (byteArrayOutputStream.size() + i3 > 8388608) {
                        throw new c("The official bundle exceeds the size limit.");
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        X.d.q(inputStream, th);
                        throw th2;
                    }
                }
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (Throwable th3) {
            httpURLConnection.disconnect();
            throw th3;
        }
    }

    public InputMethodManager A() {
        return (InputMethodManager) ((Y1.d) this.f۱۲۳۰۶j).getValue();
    }

    public H B() {
        return (H) ((C۰۱۹۸l0) this.f۱۲۳۰۶j).getValue();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 11 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 13 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 15 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 37291. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public L1.e C(L1.f r67) {
        /*
            Method dump skipped, instruction units count: 3729
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۸۷z.s.C(L1.f):L1.e");
    }

    public boolean E() {
        return !(((s0) ((T) this.f۱۲۳۰۶j).f۲۱۷d).isEmpty() && ((s0) ((T) this.f۱۲۳۰۵i).f۲۱۷d).isEmpty());
    }

    public void G(int i3) {
        ((InterfaceC۰۸۶۴f) this.f۱۲۳۰۵i).q(new IllegalStateException("Unable to load font " + ((F) this.f۱۲۳۰۶j) + " (reason=" + i3 + ')'));
    }

    public void H(Set set) {
        ((p۰۸۶y2.f) this.f۱۲۳۰۶j).j(Y1.n.f۶۷۷۲a);
    }

    public void I(Z0.e eVar) {
        int i3 = eVar.f۶۸۱۹b;
        Handler handler = (Handler) this.f۱۲۳۰۶j;
        X x3 = (X) this.f۱۲۳۰۵i;
        if (i3 != 0) {
            handler.post(new Z0.a(x3, i3));
        } else {
            handler.post(new B2.i(x3, 1, eVar.f۶۸۱۸a));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0179  */
    /* JADX WARN: Code duplicated, block: B:105:0x0182  */
    /* JADX WARN: Code duplicated, block: B:107:0x0185  */
    /* JADX WARN: Code duplicated, block: B:108:0x018a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0191  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01db  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:134:0x0209  */
    /* JADX WARN: Code duplicated, block: B:135:0x020b  */
    /* JADX WARN: Code duplicated, block: B:137:0x020e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0215  */
    /* JADX WARN: Code duplicated, block: B:180:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:183:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:191:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:194:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:195:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:198:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:199:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:202:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:203:0x02da  */
    /* JADX WARN: Code duplicated, block: B:210:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:217:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:220:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:222:0x0309  */
    /* JADX WARN: Code duplicated, block: B:225:0x030e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:236:0x0340  */
    /* JADX WARN: Code duplicated, block: B:238:0x0367  */
    /* JADX WARN: Code duplicated, block: B:243:0x0380  */
    /* JADX WARN: Code duplicated, block: B:246:0x038b  */
    /* JADX WARN: Code duplicated, block: B:250:0x0392  */
    /* JADX WARN: Code duplicated, block: B:252:0x039a  */
    /* JADX WARN: Code duplicated, block: B:255:0x03a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:294:0x040f  */
    /* JADX WARN: Code duplicated, block: B:296:0x0417  */
    /* JADX WARN: Code duplicated, block: B:299:0x041c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:301:0x0420  */
    /* JADX WARN: Code duplicated, block: B:302:0x0425  */
    /* JADX WARN: Code duplicated, block: B:304:0x042b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:305:0x042d  */
    /* JADX WARN: Code duplicated, block: B:308:0x0432  */
    /* JADX WARN: Code duplicated, block: B:311:0x0439  */
    /* JADX WARN: Code duplicated, block: B:313:0x0441  */
    /* JADX WARN: Code duplicated, block: B:319:0x045c  */
    /* JADX WARN: Code duplicated, block: B:321:0x0460  */
    /* JADX WARN: Code duplicated, block: B:326:0x046e  */
    /* JADX WARN: Code duplicated, block: B:330:0x0477  */
    /* JADX WARN: Code duplicated, block: B:403:0x057a  */
    /* JADX WARN: Code duplicated, block: B:408:0x0593  */
    /* JADX WARN: Code duplicated, block: B:415:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:417:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:419:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:421:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:460:0x0681 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:461:0x0683  */
    /* JADX WARN: Code duplicated, block: B:462:0x0685  */
    /* JADX WARN: Code duplicated, block: B:499:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x012e A[PHI: r0
  0x012e: PHI (r0v117 z0.n) = (r0v116 z0.n), (r0v133 z0.n), (r0v133 z0.n), (r0v116 z0.n) binds: [B:76:0x011a, B:88:0x0138, B:90:0x013c, B:78:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0131 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x014d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0167  */
    /* JADX WARN: Code duplicated, block: B:99:0x016e  */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x040b, code lost:
    
        if (r0 != null) goto L۴۴;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x047b, code lost:
    
        if (r0 != null) goto L۴۴;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0490, code lost:
    
        if (r0 != null) goto L۴۴;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x04e7, code lost:
    
        if (r0 != null) goto L۴۴;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0524, code lost:
    
        if (r0 != null) goto L۴۴;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x014d, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x012e -> B:84:0x012f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0146 -> B:81:0x012a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0146 -> B:82:0x012b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean K(int r20, int r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instruction units count: 1840
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p۰۸۷z.s.K(int, int, android.os.Bundle):boolean");
    }

    public void M(A a3, G g3) {
        I iC = ((C۰۲۳۵j) this.f۱۲۳۰۶j).c();
        I i3 = a3.f۲۹۲۱c;
        boolean z3 = true;
        boolean z4 = !p۰۴۵m2.j.a(i3, iC);
        C۰۰۳۴f r3 = ((A) this.f۱۲۳۰۵i).f۲۹۱۹a;
        C۰۰۳۴f r4 = a3.f۲۹۱۹a;
        boolean zA = p۰۴۵m2.j.a(r3, r4);
        boolean z5 = false;
        long j3 = a3.f۲۹۲۰b;
        if (!zA) {
            this.f۱۲۳۰۶j = new C۰۲۳۵j(r4, j3);
        } else if (I.a(((A) this.f۱۲۳۰۵i).f۲۹۲۰b, j3)) {
            z3 = false;
        } else {
            ((C۰۲۳۵j) this.f۱۲۳۰۶j).f(I.e(j3), I.d(j3));
            z5 = true;
            z3 = false;
        }
        if (i3 == null) {
            C۰۲۳۵j r5 = (C۰۲۳۵j) this.f۱۲۳۰۶j;
            r5.f۲۹۸۵d = -1;
            r5.f۲۹۸۶e = -1;
        } else {
            long j4 = i3.f۴۳۸a;
            if (!I.b(j4)) {
                ((C۰۲۳۵j) this.f۱۲۳۰۶j).e(I.e(j4), I.d(j4));
            }
        }
        if (z3 || (!z5 && z4)) {
            C۰۲۳۵j r6 = (C۰۲۳۵j) this.f۱۲۳۰۶j;
            r6.f۲۹۸۵d = -1;
            r6.f۲۹۸۶e = -1;
            a3 = A.a(a3, null, 0L, 3);
        }
        A a4 = (A) this.f۱۲۳۰۵i;
        this.f۱۲۳۰۵i = a3;
        if (g3 != null) {
            g3.a(a4, a3);
        }
    }

    public String N(String str) {
        return ((String) this.f۱۲۳۰۶j).length() == 0 ? str : p۰۷۱u2.n.t(str, (String) this.f۱۲۳۰۶j, "[REDACTED]");
    }

    @Override // Q.m
    public Object a(Q.b bVar, Object obj) {
        return ((p۰۴۱l2.e) this.f۱۲۳۰۵i).invoke(bVar, obj);
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void autoDetectInterfaceControl(int i3) {
        ((AbstractC۰۳۲۴z0) this.f۱۲۳۰۵i).protect(i3);
    }

    @Override // p۰۴۰l1.n
    public Object c() {
        return (w) this.f۱۲۳۰۵i;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void cancelNotification(String str, int i3) {
        p۰۴۵m2.j.f(str, "identifier");
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void checkPlatformShell() {
        throw new UnsupportedOperationException("Shell not supported");
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void closeDefaultInterfaceMonitor(InterfaceUpdateListener interfaceUpdateListener) {
        p۰۴۵m2.j.f(interfaceUpdateListener, "listener");
        J j3 = (J) this.f۱۲۳۰۶j;
        if (j3 != null) {
            j3.c();
        }
        this.f۱۲۳۰۶j = null;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void closeNeighborMonitor(NeighborUpdateListener neighborUpdateListener) {
        p۰۴۵m2.j.f(neighborUpdateListener, "listener");
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public BridgeSession createBridge(BridgeOptions bridgeOptions) {
        p۰۴۵m2.j.f(bridgeOptions, "options");
        throw new UnsupportedOperationException("Bridge not supported");
    }

    @Override // p۰۴۰l1.n
    public boolean e(CharSequence charSequence, int i3, int i4, t tVar) {
        if ((tVar.f۸۹۱۸c & 4) > 0) {
            return true;
        }
        if (((w) this.f۱۲۳۰۵i) == null) {
            this.f۱۲۳۰۵i = new w(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((V2.d) this.f۱۲۳۰۶j).getClass();
        ((w) this.f۱۲۳۰۵i).setSpan(new p۰۴۰l1.u(tVar), i3, i4, 33);
        return true;
    }

    @Override // p۰۵۶q0.b0
    public boolean f(Object obj, Object obj2) {
        q qVar = (q) this.f۱۲۳۰۵i;
        return p۰۴۵m2.j.a(qVar.b(obj), qVar.b(obj2));
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public ConnectionOwner findConnectionOwner(int i3, String str, int i4, String str2, int i5) {
        p۰۴۵m2.j.f(str, "sourceAddress");
        p۰۴۵m2.j.f(str2, "destinationAddress");
        throw new UnsupportedOperationException("Process finding not enabled");
    }

    @Override // p۰۸۵y1.d
    public String g() {
        return (String) this.f۱۲۳۰۵i;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0231  */
    /* JADX WARN: Code duplicated, block: B:90:0x018e  */
    @Override // io.nekohasekai.libbox.PlatformInterface
    public NetworkInterfaceIterator getInterfaces() {
        Object objS;
        Object objS2;
        Object objS3;
        String interfaceName;
        NetworkInterface networkInterface;
        int i3;
        Object objS4;
        String strB0;
        String strB1;
        ArrayList arrayList = new ArrayList();
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ((AbstractC۰۳۲۴z0) this.f۱۲۳۰۵i).getSystemService(ConnectivityManager.class);
            if (connectivityManager != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                    linkedHashMap.put(networkInterfaceNextElement.getName(), networkInterfaceNextElement);
                }
                Network[] allNetworks = connectivityManager.getAllNetworks();
                int length = allNetworks.length;
                int i4 = 0;
                int i5 = 0;
                while (i5 < length) {
                    Network network = allNetworks[i5];
                    try {
                        objS2 = connectivityManager.getLinkProperties(network);
                    } catch (Throwable th) {
                        objS2 = Y0.d.s(th);
                    }
                    if (objS2 instanceof Y1.i) {
                        objS2 = null;
                    }
                    LinkProperties linkProperties = (LinkProperties) objS2;
                    if (linkProperties != null) {
                        try {
                            objS3 = connectivityManager.getNetworkCapabilities(network);
                        } catch (Throwable th2) {
                            objS3 = Y0.d.s(th2);
                        }
                        if (objS3 instanceof Y1.i) {
                            objS3 = null;
                        }
                        NetworkCapabilities networkCapabilities = (NetworkCapabilities) objS3;
                        if (networkCapabilities != null && (interfaceName = linkProperties.getInterfaceName()) != null && (networkInterface = (NetworkInterface) linkedHashMap.get(interfaceName)) != null) {
                            io.nekohasekai.libbox.NetworkInterface networkInterface2 = new io.nekohasekai.libbox.NetworkInterface();
                            networkInterface2.setIndex(networkInterface.getIndex());
                            networkInterface2.setName(interfaceName);
                            try {
                                networkInterface2.setMTU(networkInterface.getMTU());
                            } catch (Throwable th3) {
                                Y0.d.s(th3);
                            }
                            if (networkCapabilities.hasTransport(1)) {
                                i3 = i4;
                            } else if (networkCapabilities.hasTransport(i4)) {
                                i3 = 1;
                            } else {
                                i3 = 3;
                                if (networkCapabilities.hasTransport(3)) {
                                    i3 = 2;
                                }
                            }
                            networkInterface2.setType(i3);
                            boolean zHasCapability = networkCapabilities.hasCapability(12);
                            boolean zIsLoopback = networkInterface.isLoopback();
                            boolean zIsPointToPoint = networkInterface.isPointToPoint();
                            try {
                                objS4 = Boolean.valueOf(networkInterface.supportsMulticast());
                            } catch (Throwable th4) {
                                objS4 = Y0.d.s(th4);
                            }
                            Object obj = Boolean.FALSE;
                            if (objS4 instanceof Y1.i) {
                                objS4 = obj;
                            }
                            boolean zBooleanValue = ((Boolean) objS4).booleanValue();
                            int i6 = zHasCapability ? 65 : 0;
                            if (zIsLoopback) {
                                i6 |= 8;
                            }
                            if (zIsPointToPoint) {
                                i6 |= 16;
                            }
                            if (zBooleanValue) {
                                i6 |= 32768;
                            }
                            networkInterface2.setFlags(i6);
                            networkInterface2.setMetered(!networkCapabilities.hasCapability(11));
                            List<InterfaceAddress> interfaceAddresses = networkInterface.getInterfaceAddresses();
                            p۰۴۵m2.j.e(interfaceAddresses, "getInterfaceAddresses(...)");
                            ArrayList arrayList2 = new ArrayList(Z1.p.W(interfaceAddresses));
                            for (InterfaceAddress interfaceAddress : interfaceAddresses) {
                                String hostAddress = interfaceAddress.getAddress().getHostAddress();
                                if (hostAddress == null) {
                                    hostAddress = "";
                                }
                                short networkPrefixLength = interfaceAddress.getNetworkPrefixLength();
                                arrayList2.add(p۰۷۱u2.g.b0(hostAddress, '%') + "/" + ((int) networkPrefixLength));
                            }
                            networkInterface2.setAddresses(new P(arrayList2, 0));
                            List<InetAddress> dnsServers = linkProperties.getDnsServers();
                            p۰۴۵m2.j.e(dnsServers, "getDnsServers(...)");
                            ArrayList arrayList3 = new ArrayList();
                            Iterator<T> it = dnsServers.iterator();
                            while (it.hasNext()) {
                                String hostAddress2 = ((InetAddress) it.next()).getHostAddress();
                                if (hostAddress2 != null) {
                                    strB1 = p۰۷۱u2.g.b0(hostAddress2, '%');
                                    if (strB1.length() <= 0) {
                                        strB1 = null;
                                    }
                                } else {
                                    strB1 = null;
                                }
                                if (strB1 != null) {
                                    arrayList3.add(strB1);
                                }
                            }
                            networkInterface2.setDNSServer(new P(arrayList3, 0));
                            List<RouteInfo> routes = linkProperties.getRoutes();
                            p۰۴۵m2.j.e(routes, "getRoutes(...)");
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj2 : routes) {
                                if (((RouteInfo) obj2).getDestination().getPrefixLength() == 0) {
                                    arrayList4.add(obj2);
                                }
                            }
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it2 = arrayList4.iterator();
                            while (it2.hasNext()) {
                                InetAddress gateway = ((RouteInfo) it2.next()).getGateway();
                                if (gateway != null) {
                                    arrayList5.add(gateway);
                                }
                            }
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj3 : arrayList5) {
                                if (!((InetAddress) obj3).isAnyLocalAddress()) {
                                    arrayList6.add(obj3);
                                }
                            }
                            ArrayList arrayList7 = new ArrayList();
                            Iterator it3 = arrayList6.iterator();
                            while (it3.hasNext()) {
                                String hostAddress3 = ((InetAddress) it3.next()).getHostAddress();
                                if (hostAddress3 != null) {
                                    strB0 = p۰۷۱u2.g.b0(hostAddress3, '%');
                                    if (strB0.length() <= 0) {
                                        strB0 = null;
                                    }
                                } else {
                                    strB0 = null;
                                }
                                if (strB0 != null) {
                                    arrayList7.add(strB0);
                                }
                            }
                            networkInterface2.setGateway(new P(arrayList7, 0));
                            arrayList.add(networkInterface2);
                        }
                    }
                    i5++;
                    i4 = 0;
                }
            }
            objS = Y1.n.f۶۷۷۲a;
        } catch (Throwable th5) {
            objS = Y0.d.s(th5);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            k.q("Interface enumeration failed: ", thA.getMessage(), L.f۳۵۲۶a, "SING-BOX");
        }
        return new P(arrayList, 1);
    }

    @Override // D0.e
    public int i(int i3) {
        do {
            D0.f fVar = (D0.f) this.f۱۲۳۰۶j;
            fVar.a(i3);
            i3 = ((BreakIterator) fVar.f۸۳۳e).preceding(i3);
            if (i3 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f۱۲۳۰۵i).charAt(i3)));
        return i3;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public boolean includeAllNetworks() {
        return false;
    }

    @Override // D0.e
    public int j(int i3) {
        do {
            D0.f fVar = (D0.f) this.f۱۲۳۰۶j;
            fVar.a(i3);
            i3 = ((BreakIterator) fVar.f۸۳۳e).following(i3);
            if (i3 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f۱۲۳۰۵i).charAt(i3 - 1)));
        return i3;
    }

    @Override // p۰۹۰z2.InterfaceC۰۹۱۶e
    public Object k(InterfaceC۰۹۱۷f r4, c2.d dVar) {
        Object objK = ((InterfaceC۰۹۱۶e) this.f۱۲۳۰۵i).k(new K(r4, 3, (F.D) this.f۱۲۳۰۶j), dVar);
        return objK == p۰۱۱d2.a.f۸۰۵۰h ? objK : Y1.n.f۶۷۷۲a;
    }

    @Override // p۰۵۶q0.b0
    public void l(a0 a0Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f۱۲۳۰۶j;
        linkedHashMap.clear();
        Iterator it = a0Var.f۱۰۰۶۶h.iterator();
        while (it.hasNext()) {
            Object objB = ((q) this.f۱۲۳۰۵i).b(it.next());
            Integer num = (Integer) linkedHashMap.get(objB);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(objB, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public LocalDNSTransport localDNSTransport() {
        return null;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public String lookupSFTPServer() {
        throw new UnsupportedOperationException("SFTP not supported");
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public PlatformUser lookupUser(String str) {
        p۰۴۵m2.j.f(str, "username");
        throw new UnsupportedOperationException("User lookup not supported");
    }

    @Override // D0.e
    public int m(int i3) {
        CharSequence charSequence;
        do {
            D0.f fVar = (D0.f) this.f۱۲۳۰۶j;
            fVar.a(i3);
            i3 = ((BreakIterator) fVar.f۸۳۳e).following(i3);
            if (i3 != -1) {
                charSequence = (CharSequence) this.f۱۲۳۰۵i;
                if (i3 == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i3)));
        return i3;
    }

    @Override // D0.e
    public int n(int i3) {
        do {
            D0.f fVar = (D0.f) this.f۱۲۳۰۶j;
            fVar.a(i3);
            i3 = ((BreakIterator) fVar.f۸۳۳e).preceding(i3);
            if (i3 == -1 || i3 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f۱۲۳۰۵i).charAt(i3 - 1)));
        return i3;
    }

    public boolean o(long j3) {
        Object obj;
        List list = (List) ((s) this.f۱۲۳۰۶j).f۱۲۳۰۵i;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i3);
            if (p۰۴۳m0.q.a(((p۰۴۳m0.t) obj).f۹۲۶۷a, j3)) {
                break;
            }
            i3++;
        }
        p۰۴۳m0.t tVar = (p۰۴۳m0.t) obj;
        if (tVar != null) {
            return tVar.f۹۲۷۴h;
        }
        return false;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public ShellSession openShellSession(PlatformUser platformUser, String str, StringIterator stringIterator, String str2, int i3, int i4) {
        p۰۴۵m2.j.f(platformUser, "user");
        p۰۴۵m2.j.f(str, "command");
        p۰۴۵m2.j.f(stringIterator, "args");
        p۰۴۵m2.j.f(str2, "workDir");
        throw new UnsupportedOperationException("Shell not supported");
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public int openTun(TunOptions tunOptions) throws PackageManager.NameNotFoundException {
        Object objS;
        p۰۴۵m2.j.f(tunOptions, "options");
        ArrayList arrayList = new ArrayList();
        try {
            StringIterator dNSServerAddress = tunOptions.getDNSServerAddress();
            while (dNSServerAddress.hasNext()) {
                String str = dNSServerAddress.mo۵next();
                p۰۴۵m2.j.e(str, "next(...)");
                arrayList.add(str);
            }
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        ArrayList<g> arrayListQ0 = Z1.n.q0(J(tunOptions.getInet4RouteAddress()), J(tunOptions.getInet6RouteAddress()));
        ArrayList arrayListQ1 = Z1.n.q0(J(tunOptions.getInet4RouteRange()), J(tunOptions.getInet6RouteRange()));
        ArrayList<g> arrayListQ2 = Z1.n.q0(J(tunOptions.getInet4RouteExcludeAddress()), J(tunOptions.getInet6RouteExcludeAddress()));
        try {
            StringBox dNSMode = tunOptions.getDNSMode();
            objS = dNSMode != null ? dNSMode.getValue() : null;
        } catch (Throwable th2) {
            objS = Y0.d.s(th2);
        }
        String str2 = (String) (objS instanceof Y1.i ? null : objS);
        int mtu = tunOptions.getMTU();
        ArrayList<g> arrayListJ = J(tunOptions.getInet4Address());
        ArrayList<g> arrayListJ2 = J(tunOptions.getInet6Address());
        boolean autoRoute = tunOptions.getAutoRoute();
        AbstractC۰۳۲۴z0 r8 = (AbstractC۰۳۲۴z0) this.f۱۲۳۰۵i;
        r8.getClass();
        VpnService.Builder mtu2 = new VpnService.Builder(r8).setSession("NightLineNG").setMtu(mtu);
        p۰۴۵m2.j.e(mtu2, "setMtu(...)");
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                mtu2.setMetered(false);
            } catch (Throwable th3) {
                Y0.d.s(th3);
            }
        }
        for (g gVar : arrayListJ) {
            mtu2.addAddress((String) gVar.f۶۷۶۱h, ((Number) gVar.f۶۷۶۲i).intValue());
        }
        for (g gVar2 : arrayListJ2) {
            mtu2.addAddress((String) gVar2.f۶۷۶۱h, ((Number) gVar2.f۶۷۶۲i).intValue());
        }
        if (autoRoute) {
            if (!p۰۴۵m2.j.a(str2, Libbox.DNSModeDisabled)) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        mtu2.addDnsServer((String) it.next());
                    } catch (Throwable th4) {
                        Y0.d.s(th4);
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 33) {
                ArrayList<g> arrayList2 = new ArrayList();
                for (Object obj : arrayListQ0) {
                    if (!p۰۷۱u2.g.z((CharSequence) ((g) obj).f۶۷۶۱h, ':')) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList<g> arrayList3 = new ArrayList();
                for (Object obj2 : arrayListQ0) {
                    if (p۰۷۱u2.g.z((CharSequence) ((g) obj2).f۶۷۶۱h, ':')) {
                        arrayList3.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    for (g gVar3 : arrayList2) {
                        mtu2.addRoute((String) gVar3.f۶۷۶۱h, ((Number) gVar3.f۶۷۶۲i).intValue());
                    }
                } else if (!arrayListJ.isEmpty()) {
                    mtu2.addRoute("0.0.0.0", 0);
                }
                if (!arrayList3.isEmpty()) {
                    for (g gVar4 : arrayList3) {
                        mtu2.addRoute((String) gVar4.f۶۷۶۱h, ((Number) gVar4.f۶۷۶۲i).intValue());
                    }
                } else if (!arrayListJ2.isEmpty()) {
                    mtu2.addRoute("::", 0);
                }
                for (g gVar5 : arrayListQ2) {
                    try {
                        mtu2.excludeRoute(AbstractC۰۰۴۸d.d(InetAddress.getByName((String) gVar5.f۶۷۶۱h), ((Number) gVar5.f۶۷۶۲i).intValue()));
                    } catch (Throwable th5) {
                        Y0.d.s(th5);
                    }
                }
            } else {
                ArrayList<g> arrayList4 = new ArrayList();
                for (Object obj3 : arrayListQ1) {
                    if (!p۰۷۱u2.g.z((CharSequence) ((g) obj3).f۶۷۶۱h, ':')) {
                        arrayList4.add(obj3);
                    }
                }
                ArrayList<g> arrayList5 = new ArrayList();
                for (Object obj4 : arrayListQ1) {
                    if (p۰۷۱u2.g.z((CharSequence) ((g) obj4).f۶۷۶۱h, ':')) {
                        arrayList5.add(obj4);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    for (g gVar6 : arrayList4) {
                        mtu2.addRoute((String) gVar6.f۶۷۶۱h, ((Number) gVar6.f۶۷۶۲i).intValue());
                    }
                } else if (!arrayListJ.isEmpty()) {
                    mtu2.addRoute("0.0.0.0", 0);
                }
                if (!arrayList5.isEmpty()) {
                    for (g gVar7 : arrayList5) {
                        mtu2.addRoute((String) gVar7.f۶۷۶۱h, ((Number) gVar7.f۶۷۶۲i).intValue());
                    }
                } else if (!arrayListJ2.isEmpty()) {
                    mtu2.addRoute("::", 0);
                }
            }
        } else {
            for (g gVar8 : arrayListQ0) {
                mtu2.addRoute((String) gVar8.f۶۷۶۱h, ((Number) gVar8.f۶۷۶۲i).intValue());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    mtu2.addDnsServer((String) it2.next());
                } catch (Throwable th6) {
                    Y0.d.s(th6);
                }
            }
        }
        if (H1.m.a().f۳۱۹۱E != 2) {
            mtu2.addDisallowedApplication(r8.getPackageName());
        }
        AbstractC۰۳۲۴z0.h(mtu2);
        ParcelFileDescriptor parcelFileDescriptorEstablish = mtu2.establish();
        if (parcelFileDescriptorEstablish == null) {
            throw new IllegalStateException("Could not establish the TUN interface".toString());
        }
        r8.f۳۹۹۳r = parcelFileDescriptorEstablish;
        return parcelFileDescriptorEstablish.getFd();
    }

    public void p(E e3, boolean z3) {
        T t3 = (T) this.f۱۲۳۰۶j;
        T t4 = (T) this.f۱۲۳۰۵i;
        if (z3) {
            t4.c(e3);
        } else if (t4.d(e3)) {
            return;
        }
        t3.c(e3);
    }

    public void q(int i3, h hVar, String str, Bundle bundle) {
        ((p۰۶۵t0.E) this.f۱۲۳۰۶j).c(i3, hVar, str, bundle);
    }

    public A r(List list) {
        InterfaceC۰۲۳۴i r3;
        Exception e3;
        try {
            int size = list.size();
            int i3 = 0;
            r3 = null;
            while (i3 < size) {
                try {
                    InterfaceC۰۲۳۴i r4 = (InterfaceC۰۲۳۴i) list.get(i3);
                    try {
                        r4.a((C۰۲۳۵j) this.f۱۲۳۰۶j);
                        i3++;
                        r3 = r4;
                    } catch (Exception e4) {
                        e3 = e4;
                        r3 = r4;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(((C۰۲۳۵j) this.f۱۲۳۰۶j).f۲۹۸۲a.b());
                        sb2.append(", composition=");
                        sb2.append(((C۰۲۳۵j) this.f۱۲۳۰۶j).c());
                        sb2.append(", selection=");
                        C۰۲۳۵j r5 = (C۰۲۳۵j) this.f۱۲۳۰۶j;
                        sb2.append((Object) I.g(p۰۳۶k0.c.u(r5.f۲۹۸۳b, r5.f۲۹۸۴c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        Z1.n.j0(list, sb, new C۰۰۲۶x(r3, 14, this), 60);
                        String string = sb.toString();
                        p۰۴۵m2.j.e(string, "StringBuilder().apply(builderAction).toString()");
                        throw new RuntimeException(string, e3);
                    }
                } catch (Exception e5) {
                    e3 = e5;
                }
            }
            C۰۲۳۵j r8 = (C۰۲۳۵j) this.f۱۲۳۰۶j;
            r8.getClass();
            C۰۰۳۴f r6 = new C۰۰۳۴f(r8.f۲۹۸۲a.toString(), null, 6);
            C۰۲۳۵j r9 = (C۰۲۳۵j) this.f۱۲۳۰۶j;
            long jU = p۰۳۶k0.c.u(r9.f۲۹۸۳b, r9.f۲۹۸۴c);
            I i4 = I.f(((A) this.f۱۲۳۰۵i).f۲۹۲۰b) ? null : new I(jU);
            A a3 = new A(r6, i4 != null ? i4.f۴۳۸a : p۰۳۶k0.c.u(I.d(jU), I.e(jU)), ((C۰۲۳۵j) this.f۱۲۳۰۶j).c());
            this.f۱۲۳۰۵i = a3;
            return a3;
        } catch (Exception e6) {
            r3 = null;
            e3 = e6;
        }
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public String readSystemSSHHostKey() {
        throw new UnsupportedOperationException("SSH host key not supported");
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public WIFIState readWIFIState() {
        return null;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void registerMyInterface(String str) {
        p۰۴۵m2.j.f(str, "name");
    }

    public void s(int i3) {
        new Handler(Looper.getMainLooper()).post(new V0.j(i3, 0, this));
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void sendNotification(Notification notification) {
        Object objS;
        Object objS2;
        p۰۴۵m2.j.f(notification, "notification");
        try {
            objS = notification.getTitle();
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        String str = (String) objS;
        try {
            objS2 = notification.getBody();
        } catch (Throwable th2) {
            objS2 = Y0.d.s(th2);
        }
        String str2 = (String) (objS2 instanceof Y1.i ? null : objS2);
        if ((str == null || p۰۷۱u2.g.H(str)) && (str2 == null || p۰۷۱u2.g.H(str2))) {
            return;
        }
        L l3 = L.f۳۵۲۶a;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        l3.b("SING-BOX", p۰۷۱u2.g.d0("Notification: " + str + " " + str2).toString());
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void startDefaultInterfaceMonitor(InterfaceUpdateListener interfaceUpdateListener) {
        Object objS;
        p۰۴۵m2.j.f(interfaceUpdateListener, "listener");
        ConnectivityManager connectivityManager = (ConnectivityManager) ((AbstractC۰۳۲۴z0) this.f۱۲۳۰۵i).getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            return;
        }
        J j3 = new J(connectivityManager);
        this.f۱۲۳۰۶j = j3;
        j3.c();
        j3.f۳۵۰۲b = interfaceUpdateListener;
        HandlerThread handlerThread = new HandlerThread("nl-default-iface-monitor");
        handlerThread.start();
        j3.f۳۵۰۳c = handlerThread;
        Handler handler = new Handler(handlerThread.getLooper());
        I1.I i3 = new I1.I(j3);
        j3.f۳۵۰۴d = i3;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                connectivityManager.registerDefaultNetworkCallback(i3, handler);
            } else {
                connectivityManager.registerDefaultNetworkCallback(i3);
            }
            objS = Y1.n.f۶۷۷۲a;
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            k.q("Default interface monitor unavailable: ", thA.getMessage(), L.f۳۵۲۶a, "SING-BOX");
        }
        j3.b();
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void startNeighborMonitor(NeighborUpdateListener neighborUpdateListener) {
        p۰۴۵m2.j.f(neighborUpdateListener, "listener");
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public String tailscaleHostname() {
        return "";
    }

    public String toString() {
        switch (this.f۱۲۳۰۴h) {
            case 13:
                return String.format("VersionTagsTuple<%s, %s>", (H2.c) this.f۱۲۳۰۵i, (Map) this.f۱۲۳۰۶j);
            case 17:
                return "Bounds{lower=" + ((W0.c) this.f۱۲۳۰۵i) + " upper=" + ((W0.c) this.f۱۲۳۰۶j) + "}";
            default:
                return super.toString();
        }
    }

    public boolean u(E e3, boolean z3) {
        boolean zD = ((T) this.f۱۲۳۰۵i).d(e3);
        if (z3) {
            return zD;
        }
        return zD || ((T) this.f۱۲۳۰۶j).d(e3);
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public boolean underNetworkExtension() {
        return false;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public boolean usePlatformAutoDetectInterfaceControl() {
        return true;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public boolean usePlatformBridge() {
        return false;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public boolean usePlatformShell() {
        return false;
    }

    public h v(int i3) {
        p۰۶۵t0.E e3 = (p۰۶۵t0.E) this.f۱۲۳۰۶j;
        Trace.beginSection("createAccessibilityNodeInfo");
        try {
            h hVarB = p۰۶۵t0.E.b(e3, i3);
            if (e3.f۱۱۰۵۵p && i3 == e3.f۱۱۰۵۳n) {
                e3.f۱۱۰۵۴o = hVarB;
            }
            return hVarB;
        } finally {
            Trace.endSection();
        }
    }

    public h y() {
        return v(((p۰۶۵t0.E) this.f۱۲۳۰۶j).f۱۱۰۵۳n);
    }

    @Override // p۰۸۵y1.d
    public void z(p۰۸۵y1.c cVar) {
        double dFloatValue;
        long jLongValue;
        int iIntValue;
        Object[] objArr = (Object[]) this.f۱۲۳۰۶j;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i3 = 0;
        while (i3 < length) {
            Object obj = objArr[i3];
            i3++;
            if (obj == null) {
                cVar.F(i3);
            } else if (obj instanceof byte[]) {
                cVar.D(i3, (byte[]) obj);
            } else {
                if (obj instanceof Float) {
                    dFloatValue = ((Number) obj).floatValue();
                } else if (obj instanceof Double) {
                    dFloatValue = ((Number) obj).doubleValue();
                } else {
                    if (obj instanceof Long) {
                        jLongValue = ((Number) obj).longValue();
                    } else {
                        if (obj instanceof Integer) {
                            iIntValue = ((Number) obj).intValue();
                        } else if (obj instanceof Short) {
                            iIntValue = ((Number) obj).shortValue();
                        } else if (obj instanceof Byte) {
                            iIntValue = ((Number) obj).byteValue();
                        } else if (obj instanceof String) {
                            cVar.p(i3, (String) obj);
                        } else {
                            if (!(obj instanceof Boolean)) {
                                throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i3 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                            }
                            jLongValue = ((Boolean) obj).booleanValue() ? 1L : 0L;
                        }
                        jLongValue = iIntValue;
                    }
                    cVar.s(i3, jLongValue);
                }
                cVar.u(dFloatValue, i3);
            }
        }
    }

    public s(C۰۱۵۵s r3) {
        this.f۱۲۳۰۴h = 3;
        this.f۱۲۳۰۶j = r3;
        this.f۱۲۳۰۵i = new r(r3);
    }

    public s(AbstractC۰۳۲۴z0 r3) {
        this.f۱۲۳۰۴h = 9;
        p۰۴۵m2.j.f(r3, "service");
        this.f۱۲۳۰۵i = r3;
    }

    public s(View view) {
        this.f۱۲۳۰۴h = 0;
        this.f۱۲۳۰۵i = view;
        Y1.e[] eVarArr = Y1.e.f۶۷۶۰h;
        this.f۱۲۳۰۶j = X.k.D(new M(11, this));
    }

    public /* synthetic */ s(Object obj, int i3, Object obj2) {
        this.f۱۲۳۰۴h = i3;
        this.f۱۲۳۰۵i = obj;
        this.f۱۲۳۰۶j = obj2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(String str) {
        this(str, (Object[]) null);
        this.f۱۲۳۰۴h = 29;
        p۰۴۵m2.j.f(str, "query");
    }

    public s(String str, C۰۳۴۵c1 r3) {
        this.f۱۲۳۰۴h = 11;
        p۰۴۵m2.j.f(str, "token");
        this.f۱۲۳۰۵i = r3;
        this.f۱۲۳۰۶j = str;
    }

    public s(String str, String str2) {
        this.f۱۲۳۰۴h = 14;
        if (str2 == null) {
            throw new NullPointerException("Suffix must be provided.");
        }
        this.f۱۲۳۰۵i = str;
        this.f۱۲۳۰۶j = str2;
    }

    public s(String str, Object[] objArr) {
        this.f۱۲۳۰۴h = 29;
        p۰۴۵m2.j.f(str, "query");
        this.f۱۲۳۰۵i = str;
        this.f۱۲۳۰۶j = objArr;
    }

    public s(E e3, H h3) {
        this.f۱۲۳۰۴h = 22;
        this.f۱۲۳۰۵i = e3;
        this.f۱۲۳۰۶j = C۰۱۸۱d.O(h3, H.X.f۲۷۲۶m);
    }

    public s(q qVar) {
        this.f۱۲۳۰۴h = 25;
        this.f۱۲۳۰۵i = qVar;
        this.f۱۲۳۰۶j = new LinkedHashMap();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(p۰۶۵t0.E e3) {
        this(26);
        this.f۱۲۳۰۴h = 26;
        this.f۱۲۳۰۶j = e3;
    }

    public s(String[] strArr, p۰۸۶y2.b bVar) {
        this.f۱۲۳۰۴h = 16;
        this.f۱۲۳۰۶j = bVar;
        this.f۱۲۳۰۴h = 16;
        p۰۴۵m2.j.f(strArr, "tables");
        this.f۱۲۳۰۵i = strArr;
    }

    @Override // io.nekohasekai.libbox.PlatformInterface
    public void clearDNSCache() {
    }
}
