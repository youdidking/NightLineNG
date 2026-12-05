package p۰۴۲m;

import X.k;

/* JADX INFO: loaded from: classes.dex */
public final class C implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۸۹۲۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۸۹۲۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC۰۶۳۴x f۸۹۳۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۸۹۳۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f۸۹۳۲e;

    public C(int i3, int i4, InterfaceC۰۶۳۴x r7) {
        this.f۸۹۲۸a = i3;
        this.f۸۹۲۹b = i4;
        this.f۸۹۳۰c = r7;
        this.f۸۹۳۱d = ((long) i3) * 1000000;
        this.f۸۹۳۲e = ((long) i4) * 1000000;
    }

    @Override // p۰۴۲m.A
    public final float b(long j3, float f3, float f4, float f5) {
        float fT = this.f۸۹۲۸a == 0 ? 1.0f : k.t(j3 - this.f۸۹۳۲e, 0L, this.f۸۹۳۱d) / this.f۸۹۳۱d;
        if (fT < 0.0f) {
            fT = 0.0f;
        }
        float fA = this.f۸۹۳۰c.a(fT <= 1.0f ? fT : 1.0f);
        m0 m0Var = n0.f۹۱۵۲a;
        return (f4 * fA) + ((1 - fA) * f3);
    }

    @Override // p۰۴۲m.A
    public final float c(long j3, float f3, float f4, float f5) {
        long jT = k.t(j3 - this.f۸۹۳۲e, 0L, this.f۸۹۳۱d);
        if (jT < 0) {
            return 0.0f;
        }
        if (jT == 0) {
            return f5;
        }
        return (b(jT, f3, f4, f5) - b(jT - 1000000, f3, f4, f5)) * 1000.0f;
    }

    @Override // p۰۴۲m.A
    public final long d(float f3, float f4, float f5) {
        return ((long) (this.f۸۹۲۹b + this.f۸۹۲۸a)) * 1000000;
    }
}
