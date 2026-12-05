package c2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d, p۰۱۵e2.d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۷۹۱۹i = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f۷۹۲۰h;
    private volatile Object result;

    public k(d dVar, Object obj) {
        this.f۷۹۲۰h = dVar;
        this.result = obj;
    }

    public final Object b() throws Throwable {
        Object obj = this.result;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۱i;
        if (obj == aVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۷۹۱۹i;
            p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    obj = this.result;
                }
            }
            return p۰۱۱d2.a.f۸۰۵۰h;
        }
        if (obj == p۰۱۱d2.a.f۸۰۵۲j) {
            return p۰۱۱d2.a.f۸۰۵۰h;
        }
        if (obj instanceof Y1.i) {
            throw ((Y1.i) obj).f۶۷۶۳h;
        }
        return obj;
    }

    @Override // p۰۱۵e2.d
    public final p۰۱۵e2.d getCallerFrame() {
        d dVar = this.f۷۹۲۰h;
        if (dVar instanceof p۰۱۵e2.d) {
            return (p۰۱۵e2.d) dVar;
        }
        return null;
    }

    @Override // c2.d
    public final i getContext() {
        return this.f۷۹۲۰h.getContext();
    }

    @Override // c2.d
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۱i;
            if (obj2 == aVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۷۹۱۹i;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
                return;
            }
            p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
            if (obj2 != aVar2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f۷۹۱۹i;
            p۰۱۱d2.a aVar3 = p۰۱۱d2.a.f۸۰۵۲j;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, aVar2, aVar3)) {
                    this.f۷۹۲۰h.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == aVar2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f۷۹۲۰h;
    }
}
