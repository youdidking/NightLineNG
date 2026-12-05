package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC۰۴۹۵h {
    final /* synthetic */ B this$0;

    public A(B b3) {
        this.this$0 = b3;
    }

    @Override // androidx.lifecycle.AbstractC۰۴۹۵h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        p۰۴۵m2.j.f(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i3 = E.f۷۴۵۵i;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            p۰۴۵m2.j.d(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((E) fragmentFindFragmentByTag).f۷۴۵۶h = this.this$0.f۷۴۵۴o;
        }
    }

    @Override // androidx.lifecycle.AbstractC۰۴۹۵h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        B b3 = this.this$0;
        int i3 = b3.f۷۴۴۸i - 1;
        b3.f۷۴۴۸i = i3;
        if (i3 == 0) {
            Handler handler = b3.f۷۴۵۱l;
            p۰۴۵m2.j.c(handler);
            handler.postDelayed(b3.f۷۴۵۳n, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        p۰۴۵m2.j.f(activity, "activity");
        y.a(activity, new z(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC۰۴۹۵h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        p۰۴۵m2.j.f(activity, "activity");
        B b3 = this.this$0;
        int i3 = b3.f۷۴۴۷h - 1;
        b3.f۷۴۴۷h = i3;
        if (i3 == 0 && b3.f۷۴۴۹j) {
            b3.f۷۴۵۲m.d(EnumC۰۵۰۱n.ON_STOP);
            b3.f۷۴۵۰k = true;
        }
    }
}
