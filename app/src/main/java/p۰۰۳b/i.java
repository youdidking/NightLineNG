package p۰۰۳b;

import D.t;
import E1.m;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f۷۶۵۶h = SystemClock.uptimeMillis() + ((long) 10000);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f۷۶۵۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۷۶۵۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f۷۶۵۹k;

    public i(m mVar) {
        this.f۷۶۵۹k = mVar;
    }

    public final void a(View view) {
        if (this.f۷۶۵۸j) {
            return;
        }
        this.f۷۶۵۸j = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        j.f(runnable, "runnable");
        this.f۷۶۵۷i = runnable;
        View decorView = this.f۷۶۵۹k.getWindow().getDecorView();
        j.e(decorView, "window.decorView");
        if (!this.f۷۶۵۸j) {
            decorView.postOnAnimation(new t(5, this));
        } else if (j.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.f۷۶۵۷i;
        if (runnable != null) {
            runnable.run();
            this.f۷۶۵۷i = null;
            u uVar = (u) this.f۷۶۵۹k.f۷۶۷۶n.getValue();
            synchronized (uVar.f۷۶۹۴a) {
                z3 = uVar.f۷۶۹۵b;
            }
            if (!z3) {
                return;
            }
        } else if (SystemClock.uptimeMillis() <= this.f۷۶۵۶h) {
            return;
        }
        this.f۷۶۵۸j = false;
        this.f۷۶۵۹k.getWindow().getDecorView().post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f۷۶۵۹k.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
