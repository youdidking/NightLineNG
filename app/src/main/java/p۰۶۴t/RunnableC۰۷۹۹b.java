package p۰۶۴t;

import H.C0;
import J.d;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;

/* JADX INFO: renamed from: t.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC۰۷۹۹b implements C0, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static long f۱۰۹۳۵n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f۱۰۹۳۶h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۱۰۹۳۸j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۱۰۹۴۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f۱۰۹۴۱m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f۱۰۹۳۷i = new d(new H[16]);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Choreographer f۱۰۹۳۹k = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public RunnableC۰۷۹۹b(View view) {
        float refreshRate;
        this.f۱۰۹۳۶h = view;
        if (f۱۰۹۳۵n == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f۱۰۹۳۵n = (long) (1000000000 / refreshRate);
        }
    }

    @Override // H.C0
    public final void b() {
        this.f۱۰۹۴۰l = false;
        this.f۱۰۹۳۶h.removeCallbacks(this);
        this.f۱۰۹۳۹k.removeFrameCallback(this);
    }

    @Override // H.C0
    public final void c() {
        this.f۱۰۹۴۰l = true;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j3) {
        if (this.f۱۰۹۴۰l) {
            this.f۱۰۹۴۱m = j3;
            this.f۱۰۹۳۶h.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f۱۰۹۳۷i;
        if (dVar.l() || !this.f۱۰۹۳۸j || !this.f۱۰۹۴۰l || this.f۱۰۹۳۶h.getWindowVisibility() != 0) {
            this.f۱۰۹۳۸j = false;
            return;
        }
        C۰۷۹۸a r3 = new C۰۷۹۸a(this.f۱۰۹۴۱m + f۱۰۹۳۵n);
        boolean z3 = false;
        while (dVar.m() && !z3) {
            if (r3.a() <= 0 || ((H) dVar.f۴۰۱۳h[0]).b(r3)) {
                z3 = true;
            } else {
                dVar.o(0);
            }
        }
        if (z3) {
            this.f۱۰۹۳۹k.postFrameCallback(this);
        } else {
            this.f۱۰۹۳۸j = false;
        }
    }

    @Override // H.C0
    public final void d() {
    }
}
