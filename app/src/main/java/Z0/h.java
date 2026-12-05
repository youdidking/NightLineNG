package Z0;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Thread {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۶۸۲۹h;

    public h(Runnable runnable, String str, int i3) {
        super(runnable, str);
        this.f۶۸۲۹h = i3;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f۶۸۲۹h);
        super.run();
    }
}
