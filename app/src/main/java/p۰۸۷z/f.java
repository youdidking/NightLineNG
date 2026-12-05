package p۰۸۷z;

import B0.I;
import B2.q;
import H0.A;
import H0.m;
import H0.t;
import H0.v;
import Z.d;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۳o2.a;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.C۰۸۳۱l0;
import p۰۶۵t0.P0;
import p۰۶۷t2.i;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.n0;
import p۰۹۰z2.G;
import p۰۹۰z2.H;
import p۰۹۰z2.z;

/* JADX INFO: loaded from: classes.dex */
public final class f implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f۱۲۲۸۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n0 f۱۲۲۸۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f۱۲۲۹۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public G f۱۲۲۹۱d;

    @Override // H0.v
    public final void a() {
        P0 p0;
        u uVar = this.f۱۲۲۸۸a;
        if (uVar == null || (p0 = (P0) AbstractC۰۷۷۲g.i(uVar, AbstractC۰۸۲۷j0.f۱۱۲۶۷n)) == null) {
            return;
        }
        ((C۰۸۳۱l0) p0).b();
    }

    @Override // H0.v
    public final void b(A a3, m mVar, q qVar, c cVar) {
        j(new Q0.f(a3, this, mVar, qVar, cVar, 4));
    }

    @Override // H0.v
    public final void c(d dVar) {
        Rect rect;
        y yVar = this.f۱۲۲۹۰c;
        if (yVar != null) {
            yVar.f۱۲۳۴۴l = new Rect(a.r0(dVar.f۶۷۹۶a), a.r0(dVar.f۶۷۹۷b), a.r0(dVar.f۶۷۹۸c), a.r0(dVar.f۶۷۹۹d));
            if (!yVar.f۱۲۳۴۲j.isEmpty() || (rect = yVar.f۱۲۳۴۴l) == null) {
                return;
            }
            yVar.f۱۲۳۳۳a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // H0.v
    public final void d(A a3, A a4) {
        y yVar = this.f۱۲۲۹۰c;
        if (yVar != null) {
            boolean z3 = (I.a(yVar.f۱۲۳۴۰h.f۲۹۲۰b, a4.f۲۹۲۰b) && j.a(yVar.f۱۲۳۴۰h.f۲۹۲۱c, a4.f۲۹۲۱c)) ? false : true;
            yVar.f۱۲۳۴۰h = a4;
            int size = yVar.f۱۲۳۴۲j.size();
            for (int i3 = 0; i3 < size; i3++) {
                A a5 = (A) ((WeakReference) yVar.f۱۲۳۴۲j.get(i3)).get();
                if (a5 != null) {
                    a5.f۱۲۲۶۴g = a4;
                }
            }
            v vVar = yVar.f۱۲۳۴۵m;
            synchronized (vVar.f۱۲۳۱۶c) {
                vVar.f۱۲۳۲۳j = null;
                vVar.f۱۲۳۲۵l = null;
                vVar.f۱۲۳۲۴k = null;
                vVar.f۱۲۳۲۶m = null;
                vVar.f۱۲۳۲۷n = null;
            }
            if (j.a(a3, a4)) {
                if (z3) {
                    s sVar = yVar.f۱۲۳۳۴b;
                    int iE = I.e(a4.f۲۹۲۰b);
                    int iD = I.d(a4.f۲۹۲۰b);
                    I i4 = yVar.f۱۲۳۴۰h.f۲۹۲۱c;
                    int iE2 = i4 != null ? I.e(i4.f۴۳۸a) : -1;
                    I i5 = yVar.f۱۲۳۴۰h.f۲۹۲۱c;
                    sVar.A().updateSelection((View) sVar.f۱۲۳۰۵i, iE, iD, iE2, i5 != null ? I.d(i5.f۴۳۸a) : -1);
                    return;
                }
                return;
            }
            if (a3 != null && (!j.a(a3.f۲۹۱۹a.f۴۶۳a, a4.f۲۹۱۹a.f۴۶۳a) || (I.a(a3.f۲۹۲۰b, a4.f۲۹۲۰b) && !j.a(a3.f۲۹۲۱c, a4.f۲۹۲۱c)))) {
                s sVar2 = yVar.f۱۲۳۳۴b;
                sVar2.A().restartInput((View) sVar2.f۱۲۳۰۵i);
                return;
            }
            int size2 = yVar.f۱۲۳۴۲j.size();
            for (int i6 = 0; i6 < size2; i6++) {
                A a6 = (A) ((WeakReference) yVar.f۱۲۳۴۲j.get(i6)).get();
                if (a6 != null) {
                    A a7 = yVar.f۱۲۳۴۰h;
                    s sVar3 = yVar.f۱۲۳۳۴b;
                    if (a6.f۱۲۲۶۸k) {
                        a6.f۱۲۲۶۴g = a7;
                        if (a6.f۱۲۲۶۶i) {
                            sVar3.A().updateExtractedText((View) sVar3.f۱۲۳۰۵i, a6.f۱۲۲۶۵h, i.a(a7));
                        }
                        I i7 = a7.f۲۹۲۱c;
                        int iE3 = i7 != null ? I.e(i7.f۴۳۸a) : -1;
                        I i8 = a7.f۲۹۲۱c;
                        int iD2 = i8 != null ? I.d(i8.f۴۳۸a) : -1;
                        long j3 = a7.f۲۹۲۰b;
                        sVar3.A().updateSelection((View) sVar3.f۱۲۳۰۵i, I.e(j3), I.d(j3), iE3, iD2);
                    }
                }
            }
        }
    }

    @Override // H0.v
    public final void e() {
        P0 p0;
        u uVar = this.f۱۲۲۸۸a;
        if (uVar == null || (p0 = (P0) AbstractC۰۷۷۲g.i(uVar, AbstractC۰۸۲۷j0.f۱۱۲۶۷n)) == null) {
            return;
        }
        ((C۰۸۳۱l0) p0).a();
    }

    @Override // H0.v
    public final void f(A a3, t tVar, B0.G g3, C۰۷۶۶a r5, d dVar, d dVar2) {
        y yVar = this.f۱۲۲۹۰c;
        if (yVar != null) {
            v vVar = yVar.f۱۲۳۴۵m;
            synchronized (vVar.f۱۲۳۱۶c) {
                try {
                    vVar.f۱۲۳۲۳j = a3;
                    vVar.f۱۲۳۲۵l = tVar;
                    vVar.f۱۲۳۲۴k = g3;
                    vVar.f۱۲۳۲۶m = dVar;
                    vVar.f۱۲۳۲۷n = dVar2;
                    if (vVar.f۱۲۳۱۸e || vVar.f۱۲۳۱۷d) {
                        vVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // H0.v
    public final void g() throws IllegalAccessException, InvocationTargetException {
        n0 n0Var = this.f۱۲۲۸۹b;
        if (n0Var != null) {
            n0Var.b(null);
        }
        this.f۱۲۲۸۹b = null;
        z zVarI = i();
        if (zVarI != null) {
            ((G) zVarI).b();
        }
    }

    @Override // H0.v
    public final void h() {
        j(null);
    }

    public final z i() {
        G g3 = this.f۱۲۲۹۱d;
        if (g3 != null) {
            return g3;
        }
        if (!p۰۸۳y.d.f۱۲۱۷۱a) {
            return null;
        }
        G gB = H.b(1, 0, 3, 2);
        this.f۱۲۲۹۱d = gB;
        return gB;
    }

    public final void j(Q0.f fVar) {
        u uVar = this.f۱۲۲۸۸a;
        if (uVar == null) {
            return;
        }
        this.f۱۲۲۸۹b = uVar.f۶۴۸۲t ? AbstractC۰۸۸۳z.r(uVar.w0(), null, 4, new t(uVar, new e(fVar, this, uVar, null), null), 1) : null;
    }

    public final void k(u uVar) {
        if (this.f۱۲۲۸۸a == uVar) {
            this.f۱۲۲۸۸a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + uVar + " but was " + this.f۱۲۲۸۸a).toString());
    }
}
