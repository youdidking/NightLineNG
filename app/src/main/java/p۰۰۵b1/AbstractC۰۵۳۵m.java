package p۰۰۵b1;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: b1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۵۳۵m {
    public static T a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        T tB = T.b(null, rootWindowInsets);
        P p3 = tB.f۷۸۳۲a;
        p3.q(tB);
        p3.d(view.getRootView());
        return tB;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i3) {
        view.setScrollIndicators(i3);
    }

    public static void d(View view, int i3, int i4) {
        view.setScrollIndicators(i3, i4);
    }
}
