package p۰۱۷f0;

import B.X;
import N0.k;
import Z.f;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۷c0.d;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C۰۴۵۱h f۸۰۸۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C۰۴۵۶m f۸۰۸۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f۸۰۸۹c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f۸۰۹۰d = k.f۴۶۰۷h;

    public abstract void a(float f3);

    public abstract void b(C۰۴۵۶m r3);

    public final void c(d dVar, long j3, float f3, C۰۴۵۶m r8) {
        if (this.f۸۰۸۹c != f3) {
            a(f3);
            this.f۸۰۸۹c = f3;
        }
        if (!j.a(this.f۸۰۸۸b, r8)) {
            b(r8);
            this.f۸۰۸۸b = r8;
        }
        k layoutDirection = dVar.getLayoutDirection();
        if (this.f۸۰۹۰d != layoutDirection) {
            this.f۸۰۹۰d = layoutDirection;
        }
        float fD = f.d(dVar.f()) - f.d(j3);
        float fB = f.b(dVar.f()) - f.b(j3);
        ((X) dVar.a0().f۲۴۴۱b).j(0.0f, 0.0f, fD, fB);
        if (f3 > 0.0f) {
            try {
                if (f.d(j3) > 0.0f && f.b(j3) > 0.0f) {
                    e(dVar);
                }
            } finally {
                ((X) dVar.a0().f۲۴۴۱b).j(-0.0f, -0.0f, -fD, -fB);
            }
        }
    }

    public abstract long d();

    public abstract void e(d dVar);
}
