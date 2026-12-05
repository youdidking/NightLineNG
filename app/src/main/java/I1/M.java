package I1;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۳۵۳۶a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f۳۵۳۶a) {
            case 0:
                Thread thread = new Thread(runnable, "engine-log-file");
                thread.setDaemon(true);
                return thread;
            default:
                Thread thread2 = new Thread(runnable, "AlanBridgeIO");
                thread2.setDaemon(true);
                return thread2;
        }
    }
}
