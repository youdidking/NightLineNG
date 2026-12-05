package p۰۷۰u1;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p۰۲۴h.a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۵۸۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۱۱۵۸۹i;

    public /* synthetic */ e(Context context, int i3) {
        this.f۱۱۵۸۸h = i3;
        this.f۱۱۵۸۹i = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f۱۱۵۸۸h) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new e(this.f۱۱۵۸۹i, 1));
                break;
            default:
                d.s(this.f۱۱۵۸۹i, new a(1), d.f۱۱۵۷۸a, false);
                break;
        }
    }
}
