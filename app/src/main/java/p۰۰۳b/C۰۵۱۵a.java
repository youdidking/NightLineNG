package p۰۰۳b;

import android.window.BackEvent;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: b.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۱۵a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۵۱۵a f۷۶۴۳a = new C۰۵۱۵a();

    public final BackEvent a(float f3, float f4, float f5, int i3) {
        return new BackEvent(f3, f4, f5, i3);
    }

    public final float b(BackEvent backEvent) {
        j.f(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int c(BackEvent backEvent) {
        j.f(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float d(BackEvent backEvent) {
        j.f(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float e(BackEvent backEvent) {
        j.f(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
