package p۰۳۶k0;

import android.view.KeyEvent;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f۸۷۱۳a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return j.a(this.f۸۷۱۳a, ((b) obj).f۸۷۱۳a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۸۷۱۳a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f۸۷۱۳a + ')';
    }
}
