package p۰۰۵b1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f۷۸۳۱b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f۷۸۳۲a;

    static {
        f۷۸۳۱b = Build.VERSION.SDK_INT >= 30 ? O.f۷۸۲۸q : P.f۷۸۲۹b;
    }

    public T() {
        this.f۷۸۳۲a = new P(this);
    }

    public static T b(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        T t3 = new T(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i3 = AbstractC۰۵۴۰s.f۷۸۵۳a;
            T tA = AbstractC۰۵۳۵m.a(view);
            P p3 = t3.f۷۸۳۲a;
            p3.q(tA);
            p3.d(view.getRootView());
        }
        return t3;
    }

    public final WindowInsets a() {
        P p3 = this.f۷۸۳۲a;
        if (p3 instanceof K) {
            return ((K) p3).f۷۸۱۹c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        return Objects.equals(this.f۷۸۳۲a, ((T) obj).f۷۸۳۲a);
    }

    public final int hashCode() {
        P p3 = this.f۷۸۳۲a;
        if (p3 == null) {
            return 0;
        }
        return p3.hashCode();
    }

    public T(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        this.f۷۸۳۲a = i3 >= 30 ? new O(this, windowInsets) : i3 >= 29 ? new N(this, windowInsets) : i3 >= 28 ? new M(this, windowInsets) : new L(this, windowInsets);
    }
}
