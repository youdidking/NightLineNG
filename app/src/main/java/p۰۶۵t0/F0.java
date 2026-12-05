package p۰۶۵t0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۵۴p.B;

/* JADX INFO: loaded from: classes.dex */
public final class F0 implements InterfaceC۰۸۳۳m0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f۱۱۰۶۸g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f۱۱۰۶۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۱۱۰۷۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۱۱۰۷۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۱۱۰۷۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۱۱۰۷۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۱۰۷۴f;

    public F0(C۰۸۴۵t r4) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", r4);
        this.f۱۱۰۶۹a = renderNodeCreate;
        if (f۱۱۰۶۸g) {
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
                L0 l3 = L0.f۱۱۰۹۶a;
                l3.c(renderNodeCreate, l3.a(renderNodeCreate));
                l3.d(renderNodeCreate, l3.b(renderNodeCreate));
            }
            K0.f۱۱۰۹۴a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f۱۱۰۶۸g = false;
        }
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int A() {
        return this.f۱۱۰۷۱c;
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int B() {
        return this.f۱۱۰۷۰b;
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void C(boolean z3) {
        this.f۱۱۰۶۹a.setClipToOutline(z3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void D(int i3) {
        if (K.p(i3, 1)) {
            this.f۱۱۰۶۹a.setLayerType(2);
        } else {
            if (K.p(i3, 2)) {
                this.f۱۱۰۶۹a.setLayerType(0);
                this.f۱۱۰۶۹a.setHasOverlappingRendering(false);
                return;
            }
            this.f۱۱۰۶۹a.setLayerType(0);
        }
        this.f۱۱۰۶۹a.setHasOverlappingRendering(true);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void E(float f3) {
        this.f۱۱۰۶۹a.setPivotX(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void F(boolean z3) {
        this.f۱۱۰۷۴f = z3;
        this.f۱۱۰۶۹a.setClipToBounds(z3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void G(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            L0.f۱۱۰۹۶a.d(this.f۱۱۰۶۹a, i3);
        }
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean H(int i3, int i4, int i5, int i6) {
        this.f۱۱۰۷۰b = i3;
        this.f۱۱۰۷۱c = i4;
        this.f۱۱۰۷۲d = i5;
        this.f۱۱۰۷۳e = i6;
        return this.f۱۱۰۶۹a.setLeftTopRightBottom(i3, i4, i5, i6);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean I() {
        return this.f۱۱۰۶۹a.setHasOverlappingRendering(true);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void J(Matrix matrix) {
        this.f۱۱۰۶۹a.getMatrix(matrix);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final float K() {
        return this.f۱۱۰۶۹a.getElevation();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void L(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            L0.f۱۱۰۹۶a.c(this.f۱۱۰۶۹a, i3);
        }
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final float a() {
        return this.f۱۱۰۶۹a.getAlpha();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void b(float f3) {
        this.f۱۱۰۶۹a.setRotationY(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void c(float f3) {
        this.f۱۱۰۶۹a.setTranslationX(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void d(float f3) {
        this.f۱۱۰۶۹a.setAlpha(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void e(float f3) {
        this.f۱۱۰۶۹a.setScaleY(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int f() {
        return this.f۱۱۰۷۲d - this.f۱۱۰۷۰b;
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int h() {
        return this.f۱۱۰۷۳e - this.f۱۱۰۷۱c;
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void i(float f3) {
        this.f۱۱۰۶۹a.setRotation(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void j(float f3) {
        this.f۱۱۰۶۹a.setTranslationY(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void k(float f3) {
        this.f۱۱۰۶۹a.setCameraDistance(-f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean l() {
        return this.f۱۱۰۶۹a.isValid();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void m(Outline outline) {
        this.f۱۱۰۶۹a.setOutline(outline);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void n(float f3) {
        this.f۱۱۰۶۹a.setScaleX(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void o(float f3) {
        this.f۱۱۰۶۹a.setRotationX(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void p() {
        K0.f۱۱۰۹۴a.a(this.f۱۱۰۶۹a);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void q(float f3) {
        this.f۱۱۰۶۹a.setPivotY(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void r(C۰۴۶۱s r5, J j3, B b3) {
        DisplayListCanvas displayListCanvasStart = this.f۱۱۰۶۹a.start(f(), h());
        Canvas canvasV = r5.a().v();
        r5.a().w((Canvas) displayListCanvasStart);
        C۰۴۴۶c r3 = r5.a();
        if (j3 != null) {
            r3.f();
            r3.q(j3, 1);
        }
        b3.i(r3);
        if (j3 != null) {
            r3.b();
        }
        r5.a().w(canvasV);
        this.f۱۱۰۶۹a.end(displayListCanvasStart);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void s(float f3) {
        this.f۱۱۰۶۹a.setElevation(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void t(int i3) {
        this.f۱۱۰۷۰b += i3;
        this.f۱۱۰۷۲d += i3;
        this.f۱۱۰۶۹a.offsetLeftAndRight(i3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int u() {
        return this.f۱۱۰۷۳e;
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int v() {
        return this.f۱۱۰۷۲d;
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean w() {
        return this.f۱۱۰۶۹a.getClipToOutline();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void x(int i3) {
        this.f۱۱۰۷۱c += i3;
        this.f۱۱۰۷۳e += i3;
        this.f۱۱۰۶۹a.offsetTopAndBottom(i3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean y() {
        return this.f۱۱۰۷۴f;
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void z(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f۱۱۰۶۹a);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void g() {
    }
}
