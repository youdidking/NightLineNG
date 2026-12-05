package p۰۸۶y2;

import B1.c;
import B2.AbstractC۰۰۴۱a;
import B2.v;
import c2.i;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.w0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f۱۲۲۵۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicReferenceArray f۱۲۲۵۴m;

    public j(long j3, j jVar, b bVar, int i3) {
        super(j3, jVar, i3);
        this.f۱۲۲۵۳l = bVar;
        this.f۱۲۲۵۴m = new AtomicReferenceArray(d.f۱۲۲۳۰b * 2);
    }

    @Override // B2.v
    public final int f() {
        return d.f۱۲۲۳۰b;
    }

    @Override // B2.v
    public final void g(int i3, i iVar) throws IllegalAccessException, InvocationTargetException {
        b bVar;
        c cVarA;
        c cVarA2;
        int i4 = d.f۱۲۲۳۰b;
        boolean z3 = i3 >= i4;
        if (z3) {
            i3 -= i4;
        }
        Object obj = this.f۱۲۲۵۴m.get(i3 * 2);
        while (true) {
            Object objK = k(i3);
            boolean z4 = objK instanceof w0;
            bVar = this.f۱۲۲۵۳l;
            if (z4 || (objK instanceof r)) {
                if (j(objK, i3, z3 ? d.f۱۲۲۳۸j : d.f۱۲۲۳۹k)) {
                    m(i3, null);
                    l(i3, !z3);
                    if (z3) {
                        p۰۴۵m2.j.c(bVar);
                        p۰۴۱l2.c cVar = bVar.f۱۲۲۲۷i;
                        if (cVar == null || (cVarA = AbstractC۰۰۴۱a.a(cVar, obj, null)) == null) {
                            return;
                        }
                        AbstractC۰۸۸۳z.m(iVar, cVarA);
                        return;
                    }
                    return;
                }
            } else {
                if (objK == d.f۱۲۲۳۸j || objK == d.f۱۲۲۳۹k) {
                    break;
                }
                if (objK != d.f۱۲۲۳۵g && objK != d.f۱۲۲۳۴f) {
                    if (objK == d.f۱۲۲۳۷i || objK == d.f۱۲۲۳۲d || objK == d.f۱۲۲۴۰l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objK).toString());
                }
            }
        }
        m(i3, null);
        if (z3) {
            p۰۴۵m2.j.c(bVar);
            p۰۴۱l2.c cVar2 = bVar.f۱۲۲۲۷i;
            if (cVar2 == null || (cVarA2 = AbstractC۰۰۴۱a.a(cVar2, obj, null)) == null) {
                return;
            }
            AbstractC۰۸۸۳z.m(iVar, cVarA2);
        }
    }

    public final boolean j(Object obj, int i3, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f۱۲۲۵۴m;
        int i4 = (i3 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i4, obj, obj2)) {
            if (atomicReferenceArray.get(i4) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i3) {
        return this.f۱۲۲۵۴m.get((i3 * 2) + 1);
    }

    public final void l(int i3, boolean z3) {
        if (z3) {
            b bVar = this.f۱۲۲۵۳l;
            p۰۴۵m2.j.c(bVar);
            bVar.F((this.f۶۳۶j * ((long) d.f۱۲۲۳۰b)) + ((long) i3));
        }
        h();
    }

    public final void m(int i3, Object obj) {
        this.f۱۲۲۵۴m.lazySet(i3 * 2, obj);
    }

    public final void n(int i3, Object obj) {
        this.f۱۲۲۵۴m.set((i3 * 2) + 1, obj);
    }
}
