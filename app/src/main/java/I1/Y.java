package I1;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y implements Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۶۳۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Process f۳۶۳۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f۳۶۳۹j;

    public /* synthetic */ Y(Process process, CountDownLatch countDownLatch, int i3) {
        this.f۳۶۳۷h = i3;
        this.f۳۶۳۸i = process;
        this.f۳۶۳۹j = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f۳۶۳۷h) {
            case 0:
                Process process = this.f۳۶۳۸i;
                CountDownLatch countDownLatch = this.f۳۶۳۹j;
                try {
                    InputStream inputStream = process.getInputStream();
                    p۰۴۵m2.j.e(inputStream, "getInputStream(...)");
                    Y0.d.z(new BufferedReader(new InputStreamReader(inputStream, p۰۷۱u2.a.f۱۱۶۰۰a), 8192), new C۰۳۱۷w(2));
                    break;
                } catch (Exception unused) {
                } finally {
                    countDownLatch.countDown();
                }
                return;
            default:
                Process process2 = this.f۳۶۳۸i;
                CountDownLatch countDownLatch2 = this.f۳۶۳۹j;
                try {
                    InputStream inputStream2 = process2.getInputStream();
                    p۰۴۵m2.j.e(inputStream2, "getInputStream(...)");
                    Y0.d.z(new BufferedReader(new InputStreamReader(inputStream2, p۰۷۱u2.a.f۱۱۶۰۰a), 8192), new C۰۳۱۷w(16));
                    break;
                } catch (Exception unused2) {
                } finally {
                    countDownLatch2.countDown();
                }
                return;
        }
    }
}
