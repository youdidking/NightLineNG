package p۰۴۰l1;

import A.k;
import B0.p;
import D.t;
import M.m;
import V2.d;
import Z0.b;
import Z0.g;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class q implements h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f۸۹۰۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f۸۹۰۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f۸۹۰۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۸۹۰۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f۸۹۰۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Executor f۸۹۰۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ThreadPoolExecutor f۸۹۰۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public X.d f۸۹۰۸o;

    public q(Context context, p pVar) {
        d dVar = r.f۸۹۰۹d;
        this.f۸۹۰۴k = new Object();
        X.d.n(context, "Context cannot be null");
        this.f۸۹۰۱h = context.getApplicationContext();
        this.f۸۹۰۲i = pVar;
        this.f۸۹۰۳j = dVar;
    }

    @Override // p۰۴۰l1.h
    public final void a(X.d dVar) {
        synchronized (this.f۸۹۰۴k) {
            this.f۸۹۰۸o = dVar;
        }
        c();
    }

    public final void b() {
        synchronized (this.f۸۹۰۴k) {
            try {
                this.f۸۹۰۸o = null;
                Handler handler = this.f۸۹۰۵l;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f۸۹۰۵l = null;
                ThreadPoolExecutor threadPoolExecutor = this.f۸۹۰۷n;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f۸۹۰۶m = null;
                this.f۸۹۰۷n = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.f۸۹۰۴k) {
            try {
                if (this.f۸۹۰۸o == null) {
                    return;
                }
                if (this.f۸۹۰۶m == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f۸۹۰۷n = threadPoolExecutor;
                    this.f۸۹۰۶m = threadPoolExecutor;
                }
                this.f۸۹۰۶m.execute(new t(9, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final g d() {
        try {
            d dVar = this.f۸۹۰۳j;
            Context context = this.f۸۹۰۱h;
            p pVar = this.f۸۹۰۲i;
            dVar.getClass();
            m mVarA = b.a(context, pVar);
            int i3 = mVarA.f۴۴۶۴b;
            if (i3 != 0) {
                throw new RuntimeException(k.e(i3, "fetchFonts failed (", ")"));
            }
            g[] gVarArr = (g[]) mVarA.f۴۴۶۵c;
            if (gVarArr == null || gVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return gVarArr[0];
        } catch (PackageManager.NameNotFoundException e3) {
            throw new RuntimeException("provider not found", e3);
        }
    }
}
