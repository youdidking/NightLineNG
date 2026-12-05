package p۰۰۵b1;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f۷۷۹۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Interpolator f۷۷۹۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۷۷۹۹c;

    public D(Interpolator interpolator, long j3) {
        this.f۷۷۹۸b = interpolator;
        this.f۷۷۹۹c = j3;
    }

    public long a() {
        return this.f۷۷۹۹c;
    }

    public float b() {
        Interpolator interpolator = this.f۷۷۹۸b;
        return interpolator != null ? interpolator.getInterpolation(this.f۷۷۹۷a) : this.f۷۷۹۷a;
    }

    public void c(float f3) {
        this.f۷۷۹۷a = f3;
    }
}
