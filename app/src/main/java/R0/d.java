package R0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p۰۵۳o2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f۶۳۷۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f۶۳۷۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f۶۳۷۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f۶۳۷۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f۶۳۸۰e;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f۶۳۷۶a = atomicReferenceFieldUpdater;
        this.f۶۳۷۷b = atomicReferenceFieldUpdater2;
        this.f۶۳۷۸c = atomicReferenceFieldUpdater3;
        this.f۶۳۷۹d = atomicReferenceFieldUpdater4;
        this.f۶۳۸۰e = atomicReferenceFieldUpdater5;
    }

    @Override // p۰۵۳o2.a
    public final boolean F(g gVar, c cVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c cVar2 = c.f۶۳۷۴b;
        do {
            atomicReferenceFieldUpdater = this.f۶۳۷۹d;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, cVar, cVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == cVar);
        return false;
    }

    @Override // p۰۵۳o2.a
    public final boolean G(g gVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f۶۳۸۰e;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == obj);
        return false;
    }

    @Override // p۰۵۳o2.a
    public final boolean H(g gVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f۶۳۷۸c;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == fVar);
        return false;
    }

    @Override // p۰۵۳o2.a
    public final void k0(f fVar, f fVar2) {
        this.f۶۳۷۷b.lazySet(fVar, fVar2);
    }

    @Override // p۰۵۳o2.a
    public final void l0(f fVar, Thread thread) {
        this.f۶۳۷۶a.lazySet(fVar, thread);
    }
}
