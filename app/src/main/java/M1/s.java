package M1;

import E.AbstractC۰۱۱۷t;
import E.AbstractC۰۱۲۲u1;
import E.N1;
import H.AbstractC۰۲۰۹r0;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import H.X;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۲s0.M;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import s1.F;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۴۵۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f۴۵۵۲b;

    static {
        List listS = Z1.o.S(new t(R.string.nav_front, R.drawable.nl_ic_front, "home"), new t(R.string.nav_gazette, R.drawable.nl_ic_gazette, "servers"), new t(R.string.dispatch_title, R.drawable.nl_ic_dispatch, "subscriptions"), new t(R.string.desk_config, R.drawable.nl_ic_config, "settings"));
        f۴۵۵۱a = listS;
        ArrayList arrayList = new ArrayList(Z1.p.W(listS));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add(((t) it.next()).f۴۵۵۳a);
        }
        f۴۵۵۲b = Z1.n.C0(arrayList);
    }

    public static final void a(int i3, C۰۲۰۷q r5) {
        r5.b0(-318287961);
        if (i3 == 0 && r5.F()) {
            r5.U();
        } else {
            InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.w(H1.m.f۳۱۸۵e, r5, 0);
            boolean z3 = ((H1.o) r3.getValue()).f۳۲۱۵b;
            C۰۱۸۱d.a(AbstractC۰۸۲۷j0.f۱۱۲۶۵l.a(z3 ? N0.k.f۴۶۰۸i : N0.k.f۴۶۰۷h), P.b.c(-352177049, new h(((H1.o) r3.getValue()).f۳۲۱۳a, z3), r5), r5, 56);
        }
        C۰۲۱۵u0 r6 = r5.v();
        if (r6 != null) {
            r6.f۲۸۶۳d = new f(i3, 0);
        }
    }

    public static final void b(int i3, C۰۲۰۷q r18) {
        s1.u uVar;
        int i4 = 0;
        r18.b0(914707643);
        if (i3 == 0 && r18.F()) {
            r18.U();
        } else {
            AbstractC۰۲۰۹r0 r3 = AndroidCompositionLocals_androidKt.f۷۲۴۷b;
            Context context = (Context) r18.l(r3);
            r18.a0(-312215566);
            Context context2 = (Context) r18.l(r3);
            Object[] objArrCopyOf = Arrays.copyOf(new F[0], 0);
            p۰۶۶t1.q qVar = p۰۶۶t1.q.f۱۱۴۸۵i;
            C۰۷۶۶a r4 = new C۰۷۶۶a(11, context2);
            p۰۸۷z.s sVar = Q.n.f۶۱۶۶a;
            z zVar = (z) p۰۳۶k0.c.x0(objArrCopyOf, new p۰۸۷z.s(qVar, 12, r4), new M(6, context2), r18, 72, 4);
            Object objC = A.k.c(1575163259, r18, false);
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (objC == obj) {
                objC = new N1();
                r18.j0(objC);
            }
            N1 n3 = (N1) objC;
            r18.r(false);
            r18.a0(-120375203);
            InterfaceC۰۱۸۲d0 r5 = C۰۱۸۱d.v(zVar.f۱۰۸۷۱D, null, null, r18, 56, 2);
            r18.r(false);
            s1.h hVar = (s1.h) r5.getValue();
            String str = (hVar == null || (uVar = hVar.f۱۰۷۸۶i) == null) ? null : uVar.f۱۰۸۵۰o;
            boolean zB0 = Z1.n.b0(f۴۵۵۲b, str);
            r18.Z(1575183693);
            Object objP = r18.P();
            if (objP == obj) {
                objP = C۰۱۸۱d.O(v.f۴۵۵۸h, X.f۲۷۲۶m);
                r18.j0(objP);
            }
            InterfaceC۰۱۸۲d0 r6 = (InterfaceC۰۱۸۲d0) objP;
            r18.r(false);
            Y1.n nVar = Y1.n.f۶۷۷۲a;
            r18.Z(1575186239);
            Object objP2 = r18.P();
            if (objP2 == obj) {
                objP2 = new i(n3, r6, null);
                r18.j0(objP2);
            }
            r18.r(false);
            C۰۱۸۱d.e(r18, nVar, (p۰۴۱l2.e) objP2);
            String strL = p۰۶۸u.k.l(R.string.settings_applied_restart, r18);
            r18.Z(1575226633);
            boolean zG = r18.g(str) | r18.i(context) | r18.g(strL);
            Object objP3 = r18.P();
            if (zG || objP3 == obj) {
                objP3 = new j(str, context, strL, null);
                r18.j0(objP3);
            }
            r18.r(false);
            C۰۱۸۱d.e(r18, str, (p۰۴۱l2.e) objP3);
            AbstractC۰۱۲۲u1.a(null, null, P.b.c(-575678400, new n(zB0, str, zVar), r18), P.b.c(-60157951, new o(n3, r6), r18), null, 0, ((E.r) r18.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۴n, 0L, null, P.b.c(-680109430, new r(i4, zVar), r18), r18, 805309824);
        }
        C۰۲۱۵u0 r7 = r18.v();
        if (r7 != null) {
            r7.f۲۸۶۳d = new f(i3, 1);
        }
    }

    public static final void c(z zVar, String str) {
        g gVar = new g(zVar, 0);
        zVar.getClass();
        z.j(zVar, str, X.k.H(gVar), 4);
    }
}
