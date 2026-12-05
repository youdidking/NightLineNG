package A;

import B0.C۰۰۳۴f;
import B0.F;
import B0.G;
import B0.J;
import B0.p;
import G0.o;
import Z1.w;
import java.util.List;
import p۰۷۹x.L;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C۰۰۳۴f f۱۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J f۱۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f۱۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۱۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۱۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۱۷f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۱۸g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f۲۰i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public N0.b f۲۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f۲۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public N0.k f۲۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public G f۲۵n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f۲۱j = a.f۰a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f۲۶o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f۲۷p = -1;

    public d(C۰۰۳۴f r3, J j3, o oVar, int i3, boolean z3, int i4, int i5, List list) {
        this.f۱۲a = r3;
        this.f۱۳b = j3;
        this.f۱۴c = oVar;
        this.f۱۵d = i3;
        this.f۱۶e = z3;
        this.f۱۷f = i4;
        this.f۱۸g = i5;
        this.f۱۹h = list;
    }

    public final int a(int i3, N0.k kVar) {
        int i4 = this.f۲۶o;
        int i5 = this.f۲۷p;
        if (i3 == i4 && i4 != -1) {
            return i5;
        }
        int iK = L.k(b(p۰۳۶k0.c.c(0, i3, 0, Integer.MAX_VALUE), kVar).f۴۹۰e);
        this.f۲۶o = i3;
        this.f۲۷p = iK;
        return iK;
    }

    public final B0.n b(long j3, N0.k kVar) {
        p pVarD = d(kVar);
        long jV = p۰۰۰a.a.V(j3, this.f۱۶e, this.f۱۵d, pVarD.c());
        boolean z3 = this.f۱۶e;
        int i3 = this.f۱۵d;
        int i4 = this.f۱۷f;
        int i5 = 1;
        if (z3 || !p۰۵۳o2.a.Q(i3, 2)) {
            if (i4 < 1) {
                i4 = 1;
            }
            i5 = i4;
        }
        return new B0.n(pVarD, jV, i5, p۰۵۳o2.a.Q(this.f۱۵d, 2));
    }

    public final void c(N0.b bVar) {
        long jA;
        N0.b bVar2 = this.f۲۲k;
        if (bVar != null) {
            int i3 = a.f۱b;
            jA = a.a(bVar.b(), bVar.r());
        } else {
            jA = a.f۰a;
        }
        if (bVar2 == null) {
            this.f۲۲k = bVar;
            this.f۲۱j = jA;
        } else if (bVar == null || this.f۲۱j != jA) {
            this.f۲۲k = bVar;
            this.f۲۱j = jA;
            this.f۲۳l = null;
            this.f۲۵n = null;
            this.f۲۷p = -1;
            this.f۲۶o = -1;
        }
    }

    public final p d(N0.k kVar) {
        p pVar = this.f۲۳l;
        if (pVar == null || kVar != this.f۲۴m || pVar.b()) {
            this.f۲۴m = kVar;
            C۰۰۳۴f r3 = this.f۱۲a;
            J jO0 = p۰۵۳o2.a.o0(this.f۱۳b, kVar);
            N0.b bVar = this.f۲۲k;
            p۰۴۵m2.j.c(bVar);
            o oVar = this.f۱۴c;
            List list = this.f۱۹h;
            if (list == null) {
                list = w.f۶۸۷۷h;
            }
            pVar = new p(r3, jO0, list, bVar, oVar);
        }
        this.f۲۳l = pVar;
        return pVar;
    }

    public final G e(N0.k kVar, long j3, B0.n nVar) {
        float fMin = Math.min(nVar.f۴۸۶a.c(), nVar.f۴۸۹d);
        C۰۰۳۴f r5 = this.f۱۲a;
        J j4 = this.f۱۳b;
        List list = this.f۱۹h;
        if (list == null) {
            list = w.f۶۸۷۷h;
        }
        int i3 = this.f۱۷f;
        boolean z3 = this.f۱۶e;
        int i4 = this.f۱۵d;
        N0.b bVar = this.f۲۲k;
        p۰۴۵m2.j.c(bVar);
        return new G(new F(r5, j4, list, i3, z3, i4, bVar, kVar, this.f۱۴c, j3), nVar, p۰۳۶k0.c.O(j3, p۰۰۰a.a.m(L.k(fMin), L.k(nVar.f۴۹۰e))));
    }
}
