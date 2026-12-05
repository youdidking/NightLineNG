package p۰۰۹d0;

import N0.j;
import N0.k;
import X.d;
import Z.c;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۷c0.b;
import p۰۱۳e0.a;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final h f۸۰۰۷A = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f۸۰۰۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۴۶۱s f۸۰۰۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f۸۰۱۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Resources f۸۰۱۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f۸۰۱۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۸۰۱۳g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۰۱۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f۸۰۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۸۰۱۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۸۰۱۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۸۰۱۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f۸۰۱۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۸۰۲۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f۸۰۲۱o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۸۰۲۲p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f۸۰۲۳q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f۸۰۲۴r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f۸۰۲۵s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f۸۰۲۶t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f۸۰۲۷u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f۸۰۲۸v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f۸۰۲۹w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f۸۰۳۰x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f۸۰۳۱y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f۸۰۳۲z;

    public i(a aVar) {
        C۰۴۶۱s r3 = new C۰۴۶۱s();
        b bVar = new b();
        this.f۸۰۰۸b = aVar;
        this.f۸۰۰۹c = r3;
        n nVar = new n(aVar, r3, bVar);
        this.f۸۰۱۰d = nVar;
        this.f۸۰۱۱e = aVar.getResources();
        this.f۸۰۱۲f = new Rect();
        aVar.addView(nVar);
        nVar.setClipBounds(null);
        this.f۸۰۱۵i = 0L;
        View.generateViewId();
        this.f۸۰۱۹m = 3;
        this.f۸۰۲۰n = 0;
        this.f۸۰۲۱o = 1.0f;
        this.f۸۰۲۳q = 1.0f;
        this.f۸۰۲۴r = 1.0f;
        long j3 = u.f۶۹۷۷b;
        this.f۸۰۲۸v = j3;
        this.f۸۰۲۹w = j3;
    }

    @Override // p۰۰۹d0.d
    public final long A() {
        return this.f۸۰۲۹w;
    }

    @Override // p۰۰۹d0.d
    public final void B(long j3) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f۸۰۲۸v = j3;
            o.f۸۰۴۸a.b(this.f۸۰۱۰d, K.C(j3));
        }
    }

    @Override // p۰۰۹d0.d
    public final float C() {
        return this.f۸۰۲۷u;
    }

    @Override // p۰۰۹d0.d
    public final void D(r rVar) {
        Rect rect;
        boolean z3 = this.f۸۰۱۶j;
        n nVar = this.f۸۰۱۰d;
        if (z3) {
            if (!s() || this.f۸۰۱۷k) {
                rect = null;
            } else {
                rect = this.f۸۰۱۲f;
                rect.left = 0;
                rect.top = 0;
                rect.right = nVar.getWidth();
                rect.bottom = nVar.getHeight();
            }
            nVar.setClipBounds(rect);
        }
        if (AbstractC۰۴۴۷d.a(rVar).isHardwareAccelerated()) {
            this.f۸۰۰۸b.a(rVar, nVar, nVar.getDrawingTime());
        }
    }

    @Override // p۰۰۹d0.d
    public final float E() {
        return this.f۸۰۲۴r;
    }

    @Override // p۰۰۹d0.d
    public final float F() {
        return this.f۸۰۱۰d.getCameraDistance() / this.f۸۰۱۱e.getDisplayMetrics().densityDpi;
    }

    @Override // p۰۰۹d0.d
    public final float G() {
        return this.f۸۰۳۲z;
    }

    @Override // p۰۰۹d0.d
    public final int H() {
        return this.f۸۰۱۹m;
    }

    @Override // p۰۰۹d0.d
    public final void I(long j3) {
        float fE;
        boolean zE = d.E(j3);
        n nVar = this.f۸۰۱۰d;
        if (!zE) {
            this.f۸۰۲۲p = false;
            nVar.setPivotX(c.d(j3));
            fE = c.e(j3);
        } else if (Build.VERSION.SDK_INT >= 28) {
            o.f۸۰۴۸a.a(nVar);
            return;
        } else {
            this.f۸۰۲۲p = true;
            nVar.setPivotX(((int) (this.f۸۰۱۵i >> 32)) / 2.0f);
            fE = ((int) (this.f۸۰۱۵i & 4294967295L)) / 2.0f;
        }
        nVar.setPivotY(fE);
    }

    @Override // p۰۰۹d0.d
    public final long J() {
        return this.f۸۰۲۸v;
    }

    @Override // p۰۰۹d0.d
    public final float K() {
        return this.f۸۰۲۵s;
    }

    @Override // p۰۰۹d0.d
    public final void L(boolean z3) {
        boolean z4 = false;
        this.f۸۰۱۸l = z3 && !this.f۸۰۱۷k;
        this.f۸۰۱۶j = true;
        if (z3 && this.f۸۰۱۷k) {
            z4 = true;
        }
        this.f۸۰۱۰d.setClipToOutline(z4);
    }

    @Override // p۰۰۹d0.d
    public final int M() {
        return this.f۸۰۲۰n;
    }

    @Override // p۰۰۹d0.d
    public final float N() {
        return this.f۸۰۳۰x;
    }

    @Override // p۰۰۹d0.d
    public final float a() {
        return this.f۸۰۲۱o;
    }

    @Override // p۰۰۹d0.d
    public final void b(float f3) {
        this.f۸۰۳۱y = f3;
        this.f۸۰۱۰d.setRotationY(f3);
    }

    @Override // p۰۰۹d0.d
    public final void c(float f3) {
        this.f۸۰۲۵s = f3;
        this.f۸۰۱۰d.setTranslationX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void d(float f3) {
        this.f۸۰۲۱o = f3;
        this.f۸۰۱۰d.setAlpha(f3);
    }

    @Override // p۰۰۹d0.d
    public final void e(float f3) {
        this.f۸۰۲۴r = f3;
        this.f۸۰۱۰d.setScaleY(f3);
    }

    public final void f(int i3) {
        boolean z3 = true;
        boolean zW = Y0.d.w(i3, 1);
        n nVar = this.f۸۰۱۰d;
        if (zW) {
            nVar.setLayerType(2, null);
        } else {
            boolean zW2 = Y0.d.w(i3, 2);
            nVar.setLayerType(0, null);
            if (zW2) {
                z3 = false;
            }
        }
        nVar.setCanUseCompositingLayer$ui_graphics_release(z3);
    }

    @Override // p۰۰۹d0.d
    public final void g() {
        if (Build.VERSION.SDK_INT >= 31) {
            p.f۸۰۴۹a.a(this.f۸۰۱۰d, null);
        }
    }

    @Override // p۰۰۹d0.d
    public final void i(float f3) {
        this.f۸۰۳۲z = f3;
        this.f۸۰۱۰d.setRotation(f3);
    }

    @Override // p۰۰۹d0.d
    public final void j(float f3) {
        this.f۸۰۲۶t = f3;
        this.f۸۰۱۰d.setTranslationY(f3);
    }

    @Override // p۰۰۹d0.d
    public final void k(float f3) {
        this.f۸۰۱۰d.setCameraDistance(f3 * this.f۸۰۱۱e.getDisplayMetrics().densityDpi);
    }

    @Override // p۰۰۹d0.d
    public final void m(Outline outline) {
        n nVar = this.f۸۰۱۰d;
        nVar.f۸۰۴۲l = outline;
        nVar.invalidateOutline();
        if (s() && outline != null) {
            nVar.setClipToOutline(true);
            if (this.f۸۰۱۸l) {
                this.f۸۰۱۸l = false;
                this.f۸۰۱۶j = true;
            }
        }
        this.f۸۰۱۷k = outline != null;
    }

    @Override // p۰۰۹d0.d
    public final void n(float f3) {
        this.f۸۰۲۳q = f3;
        this.f۸۰۱۰d.setScaleX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void o(float f3) {
        this.f۸۰۳۰x = f3;
        this.f۸۰۱۰d.setRotationX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void p() {
        this.f۸۰۰۸b.removeViewInLayout(this.f۸۰۱۰d);
    }

    @Override // p۰۰۹d0.d
    public final void q(int i3) {
        this.f۸۰۲۰n = i3;
        if (Y0.d.w(i3, 1) || (!K.o(this.f۸۰۱۹m, 3))) {
            f(1);
        } else {
            f(this.f۸۰۲۰n);
        }
    }

    @Override // p۰۰۹d0.d
    public final void r(long j3) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f۸۰۲۹w = j3;
            o.f۸۰۴۸a.c(this.f۸۰۱۰d, K.C(j3));
        }
    }

    @Override // p۰۰۹d0.d
    public final boolean s() {
        return this.f۸۰۱۸l || this.f۸۰۱۰d.getClipToOutline();
    }

    @Override // p۰۰۹d0.d
    public final float t() {
        return this.f۸۰۲۳q;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p۰۰۹d0.d
    public final void u(N0.b bVar, k kVar, b bVar2, p۰۴۱l2.c cVar) {
        n nVar = this.f۸۰۱۰d;
        ViewParent parent = nVar.getParent();
        a aVar = this.f۸۰۰۸b;
        if (parent == null) {
            aVar.addView(nVar);
        }
        nVar.f۸۰۴۴n = bVar;
        nVar.f۸۰۴۵o = kVar;
        nVar.f۸۰۴۶p = cVar;
        nVar.f۸۰۴۷q = bVar2;
        if (nVar.isAttachedToWindow()) {
            nVar.setVisibility(4);
            nVar.setVisibility(0);
            try {
                C۰۴۶۱s r6 = this.f۸۰۰۹c;
                h hVar = f۸۰۰۷A;
                C۰۴۴۶c r8 = r6.f۶۹۷۵a;
                Canvas canvas = r8.f۶۹۴۸a;
                r8.f۶۹۴۸a = hVar;
                aVar.a(r8, nVar, nVar.getDrawingTime());
                r6.f۶۹۷۵a.f۶۹۴۸a = canvas;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // p۰۰۹d0.d
    public final Matrix v() {
        return this.f۸۰۱۰d.getMatrix();
    }

    @Override // p۰۰۹d0.d
    public final void w(float f3) {
        this.f۸۰۲۷u = f3;
        this.f۸۰۱۰d.setElevation(f3);
    }

    @Override // p۰۰۹d0.d
    public final float x() {
        return this.f۸۰۲۶t;
    }

    @Override // p۰۰۹d0.d
    public final void y(int i3, int i4, long j3) {
        boolean zA = j.a(this.f۸۰۱۵i, j3);
        n nVar = this.f۸۰۱۰d;
        if (zA) {
            int i5 = this.f۸۰۱۳g;
            if (i5 != i3) {
                nVar.offsetLeftAndRight(i3 - i5);
            }
            int i6 = this.f۸۰۱۴h;
            if (i6 != i4) {
                nVar.offsetTopAndBottom(i4 - i6);
            }
        } else {
            if (s()) {
                this.f۸۰۱۶j = true;
            }
            int i7 = (int) (j3 >> 32);
            int i8 = (int) (4294967295L & j3);
            nVar.layout(i3, i4, i3 + i7, i4 + i8);
            this.f۸۰۱۵i = j3;
            if (this.f۸۰۲۲p) {
                nVar.setPivotX(i7 / 2.0f);
                nVar.setPivotY(i8 / 2.0f);
            }
        }
        this.f۸۰۱۳g = i3;
        this.f۸۰۱۴h = i4;
    }

    @Override // p۰۰۹d0.d
    public final float z() {
        return this.f۸۰۳۱y;
    }
}
