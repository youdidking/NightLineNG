package p۰۷۸w2;

import B2.AbstractC۰۰۴۱a;
import B2.AbstractC۰۰۴۲b;
import B2.l;
import B2.x;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends AbstractC۰۰۴۲b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f۱۱۷۲۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f۱۱۷۲۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f۱۱۷۲۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۷۲۳e;

    public f0(l lVar, g0 g0Var, U u3) {
        this.f۱۱۷۲۲d = g0Var;
        this.f۱۱۷۲۳e = u3;
        this.f۱۱۷۲۰b = lVar;
    }

    @Override // B2.AbstractC۰۰۴۲b
    public final void b(Object obj, Object obj2) {
        l lVar = (l) obj;
        boolean z3 = obj2 == null;
        l lVar2 = this.f۱۱۷۲۰b;
        l lVar3 = z3 ? lVar2 : this.f۱۱۷۲۱c;
        if (lVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f۶۱۶h;
            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, this, lVar3)) {
                if (atomicReferenceFieldUpdater.get(lVar) != this) {
                    return;
                }
            }
            if (z3) {
                l lVar4 = this.f۱۱۷۲۱c;
                j.c(lVar4);
                lVar2.j(lVar4);
            }
        }
    }

    @Override // B2.AbstractC۰۰۴۲b
    public final x c(Object obj) {
        if (this.f۱۱۷۲۲d.M() == this.f۱۱۷۲۳e) {
            return null;
        }
        return AbstractC۰۰۴۱a.f۵۹۲e;
    }
}
