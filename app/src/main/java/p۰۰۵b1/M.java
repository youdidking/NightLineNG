package p۰۰۵b1;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class M extends L {
    public M(T t3, WindowInsets windowInsets) {
        super(t3, windowInsets);
    }

    @Override // p۰۰۵b1.P
    public T a() {
        return T.b(null, this.f۷۸۱۹c.consumeDisplayCutout());
    }

    @Override // p۰۰۵b1.P
    public C۰۵۲۷e e() {
        DisplayCutout displayCutout = this.f۷۸۱۹c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C۰۵۲۷e(displayCutout);
    }

    @Override // p۰۰۵b1.K, p۰۰۵b1.P
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M)) {
            return false;
        }
        M m3 = (M) obj;
        return Objects.equals(this.f۷۸۱۹c, m3.f۷۸۱۹c) && Objects.equals(this.f۷۸۲۳g, m3.f۷۸۲۳g);
    }

    @Override // p۰۰۵b1.P
    public int hashCode() {
        return this.f۷۸۱۹c.hashCode();
    }
}
