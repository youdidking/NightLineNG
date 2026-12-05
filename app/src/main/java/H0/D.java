package H0;

import G0.C۰۱۷۲l;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import p۰۶۲s0.C۰۷۶۶a;

/* JADX INFO: loaded from: classes.dex */
public final class D implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f۲۹۲۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۷۲l f۲۹۳۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f۲۹۳۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۲۹۳۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p۰۴۱l2.c f۲۹۳۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p۰۴۱l2.c f۲۹۳۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A f۲۹۳۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f۲۹۳۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f۲۹۳۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Y1.d f۲۹۳۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f۲۹۳۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C۰۲۳۰e f۲۹۴۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J.d f۲۹۴۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public D.t f۲۹۴۲n;

    public D(View view, p۰۴۳m0.v vVar) {
        C۰۱۷۲l r3 = new C۰۱۷۲l(view);
        final Choreographer choreographer = Choreographer.getInstance();
        Executor executor = new Executor() { // from class: H0.E
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                choreographer.postFrameCallback(new F(runnable, 0));
            }
        };
        this.f۲۹۲۹a = view;
        this.f۲۹۳۰b = r3;
        this.f۲۹۳۱c = executor;
        this.f۲۹۳۳e = C۰۲۲۹d.f۲۹۵۵l;
        this.f۲۹۳۴f = C۰۲۲۹d.f۲۹۵۶m;
        this.f۲۹۳۵g = new A("", B0.I.f۴۳۶b, 4);
        this.f۲۹۳۶h = m.f۲۹۸۸g;
        this.f۲۹۳۷i = new ArrayList();
        Y1.e[] eVarArr = Y1.e.f۶۷۶۰h;
        this.f۲۹۳۸j = X.k.D(new A.h(10, this));
        this.f۲۹۴۰l = new C۰۲۳۰e(vVar, r3);
        this.f۲۹۴۱m = new J.d(new C[16]);
    }

    @Override // H0.v
    public final void a() {
        i(C.f۲۹۲۶j);
    }

    @Override // H0.v
    public final void b(A a3, m mVar, B2.q qVar, p۰۴۱l2.c cVar) {
        this.f۲۹۳۲d = true;
        this.f۲۹۳۵g = a3;
        this.f۲۹۳۶h = mVar;
        this.f۲۹۳۳e = qVar;
        this.f۲۹۳۴f = cVar;
        i(C.f۲۹۲۴h);
    }

    @Override // H0.v
    public final void c(Z.d dVar) {
        Rect rect;
        this.f۲۹۳۹k = new Rect(p۰۵۳o2.a.r0(dVar.f۶۷۹۶a), p۰۵۳o2.a.r0(dVar.f۶۷۹۷b), p۰۵۳o2.a.r0(dVar.f۶۷۹۸c), p۰۵۳o2.a.r0(dVar.f۶۷۹۹d));
        if (!this.f۲۹۳۷i.isEmpty() || (rect = this.f۲۹۳۹k) == null) {
            return;
        }
        this.f۲۹۲۹a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // H0.v
    public final void d(A a3, A a4) {
        boolean z3 = (B0.I.a(this.f۲۹۳۵g.f۲۹۲۰b, a4.f۲۹۲۰b) && p۰۴۵m2.j.a(this.f۲۹۳۵g.f۲۹۲۱c, a4.f۲۹۲۱c)) ? false : true;
        this.f۲۹۳۵g = a4;
        int size = this.f۲۹۳۷i.size();
        for (int i3 = 0; i3 < size; i3++) {
            w wVar = (w) ((WeakReference) this.f۲۹۳۷i.get(i3)).get();
            if (wVar != null) {
                wVar.f۳۰۰۴d = a4;
            }
        }
        C۰۲۳۰e r3 = this.f۲۹۴۰l;
        synchronized (r3.f۲۹۶۲c) {
            r3.f۲۹۶۹j = null;
            r3.f۲۹۷۱l = null;
            r3.f۲۹۷۰k = null;
            r3.f۲۹۷۲m = C۰۲۲۹d.f۲۹۵۳j;
            r3.f۲۹۷۳n = null;
            r3.f۲۹۷۴o = null;
        }
        if (p۰۴۵m2.j.a(a3, a4)) {
            if (z3) {
                C۰۱۷۲l r11 = this.f۲۹۳۰b;
                int iE = B0.I.e(a4.f۲۹۲۰b);
                int iD = B0.I.d(a4.f۲۹۲۰b);
                B0.I i4 = this.f۲۹۳۵g.f۲۹۲۱c;
                int iE2 = i4 != null ? B0.I.e(i4.f۴۳۸a) : -1;
                B0.I i5 = this.f۲۹۳۵g.f۲۹۲۱c;
                ((InputMethodManager) ((Y1.d) r11.f۲۴۴۲c).getValue()).updateSelection((View) r11.f۲۴۴۱b, iE, iD, iE2, i5 != null ? B0.I.d(i5.f۴۳۸a) : -1);
                return;
            }
            return;
        }
        if (a3 != null && (!p۰۴۵m2.j.a(a3.f۲۹۱۹a.f۴۶۳a, a4.f۲۹۱۹a.f۴۶۳a) || (B0.I.a(a3.f۲۹۲۰b, a4.f۲۹۲۰b) && !p۰۴۵m2.j.a(a3.f۲۹۲۱c, a4.f۲۹۲۱c)))) {
            C۰۱۷۲l r12 = this.f۲۹۳۰b;
            ((InputMethodManager) ((Y1.d) r12.f۲۴۴۲c).getValue()).restartInput((View) r12.f۲۴۴۱b);
            return;
        }
        int size2 = this.f۲۹۳۷i.size();
        for (int i6 = 0; i6 < size2; i6++) {
            w wVar2 = (w) ((WeakReference) this.f۲۹۳۷i.get(i6)).get();
            if (wVar2 != null) {
                A a5 = this.f۲۹۳۵g;
                C۰۱۷۲l r4 = this.f۲۹۳۰b;
                if (wVar2.f۳۰۰۸h) {
                    wVar2.f۳۰۰۴d = a5;
                    if (wVar2.f۳۰۰۶f) {
                        ((InputMethodManager) ((Y1.d) r4.f۲۴۴۲c).getValue()).updateExtractedText((View) r4.f۲۴۴۱b, wVar2.f۳۰۰۵e, p۰۳۶k0.c.A0(a5));
                    }
                    B0.I i7 = a5.f۲۹۲۱c;
                    int iE3 = i7 != null ? B0.I.e(i7.f۴۳۸a) : -1;
                    B0.I i8 = a5.f۲۹۲۱c;
                    int iD2 = i8 != null ? B0.I.d(i8.f۴۳۸a) : -1;
                    long j3 = a5.f۲۹۲۰b;
                    ((InputMethodManager) ((Y1.d) r4.f۲۴۴۲c).getValue()).updateSelection((View) r4.f۲۴۴۱b, B0.I.e(j3), B0.I.d(j3), iE3, iD2);
                }
            }
        }
    }

    @Override // H0.v
    public final void e() {
        i(C.f۲۹۲۷k);
    }

    @Override // H0.v
    public final void f(A a3, t tVar, B0.G g3, C۰۷۶۶a r6, Z.d dVar, Z.d dVar2) {
        C۰۲۳۰e r3 = this.f۲۹۴۰l;
        synchronized (r3.f۲۹۶۲c) {
            try {
                r3.f۲۹۶۹j = a3;
                r3.f۲۹۷۱l = tVar;
                r3.f۲۹۷۰k = g3;
                r3.f۲۹۷۲m = r6;
                r3.f۲۹۷۳n = dVar;
                r3.f۲۹۷۴o = dVar2;
                if (r3.f۲۹۶۴e || r3.f۲۹۶۳d) {
                    r3.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H0.v
    public final void g() {
        this.f۲۹۳۲d = false;
        this.f۲۹۳۳e = C۰۲۲۹d.f۲۹۵۷n;
        this.f۲۹۳۴f = C۰۲۲۹d.f۲۹۵۸o;
        this.f۲۹۳۹k = null;
        i(C.f۲۹۲۵i);
    }

    @Override // H0.v
    public final void h() {
        i(C.f۲۹۲۴h);
    }

    public final void i(C c3) {
        this.f۲۹۴۱m.b(c3);
        if (this.f۲۹۴۲n == null) {
            D.t tVar = new D.t(1, this);
            this.f۲۹۳۱c.execute(tVar);
            this.f۲۹۴۲n = tVar;
        }
    }
}
