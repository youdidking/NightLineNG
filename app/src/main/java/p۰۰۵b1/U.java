package p۰۰۵b1;

import X.d;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class U extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window f۷۸۳۳a;

    public U(Window window) {
        this.f۷۸۳۳a = window;
    }

    @Override // X.d
    public final void L(boolean z3) {
        Window window = this.f۷۸۳۳a;
        if (!z3) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
