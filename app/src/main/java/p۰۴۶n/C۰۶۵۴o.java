package p۰۴۶n;

import B1.c;
import E.C۰۱۳۶z0;
import N0.k;
import T.p;
import Z.a;
import Z.e;
import Z.f;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.F;
import p۰۰۱a0.H;
import p۰۰۱a0.I;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۰۱a0.O;
import p۰۰۱a0.u;
import p۰۰۷c0.d;
import p۰۰۷c0.g;
import p۰۴۵m2.j;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.G;
import p۰۶۲s0.InterfaceC۰۷۸۱p;
import p۰۶۲s0.d0;

/* JADX INFO: renamed from: n.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۵۴o extends p implements InterfaceC۰۷۸۱p, d0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public I f۹۴۶۱A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public O f۹۴۶۲B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f۹۴۶۳u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AbstractC۰۴۵۹p f۹۴۶۴v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f۹۴۶۵w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public O f۹۴۶۶x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f۹۴۶۷y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public k f۹۴۶۸z;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۱p
    public final void c(G g3) {
        J j3;
        if (this.f۹۴۶۶x == K.f۶۸۹۷a) {
            if (!u.c(this.f۹۴۶۳u, u.f۶۹۸۲g)) {
                d.W(g3, this.f۹۴۶۳u, 0L, 0L, 0.0f, 126);
            }
            AbstractC۰۴۵۹p r3 = this.f۹۴۶۴v;
            if (r3 != null) {
                d.h0(g3, r3, 0L, 0L, this.f۹۴۶۵w, null, 118);
            }
        } else {
            p۰۴۵m2.u uVar = new p۰۴۵m2.u();
            if (f.a(g3.f۱۰۵۰۹h.f(), this.f۹۴۶۷y) && g3.getLayoutDirection() == this.f۹۴۶۸z && j.a(this.f۹۴۶۲B, this.f۹۴۶۶x)) {
                I i3 = this.f۹۴۶۱A;
                j.c(i3);
                uVar.f۹۳۱۲h = i3;
            } else {
                AbstractC۰۷۷۲g.q(this, new C۰۱۳۶z0(uVar, this, g3, 3));
            }
            this.f۹۴۶۱A = (I) uVar.f۹۳۱۲h;
            this.f۹۴۶۷y = g3.f۱۰۵۰۹h.f();
            this.f۹۴۶۸z = g3.getLayoutDirection();
            this.f۹۴۶۲B = this.f۹۴۶۶x;
            Object obj = uVar.f۹۳۱۲h;
            j.c(obj);
            I i4 = (I) obj;
            if (!u.c(this.f۹۴۶۳u, u.f۶۹۸۲g)) {
                K.m(g3, i4, this.f۹۴۶۳u);
            }
            AbstractC۰۴۵۹p r4 = this.f۹۴۶۴v;
            if (r4 != null) {
                float f3 = this.f۹۴۶۵w;
                g gVar = g.f۷۸۸۶a;
                if (i4 instanceof p۰۰۱a0.G) {
                    Z.d dVar = ((p۰۰۱a0.G) i4).f۶۸۹۴a;
                    g3.X(r4, X.d.g(dVar.f۶۷۹۶a, dVar.f۶۷۹۷b), X.d.h(dVar.d(), dVar.c()), f3, gVar, null, 3);
                } else {
                    if (i4 instanceof H) {
                        H h3 = (H) i4;
                        j3 = h3.f۶۸۹۶b;
                        if (j3 == null) {
                            e eVar = h3.f۶۸۹۵a;
                            float fB = a.b(eVar.f۶۸۰۷h);
                            g3.C(r4, X.d.g(eVar.f۶۸۰۰a, eVar.f۶۸۰۱b), X.d.h(eVar.b(), eVar.a()), X.k.b(fB, fB), f3, gVar, null, 3);
                        }
                    } else {
                        if (!(i4 instanceof F)) {
                            throw new c();
                        }
                        j3 = ((F) i4).f۶۸۹۳a;
                    }
                    g3.P(j3, r4, f3, gVar, null, 3);
                }
            }
        }
        g3.a();
    }

    @Override // p۰۶۲s0.d0
    public final void q0() {
        this.f۹۴۶۷y = 9205357640488583168L;
        this.f۹۴۶۸z = null;
        this.f۹۴۶۱A = null;
        this.f۹۴۶۲B = null;
        AbstractC۰۷۷۲g.m(this);
    }
}
