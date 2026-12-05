package I1;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Process f۳۶۴۴b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile CountDownLatch f۳۶۴۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f۳۶۴۷e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z f۳۶۴۳a = new Z();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f۳۶۴۵c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p۰۷۱u2.e f۳۶۴۸f = new p۰۷۱u2.e("[A-Za-z0-9+/=_-]{40,}");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p۰۷۱u2.e f۳۶۴۹g = new p۰۷۱u2.e("(?i)(private_key|access_token|authorization)(\\s*[:=]\\s*)\\S+");

    public static void a(Process process) {
        long jCurrentTimeMillis;
        try {
            process.destroy();
            while (true) {
                try {
                    process.exitValue();
                    break;
                } catch (IllegalThreadStateException unused) {
                    if (System.currentTimeMillis() >= jCurrentTimeMillis) {
                        break;
                    }
                    try {
                        Thread.sleep(50L);
                    } catch (Throwable th) {
                        Y0.d.s(th);
                    }
                }
            }
        } catch (Throwable th2) {
            Y0.d.s(th2);
        }
        jCurrentTimeMillis = System.currentTimeMillis() + ((long) 1500);
        try {
            process.exitValue();
        } catch (IllegalThreadStateException unused2) {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    process.destroyForcibly();
                } catch (Throwable th3) {
                    Y0.d.s(th3);
                }
            }
        }
    }

    public static void b(Process process) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        f۳۶۴۶d = countDownLatch;
        Thread thread = new Thread(new Y(process, countDownLatch, 0));
        thread.setDaemon(true);
        thread.setName("usque-output");
        thread.start();
    }

    public static void c(Process process) {
        List<String> listW0;
        Object objS;
        String strE;
        List listW1;
        try {
            CountDownLatch countDownLatch = f۳۶۴۶d;
            if (countDownLatch != null) {
                countDownLatch.await(1500L, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        ArrayList arrayList = f۳۶۴۵c;
        synchronized (arrayList) {
            listW0 = Z1.n.w0(60, arrayList);
        }
        if (!listW0.isEmpty()) {
            for (String str : listW0) {
                if (p۰۷۱u2.g.y(str, "failed to parse private key", true) || p۰۷۱u2.g.y(str, "Failed to get private key", true)) {
                    f۳۶۴۷e = true;
                    break;
                }
            }
        }
        try {
            objS = Integer.valueOf(process.exitValue());
        } catch (Throwable th2) {
            objS = Y0.d.s(th2);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        Integer num = (Integer) objS;
        L l3 = L.f۳۵۲۶a;
        if (num == null || (strE = A.k.e(num.intValue(), " (exit code ", ")")) == null) {
            strE = "";
        }
        l3.b("MASQUE", "usque exited before becoming ready" + strE + "; last output:");
        ArrayList arrayList2 = f۳۶۴۵c;
        synchronized (arrayList2) {
            listW1 = Z1.n.w0(10, arrayList2);
        }
        Iterator it = listW1.iterator();
        while (it.hasNext()) {
            A.k.q("usque| ", (String) it.next(), L.f۳۵۲۶a, "MASQUE");
        }
    }

    public static boolean d() {
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress("127.0.0.1", 11080), 300);
                X.d.q(socket, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(socket, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static void f() {
        Process process = f۳۶۴۴b;
        if (process == null) {
            return;
        }
        f۳۶۴۴b = null;
        a(process);
        L.f۳۵۲۶a.b("MASQUE", "usque stopped");
    }

    public final synchronized boolean e(Context context, C۰۲۹۰m1 r24, C۰۲۶۵e0 r25) {
        String str;
        List<String> listW0;
        boolean z3;
        String strH;
        try {
            p۰۴۵m2.j.f(context, "context");
            p۰۴۵m2.j.f(r24, "server");
            p۰۴۵m2.j.f(r25, "settings");
            f();
            f۳۶۴۷e = false;
            try {
                String str2 = r24.f۳۷۶۴A;
                if (str2 != null) {
                    if (!(!p۰۷۱u2.g.H(str2))) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        JSONObject jSONObject = new JSONObject(str2);
                        String strOptString = jSONObject.optString("private_key");
                        p۰۴۵m2.j.c(strOptString);
                        String str3 = p۰۷۱u2.g.H(strOptString) ^ true ? strOptString : null;
                        if (str3 != null && (strH = X.h(str3)) != null && !strH.equals(str3)) {
                            jSONObject.put("private_key", strH);
                            L.f۳۵۲۶a.b("MASQUE", "Stored MASQUE key re-encoded (curve id restored)");
                        }
                        String str4 = r24.f۳۷۹۵d;
                        boolean z4 = p۰۷۱u2.g.z(str4, ':');
                        if (z4) {
                            jSONObject.put("endpoint_v6", str4);
                            str = "endpoint_h2_v6";
                        } else {
                            jSONObject.put("endpoint_v4", str4);
                            str = "endpoint_h2_v4";
                        }
                        jSONObject.put(str, str4);
                        File file = new File(context.getFilesDir(), "usque");
                        file.mkdirs();
                        File file2 = new File(file, r24.f۳۷۸۹a + ".json");
                        String string = jSONObject.toString();
                        p۰۴۵m2.j.e(string, "toString(...)");
                        p۰۳۴j2.k.U(file2, string);
                        File file3 = new File(context.getApplicationInfo().nativeLibraryDir, "libusque.so");
                        if (!file3.exists()) {
                            L.f۳۵۲۶a.b("MASQUE", "usque binary missing for this device");
                            return false;
                        }
                        String absolutePath = file3.getAbsolutePath();
                        String absolutePath2 = file2.getAbsolutePath();
                        String strValueOf = String.valueOf(r24.f۳۷۹۷e);
                        int i3 = r25.f۳۷۰۳h;
                        if (i3 < 1) {
                            i3 = 1;
                        }
                        String str5 = i3 + "s";
                        int i4 = r25.f۳۷۰۲g;
                        if (i4 <= 0) {
                            i4 = 1280;
                        }
                        ArrayList arrayListT = Z1.o.T(absolutePath, "-c", absolutePath2, "socks", "-b", "127.0.0.1", "-p", "11080", "-P", strValueOf, "-k", str5, "-m", String.valueOf(i4));
                        if (!p۰۷۱u2.g.H(r25.f۳۶۹۹d)) {
                            Z1.t.Y(arrayListT, Z1.o.S("-s", r25.f۳۶۹۹d));
                        }
                        Iterator it = r25.f۳۷۰۰e.f۳۵۹۴h.iterator();
                        while (it.hasNext()) {
                            Z1.t.Y(arrayListT, Z1.o.S("-d", (String) it.next()));
                        }
                        if (r25.f۳۶۹۶a == EnumC۰۲۶۸f0.f۳۷۰۹i) {
                            arrayListT.add("--http2");
                        }
                        if (z4) {
                            arrayListT.add("-6");
                        }
                        if (!r25.f۳۷۰۱f) {
                            arrayListT.add("-S");
                        }
                        ArrayList arrayList = f۳۶۴۵c;
                        synchronized (arrayList) {
                            arrayList.clear();
                        }
                        L l3 = L.f۳۵۲۶a;
                        l3.b("MASQUE", "usque argv: " + Z1.n.k0(arrayListT, " ", null, null, null, 62));
                        Process processStart = new ProcessBuilder(arrayListT).directory(file).redirectErrorStream(true).start();
                        f۳۶۴۴b = processStart;
                        p۰۴۵m2.j.c(processStart);
                        b(processStart);
                        l3.b("MASQUE", "usque started for " + r24.f۳۷۹۱b);
                        long jCurrentTimeMillis = System.currentTimeMillis() + 15000;
                        while (System.currentTimeMillis() < jCurrentTimeMillis) {
                            try {
                                processStart.exitValue();
                                z3 = false;
                            } catch (IllegalThreadStateException unused) {
                                z3 = true;
                            }
                            if (!z3) {
                                c(processStart);
                                f();
                                return false;
                            }
                            if (d()) {
                                return true;
                            }
                            Thread.sleep(200L);
                        }
                        L.f۳۵۲۶a.b("MASQUE", "usque did not become ready in time; last output:");
                        ArrayList arrayList2 = f۳۶۴۵c;
                        synchronized (arrayList2) {
                            listW0 = Z1.n.w0(10, arrayList2);
                        }
                        for (String str6 : listW0) {
                            L.f۳۵۲۶a.b("MASQUE", "usque| " + str6);
                        }
                        f();
                        return false;
                    }
                }
                return false;
            } catch (Exception e3) {
                L.f۳۵۲۶a.b("MASQUE", "usque start failed: " + e3.getMessage());
                f();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
