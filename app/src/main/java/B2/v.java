package B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p۰۷۸w2.l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class v extends AbstractC۰۰۴۴d implements l0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f۶۳۵k = AtomicIntegerFieldUpdater.newUpdater(v.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f۶۳۶j;

    public v(long j3, v vVar, int i3) {
        super(vVar);
        this.f۶۳۶j = j3;
        this.cleanedAndPointers = i3 << 16;
    }

    @Override // B2.AbstractC۰۰۴۴d
    public final boolean c() {
        return f۶۳۵k.get(this) == f() && b() != null;
    }

    public final boolean e() {
        return f۶۳۵k.addAndGet(this, -65536) == f() && b() != null;
    }

    public abstract int f();

    public abstract void g(int i3, c2.i iVar);

    public final void h() {
        if (f۶۳۵k.incrementAndGet(this) == f()) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f۶۳۵k;
            i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 65536 + i3));
        return true;
    }
}
