package p۰۰۵b1;

import android.view.DisplayCutout;
import java.util.Objects;

/* JADX INFO: renamed from: b1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۲۷e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f۷۸۴۰a;

    public C۰۵۲۷e(DisplayCutout displayCutout) {
        this.f۷۸۴۰a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C۰۵۲۷e.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f۷۸۴۰a, ((C۰۵۲۷e) obj).f۷۸۴۰a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f۷۸۴۰a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f۷۸۴۰a + "}";
    }
}
