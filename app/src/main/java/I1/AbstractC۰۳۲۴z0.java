package I1;

import J1.AbstractC۰۳۲۵a;
import J1.AbstractC۰۳۳۱g;
import J1.EnumC۰۳۲۶b;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.net.VpnService;
import android.os.Build;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.util.Base64;
import com.youdidking.nightlineng.R;
import com.youdidking.nightlineng.engine.mihomo.ClashEngine;
import go.Seq;
import hev.htproxy.TProxyService;
import io.nekohasekai.libbox.CommandClient;
import io.nekohasekai.libbox.CommandServer;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import libv2ray.Libv2ray;
import org.json.JSONObject;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۹v;

/* JADX INFO: renamed from: I1.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۳۲۴z0 extends VpnService {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static volatile AbstractC۰۳۲۴z0 f۳۹۷۷F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Set f۳۹۷۸G = Z1.H.X("debug", "info", "warn", "error");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f۳۹۷۹A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C۰۳۰۱q0 f۳۹۸۰B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public p۰۷۸w2.n0 f۳۹۸۱D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Q f۳۹۸۲E;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p۰۷۸w2.n0 f۳۹۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F1 f۳۹۸۵j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public K1.k f۳۹۸۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p۰۷۸w2.n0 f۳۹۹۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile C۰۲۹۰m1 f۳۹۹۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile C۰۲۹۰m1 f۳۹۹۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ParcelFileDescriptor f۳۹۹۳r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public K f۳۹۹۴s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C۰۲۹۰m1 f۳۹۹۷v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۳۹۹۸w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f۴۰۰۱z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B2.e f۳۹۸۳h = AbstractC۰۸۸۳z.a(X.k.I(AbstractC۰۸۸۳z.b(), p۰۷۸w2.F.f۱۱۶۷۷b).k(new E1.a(C۰۸۷۹v.f۱۱۷۶۱h, 3)));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۳۹۸۶k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f۳۹۸۷l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicInteger f۳۹۸۸m = new AtomicInteger(0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f۳۹۹۵t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f۳۹۹۶u = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f۳۹۹۹x = 10808;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f۴۰۰۰y = 10809;
    public final C۰۲۷۴h0 C = new C۰۲۷۴h0();

    public static final AbstractList a(AbstractC۰۳۲۴z0 r9, C۰۲۹۰m1 r10) throws InterruptedException {
        Integer numW;
        r9.getClass();
        Context contextB = H1.m.b(r9);
        if (Build.VERSION.SDK_INT < 29) {
            String string = contextB.getString(R.string.aether_needs_newer_android);
            p۰۴۵m2.j.e(string, "getString(...)");
            throw new IllegalStateException(string.toString());
        }
        J1.w wVar = J1.w.f۴۲۱۰a;
        if (!J1.w.f(r9)) {
            String string2 = contextB.getString(R.string.aether_binary_missing);
            p۰۴۵m2.j.e(string2, "getString(...)");
            throw new IllegalStateException(string2.toString());
        }
        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
        Map map = AbstractC۰۳۲۵a.f۴۱۱۴a;
        AbstractList abstractListA = AbstractC۰۳۲۵a.a(r10, H1.m.a().f۳۲۶۳z0);
        if (AbstractC۰۳۲۵a.h(abstractListA) != EnumC۰۳۲۶b.f۴۱۱۷j) {
            File file = new File(r9.getApplicationInfo().nativeLibraryDir, "libpsiphon-tunnel-core.so");
            if (!file.isFile() || !file.canExecute()) {
                String string3 = contextB.getString(R.string.aether_psiphon_missing);
                p۰۴۵m2.j.e(string3, "getString(...)");
                throw new IllegalStateException(string3.toString());
            }
        }
        TreeSet treeSet = new TreeSet();
        Z1.m.l0(new Integer[0], treeSet);
        Iterator it = Z1.o.S("--bind", "--tor-bind", "--psiphon-bind", "--upstream").iterator();
        while (it.hasNext()) {
            String strM = AbstractC۰۳۲۵a.m((String) it.next(), abstractListA);
            if (strM != null && (numW = p۰۷۱u2.n.w(p۰۷۱u2.g.Z(strM, ':', strM))) != null) {
                treeSet.add(Integer.valueOf(numW.intValue()));
            }
        }
        p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
        Integer numB = E.b(r10, abstractListA);
        if (numB != null) {
            treeSet.add(Integer.valueOf(numB.intValue()));
        }
        treeSet.add(Integer.valueOf(AbstractC۰۳۲۵a.d(abstractListA)));
        List listZ0 = Z1.n.z0(treeSet);
        J1.w wVar2 = J1.w.f۴۲۱۰a;
        Integer numE = J1.w.e(r9, listZ0);
        if (numE != null) {
            int iMyPid = Process.myPid();
            List listH = J1.w.h();
            if (!listH.isEmpty()) {
                Iterator it2 = listH.iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    if (iIntValue != iMyPid) {
                        J1.w wVar3 = J1.w.f۴۲۱۰a;
                        String strI = J1.w.i(iIntValue, "cmdline");
                        if (strI != null && p۰۷۱u2.g.y(strI, "libaether.so", false)) {
                            L.f۳۵۲۶a.b("VPN", "Aether port " + numE + " still held by the previous core; waiting for its release");
                            long jCurrentTimeMillis = System.currentTimeMillis() + 5000;
                            while (numE != null && System.currentTimeMillis() < jCurrentTimeMillis) {
                                Thread.sleep(250L);
                                J1.w wVar4 = J1.w.f۴۲۱۰a;
                                numE = J1.w.e(r9, listZ0);
                            }
                            break;
                        }
                    }
                }
            }
        }
        if (numE == null) {
            return abstractListA;
        }
        String string4 = contextB.getString(R.string.aether_port_taken, numE);
        p۰۴۵m2.j.e(string4, "getString(...)");
        throw new IllegalStateException(string4.toString());
    }

    public static final C۰۲۸۶l0 b(AbstractC۰۳۲۴z0 r3, C۰۲۹۰m1 r4) {
        r3.getClass();
        if (r4 == null) {
            return null;
        }
        Set set = K1.e.f۴۲۶۹a;
        K1.d dVarC = K1.e.c(r4, H1.m.a());
        K1.a aVar = dVarC instanceof K1.a ? (K1.a) dVarC : null;
        if (aVar == null) {
            return null;
        }
        return new C۰۲۸۶l0(r4.f۳۷۹۵d, r4.f۳۷۹۷e, aVar.f۴۲۶۵a, aVar.f۴۲۶۶b);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:38:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0079 -> B:28:0x007b). Please report as a decompilation issue!!! */
    public static final Object c(AbstractC۰۳۲۴z0 r21, String str, c2.d dVar) throws Throwable {
        C۰۲۹۸p0 r3;
        AbstractC۰۳۲۴z0 r4;
        String str2;
        int i3;
        boolean z3;
        C۰۲۹۳n1 r5;
        K kI;
        K k2;
        L l3;
        String str3;
        AbstractC۰۳۲۴z0 r7;
        int i4;
        r21.getClass();
        if (dVar instanceof C۰۲۹۸p0) {
            r3 = (C۰۲۹۸p0) dVar;
            int i5 = r3.f۳۸۸۳m;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                r3.f۳۸۸۳m = i5 - Integer.MIN_VALUE;
                r4 = r21;
            } else {
                r4 = r21;
                r3 = new C۰۲۹۸p0(r4, dVar);
            }
        } else {
            r4 = r21;
            r3 = new C۰۲۹۸p0(r4, dVar);
        }
        Object obj = r3.f۳۸۸۱k;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i6 = r3.f۳۸۸۳m;
        if (i6 == 0) {
            Y0.d.T(obj);
            str2 = str;
            i3 = 0;
            z3 = r4.f۳۹۸۷l.get();
            Y1.n nVar = Y1.n.f۶۷۷۲a;
            if (z3 || i3 >= 2400) {
                if (r4.f۳۹۸۷l.get()) {
                    l3 = L.f۳۵۲۶a;
                    str3 = "Restart abandoned: the running start did not settle";
                } else {
                    r5 = C1.z(r4);
                    if (r5 != null) {
                        kI = r4.i();
                        k2 = r5.f۳۸۵۴a;
                        if (k2 != kI) {
                            L.f۳۵۲۶a.b("VPN", "Restart abandoned: no persisted session to restart");
                        } else {
                            if (str2 == null && !p۰۷۱u2.g.H(str2)) {
                                p۰۴۵m2.j.f(k2, "engine");
                                String str4 = r5.f۳۸۵۵b;
                                p۰۴۵m2.j.f(str4, "config");
                                String str5 = r5.f۳۸۵۶c;
                                p۰۴۵m2.j.f(str5, "name");
                                r5 = new C۰۲۹۳n1(k2, str4, str5, r5.f۳۸۵۷d, r5.f۳۸۵۸e, str2, r5.f۳۸۶۰g, r5.f۳۸۶۱h, r5.f۳۸۶۲i, r5.f۳۸۶۳j, r5.f۳۸۶۴k);
                            }
                            if (r4.f۳۹۹۴s != null) {
                                r4.r(false, false, false);
                            }
                            L.f۳۵۲۶a.b("VPN", "Restarting the session (" + r5.f۳۸۵۶c + ")");
                            r4.j(r5.a());
                        }
                    } else {
                        L.f۳۵۲۶a.b("VPN", "Restart abandoned: no persisted session to restart");
                    }
                }
                return nVar;
            }
            if (C1.z(r4) == null) {
                l3 = L.f۳۵۲۶a;
                str3 = "Restart abandoned: the session ended while waiting";
            } else {
                r3.f۳۸۷۸h = r4;
                r3.f۳۸۷۹i = str2;
                r3.f۳۸۸۰j = i3;
                r3.f۳۸۸۳m = 1;
                if (AbstractC۰۸۸۳z.f(100L, r3) == aVar) {
                    return aVar;
                }
                r7 = r4;
                i4 = i3;
            }
            l3.b("VPN", str3);
            return nVar;
        }
        if (i6 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i4 = r3.f۳۸۸۰j;
        String str6 = r3.f۳۸۷۹i;
        r7 = r3.f۳۸۷۸h;
        Y0.d.T(obj);
        str2 = str6;
        i3 = i4 + 1;
        r4 = r7;
        z3 = r4.f۳۹۸۷l.get();
        Y1.n nVar2 = Y1.n.f۶۷۷۲a;
        if (z3) {
            if (r4.f۳۹۸۷l.get()) {
                l3 = L.f۳۵۲۶a;
                str3 = "Restart abandoned: the running start did not settle";
                l3.b("VPN", str3);
            } else {
                r5 = C1.z(r4);
                if (r5 != null) {
                    kI = r4.i();
                    k2 = r5.f۳۸۵۴a;
                    if (k2 != kI) {
                        L.f۳۵۲۶a.b("VPN", "Restart abandoned: no persisted session to restart");
                    } else {
                        if (str2 == null) {
                        }
                        if (r4.f۳۹۹۴s != null) {
                            r4.r(false, false, false);
                        }
                        L.f۳۵۲۶a.b("VPN", "Restarting the session (" + r5.f۳۸۵۶c + ")");
                        r4.j(r5.a());
                    }
                } else {
                    L.f۳۵۲۶a.b("VPN", "Restart abandoned: no persisted session to restart");
                }
            }
        } else if (r4.f۳۹۸۷l.get()) {
            l3 = L.f۳۵۲۶a;
            str3 = "Restart abandoned: the running start did not settle";
            l3.b("VPN", str3);
        } else {
            r5 = C1.z(r4);
            if (r5 != null) {
                kI = r4.i();
                k2 = r5.f۳۸۵۴a;
                if (k2 != kI) {
                    L.f۳۵۲۶a.b("VPN", "Restart abandoned: no persisted session to restart");
                } else {
                    if (str2 == null) {
                    }
                    if (r4.f۳۹۹۴s != null) {
                        r4.r(false, false, false);
                    }
                    L.f۳۵۲۶a.b("VPN", "Restarting the session (" + r5.f۳۸۵۶c + ")");
                    r4.j(r5.a());
                }
            } else {
                L.f۳۵۲۶a.b("VPN", "Restart abandoned: no persisted session to restart");
            }
        }
        return nVar2;
    }

    public static final void d(AbstractC۰۳۲۴z0 r3) {
        ConnectivityManager connectivityManager;
        if (r3.f۳۹۸۰B == null && H1.m.a().f۳۱۹۰D && (connectivityManager = (ConnectivityManager) r3.getSystemService(ConnectivityManager.class)) != null) {
            C۰۳۰۱q0 r4 = new C۰۳۰۱q0(r3, connectivityManager);
            try {
                connectivityManager.registerDefaultNetworkCallback(r4);
                r3.f۳۹۸۰B = r4;
            } catch (Throwable th) {
                Y0.d.s(th);
            }
        }
    }

    public static final void e(AbstractC۰۳۲۴z0 r8, C۰۲۸۶l0 r9) throws IllegalAccessException, InvocationTargetException {
        r8.getClass();
        K1.k kVar = new K1.k(r9.f۳۷۵۱a, r9.f۳۷۵۲b, r9.f۳۷۵۳c, r9.f۳۷۵۴d, new C۰۲۷۷i0(r8, 0), new C۰۳۱۷w(6));
        try {
            kVar.d();
            r8.f۳۹۸۹n = kVar;
            L l3 = L.f۳۵۲۶a;
            l3.b("ALAN", "Bridge listening on 127.0.0.1:" + kVar.f۴۳۲۲o + " (" + r9.f۳۷۵۳c.f۴۲۷۰a + ")");
            p۰۷۸w2.n0 n0Var = r8.f۳۹۹۰o;
            if (n0Var != null) {
                n0Var.b(null);
            }
            int iS = X.k.s(H1.m.a().f۳۲۶۱y0, 10, 60);
            l3.b("ALAN", "Memory guard: every " + iS + " min; buffer pool capped at 24 buffers, DoH cache capped at 64 entries");
            r8.f۳۹۹۰o = AbstractC۰۸۸۳z.r(r8.f۳۹۸۳h, null, 0, new C۰۳۱۲u0(iS, r8, null), 3);
        } catch (Throwable th) {
            try {
                kVar.f();
            } catch (Throwable th2) {
                Y0.d.s(th2);
            }
            throw new IllegalStateException("Alan bridge could not start: " + th.getMessage(), th);
        }
    }

    public static final void f(AbstractC۰۳۲۴z0 r5, K k2) throws IllegalAccessException, InvocationTargetException {
        B2.e eVar;
        p۰۴۱l2.e eVar2;
        p۰۷۸w2.n0 n0Var = r5.f۳۹۸۴i;
        if (n0Var != null) {
            n0Var.b(null);
        }
        if (k2 == K.f۳۵۱۴i) {
            C۰۳۱۱u.f۳۹۴۲o = new C۰۲۸۰j0(0);
            return;
        }
        if (k2 == K.f۳۵۱۵j) {
            eVar = r5.f۳۹۸۳h;
            eVar2 = new C۰۳۱۵v0(2, null);
        } else {
            if (k2 != K.f۳۵۱۳h) {
                return;
            }
            eVar = r5.f۳۹۸۳h;
            eVar2 = new C۰۳۱۸w0(r5, null);
        }
        r5.f۳۹۸۴i = AbstractC۰۸۸۳z.r(eVar, null, 0, eVar2, 3);
    }

    public static final void g(AbstractC۰۳۲۴z0 r16, String str, boolean z3, Integer num) throws PackageManager.NameNotFoundException {
        Object objS;
        String strEncodeToString;
        String str2;
        String str3;
        Object objS2;
        r16.getClass();
        try {
            File file = new File(r16.getFilesDir(), "xray-start-step.txt");
            if (!file.exists()) {
                file = null;
            }
            objS = file != null ? p۰۷۱u2.g.d0(p۰۳۴j2.k.T(file)).toString() : null;
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (objS instanceof Y1.i) {
            objS = null;
        }
        String str4 = (String) objS;
        File file2 = new File(r16.getFilesDir(), "xray-core.log");
        Q q3 = new Q(file2);
        String str5 = "";
        if (str4 != null && !p۰۷۱u2.g.H(str4) && !str4.equals("stopped")) {
            L.f۳۵۲۶a.b("XRAY", "Previous Xray session ended at step '" + str4 + "' without a clean stop — the engine process died or was killed there");
            try {
                q3.f۳۵۷۱a = 0L;
                q3.f۳۵۷۳c = "";
                if (file2.exists() && file2.length() > 262144) {
                    q3.f۳۵۷۱a = file2.length() - 262144;
                }
                objS2 = q3.a();
            } catch (Throwable th2) {
                objS2 = Y0.d.s(th2);
            }
            Object obj = Z1.w.f۶۸۷۷h;
            if (objS2 instanceof Y1.i) {
                objS2 = obj;
            }
            List list = (List) objS2;
            if (!list.isEmpty()) {
                L.f۳۵۲۶a.b("XRAY", "Previous session's core log, last lines:");
                Iterator it = Z1.n.w0(20, list).iterator();
                while (it.hasNext()) {
                    L.f۳۵۲۶a.b("XRAY-CORE", (String) it.next());
                }
            }
        }
        try {
            p۰۳۴j2.k.U(new File(r16.getFilesDir(), "xray-core.log"), "");
        } catch (Throwable th3) {
            Y0.d.s(th3);
        }
        q3.f۳۵۷۱a = 0L;
        q3.f۳۵۷۳c = "";
        r16.f۳۹۸۲E = q3;
        r16.l("env-init");
        V1 v3 = V1.f۳۶۱۱a;
        int i3 = 0;
        if (V1.f۳۶۱۲b.compareAndSet(false, true)) {
            try {
                V1.b();
                Context applicationContext = r16.getApplicationContext();
                V1.f۳۶۱۵e = applicationContext;
                Seq.setContext(applicationContext);
                p۰۴۵m2.j.c(applicationContext);
                String absolutePath = V1.c(applicationContext).getAbsolutePath();
                try {
                    byte[] bytes = "android_id".getBytes(p۰۷۱u2.a.f۱۱۶۰۰a);
                    p۰۴۵m2.j.e(bytes, "getBytes(...)");
                    byte[] bArrCopyOf = Arrays.copyOf(bytes, 32);
                    p۰۴۵m2.j.e(bArrCopyOf, "copyOf(...)");
                    strEncodeToString = Base64.encodeToString(bArrCopyOf, 9);
                } catch (Exception unused) {
                    strEncodeToString = "";
                }
                Libv2ray.initCoreEnv(absolutePath, strEncodeToString);
                L.f۳۵۲۶a.b("XRAY", "Core version: " + Libv2ray.checkVersionX());
            } catch (Throwable th4) {
                V1.f۳۶۱۲b.set(false);
                throw th4;
            }
        }
        if (z3) {
            str2 = "proxy-only";
        } else {
            H1.o oVarA = H1.m.a();
            int i4 = oVarA.f۳۱۸۹B;
            Integer numValueOf = Integer.valueOf(i4);
            if (576 > i4 || i4 >= 9001) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 1500;
            int i5 = r16.f۳۹۹۹x;
            VpnService.Builder builderAddRoute = new VpnService.Builder(r16).setSession("NightLineNG").setMtu(iIntValue).addAddress("10.10.0.2", 30).addRoute("0.0.0.0", 0);
            p۰۴۵m2.j.e(builderAddRoute, "addRoute(...)");
            String string = p۰۷۱u2.g.d0(oVarA.f۳۱۹۳G).toString();
            if (!k(string)) {
                string = null;
            }
            if (string == null) {
                string = "1.1.1.1";
            }
            builderAddRoute.addDnsServer(string);
            String string2 = p۰۷۱u2.g.d0(oVarA.f۳۱۹۴H).toString();
            if (!k(string2)) {
                string2 = null;
            }
            if (string2 == null) {
                string2 = "8.8.8.8";
            }
            builderAddRoute.addDnsServer(string2);
            boolean z4 = oVarA.f۳۲۲۴f0;
            if (z4) {
                builderAddRoute.addAddress("fd00::2", 126);
                if (oVarA.f۳۱۸۸A) {
                    builderAddRoute.addRoute("2000::", 3);
                    str3 = "fc00::";
                    i3 = 18;
                } else {
                    str3 = "::";
                }
                builderAddRoute.addRoute(str3, i3);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    builderAddRoute.setMetered(false);
                } catch (Throwable th5) {
                    Y0.d.s(th5);
                }
            }
            if (oVarA.f۳۲۲۲e0 && Build.VERSION.SDK_INT >= 29) {
                try {
                    builderAddRoute.setHttpProxy(ProxyInfo.buildDirectProxy("127.0.0.1", r16.f۴۰۰۰y));
                } catch (Throwable th6) {
                    Y0.d.s(th6);
                }
            }
            if (oVarA.f۳۱۹۱E != 2) {
                builderAddRoute.addDisallowedApplication(r16.getPackageName());
            }
            h(builderAddRoute);
            ParcelFileDescriptor parcelFileDescriptor = r16.f۳۹۹۳r;
            if (parcelFileDescriptor != null) {
                try {
                    parcelFileDescriptor.close();
                } catch (Throwable th7) {
                    Y0.d.s(th7);
                }
                r16.f۳۹۹۳r = null;
            }
            ParcelFileDescriptor parcelFileDescriptorEstablish = builderAddRoute.establish();
            if (parcelFileDescriptorEstablish == null) {
                throw new IllegalStateException("Could not establish the TUN interface".toString());
            }
            r16.f۳۹۹۳r = parcelFileDescriptorEstablish;
            Set set = f۳۹۷۸G;
            String str6 = oVarA.f۳۲۴۵q0;
            if (!set.contains(str6)) {
                str6 = null;
            }
            if (str6 == null) {
                str6 = "error";
            }
            String str7 = z4 ? "\n  ipv6: 'fd00::2'" : "";
            int i6 = oVarA.f۳۲۴۷r0;
            Integer numValueOf2 = Integer.valueOf(i6);
            if (i6 <= 0) {
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() * 1000 : 300000;
            int i7 = oVarA.f۳۲۴۹s0;
            Integer numValueOf3 = i7 > 0 ? Integer.valueOf(i7) : null;
            int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() * 1000 : 60000;
            String string3 = p۰۷۱u2.g.d0(oVarA.f۳۲۲۶g0).toString();
            String string4 = p۰۷۱u2.g.d0(oVarA.f۳۲۲۸h0).toString();
            if (string3.length() > 0 && string4.length() > 0) {
                str5 = "\n                  username: '" + p۰۷۱u2.n.t(string3, "'", "''") + "'\n                  password: '" + p۰۷۱u2.n.t(string4, "'", "''") + "'";
            }
            File file3 = new File(r16.getFilesDir(), "hev.yml");
            StringBuilder sb = new StringBuilder("\n                tunnel:\n                  mtu: ");
            sb.append(iIntValue);
            sb.append("\n                  ipv4: 10.10.0.2");
            sb.append(str7);
            sb.append("\n                socks5:\n                  port: ");
            A.k.r(sb, i5, "\n                  address: 127.0.0.1\n                  udp: 'udp'", str5, "\n                misc:\n                  tcp-read-write-timeout: ");
            sb.append(iIntValue2);
            sb.append("\n                  udp-read-write-timeout: ");
            sb.append(iIntValue3);
            sb.append("\n                  log-level: '");
            sb.append(str6);
            sb.append("'\n                ");
            p۰۳۴j2.k.U(file3, p۰۷۱u2.h.n(sb.toString()));
            String strEnsureLoaded = TProxyService.ensureLoaded();
            if (strEnsureLoaded != null) {
                throw new IllegalStateException("hev-socks5-tunnel load failed: ".concat(strEnsureLoaded).toString());
            }
            String absolutePath2 = file3.getAbsolutePath();
            ParcelFileDescriptor parcelFileDescriptor2 = r16.f۳۹۹۳r;
            p۰۴۵m2.j.c(parcelFileDescriptor2);
            if (!TProxyService.TProxyStartService(absolutePath2, parcelFileDescriptor2.getFd())) {
                throw new IllegalStateException("hev-socks5-tunnel could not start".toString());
            }
            str2 = "hev-running";
        }
        r16.l(str2);
        r16.l("core-start");
        V1 v4 = V1.f۳۶۱۱a;
        V1.f۳۶۱۹i = new C۰۲۷۷i0(r16, 1);
        T1 t1G = v4.g(str);
        if (t1G instanceof R1) {
            throw new IllegalStateException(((R1) t1G).f۳۵۸۰a.toString());
        }
        if (!t1G.equals(S1.f۳۵۸۷a)) {
            throw new B1.c();
        }
        r16.l("core-running");
        if (num != null) {
            if (!n(num.intValue())) {
                throw new IllegalStateException(("Local proxy port " + num + " is not accepting connections (the tunnel data path did not come up)").toString());
            }
            L.f۳۵۲۶a.b("XRAY", "Local proxy port " + num + " is accepting connections");
        }
        r16.l("connected");
    }

    public static void h(VpnService.Builder builder) {
        H1.o oVarA = H1.m.a();
        int i3 = oVarA.f۳۱۹۱E;
        Set set = oVarA.f۳۱۹۲F;
        if (i3 == 1) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    builder.addDisallowedApplication((String) it.next());
                } catch (Throwable th) {
                    Y0.d.s(th);
                }
            }
            return;
        }
        if (i3 != 2) {
            return;
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            try {
                builder.addAllowedApplication((String) it2.next());
            } catch (Throwable th2) {
                Y0.d.s(th2);
            }
        }
    }

    public static boolean k(String str) {
        if (str.length() <= 0) {
            return false;
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (!Character.isDigit(cCharAt) && !p۰۷۱u2.g.z(".:abcdefABCDEF", cCharAt)) {
                return false;
            }
        }
        return p۰۷۱u2.g.z(str, '.') || p۰۷۱u2.g.z(str, ':');
    }

    public static boolean n(int i3) {
        Object objS;
        int i4 = 0;
        while (i4 < 2) {
            try {
                Socket socket = new Socket();
                try {
                    socket.connect(new InetSocketAddress("127.0.0.1", i3), 1200);
                    X.d.q(socket, null);
                    objS = Boolean.TRUE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        X.d.q(socket, th);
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
            if (((Boolean) objS).booleanValue()) {
                return true;
            }
            i4++;
            if (i4 < 2) {
                try {
                    Thread.sleep(250L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return false;
    }

    public static /* synthetic */ void s(AbstractC۰۳۲۴z0 r3, boolean z3, int i3) {
        if ((i3 & 1) != 0) {
            z3 = true;
        }
        r3.r(z3, (i3 & 2) != 0, true);
    }

    public abstract K i();

    /* JADX WARN: Code duplicated, block: B:73:0x018d A[PHI: r9
  0x018d: PHI (r9v11 java.lang.Integer) = (r9v4 java.lang.Integer), (r9v7 java.lang.Integer) binds: [B:72:0x018b, B:79:0x019e] A[DONT_GENERATE, DONT_INLINE]] */
    public final int j(Intent intent) {
        Object objS;
        Object objS2;
        Object objS3;
        C۰۲۹۰m1 r14;
        Object objS4;
        C۰۲۹۰m1 r3;
        int iIntValue;
        int iIntValue2;
        Notification notificationBuild;
        if (this.f۳۹۹۴s != null) {
            L.f۳۵۲۶a.b("VPN", "Start ignored: a session is already running (" + this.f۳۹۹۵t + ")");
            return 1;
        }
        if (!this.f۳۹۸۷l.compareAndSet(false, true)) {
            L.f۳۵۲۶a.b("VPN", "Start already in progress; duplicate start dropped");
            return 2;
        }
        String stringExtra = intent.getStringExtra("settings_json");
        Object objS5 = Y1.n.f۶۷۷۲a;
        if (stringExtra != null) {
            try {
                H1.o oVarE = H1.t.e(new JSONObject(stringExtra), new H1.o(-1, false));
                p۰۹۰z2.V v3 = H1.m.f۳۱۸۴d;
                v3.getClass();
                v3.l(null, oVarE);
                objS = objS5;
            } catch (Throwable th) {
                objS = Y0.d.s(th);
            }
            Throwable thA = Y1.j.a(objS);
            if (thA != null) {
                A.k.q("Settings snapshot rejected: ", thA.getMessage(), L.f۳۵۲۶a, "VPN");
            }
        }
        this.f۳۹۷۹A = intent.getBooleanExtra("panel_doh_overridden", false);
        this.f۴۰۰۱z = intent.getStringExtra("panel_doh_url");
        String stringExtra2 = intent.getStringExtra("engine");
        if (stringExtra2 == null) {
            stringExtra2 = "XRAY";
        }
        String str = stringExtra2;
        try {
            objS2 = K.valueOf(str);
        } catch (Throwable th2) {
            objS2 = Y0.d.s(th2);
        }
        if (Y1.j.a(objS2) != null) {
            this.f۳۹۸۷l.set(false);
            p۰۴۱l2.c cVar = E.f۳۴۳۵a;
            E.m(new C("Unknown engine: ".concat(str)));
            stopSelf();
            return 2;
        }
        K k2 = (K) objS2;
        if (k2 != i()) {
            this.f۳۹۸۷l.set(false);
            L.f۳۵۲۶a.b("VPN", "Start for " + k2.name() + " delivered to the " + i().name() + " service; refused");
            p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
            String strName = k2.name();
            StringBuilder sb = new StringBuilder("Engine service mismatch: ");
            sb.append(strName);
            E.m(new C(sb.toString()));
            stopSelf();
            return 2;
        }
        String stringExtra3 = intent.getStringExtra("config");
        String str2 = stringExtra3 == null ? "" : stringExtra3;
        String stringExtra4 = intent.getStringExtra("name");
        String str3 = stringExtra4 != null ? stringExtra4 : "";
        boolean booleanExtra = intent.getBooleanExtra("proxy_only", false);
        String stringExtra5 = intent.getStringExtra("server_json");
        if (stringExtra5 != null) {
            try {
                objS3 = H1.t.c(new JSONObject(stringExtra5));
            } catch (Throwable th3) {
                objS3 = Y0.d.s(th3);
            }
            if (objS3 instanceof Y1.i) {
                objS3 = null;
            }
            r14 = (C۰۲۹۰m1) objS3;
        } else {
            r14 = null;
        }
        String stringExtra6 = intent.getStringExtra("aether_exit_json");
        if (stringExtra6 != null) {
            try {
                objS4 = H1.t.c(new JSONObject(stringExtra6));
            } catch (Throwable th4) {
                objS4 = Y0.d.s(th4);
            }
            if (objS4 instanceof Y1.i) {
                objS4 = null;
            }
            r3 = (C۰۲۹۰m1) objS4;
        } else {
            r3 = null;
        }
        this.f۳۹۹۲q = r3;
        if (p۰۷۱u2.g.H(str2)) {
            this.f۳۹۸۷l.set(false);
            p۰۴۱l2.c cVar3 = E.f۳۴۳۵a;
            E.m(new C("Empty config"));
            stopSelf();
            return 2;
        }
        H1.o oVarA = H1.m.a();
        int intExtra = intent.getIntExtra("socks_port", -1);
        Integer numValueOf = Integer.valueOf(intExtra);
        if (1 > intExtra || intExtra >= 65536) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            int i3 = oVarA.f۳۱۹۸L;
            numValueOf = Integer.valueOf(i3);
            if (1 > i3 || i3 >= 65536) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 10808;
            }
        }
        this.f۳۹۹۹x = iIntValue;
        int intExtra2 = intent.getIntExtra("http_port", -1);
        Integer numValueOf2 = Integer.valueOf(intExtra2);
        if (1 > intExtra2 || intExtra2 >= 65536) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        } else {
            int i4 = oVarA.f۳۱۹۹M;
            Integer numValueOf3 = Integer.valueOf(i4);
            if (1 > i4 || i4 >= 65536) {
                numValueOf3 = null;
            }
            iIntValue2 = numValueOf3 != null ? numValueOf3.intValue() : 10809;
        }
        this.f۴۰۰۰y = iIntValue2;
        p۰۴۱l2.c cVar4 = E.f۳۴۳۵a;
        E.f۳۴۴۴j = o(k2, r14);
        C۰۲۹۰m1 r27 = r14;
        try {
            p۰۳۴j2.k.U(C1.t(this), C1.r(new C۰۲۹۳n1(k2, str2, str3, booleanExtra, stringExtra5, stringExtra, this.f۴۰۰۱z, this.f۳۹۷۹A, this.f۳۹۹۹x, this.f۴۰۰۰y, stringExtra6)));
        } catch (Throwable th5) {
            objS5 = Y0.d.s(th5);
        }
        Throwable thA2 = Y1.j.a(objS5);
        if (thA2 != null) {
            A.k.q("Session payload could not be saved: ", thA2.getMessage(), L.f۳۵۲۶a, "VPN");
        }
        int iIncrementAndGet = this.f۳۹۸۸m.incrementAndGet();
        F1 f3 = this.f۳۹۸۵j;
        if (f3 == null) {
            p۰۴۵m2.j.j("notifier");
            throw null;
        }
        f3.f۳۴۶۹f = (r27 == null || !r27.b()) ? null : H1.m.b(this).getString(R.string.notif_aether_connecting);
        f3.f۳۴۶۷d = f3.a(str3);
        f3.f۳۴۶۸e = true;
        Notification.Builder builder = f3.f۳۴۶۷d;
        if (builder == null || (notificationBuild = builder.build()) == null) {
            notificationBuild = null;
        } else {
            notificationBuild.flags |= 8;
        }
        if (notificationBuild != null) {
            int i5 = Build.VERSION.SDK_INT;
            AbstractC۰۳۲۴z0 r4 = f3.f۳۴۶۴a;
            if (i5 >= 34) {
                r4.startForeground(1001, notificationBuild, 1073741824);
            } else {
                r4.startForeground(1001, notificationBuild);
            }
        }
        f3.f();
        f3.e((D) E.f۳۴۴۱g.getValue(), 0.0d, 0.0d);
        f3.g();
        p۰۴۱l2.c cVar5 = E.f۳۴۳۵a;
        E.m(new A(str3));
        AbstractC۰۸۸۳z.r(this.f۳۹۸۳h, null, 0, new C۰۲۹۲n0(this, r27, k2, str2, booleanExtra, iIncrementAndGet, str3, null), 3);
        return 1;
    }

    public final void l(String str) {
        try {
            p۰۳۴j2.k.U(new File(getFilesDir(), "xray-start-step.txt"), str);
        } catch (Throwable th) {
            Y0.d.s(th);
        }
    }

    public final int m() {
        H1.o oVarA = H1.m.a();
        int i3 = oVarA.f۳۱۸۹B;
        Integer numValueOf = Integer.valueOf(i3);
        if (576 > i3 || i3 >= 9001) {
            numValueOf = null;
        }
        VpnService.Builder builderAddDnsServer = new VpnService.Builder(this).setSession("NightLineNG").setMtu(numValueOf != null ? numValueOf.intValue() : 1500).addAddress("172.19.0.1", 30).addRoute("0.0.0.0", 0).addDnsServer("172.19.0.2");
        p۰۴۵m2.j.e(builderAddDnsServer, "addDnsServer(...)");
        if (oVarA.f۳۲۲۴f0) {
            builderAddDnsServer.addAddress("fdfe:dcba:9876::1", 126);
            builderAddDnsServer.addRoute("::", 0);
            builderAddDnsServer.addDnsServer("fdfe:dcba:9876::2");
        }
        if (oVarA.f۳۱۹۱E != 2) {
            builderAddDnsServer.addDisallowedApplication(getPackageName());
        }
        h(builderAddDnsServer);
        ParcelFileDescriptor parcelFileDescriptorEstablish = builderAddDnsServer.establish();
        if (parcelFileDescriptorEstablish == null) {
            throw new IllegalStateException("Could not establish the TUN interface".toString());
        }
        this.f۳۹۹۳r = parcelFileDescriptorEstablish;
        return parcelFileDescriptorEstablish.detachFd();
    }

    public final int o(K k2, C۰۲۹۰m1 r3) {
        K kH;
        if (r3 != null) {
            p۰۴۱l2.c cVar = E.f۳۴۳۵a;
            kH = E.h(r3);
        } else {
            kH = null;
        }
        if (kH != null) {
            return 0;
        }
        if (k2 == K.f۳۵۱۳h) {
            return this.f۴۰۰۰y;
        }
        if (k2 == K.f۳۵۱۴i) {
            return this.f۳۹۹۹x;
        }
        return 2080;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f۳۹۷۷F = this;
        this.f۳۹۸۵j = new F1(this, i(), this.f۳۹۸۳h);
        boolean z3 = J1.f۳۵۱۱a;
        final K kI = i();
        p۰۴۵m2.j.f(kI, "engine");
        final Context applicationContext = getApplicationContext();
        final AtomicLong atomicLong = new AtomicLong(0L);
        final String str = Process.myPid() + "-" + System.currentTimeMillis() + "-" + System.nanoTime();
        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
        E.f۳۴۴۵k = new p۰۴۱l2.f() { // from class: I1.G1
            /* JADX WARN: Code duplicated, block: B:18:0x0118  */
            /* JADX WARN: Code duplicated, block: B:32:0x0132 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:33:0x012c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:34:0x0140 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:35:0x0136 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:36:0x0144 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:38:0x0112 A[SYNTHETIC] */
            @Override // p۰۴۱l2.f
            public final Object f(Object obj, Object obj2, Object obj3) {
                String strName;
                Intent intent;
                String str2;
                Object value;
                K k2 = kI;
                AtomicLong atomicLong2 = atomicLong;
                String str3 = str;
                Context context = applicationContext;
                D d3 = (D) obj;
                Y1.g gVar = (Y1.g) obj2;
                Long l3 = (Long) obj3;
                l3.getClass();
                p۰۴۵m2.j.f(d3, "state");
                p۰۴۵m2.j.f(gVar, "traffic");
                long jLongValue = ((Number) gVar.f۶۷۶۱h).longValue();
                long jLongValue2 = ((Number) gVar.f۶۷۶۲i).longValue();
                String strName2 = k2.name();
                long jIncrementAndGet = atomicLong2.incrementAndGet();
                p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
                int i3 = E.f۳۴۴۴j;
                p۰۴۵m2.j.f(strName2, "sender");
                p۰۴۵m2.j.f(str3, "epoch");
                Y1.g[] gVarArr = {new Y1.g("up", Long.valueOf(jLongValue)), new Y1.g("down", Long.valueOf(jLongValue2)), new Y1.g("since", l3), new Y1.g("sender", strName2), new Y1.g("seq", Long.valueOf(jIncrementAndGet)), new Y1.g("proxyPort", Integer.valueOf(i3)), new Y1.g("epoch", str3)};
                LinkedHashMap linkedHashMap = new LinkedHashMap(Z1.D.R(7));
                Z1.D.T(linkedHashMap, gVarArr);
                String str4 = "kind";
                if (!d3.equals(B.f۳۴۰۵a)) {
                    if (d3 instanceof A) {
                        linkedHashMap.put("kind", "CONNECTING");
                        linkedHashMap.put("name", ((A) d3).f۳۴۰۱a);
                    } else if (d3 instanceof C۰۳۲۳z) {
                        linkedHashMap.put("kind", "CONNECTED");
                        C۰۳۲۳z r5 = (C۰۳۲۳z) d3;
                        linkedHashMap.put("name", r5.f۳۹۷۵a);
                        strName = r5.f۳۹۷۶b.name();
                        str4 = "engine";
                    } else {
                        if (!(d3 instanceof C)) {
                            throw new B1.c();
                        }
                        linkedHashMap.put("kind", "ERROR");
                        linkedHashMap.put("message", ((C) d3).f۳۴۱۴a);
                    }
                    String packageName = context.getPackageName();
                    p۰۴۵m2.j.e(packageName, "getPackageName(...)");
                    intent = new Intent("com.youdidking.nightlineng.bridge.STATE").setPackage(packageName);
                    p۰۴۵m2.j.e(intent, "setPackage(...)");
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        str2 = (String) entry.getKey();
                        value = entry.getValue();
                        if (value instanceof String) {
                            intent.putExtra(str2, (String) value);
                        } else if (value instanceof Long) {
                            intent.putExtra(str2, ((Number) value).longValue());
                        } else if (value instanceof Integer) {
                            intent.putExtra(str2, ((Number) value).intValue());
                        }
                    }
                    context.sendBroadcast(intent);
                    return Y1.n.f۶۷۷۲a;
                }
                strName = "DISCONNECTED";
                linkedHashMap.put(str4, strName);
                String packageName2 = context.getPackageName();
                p۰۴۵m2.j.e(packageName2, "getPackageName(...)");
                intent = new Intent("com.youdidking.nightlineng.bridge.STATE").setPackage(packageName2);
                p۰۴۵m2.j.e(intent, "setPackage(...)");
                while (r2.hasNext()) {
                    str2 = (String) entry.getKey();
                    value = entry.getValue();
                    if (value instanceof String) {
                        intent.putExtra(str2, (String) value);
                    } else if (value instanceof Long) {
                        intent.putExtra(str2, ((Number) value).longValue());
                    } else if (value instanceof Integer) {
                        intent.putExtra(str2, ((Number) value).intValue());
                    }
                }
                context.sendBroadcast(intent);
                return Y1.n.f۶۷۷۲a;
            }
        };
        L l3 = L.f۳۵۲۶a;
        L.f۳۵۳۰e = new E1.o(2, applicationContext);
        p۰۵۳o2.a.m0(applicationContext, new I1(0), new IntentFilter("com.youdidking.nightlineng.bridge.QUERY"));
    }

    @Override // android.app.Service
    public final void onDestroy() throws IllegalAccessException, InvocationTargetException {
        if (f۳۹۷۷F == this) {
            f۳۹۷۷F = null;
        }
        F1 f3 = this.f۳۹۸۵j;
        if (f3 != null) {
            p۰۷۸w2.n0 n0Var = f3.f۳۴۷۰g;
            if (n0Var != null) {
                n0Var.b(null);
            }
            f3.f۳۴۷۰g = null;
            f3.d();
        }
        try {
            q();
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        super.onDestroy();
    }

    @Override // android.net.VpnService
    public final void onRevoke() {
        q();
        super.onRevoke();
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i4) {
        Notification notificationBuild;
        String string;
        boolean z3;
        EnumC۰۲۶۹f1 r3;
        int iJ = 1;
        if (this.f۳۹۹۴s != null || this.f۳۹۸۷l.get()) {
            F1 f3 = this.f۳۹۸۵j;
            if (f3 == null) {
                p۰۴۵m2.j.j("notifier");
                throw null;
            }
            if (f3.f۳۴۶۷d == null) {
                D d3 = (D) E.f۳۴۴۱g.getValue();
                if (d3 instanceof A) {
                    string = ((A) d3).f۳۴۰۱a;
                } else if (d3 instanceof C۰۳۲۳z) {
                    string = ((C۰۳۲۳z) d3).f۳۹۷۵a;
                } else {
                    string = f3.f۳۴۶۴a.getString(R.string.app_name);
                    p۰۴۵m2.j.e(string, "getString(...)");
                }
                f3.f۳۴۶۷d = f3.a(string);
            }
            f3.f۳۴۶۸e = true;
            Notification.Builder builder = f3.f۳۴۶۷d;
            if (builder == null || (notificationBuild = builder.build()) == null) {
                notificationBuild = null;
            } else {
                notificationBuild.flags |= 8;
            }
            if (notificationBuild != null) {
                int i5 = Build.VERSION.SDK_INT;
                AbstractC۰۳۲۴z0 r4 = f3.f۳۴۶۴a;
                if (i5 >= 34) {
                    r4.startForeground(1001, notificationBuild, 1073741824);
                } else {
                    r4.startForeground(1001, notificationBuild);
                }
            }
            f3.g();
        }
        if (intent == null || p۰۴۵m2.j.a(intent.getAction(), "android.net.VpnService")) {
            this.f۳۹۸۷l.set(false);
            if (this.f۳۹۹۴s != null) {
                return 1;
            }
            C۰۲۹۳n1 r8 = C1.z(this);
            if (r8 == null || r8.f۳۸۵۴a != i() || !(!p۰۷۱u2.g.H(r8.f۳۸۵۵b))) {
                stopSelf();
                return 2;
            }
            L.f۳۵۲۶a.b("VPN", "System restart: rebuilding the persisted session (" + r8.f۳۸۵۶c + ")");
            return j(r8.a());
        }
        String action = intent.getAction();
        if (action == null) {
            return 2;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -98981238) {
            if (iHashCode != 1720565063) {
                if (iHashCode == 1797896093 && action.equals("com.youdidking.nightlineng.action.START")) {
                    return j(intent);
                }
                return 2;
            }
            if (!action.equals("com.youdidking.nightlineng.action.STOP")) {
                return 2;
            }
            q();
            return 2;
        }
        if (!action.equals("com.youdidking.nightlineng.action.RESTART")) {
            return 2;
        }
        C۰۲۹۳n1 r5 = C1.z(this);
        boolean z4 = this.f۳۹۹۴s != null;
        boolean z5 = this.f۳۹۸۷l.get();
        if (r5 == null) {
            z3 = false;
        } else if (r5.f۳۸۵۴a == i()) {
            z3 = true;
        } else {
            z3 = false;
        }
        String stringExtra = intent.getStringExtra("config");
        if (z4 || z5 || z3) {
            r3 = EnumC۰۲۶۹f1.f۳۷۱۱h;
        } else {
            r3 = (stringExtra == null || p۰۷۱u2.g.H(stringExtra)) ? EnumC۰۲۶۹f1.f۳۷۱۳j : EnumC۰۲۶۹f1.f۳۷۱۲i;
        }
        int iOrdinal = r3.ordinal();
        if (iOrdinal == 0) {
            AbstractC۰۸۸۳z.r(this.f۳۹۸۳h, null, 0, new C۰۲۸۹m0(this, intent.getStringExtra("settings_json"), null), 3);
        } else if (iOrdinal == 1) {
            iJ = j(intent);
        } else {
            if (iOrdinal != 2) {
                throw new B1.c();
            }
            L.f۳۵۲۶a.b("VPN", "Restart ignored: no session to restart");
            stopSelf();
            iJ = 2;
        }
        return iJ;
    }

    public final void p(C۰۲۹۰m1 r11, List list, int i3) {
        Object uVar;
        boolean z3;
        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
        Integer numB = E.b(r11, list);
        if (numB != null) {
            Map map = AbstractC۰۳۲۵a.f۴۱۱۴a;
            int iIntValue = numB.intValue();
            if (!list.contains("--upstream")) {
                list = Z1.n.q0(list, Z1.o.S("--upstream", A.k.d(iIntValue, "socks5://127.0.0.1:")));
            }
        }
        J1.w wVar = J1.w.f۴۲۱۰a;
        J1.w.f۴۲۱۵f = new C۰۲۸۳k0(this, i3);
        synchronized (wVar) {
            try {
                J1.w.n();
                J1.w.f۴۲۱۹j = false;
                J1.w.f۴۲۲۰k = null;
                J1.w.f۴۲۱۸i = false;
                ArrayList arrayList = J1.B.f۴۰۶۱a;
                J1.B.c(AbstractC۰۳۳۱g.d(this), new File(getFilesDir(), "aether-renewal"), new File(getFilesDir(), "aether-previous"));
                int iD = AbstractC۰۳۲۵a.d(list);
                try {
                    J1.w.f۴۲۱۴e = list;
                    Process processL = J1.w.l(this, list, true, null);
                    if (processL == null) {
                        uVar = new J1.u("Aether core could not be started");
                    } else {
                        J1.w.f۴۲۱۳d = processL;
                        L.f۳۵۲۶a.b("AETHER", "Aether core started for " + r11.f۳۷۹۱b);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        EnumC۰۳۲۶b r13 = AbstractC۰۳۲۵a.h(list);
                        EnumC۰۳۲۶b r8 = EnumC۰۳۲۶b.f۴۱۱۷j;
                        long j3 = jCurrentTimeMillis + (r13 != r8 ? 180000L : AbstractC۰۳۲۵a.l(list) != r8 ? 120000L : 60000L);
                        boolean z4 = AbstractC۰۳۲۵a.h(list) == EnumC۰۳۲۶b.f۴۱۱۸k || AbstractC۰۳۲۵a.h(list) == EnumC۰۳۲۶b.f۴۱۲۰m;
                        while (true) {
                            if (System.currentTimeMillis() < j3) {
                                try {
                                    processL.exitValue();
                                    z3 = false;
                                } catch (IllegalThreadStateException unused) {
                                    z3 = true;
                                }
                                if (!z3) {
                                    J1.w.k(processL);
                                    String strK0 = Z1.n.k0(J1.w.c(3), " · ", null, null, null, 62);
                                    J1.w.n();
                                    uVar = new J1.u(strK0.length() > 0 ? "Aether core stopped: " + strK0 : "Aether core stopped before it was ready");
                                    break;
                                }
                                if (!J1.w.a(iD) || (z4 && !J1.w.f۴۲۱۸i)) {
                                    Thread.sleep(300L);
                                } else {
                                    J1.w.q(processL);
                                    uVar = new J1.v(iD);
                                }
                            } else {
                                L.f۳۵۲۶a.b("AETHER", "Aether core did not become ready in time; last output:");
                                for (String str : J1.w.c(10)) {
                                    L.f۳۵۲۶a.b("AETHER", "aether| " + str);
                                }
                                J1.w.n();
                                uVar = new J1.u("Aether core did not become ready in time");
                            }
                        }
                    }
                } catch (Exception e3) {
                    L.f۳۵۲۶a.b("AETHER", "Aether start failed: " + e3.getMessage());
                    J1.w.n();
                    uVar = new J1.u("Aether core could not be started: " + e3.getMessage());
                }
                break;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (uVar instanceof J1.v) {
            this.f۳۹۹۱p = r11;
            L.f۳۵۲۶a.b("VPN", "Aether session ready on port " + ((J1.v) uVar).f۴۲۰۹a);
            return;
        }
        if (!(uVar instanceof J1.u)) {
            throw new B1.c();
        }
        J1.w.f۴۲۱۵f = null;
        Context contextB = H1.m.b(this);
        String str2 = J1.w.f۴۲۲۰k;
        if (str2 != null) {
            String string = contextB.getString(R.string.aether_core_stopped_chain_ended, str2);
            p۰۴۵m2.j.e(string, "getString(...)");
            throw new IllegalStateException(string.toString());
        }
        if (!J1.w.f۴۲۱۹j) {
            throw new IllegalStateException(((J1.u) uVar).f۴۲۰۸a.toString());
        }
        String string2 = contextB.getString(R.string.aether_no_ech_key);
        p۰۴۵m2.j.e(string2, "getString(...)");
        throw new IllegalStateException(string2.toString());
    }

    public final void q() {
        if (!p۰۴۵m2.j.a(Looper.myLooper(), Looper.getMainLooper())) {
            s(this, false, 7);
        } else {
            AbstractC۰۸۸۳z.r(this.f۳۹۸۳h, null, 0, new C۰۳۲۲y0(this, null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    public final void r(boolean z3, boolean z4, boolean z5) {
        boolean z6;
        synchronized (this.f۳۹۸۶k) {
            try {
                this.f۳۹۸۸m.incrementAndGet();
                t();
                if (z3) {
                    C1.k(this, i());
                }
                p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                E.f۳۴۴۴j = 0;
                this.f۳۹۹۶u = "";
                this.f۳۹۹۷v = null;
                this.f۳۹۹۸w = false;
                p۰۷۸w2.n0 n0Var = this.f۳۹۸۴i;
                if (n0Var != null) {
                    n0Var.b(null);
                }
                K kI = i();
                K k2 = K.f۳۵۱۳h;
                if (kI != k2) {
                    z6 = false;
                } else {
                    if (this.f۳۹۹۴s != k2) {
                        V1 v3 = V1.f۳۶۱۱a;
                        if (!V1.d()) {
                            z6 = false;
                        }
                    }
                    z6 = true;
                }
                int iOrdinal = i().ordinal();
                if (iOrdinal == 0) {
                    J1.w wVar = J1.w.f۴۲۱۰a;
                    J1.w.f۴۲۱۵f = null;
                    try {
                        J1.w.m();
                    } catch (Throwable th) {
                        Y0.d.s(th);
                    }
                    this.f۳۹۹۱p = null;
                    this.f۳۹۹۲q = null;
                    try {
                        TProxyService.TProxyStopService();
                    } catch (Throwable th2) {
                        Y0.d.s(th2);
                    }
                    if (z6) {
                        AtomicReference atomicReference = (AtomicReference) V1.f۳۶۱۳c.f۲۳۱h;
                        F f3 = F.f۳۴۵۸j;
                        F f4 = F.f۳۴۵۹k;
                        while (true) {
                            if (!atomicReference.compareAndSet(f3, f4)) {
                                if (atomicReference.get() != f3) {
                                    F f5 = F.f۳۴۵۷i;
                                    F f6 = F.f۳۴۵۹k;
                                    do {
                                        if (atomicReference.compareAndSet(f5, f6)) {
                                        }
                                    } while (atomicReference.get() == f5);
                                }
                            }
                            AbstractC۰۸۸۳z.r(V1.f۳۶۱۴d, null, 0, new U1(2, null), 3);
                            break;
                        }
                    }
                    l("stopped");
                    this.f۳۹۸۲E = null;
                    p۰۷۸w2.n0 n0Var2 = this.f۳۹۹۰o;
                    if (n0Var2 != null) {
                        n0Var2.b(null);
                    }
                    this.f۳۹۹۰o = null;
                    try {
                        K1.k kVar = this.f۳۹۸۹n;
                        if (kVar != null) {
                            kVar.f();
                        }
                    } catch (Throwable th3) {
                        Y0.d.s(th3);
                    }
                    this.f۳۹۸۹n = null;
                } else if (iOrdinal == 1) {
                    C۰۳۱۱u.f۳۹۴۲o = null;
                    try {
                        Z z7 = Z.f۳۶۴۳a;
                        Process process = Z.f۳۶۴۴b;
                        if (process != null) {
                            Z.f۳۶۴۴b = null;
                            Z.a(process);
                            L.f۳۵۲۶a.b("MASQUE", "usque stopped");
                        }
                    } catch (Throwable th4) {
                        Y0.d.s(th4);
                    }
                    try {
                        try {
                            CommandClient commandClient = C۰۳۱۱u.f۳۹۳۸k;
                            if (commandClient != null) {
                                commandClient.disconnect();
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            Y0.d.s(th);
                        }
                    } catch (Throwable th6) {
                        Y0.d.s(th6);
                    }
                    C۰۳۱۱u.f۳۹۳۸k = null;
                    try {
                        CommandServer commandServer = C۰۳۱۱u.f۳۹۳۷j;
                        if (commandServer != null) {
                            commandServer.closeService();
                        }
                    } catch (Throwable th7) {
                        Y0.d.s(th7);
                    }
                    try {
                        CommandServer commandServer2 = C۰۳۱۱u.f۳۹۳۷j;
                        if (commandServer2 != null) {
                            commandServer2.close();
                        }
                    } catch (Throwable th8) {
                        Y0.d.s(th8);
                    }
                    C۰۳۱۱u.f۳۹۳۷j = null;
                    p۰۸۷z.s sVar = C۰۳۱۱u.f۳۹۴۱n;
                    if (sVar != null) {
                        J j3 = (J) sVar.f۱۲۳۰۶j;
                        if (j3 != null) {
                            j3.c();
                        }
                        sVar.f۱۲۳۰۶j = null;
                    }
                    C۰۳۱۱u.f۳۹۴۱n = null;
                } else {
                    if (iOrdinal != 2) {
                        throw new B1.c();
                    }
                    try {
                        ClashEngine.INSTANCE.stop();
                    } catch (Throwable th9) {
                        th = th9;
                        Y0.d.s(th);
                    }
                }
                if (this.f۳۹۹۴s != null) {
                    L.f۳۵۲۶a.b("VPN", "Disconnected: " + this.f۳۹۹۵t);
                }
                this.f۳۹۹۴s = null;
                if (z4) {
                    p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
                    E.m(B.f۳۴۰۵a);
                }
                if (z5) {
                    F1 f7 = this.f۳۹۸۵j;
                    if (f7 == null) {
                        p۰۴۵m2.j.j("notifier");
                        throw null;
                    }
                    f7.d();
                }
                if (z3) {
                    stopSelf();
                }
                if (z6) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                try {
                    ParcelFileDescriptor parcelFileDescriptor = this.f۳۹۹۳r;
                    if (parcelFileDescriptor != null) {
                        parcelFileDescriptor.close();
                    }
                } catch (Throwable th10) {
                    Y0.d.s(th10);
                }
                this.f۳۹۹۳r = null;
            } catch (Throwable th11) {
                throw th11;
            }
        }
    }

    public final void t() throws IllegalAccessException, InvocationTargetException {
        p۰۷۸w2.n0 n0Var = this.f۳۹۸۱D;
        if (n0Var != null) {
            n0Var.b(null);
        }
        this.f۳۹۸۱D = null;
        C۰۲۷۴h0 r3 = this.C;
        synchronized (r3) {
            r3.f۳۷۲۹h = null;
        }
        C۰۳۰۱q0 r4 = this.f۳۹۸۰B;
        if (r4 == null) {
            return;
        }
        this.f۳۹۸۰B = null;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(ConnectivityManager.class);
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(r4);
            }
        } catch (Throwable th) {
            Y0.d.s(th);
        }
    }
}
