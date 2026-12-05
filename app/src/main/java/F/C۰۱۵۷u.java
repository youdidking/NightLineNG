package F;

import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: renamed from: F.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۵۷u extends T.p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C۰۱۵۵s f۲۰۵۰u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p۰۴۱l2.e f۲۰۵۱v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p۰۵۴p.X f۲۰۵۲w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۲۰۵۳x;

    @Override // T.p
    public final void B0() {
        this.f۲۰۵۳x = false;
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final p۰۵۶q0.I h(p۰۵۶q0.J j3, p۰۵۶q0.G g3, long j4) {
        p۰۵۶q0.P pA = g3.a(j4);
        if (!j3.H() || !this.f۲۰۵۳x) {
            Y1.g gVar = (Y1.g) this.f۲۰۵۱v.invoke(new N0.j(p۰۰۰a.a.m(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i)), new N0.a(j4));
            C۰۱۵۵s r10 = this.f۲۰۵۰u;
            B b3 = (B) gVar.f۶۷۶۱h;
            if (!p۰۴۵m2.j.a(r10.d(), b3)) {
                r10.f۲۰۴۷l.setValue(b3);
                E2.d dVar = r10.f۲۰۴۰e.f۱۹۰۲b;
                boolean zD = dVar.d(null);
                Object obj = gVar.f۶۷۶۲i;
                if (zD) {
                    try {
                        C۰۱۵۳p r3 = r10.f۲۰۴۸m;
                        float fD = r10.d().d(obj);
                        if (!Float.isNaN(fD)) {
                            C۰۱۵۳p.a(r3, fD);
                            r10.i(null);
                        }
                        r10.h(obj);
                        dVar.e(null);
                    } catch (Throwable th) {
                        dVar.e(null);
                        throw th;
                    }
                }
                if (!zD) {
                    r10.i(obj);
                }
            }
        }
        this.f۲۰۵۳x = j3.H() || this.f۲۰۵۳x;
        return j3.v0(pA.f۱۰۰۴۴h, pA.f۱۰۰۴۵i, Z1.x.f۶۸۷۸h, new B2.q(j3, this, pA, 2));
    }
}
