package p۰۰۵b1;

import X.d;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class W extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f۷۸۳۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window f۷۸۳۵b;

    public W(Window window) {
        this.f۷۸۳۴a = window.getInsetsController();
        this.f۷۸۳۵b = window;
    }

    @Override // X.d
    public final void K(boolean z3) {
        Window window = this.f۷۸۳۵b;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f۷۸۳۴a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f۷۸۳۴a.setSystemBarsAppearance(0, 16);
    }

    @Override // X.d
    public final void L(boolean z3) {
        Window window = this.f۷۸۳۵b;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f۷۸۳۴a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f۷۸۳۴a.setSystemBarsAppearance(0, 8);
    }
}
