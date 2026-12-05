package p۰۰۵b1;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.youdidking.nightlineng.R;
import p۰۴۸n1.a;
import p۰۵۸r.C;
import p۰۵۸r.a0;

/* JADX INFO: loaded from: classes.dex */
public final class A extends D {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PathInterpolator f۷۷۹۰d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f۷۷۹۱e = new a(a.f۹۵۴۶c);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DecelerateInterpolator f۷۷۹۲f = new DecelerateInterpolator();

    public static void d(View view, E e3) {
        C cI = i(view);
        if (cI != null) {
            cI.b(e3);
            if (cI.f۱۰۱۳۱i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                d(viewGroup.getChildAt(i3), e3);
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z3) {
        C cI = i(view);
        if (cI != null) {
            cI.f۱۰۱۳۰h = windowInsets;
            if (!z3) {
                z3 = true;
                cI.f۱۰۱۳۳k = true;
                cI.f۱۰۱۳۴l = true;
                if (cI.f۱۰۱۳۱i != 0) {
                    z3 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                e(viewGroup.getChildAt(i3), windowInsets, z3);
            }
        }
    }

    public static void f(View view, T t3) {
        C cI = i(view);
        if (cI != null) {
            a0 a0Var = cI.f۱۰۱۳۲j;
            a0.a(a0Var, t3);
            if (a0Var.f۱۰۲۱۰s) {
                t3 = T.f۷۸۳۱b;
            }
            if (cI.f۱۰۱۳۱i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                f(viewGroup.getChildAt(i3), t3);
            }
        }
    }

    public static void g(View view) {
        C cI = i(view);
        if (cI != null) {
            cI.f۱۰۱۳۳k = false;
            if (cI.f۱۰۱۳۱i == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                g(viewGroup.getChildAt(i3));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static C i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof z) {
            return ((z) tag).f۷۸۶۳a;
        }
        return null;
    }
}
