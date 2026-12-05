package p۰۶۵t0;

import android.view.Choreographer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ X f۱۱۱۷۸h;

    public W(X x3) {
        this.f۱۱۱۷۸h = x3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j3) {
        this.f۱۱۱۷۸h.f۱۱۱۸۲k.removeCallbacks(this);
        X.U(this.f۱۱۱۷۸h);
        X x3 = this.f۱۱۱۷۸h;
        synchronized (x3.f۱۱۱۸۳l) {
            if (x3.f۱۱۱۸۸q) {
                x3.f۱۱۱۸۸q = false;
                List list = x3.f۱۱۱۸۵n;
                x3.f۱۱۱۸۵n = x3.f۱۱۱۸۶o;
                x3.f۱۱۱۸۶o = list;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((Choreographer.FrameCallback) list.get(i3)).doFrame(j3);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        X.U(this.f۱۱۱۷۸h);
        X x3 = this.f۱۱۱۷۸h;
        synchronized (x3.f۱۱۱۸۳l) {
            if (x3.f۱۱۱۸۵n.isEmpty()) {
                x3.f۱۱۱۸۱j.removeFrameCallback(this);
                x3.f۱۱۱۸۸q = false;
            }
        }
    }
}
