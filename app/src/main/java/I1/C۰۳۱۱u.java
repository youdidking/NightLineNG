package I1;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.CommandClientOptions;
import io.nekohasekai.libbox.CommandServer;
import io.nekohasekai.libbox.Libbox;
import io.nekohasekai.libbox.OverrideOptions;
import io.nekohasekai.libbox.SetupOptions;
import java.io.File;
import libv2ray.CoreCallbackHandler;
import org.json.JSONArray;
import org.json.JSONObject;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: I1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۱۱u implements CoreCallbackHandler {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static CommandServer f۳۹۳۷j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static CommandClient f۳۹۳۸k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f۳۹۳۹l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile boolean f۳۹۴۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile p۰۸۷z.s f۳۹۴۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile p۰۴۱l2.e f۳۹۴۲o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C۰۳۱۱u f۳۹۳۵h = new C۰۳۱۱u();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C۰۳۱۱u f۳۹۳۶i = new C۰۳۱۱u();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C۰۳۱۱u f۳۹۴۳p = new C۰۳۱۱u();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C۰۳۱۱u f۳۹۴۴q = new C۰۳۱۱u();

    public static final int a(Context context) {
        Object objS;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
            return 0;
        }
        int i3 = 0;
        for (Network network : connectivityManager.getAllNetworks()) {
            try {
                objS = connectivityManager.getNetworkCapabilities(network);
            } catch (Throwable th) {
                objS = Y0.d.s(th);
            }
            if (objS instanceof Y1.i) {
                objS = null;
            }
            NetworkCapabilities networkCapabilities = (NetworkCapabilities) objS;
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                int i4 = networkCapabilities.hasTransport(1) ? 1 : networkCapabilities.hasTransport(0) ? 2 : 3;
                if (!networkCapabilities.hasTransport(4)) {
                    return i4;
                }
                if (i3 == 0) {
                    i3 = i4;
                }
            }
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String b(String str) {
        String strH;
        try {
            Libbox.checkConfig(str);
            return str;
        } catch (Exception e3) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dns");
                int i3 = 0;
                if (jSONObjectOptJSONObject != null) {
                    if (!jSONObjectOptJSONObject.has("fakeip")) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("servers");
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            int i4 = 0;
                            while (true) {
                                if (i4 < length) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i4);
                                    if (jSONObjectOptJSONObject2 != null) {
                                        String strOptString = jSONObjectOptJSONObject2.optString("type");
                                        p۰۴۵m2.j.e(strOptString, "optString(...)");
                                        if (p۰۷۱u2.g.H(strOptString)) {
                                        }
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                    strH = C1.H(str);
                    if (!p۰۴۵m2.j.a(strH, str)) {
                        throw new IllegalStateException(d(e3), e3);
                    }
                    try {
                        Libbox.checkConfig(strH);
                        L.f۳۵۲۶a.b("SING-BOX", "Imported config was in the legacy format; upgraded in memory to the current sing-box format");
                        return strH;
                    } catch (Exception e4) {
                        L.f۳۵۲۶a.b("SING-BOX", "Config migration attempted but the core still rejects it");
                        throw new IllegalStateException(d(e4), e4);
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("outbounds");
                if (jSONArrayOptJSONArray2 != null) {
                    int length2 = jSONArrayOptJSONArray2.length();
                    while (true) {
                        if (i3 < length2) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i3);
                            String strOptString2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("type") : null;
                            if (p۰۴۵m2.j.a(strOptString2, "dns") || p۰۴۵m2.j.a(strOptString2, "block")) {
                                break;
                            }
                            i3++;
                        }
                    }
                    strH = C1.H(str);
                    if (!p۰۴۵m2.j.a(strH, str)) {
                        throw new IllegalStateException(d(e3), e3);
                    }
                    Libbox.checkConfig(strH);
                    L.f۳۵۲۶a.b("SING-BOX", "Imported config was in the legacy format; upgraded in memory to the current sing-box format");
                    return strH;
                }
            } catch (Exception unused) {
            }
            throw new IllegalStateException(d(e3), e3);
        }
    }

    public static String d(Exception exc) {
        String message = exc.getMessage();
        String string = message != null ? p۰۷۱u2.g.d0(message).toString() : null;
        if (string == null) {
            string = "";
        }
        return p۰۷۱u2.g.H(string) ? "sing-box rejected the config" : "sing-box rejected the config: ".concat(string);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object c(C۰۲۶۵e0 r6, c2.d dVar) {
        C۰۲۵۹c0 r3;
        if (dVar instanceof C۰۲۵۹c0) {
            r3 = (C۰۲۵۹c0) dVar;
            int i3 = r3.f۳۶۸۱j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۳۶۸۱j = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۲۵۹c0(this, dVar);
            }
        } else {
            r3 = new C۰۲۵۹c0(this, dVar);
        }
        Object objZ = r3.f۳۶۷۹h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۳۶۸۱j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            C۰۲۶۲d0 r4 = new C۰۲۶۲d0(r6, null);
            r3.f۳۶۸۱j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, r4, r3);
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

    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x007a A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:14:0x002c, B:37:0x0087, B:40:0x008c, B:21:0x0040, B:31:0x0074, B:34:0x007a, B:28:0x0064), top: B:49:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    public Object e(Context context, c2.d dVar) throws Throwable {
        C۰۳۰۵s r3;
        Object objS;
        final int i3;
        int i4;
        String str;
        Object objE;
        if (dVar instanceof C۰۳۰۵s) {
            r3 = (C۰۳۰۵s) dVar;
            int i5 = r3.f۳۹۰۵k;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                r3.f۳۹۰۵k = i5 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۳۰۵s(this, dVar);
            }
        } else {
            r3 = new C۰۳۰۵s(this, dVar);
        }
        Object objZ = r3.f۳۹۰۳i;
        Object obj = p۰۱۱d2.a.f۸۰۵۰h;
        int i6 = r3.f۳۹۰۵k;
        try {
            if (i6 != 0) {
                if (i6 == 1) {
                    Y0.d.T(objZ);
                } else {
                    if (i6 == 2) {
                        int i7 = r3.f۳۹۰۲h;
                        Y0.d.T(objZ);
                        i4 = i7;
                        str = (String) objZ;
                        if (str == null) {
                            objS = null;
                            i3 = i4;
                        } else {
                            X0 x3 = X0.f۳۶۳۵a;
                            r3.f۳۹۰۲h = i4;
                            r3.f۳۹۰۵k = 3;
                            objE = x3.e(str, r3);
                            context = i4;
                            if (objE == obj) {
                                return obj;
                            }
                        }
                        final C0 c3 = (C0) (objS instanceof Y1.i ? null : objS);
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        H1.m.e(new p۰۴۱l2.c() { // from class: I1.r
                            /* JADX WARN: Code duplicated, block: B:10:0x001b  */
                            @Override // p۰۴۱l2.c
                            public final Object i(Object obj2) {
                                String str2;
                                String str3;
                                String str4;
                                H1.o oVar = (H1.o) obj2;
                                p۰۴۵m2.j.f(oVar, "state");
                                C0 c4 = c3;
                                if (c4 == null) {
                                    str2 = oVar.f۳۲۳۹n;
                                } else {
                                    str2 = c4.f۳۴۲۱g;
                                    if (str2 == null) {
                                        str2 = c4.f۳۴۲۰f;
                                    }
                                    if (str2 == null) {
                                        str2 = oVar.f۳۲۳۹n;
                                    }
                                }
                                String str5 = str2;
                                if (c4 == null || (str3 = c4.f۳۴۲۲h) == null) {
                                    str3 = oVar.f۳۲۴۱o;
                                }
                                String str6 = str3;
                                if (c4 == null || (str4 = c4.f۳۴۱۵a) == null) {
                                    str4 = oVar.f۳۲۴۳p;
                                }
                                return H1.o.a(oVar, false, false, null, null, null, null, 0L, 0, 0, 0, null, null, 0L, str5, str6, str4, c4 != null ? c4.f۳۴۲۳i : oVar.f۳۲۴۴q, i3, jCurrentTimeMillis, 0, null, false, 0, null, null, null, false, 0, false, false, 0, null, null, null, false, false, false, 0, 0, false, 0, 0, null, false, false, false, false, null, 0, false, false, false, 0, null, false, false, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, -516097, -1, 16383);
                            }
                        });
                        return Y1.n.f۶۷۷۲a;
                    }
                    if (i6 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i8 = r3.f۳۹۰۲h;
                    Y0.d.T(objZ);
                    objE = ((Y1.j) objZ).f۶۷۶۴h;
                    context = i8;
                }
                if (objE instanceof Y1.i) {
                    objE = null;
                }
                objS = (C0) objE;
                i3 = context;
                final C0 c4 = (C0) (objS instanceof Y1.i ? null : objS);
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                H1.m.e(new p۰۴۱l2.c() { // from class: I1.r
                    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
                    @Override // p۰۴۱l2.c
                    public final Object i(Object obj2) {
                        String str2;
                        String str3;
                        String str4;
                        H1.o oVar = (H1.o) obj2;
                        p۰۴۵m2.j.f(oVar, "state");
                        C0 c5 = c4;
                        if (c5 == null) {
                            str2 = oVar.f۳۲۳۹n;
                        } else {
                            str2 = c5.f۳۴۲۱g;
                            if (str2 == null) {
                                str2 = c5.f۳۴۲۰f;
                            }
                            if (str2 == null) {
                                str2 = oVar.f۳۲۳۹n;
                            }
                        }
                        String str5 = str2;
                        if (c5 == null || (str3 = c5.f۳۴۲۲h) == null) {
                            str3 = oVar.f۳۲۴۱o;
                        }
                        String str6 = str3;
                        if (c5 == null || (str4 = c5.f۳۴۱۵a) == null) {
                            str4 = oVar.f۳۲۴۳p;
                        }
                        return H1.o.a(oVar, false, false, null, null, null, null, 0L, 0, 0, 0, null, null, 0L, str5, str6, str4, c5 != null ? c5.f۳۴۲۳i : oVar.f۳۲۴۴q, i3, jCurrentTimeMillis2, 0, null, false, 0, null, null, null, false, 0, false, false, 0, null, null, null, false, false, false, 0, 0, false, 0, 0, null, false, false, false, false, null, 0, false, false, false, 0, null, false, false, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, -516097, -1, 16383);
                    }
                });
                return Y1.n.f۶۷۷۲a;
            }
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            C۰۳۰۸t r4 = new C۰۳۰۸t(context, null);
            r3.getClass();
            r3.f۳۹۰۵k = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, r4, r3);
            if (objZ == obj) {
                return obj;
            }
            int iIntValue = ((Number) objZ).intValue();
            X0 x4 = X0.f۳۶۳۵a;
            r3.getClass();
            r3.f۳۹۰۲h = iIntValue;
            r3.f۳۹۰۵k = 2;
            objZ = x4.m(r3);
            i4 = iIntValue;
            if (objZ == obj) {
                return obj;
            }
            str = (String) objZ;
            if (str == null) {
                objS = null;
                i3 = i4;
            } else {
                X0 x5 = X0.f۳۶۳۵a;
                r3.f۳۹۰۲h = i4;
                r3.f۳۹۰۵k = 3;
                objE = x5.e(str, r3);
                context = i4;
                if (objE == obj) {
                    return obj;
                }
                if (objE instanceof Y1.i) {
                    objE = null;
                }
                objS = (C0) objE;
                i3 = context;
            }
        } catch (Throwable th) {
            objS = Y0.d.s(th);
            i3 = context;
        }
        final C0 c5 = (C0) (objS instanceof Y1.i ? null : objS);
        final long jCurrentTimeMillis3 = System.currentTimeMillis();
        H1.m.e(new p۰۴۱l2.c() { // from class: I1.r
            /* JADX WARN: Code duplicated, block: B:10:0x001b  */
            @Override // p۰۴۱l2.c
            public final Object i(Object obj2) {
                String str2;
                String str3;
                String str4;
                H1.o oVar = (H1.o) obj2;
                p۰۴۵m2.j.f(oVar, "state");
                C0 c6 = c5;
                if (c6 == null) {
                    str2 = oVar.f۳۲۳۹n;
                } else {
                    str2 = c6.f۳۴۲۱g;
                    if (str2 == null) {
                        str2 = c6.f۳۴۲۰f;
                    }
                    if (str2 == null) {
                        str2 = oVar.f۳۲۳۹n;
                    }
                }
                String str5 = str2;
                if (c6 == null || (str3 = c6.f۳۴۲۲h) == null) {
                    str3 = oVar.f۳۲۴۱o;
                }
                String str6 = str3;
                if (c6 == null || (str4 = c6.f۳۴۱۵a) == null) {
                    str4 = oVar.f۳۲۴۳p;
                }
                return H1.o.a(oVar, false, false, null, null, null, null, 0L, 0, 0, 0, null, null, 0L, str5, str6, str4, c6 != null ? c6.f۳۴۲۳i : oVar.f۳۲۴۴q, i3, jCurrentTimeMillis3, 0, null, false, 0, null, null, null, false, 0, false, false, 0, null, null, null, false, false, false, 0, 0, false, 0, 0, null, false, false, false, false, null, 0, false, false, false, 0, null, false, false, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, -516097, -1, 16383);
            }
        });
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object f(String str, String str2, C۰۲۵۲a r8, c2.d dVar) {
        M1 m3;
        if (dVar instanceof M1) {
            m3 = (M1) dVar;
            int i3 = m3.f۳۵۴۱j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                m3.f۳۵۴۱j = i3 - Integer.MIN_VALUE;
            } else {
                m3 = new M1(this, dVar);
            }
        } else {
            m3 = new M1(this, dVar);
        }
        Object objZ = m3.f۳۵۳۹h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = m3.f۳۵۴۱j;
        if (i4 == 0) {
            Y0.d.T(objZ);
            D2.c cVar = p۰۷۸w2.F.f۱۱۶۷۷b;
            O1 o3 = new O1(str, str2, r8, null);
            m3.f۳۵۴۱j = 1;
            objZ = AbstractC۰۸۸۳z.z(cVar, o3, m3);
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

    public void g(AbstractC۰۳۲۴z0 r9, String str) {
        Object objS;
        Object objS2 = Y1.n.f۶۷۷۲a;
        p۰۴۵m2.j.f(r9, "service");
        try {
            System.loadLibrary("box");
            objS = objS2;
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("libbox.so failed to load: ", thA.getMessage(), L.f۳۵۲۶a, "SING-BOX");
        }
        if (!f۳۹۴۰m) {
            File file = new File(r9.getFilesDir(), "singbox");
            file.mkdirs();
            File file2 = new File(file, "working");
            file2.mkdirs();
            SetupOptions setupOptions = new SetupOptions();
            setupOptions.setBasePath(file.getAbsolutePath());
            setupOptions.setWorkingPath(file2.getAbsolutePath());
            setupOptions.setTempPath(r9.getCacheDir().getAbsolutePath());
            setupOptions.setFixAndroidStack(true);
            setupOptions.setLogMaxLines(300L);
            Libbox.setup(setupOptions);
            f۳۹۴۰m = true;
        }
        L.f۳۵۲۶a.b("SING-BOX", "Core version: " + Libbox.version());
        String strB = b(str);
        f۳۹۳۹l = strB;
        B.X x3 = new B.X(r9);
        p۰۸۷z.s sVar = new p۰۸۷z.s(r9);
        f۳۹۴۱n = sVar;
        CommandServer commandServer = new CommandServer(x3, sVar);
        f۳۹۳۷j = commandServer;
        commandServer.start();
        commandServer.startOrReloadService(strB, new OverrideOptions());
        try {
            CommandClient commandClient = f۳۹۳۸k;
            if (commandClient != null) {
                commandClient.disconnect();
            }
            CommandClientOptions commandClientOptions = new CommandClientOptions();
            commandClientOptions.addCommand(1);
            commandClientOptions.setStatusInterval(1000000000L);
            CommandClient commandClientNewCommandClient = Libbox.newCommandClient(new B.X(this), commandClientOptions);
            f۳۹۳۸k = commandClientNewCommandClient;
            commandClientNewCommandClient.connect();
        } catch (Throwable th2) {
            objS2 = Y0.d.s(th2);
        }
        Throwable thA2 = Y1.j.a(objS2);
        if (thA2 != null) {
            A.k.q("Traffic status unavailable: ", thA2.getMessage(), L.f۳۵۲۶a, "SING-BOX");
        }
    }

    @Override // libv2ray.CoreCallbackHandler
    public long onEmitStatus(long j3, String str) {
        if (str == null || p۰۷۱u2.g.H(str)) {
            return 0L;
        }
        L.f۳۵۲۶a.b("XRAY", str);
        return 0L;
    }

    @Override // libv2ray.CoreCallbackHandler
    public long shutdown() {
        return 0L;
    }

    @Override // libv2ray.CoreCallbackHandler
    public long startup() {
        return 0L;
    }
}
