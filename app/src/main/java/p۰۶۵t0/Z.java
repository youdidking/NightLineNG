package p۰۶۵t0;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f۱۱۱۹۳a;

    public Z(ViewConfiguration viewConfiguration) {
        this.f۱۱۱۹۳a = viewConfiguration;
    }

    @Override // p۰۶۵t0.T0
    public final float a() {
        return this.f۱۱۱۹۳a.getScaledTouchSlop();
    }

    @Override // p۰۶۵t0.T0
    public final float b() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C۰۸۰۹a0.f۱۱۲۰۲a.b(this.f۱۱۱۹۳a);
        }
        return 2.0f;
    }

    @Override // p۰۶۵t0.T0
    public final float c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C۰۸۰۹a0.f۱۱۲۰۲a.a(this.f۱۱۱۹۳a);
        }
        return 16.0f;
    }

    @Override // p۰۶۵t0.T0
    public final float d() {
        return this.f۱۱۱۹۳a.getScaledMaximumFlingVelocity();
    }

    @Override // p۰۶۵t0.T0
    public final long e() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // p۰۶۵t0.T0
    public final long f() {
        return ViewConfiguration.getLongPressTimeout();
    }
}
