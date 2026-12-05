package p۰۷۹x;

import B.Z;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import H0.A;
import H0.t;
import N0.b;
import T.a;
import T.n;
import T.q;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۴۵m2.k;
import p۰۵۶q0.r;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: renamed from: x.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۹۷n extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Z f۱۲۰۲۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O f۱۲۰۲۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۰۲۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۰۲۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۱۲۰۲۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ A f۱۲۰۲۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ t f۱۲۰۳۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ b f۱۲۰۳۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۳۲q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۸۹۷n(Z z3, O o3, boolean z4, boolean z5, c cVar, A a3, t tVar, b bVar, int i3) {
        super(2);
        this.f۱۲۰۲۴i = z3;
        this.f۱۲۰۲۵j = o3;
        this.f۱۲۰۲۶k = z4;
        this.f۱۲۰۲۷l = z5;
        this.f۱۲۰۲۸m = cVar;
        this.f۱۲۰۲۹n = a3;
        this.f۱۲۰۳۰o = tVar;
        this.f۱۲۰۳۱p = bVar;
        this.f۱۲۰۳۲q = i3;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        boolean z3;
        C۰۲۰۷q r8 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r8.F()) {
            r8.U();
        } else {
            C۰۸۹۶m r9 = new C۰۸۹۶m(this.f۱۲۰۲۵j, this.f۱۲۰۲۸m, this.f۱۲۰۲۹n, this.f۱۲۰۳۰o, this.f۱۲۰۳۱p, this.f۱۲۰۳۲q);
            n nVar = n.f۶۴۶۹b;
            int i3 = r8.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r3 = r8.n();
            q qVarD = a.d(r8, nVar);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r4 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r8.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r8.d0();
            if (r8.f۲۸۰۹O) {
                r8.m(r4);
            } else {
                r8.m0();
            }
            C۰۱۸۱d.V(r8, r9, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r8, r3, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r10 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r8.f۲۸۰۹O || !j.a(r8.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r8, i3, r10);
            }
            C۰۱۸۱d.V(r8, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            r8.r(true);
            O o3 = this.f۱۲۰۲۵j;
            E eA = o3.a();
            E e3 = E.f۱۱۷۸۷h;
            boolean z4 = this.f۱۲۰۲۶k;
            if (eA != e3 && o3.c() != null) {
                r rVarC = o3.c();
                j.c(rVarC);
                z3 = rVarC.p() && z4;
            }
            Z z5 = this.f۱۲۰۲۴i;
            L.f(z5, z3, r8, 0);
            if (o3.a() == E.f۱۱۷۸۹j && !this.f۱۲۰۲۷l && z4) {
                r8.Z(-2032274);
                L.e(z5, r8, 0);
            } else {
                r8.Z(-1955394);
            }
            r8.r(false);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
