package p۰۰۵b1;

import W0.c;
import android.view.WindowInsets;
import p۰۰۳b.r;

/* JADX INFO: loaded from: classes.dex */
public class H extends J {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f۷۸۱۱c;

    public H() {
        this.f۷۸۱۱c = r.b();
    }

    @Override // p۰۰۵b1.J
    public T b() {
        a();
        T tB = T.b(null, this.f۷۸۱۱c.build());
        tB.f۷۸۳۲a.p(this.f۷۸۱۳b);
        return tB;
    }

    @Override // p۰۰۵b1.J
    public void d(c cVar) {
        this.f۷۸۱۱c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // p۰۰۵b1.J
    public void e(c cVar) {
        this.f۷۸۱۱c.setStableInsets(cVar.d());
    }

    @Override // p۰۰۵b1.J
    public void f(c cVar) {
        this.f۷۸۱۱c.setSystemGestureInsets(cVar.d());
    }

    @Override // p۰۰۵b1.J
    public void g(c cVar) {
        this.f۷۸۱۱c.setSystemWindowInsets(cVar.d());
    }

    @Override // p۰۰۵b1.J
    public void h(c cVar) {
        this.f۷۸۱۱c.setTappableElementInsets(cVar.d());
    }

    public H(T t3) {
        super(t3);
        WindowInsets windowInsetsA = t3.a();
        this.f۷۸۱۱c = windowInsetsA != null ? r.c(windowInsetsA) : r.b();
    }
}
