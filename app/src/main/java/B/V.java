package B;

import H.C۰۱۹۸l0;
import p۰۷۹x.n0;

/* JADX INFO: loaded from: classes.dex */
public final class V implements p۰۷۹x.X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۲۲۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f۲۲۸b;

    public /* synthetic */ V(Z z3, int i3) {
        this.f۲۲۷a = i3;
        this.f۲۲۸b = z3;
    }

    @Override // p۰۷۹x.X
    public final void a() {
        switch (this.f۲۲۷a) {
            case 0:
                Z z3 = this.f۲۲۸b;
                Z.b(z3, null);
                Z.a(z3, null);
                break;
            default:
                i();
                break;
        }
    }

    @Override // p۰۷۹x.X
    public final void b() {
        switch (this.f۲۲۷a) {
            case 0:
                Z z3 = this.f۲۲۸b;
                Z.b(z3, null);
                Z.a(z3, null);
                break;
        }
    }

    @Override // p۰۷۹x.X
    public final void c(long j3) {
        n0 n0VarD;
        n0 n0VarD2;
        n0 n0VarD3;
        switch (this.f۲۲۷a) {
            case 0:
                Z z3 = this.f۲۲۸b;
                long jK = z3.k(true);
                float f3 = F.f۱۷۷a;
                long jG = X.d.g(Z.c.d(jK), Z.c.e(jK) - 1.0f);
                p۰۷۹x.O o3 = z3.f۲۳۷d;
                if (o3 != null && (n0VarD = o3.d()) != null) {
                    long jE = n0VarD.e(jG);
                    z3.f۲۴۶m = jE;
                    z3.f۲۵۰q.setValue(new Z.c(jE));
                    z3.f۲۴۸o = 0L;
                    z3.f۲۴۹p.setValue(p۰۷۹x.D.f۱۱۷۸۳h);
                    z3.t(false);
                    break;
                }
                break;
            default:
                Z z4 = this.f۲۲۸b;
                if (z4.j()) {
                    C۰۱۹۸l0 r5 = z4.f۲۴۹p;
                    if (((p۰۷۹x.D) r5.getValue()) == null) {
                        r5.setValue(p۰۷۹x.D.f۱۱۷۸۵j);
                        z4.f۲۵۱r = -1;
                        z4.m();
                        p۰۷۹x.O o4 = z4.f۲۳۷d;
                        if (o4 == null || (n0VarD3 = o4.d()) == null || !n0VarD3.c(j3)) {
                            p۰۷۹x.O o5 = z4.f۲۳۷d;
                            if (o5 != null && (n0VarD2 = o5.d()) != null) {
                                int iB = z4.f۲۳۵b.b(n0VarD2.b(j3, true));
                                H0.A aE = Z.e(z4.l().f۲۹۱۹a, p۰۳۶k0.c.u(iB, iB));
                                z4.h(false);
                                p۰۲۸i0.a aVar = z4.f۲۴۲i;
                                if (aVar != null) {
                                    ((p۰۲۸i0.b) aVar).a();
                                }
                                z4.f۲۳۶c.i(aE);
                            }
                        } else if (z4.l().f۲۹۱۹a.f۴۶۳a.length() != 0) {
                            z4.h(false);
                            z4.f۲۴۷n = Integer.valueOf((int) (Z.c(z4, H0.A.a(z4.l(), null, B0.I.f۴۳۶b, 5), j3, true, false, C۰۰۲۱s.f۳۴۲e, true) >> 32));
                        }
                        z4.r(p۰۷۹x.E.f۱۱۷۸۷h);
                        z4.f۲۴۶m = j3;
                        z4.f۲۵۰q.setValue(new Z.c(j3));
                        z4.f۲۴۸o = 0L;
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x0095  */
    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    @Override // p۰۷۹x.X
    public final void d(long j3) {
        n0 n0VarD;
        p۰۲۸i0.a aVar;
        n0 n0VarD2;
        Integer num;
        int iB;
        H0.A aL;
        boolean z3;
        boolean z4;
        long j4;
        switch (this.f۲۲۷a) {
            case 0:
                Z z5 = this.f۲۲۸b;
                z5.f۲۴۸o = Z.c.h(z5.f۲۴۸o, j3);
                p۰۷۹x.O o3 = z5.f۲۳۷d;
                if (o3 != null && (n0VarD = o3.d()) != null) {
                    z5.f۲۵۰q.setValue(new Z.c(Z.c.h(z5.f۲۴۶m, z5.f۲۴۸o)));
                    H0.t tVar = z5.f۲۳۵b;
                    Z.c cVarI = z5.i();
                    p۰۴۵m2.j.c(cVarI);
                    int iB2 = tVar.b(n0VarD.b(cVarI.f۶۷۹۴a, true));
                    long jU = p۰۳۶k0.c.u(iB2, iB2);
                    if (!B0.I.a(jU, z5.l().f۲۹۲۰b)) {
                        p۰۷۹x.O o4 = z5.f۲۳۷d;
                        if ((o4 == null || ((Boolean) o4.f۱۱۸۳۲q.getValue()).booleanValue()) && (aVar = z5.f۲۴۲i) != null) {
                            ((p۰۲۸i0.b) aVar).a();
                        }
                        z5.f۲۳۶c.i(Z.e(z5.l().f۲۹۱۹a, jU));
                        break;
                    }
                }
                break;
            default:
                Z z6 = this.f۲۲۸b;
                if (z6.j() && z6.l().f۲۹۱۹a.f۴۶۳a.length() != 0) {
                    z6.f۲۴۸o = Z.c.h(z6.f۲۴۸o, j3);
                    p۰۷۹x.O o5 = z6.f۲۳۷d;
                    if (o5 != null && (n0VarD2 = o5.d()) != null) {
                        z6.f۲۵۰q.setValue(new Z.c(Z.c.h(z6.f۲۴۶m, z6.f۲۴۸o)));
                        Integer num2 = z6.f۲۴۷n;
                        r rVar = C۰۰۲۱s.f۳۴۲e;
                        if (num2 == null) {
                            Z.c cVarI2 = z6.i();
                            p۰۴۵m2.j.c(cVarI2);
                            if (n0VarD2.c(cVarI2.f۶۷۹۴a)) {
                                num = z6.f۲۴۷n;
                                if (num != null) {
                                    iB = num.intValue();
                                } else {
                                    iB = n0VarD2.b(z6.f۲۴۶m, false);
                                }
                                Z.c cVarI3 = z6.i();
                                p۰۴۵m2.j.c(cVarI3);
                                int iB3 = n0VarD2.b(cVarI3.f۶۷۹۴a, false);
                                if (z6.f۲۴۷n == null || iB != iB3) {
                                    aL = z6.l();
                                    Z.c cVarI4 = z6.i();
                                    p۰۴۵m2.j.c(cVarI4);
                                    z3 = false;
                                    z4 = false;
                                    j4 = cVarI4.f۶۷۹۴a;
                                }
                            } else {
                                int iB4 = z6.f۲۳۵b.b(n0VarD2.b(z6.f۲۴۶m, true));
                                H0.t tVar2 = z6.f۲۳۵b;
                                Z.c cVarI5 = z6.i();
                                p۰۴۵m2.j.c(cVarI5);
                                if (iB4 == tVar2.b(n0VarD2.b(cVarI5.f۶۷۹۴a, true))) {
                                    rVar = C۰۰۲۱s.f۳۴۱d;
                                }
                                aL = z6.l();
                                Z.c cVarI6 = z6.i();
                                p۰۴۵m2.j.c(cVarI6);
                                j4 = cVarI6.f۶۷۹۴a;
                                z3 = false;
                                z4 = false;
                            }
                        } else {
                            num = z6.f۲۴۷n;
                            if (num != null) {
                                iB = num.intValue();
                            } else {
                                iB = n0VarD2.b(z6.f۲۴۶m, false);
                            }
                            Z.c cVarI7 = z6.i();
                            p۰۴۵m2.j.c(cVarI7);
                            int iB5 = n0VarD2.b(cVarI7.f۶۷۹۴a, false);
                            if (z6.f۲۴۷n == null) {
                            }
                            aL = z6.l();
                            Z.c cVarI8 = z6.i();
                            p۰۴۵m2.j.c(cVarI8);
                            z3 = false;
                            z4 = false;
                            j4 = cVarI8.f۶۷۹۴a;
                        }
                        Z.c(z6, aL, j4, z3, z4, rVar, true);
                        int i3 = B0.I.f۴۳۷c;
                    }
                    z6.t(false);
                    break;
                }
                break;
        }
    }

    @Override // p۰۷۹x.X
    public final void e() {
        int i3 = this.f۲۲۷a;
    }

    public void i() {
        Z z3 = this.f۲۲۸b;
        Z.b(z3, null);
        z3.f۲۵۰q.setValue(null);
        z3.t(true);
        z3.f۲۴۷n = null;
        boolean zB = B0.I.b(z3.l().f۲۹۲۰b);
        z3.r(zB ? p۰۷۹x.E.f۱۱۷۸۹j : p۰۷۹x.E.f۱۱۷۸۸i);
        p۰۷۹x.O o3 = z3.f۲۳۷d;
        if (o3 != null) {
            o3.f۱۱۸۲۸m.setValue(Boolean.valueOf(!zB && p۰۰۰a.a.d0(z3, true)));
        }
        p۰۷۹x.O o4 = z3.f۲۳۷d;
        if (o4 != null) {
            o4.f۱۱۸۲۹n.setValue(Boolean.valueOf(!zB && p۰۰۰a.a.d0(z3, false)));
        }
        p۰۷۹x.O o5 = z3.f۲۳۷d;
        if (o5 == null) {
            return;
        }
        o5.f۱۱۸۳۰o.setValue(Boolean.valueOf(zB && p۰۰۰a.a.d0(z3, true)));
    }

    @Override // p۰۷۹x.X
    public final void onCancel() {
        switch (this.f۲۲۷a) {
            case 0:
                break;
            default:
                i();
                break;
        }
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void j() {
    }
}
