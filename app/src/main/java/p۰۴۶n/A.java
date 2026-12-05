package p۰۴۶n;

import T.p;
import p۰۰۱a0.u;
import p۰۰۷c0.b;
import p۰۰۷c0.d;
import p۰۵۵q.k;
import p۰۶۲s0.G;
import p۰۶۲s0.InterfaceC۰۷۸۱p;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public final class A extends p implements InterfaceC۰۷۸۱p {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final k f۹۳۱۴u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۹۳۱۵v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۹۳۱۶w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۹۳۱۷x;

    public A(k kVar) {
        this.f۹۳۱۴u = kVar;
    }

    @Override // T.p
    public final void A0() {
        AbstractC۰۸۸۳z.r(w0(), null, 0, new C۰۶۶۴z(this, null), 3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        long jB;
        g3.a();
        boolean z3 = this.f۹۳۱۵v;
        b bVar = g3.f۱۰۵۰۹h;
        if (z3) {
            jB = u.b(0.3f, u.f۶۹۷۷b);
        } else if (!this.f۹۳۱۶w && !this.f۹۳۱۷x) {
            return;
        } else {
            jB = u.b(0.1f, u.f۶۹۷۷b);
        }
        d.W(g3, jB, 0L, bVar.f(), 0.0f, 122);
    }
}
