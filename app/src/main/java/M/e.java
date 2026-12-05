package M;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import p۰۴۵m2.x;

/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final P.d f۴۴۵۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f۴۴۵۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۴۴۵۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۴۴۵۳n;

    public e(P.d dVar, o[] oVarArr) {
        super(dVar.f۶۱۲۰i, oVarArr);
        this.f۴۴۵۰k = dVar;
        this.f۴۴۵۳n = dVar.f۶۱۲۲k;
    }

    public final void c(int i3, n nVar, Object obj, int i4) {
        int i5 = i4 * 5;
        o[] oVarArr = this.f۴۴۴۷h;
        if (i5 <= 30) {
            int iJ0 = 1 << p۰۳۶k0.c.j0(i3, i5);
            if (nVar.h(iJ0)) {
                oVarArr[i4].a(nVar.f۴۴۷۰d, Integer.bitCount(nVar.f۴۴۶۷a) * 2, nVar.f(iJ0));
                this.f۴۴۴۸i = i4;
                return;
            } else {
                int iT = nVar.t(iJ0);
                n nVarS = nVar.s(iT);
                oVarArr[i4].a(nVar.f۴۴۷۰d, Integer.bitCount(nVar.f۴۴۶۷a) * 2, iT);
                c(i3, nVarS, obj, i4 + 1);
                return;
            }
        }
        o oVar = oVarArr[i4];
        Object[] objArr = nVar.f۴۴۷۰d;
        oVar.a(objArr, objArr.length, 0);
        while (true) {
            o oVar2 = oVarArr[i4];
            if (p۰۴۵m2.j.a(oVar2.f۴۴۷۱h[oVar2.f۴۴۷۳j], obj)) {
                this.f۴۴۴۸i = i4;
                return;
            } else {
                oVarArr[i4].f۴۴۷۳j += 2;
            }
        }
    }

    @Override // M.d, java.util.Iterator
    public final Object next() {
        if (this.f۴۴۵۰k.f۶۱۲۲k != this.f۴۴۵۳n) {
            throw new ConcurrentModificationException();
        }
        if (!this.f۴۴۴۹j) {
            throw new NoSuchElementException();
        }
        o oVar = this.f۴۴۴۷h[this.f۴۴۴۸i];
        this.f۴۴۵۱l = oVar.f۴۴۷۱h[oVar.f۴۴۷۳j];
        this.f۴۴۵۲m = true;
        return super.next();
    }

    @Override // M.d, java.util.Iterator
    public final void remove() {
        if (!this.f۴۴۵۲m) {
            throw new IllegalStateException();
        }
        boolean z3 = this.f۴۴۴۹j;
        P.d dVar = this.f۴۴۵۰k;
        if (!z3) {
            x.c(dVar).remove(this.f۴۴۵۱l);
        } else {
            if (!z3) {
                throw new NoSuchElementException();
            }
            o oVar = this.f۴۴۴۷h[this.f۴۴۴۸i];
            Object obj = oVar.f۴۴۷۱h[oVar.f۴۴۷۳j];
            x.c(dVar).remove(this.f۴۴۵۱l);
            c(obj != null ? obj.hashCode() : 0, dVar.f۶۱۲۰i, obj, 0);
        }
        this.f۴۴۵۱l = null;
        this.f۴۴۵۲m = false;
        this.f۴۴۵۳n = dVar.f۶۱۲۲k;
    }
}
