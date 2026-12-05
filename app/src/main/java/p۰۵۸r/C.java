package p۰۵۸r;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p۰۰۵b1.E;
import p۰۰۵b1.InterfaceC۰۵۲۸f;
import p۰۰۵b1.P;
import p۰۰۵b1.T;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Runnable, InterfaceC۰۵۲۸f, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WindowInsets f۱۰۱۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۱۰۱۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a0 f۱۰۱۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۱۰۱۳۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۱۰۱۳۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public T f۱۰۱۳۵m;

    public C(a0 a0Var) {
        this.f۱۰۱۳۱i = !a0Var.f۱۰۲۱۰s ? 1 : 0;
        this.f۱۰۱۳۲j = a0Var;
    }

    public final T a(View view, T t3) {
        this.f۱۰۱۳۵m = t3;
        a0 a0Var = this.f۱۰۱۳۲j;
        a0Var.getClass();
        P p3 = t3.f۷۸۳۲a;
        a0Var.f۱۰۲۰۸q.f(AbstractC۰۷۴۵e.e(p3.f(8)));
        if (this.f۱۰۱۳۳k) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f۱۰۱۳۴l) {
            a0Var.f۱۰۲۰۹r.f(AbstractC۰۷۴۵e.e(p3.f(8)));
            a0.a(a0Var, t3);
        }
        return a0Var.f۱۰۲۱۰s ? T.f۷۸۳۱b : t3;
    }

    public final void b(E e3) {
        this.f۱۰۱۳۳k = false;
        this.f۱۰۱۳۴l = false;
        T t3 = this.f۱۰۱۳۵m;
        if (e3.f۷۸۰۰a.a() != 0 && t3 != null) {
            a0 a0Var = this.f۱۰۱۳۲j;
            a0Var.getClass();
            P p3 = t3.f۷۸۳۲a;
            a0Var.f۱۰۲۰۹r.f(AbstractC۰۷۴۵e.e(p3.f(8)));
            a0Var.f۱۰۲۰۸q.f(AbstractC۰۷۴۵e.e(p3.f(8)));
            a0.a(a0Var, t3);
        }
        this.f۱۰۱۳۵m = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f۱۰۱۳۳k) {
            this.f۱۰۱۳۳k = false;
            this.f۱۰۱۳۴l = false;
            T t3 = this.f۱۰۱۳۵m;
            if (t3 != null) {
                a0 a0Var = this.f۱۰۱۳۲j;
                a0Var.getClass();
                a0Var.f۱۰۲۰۹r.f(AbstractC۰۷۴۵e.e(t3.f۷۸۳۲a.f(8)));
                a0.a(a0Var, t3);
                this.f۱۰۱۳۵m = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
