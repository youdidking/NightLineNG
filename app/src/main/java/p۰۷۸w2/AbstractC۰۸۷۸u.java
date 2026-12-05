package p۰۷۸w2;

import c2.a;
import c2.e;
import c2.f;
import c2.g;
import c2.h;
import c2.i;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: w2.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۷۸u extends a implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C۰۸۷۷t f۱۱۷۵۹i = new C۰۸۷۷t(e.f۷۹۱۶h, C۰۸۷۶s.f۱۱۷۵۲i);

    public AbstractC۰۸۷۸u() {
        super(e.f۷۹۱۶h);
    }

    @Override // c2.a, c2.i
    public final i A(h hVar) {
        j.f(hVar, "key");
        boolean z3 = hVar instanceof C۰۸۷۷t;
        c2.j jVar = c2.j.f۷۹۱۸h;
        if (z3) {
            C۰۸۷۷t r4 = (C۰۸۷۷t) hVar;
            h hVar2 = this.f۷۹۱۰h;
            j.f(hVar2, "key");
            if ((hVar2 == r4 || r4.f۱۱۷۵۷i == hVar2) && ((g) r4.f۱۱۷۵۶h.i(this)) != null) {
                return jVar;
            }
        } else if (e.f۷۹۱۶h == hVar) {
            return jVar;
        }
        return this;
    }

    @Override // c2.a, c2.i
    public final g O(h hVar) {
        j.f(hVar, "key");
        if (!(hVar instanceof C۰۸۷۷t)) {
            if (e.f۷۹۱۶h == hVar) {
                return this;
            }
            return null;
        }
        C۰۸۷۷t r4 = (C۰۸۷۷t) hVar;
        h hVar2 = this.f۷۹۱۰h;
        j.f(hVar2, "key");
        if (hVar2 != r4 && r4.f۱۱۷۵۷i != hVar2) {
            return null;
        }
        g gVar = (g) r4.f۱۱۷۵۶h.i(this);
        if (gVar instanceof g) {
            return gVar;
        }
        return null;
    }

    public abstract void R(i iVar, Runnable runnable);

    public void S(i iVar, Runnable runnable) {
        R(iVar, runnable);
    }

    public boolean T() {
        return !(this instanceof t0);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC۰۸۸۳z.j(this);
    }
}
