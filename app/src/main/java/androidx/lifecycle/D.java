package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class D implements Application.ActivityLifecycleCallbacks {
    public static final C Companion = new C();

    public static final void registerIn(Activity activity) {
        Companion.getClass();
        p۰۴۵m2.j.f(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new D());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        p۰۴۵m2.j.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        p۰۴۵m2.j.f(activity, "activity");
        int i3 = E.f۷۴۵۵i;
        J.e(activity, EnumC۰۵۰۱n.ON_CREATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        int i3 = E.f۷۴۵۵i;
        J.e(activity, EnumC۰۵۰۱n.ON_RESUME);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        int i3 = E.f۷۴۵۵i;
        J.e(activity, EnumC۰۵۰۱n.ON_START);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreDestroyed(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        int i3 = E.f۷۴۵۵i;
        J.e(activity, EnumC۰۵۰۱n.ON_DESTROY);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        int i3 = E.f۷۴۵۵i;
        J.e(activity, EnumC۰۵۰۱n.ON_PAUSE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStopped(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        int i3 = E.f۷۴۵۵i;
        J.e(activity, EnumC۰۵۰۱n.ON_STOP);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        p۰۴۵m2.j.f(activity, "activity");
        p۰۴۵m2.j.f(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
    }
}
