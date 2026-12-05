package p۰۶۵t0;

import H.C۰۲۰۲n0;
import O2.b;
import Y1.k;
import Z1.l;
import android.os.Handler;
import android.view.Choreographer;
import c2.i;
import java.util.ArrayList;
import java.util.List;
import p۰۷۸w2.AbstractC۰۸۷۸u;

/* JADX INFO: loaded from: classes.dex */
public final class X extends AbstractC۰۸۷۸u {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k f۱۱۱۷۹t = X.k.E(N.f۱۱۱۲۴p);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f۱۱۱۸۰u = new b(2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Choreographer f۱۱۱۸۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f۱۱۱۸۲k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۱۱۱۸۷p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f۱۱۱۸۸q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C۰۲۰۲n0 f۱۱۱۹۰s;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f۱۱۱۸۳l = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l f۱۱۱۸۴m = new l();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public List f۱۱۱۸۵n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f۱۱۱۸۶o = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final W f۱۱۱۸۹r = new W(this);

    public X(Choreographer choreographer, Handler handler) {
        this.f۱۱۱۸۱j = choreographer;
        this.f۱۱۱۸۲k = handler;
        this.f۱۱۱۹۰s = new C۰۲۰۲n0(choreographer, this);
    }

    public static final void U(X x3) {
        Runnable runnable;
        boolean z3;
        do {
            synchronized (x3.f۱۱۱۸۳l) {
                l lVar = x3.f۱۱۱۸۴m;
                runnable = (Runnable) (lVar.isEmpty() ? null : lVar.r());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (x3.f۱۱۱۸۳l) {
                    l lVar2 = x3.f۱۱۱۸۴m;
                    runnable = (Runnable) (lVar2.isEmpty() ? null : lVar2.r());
                }
            }
            synchronized (x3.f۱۱۱۸۳l) {
                if (x3.f۱۱۱۸۴m.isEmpty()) {
                    z3 = false;
                    x3.f۱۱۱۸۷p = false;
                } else {
                    z3 = true;
                }
            }
        } while (z3);
    }

    @Override // p۰۷۸w2.AbstractC۰۸۷۸u
    public final void R(i iVar, Runnable runnable) {
        synchronized (this.f۱۱۱۸۳l) {
            this.f۱۱۱۸۴m.i(runnable);
            if (!this.f۱۱۱۸۷p) {
                this.f۱۱۱۸۷p = true;
                this.f۱۱۱۸۲k.post(this.f۱۱۱۸۹r);
                if (!this.f۱۱۱۸۸q) {
                    this.f۱۱۱۸۸q = true;
                    this.f۱۱۱۸۱j.postFrameCallback(this.f۱۱۱۸۹r);
                }
            }
        }
    }
}
