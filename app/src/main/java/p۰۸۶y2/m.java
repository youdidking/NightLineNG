package p۰۸۶y2;

import A.k;
import B2.AbstractC۰۰۴۱a;
import Y1.n;
import c2.d;
import java.lang.reflect.InvocationTargetException;
import p۰۴۱l2.c;
import p۰۴۵m2.v;
import p۰۷۸w2.w0;

/* JADX INFO: loaded from: classes.dex */
public final class m extends b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f۱۲۲۵۵s;

    public m(int i3, int i4, c cVar) {
        super(i3, cVar);
        this.f۱۲۲۵۵s = i4;
        if (i4 != 1) {
            if (i3 < 1) {
                throw new IllegalArgumentException(k.e(i3, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + v.a(b.class).b() + " instead").toString());
        }
    }

    public final Object G(Object obj, boolean z3) throws IllegalAccessException, InvocationTargetException {
        j jVar;
        c cVar;
        B1.c cVarA;
        n nVar = n.f۶۷۷۲a;
        if (this.f۱۲۲۵۵s == 3) {
            Object objJ = super.j(obj);
            if ((!(objJ instanceof h)) || (objJ instanceof g)) {
                return objJ;
            }
            if (!z3 || (cVar = this.f۱۲۲۲۷i) == null || (cVarA = AbstractC۰۰۴۱a.a(cVar, obj, null)) == null) {
                return nVar;
            }
            throw cVarA;
        }
        p۰۴۰l1.n nVar2 = d.f۱۲۲۳۲d;
        j jVar2 = (j) b.f۱۲۲۲۱n.get(this);
        while (true) {
            long andIncrement = b.f۱۲۲۱۷j.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i3 = d.f۱۲۲۳۰b;
            long j4 = i3;
            long j5 = j3 / j4;
            int i4 = (int) (j3 % j4);
            if (jVar2.f۶۳۶j != j5) {
                j jVarA = b.a(this, j5, jVar2);
                if (jVarA != null) {
                    jVar = jVarA;
                } else if (zV) {
                    return new g(s());
                }
            } else {
                jVar = jVar2;
            }
            int iG = b.g(this, jVar, i4, obj, j3, nVar2, zV);
            if (iG == 0) {
                jVar.a();
                return nVar;
            }
            if (iG == 1) {
                return nVar;
            }
            if (iG == 2) {
                if (zV) {
                    jVar.h();
                    return new g(s());
                }
                w0 w0Var = nVar2 instanceof w0 ? (w0) nVar2 : null;
                if (w0Var != null) {
                    w0Var.b(jVar, i4 + i3);
                }
                m((jVar.f۶۳۶j * j4) + ((long) i4));
                return nVar;
            }
            if (iG == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iG == 4) {
                if (j3 < b.f۱۲۲۱۸k.get(this)) {
                    jVar.a();
                }
                return new g(s());
            }
            if (iG == 5) {
                jVar.a();
            }
            jVar2 = jVar;
        }
    }

    @Override // p۰۸۶y2.b, p۰۸۶y2.q
    public final Object c(d dVar, Object obj) throws Throwable {
        B1.c cVarA;
        if (!(G(obj, true) instanceof g)) {
            return n.f۶۷۷۲a;
        }
        c cVar = this.f۱۲۲۲۷i;
        if (cVar == null || (cVarA = AbstractC۰۰۴۱a.a(cVar, obj, null)) == null) {
            throw s();
        }
        X.d.k(cVarA, s());
        throw cVarA;
    }

    @Override // p۰۸۶y2.b, p۰۸۶y2.q
    public final Object j(Object obj) {
        return G(obj, false);
    }

    @Override // p۰۸۶y2.b
    public final boolean w() {
        return this.f۱۲۲۵۵s == 2;
    }
}
