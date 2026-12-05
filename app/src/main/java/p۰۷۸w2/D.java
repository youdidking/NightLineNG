package p۰۷۸w2;

import B2.AbstractC۰۰۴۱a;
import B2.u;
import X.k;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class D extends u {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۱۱۶۷۴l = AtomicIntegerFieldUpdater.newUpdater(D.class, "_decision");
    private volatile int _decision;

    @Override // B2.u, p۰۷۸w2.g0
    public final void s(Object obj) {
        t(obj);
    }

    @Override // B2.u, p۰۷۸w2.g0
    public final void t(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f۱۱۶۷۴l;
            int i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                AbstractC۰۰۴۱a.h(k.C(this.f۶۳۴k), AbstractC۰۸۸۳z.s(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
