package androidx.lifecycle;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AbstractC۰۴۹۵h {
    final /* synthetic */ B this$0;

    public z(B b3) {
        this.this$0 = b3;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        this.this$0.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        B b3 = this.this$0;
        int i3 = b3.f۷۴۴۷h + 1;
        b3.f۷۴۴۷h = i3;
        if (i3 == 1 && b3.f۷۴۵۰k) {
            b3.f۷۴۵۲m.d(EnumC۰۵۰۱n.ON_START);
            b3.f۷۴۵۰k = false;
        }
    }
}
