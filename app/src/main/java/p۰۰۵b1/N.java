package p۰۰۵b1;

import W0.c;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class N extends M {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f۷۸۲۵n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f۷۸۲۶o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f۷۸۲۷p;

    public N(T t3, WindowInsets windowInsets) {
        super(t3, windowInsets);
        this.f۷۸۲۵n = null;
        this.f۷۸۲۶o = null;
        this.f۷۸۲۷p = null;
    }

    @Override // p۰۰۵b1.P
    public c h() {
        if (this.f۷۸۲۶o == null) {
            this.f۷۸۲۶o = c.c(this.f۷۸۱۹c.getMandatorySystemGestureInsets());
        }
        return this.f۷۸۲۶o;
    }

    @Override // p۰۰۵b1.P
    public c j() {
        if (this.f۷۸۲۵n == null) {
            this.f۷۸۲۵n = c.c(this.f۷۸۱۹c.getSystemGestureInsets());
        }
        return this.f۷۸۲۵n;
    }

    @Override // p۰۰۵b1.P
    public c l() {
        if (this.f۷۸۲۷p == null) {
            this.f۷۸۲۷p = c.c(this.f۷۸۱۹c.getTappableElementInsets());
        }
        return this.f۷۸۲۷p;
    }

    @Override // p۰۰۵b1.L, p۰۰۵b1.P
    public void r(c cVar) {
    }
}
