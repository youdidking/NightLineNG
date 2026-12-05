package p۰۷۸w2;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class G implements H {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Future f۱۱۶۷۸h;

    public G(ScheduledFuture scheduledFuture) {
        this.f۱۱۶۷۸h = scheduledFuture;
    }

    @Override // p۰۷۸w2.H
    public final void b() {
        this.f۱۱۶۷۸h.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f۱۱۶۷۸h + ']';
    }
}
