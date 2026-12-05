package p۰۲۴h;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Executor {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۸۴۶۷h;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f۸۴۶۷h) {
            case 0:
                b.Q().f۸۴۷۰a.f۸۴۷۳b.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
