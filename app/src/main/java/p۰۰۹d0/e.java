package p۰۰۹d0;

import G0.C۰۱۷۲l;
import N0.k;
import X.d;
import Z.c;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import p۰۰۰a.a;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۷c0.b;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final AtomicBoolean f۷۹۵۹z = new AtomicBoolean(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۴۶۱s f۷۹۶۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f۷۹۶۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RenderNode f۷۹۶۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f۷۹۶۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Matrix f۷۹۶۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۷۹۶۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۹۶۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۷۹۶۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f۷۹۶۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f۷۹۶۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f۷۹۷۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f۷۹۷۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f۷۹۷۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f۷۹۷۳o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f۷۹۷۴p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f۷۹۷۵q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f۷۹۷۶r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f۷۹۷۷s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f۷۹۷۸t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f۷۹۷۹u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f۷۹۸۰v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۷۹۸۱w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۷۹۸۲x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f۷۹۸۳y;

    public e(View view, C۰۴۶۱s r3, b bVar) {
        this.f۷۹۶۰b = r3;
        this.f۷۹۶۱c = bVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", view);
        this.f۷۹۶۲d = renderNodeCreate;
        this.f۷۹۶۳e = 0L;
        if (f۷۹۵۹z.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                l lVar = l.f۸۰۳۵a;
                lVar.c(renderNodeCreate, lVar.a(renderNodeCreate));
                lVar.d(renderNodeCreate, lVar.b(renderNodeCreate));
            }
            k.f۸۰۳۴a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        h(0);
        this.f۷۹۶۶h = 0;
        this.f۷۹۶۷i = 3;
        this.f۷۹۶۸j = 1.0f;
        this.f۷۹۷۰l = 1.0f;
        this.f۷۹۷۱m = 1.0f;
        int i3 = u.f۶۹۸۳h;
        this.f۷۹۷۵q = K.t();
        this.f۷۹۷۶r = K.t();
        this.f۷۹۸۰v = 8.0f;
    }

    @Override // p۰۰۹d0.d
    public final long A() {
        return this.f۷۹۷۶r;
    }

    @Override // p۰۰۹d0.d
    public final void B(long j3) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f۷۹۷۵q = j3;
            l.f۸۰۳۵a.c(this.f۷۹۶۲d, K.C(j3));
        }
    }

    @Override // p۰۰۹d0.d
    public final float C() {
        return this.f۷۹۷۴p;
    }

    @Override // p۰۰۹d0.d
    public final void D(r rVar) {
        DisplayListCanvas displayListCanvasA = AbstractC۰۴۴۷d.a(rVar);
        j.d(displayListCanvasA, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasA.drawRenderNode(this.f۷۹۶۲d);
    }

    @Override // p۰۰۹d0.d
    public final float E() {
        return this.f۷۹۷۱m;
    }

    @Override // p۰۰۹d0.d
    public final float F() {
        return this.f۷۹۸۰v;
    }

    @Override // p۰۰۹d0.d
    public final float G() {
        return this.f۷۹۷۹u;
    }

    @Override // p۰۰۹d0.d
    public final int H() {
        return this.f۷۹۶۷i;
    }

    @Override // p۰۰۹d0.d
    public final void I(long j3) {
        if (d.E(j3)) {
            this.f۷۹۶۹k = true;
            this.f۷۹۶۲d.setPivotX(N0.j.c(this.f۷۹۶۳e) / 2.0f);
            this.f۷۹۶۲d.setPivotY(N0.j.b(this.f۷۹۶۳e) / 2.0f);
        } else {
            this.f۷۹۶۹k = false;
            this.f۷۹۶۲d.setPivotX(c.d(j3));
            this.f۷۹۶۲d.setPivotY(c.e(j3));
        }
    }

    @Override // p۰۰۹d0.d
    public final long J() {
        return this.f۷۹۷۵q;
    }

    @Override // p۰۰۹d0.d
    public final float K() {
        return this.f۷۹۷۲n;
    }

    @Override // p۰۰۹d0.d
    public final void L(boolean z3) {
        this.f۷۹۸۱w = z3;
        f();
    }

    @Override // p۰۰۹d0.d
    public final int M() {
        return this.f۷۹۶۶h;
    }

    @Override // p۰۰۹d0.d
    public final float N() {
        return this.f۷۹۷۷s;
    }

    @Override // p۰۰۹d0.d
    public final float a() {
        return this.f۷۹۶۸j;
    }

    @Override // p۰۰۹d0.d
    public final void b(float f3) {
        this.f۷۹۷۸t = f3;
        this.f۷۹۶۲d.setRotationY(f3);
    }

    @Override // p۰۰۹d0.d
    public final void c(float f3) {
        this.f۷۹۷۲n = f3;
        this.f۷۹۶۲d.setTranslationX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void d(float f3) {
        this.f۷۹۶۸j = f3;
        this.f۷۹۶۲d.setAlpha(f3);
    }

    @Override // p۰۰۹d0.d
    public final void e(float f3) {
        this.f۷۹۷۱m = f3;
        this.f۷۹۶۲d.setScaleY(f3);
    }

    public final void f() {
        boolean z3 = this.f۷۹۸۱w;
        boolean z4 = false;
        boolean z5 = z3 && !this.f۷۹۶۵g;
        if (z3 && this.f۷۹۶۵g) {
            z4 = true;
        }
        if (z5 != this.f۷۹۸۲x) {
            this.f۷۹۸۲x = z5;
            this.f۷۹۶۲d.setClipToBounds(z5);
        }
        if (z4 != this.f۷۹۸۳y) {
            this.f۷۹۸۳y = z4;
            this.f۷۹۶۲d.setClipToOutline(z4);
        }
    }

    public final void h(int i3) {
        RenderNode renderNode = this.f۷۹۶۲d;
        if (Y0.d.w(i3, 1)) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint((Paint) null);
        } else {
            boolean zW = Y0.d.w(i3, 2);
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            if (zW) {
                renderNode.setHasOverlappingRendering(false);
                return;
            }
        }
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // p۰۰۹d0.d
    public final void i(float f3) {
        this.f۷۹۷۹u = f3;
        this.f۷۹۶۲d.setRotation(f3);
    }

    @Override // p۰۰۹d0.d
    public final void j(float f3) {
        this.f۷۹۷۳o = f3;
        this.f۷۹۶۲d.setTranslationY(f3);
    }

    @Override // p۰۰۹d0.d
    public final void k(float f3) {
        this.f۷۹۸۰v = f3;
        this.f۷۹۶۲d.setCameraDistance(-f3);
    }

    @Override // p۰۰۹d0.d
    public final boolean l() {
        return this.f۷۹۶۲d.isValid();
    }

    @Override // p۰۰۹d0.d
    public final void m(Outline outline) {
        this.f۷۹۶۲d.setOutline(outline);
        this.f۷۹۶۵g = outline != null;
        f();
    }

    @Override // p۰۰۹d0.d
    public final void n(float f3) {
        this.f۷۹۷۰l = f3;
        this.f۷۹۶۲d.setScaleX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void o(float f3) {
        this.f۷۹۷۷s = f3;
        this.f۷۹۶۲d.setRotationX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void p() {
        k.f۸۰۳۴a.a(this.f۷۹۶۲d);
    }

    @Override // p۰۰۹d0.d
    public final void q(int i3) {
        this.f۷۹۶۶h = i3;
        if (Y0.d.w(i3, 1) || !K.o(this.f۷۹۶۷i, 3)) {
            h(1);
        } else {
            h(this.f۷۹۶۶h);
        }
    }

    @Override // p۰۰۹d0.d
    public final void r(long j3) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f۷۹۷۶r = j3;
            l.f۸۰۳۵a.d(this.f۷۹۶۲d, K.C(j3));
        }
    }

    @Override // p۰۰۹d0.d
    public final boolean s() {
        return this.f۷۹۸۱w;
    }

    @Override // p۰۰۹d0.d
    public final float t() {
        return this.f۷۹۷۰l;
    }

    @Override // p۰۰۹d0.d
    public final void u(N0.b bVar, k kVar, b bVar2, p۰۴۱l2.c cVar) {
        Canvas canvasStart = this.f۷۹۶۲d.start(N0.j.c(this.f۷۹۶۳e), N0.j.b(this.f۷۹۶۳e));
        try {
            C۰۴۶۱s r3 = this.f۷۹۶۰b;
            Canvas canvasV = r3.a().v();
            r3.a().w(canvasStart);
            C۰۴۴۶c r4 = r3.a();
            b bVar3 = this.f۷۹۶۱c;
            long jL0 = a.l0(this.f۷۹۶۳e);
            N0.b bVarJ = bVar3.a0().j();
            k kVarM = bVar3.a0().m();
            r rVarH = bVar3.a0().h();
            long jN = bVar3.a0().n();
            b bVarK = bVar3.a0().k();
            C۰۱۷۲l r14 = bVar3.a0();
            r14.x(bVar);
            r14.z(kVar);
            r14.w(r4);
            r14.A(jL0);
            r14.y(bVar2);
            r4.f();
            try {
                cVar.i(bVar3);
                r4.b();
                C۰۱۷۲l r5 = bVar3.a0();
                r5.x(bVarJ);
                r5.z(kVarM);
                r5.w(rVarH);
                r5.A(jN);
                r5.y(bVarK);
                r3.a().w(canvasV);
                this.f۷۹۶۲d.end(canvasStart);
            } catch (Throwable th) {
                r4.b();
                C۰۱۷۲l r6 = bVar3.a0();
                r6.x(bVarJ);
                r6.z(kVarM);
                r6.w(rVarH);
                r6.A(jN);
                r6.y(bVarK);
                throw th;
            }
        } catch (Throwable th2) {
            this.f۷۹۶۲d.end(canvasStart);
            throw th2;
        }
    }

    @Override // p۰۰۹d0.d
    public final Matrix v() {
        Matrix matrix = this.f۷۹۶۴f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f۷۹۶۴f = matrix;
        }
        this.f۷۹۶۲d.getMatrix(matrix);
        return matrix;
    }

    @Override // p۰۰۹d0.d
    public final void w(float f3) {
        this.f۷۹۷۴p = f3;
        this.f۷۹۶۲d.setElevation(f3);
    }

    @Override // p۰۰۹d0.d
    public final float x() {
        return this.f۷۹۷۳o;
    }

    @Override // p۰۰۹d0.d
    public final void y(int i3, int i4, long j3) {
        this.f۷۹۶۲d.setLeftTopRightBottom(i3, i4, N0.j.c(j3) + i3, N0.j.b(j3) + i4);
        if (N0.j.a(this.f۷۹۶۳e, j3)) {
            return;
        }
        if (this.f۷۹۶۹k) {
            this.f۷۹۶۲d.setPivotX(N0.j.c(j3) / 2.0f);
            this.f۷۹۶۲d.setPivotY(N0.j.b(j3) / 2.0f);
        }
        this.f۷۹۶۳e = j3;
    }

    @Override // p۰۰۹d0.d
    public final float z() {
        return this.f۷۹۷۸t;
    }

    @Override // p۰۰۹d0.d
    public final void g() {
    }
}
