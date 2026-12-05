package androidx.room;

import I1.N;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class E implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f۷۵۴۰j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f۷۵۳۸h = p۰۲۴h.b.f۸۴۶۹c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayDeque f۷۵۳۹i = new ArrayDeque();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۷۵۴۱k = new Object();

    public final void a() {
        synchronized (this.f۷۵۴۱k) {
            Object objPoll = this.f۷۵۳۹i.poll();
            Runnable runnable = (Runnable) objPoll;
            this.f۷۵۴۰j = runnable;
            if (objPoll != null) {
                this.f۷۵۳۸h.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        p۰۴۵m2.j.f(runnable, "command");
        synchronized (this.f۷۵۴۱k) {
            this.f۷۵۳۹i.offer(new N(runnable, 4, this));
            if (this.f۷۵۴۰j == null) {
                a();
            }
        }
    }
}
