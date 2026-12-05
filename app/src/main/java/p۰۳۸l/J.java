package p۰۳۸l;

import N0.b;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۸۷۶۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۸۷۶۲b;

    public J(float f3, b bVar) {
        this.f۸۷۶۱a = f3;
        float fB = bVar.b();
        float f4 = K.f۸۷۶۳a;
        this.f۸۷۶۲b = fB * 386.0878f * 160.0f * 0.84f;
    }

    public final I a(float f3) {
        double dB = b(f3);
        double d3 = K.f۸۷۶۳a;
        double d4 = d3 - 1.0d;
        return new I(f3, (float) (Math.exp((d3 / d4) * dB) * ((double) (this.f۸۷۶۱a * this.f۸۷۶۲b))), (long) (Math.exp(dB / d4) * 1000.0d));
    }

    public final double b(float f3) {
        float[] fArr = AbstractC۰۵۹۷b.f۸۷۷۵a;
        return Math.log(((double) (Math.abs(f3) * 0.35f)) / ((double) (this.f۸۷۶۱a * this.f۸۷۶۲b)));
    }
}
