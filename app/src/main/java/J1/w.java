package J1;

import I1.C۰۲۹۱n;
import I1.C۰۳۱۷w;
import I1.L;
import I1.Y;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.io.File;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile Process f۴۲۱۳d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile p۰۴۱l2.a f۴۲۱۵f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile CountDownLatch f۴۲۱۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f۴۲۱۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f۴۲۱۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile String f۴۲۲۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile Context f۴۲۲۱l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f۴۲۱۰a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p۰۷۱u2.e f۴۲۱۱b = new p۰۷۱u2.e("psiphon is ready");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p۰۷۱u2.e f۴۲۱۲c = new p۰۷۱u2.e("ECH is on but there is no ECH key to offer");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile List f۴۲۱۴e = Z1.w.f۶۸۷۷h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f۴۲۱۶g = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p۰۷۱u2.e f۴۲۲۲m = new p۰۷۱u2.e("(?i)((?:private_key|access_token|token|secret)\\s*=\\s*\")[^\"]*\"");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p۰۷۱u2.e f۴۲۲۳n = new p۰۷۱u2.e("[A-Za-z0-9+/=_-]{40,}");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final List f۴۲۲۴o = Z1.o.S("obfs4", "snowflake", "webtunnel", "meek_lite", "obfs3", "scramblesuit");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final List f۴۲۲۵p = Z1.o.S("/apex/com.android.conscrypt/cacerts", "/system/etc/security/cacerts");

    public static boolean a(int i3) {
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress("127.0.0.1", i3), 400);
                socket.setSoTimeout(400);
                socket.getOutputStream().write(new byte[]{5, 1, 0});
                socket.getOutputStream().flush();
                byte[] bArr = new byte[2];
                int i4 = 0;
                while (i4 < 2) {
                    int i5 = socket.getInputStream().read(bArr, i4, 2 - i4);
                    if (i5 < 0) {
                        X.d.q(socket, null);
                        return false;
                    }
                    i4 += i5;
                }
                boolean z3 = bArr[0] == 5;
                X.d.q(socket, null);
                return z3;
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

    public static void b(List list) {
        if (list.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + 5000;
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            if (list.isEmpty()) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (!o(iIntValue) || !p(iIntValue)) {
                    try {
                        Thread.sleep(100L);
                    } catch (Throwable th) {
                        Y0.d.s(th);
                    }
                }
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iIntValue2 = ((Number) obj).intValue();
            if (!o(iIntValue2) || !p(iIntValue2)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            L.f۳۵۲۶a.b("AETHER", "Session ports still taken after the release wait: " + arrayList);
        }
    }

    public static List c(int i3) {
        List listW0;
        ArrayList arrayList = f۴۲۱۶g;
        synchronized (arrayList) {
            listW0 = Z1.n.w0(i3, arrayList);
        }
        return listW0;
    }

    public static void d(Process process) {
        long jCurrentTimeMillis;
        boolean z3;
        long jCurrentTimeMillis2;
        try {
            process.destroy();
            while (true) {
                try {
                    process.exitValue();
                    z3 = false;
                } catch (IllegalThreadStateException unused) {
                    z3 = true;
                }
                if (!z3 || System.currentTimeMillis() >= jCurrentTimeMillis) {
                    break;
                }
                try {
                    Thread.sleep(50L);
                } catch (Throwable th) {
                    Y0.d.s(th);
                }
            }
        } catch (Throwable th2) {
            Y0.d.s(th2);
        }
        jCurrentTimeMillis = System.currentTimeMillis() + 2000;
        try {
            process.exitValue();
        } catch (IllegalThreadStateException unused2) {
            if (Build.VERSION.SDK_INT < 26) {
                return;
            }
            try {
                process.destroyForcibly();
                while (true) {
                    try {
                        process.exitValue();
                        return;
                    } catch (IllegalThreadStateException unused3) {
                        if (System.currentTimeMillis() >= jCurrentTimeMillis2) {
                            return;
                        }
                        try {
                            Thread.sleep(50L);
                        } catch (Throwable th3) {
                            Y0.d.s(th3);
                        }
                    }
                }
            } catch (Throwable th4) {
                Y0.d.s(th4);
            }
            jCurrentTimeMillis2 = System.currentTimeMillis() + 2000;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static Integer e(Context context, List list) {
        Object obj;
        String strI;
        String strI2;
        Object next;
        p۰۴۵m2.j.f(context, "context");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int iMyPid = Process.myPid();
        Iterator it = h().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != iMyPid && (strI = i(iIntValue, "cmdline")) != null && p۰۷۱u2.g.y(strI, "libaether.so", false) && (strI2 = i(iIntValue, "environ")) != null) {
                Iterator it2 = p۰۷۱u2.g.S(strI2, new char[]{0}, 0, 6).iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!p۰۷۱u2.n.u((String) next, "NIGHTLINE_AETHER_OWNER=", false));
                String str = (String) next;
                Integer numW = str != null ? p۰۷۱u2.n.w(p۰۷۱u2.g.X(str, '=', str)) : null;
                if (numW != null && numW.intValue() != iMyPid && !new File(A.k.d(numW.intValue(), "/proc/")).exists()) {
                    Process.killProcess(iIntValue);
                    linkedHashSet.add(Integer.valueOf(iIntValue));
                } else if (numW == null) {
                    String packageName = context.getPackageName();
                    p۰۴۵m2.j.e(packageName, "getPackageName(...)");
                    if (p۰۷۱u2.g.y(strI, packageName, false)) {
                        try {
                            Process.killProcess(iIntValue);
                            linkedHashSet.add(Integer.valueOf(iIntValue));
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            L.f۳۵۲۶a.b("AETHER", "Reaped leftover Aether processes: " + linkedHashSet);
        }
        for (Object obj2 : list) {
            int iIntValue2 = ((Number) obj2).intValue();
            if (!o(iIntValue2) || !p(iIntValue2)) {
                obj = obj2;
                break;
            }
        }
        return (Integer) obj;
    }

    public static boolean f(Context context) {
        p۰۴۵m2.j.f(context, "context");
        if (Build.VERSION.SDK_INT >= 29) {
            File file = new File(context.getApplicationInfo().nativeLibraryDir, "libaether.so");
            if (file.isFile() && file.canExecute()) {
                return true;
            }
        }
        return false;
    }

    public static void g(String str) {
        Context context;
        String str2;
        p۰۷۱u2.d dVarA = p۰۷۱u2.e.a(J.f۴۱۱۳a, str);
        Set setC0 = (dVarA == null || (str2 = (String) ((Z1.E) dVarA.a()).get(1)) == null) ? null : Z1.n.C0(p۰۷۱u2.g.S(str2, new char[]{' '}, 0, 6));
        if (setC0 == null || (context = f۴۲۲۱l) == null) {
            return;
        }
        List list = AbstractC۰۳۳۱g.f۴۱۵۲a;
        try {
            p۰۳۴j2.k.U(new File(AbstractC۰۳۳۱g.d(context), "psiphon-regions.txt"), Z1.n.k0(Z1.n.t0(setC0), " ", null, null, null, 62));
        } catch (Throwable th) {
            Y0.d.s(th);
        }
    }

    public static List h() {
        File[] fileArrListFiles = new File("/proc").listFiles(new t());
        if (fileArrListFiles == null) {
            return Z1.w.f۶۸۷۷h;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            String name = file.getName();
            p۰۴۵m2.j.e(name, "getName(...)");
            Integer numW = p۰۷۱u2.n.w(name);
            if (numW != null) {
                arrayList.add(numW);
            }
        }
        return arrayList;
    }

    public static String i(int i3, String str) {
        try {
            return new String(p۰۳۴j2.k.S(new File("/proc/" + i3 + "/" + str)), p۰۷۱u2.a.f۱۱۶۰۰a);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void j() {
        String strI;
        String str;
        int iMyPid = Process.myPid();
        Iterator it = h().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != iMyPid && (strI = i(iIntValue, "cmdline")) != null && (p۰۷۱u2.g.y(strI, "libpsiphon-tunnel-core.so", false) || p۰۷۱u2.g.y(strI, "liblyrebird.so", false))) {
                String strI2 = i(iIntValue, "stat");
                Integer numW = (strI2 == null || (str = (String) Z1.n.g0(1, p۰۷۱u2.g.S(p۰۷۱u2.g.Y(strI2, ") ", strI2), new char[]{' '}, 0, 6))) == null) ? null : p۰۷۱u2.n.w(str);
                if (numW != null && numW.intValue() != iMyPid && !new File(A.k.d(numW.intValue(), "/proc/")).exists()) {
                    try {
                        Process.killProcess(iIntValue);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static void k(Process process) {
        Object objS;
        String strE;
        try {
            CountDownLatch countDownLatch = f۴۲۱۷h;
            if (countDownLatch != null) {
                countDownLatch.await(1500L, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            Y0.d.s(th);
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
        l3.b("AETHER", "Aether core exited before becoming ready" + strE + "; last output:");
        Iterator it = c(10).iterator();
        while (it.hasNext()) {
            A.k.q("aether| ", (String) it.next(), L.f۳۵۲۶a, "AETHER");
        }
    }

    public static Process l(Context context, List list, boolean z3, File file) throws IOException {
        int i3 = 1;
        Context applicationContext = context.getApplicationContext();
        f۴۲۲۱l = applicationContext;
        p۰۴۵m2.j.c(applicationContext);
        File file2 = new File(applicationContext.getApplicationInfo().nativeLibraryDir, "libaether.so");
        File file3 = null;
        if (!file2.canExecute()) {
            L.f۳۵۲۶a.b("AETHER", "Aether binary missing for this device");
            return null;
        }
        if (file == null) {
            file = AbstractC۰۳۳۱g.d(applicationContext);
        }
        int iIndexOf = list.indexOf("--psiphon-server-entries");
        Iterable iterable = list;
        if (iIndexOf >= 0) {
            int i4 = iIndexOf + 1;
            boolean zA = p۰۴۵m2.j.a(Z1.n.g0(i4, list), "shipped-list");
            iterable = list;
            if (zA) {
                C۰۲۹۱n r5 = C۰۲۹۱n.f۳۸۳۸a;
                byte[] bArrI = C۰۲۹۱n.i(applicationContext);
                File fileB = bArrI != null ? J.b(bArrI, file, new C۰۳۱۷w(15)) : null;
                if (fileB == null) {
                    ArrayList arrayList = new ArrayList();
                    int i5 = 0;
                    for (Object obj : list) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            Z1.o.V();
                            throw null;
                        }
                        if (i5 != iIndexOf && i5 != i4) {
                            arrayList.add(obj);
                        }
                        i5 = i6;
                    }
                    iterable = arrayList;
                } else {
                    ArrayList arrayListA0 = Z1.n.A0(list);
                    String absolutePath = fileB.getAbsolutePath();
                    p۰۴۵m2.j.e(absolutePath, "getAbsolutePath(...)");
                    arrayListA0.set(i4, absolutePath);
                    iterable = arrayListA0;
                }
            }
        }
        Iterable iterable2 = iterable;
        ProcessBuilder processBuilderRedirectErrorStream = new ProcessBuilder(Z1.n.q0(X.d.F(file2.getAbsolutePath()), iterable2)).directory(file).redirectErrorStream(true);
        Map<String, String> mapEnvironment = processBuilderRedirectErrorStream.environment();
        mapEnvironment.put("NIGHTLINE_AETHER_OWNER", String.valueOf(Process.myPid()));
        if (z3) {
            mapEnvironment.put("NIGHTLINE_AETHER_SESSION", "1");
        }
        File file4 = new File(applicationContext.getApplicationInfo().nativeLibraryDir, "libpsiphon-tunnel-core.so");
        if (!file4.canExecute()) {
            file4 = null;
        }
        if (file4 != null) {
            mapEnvironment.put("AETHER_PSIPHON_BIN", file4.getAbsolutePath());
        }
        File file5 = new File(applicationContext.getApplicationInfo().nativeLibraryDir, "liblyrebird.so");
        if (!file5.canExecute()) {
            file5 = null;
        }
        if (file5 != null) {
            mapEnvironment.put("AETHER_TOR_PT", Z1.n.k0(f۴۲۲۴o, ";", null, null, new E1.o(3, file5), 30));
        }
        List list2 = f۴۲۲۵p;
        ArrayList arrayList2 = new ArrayList(Z1.p.W(list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(new File((String) it.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((File) obj2).isDirectory()) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(Z1.p.W(arrayList3));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((File) it2.next()).getAbsolutePath());
        }
        ArrayList arrayList5 = arrayList4.isEmpty() ^ true ? arrayList4 : null;
        String strK0 = arrayList5 != null ? Z1.n.k0(arrayList5, ":", null, null, null, 62) : null;
        if (strK0 != null) {
            mapEnvironment.put("SSL_CERT_DIR", strK0);
        }
        try {
            File file6 = new File(file, "psiphon-overlay.json");
            if (!file6.isFile() || !p۰۳۴j2.k.T(file6).equals("{\"DNSResolverAlternateServers\": [\"1.1.1.1\", \"1.0.0.1\", \"8.8.8.8\", \"8.8.4.4\"]}")) {
                p۰۳۴j2.k.U(file6, "{\"DNSResolverAlternateServers\": [\"1.1.1.1\", \"1.0.0.1\", \"8.8.8.8\", \"8.8.4.4\"]}");
            }
            file3 = file6;
        } catch (Exception unused) {
        }
        if (file3 != null) {
            mapEnvironment.put("AETHER_PSIPHON_CONFIG", file3.getAbsolutePath());
        }
        List list3 = AbstractC۰۳۳۱g.f۴۱۵۲a;
        mapEnvironment.put("AETHER_PSIPHON_DIR", (z3 ? new File(applicationContext.getFilesDir(), "psiphon") : new File(applicationContext.getFilesDir(), "psiphon-probe")).getAbsolutePath());
        mapEnvironment.put("HOME", file.getAbsolutePath());
        mapEnvironment.put("TMPDIR", applicationContext.getCacheDir().getAbsolutePath());
        mapEnvironment.put("AETHER_CONFIG", new File(file, "aether.toml").getAbsolutePath());
        mapEnvironment.put("AETHER_MASQUE_CONFIG", new File(file, "aether-masque.toml").getAbsolutePath());
        mapEnvironment.put("AETHER_WG_CONFIG", new File(file, "aether-wg.toml").getAbsolutePath());
        ArrayList arrayList6 = f۴۲۱۶g;
        synchronized (arrayList6) {
            arrayList6.clear();
        }
        L.f۳۵۲۶a.b("AETHER", "aether argv: ".concat(Z1.n.k0(iterable2, " ", null, null, new C۰۳۱۷w(14), 30)));
        Process processStart = processBuilderRedirectErrorStream.start();
        if (z3) {
            p۰۴۵m2.j.c(processStart);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            f۴۲۱۷h = countDownLatch;
            Thread thread = new Thread(new Y(processStart, countDownLatch, i3));
            thread.setDaemon(true);
            thread.setName("aether-output");
            thread.start();
        }
        return processStart;
    }

    public static void m() {
        Process process = f۴۲۱۳d;
        if (process == null) {
            return;
        }
        f۴۲۱۳d = null;
        Map map = AbstractC۰۳۲۵a.f۴۱۱۴a;
        List listF = AbstractC۰۳۲۵a.f(f۴۲۱۴e);
        f۴۲۱۴e = Z1.w.f۶۸۷۷h;
        d(process);
        j();
        b(listF);
        L.f۳۵۲۶a.b("AETHER", "Aether core stopped");
    }

    public static void n() {
        Process process = f۴۲۱۳d;
        if (process == null) {
            return;
        }
        f۴۲۱۳d = null;
        Map map = AbstractC۰۳۲۵a.f۴۱۱۴a;
        List listF = AbstractC۰۳۲۵a.f(f۴۲۱۴e);
        f۴۲۱۴e = Z1.w.f۶۸۷۷h;
        d(process);
        j();
        b(listF);
        L.f۳۵۲۶a.b("AETHER", "Aether core stopped");
    }

    public static boolean o(int i3) {
        try {
            ServerSocket serverSocket = new ServerSocket();
            try {
                serverSocket.setReuseAddress(true);
                serverSocket.bind(new InetSocketAddress("127.0.0.1", i3));
                X.d.q(serverSocket, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(serverSocket, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean p(int i3) {
        try {
            DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
            try {
                datagramSocket.setReuseAddress(false);
                datagramSocket.bind(new InetSocketAddress("127.0.0.1", i3));
                X.d.q(datagramSocket, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    X.d.q(datagramSocket, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    public static void q(Process process) {
        Thread thread = new Thread(new D.t(2, process));
        thread.setDaemon(true);
        thread.setName("aether-exit-watch");
        thread.start();
    }
}
