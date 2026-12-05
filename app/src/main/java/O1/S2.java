package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.C۰۲۲۴z;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import I1.C۰۳۱۳u1;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.youdidking.nightlineng.R;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۶۰u;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public abstract class S2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۵۱۸۵a = Z1.o.S("error", "warning", "info", "debug");

    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r25v0 H.q, new type: H.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    public static final void a(p۰۴۱l2.a aVar, C۰۲۰۷q r25, int i3) {
        int i4;
        Object objS;
        Object obj;
        InterfaceC۰۱۸۲d0 r3;
        p۰۴۵m2.j.f(aVar, "onBack");
        r25.b0(-684888313);
        if ((i3 & 6) == 0) {
            i4 = (r25.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r25.F()) {
            r25.U();
        } else {
            Context context = (Context) r25.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b);
            InterfaceC۰۱۸۲d0 r4 = C۰۱۸۱d.w(I1.E.f۳۴۳۷c, r25, 0);
            r25.Z(-1970009427);
            Object objP = r25.P();
            Object obj2 = C۰۱۹۹m.f۲۷۷۱a;
            H.X x3 = H.X.f۲۷۲۶m;
            if (objP == obj2) {
                objP = C۰۱۸۱d.O(Boolean.FALSE, x3);
                r25.j0(objP);
            }
            InterfaceC۰۱۸۲d0 r10 = (InterfaceC۰۱۸۲d0) objP;
            Object objC = A.k.c(-1970007574, r25, false);
            if (objC == obj2) {
                objC = C۰۱۸۱d.O("", x3);
                r25.j0(objC);
            }
            InterfaceC۰۱۸۲d0 r18 = (InterfaceC۰۱۸۲d0) objC;
            Object objC2 = A.k.c(-1970005731, r25, false);
            if (objC2 == obj2) {
                try {
                    objS = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (Throwable th) {
                    objS = Y0.d.s(th);
                }
                if (objS instanceof Y1.i) {
                    objS = null;
                }
                objC2 = (String) objS;
                r25.j0(objC2);
            }
            String str = (String) objC2;
            Object objC3 = A.k.c(-1969987859, r25, false);
            if (objC3 == obj2) {
                objC3 = C۰۱۸۱d.O("26.11.9", x3);
                r25.j0(objC3);
            }
            InterfaceC۰۱۸۲d0 r5 = (InterfaceC۰۱۸۲d0) objC3;
            Object objC4 = A.k.c(-1969983856, r25, false);
            if (objC4 == obj2) {
                objC4 = C۰۱۸۱d.O("1.14.7", x3);
                r25.j0(objC4);
            }
            InterfaceC۰۱۸۲d0 r8 = (InterfaceC۰۱۸۲d0) objC4;
            r25.r(false);
            Y1.n nVar = Y1.n.f۶۷۷۲a;
            r25.Z(-1969979714);
            Object objP2 = r25.P();
            if (objP2 == obj2) {
                objP2 = new D2(r5, r8, null);
                r25.j0(objP2);
            }
            r25.r(false);
            C۰۱۸۱d.e(r25, nVar, (p۰۴۱l2.e) objP2);
            r25.Z(-1969973271);
            Object objP3 = r25.P();
            if (objP3 == obj2) {
                objP3 = I1.C1.I(context);
                r25.j0(objP3);
            }
            String str2 = (String) objP3;
            r25.r(false);
            Object objP4 = r25.P();
            if (objP4 == obj2) {
                C۰۲۲۴z r6 = new C۰۲۲۴z(C۰۱۸۱d.B(r25));
                r25.j0(r6);
                objP4 = r6;
            }
            InterfaceC۰۸۸۲y r7 = ((C۰۲۲۴z) objP4).f۲۹۰۹h;
            String strL = p۰۶۸u.k.l(R.string.backup_empty, r25);
            String strL2 = p۰۶۸u.k.l(R.string.backup_restored, r25);
            String strL3 = p۰۶۸u.k.l(R.string.import_result, r25);
            String strL4 = p۰۶۸u.k.l(R.string.import_failed, r25);
            r25.Z(-1969956333);
            boolean zI = ((i4 & 14) == 4) | r25.i(r7) | r25.g(r4) | r25.g(strL) | r25.i(context);
            Object objP5 = r25.P();
            if (zI || objP5 == obj2) {
                obj = obj2;
                C۰۴۰۸s1 r9 = new C۰۴۰۸s1(aVar, (B2.e) r7, r4, strL, context, r18, r10, str, str2, r5, r8);
                r25.j0(r9);
                objP5 = r9;
            } else {
                obj = obj2;
            }
            r25.r(r12);
            p۰۰۰a.a.f((p۰۴۱l2.c) objP5, r25, r12);
            if (((Boolean) r10.getValue()).booleanValue()) {
                r25.Z(-1969843134);
                Object objP6 = r25.P();
                if (objP6 == obj) {
                    r3 = r10;
                    objP6 = new N0(22, r3);
                    r25.j0(objP6);
                } else {
                    r3 = r10;
                }
                r25.r(false);
                p۰۰۰a.a.u((p۰۴۱l2.a) objP6, P.b.c(-772195910, new C۰۳۳۷a1((B2.e) r7, r18, r3, strL2, strL4, strL3), r25), r25, 54);
            }
        }
        C۰۲۱۵u0 r11 = r25.v();
        if (r11 != null) {
            r11.f۲۸۶۳d = new C۰۳۳۹b(aVar, i3, 9);
        }
    }

    public static final void b(p۰۴۱l2.a aVar, C۰۲۰۷q r18, int i3) {
        int i4;
        p۰۴۵m2.j.f(aVar, "onBack");
        r18.b0(-775413819);
        if ((i3 & 6) == 0) {
            i4 = (r18.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r18.F()) {
            r18.U();
        } else {
            Context context = (Context) r18.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b);
            InterfaceC۰۸۱۹f0 r6 = (InterfaceC۰۸۱۹f0) r18.l(AbstractC۰۸۲۷j0.f۱۱۲۵۷d);
            InterfaceC۰۱۸۲d0 r11 = C۰۱۸۱d.w(I1.L.f۳۵۲۹d, r18, 0);
            InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.w(I1.E.f۳۴۴۱g, r18, 0);
            InterfaceC۰۱۸۲d0 r4 = C۰۱۸۱d.w(I1.E.f۳۴۴۲h, r18, 0);
            InterfaceC۰۱۸۲d0 r5 = C۰۱۸۱d.w(H1.m.f۳۱۸۵e, r18, 0);
            String strL = p۰۶۸u.k.l(R.string.no_logs_yet, r18);
            String strL2 = p۰۶۸u.k.l(R.string.logs_copied, r18);
            r18.Z(-413858943);
            Object objP = r18.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            H.X x3 = H.X.f۲۷۲۶m;
            if (objP == obj) {
                objP = C۰۱۸۱d.O(null, x3);
                r18.j0(objP);
            }
            InterfaceC۰۱۸۲d0 r7 = (InterfaceC۰۱۸۲d0) objP;
            Object objC = A.k.c(-413855477, r18, false);
            if (objC == obj) {
                objC = C۰۱۸۱d.O(Boolean.FALSE, x3);
                r18.j0(objC);
            }
            InterfaceC۰۱۸۲d0 r15 = (InterfaceC۰۱۸۲d0) objC;
            r18.r(false);
            Y1.n nVar = Y1.n.f۶۷۷۲a;
            r18.Z(-413853417);
            boolean zI = r18.i(context);
            Object objP2 = r18.P();
            if (zI || objP2 == obj) {
                objP2 = new I2(context, r7, null);
                r18.j0(objP2);
            }
            r18.r(false);
            C۰۱۸۱d.e(r18, nVar, (p۰۴۱l2.e) objP2);
            r18.Z(-413841833);
            boolean zG = ((i4 & 14) == 4) | r18.g(r4) | r18.g(r3) | r18.g(r5) | r18.i(r6) | r18.g(strL2) | r18.i(context) | r18.g(r11) | r18.g(strL);
            Object objP3 = r18.P();
            if (zG || objP3 == obj) {
                Object obj2 = new C۰۴۰۸s1(aVar, r4, r3, r5, r7, r6, strL2, context, r15, strL, r11);
                r18.j0(obj2);
                objP3 = obj2;
            }
            r18.r(false);
            p۰۰۰a.a.f((p۰۴۱l2.c) objP3, r18, 0);
            I1.H h3 = (I1.H) r7.getValue();
            if (((Boolean) r15.getValue()).booleanValue() && h3 != null) {
                r18.Z(-413661314);
                Object objP4 = r18.P();
                if (objP4 == obj) {
                    objP4 = new N0(21, r15);
                    r18.j0(objP4);
                }
                r18.r(false);
                p۰۰۰a.a.u((p۰۴۱l2.a) objP4, P.b.c(-1748061518, new M1.m(h3, 6, r15), r18), r18, 54);
            }
        }
        C۰۲۱۵u0 r8 = r18.v();
        if (r8 != null) {
            r8.f۲۸۶۳d = new C۰۳۳۹b(aVar, i3, 8);
        }
    }

    public static final void c(final p۰۴۱l2.a aVar, C۰۲۰۷q r30, int i3) {
        int i4;
        boolean z3;
        C۰۲۰۷q r3;
        p۰۴۵m2.j.f(aVar, "onBack");
        r30.b0(-253084211);
        if ((i3 & 6) == 0) {
            i4 = (r30.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r30.F()) {
            r30.U();
        } else {
            final Context context = (Context) r30.l(AndroidCompositionLocals_androidKt.f۷۲۴۷b);
            Object objP = r30.P();
            H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == x3) {
                C۰۲۲۴z r4 = new C۰۲۲۴z(C۰۱۸۱d.B(r30));
                r30.j0(r4);
                objP = r4;
            }
            InterfaceC۰۸۸۲y r9 = ((C۰۲۲۴z) objP).f۲۹۰۹h;
            final InterfaceC۰۱۸۲d0 r10 = C۰۱۸۱d.w(H1.m.f۳۱۸۵e, r30, 0);
            final InterfaceC۰۱۸۲d0 r5 = C۰۱۸۱d.w(I1.E.f۳۴۴۱g, r30, 0);
            List list = (List) C۰۱۸۱d.w(H1.H.f۳۰۵۳d, r30, 0).getValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z3 = false;
                        break;
                    } else if (((H1.z) it.next()).f۳۳۰۵c) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
                break;
            }
            r30.Z(-374422885);
            Object objP2 = r30.P();
            H.X x4 = H.X.f۲۷۲۶m;
            if (objP2 == x3) {
                objP2 = C۰۱۸۱d.O(null, x4);
                r30.j0(objP2);
            }
            final InterfaceC۰۱۸۲d0 r6 = (InterfaceC۰۱۸۲d0) objP2;
            r30.r(false);
            Boolean boolValueOf = Boolean.valueOf(z3);
            r30.Z(-374420549);
            boolean zH = r30.h(z3);
            Object objP3 = r30.P();
            if (zH || objP3 == x3) {
                objP3 = new L2(z3, r6, null);
                r30.j0(objP3);
            }
            r30.r(false);
            C۰۱۸۱d.e(r30, boolValueOf, (p۰۴۱l2.e) objP3);
            Object[] objArr = new Object[0];
            r30.Z(-374415350);
            Object objP4 = r30.P();
            if (objP4 == x3) {
                objP4 = new C۰۳۳۸a2(3);
                r30.j0(objP4);
            }
            r30.r(false);
            final boolean z4 = z3;
            final InterfaceC۰۱۸۲d0 r11 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr, null, (p۰۴۱l2.a) objP4, r30, 3072, 6);
            Object[] objArr2 = new Object[0];
            r30.Z(-374413262);
            Object objP5 = r30.P();
            if (objP5 == x3) {
                objP5 = new C۰۳۳۸a2(4);
                r30.j0(objP5);
            }
            r30.r(false);
            final InterfaceC۰۱۸۲d0 r7 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr2, null, (p۰۴۱l2.a) objP5, r30, 3072, 6);
            Object[] objArr3 = new Object[0];
            r30.Z(-374410798);
            Object objP6 = r30.P();
            if (objP6 == x3) {
                objP6 = new C۰۳۳۸a2(5);
                r30.j0(objP6);
            }
            r30.r(false);
            final InterfaceC۰۱۸۲d0 r8 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr3, null, (p۰۴۱l2.a) objP6, r30, 3072, 6);
            Object[] objArr4 = new Object[0];
            r30.Z(-374408494);
            Object objP7 = r30.P();
            if (objP7 == x3) {
                objP7 = new C۰۳۳۸a2(6);
                r30.j0(objP7);
            }
            r30.r(false);
            final InterfaceC۰۱۸۲d0 r12 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr4, null, (p۰۴۱l2.a) objP7, r30, 3072, 6);
            final String strL = p۰۶۸u.k.l(R.string.speed_unavailable, r30);
            final String strL2 = p۰۶۸u.k.l(R.string.speed_not_run, r30);
            Object[] objArr5 = new Object[0];
            r30.Z(-374401398);
            Object objP8 = r30.P();
            if (objP8 == x3) {
                objP8 = new C۰۳۳۸a2(7);
                r30.j0(objP8);
            }
            r30.r(false);
            final InterfaceC۰۱۸۲d0 r13 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr5, null, (p۰۴۱l2.a) objP8, r30, 3072, 6);
            r30.Z(-374399808);
            Object objP9 = r30.P();
            if (objP9 == x3) {
                objP9 = C۰۱۸۱d.O(null, x4);
                r30.j0(objP9);
            }
            final InterfaceC۰۱۸۲d0 r19 = (InterfaceC۰۱۸۲d0) objP9;
            r30.r(false);
            Object[] objArr6 = new Object[0];
            r30.Z(-374397014);
            Object objP10 = r30.P();
            if (objP10 == x3) {
                objP10 = new C۰۳۳۸a2(8);
                r30.j0(objP10);
            }
            r30.r(false);
            final InterfaceC۰۱۸۲d0 r14 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr6, null, (p۰۴۱l2.a) objP10, r30, 3072, 6);
            Object[] objArr7 = new Object[0];
            r30.Z(-374394806);
            Object objP11 = r30.P();
            if (objP11 == x3) {
                objP11 = new C۰۳۳۸a2(9);
                r30.j0(objP11);
            }
            r30.r(false);
            final InterfaceC۰۱۸۲d0 r15 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr7, null, (p۰۴۱l2.a) objP11, r30, 3072, 6);
            r30.Z(-374381577);
            boolean zH2 = ((i4 & 14) == 4) | r30.h(z4) | r30.g(r7) | r30.g(strL2) | r30.g(strL) | r30.g(r8) | r30.g(r12) | r30.g(r11) | r30.i(r9) | r30.g(r13) | r30.g(r14) | r30.g(r15) | r30.g(r5) | r30.g(r10) | r30.i(context);
            Object objP12 = r30.P();
            if (zH2 || objP12 == x3) {
                final B2.e eVar = (B2.e) r9;
                r3 = r30;
                objP12 = new p۰۴۱l2.c() { // from class: O1.C2
                    @Override // p۰۴۱l2.c
                    public final Object i(Object obj) {
                        p۰۶۱s.g gVar = (p۰۶۱s.g) obj;
                        p۰۴۵m2.j.f(gVar, "$this$DeskPage");
                        p۰۶۱s.g.a(gVar, "header", new P.a(1000097507, new C۰۳۵۵f(aVar, 13), true), 2);
                        B2.e eVar2 = (B2.e) eVar;
                        boolean z5 = z4;
                        String str = strL2;
                        String str2 = strL;
                        InterfaceC۰۱۸۲d0 r16 = r11;
                        InterfaceC۰۱۸۲d0 r17 = r7;
                        InterfaceC۰۱۸۲d0 r18 = r8;
                        InterfaceC۰۱۸۲d0 r20 = r12;
                        InterfaceC۰۱۸۲d0 r21 = r6;
                        p۰۶۱s.g.a(gVar, "panel", new P.a(1158402380, new N2(z5, str, str2, r16, eVar2, r17, r18, r20, r21, 1), true), 2);
                        p۰۶۱s.g.a(gVar, "sp1", AbstractC۰۳۵۲e0.f۵۴۰۸c, 2);
                        InterfaceC۰۱۸۲d0 r110 = r19;
                        p۰۶۱s.g.a(gVar, "speed", new P.a(2139357194, new P2(str2, str, r13, r14, r15, (InterfaceC۰۱۸۲d0) r5, eVar2, r110, r21, 1), true), 2);
                        p۰۶۱s.g.a(gVar, "sp2", AbstractC۰۳۵۲e0.f۵۴۰۹d, 2);
                        p۰۶۱s.g.a(gVar, "doh", new P.a(-1174655288, new R2(z5, eVar2, context, (InterfaceC۰۱۸۲d0) r10, 1), true), 2);
                        p۰۶۱s.g.a(gVar, "sp3", AbstractC۰۳۵۲e0.f۵۴۱۰e, 2);
                        p۰۶۱s.g.a(gVar, "note", AbstractC۰۳۵۲e0.f۵۴۱۱f, 2);
                        return Y1.n.f۶۷۷۲a;
                    }
                };
                r3.j0(objP12);
            } else {
                r3 = r30;
            }
            r3.r(false);
            p۰۰۰a.a.f((p۰۴۱l2.c) objP12, r3, 0);
        }
        C۰۲۱۵u0 r16 = r30.v();
        if (r16 != null) {
            r16.f۲۸۶۳d = new C۰۳۳۹b(aVar, i3, 10);
        }
    }

    public static final void d(int i3, int i4, p۰۴۱l2.a aVar, C۰۲۰۷q r13, int i5) {
        int i6;
        r13.b0(1829139708);
        if ((i5 & 6) == 0) {
            i6 = (r13.e(i3) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= r13.e(i4) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= r13.i(aVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && r13.F()) {
            r13.U();
        } else {
            T.n nVar = T.n.f۶۴۶۹b;
            C۰۷۴۴d r3 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
            C۰۷۶۰u r4 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r13, 0);
            int i7 = r13.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r5 = r13.n();
            T.q qVarD = T.a.d(r13, nVar);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r7 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r13.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r13.d0();
            if (r13.f۲۸۰۹O) {
                r13.m(r7);
            } else {
                r13.m0();
            }
            C۰۱۸۱d.V(r13, r4, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r13, r5, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r6 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r13.f۲۸۰۹O || !p۰۴۵m2.j.a(r13.P(), Integer.valueOf(i7))) {
                A.k.p(i7, r13, i7, r6);
            }
            C۰۱۸۱d.V(r13, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            p۰۰۰a.a.b(aVar, p۰۶۸u.k.l(R.string.back, r13), r13, (i6 >> 6) & 14);
            float f3 = 10;
            p۰۰۰a.a.A(A.k.f(nVar, f3, r13, i3, r13), null, ((E.r) r13.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۵o, r13, 0);
            p۰۰۰a.a.n(p۰۶۸u.k.l(i4, r13), r13, 0);
            AbstractC۰۷۴۵e.a(r13, androidx.compose.foundation.layout.c.e(nVar, f3));
            r13.r(true);
        }
        C۰۲۱۵u0 r14 = r13.v();
        if (r14 != null) {
            r14.f۲۸۶۳d = new C۰۳۴۷d(i3, i4, i5, 1, aVar);
        }
    }

    public static final String e(C۰۳۱۳u1 r6) {
        long j3 = r6.f۳۹۵۰b;
        return String.format("%.1f Mb/s", Arrays.copyOf(new Object[]{Double.valueOf(j3 <= 0 ? 0.0d : ((r6.f۳۹۴۹a * 8.0d) / (j3 / 1000.0d)) / 1000000.0d)}, 1));
    }
}
