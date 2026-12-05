package p۰۰۹d0;

import E.C۰۱۰۱n0;
import G0.C۰۱۷۲l;
import N0.k;
import X.d;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.r;
import p۰۰۷c0.b;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public final class n extends View {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C۰۱۰۱n0 f۸۰۳۷r = new C۰۱۰۱n0(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f۸۰۳۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۴۶۱s f۸۰۳۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f۸۰۴۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۸۰۴۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Outline f۸۰۴۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۸۰۴۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public N0.b f۸۰۴۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public k f۸۰۴۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f۸۰۴۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f۸۰۴۷q;

    public n(View view, C۰۴۶۱s r3, b bVar) {
        super(view.getContext());
        this.f۸۰۳۸h = view;
        this.f۸۰۳۹i = r3;
        this.f۸۰۴۰j = bVar;
        setOutlineProvider(f۸۰۳۷r);
        this.f۸۰۴۳m = true;
        this.f۸۰۴۴n = p۰۰۷c0.c.f۷۸۸۵a;
        this.f۸۰۴۵o = k.f۴۶۰۷h;
        d.f۷۹۵۸a.getClass();
        this.f۸۰۴۶p = a.f۷۹۳۵k;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C۰۴۶۱s r3 = this.f۸۰۳۹i;
        C۰۴۴۶c r4 = r3.f۶۹۷۵a;
        Canvas canvas2 = r4.f۶۹۴۸a;
        r4.f۶۹۴۸a = canvas;
        N0.b bVar = this.f۸۰۴۴n;
        k kVar = this.f۸۰۴۵o;
        long jH = d.h(getWidth(), getHeight());
        b bVar2 = this.f۸۰۴۷q;
        c cVar = this.f۸۰۴۶p;
        b bVar3 = this.f۸۰۴۰j;
        N0.b bVarJ = bVar3.a0().j();
        k kVarM = bVar3.a0().m();
        r rVarH = bVar3.a0().h();
        long jN = bVar3.a0().n();
        b bVar4 = (b) bVar3.a0().f۲۴۴۲c;
        C۰۱۷۲l r5 = bVar3.a0();
        r5.x(bVar);
        r5.z(kVar);
        r5.w(r4);
        r5.A(jH);
        r5.f۲۴۴۲c = bVar2;
        r4.f();
        try {
            cVar.i(bVar3);
            r4.b();
            C۰۱۷۲l r6 = bVar3.a0();
            r6.x(bVarJ);
            r6.z(kVarM);
            r6.w(rVarH);
            r6.A(jN);
            r6.f۲۴۴۲c = bVar4;
            r3.f۶۹۷۵a.f۶۹۴۸a = canvas2;
            this.f۸۰۴۱k = false;
        } catch (Throwable th) {
            r4.b();
            C۰۱۷۲l r7 = bVar3.a0();
            r7.x(bVarJ);
            r7.z(kVarM);
            r7.w(rVarH);
            r7.A(jN);
            r7.f۲۴۴۲c = bVar4;
            throw th;
        }
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f۸۰۴۳m;
    }

    public final C۰۴۶۱s getCanvasHolder() {
        return this.f۸۰۳۹i;
    }

    public final View getOwnerView() {
        return this.f۸۰۳۸h;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f۸۰۴۳m;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f۸۰۴۱k) {
            return;
        }
        this.f۸۰۴۱k = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z3) {
        if (this.f۸۰۴۳m != z3) {
            this.f۸۰۴۳m = z3;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z3) {
        this.f۸۰۴۱k = z3;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
    }
}
