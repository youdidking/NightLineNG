package B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: B2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۴۴d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۵۹۶h = AtomicReferenceFieldUpdater.newUpdater(AbstractC۰۰۴۴d.class, Object.class, "_next");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۵۹۷i = AtomicReferenceFieldUpdater.newUpdater(AbstractC۰۰۴۴d.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public AbstractC۰۰۴۴d(AbstractC۰۰۴۴d r3) {
        this._prev = r3;
    }

    public final void a() {
        f۵۹۷i.lazySet(this, null);
    }

    public final AbstractC۰۰۴۴d b() {
        Object obj = f۵۹۶h.get(this);
        if (obj == AbstractC۰۰۴۱a.f۵۸۹b) {
            return null;
        }
        return (AbstractC۰۰۴۴d) obj;
    }

    public abstract boolean c();

    public final void d() {
        AbstractC۰۰۴۴d r3;
        if (b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۵۹۷i;
            AbstractC۰۰۴۴d r4 = (AbstractC۰۰۴۴d) atomicReferenceFieldUpdater.get(this);
            while (r4 != null && r4.c()) {
                r4 = (AbstractC۰۰۴۴d) atomicReferenceFieldUpdater.get(r4);
            }
            AbstractC۰۰۴۴d r5 = b();
            p۰۴۵m2.j.c(r5);
            while (r5.c() && (r3 = r5.b()) != null) {
                r5 = r3;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(r5);
                AbstractC۰۰۴۴d r6 = ((AbstractC۰۰۴۴d) obj) == null ? null : r4;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(r5, obj, r6)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(r5) != obj) {
                    }
                }
            }
            if (r4 != null) {
                f۵۹۶h.set(r4, r5);
            }
            if (!r5.c() || r5.b() == null) {
                if (r4 == null || !r4.c()) {
                    return;
                }
            }
        }
    }
}
