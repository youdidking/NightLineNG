package M1;

import H1.H;
import H1.y;
import I1.A;
import I1.AbstractC۰۳۲۴z0;
import I1.B;
import I1.C;
import I1.C1;
import I1.C۰۲۷۵h1;
import I1.C۰۲۸۴k1;
import I1.C۰۲۹۰m1;
import I1.C۰۲۹۴o;
import I1.C۰۳۰۰q;
import I1.C۰۳۲۳z;
import I1.D;
import I1.E;
import I1.K;
import I1.L;
import Z1.C۰۴۳۷c;
import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import android.os.Build;
import com.youdidking.nightlineng.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p۰۹۰z2.G;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f۴۵۱۶a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f۴۵۱۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile K f۴۵۱۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile d f۴۵۱۹d;

    public static void c(e eVar, Context context, K k2, boolean z3, int i3) {
        K k3;
        Object objS;
        String str;
        boolean z4;
        String strE;
        Object next;
        d dVar;
        K k4 = (i3 & 2) != 0 ? null : k2;
        boolean z5 = (i3 & 4) != 0 ? false : z3;
        eVar.getClass();
        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
        C۰۲۹۰m1 r15 = E.l();
        if (r15 == null) {
            return;
        }
        y.f۳۳۰۲a.compareAndSet(true, false);
        if (k4 == null) {
            try {
                k3 = E.k(r15);
            } catch (Throwable th) {
                objS = Y0.d.s(th);
            }
        } else {
            k3 = k4;
        }
        if (k4 != null) {
            d dVar2 = f۴۵۱۹d;
            if (dVar2 != null) {
                ArrayList arrayListR0 = Z1.n.r0(dVar2.f۴۵۱۴b, k3);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str2 = dVar2.f۴۵۱۳a;
                p۰۴۵m2.j.f(str2, "serverId");
                dVar = new d(str2, arrayListR0, jCurrentTimeMillis);
            } else {
                dVar = null;
            }
            f۴۵۱۹d = dVar;
        } else if (z5) {
            Set set = C۰۳۰۰q.f۳۸۸۶a;
            f۴۵۱۹d = C۰۳۰۰q.a(H1.m.a()) ? new d(r15.f۳۷۸۹a, X.d.F(k3), System.currentTimeMillis()) : null;
        }
        C۰۲۷۵h1 r12 = ((k3 == K.f۳۵۱۳h || k3 == K.f۳۵۱۴i) && ((str = r15.f۳۷۶۴A) == null || p۰۷۱u2.g.H(str))) ? C۰۲۸۴k1.f۳۷۴۷a.b(H1.m.a().f۳۱۹۸L, H1.m.a().f۳۱۹۹M) : null;
        C۰۲۷۵h1 r3 = r12;
        Y1.g gVarD = E.d(r15, r12 != null ? Integer.valueOf(r12.f۳۷۳۰a) : null, r12 != null ? Integer.valueOf(r12.f۳۷۳۱b) : null, null, false, null, null, r12 != null ? Integer.valueOf(r12.f۳۷۳۰a) : null, H1.m.a().f۳۲۵۴v, k4, 120);
        K k5 = (K) gVarD.f۶۷۶۱h;
        String str3 = (String) gVarD.f۶۷۶۲i;
        p۰۱۹f2.b bVar = K.f۳۵۱۷l;
        bVar.getClass();
        C۰۴۳۷c r6 = new C۰۴۳۷c(0, bVar);
        while (r6.hasNext()) {
            K k6 = (K) r6.next();
            if (k6 != k5) {
                try {
                    AbstractC۰۳۲۴z0 r8 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
                    context.stopService(new Intent(context, (Class<?>) C1.l(k6)));
                } catch (Throwable th2) {
                    Y0.d.s(th2);
                }
            }
        }
        AbstractC۰۳۲۴z0 r4 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
        Intent intent = new Intent(context, (Class<?>) C1.l(k5));
        intent.setAction("com.youdidking.nightlineng.action.START");
        intent.putExtra("engine", k5.name());
        intent.putExtra("config", str3);
        intent.putExtra("name", r15.f۳۷۹۱b);
        intent.putExtra("server_id", r15.f۳۷۸۹a);
        intent.putExtra("proxy_only", H1.m.a().f۳۲۵۴v);
        intent.putExtra("settings_json", H1.t.i(H1.m.a()).toString());
        intent.putExtra("server_json", H1.t.d(r15).toString());
        if (r15.b()) {
            z4 = true;
            if (!p۰۷۱u2.g.H(r15.f۳۸۰۶i0)) {
                Iterator it = ((Iterable) E.f۳۴۳۷c.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    C۰۲۹۰m1 r9 = (C۰۲۹۰m1) next;
                    if (p۰۴۵m2.j.a(r9.f۳۷۹۱b, r15.f۳۸۰۶i0) && !r9.b()) {
                        break;
                    }
                }
                C۰۲۹۰m1 r7 = (C۰۲۹۰m1) next;
                if (r7 != null) {
                    intent.putExtra("aether_exit_json", H1.t.d(r7).toString());
                }
            }
        } else {
            z4 = true;
        }
        if (H1.m.a().f۳۱۹۵I) {
            H h3 = H.f۳۰۵۰a;
            strE = H.e();
        } else {
            strE = null;
        }
        intent.putExtra("panel_doh_overridden", z4);
        if (strE != null) {
            intent.putExtra("panel_doh_url", strE);
        }
        if (r3 != null) {
            intent.putExtra("socks_port", r3.f۳۷۳۰a);
            intent.putExtra("http_port", r3.f۳۷۳۱b);
        }
        f۴۵۱۸c = k5;
        try {
            context.getSharedPreferences("vpn_control", 0).edit().putString("last_engine", k5.name()).apply();
        } catch (Throwable th3) {
            Y0.d.s(th3);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            U0.a.b(context, intent);
        } else {
            context.startService(intent);
        }
        objS = Y1.n.f۶۷۷۲a;
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("Connect failed: ", thA.getMessage(), L.f۳۵۲۶a, "VPN");
            p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
            String message = thA.getMessage();
            if (message == null) {
                message = "Start failed";
            }
            E.m(new C(message));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Context context, D d3) {
        Object obj;
        Set setN;
        K kH;
        p۰۴۵m2.j.f(context, "context");
        p۰۴۵m2.j.f(d3, "state");
        K k2 = null;
        Object obj2 = null;
        if ((d3 instanceof C۰۳۲۳z) || (d3 instanceof B)) {
            f۴۵۱۹d = null;
            return;
        }
        if (!(d3 instanceof A)) {
            if (!(d3 instanceof C)) {
                throw new B1.c();
            }
            d dVar = f۴۵۱۹d;
            if (dVar != null) {
                p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                if (E.f۳۴۴۱g.getValue() instanceof C) {
                    if (System.currentTimeMillis() - dVar.f۴۵۱۵c > 300000) {
                        f۴۵۱۹d = null;
                    } else {
                        H1.o oVarA = H1.m.a();
                        Set set = C۰۳۰۰q.f۳۸۸۶a;
                        if (C۰۳۰۰q.a(oVarA)) {
                            C۰۲۹۰m1 r4 = E.l();
                            byte b3 = r4 != null && p۰۴۵m2.j.a(r4.f۳۷۸۹a, dVar.f۴۵۱۳a);
                            if (r4 != null) {
                                K k3 = (K) Z1.n.e0(dVar.f۴۵۱۴b);
                                List list = dVar.f۴۵۱۴b;
                                p۰۴۵m2.j.f(k3, "resolvedFirst");
                                p۰۴۵m2.j.f(list, "tried");
                                if (r4.b()) {
                                    kH = K.f۳۵۱۳h;
                                    setN = Y0.d.N(kH);
                                } else {
                                    String str = r4.f۳۷۹۳c;
                                    if (p۰۴۵m2.j.a(str, "MASQUE")) {
                                        setN = Z1.H.X(K.f۳۵۱۴i, K.f۳۵۱۵j);
                                    } else {
                                        String str2 = r4.f۳۷۶۴A;
                                        if (str2 != null && !p۰۷۱u2.g.H(str2)) {
                                            kH = E.h(r4);
                                            if (kH == null) {
                                                kH = k3;
                                            }
                                            setN = Y0.d.N(kH);
                                        } else if (K1.e.c(r4, oVarA) instanceof K1.c) {
                                            String str3 = r4.f۳۸۰۱g;
                                            if (p۰۴۵m2.j.a(str3, "xhttp") || p۰۴۵m2.j.a(str3, "kcp")) {
                                                setN = Y0.d.N(K.f۳۵۱۳h);
                                            } else {
                                                p۰۰۲a2.h hVar = new p۰۰۲a2.h();
                                                if (C۰۳۰۰q.f۳۸۸۶a.contains(str)) {
                                                    hVar.add(K.f۳۵۱۳h);
                                                }
                                                if (C۰۳۰۰q.f۳۸۸۷b.contains(str)) {
                                                    hVar.add(K.f۳۵۱۴i);
                                                }
                                                if (C۰۳۰۰q.f۳۸۸۸c.contains(str)) {
                                                    hVar.add(K.f۳۵۱۵j);
                                                }
                                                setN = Y0.d.l(hVar);
                                            }
                                        } else {
                                            kH = K.f۳۵۱۳h;
                                            setN = Y0.d.N(kH);
                                        }
                                    }
                                }
                                List listS = Z1.o.S(K.f۳۵۱۳h, K.f۳۵۱۴i, K.f۳۵۱۵j);
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : listS) {
                                    K k4 = (K) obj3;
                                    if (setN.contains(k4) && k4 != k3) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (setN.contains(k3)) {
                                    arrayList = Z1.n.q0(X.d.F(k3), arrayList);
                                }
                                for (Object obj4 : arrayList) {
                                    if (!list.contains((K) obj4)) {
                                        obj2 = obj4;
                                        break;
                                    }
                                }
                                k2 = (K) obj2;
                            }
                            if (r4 != null && k2 != null) {
                                Set set2 = C۰۳۰۰q.f۳۸۸۶a;
                                int size = dVar.f۴۵۱۴b.size();
                                if (C۰۳۰۰q.a(oVarA) && 1 <= size && size < 2 && b3 != false) {
                                    K k5 = (K) Z1.n.l0(dVar.f۴۵۱۴b);
                                    String str4 = k5.name() + ">" + k2.name();
                                    String str5 = r4.f۳۷۹۱b;
                                    p۰۴۵m2.j.f(str4, "detail");
                                    p۰۴۵m2.j.f(str5, "name");
                                    H1.m.e(new C۰۲۹۴o(1, str4, str5));
                                    L.f۳۵۲۶a.b("VPN", "Automatic mode: " + k5.name() + " could not start '" + r4.f۳۷۹۱b + "'; trying " + k2.name());
                                    G g3 = w.f۴۵۶۲a;
                                    int iOrdinal = k5.ordinal();
                                    String str6 = "Xray-core";
                                    if (iOrdinal == 0) {
                                        obj = "Xray-core";
                                    } else if (iOrdinal == 1) {
                                        obj = "sing-box";
                                    } else {
                                        if (iOrdinal != 2) {
                                            throw new B1.c();
                                        }
                                        obj = "Mihomo";
                                    }
                                    int iOrdinal2 = k2.ordinal();
                                    if (iOrdinal2 != 0) {
                                        if (iOrdinal2 == 1) {
                                            str6 = "sing-box";
                                        } else {
                                            if (iOrdinal2 != 2) {
                                                throw new B1.c();
                                            }
                                            str6 = "Mihomo";
                                        }
                                    }
                                    String string = context.getString(R.string.auto_fallback_trying, obj, str6);
                                    p۰۴۵m2.j.e(string, "getString(...)");
                                    w.b(string);
                                    c(this, context, k2, false, 4);
                                }
                            }
                        } else {
                            f۴۵۱۹d = null;
                        }
                    }
                }
            }
        }
    }

    public final void b(Context context, boolean z3) {
        p۰۴۵m2.j.f(context, "context");
        if (f۴۵۱۷b) {
            f۴۵۱۷b = false;
            if (z3) {
                c(this, context, null, true, 2);
                return;
            }
            G g3 = w.f۴۵۶۲a;
            String string = context.getString(R.string.permission_denied);
            p۰۴۵m2.j.e(string, "getString(...)");
            w.c(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [I1.K] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v7, types: [I1.K] */
    /* JADX WARN: Type inference failed for: r1v8, types: [I1.K] */
    public final void d(Context context) {
        Object objS;
        Object objS2;
        p۰۴۵m2.j.f(context, "context");
        p۰۴۱l2.c cVar = E.f۳۴۳۵a;
        D d3 = (D) E.f۳۴۴۱g.getValue();
        Object obj = null;
        if (!(d3 instanceof C۰۳۲۳z) && !(d3 instanceof A)) {
            if (E.l() == null) {
                G g3 = w.f۴۵۶۲a;
                String string = context.getString(R.string.add_first_server);
                p۰۴۵m2.j.e(string, "getString(...)");
                w.c(string);
                return;
            }
            Intent intentPrepare = VpnService.prepare(context);
            if (intentPrepare == null) {
                c(this, context, null, true, 2);
                return;
            }
            f۴۵۱۷b = true;
            p۰۴۱l2.c cVar2 = E.f۳۴۳۵a;
            if (cVar2 != null) {
                cVar2.i(intentPrepare);
                return;
            } else {
                b(context, false);
                return;
            }
        }
        f۴۵۱۷b = false;
        f۴۵۱۹d = null;
        try {
            new File(context.getApplicationContext().getFilesDir(), "session-payload.json").delete();
        } catch (Throwable th) {
            Y0.d.s(th);
        }
        p۰۴۱l2.c cVar3 = E.f۳۴۳۵a;
        ?? r3 = E.f۳۴۴۸n;
        if (r3 == 0) {
            Object value = E.f۳۴۴۱g.getValue();
            C۰۳۲۳z r4 = value instanceof C۰۳۲۳z ? (C۰۳۲۳z) value : null;
            r3 = r4 != null ? r4.f۳۹۷۶b : 0;
            if (r3 == 0 && (r3 = f۴۵۱۸c) == 0) {
                try {
                    objS = context.getSharedPreferences("vpn_control", 0).getString("last_engine", null);
                } catch (Throwable th2) {
                    objS = Y0.d.s(th2);
                }
                if (objS instanceof Y1.i) {
                    objS = null;
                }
                String str = (String) objS;
                if (str != null) {
                    try {
                        objS2 = K.valueOf(str);
                    } catch (Throwable th3) {
                        objS2 = Y0.d.s(th3);
                    }
                    obj = (K) (objS2 instanceof Y1.i ? null : objS2);
                }
                r3 = obj;
            }
        }
        if (r3 != 0) {
            AbstractC۰۳۲۴z0 r5 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
            Intent intent = new Intent(context, (Class<?>) C1.l(r3));
            intent.setAction("com.youdidking.nightlineng.action.STOP");
            context.startService(intent);
            p۰۱۹f2.b bVar = K.f۳۵۱۷l;
            bVar.getClass();
            C۰۴۳۷c r6 = new C۰۴۳۷c(0, bVar);
            while (r6.hasNext()) {
                K k2 = (K) r6.next();
                if (k2 != r3) {
                    try {
                        AbstractC۰۳۲۴z0 r7 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
                        context.stopService(new Intent(context, (Class<?>) C1.l(k2)));
                    } catch (Throwable th4) {
                        Y0.d.s(th4);
                    }
                }
            }
        } else {
            p۰۱۹f2.b bVar2 = K.f۳۵۱۷l;
            bVar2.getClass();
            C۰۴۳۷c r8 = new C۰۴۳۷c(0, bVar2);
            while (r8.hasNext()) {
                K k3 = (K) r8.next();
                try {
                    AbstractC۰۳۲۴z0 r9 = AbstractC۰۳۲۴z0.f۳۹۷۷F;
                    context.stopService(new Intent(context, (Class<?>) C1.l(k3)));
                } catch (Throwable th5) {
                    Y0.d.s(th5);
                }
            }
        }
        p۰۴۱l2.c cVar4 = E.f۳۴۳۵a;
        E.m(B.f۳۴۰۵a);
    }
}
