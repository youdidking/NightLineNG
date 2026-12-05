package p۰۷۸w2;

import B1.c;
import B2.AbstractC۰۰۴۱a;
import X.k;
import Y1.n;
import c2.d;
import c2.i;
import java.lang.reflect.InvocationTargetException;
import p۰۴۱l2.e;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۴۵m2.x;
import p۰۵۳o2.a;

/* JADX INFO: renamed from: w2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۸۵۹a extends g0 implements d, InterfaceC۰۸۸۲y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f۱۱۷۰۲j;

    public AbstractC۰۸۵۹a(i iVar, boolean z3) {
        super(z3);
        R((X) iVar.O(C۰۸۷۹v.f۱۱۷۶۲i));
        this.f۱۱۷۰۲j = iVar.k(this);
    }

    @Override // p۰۷۸w2.g0
    public final void P(c cVar) throws IllegalAccessException, InvocationTargetException {
        AbstractC۰۸۸۳z.m(this.f۱۱۷۰۲j, cVar);
    }

    @Override // p۰۷۸w2.g0
    public final void Z(Object obj) {
        if (!(obj instanceof C۰۸۷۴p)) {
            g0(obj);
            return;
        }
        C۰۸۷۴p r3 = (C۰۸۷۴p) obj;
        Throwable th = r3.f۱۱۷۴۳a;
        r3.getClass();
        f0(th, C۰۸۷۴p.f۱۱۷۴۲b.get(r3) != 0);
    }

    @Override // c2.d
    public final i getContext() {
        return this.f۱۱۷۰۲j;
    }

    public final void h0(int i3, AbstractC۰۸۵۹a r4, e eVar) {
        int iC = AbstractC۰۶۲۱j.c(i3);
        if (iC == 0) {
            a.u0(eVar, r4, this);
            return;
        }
        if (iC != 1) {
            if (iC == 2) {
                j.f(eVar, "<this>");
                k.C(k.w(this, r4, eVar)).resumeWith(n.f۶۷۷۲a);
                return;
            }
            if (iC != 3) {
                throw new c();
            }
            try {
                i iVar = this.f۱۱۷۰۲j;
                Object objL = AbstractC۰۰۴۱a.l(iVar, null);
                try {
                    x.d(2, eVar);
                    Object objInvoke = eVar.invoke(r4, this);
                    AbstractC۰۰۴۱a.g(iVar, objL);
                    if (objInvoke != p۰۱۱d2.a.f۸۰۵۰h) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    AbstractC۰۰۴۱a.g(iVar, objL);
                    throw th;
                }
            } catch (Throwable th2) {
                resumeWith(Y0.d.s(th2));
            }
        }
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۸۲y
    public final i l() {
        return this.f۱۱۷۰۲j;
    }

    @Override // c2.d
    public final void resumeWith(Object obj) {
        Throwable thA = Y1.j.a(obj);
        if (thA != null) {
            obj = new C۰۸۷۴p(thA, false);
        }
        Object objV = V(obj);
        if (objV == AbstractC۰۸۸۳z.f۱۱۷۷۱e) {
            return;
        }
        t(objV);
    }

    @Override // p۰۷۸w2.g0
    public final String x() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void g0(Object obj) {
    }

    public void f0(Throwable th, boolean z3) {
    }
}
