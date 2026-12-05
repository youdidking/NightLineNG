package p۰۰۳b;

import X.d;
import android.os.Build;
import android.view.View;
import android.view.Window;
import p۰۰۵b1.C۰۵۳۱i;
import p۰۰۵b1.U;
import p۰۰۵b1.V;
import p۰۰۵b1.W;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public class s extends q {
    @Override // p۰۰۳b.p, Y0.d
    public void P(H h3, H h4, Window window, View view, boolean z3, boolean z4) {
        d v3;
        j.f(h3, "statusBarStyle");
        j.f(h4, "navigationBarStyle");
        j.f(window, "window");
        j.f(view, "view");
        Y0.d.L(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        if (Build.VERSION.SDK_INT >= 30) {
            new C۰۵۳۱i(view).f۷۸۴۵i = view;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            v3 = new W(window);
        } else {
            v3 = i3 >= 26 ? new V(window) : new U(window);
        }
        v3.L(!z3);
        v3.K(!z4);
    }
}
