package p۰۰۵b1;

import W0.c;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class O extends N {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final T f۷۸۲۸q = T.b(null, WindowInsets.CONSUMED);

    public O(T t3, WindowInsets windowInsets) {
        super(t3, windowInsets);
    }

    @Override // p۰۰۵b1.K, p۰۰۵b1.P
    public c f(int i3) {
        return c.c(this.f۷۸۱۹c.getInsets(S.a(i3)));
    }

    @Override // p۰۰۵b1.K, p۰۰۵b1.P
    public c g(int i3) {
        return c.c(this.f۷۸۱۹c.getInsetsIgnoringVisibility(S.a(i3)));
    }

    @Override // p۰۰۵b1.K, p۰۰۵b1.P
    public boolean o(int i3) {
        return this.f۷۸۱۹c.isVisible(S.a(i3));
    }

    @Override // p۰۰۵b1.K, p۰۰۵b1.P
    public final void d(View view) {
    }
}
