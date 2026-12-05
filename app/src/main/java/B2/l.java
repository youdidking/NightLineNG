package B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۶۱۶h = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۶۱۷i = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_prev");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f۶۱۸j = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    public final l h() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f۶۱۷i;
            l lVar = (l) atomicReferenceFieldUpdater2.get(this);
            l lVar2 = lVar;
            while (true) {
                l lVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f۶۱۶h;
                    obj = atomicReferenceFieldUpdater.get(lVar2);
                    if (obj == this) {
                        if (lVar == lVar2) {
                            return lVar2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, lVar, lVar2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != lVar) {
                                break;
                            }
                        }
                        return lVar2;
                    }
                    if (m()) {
                        return null;
                    }
                    if (obj == null) {
                        return lVar2;
                    }
                    if (obj instanceof r) {
                        ((r) obj).a(lVar2);
                        break;
                    }
                    if (!(obj instanceof s)) {
                        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        lVar3 = lVar2;
                        lVar2 = (l) obj;
                    } else {
                        if (lVar3 != null) {
                            break;
                        }
                        lVar2 = (l) atomicReferenceFieldUpdater2.get(lVar2);
                    }
                }
                l lVar4 = ((s) obj).f۶۳۳a;
                while (!atomicReferenceFieldUpdater.compareAndSet(lVar3, lVar2, lVar4)) {
                    if (atomicReferenceFieldUpdater.get(lVar3) != lVar2) {
                        break;
                    }
                }
                lVar2 = lVar3;
            }
        }
    }

    public final void j(l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f۶۱۷i;
            l lVar2 = (l) atomicReferenceFieldUpdater.get(lVar);
            if (k() != lVar) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(lVar, lVar2, this)) {
                    if (m()) {
                        lVar.h();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(lVar) == lVar2);
        }
    }

    public final Object k() {
        while (true) {
            Object obj = f۶۱۶h.get(this);
            if (!(obj instanceof r)) {
                return obj;
            }
            ((r) obj).a(this);
        }
    }

    public final l l() {
        l lVar;
        Object objK = k();
        s sVar = objK instanceof s ? (s) objK : null;
        if (sVar != null && (lVar = sVar.f۶۳۳a) != null) {
            return lVar;
        }
        p۰۴۵m2.j.d(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (l) objK;
    }

    public boolean m() {
        return k() instanceof s;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        sb.append(new k(1, i3, AbstractC۰۸۸۳z.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;"));
        sb.append('@');
        sb.append(AbstractC۰۸۸۳z.j(this));
        return sb.toString();
    }
}
