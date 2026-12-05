package E;

import C0.AbstractC۰۰۴۸d;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import android.content.Context;
import android.os.Build;
import p۰۴۲m.C۰۶۱۵d;
import p۰۶۵t0.AbstractC۰۸۰۸a;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: E.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۹۸m0 extends AbstractC۰۸۰۸a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f۱۵۶۴p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p۰۴۱l2.a f۱۵۶۵q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C۰۶۱۵d f۱۵۶۶r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC۰۸۸۲y f۱۵۶۷s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۵۶۸t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f۱۵۶۹u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۱۵۷۰v;

    public C۰۰۹۸m0(Context context, boolean z3, p۰۴۱l2.a aVar, C۰۶۱۵d r4, B2.e eVar) {
        super(context);
        this.f۱۵۶۴p = z3;
        this.f۱۵۶۵q = aVar;
        this.f۱۵۶۶r = r4;
        this.f۱۵۶۷s = eVar;
        this.f۱۵۶۸t = C۰۱۸۱d.O(AbstractC۰۱۲۹x.f۱۷۸۶a, H.X.f۲۷۲۶m);
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final void a(int i3, C۰۲۰۷q r4) {
        int i4;
        r4.b0(576708319);
        if ((i3 & 6) == 0) {
            i4 = (r4.i(this) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r4.F()) {
            r4.U();
        } else {
            ((p۰۴۱l2.e) this.f۱۵۶۸t.getValue()).invoke(r4, 0);
        }
        C۰۲۱۵u0 r5 = r4.v();
        if (r5 != null) {
            r5.f۲۸۶۳d = new C۰۰۹۵l0(i3, 0, this);
        }
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f۱۵۷۰v;
    }

    @Override // p۰۶۵t0.AbstractC۰۸۰۸a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i3;
        super.onAttachedToWindow();
        if (!this.f۱۵۶۴p || (i3 = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.f۱۵۶۹u == null) {
            p۰۴۱l2.a aVar = this.f۱۵۶۵q;
            this.f۱۵۶۹u = i3 >= 34 ? AbstractC۰۰۴۸d.l(AbstractC۰۰۹۲k0.a(aVar, this.f۱۵۶۶r, this.f۱۵۶۷s)) : AbstractC۰۰۷۷f0.a(aVar);
        }
        AbstractC۰۰۷۷f0.b(this, this.f۱۵۶۹u);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC۰۰۷۷f0.c(this, this.f۱۵۶۹u);
        }
        this.f۱۵۶۹u = null;
    }
}
