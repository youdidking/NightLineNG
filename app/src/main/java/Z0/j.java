package Z0;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Callable f۶۸۳۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f۶۸۳۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Handler f۶۸۳۴j;

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        try {
            objCall = this.f۶۸۳۲h.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.f۶۸۳۴j.post(new B2.i(this.f۶۸۳۳i, 2, objCall));
    }
}
