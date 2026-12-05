package I1;

import G0.C۰۱۶۲b;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import libv2ray.CoreController;
import libv2ray.Libv2ray;
import org.json.JSONException;
import org.json.JSONObject;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class V1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Context f۳۶۱۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile CoreController f۳۶۱۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f۳۶۱۷g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile p۰۴۱l2.c f۳۶۱۹i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V1 f۳۶۱۱a = new V1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f۳۶۱۲b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B.X f۳۶۱۳c = new B.X(7);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B2.e f۳۶۱۴d = AbstractC۰۸۸۳z.a(X.k.I(AbstractC۰۸۸۳z.b(), p۰۷۸w2.F.f۱۱۶۷۷b));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicBoolean f۳۶۱۸h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۳۱۱u f۳۶۲۰j = new C۰۳۱۱u();

    public static void b() {
        Object objS;
        AtomicBoolean atomicBoolean = f۳۶۱۸h;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            System.loadLibrary("gojni");
            objS = Y1.n.f۶۷۷۲a;
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (!(objS instanceof Y1.i)) {
            atomicBoolean.set(true);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("libgojni.so failed to load: ", thA.getMessage(), L.f۳۵۲۶a, "XRAY");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0036  */
    public static File c(Context context) throws IllegalAccessException, IOException, InvocationTargetException {
        File fileG;
        InputStream fileInputStream;
        File dir = context.getDir("assets", 0);
        for (String str : Z1.o.S("geoip.dat", "geosite.dat")) {
            File file = new File(dir, str);
            C۰۲۹۱n r4 = C۰۲۹۱n.f۳۸۳۸a;
            p۰۴۵m2.j.f(str, "fileName");
            C۰۲۶۴e r5 = C۰۲۹۱n.b(str);
            if (r5 == null) {
                fileG = null;
            } else {
                if (r5.f۳۶۹۲c != EnumC۰۲۷۰g.f۳۷۱۵h) {
                    fileG = null;
                } else {
                    fileG = C۰۲۹۱n.g(C۰۲۹۱n.h(context), r5);
                }
            }
            if (fileG != null) {
                if (!file.exists() || file.length() != fileG.length()) {
                    fileInputStream = new FileInputStream(fileG);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            Y0.d.p(fileInputStream, fileOutputStream, 8192);
                            X.d.q(fileOutputStream, null);
                            X.d.q(fileInputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                X.d.q(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            X.d.q(fileInputStream, th3);
                            throw th4;
                        }
                    }
                }
            } else if (!file.exists() || file.length() == 0) {
                fileInputStream = context.getAssets().open(str);
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        p۰۴۵m2.j.c(fileInputStream);
                        Y0.d.p(fileInputStream, fileOutputStream2, 8192);
                        X.d.q(fileOutputStream2, null);
                        X.d.q(fileInputStream, null);
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            X.d.q(fileOutputStream2, th5);
                            throw th6;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        X.d.q(fileInputStream, th7);
                        throw th8;
                    }
                }
            }
        }
        p۰۴۵m2.j.c(dir);
        return dir;
    }

    public static boolean d() {
        Object objS;
        CoreController coreController = f۳۶۱۶f;
        if (coreController == null) {
            return false;
        }
        try {
            objS = Boolean.valueOf(coreController.getIsRunning());
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        Object obj = Boolean.FALSE;
        if (objS instanceof Y1.i) {
            objS = obj;
        }
        return ((Boolean) objS).booleanValue();
    }

    public static boolean e() {
        Object objS;
        boolean z3;
        try {
            File file = new File("/proc/self/maps");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), p۰۷۱u2.a.f۱۱۶۰۰a), 8192);
            try {
                Iterator it = ((p۰۶۷t2.a) p۰۶۷t2.h.l(new Z1.u(1, bufferedReader))).iterator();
                while (true) {
                    z3 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    if (p۰۷۱u2.g.y((String) it.next(), "libbox.so", false)) {
                        z3 = true;
                        break;
                    }
                }
                X.d.q(bufferedReader, null);
                objS = Boolean.valueOf(z3);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objS = Y0.d.s(th3);
        }
        Object obj = Boolean.FALSE;
        if (objS instanceof Y1.i) {
            objS = obj;
        }
        return ((Boolean) objS).booleanValue();
    }

    public static String f() {
        Object objS;
        Object objS2;
        Runtime runtime = Runtime.getRuntime();
        StringBuilder sb = new StringBuilder("process=");
        try {
            byte[] bArrS = p۰۳۴j2.k.S(new File("/proc/self/cmdline"));
            int length = bArrS.length;
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (bArrS[length2] == 0) {
                    break;
                }
                length2++;
            }
            if (length2 < 0) {
                length2 = bArrS.length;
            }
            String str = new String(bArrS, 0, length2, p۰۷۱u2.a.f۱۱۶۰۰a);
            boolean z3 = !p۰۷۱u2.g.H(str);
            objS = str;
            if (!z3) {
                objS = null;
            }
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        String str2 = (String) (objS instanceof Y1.i ? null : objS);
        if (str2 == null) {
            str2 = "?";
        }
        sb.append(str2);
        sb.append(" heapUsedMB=");
        sb.append(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf((runtime.totalMemory() - runtime.freeMemory()) / 1048576.0d)}, 1)));
        sb.append(" heapMaxMB=");
        sb.append(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(runtime.maxMemory() / 1048576.0d)}, 1)));
        sb.append(" nativeAllocMB=");
        sb.append(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(Debug.getNativeHeapAllocatedSize() / 1048576.0d)}, 1)));
        Context context = f۳۶۱۵e;
        if (context != null) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                try {
                    activityManager.getMemoryInfo(memoryInfo);
                    objS2 = Y1.n.f۶۷۷۲a;
                } catch (Throwable th2) {
                    objS2 = Y0.d.s(th2);
                }
                if (!(objS2 instanceof Y1.i)) {
                    sb.append(" availMemMB=");
                    sb.append(String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(memoryInfo.availMem / 1048576.0d)}, 1)));
                    sb.append(" lowMemory=");
                    sb.append(memoryInfo.lowMemory);
                }
            }
        }
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static void i(String str) {
        try {
            p۰۴۱l2.c cVar = f۳۶۱۹i;
            if (cVar != null) {
                cVar.i(str);
            }
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        L.f۳۵۲۶a.b("XRAY", str);
    }

    public final CoreController a() {
        Object objS;
        CoreController coreController = f۳۶۱۶f;
        if (coreController != null) {
            return coreController;
        }
        b();
        synchronized (this) {
            try {
                CoreController coreController2 = f۳۶۱۶f;
                if (coreController2 != null) {
                    return coreController2;
                }
                CoreController coreControllerNewCoreController = Libv2ray.newCoreController(f۳۶۲۰j);
                if (Build.VERSION.SDK_INT >= 29 && !f۳۶۱۷g) {
                    try {
                        coreControllerNewCoreController.registerProcessFinder(new C۰۱۶۲b(f۳۶۱۵e, (byte) 0));
                        objS = Y1.n.f۶۷۷۲a;
                    } catch (Throwable th) {
                        objS = Y0.d.s(th);
                    }
                    if (!(objS instanceof Y1.i)) {
                        f۳۶۱۷g = true;
                    }
                    Throwable thA = Y1.j.a(objS);
                    if (thA != null) {
                        L.f۳۵۲۶a.b("XRAY", "ProcessFinder registration failed: " + thA.getMessage());
                    }
                }
                f۳۶۱۶f = coreControllerNewCoreController;
                p۰۴۵m2.j.c(coreControllerNewCoreController);
                return coreControllerNewCoreController;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final T1 g(String str) {
        p۰۴۵m2.j.f(str, "config");
        if (d()) {
            return new R1("Xray core is already running");
        }
        AtomicReference atomicReference = (AtomicReference) f۳۶۱۳c.f۲۳۱h;
        F f3 = F.f۳۴۵۶h;
        F f4 = F.f۳۴۵۷i;
        while (!atomicReference.compareAndSet(f3, f4)) {
            if (atomicReference.get() != f3) {
                return new R1("Xray core start is already in progress");
            }
        }
        return h(str);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    public final T1 h(String str) throws JSONException {
        String strG;
        Context context = f۳۶۱۵e;
        File file = context != null ? new File(context.getFilesDir(), "xray-core.log") : null;
        if (file != null) {
            String absolutePath = file.getAbsolutePath();
            p۰۴۵m2.j.e(absolutePath, "getAbsolutePath(...)");
            p۰۴۵m2.j.f(str, "configJson");
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("log");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    jSONObject.put("log", jSONObjectOptJSONObject);
                }
                String strOptString = jSONObjectOptJSONObject.optString("error", "");
                p۰۴۵m2.j.c(strOptString);
                if (!(!p۰۷۱u2.g.H(strOptString))) {
                    jSONObjectOptJSONObject.put("error", absolutePath);
                    str = jSONObject.toString();
                    p۰۴۵m2.j.e(str, "toString(...)");
                }
            } catch (Exception unused) {
            }
        }
        try {
            i("core-start:entered");
            L l3 = L.f۳۵۲۶a;
            l3.b("XRAY", "core-start memory: ".concat(f()));
            CoreController coreControllerA = a();
            i("core-start:controller-ready");
            l3.b("XRAY", "core-start: libbox.so mapped in this process = " + e() + " (expected false after the v18 fix)");
            i("core-start:startloop-entered");
            coreControllerA.startLoop(str, 0);
            i("core-start:startloop-returned");
            if (coreControllerA.getIsRunning()) {
                AtomicReference atomicReference = (AtomicReference) f۳۶۱۳c.f۲۳۱h;
                F f3 = F.f۳۴۵۷i;
                F f4 = F.f۳۴۵۸j;
                while (!atomicReference.compareAndSet(f3, f4) && atomicReference.get() == f3) {
                }
                return S1.f۳۵۸۷a;
            }
            AtomicReference atomicReference2 = (AtomicReference) f۳۶۱۳c.f۲۳۱h;
            F f5 = F.f۳۴۵۷i;
            F f6 = F.f۳۴۵۶h;
            while (!atomicReference2.compareAndSet(f5, f6) && atomicReference2.get() == f5) {
            }
            return new R1("Core failed to start");
        } catch (Throwable th) {
            AtomicReference atomicReference3 = (AtomicReference) f۳۶۱۳c.f۲۳۱h;
            F f7 = F.f۳۴۵۷i;
            F f8 = F.f۳۴۵۶h;
            while (!atomicReference3.compareAndSet(f7, f8) && atomicReference3.get() == f7) {
            }
            String message = th.getMessage();
            if (message == null) {
                strG = A.k.g("Core failed to start (", th.getClass().getSimpleName(), ")");
            } else {
                strG = p۰۷۱u2.g.H(message) ^ true ? message : null;
                if (strG == null) {
                    strG = A.k.g("Core failed to start (", th.getClass().getSimpleName(), ")");
                }
            }
            return new R1(strG);
        }
    }
}
