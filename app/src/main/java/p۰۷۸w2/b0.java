package p۰۷۸w2;

import B2.l;
import B2.s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends l implements H, U, c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g0 f۱۱۷۰۵k;

    @Override // p۰۷۸w2.U
    public final boolean a() {
        return true;
    }

    @Override // p۰۷۸w2.H
    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        g0 g0VarN = n();
        while (true) {
            Object objM = g0VarN.M();
            if (objM instanceof b0) {
                if (objM != this) {
                    return;
                }
                J j3 = AbstractC۰۸۸۳z.f۱۱۷۷۶j;
                do {
                    atomicReferenceFieldUpdater2 = g0.f۱۱۷۲۹h;
                    if (atomicReferenceFieldUpdater2.compareAndSet(g0VarN, objM, j3)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(g0VarN) == objM);
            } else {
                if (!(objM instanceof U) || ((U) objM).d() == null) {
                    return;
                }
                while (true) {
                    Object objK = k();
                    if (objK instanceof s) {
                        l lVar = ((s) objK).f۶۳۳a;
                        return;
                    }
                    if (objK == this) {
                        return;
                    }
                    j.d(objK, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    l lVar2 = (l) objK;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = l.f۶۱۸j;
                    s sVar = (s) atomicReferenceFieldUpdater3.get(lVar2);
                    if (sVar == null) {
                        sVar = new s(lVar2);
                        atomicReferenceFieldUpdater3.lazySet(lVar2, sVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = l.f۶۱۶h;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objK, sVar)) {
                            lVar2.h();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objK);
                }
            }
        }
    }

    @Override // p۰۷۸w2.U
    public final i0 d() {
        return null;
    }

    public X getParent() {
        return n();
    }

    public final g0 n() {
        g0 g0Var = this.f۱۱۷۰۵k;
        if (g0Var != null) {
            return g0Var;
        }
        j.j("job");
        throw null;
    }

    public abstract void o(Throwable th);

    @Override // B2.l
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC۰۸۸۳z.j(this) + "[job@" + AbstractC۰۸۸۳z.j(n()) + ']';
    }
}
