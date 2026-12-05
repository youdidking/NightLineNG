package F;

import B0.C۰۰۳۷i;
import H.C۰۲۰۷q;
import H.Y0;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۶۰q;
import p۰۴۲m.d0;

/* JADX INFO: loaded from: classes.dex */
public final class L extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B0.J f۱۹۲۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ B0.J f۱۹۲۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f۱۹۲۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۹۲۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۹۲۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۹۲۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۹۲۷o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(B0.J j3, B0.J j4, float f3, d0 d0Var, p۰۴۱l2.e eVar, boolean z3, d0 d0Var2) {
        super(2);
        this.f۱۹۲۱i = j3;
        this.f۱۹۲۲j = j4;
        this.f۱۹۲۳k = f3;
        this.f۱۹۲۴l = d0Var;
        this.f۱۹۲۵m = eVar;
        this.f۱۹۲۶n = z3;
        this.f۱۹۲۷o = d0Var2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        B0.w wVar;
        B0.v vVar;
        C۰۲۰۷q r5 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r5.F()) {
            r5.U();
        } else {
            B0.J j3 = this.f۱۹۲۱i;
            B0.C c3 = j3.f۴۴۰a;
            B0.J j4 = this.f۱۹۲۲j;
            B0.C c4 = j4.f۴۴۰a;
            M0.m mVar = B0.D.f۴۱۳d;
            M0.m mVar2 = c3.f۳۹۴a;
            M0.m mVar3 = c4.f۳۹۴a;
            boolean z3 = mVar2 instanceof M0.b;
            M0.m bVar = M0.l.f۴۴۹۸a;
            float f3 = this.f۱۹۲۳k;
            if (!z3 && !(mVar3 instanceof M0.b)) {
                long jU = p۰۰۱a0.K.u(mVar2.b(), mVar3.b(), f3);
                if (jU != 16) {
                    bVar = new M0.c(jU);
                }
            } else if (z3 && (mVar3 instanceof M0.b)) {
                AbstractC۰۴۵۹p r9 = (AbstractC۰۴۵۹p) B0.D.b(((M0.b) mVar2).f۴۴۷۷a, ((M0.b) mVar3).f۴۴۷۷a, f3);
                float fF0 = p۰۵۳o2.a.f0(((M0.b) mVar2).f۴۴۷۸b, ((M0.b) mVar3).f۴۴۷۸b, f3);
                if (r9 != null) {
                    if (r9 instanceof p۰۰۱a0.Q) {
                        long jM0 = p۰۳۶k0.c.m0(fF0, ((p۰۰۱a0.Q) r9).f۶۹۴۲a);
                        if (jM0 != 16) {
                            bVar = new M0.c(jM0);
                        }
                    } else {
                        if (!(r9 instanceof C۰۴۶۰q)) {
                            throw new B1.c();
                        }
                        bVar = new M0.b((C۰۴۶۰q) r9, fF0);
                    }
                }
            } else {
                bVar = (M0.m) B0.D.b(mVar2, mVar3, f3);
            }
            M0.m mVar4 = bVar;
            G0.p pVar = (G0.p) B0.D.b(c3.f۳۹۹f, c4.f۳۹۹f, f3);
            long jC = B0.D.c(c3.f۳۹۵b, c4.f۳۹۵b, f3);
            G0.z zVar = c3.f۳۹۶c;
            if (zVar == null) {
                zVar = G0.z.f۲۴۶۶l;
            }
            G0.z zVar2 = c4.f۳۹۶c;
            if (zVar2 == null) {
                zVar2 = G0.z.f۲۴۶۶l;
            }
            G0.z zVar3 = new G0.z(X.k.s(p۰۵۳o2.a.g0(f3, zVar.f۲۴۷۰h, zVar2.f۲۴۷۰h), 1, 1000));
            G0.v vVar2 = (G0.v) B0.D.b(c3.f۳۹۷d, c4.f۳۹۷d, f3);
            G0.w wVar2 = (G0.w) B0.D.b(c3.f۳۹۸e, c4.f۳۹۸e, f3);
            String str = (String) B0.D.b(c3.f۴۰۰g, c4.f۴۰۰g, f3);
            long jC2 = B0.D.c(c3.f۴۰۱h, c4.f۴۰۱h, f3);
            M0.a aVar = c3.f۴۰۲i;
            float f4 = aVar != null ? aVar.f۴۴۷۶a : 0.0f;
            M0.a aVar2 = c4.f۴۰۲i;
            float fF1 = p۰۵۳o2.a.f0(f4, aVar2 != null ? aVar2.f۴۴۷۶a : 0.0f, f3);
            M0.n nVar = M0.n.f۴۴۹۹c;
            M0.n nVar2 = c3.f۴۰۳j;
            if (nVar2 == null) {
                nVar2 = nVar;
            }
            M0.n nVar3 = c4.f۴۰۳j;
            if (nVar3 != null) {
                nVar = nVar3;
            }
            M0.n nVar4 = new M0.n(p۰۵۳o2.a.f0(nVar2.f۴۵۰۰a, nVar.f۴۵۰۰a, f3), p۰۵۳o2.a.f0(nVar2.f۴۵۰۱b, nVar.f۴۵۰۱b, f3));
            I0.b bVar2 = (I0.b) B0.D.b(c3.f۴۰۴k, c4.f۴۰۴k, f3);
            long jU2 = p۰۰۱a0.K.u(c3.f۴۰۵l, c4.f۴۰۵l, f3);
            M0.j jVar = (M0.j) B0.D.b(c3.f۴۰۶m, c4.f۴۰۶m, f3);
            p۰۰۱a0.N n3 = c3.f۴۰۷n;
            if (n3 == null) {
                n3 = new p۰۰۱a0.N();
            }
            p۰۰۱a0.N n4 = c4.f۴۰۷n;
            if (n4 == null) {
                n4 = new p۰۰۱a0.N();
            }
            long jU3 = p۰۰۱a0.K.u(n3.f۶۹۲۳a, n4.f۶۹۲۳a, f3);
            long j5 = n3.f۶۹۲۴b;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
            long j6 = n4.f۶۹۲۴b;
            p۰۰۱a0.N n5 = new p۰۰۱a0.N(jU3, (((long) Float.floatToRawIntBits(p۰۵۳o2.a.f0(fIntBitsToFloat, Float.intBitsToFloat((int) (j6 >> 32)), f3))) << 32) | (((long) Float.floatToRawIntBits(p۰۵۳o2.a.f0(Float.intBitsToFloat((int) (j5 & 4294967295L)), Float.intBitsToFloat((int) (j6 & 4294967295L)), f3))) & 4294967295L), p۰۵۳o2.a.f0(n3.f۶۹۲۵c, n4.f۶۹۲۵c, f3));
            B0.w wVar3 = c3.f۴۰۸o;
            if (wVar3 == null && c4.f۴۰۸o == null) {
                wVar = null;
            } else {
                if (wVar3 == null) {
                    wVar3 = B0.w.f۵۲۶a;
                }
                wVar = wVar3;
            }
            B0.C c5 = new B0.C(mVar4, jC, zVar3, vVar2, wVar2, pVar, str, jC2, new M0.a(fF1), nVar4, bVar2, jU2, jVar, n5, wVar, (p۰۰۷c0.e) B0.D.b(c3.f۴۰۹p, c4.f۴۰۹p, f3));
            int i3 = B0.u.f۵۲۲b;
            B0.t tVar = j3.f۴۴۱b;
            M0.i iVar = new M0.i(tVar.f۵۱۲a);
            B0.t tVar2 = j4.f۴۴۱b;
            int i4 = ((M0.i) B0.D.b(iVar, new M0.i(tVar2.f۵۱۲a), f3)).f۴۴۹۲a;
            int i5 = ((M0.k) B0.D.b(new M0.k(tVar.f۵۱۳b), new M0.k(tVar2.f۵۱۳b), f3)).f۴۴۹۷a;
            long jC3 = B0.D.c(tVar.f۵۱۴c, tVar2.f۵۱۴c, f3);
            M0.o oVar = tVar.f۵۱۵d;
            if (oVar == null) {
                oVar = M0.o.f۴۵۰۲c;
            }
            M0.o oVar2 = tVar2.f۵۱۵d;
            if (oVar2 == null) {
                oVar2 = M0.o.f۴۵۰۲c;
            }
            M0.o oVar3 = new M0.o(B0.D.c(oVar.f۴۵۰۳a, oVar2.f۴۵۰۳a, f3), B0.D.c(oVar.f۴۵۰۴b, oVar2.f۴۵۰۴b, f3));
            B0.v vVar3 = tVar.f۵۱۶e;
            B0.v vVar4 = tVar2.f۵۱۶e;
            if (vVar3 == null && vVar4 == null) {
                vVar = null;
            } else {
                B0.v vVar5 = B0.v.f۵۲۳c;
                if (vVar3 == null) {
                    vVar3 = vVar5;
                }
                if (vVar4 == null) {
                    vVar4 = vVar5;
                }
                boolean z4 = vVar3.f۵۲۴a;
                boolean z5 = vVar4.f۵۲۴a;
                if (z4 != z5) {
                    vVar3 = new B0.v(((C۰۰۳۷i) B0.D.b(new C۰۰۳۷i(vVar3.f۵۲۵b), new C۰۰۳۷i(vVar4.f۵۲۵b), f3)).f۴۷۶a, ((Boolean) B0.D.b(Boolean.valueOf(z4), Boolean.valueOf(z5), f3)).booleanValue());
                }
                vVar = vVar3;
            }
            B0.J j7 = new B0.J(c5, new B0.t(i4, i5, jC3, oVar3, vVar, (M0.g) B0.D.b(tVar.f۵۱۷f, tVar2.f۵۱۷f, f3), ((M0.e) B0.D.b(new M0.e(tVar.f۵۱۸g), new M0.e(tVar2.f۵۱۸g), f3)).f۴۴۸۲a, ((M0.d) B0.D.b(new M0.d(tVar.f۵۱۹h), new M0.d(tVar2.f۵۱۹h), f3)).f۴۴۸۰a, (M0.p) B0.D.b(tVar.f۵۲۰i, tVar2.f۵۲۰i, f3)));
            if (this.f۱۹۲۶n) {
                j7 = B0.J.a(j7, ((p۰۰۱a0.u) this.f۱۹۲۷o.getValue()).f۶۹۸۴a, 0L, null, null, 0L, 0L, null, null, 16777214);
            }
            U.b(((p۰۰۱a0.u) this.f۱۹۲۴l.getValue()).f۶۹۸۴a, j7, this.f۱۹۲۵m, r5, 0);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
