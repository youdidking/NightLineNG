package androidx.lifecycle;

import B.X;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC۰۵۰۶t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final B f۷۴۴۶p = new B();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۴۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۷۴۴۸i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f۷۴۵۱l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۷۴۴۹j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۷۴۵۰k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C۰۵۰۸v f۷۴۵۲m = new C۰۵۰۸v(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final D.t f۷۴۵۳n = new D.t(4, this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final X f۷۴۵۴o = new X(this);

    public final void a() {
        int i3 = this.f۷۴۴۸i + 1;
        this.f۷۴۴۸i = i3;
        if (i3 == 1) {
            if (this.f۷۴۴۹j) {
                this.f۷۴۵۲m.d(EnumC۰۵۰۱n.ON_RESUME);
                this.f۷۴۴۹j = false;
            } else {
                Handler handler = this.f۷۴۵۱l;
                p۰۴۵m2.j.c(handler);
                handler.removeCallbacks(this.f۷۴۵۳n);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC۰۵۰۶t
    public final C۰۵۰۸v e() {
        return this.f۷۴۵۲m;
    }
}
