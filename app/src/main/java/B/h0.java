package B;

import E.h2;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import p۰۴۲m.C۰۶۲۶o;
import p۰۵۸r.C۰۷۶۲w;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۷۹x.m0;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends p۰۴۵m2.k implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۳۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۳۰۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(int i3, Object obj) {
        super(3);
        this.f۳۰۸i = i3;
        this.f۳۰۹j = obj;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Z1.x xVar = Z1.x.f۶۸۷۸h;
        int i3 = 1;
        H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
        int i4 = 0;
        Object obj4 = this.f۳۰۹j;
        switch (this.f۳۰۸i) {
            case 0:
                T.q qVar = (T.q) obj;
                C۰۲۰۷q r6 = (C۰۲۰۷q) obj2;
                ((Number) obj3).intValue();
                r6.Z(1980580247);
                N0.b bVar = (N0.b) r6.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f);
                Object objP = r6.P();
                if (objP == x3) {
                    objP = C۰۱۸۱d.O(new N0.j(0L), H.X.f۲۷۲۶m);
                    r6.j0(objP);
                }
                InterfaceC۰۱۸۲d0 r8 = (InterfaceC۰۱۸۲d0) objP;
                Z z3 = (Z) obj4;
                boolean zI = r6.i(z3);
                Object objP2 = r6.P();
                if (zI || objP2 == x3) {
                    objP2 = new e0(z3, 0, r8);
                    r6.j0(objP2);
                }
                p۰۴۱l2.a aVar = (p۰۴۱l2.a) objP2;
                boolean zG = r6.g(bVar);
                Object objP3 = r6.P();
                if (zG || objP3 == x3) {
                    objP3 = new g0(bVar, r8, i3);
                    r6.j0(objP3);
                }
                C۰۶۲۶o r3 = M.f۱۹۹a;
                T.q qVarB = T.a.b(qVar, new I(aVar, i4, (p۰۴۱l2.c) objP3));
                r6.r(false);
                return qVarB;
            case 1:
                C۰۲۰۷q r27 = (C۰۲۰۷q) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && r27.F()) {
                    r27.U();
                } else {
                    h2.b((String) obj4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, r27, 0, 0, 131070);
                }
                return Y1.n.f۶۷۷۲a;
            case 2:
                p۰۵۶q0.P pA = ((p۰۵۶q0.G) obj2).a(((N0.a) obj3).f۴۵۹۱a);
                return ((p۰۵۶q0.J) obj).v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, xVar, new C۰۰۲۶x(pA, 20, (p۰۳۸l.u) obj4));
            case 3:
                C۰۲۰۷q r4 = (C۰۲۰۷q) obj2;
                ((Number) obj3).intValue();
                r4.Z(-1608161351);
                p۰۴۱l2.c cVar = (p۰۴۱l2.c) obj4;
                boolean zG2 = r4.g(cVar);
                Object objP4 = r4.P();
                if (zG2 || objP4 == x3) {
                    objP4 = new C۰۷۶۲w(cVar);
                    r4.j0(objP4);
                }
                C۰۷۶۲w r7 = (C۰۷۶۲w) objP4;
                r4.r(false);
                return r7;
            case 4:
                C۰۲۰۷q r5 = (C۰۲۰۷q) obj2;
                ((Number) obj3).intValue();
                r5.Z(-1415685722);
                p۰۵۸r.Z z4 = (p۰۵۸r.Z) obj4;
                boolean zG3 = r5.g(z4);
                Object objP5 = r5.P();
                if (zG3 || objP5 == x3) {
                    objP5 = new p۰۵۸r.D(z4);
                    r5.j0(objP5);
                }
                p۰۵۸r.D d3 = (p۰۵۸r.D) objP5;
                r5.r(false);
                return d3;
            case 5:
                long j3 = ((N0.a) obj3).f۴۵۹۱a;
                long j4 = ((m0) obj4).f۱۲۰۲۳f;
                p۰۵۶q0.P pA2 = ((p۰۵۶q0.G) obj2).a(N0.a.a(j3, X.k.s((int) (j4 >> 32), N0.a.j(j3), N0.a.h(j3)), 0, X.k.s((int) (j4 & 4294967295L), N0.a.i(j3), N0.a.g(j3)), 0, 10));
                return ((p۰۵۶q0.J) obj).v0(pA2.f۱۰۰۴۴h, pA2.f۱۰۰۴۵i, xVar, new A.i(pA2, 11));
            default:
                C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
                ((Number) obj3).intValue();
                r9.Z(1582736677);
                N0.b bVar2 = (N0.b) r9.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f);
                G0.o oVar = (G0.o) r9.l(AbstractC۰۸۲۷j0.f۱۱۲۶۲i);
                N0.k kVar = (N0.k) r9.l(AbstractC۰۸۲۷j0.f۱۱۲۶۵l);
                B0.J j5 = (B0.J) obj4;
                boolean zG4 = r9.g(j5) | r9.g(kVar);
                Object objP6 = r9.P();
                if (zG4 || objP6 == x3) {
                    objP6 = p۰۵۳o2.a.o0(j5, kVar);
                    r9.j0(objP6);
                }
                B0.J j6 = (B0.J) objP6;
                boolean zG5 = r9.g(oVar) | r9.g(j6);
                Object objP7 = r9.P();
                if (zG5 || objP7 == x3) {
                    B0.C c3 = j6.f۴۴۰a;
                    G0.p pVar = c3.f۳۹۹f;
                    G0.z zVar = c3.f۳۹۶c;
                    if (zVar == null) {
                        zVar = G0.z.f۲۴۶۶l;
                    }
                    G0.v vVar = c3.f۳۹۷d;
                    int i5 = vVar != null ? vVar.f۲۴۶۰a : 0;
                    G0.w wVar = c3.f۳۹۸e;
                    objP7 = ((G0.q) oVar).b(pVar, zVar, i5, wVar != null ? wVar.f۲۴۶۱a : 1);
                    r9.j0(objP7);
                }
                Y0 y3 = (Y0) objP7;
                Object objP8 = r9.P();
                Object obj5 = objP8;
                if (objP8 == x3) {
                    Object value = y3.getValue();
                    m0 m0Var = new m0();
                    m0Var.f۱۲۰۱۸a = kVar;
                    m0Var.f۱۲۰۱۹b = bVar2;
                    m0Var.f۱۲۰۲۰c = oVar;
                    m0Var.f۱۲۰۲۱d = j5;
                    m0Var.f۱۲۰۲۲e = value;
                    m0Var.f۱۲۰۲۳f = p۰۷۹x.a0.a(j5, bVar2, oVar, p۰۷۹x.a0.f۱۱۸۹۷a, 1);
                    r9.j0(m0Var);
                    obj5 = m0Var;
                }
                m0 m0Var2 = (m0) obj5;
                Object value2 = y3.getValue();
                if (kVar != m0Var2.f۱۲۰۱۸a || !p۰۴۵m2.j.a(bVar2, m0Var2.f۱۲۰۱۹b) || !p۰۴۵m2.j.a(oVar, m0Var2.f۱۲۰۲۰c) || !p۰۴۵m2.j.a(j6, m0Var2.f۱۲۰۲۱d) || !p۰۴۵m2.j.a(value2, m0Var2.f۱۲۰۲۲e)) {
                    m0Var2.f۱۲۰۱۸a = kVar;
                    m0Var2.f۱۲۰۱۹b = bVar2;
                    m0Var2.f۱۲۰۲۰c = oVar;
                    m0Var2.f۱۲۰۲۱d = j6;
                    m0Var2.f۱۲۰۲۲e = value2;
                    m0Var2.f۱۲۰۲۳f = p۰۷۹x.a0.a(j6, bVar2, oVar, p۰۷۹x.a0.f۱۱۸۹۷a, 1);
                }
                boolean zI2 = r9.i(m0Var2);
                Object objP9 = r9.P();
                if (zI2 || objP9 == x3) {
                    objP9 = new h0(5, m0Var2);
                    r9.j0(objP9);
                }
                T.q qVarB2 = androidx.compose.ui.layout.a.b((p۰۴۱l2.f) objP9);
                r9.r(false);
                return qVarB2;
        }
    }
}
