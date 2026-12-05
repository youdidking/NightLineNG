package p۰۰۵b1;

import W0.c;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class L extends K {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f۷۸۲۴m;

    public L(T t3, WindowInsets windowInsets) {
        super(t3, windowInsets);
        this.f۷۸۲۴m = null;
    }

    @Override // p۰۰۵b1.P
    public T b() {
        return T.b(null, this.f۷۸۱۹c.consumeStableInsets());
    }

    @Override // p۰۰۵b1.P
    public T c() {
        return T.b(null, this.f۷۸۱۹c.consumeSystemWindowInsets());
    }

    @Override // p۰۰۵b1.P
    public final c i() {
        if (this.f۷۸۲۴m == null) {
            WindowInsets windowInsets = this.f۷۸۱۹c;
            this.f۷۸۲۴m = c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f۷۸۲۴m;
    }

    @Override // p۰۰۵b1.P
    public boolean m() {
        return this.f۷۸۱۹c.isConsumed();
    }

    @Override // p۰۰۵b1.P
    public void r(c cVar) {
        this.f۷۸۲۴m = cVar;
    }
}
