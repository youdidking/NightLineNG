package p۰۴۶n;

import android.content.Context;
import android.widget.EdgeEffect;
import p۰۰۰a.a;

/* JADX INFO: loaded from: classes.dex */
public final class N extends EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۹۳۵۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f۹۳۵۷b;

    public N(Context context) {
        super(context);
        this.f۹۳۵۶a = a.e(context).f۴۵۹۴h * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i3) {
        this.f۹۳۵۷b = 0.0f;
        super.onAbsorb(i3);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f3) {
        this.f۹۳۵۷b = 0.0f;
        super.onPull(f3);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f۹۳۵۷b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f3, float f4) {
        this.f۹۳۵۷b = 0.0f;
        super.onPull(f3, f4);
    }
}
