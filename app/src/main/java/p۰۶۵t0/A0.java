package p۰۶۵t0;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A0 f۱۱۰۰۲a = new A0();

    public final boolean a(MotionEvent motionEvent, int i3) {
        float rawX = motionEvent.getRawX(i3);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            float rawY = motionEvent.getRawY(i3);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
        }
        return false;
    }
}
