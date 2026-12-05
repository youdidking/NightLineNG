package J1;

import G0.C۰۱۶۲b;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۲۰۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۲۰۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۲۰۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۴۲۰۵k;

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, int i3) {
        this.f۴۲۰۲h = i3;
        this.f۴۲۰۳i = obj;
        this.f۴۲۰۴j = obj2;
        this.f۴۲۰۵k = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f۴۲۰۲h) {
            case 0:
                Process process = (Process) this.f۴۲۰۳i;
                CountDownLatch countDownLatch = (CountDownLatch) this.f۴۲۰۴j;
                p۰۴۱l2.c cVar = (p۰۴۱l2.c) this.f۴۲۰۵k;
                try {
                    InputStream inputStream = process.getInputStream();
                    p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
                    Y0.d.z(new BufferedReader(new InputStreamReader(inputStream, p۰۷۱u2.a.f۱۱۶۰۰a), 8192), new s(0, (E1.r) cVar));
                    break;
                } catch (Exception unused) {
                } finally {
                    countDownLatch.countDown();
                }
                return;
            default:
                C۰۱۶۲b r3 = (C۰۱۶۲b) this.f۴۲۰۳i;
                X.d dVar = (X.d) this.f۴۲۰۴j;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f۴۲۰۵k;
                r3.getClass();
                try {
                    p۰۴۰l1.r rVarQ = Y0.d.q(r3.f۲۴۰۵h);
                    if (rVarQ == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    p۰۴۰l1.q qVar = (p۰۴۰l1.q) rVarQ.f۸۹۱۰a;
                    synchronized (qVar.f۸۹۰۴k) {
                        qVar.f۸۹۰۶m = threadPoolExecutor;
                        break;
                    }
                    rVarQ.f۸۹۱۰a.a(new p۰۴۰l1.k(dVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    dVar.G(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }
}
