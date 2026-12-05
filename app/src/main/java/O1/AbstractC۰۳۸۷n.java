package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import com.alan.ripdpi.core.AlanNativeSocket;
import com.youdidking.nightlineng.R;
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

/* JADX INFO: renamed from: O1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۳۸۷n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۵۷۱۱a = Z1.o.S("error", "warning", "info", "debug");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f۵۷۱۲b = Z1.o.S("debug", "info", "warn", "error");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f۵۷۱۳c = Z1.o.S(10, 20, 30, 60);

    public static final void a(final p۰۴۱l2.a aVar, C۰۲۰۷q r8, int i3) {
        int i4;
        p۰۴۵m2.j.f(aVar, "onBack");
        r8.b0(-1724299059);
        if ((i3 & 6) == 0) {
            i4 = (r8.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r8.F()) {
            r8.U();
        } else {
            final InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.w(H1.m.f۳۱۸۵e, r8, 0);
            r8.Z(1166306592);
            Object objP = r8.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == obj) {
                objP = Boolean.valueOf(AlanNativeSocket.ensureLoaded());
                r8.j0(objP);
            }
            final boolean zBooleanValue = ((Boolean) objP).booleanValue();
            r8.r(false);
            r8.Z(1166310916);
            boolean zG = ((i4 & 14) == 4) | r8.g(r3);
            Object objP2 = r8.P();
            if (zG || objP2 == obj) {
                objP2 = new p۰۴۱l2.c() { // from class: O1.a
                    @Override // p۰۴۱l2.c
                    public final Object i(Object obj2) {
                        p۰۶۱s.g gVar = (p۰۶۱s.g) obj2;
                        p۰۴۵m2.j.f(gVar, "$this$DeskPage");
                        p۰۶۱s.g.a(gVar, "header", new P.a(-1360036489, new C۰۳۵۵f(aVar, 0), true), 2);
                        InterfaceC۰۱۸۲d0 r4 = (InterfaceC۰۱۸۲d0) r3;
                        p۰۶۱s.g.a(gVar, "method", new P.a(1657998510, new C۰۳۷۱j(1, r4), true), 2);
                        p۰۶۱s.g.a(gVar, "sp1", V.f۵۲۴۱e, 2);
                        p۰۶۱s.g.a(gVar, "status", new P.a(-1233099600, new C۰۳۷۵k(zBooleanValue, r4, 1), true), 2);
                        p۰۶۱s.g.a(gVar, "sp2", V.f۵۲۴۲f, 2);
                        p۰۶۱s.g.a(gVar, "note", V.f۵۲۴۳g, 2);
                        return Y1.n.f۶۷۷۲a;
                    }
                };
                r8.j0(objP2);
            }
            r8.r(false);
            p۰۰۰a.a.f((p۰۴۱l2.c) objP2, r8, 0);
        }
        C۰۲۱۵u0 r9 = r8.v();
        if (r9 != null) {
            r9.f۲۸۶۳d = new C۰۳۳۹b(aVar, i3, 0);
        }
    }

    public static final void b(int i3, int i4, p۰۴۱l2.a aVar, C۰۲۰۷q r13, int i5) {
        int i6;
        r13.b0(70211710);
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
            r14.f۲۸۶۳d = new C۰۳۴۷d(i3, i4, i5, 0, aVar);
        }
    }

    public static final void c(p۰۴۱l2.a aVar, C۰۲۰۷q r6, int i3) {
        int i4;
        p۰۴۵m2.j.f(aVar, "onBack");
        r6.b0(1938246921);
        if ((i3 & 6) == 0) {
            i4 = (r6.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r6.F()) {
            r6.U();
        } else {
            InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.w(H1.m.f۳۱۸۵e, r6, 0);
            r6.Z(-235067875);
            boolean zG = ((i4 & 14) == 4) | r6.g(r3);
            Object objP = r6.P();
            if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new E1.r(aVar, 2, r3);
                r6.j0(objP);
            }
            r6.r(false);
            p۰۰۰a.a.f((p۰۴۱l2.c) objP, r6, 0);
        }
        C۰۲۱۵u0 r7 = r6.v();
        if (r7 != null) {
            r7.f۲۸۶۳d = new C۰۳۳۹b(aVar, i3, 2);
        }
    }

    public static final void d(p۰۴۱l2.a aVar, C۰۲۰۷q r13, int i3) {
        int i4;
        p۰۴۵m2.j.f(aVar, "onBack");
        r13.b0(-258297741);
        if ((i3 & 6) == 0) {
            i4 = (r13.i(aVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r13.F()) {
            r13.U();
        } else {
            InterfaceC۰۱۸۲d0 r3 = C۰۱۸۱d.w(H1.m.f۳۱۸۵e, r13, 0);
            Object[] objArr = {((H1.o) r3.getValue()).f۳۲۰۳Q};
            r13.Z(-759005915);
            boolean zG = r13.g(r3);
            Object objP = r13.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (zG || objP == obj) {
                objP = new C۰۳۴۳c(0, r3);
                r13.j0(objP);
            }
            r13.r(false);
            Object obj2 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr, null, (p۰۴۱l2.a) objP, r13, 0, 6);
            r13.Z(-758995191);
            boolean zG2 = ((i4 & 14) == 4) | r13.g(r3) | r13.g(obj2);
            Object objP2 = r13.P();
            if (zG2 || objP2 == obj) {
                objP2 = new I1.N1(aVar, obj2, r3, 1);
                r13.j0(objP2);
            }
            r13.r(false);
            p۰۰۰a.a.f((p۰۴۱l2.c) objP2, r13, 0);
        }
        C۰۲۱۵u0 r14 = r13.v();
        if (r14 != null) {
            r14.f۲۸۶۳d = new C۰۳۳۹b(aVar, i3, 1);
        }
    }

    public static final void e(String str, final int i3, p۰۶۰r2.d dVar, p۰۴۱l2.c cVar, C۰۲۰۷q r22, int i4) {
        int i5;
        r22.b0(1755546843);
        if ((i4 & 6) == 0) {
            i5 = (r22.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= r22.e(i3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= r22.i(dVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= r22.i(cVar) ? 2048 : 1024;
        }
        int i6 = i5;
        if ((i6 & 1171) == 1170 && r22.F()) {
            r22.U();
        } else {
            Object[] objArr = {Integer.valueOf(i3)};
            r22.Z(934189295);
            boolean z3 = (i6 & 112) == 32;
            Object objP = r22.P();
            Object obj = C۰۱۹۹m.f۲۷۷۱a;
            if (z3 || objP == obj) {
                objP = new p۰۴۱l2.a() { // from class: O1.e
                    @Override // p۰۴۱l2.a
                    public final Object invoke() {
                        return C۰۱۸۱d.O(String.valueOf(i3), H.X.f۲۷۲۶m);
                    }
                };
                r22.j0(objP);
            }
            r22.r(false);
            InterfaceC۰۱۸۲d0 r5 = (InterfaceC۰۱۸۲d0) p۰۳۶k0.c.x0(objArr, null, (p۰۴۱l2.a) objP, r22, 0, 6);
            String str2 = (String) r5.getValue();
            r22.Z(934192548);
            boolean zG = r22.g(r5) | r22.i(dVar) | ((i6 & 7168) == 2048);
            Object objP2 = r22.P();
            if (zG || objP2 == obj) {
                objP2 = new I1.N1(cVar, r5, dVar, 2);
                r22.j0(objP2);
            }
            r22.r(false);
            p۰۰۰a.a.v(str2, (p۰۴۱l2.c) objP2, str, false, false, false, 0, r22, (i6 << 6) & 896, 120);
        }
        C۰۲۱۵u0 r6 = r22.v();
        if (r6 != null) {
            r6.f۲۸۶۳d = new N1.m(str, i3, dVar, cVar, i4);
        }
    }
}
