package p۰۲۱g0;

import A.h;
import G0.C۰۱۷۲l;
import H.C۰۱۸۱d;
import H.C۰۱۹۲i0;
import H.C۰۱۹۸l0;
import H.X;
import N0.k;
import Z.f;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۷c0.d;
import p۰۱۷f0.b;

/* JADX INFO: loaded from: classes.dex */
public final class I extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۹۸l0 f۸۱۲۲e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۱۹۸l0 f۸۱۲۳f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E f۸۱۲۴g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۱۹۲i0 f۸۱۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f۸۱۲۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C۰۴۵۶m f۸۱۲۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۸۱۲۸k;

    public I(C۰۵۵۳c r4) {
        f fVar = new f(0L);
        X x3 = X.f۲۷۲۶m;
        this.f۸۱۲۲e = C۰۱۸۱d.O(fVar, x3);
        this.f۸۱۲۳f = C۰۱۸۱d.O(Boolean.FALSE, x3);
        E e3 = new E(r4);
        e3.f۸۱۰۳f = new h(19, this);
        this.f۸۱۲۴g = e3;
        this.f۸۱۲۵h = C۰۱۸۱d.N(0);
        this.f۸۱۲۶i = 1.0f;
        this.f۸۱۲۸k = -1;
    }

    @Override // p۰۱۷f0.b
    public final void a(float f3) {
        this.f۸۱۲۶i = f3;
    }

    @Override // p۰۱۷f0.b
    public final void b(C۰۴۵۶m r3) {
        this.f۸۱۲۷j = r3;
    }

    @Override // p۰۱۷f0.b
    public final long d() {
        return ((f) this.f۸۱۲۲e.getValue()).f۶۸۰۸a;
    }

    @Override // p۰۱۷f0.b
    public final void e(d dVar) {
        C۰۴۵۶m r3 = this.f۸۱۲۷j;
        E e3 = this.f۸۱۲۴g;
        if (r3 == null) {
            r3 = (C۰۴۵۶m) e3.f۸۱۰۴g.getValue();
        }
        if (((Boolean) this.f۸۱۲۳f.getValue()).booleanValue() && dVar.getLayoutDirection() == k.f۴۶۰۸i) {
            long jY = dVar.y();
            C۰۱۷۲l r4 = dVar.a0();
            long jN = r4.n();
            r4.h().f();
            try {
                ((B.X) r4.f۲۴۴۱b).q(-1.0f, 1.0f, jY);
                e3.e(dVar, this.f۸۱۲۶i, r3);
                r4.h().b();
                r4.A(jN);
            } catch (Throwable th) {
                r4.h().b();
                r4.A(jN);
                throw th;
            }
        } else {
            e3.e(dVar, this.f۸۱۲۶i, r3);
        }
        this.f۸۱۲۸k = this.f۸۱۲۵h.h();
    }
}
