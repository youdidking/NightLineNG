package p۰۷۹x;

import B.Z;
import H0.A;
import H0.t;
import Y.h;
import Y.o;
import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۶۵t0.C۰۸۳۱l0;
import p۰۶۵t0.P0;

/* JADX INFO: renamed from: x.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۰۳u extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O f۱۲۱۰۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ o f۱۲۱۰۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۱۱۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۱۱۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Z f۱۲۱۱۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ t f۱۲۱۱۳n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۰۳u(O o3, o oVar, boolean z3, boolean z4, Z z5, t tVar) {
        super(1);
        this.f۱۲۱۰۸i = o3;
        this.f۱۲۱۰۹j = oVar;
        this.f۱۲۱۱۰k = z3;
        this.f۱۲۱۱۱l = z4;
        this.f۱۲۱۱۲m = z5;
        this.f۱۲۱۱۳n = tVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        P0 p0;
        long j3 = ((Z.c) obj).f۶۷۹۴a;
        boolean z3 = !this.f۱۲۱۱۰k;
        O o3 = this.f۱۲۱۰۸i;
        if (!o3.b()) {
            this.f۱۲۱۰۹j.a(h.f۶۷۲۵m);
        } else if (z3 && (p0 = o3.f۱۱۸۱۸c) != null) {
            ((C۰۸۳۱l0) p0).b();
        }
        if (o3.b() && this.f۱۲۱۱۱l) {
            if (o3.a() != E.f۱۱۷۸۸i) {
                n0 n0VarD = o3.d();
                if (n0VarD != null) {
                    int iB = this.f۱۲۱۱۳n.b(n0VarD.b(j3, true));
                    o3.f۱۱۸۳۵t.i(A.a((A) o3.f۱۱۸۱۹d.f۱۲۳۰۵i, null, p۰۳۶k0.c.u(iB, iB), 5));
                    if (o3.f۱۱۸۱۶a.f۱۱۸۸۰a.f۴۶۳a.length() > 0) {
                        o3.f۱۱۸۲۶k.setValue(E.f۱۱۷۸۹j);
                    }
                }
            } else {
                this.f۱۲۱۱۲m.g(new Z.c(j3));
            }
        }
        return n.f۶۷۷۲a;
    }
}
