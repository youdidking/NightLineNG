package p۰۷۹x;

import B.Z;
import B0.I;
import H.C۰۱۹۸l0;
import H0.A;
import H0.G;
import H0.t;
import Y1.n;
import Z.d;
import p۰۰۰a.a;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۵۶q0.r;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۵t0.Z0;
import p۰۶۵t0.a1;

/* JADX INFO: renamed from: x.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۰۲t extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O f۱۲۱۰۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۱۰۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z0 f۱۲۱۰۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Z f۱۲۱۰۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ A f۱۲۱۰۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ t f۱۲۱۰۷n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۰۲t(O o3, boolean z3, Z0 z4, Z z5, A a3, t tVar) {
        super(1);
        this.f۱۲۱۰۲i = o3;
        this.f۱۲۱۰۳j = z3;
        this.f۱۲۱۰۴k = z4;
        this.f۱۲۱۰۵l = z5;
        this.f۱۲۱۰۶m = a3;
        this.f۱۲۱۰۷n = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        boolean zD0;
        n0 n0VarD;
        G g3;
        r rVar;
        r rVar2;
        C۰۷۶۶a r9;
        d dVarB0;
        d dVarY;
        r rVar3 = (r) obj;
        O o3 = this.f۱۲۱۰۲i;
        o3.f۱۱۸۲۳h = rVar3;
        n0 n0VarD2 = o3.d();
        if (n0VarD2 != null) {
            n0VarD2.f۱۲۰۳۴b = rVar3;
        }
        if (this.f۱۲۱۰۳j) {
            E eA = o3.a();
            E e3 = E.f۱۱۷۸۸i;
            C۰۱۹۸l0 r3 = o3.f۱۱۸۳۰o;
            A a3 = this.f۱۲۱۰۶m;
            Z z3 = this.f۱۲۱۰۵l;
            if (eA == e3) {
                if (((Boolean) o3.f۱۱۸۲۷l.getValue()).booleanValue() && ((a1) this.f۱۲۱۰۴k).a()) {
                    z3.s();
                } else {
                    z3.m();
                }
                o3.f۱۱۸۲۸m.setValue(Boolean.valueOf(a.d0(z3, true)));
                o3.f۱۱۸۲۹n.setValue(Boolean.valueOf(a.d0(z3, false)));
                zD0 = I.b(a3.f۲۹۲۰b);
            } else if (o3.a() == E.f۱۱۷۸۹j) {
                zD0 = a.d0(z3, true);
            } else {
                L.p(o3, a3, this.f۱۲۱۰۷n);
                n0VarD = o3.d();
                if (n0VarD != null && (g3 = o3.f۱۱۸۲۰e) != null && o3.b() && (rVar = n0VarD.f۱۲۰۳۴b) != null && rVar.p() && (rVar2 = n0VarD.f۱۲۰۳۵c) != null) {
                    r9 = new C۰۷۶۶a(14, rVar);
                    dVarB0 = p۰۳۶k0.c.B0(rVar);
                    dVarY = rVar.Y(rVar2, false);
                    if (j.a((G) g3.f۲۹۴۶a.f۲۹۲۳b.get(), g3)) {
                        g3.f۲۹۴۷b.f(this.f۱۲۱۰۶m, this.f۱۲۱۰۷n, n0VarD.f۱۲۰۳۳a, r9, dVarB0, dVarY);
                    }
                }
            }
            r3.setValue(Boolean.valueOf(zD0));
            L.p(o3, a3, this.f۱۲۱۰۷n);
            n0VarD = o3.d();
            if (n0VarD != null) {
                r9 = new C۰۷۶۶a(14, rVar);
                dVarB0 = p۰۳۶k0.c.B0(rVar);
                dVarY = rVar.Y(rVar2, false);
                if (j.a((G) g3.f۲۹۴۶a.f۲۹۲۳b.get(), g3)) {
                    g3.f۲۹۴۷b.f(this.f۱۲۱۰۶m, this.f۱۲۱۰۷n, n0VarD.f۱۲۰۳۳a, r9, dVarB0, dVarY);
                }
            }
        }
        return n.f۶۷۷۲a;
    }
}
