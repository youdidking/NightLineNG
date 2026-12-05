package p۰۰۵b1;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class C extends D {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowInsetsAnimation f۷۷۹۶d;

    public C(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.f۷۷۹۶d = windowInsetsAnimation;
    }

    @Override // p۰۰۵b1.D
    public final long a() {
        return this.f۷۷۹۶d.getDurationMillis();
    }

    @Override // p۰۰۵b1.D
    public final float b() {
        return this.f۷۷۹۶d.getInterpolatedFraction();
    }

    @Override // p۰۰۵b1.D
    public final void c(float f3) {
        this.f۷۷۹۶d.setFraction(f3);
    }
}
