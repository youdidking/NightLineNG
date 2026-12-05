package p۰۶۵t0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۰۹d0.f;
import p۰۵۴p.B;

/* JADX INFO: loaded from: classes.dex */
public final class H0 implements InterfaceC۰۸۳۳m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f۱۱۰۷۷a = f.w();

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int A() {
        return this.f۱۱۰۷۷a.getTop();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int B() {
        return this.f۱۱۰۷۷a.getLeft();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void C(boolean z3) {
        this.f۱۱۰۷۷a.setClipToOutline(z3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void D(int i3) {
        RenderNode renderNode = this.f۱۱۰۷۷a;
        if (K.p(i3, 1)) {
            renderNode.setUseCompositingLayer(true, null);
        } else {
            boolean zP = K.p(i3, 2);
            renderNode.setUseCompositingLayer(false, null);
            if (zP) {
                renderNode.setHasOverlappingRendering(false);
                return;
            }
        }
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void E(float f3) {
        this.f۱۱۰۷۷a.setPivotX(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void F(boolean z3) {
        this.f۱۱۰۷۷a.setClipToBounds(z3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void G(int i3) {
        this.f۱۱۰۷۷a.setSpotShadowColor(i3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean H(int i3, int i4, int i5, int i6) {
        return this.f۱۱۰۷۷a.setPosition(i3, i4, i5, i6);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean I() {
        return this.f۱۱۰۷۷a.setHasOverlappingRendering(true);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void J(Matrix matrix) {
        this.f۱۱۰۷۷a.getMatrix(matrix);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final float K() {
        return this.f۱۱۰۷۷a.getElevation();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void L(int i3) {
        this.f۱۱۰۷۷a.setAmbientShadowColor(i3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final float a() {
        return this.f۱۱۰۷۷a.getAlpha();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void b(float f3) {
        this.f۱۱۰۷۷a.setRotationY(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void c(float f3) {
        this.f۱۱۰۷۷a.setTranslationX(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void d(float f3) {
        this.f۱۱۰۷۷a.setAlpha(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void e(float f3) {
        this.f۱۱۰۷۷a.setScaleY(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int f() {
        return this.f۱۱۰۷۷a.getWidth();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void g() {
        if (Build.VERSION.SDK_INT >= 31) {
            I0.f۱۱۰۷۹a.a(this.f۱۱۰۷۷a, null);
        }
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int h() {
        return this.f۱۱۰۷۷a.getHeight();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void i(float f3) {
        this.f۱۱۰۷۷a.setRotationZ(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void j(float f3) {
        this.f۱۱۰۷۷a.setTranslationY(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void k(float f3) {
        this.f۱۱۰۷۷a.setCameraDistance(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean l() {
        return this.f۱۱۰۷۷a.hasDisplayList();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void m(Outline outline) {
        this.f۱۱۰۷۷a.setOutline(outline);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void n(float f3) {
        this.f۱۱۰۷۷a.setScaleX(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void o(float f3) {
        this.f۱۱۰۷۷a.setRotationX(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void p() {
        this.f۱۱۰۷۷a.discardDisplayList();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void q(float f3) {
        this.f۱۱۰۷۷a.setPivotY(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void r(C۰۴۶۱s r4, J j3, B b3) {
        RecordingCanvas recordingCanvasBeginRecording = this.f۱۱۰۷۷a.beginRecording();
        C۰۴۴۶c r3 = r4.f۶۹۷۵a;
        Canvas canvas = r3.f۶۹۴۸a;
        r3.f۶۹۴۸a = recordingCanvasBeginRecording;
        if (j3 != null) {
            r3.f();
            r3.q(j3, 1);
        }
        b3.i(r3);
        if (j3 != null) {
            r3.b();
        }
        r4.f۶۹۷۵a.f۶۹۴۸a = canvas;
        this.f۱۱۰۷۷a.endRecording();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void s(float f3) {
        this.f۱۱۰۷۷a.setElevation(f3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void t(int i3) {
        this.f۱۱۰۷۷a.offsetLeftAndRight(i3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int u() {
        return this.f۱۱۰۷۷a.getBottom();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final int v() {
        return this.f۱۱۰۷۷a.getRight();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean w() {
        return this.f۱۱۰۷۷a.getClipToOutline();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void x(int i3) {
        this.f۱۱۰۷۷a.offsetTopAndBottom(i3);
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final boolean y() {
        return this.f۱۱۰۷۷a.getClipToBounds();
    }

    @Override // p۰۶۵t0.InterfaceC۰۸۳۳m0
    public final void z(Canvas canvas) {
        canvas.drawRenderNode(this.f۱۱۰۷۷a);
    }
}
