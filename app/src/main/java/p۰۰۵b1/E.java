package p۰۰۵b1;

import C0.l;
import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D f۷۸۰۰a;

    public E(int i3, Interpolator interpolator, long j3) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f۷۸۰۰a = new C(l.h(i3, interpolator, j3));
        } else {
            this.f۷۸۰۰a = new A(interpolator, j3);
        }
    }
}
