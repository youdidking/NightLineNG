package H0;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۲۹۴۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Runnable f۲۹۴۵i;

    public /* synthetic */ F(Runnable runnable, int i3) {
        this.f۲۹۴۴h = i3;
        this.f۲۹۴۵i = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j3) {
        switch (this.f۲۹۴۴h) {
            case 0:
                this.f۲۹۴۵i.run();
                break;
            default:
                this.f۲۹۴۵i.run();
                break;
        }
    }
}
