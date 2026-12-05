package D;

import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۷l;
import p۰۶۲s0.InterfaceC۰۷۸۱p;
import p۰۶۲s0.InterfaceC۰۷۸۷w;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public abstract class y extends T.p implements InterfaceC۰۷۷۷l, InterfaceC۰۷۸۱p, InterfaceC۰۷۸۷w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f۸۱۵A;
    public boolean C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p۰۵۵q.k f۸۱۸u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f۸۱۹v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f۸۲۰w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p۰۰۱a0.v f۸۲۱x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p۰۴۱l2.a f۸۲۲y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public F f۸۲۳z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f۸۱۶B = 0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final p۰۳۱j.w f۸۱۷D = new p۰۳۱j.w();

    public y(p۰۵۵q.k kVar, boolean z3, float f3, E.B b3, E.C c3) {
        this.f۸۱۸u = kVar;
        this.f۸۱۹v = z3;
        this.f۸۲۰w = f3;
        this.f۸۲۱x = b3;
        this.f۸۲۲y = c3;
    }

    @Override // T.p
    public final void A0() {
        AbstractC۰۸۸۳z.r(w0(), null, 0, new x(this, null), 3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۷w
    public final void G(long j3) {
        this.C = true;
        N0.b bVar = AbstractC۰۷۷۲g.t(this).f۱۰۴۹۶x;
        this.f۸۱۶B = p۰۰۰a.a.l0(j3);
        float f3 = this.f۸۲۰w;
        this.f۸۱۵A = Float.isNaN(f3) ? q.a(bVar, this.f۸۱۹v, this.f۸۱۶B) : bVar.O(f3);
        p۰۳۱j.w wVar = this.f۸۱۷D;
        Object[] objArr = wVar.f۸۶۴۰a;
        int i3 = wVar.f۸۶۴۱b;
        for (int i4 = 0; i4 < i3; i4++) {
            K0((p۰۵۵q.p) objArr[i4]);
        }
        Z1.m.f0(wVar.f۸۶۴۰a, 0, wVar.f۸۶۴۱b);
        wVar.f۸۶۴۱b = 0;
    }

    public abstract void I0(p۰۵۵q.n nVar, long j3, float f3);

    public abstract void J0(p۰۰۷c0.d dVar);

    public final void K0(p۰۵۵q.p pVar) {
        p۰۵۵q.n nVar;
        if (pVar instanceof p۰۵۵q.n) {
            I0((p۰۵۵q.n) pVar, this.f۸۱۶B, this.f۸۱۵A);
            return;
        }
        if (pVar instanceof p۰۵۵q.o) {
            nVar = ((p۰۵۵q.o) pVar).f۱۰۰۱۰a;
        } else if (!(pVar instanceof p۰۵۵q.m)) {
            return;
        } else {
            nVar = ((p۰۵۵q.m) pVar).f۱۰۰۰۸a;
        }
        L0(nVar);
    }

    public abstract void L0(p۰۵۵q.n nVar);

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(p۰۶۲s0.G g3) {
        g3.a();
        F f3 = this.f۸۲۳z;
        if (f3 != null) {
            f3.a(g3, this.f۸۱۵A, this.f۸۲۱x.a());
        }
        J0(g3);
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }
}
