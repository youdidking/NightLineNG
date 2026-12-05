package androidx.lifecycle;

import B.X;
import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class E extends Fragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f۷۴۵۵i = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public X f۷۴۵۶h;

    public final void a(EnumC۰۵۰۱n r3) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            p۰۴۵m2.j.e(activity, "activity");
            J.e(activity, r3);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC۰۵۰۱n.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC۰۵۰۱n.ON_DESTROY);
        this.f۷۴۵۶h = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC۰۵۰۱n.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        X x3 = this.f۷۴۵۶h;
        if (x3 != null) {
            ((B) x3.f۲۳۱h).a();
        }
        a(EnumC۰۵۰۱n.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        X x3 = this.f۷۴۵۶h;
        if (x3 != null) {
            B b3 = (B) x3.f۲۳۱h;
            int i3 = b3.f۷۴۴۷h + 1;
            b3.f۷۴۴۷h = i3;
            if (i3 == 1 && b3.f۷۴۵۰k) {
                b3.f۷۴۵۲m.d(EnumC۰۵۰۱n.ON_START);
                b3.f۷۴۵۰k = false;
            }
        }
        a(EnumC۰۵۰۱n.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC۰۵۰۱n.ON_STOP);
    }
}
