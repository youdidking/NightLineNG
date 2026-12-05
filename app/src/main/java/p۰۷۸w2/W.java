package p۰۷۸w2;

import Y1.n;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class W extends Z {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۱۱۶۹۸m = AtomicIntegerFieldUpdater.newUpdater(W.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f۱۱۶۹۹l;

    public W(c cVar) {
        this.f۱۱۶۹۹l = cVar;
    }

    @Override // p۰۴۱l2.c
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        o((Throwable) obj);
        return n.f۶۷۷۲a;
    }

    @Override // p۰۷۸w2.b0
    public final void o(Throwable th) {
        if (f۱۱۶۹۸m.compareAndSet(this, 0, 1)) {
            this.f۱۱۶۹۹l.i(th);
        }
    }
}
