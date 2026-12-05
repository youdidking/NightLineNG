package p۰۰۹d0;

import G0.C۰۱۷۲l;
import N0.k;
import Y0.d;
import Z.c;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p۰۰۰a.a;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۷c0.b;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۴۶۱s f۷۹۸۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f۷۹۸۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RenderNode f۷۹۸۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f۷۹۸۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Matrix f۷۹۸۸f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۷۹۸۹g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f۷۹۹۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۷۹۹۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f۷۹۹۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f۷۹۹۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f۷۹۹۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f۷۹۹۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f۷۹۹۶n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f۷۹۹۷o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f۷۹۹۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f۷۹۹۹q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f۸۰۰۰r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f۸۰۰۱s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f۸۰۰۲t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f۸۰۰۳u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۸۰۰۴v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۸۰۰۵w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f۸۰۰۶x;

    public g() {
        C۰۴۶۱s r3 = new C۰۴۶۱s();
        b bVar = new b();
        this.f۷۹۸۴b = r3;
        this.f۷۹۸۵c = bVar;
        RenderNode renderNodeE = f.e();
        this.f۷۹۸۶d = renderNodeE;
        this.f۷۹۸۷e = 0L;
        renderNodeE.setClipToBounds(false);
        h(renderNodeE, 0);
        this.f۷۹۹۰h = 1.0f;
        this.f۷۹۹۱i = 3;
        this.f۷۹۹۲j = 1.0f;
        this.f۷۹۹۳k = 1.0f;
        long j3 = u.f۶۹۷۷b;
        this.f۷۹۹۷o = j3;
        this.f۷۹۹۸p = j3;
        this.f۸۰۰۲t = 8.0f;
        this.f۸۰۰۶x = 0;
    }

    public static void h(RenderNode renderNode, int i3) {
        if (d.w(i3, 1)) {
            renderNode.setUseCompositingLayer(true, null);
        } else {
            boolean zW = d.w(i3, 2);
            renderNode.setUseCompositingLayer(false, null);
            if (zW) {
                renderNode.setHasOverlappingRendering(false);
                return;
            }
        }
        renderNode.setHasOverlappingRendering(true);
    }

    @Override // p۰۰۹d0.d
    public final long A() {
        return this.f۷۹۹۸p;
    }

    @Override // p۰۰۹d0.d
    public final void B(long j3) {
        this.f۷۹۹۷o = j3;
        this.f۷۹۸۶d.setAmbientShadowColor(K.C(j3));
    }

    @Override // p۰۰۹d0.d
    public final float C() {
        return this.f۷۹۹۶n;
    }

    @Override // p۰۰۹d0.d
    public final void D(r rVar) {
        AbstractC۰۴۴۷d.a(rVar).drawRenderNode(this.f۷۹۸۶d);
    }

    @Override // p۰۰۹d0.d
    public final float E() {
        return this.f۷۹۹۳k;
    }

    @Override // p۰۰۹d0.d
    public final float F() {
        return this.f۸۰۰۲t;
    }

    @Override // p۰۰۹d0.d
    public final float G() {
        return this.f۸۰۰۱s;
    }

    @Override // p۰۰۹d0.d
    public final int H() {
        return this.f۷۹۹۱i;
    }

    @Override // p۰۰۹d0.d
    public final void I(long j3) {
        if (X.d.E(j3)) {
            this.f۷۹۸۶d.resetPivot();
        } else {
            this.f۷۹۸۶d.setPivotX(c.d(j3));
            this.f۷۹۸۶d.setPivotY(c.e(j3));
        }
    }

    @Override // p۰۰۹d0.d
    public final long J() {
        return this.f۷۹۹۷o;
    }

    @Override // p۰۰۹d0.d
    public final float K() {
        return this.f۷۹۹۴l;
    }

    @Override // p۰۰۹d0.d
    public final void L(boolean z3) {
        this.f۸۰۰۳u = z3;
        f();
    }

    @Override // p۰۰۹d0.d
    public final int M() {
        return this.f۸۰۰۶x;
    }

    @Override // p۰۰۹d0.d
    public final float N() {
        return this.f۷۹۹۹q;
    }

    @Override // p۰۰۹d0.d
    public final float a() {
        return this.f۷۹۹۰h;
    }

    @Override // p۰۰۹d0.d
    public final void b(float f3) {
        this.f۸۰۰۰r = f3;
        this.f۷۹۸۶d.setRotationY(f3);
    }

    @Override // p۰۰۹d0.d
    public final void c(float f3) {
        this.f۷۹۹۴l = f3;
        this.f۷۹۸۶d.setTranslationX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void d(float f3) {
        this.f۷۹۹۰h = f3;
        this.f۷۹۸۶d.setAlpha(f3);
    }

    @Override // p۰۰۹d0.d
    public final void e(float f3) {
        this.f۷۹۹۳k = f3;
        this.f۷۹۸۶d.setScaleY(f3);
    }

    public final void f() {
        boolean z3 = this.f۸۰۰۳u;
        boolean z4 = false;
        boolean z5 = z3 && !this.f۷۹۸۹g;
        if (z3 && this.f۷۹۸۹g) {
            z4 = true;
        }
        if (z5 != this.f۸۰۰۴v) {
            this.f۸۰۰۴v = z5;
            this.f۷۹۸۶d.setClipToBounds(z5);
        }
        if (z4 != this.f۸۰۰۵w) {
            this.f۸۰۰۵w = z4;
            this.f۷۹۸۶d.setClipToOutline(z4);
        }
    }

    @Override // p۰۰۹d0.d
    public final void g() {
        if (Build.VERSION.SDK_INT >= 31) {
            m.f۸۰۳۶a.a(this.f۷۹۸۶d, null);
        }
    }

    @Override // p۰۰۹d0.d
    public final void i(float f3) {
        this.f۸۰۰۱s = f3;
        this.f۷۹۸۶d.setRotationZ(f3);
    }

    @Override // p۰۰۹d0.d
    public final void j(float f3) {
        this.f۷۹۹۵m = f3;
        this.f۷۹۸۶d.setTranslationY(f3);
    }

    @Override // p۰۰۹d0.d
    public final void k(float f3) {
        this.f۸۰۰۲t = f3;
        this.f۷۹۸۶d.setCameraDistance(f3);
    }

    @Override // p۰۰۹d0.d
    public final boolean l() {
        return this.f۷۹۸۶d.hasDisplayList();
    }

    @Override // p۰۰۹d0.d
    public final void m(Outline outline) {
        this.f۷۹۸۶d.setOutline(outline);
        this.f۷۹۸۹g = outline != null;
        f();
    }

    @Override // p۰۰۹d0.d
    public final void n(float f3) {
        this.f۷۹۹۲j = f3;
        this.f۷۹۸۶d.setScaleX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void o(float f3) {
        this.f۷۹۹۹q = f3;
        this.f۷۹۸۶d.setRotationX(f3);
    }

    @Override // p۰۰۹d0.d
    public final void p() {
        this.f۷۹۸۶d.discardDisplayList();
    }

    @Override // p۰۰۹d0.d
    public final void q(int i3) {
        RenderNode renderNode;
        this.f۸۰۰۶x = i3;
        int i4 = 1;
        if (d.w(i3, 1) || (!K.o(this.f۷۹۹۱i, 3))) {
            renderNode = this.f۷۹۸۶d;
        } else {
            renderNode = this.f۷۹۸۶d;
            i4 = this.f۸۰۰۶x;
        }
        h(renderNode, i4);
    }

    @Override // p۰۰۹d0.d
    public final void r(long j3) {
        this.f۷۹۹۸p = j3;
        this.f۷۹۸۶d.setSpotShadowColor(K.C(j3));
    }

    @Override // p۰۰۹d0.d
    public final boolean s() {
        return this.f۸۰۰۳u;
    }

    @Override // p۰۰۹d0.d
    public final float t() {
        return this.f۷۹۹۲j;
    }

    @Override // p۰۰۹d0.d
    public final void u(N0.b bVar, k kVar, b bVar2, p۰۴۱l2.c cVar) {
        b bVar3 = this.f۷۹۸۵c;
        RecordingCanvas recordingCanvasBeginRecording = this.f۷۹۸۶d.beginRecording();
        try {
            C۰۴۶۱s r3 = this.f۷۹۸۴b;
            C۰۴۴۶c r4 = r3.f۶۹۷۵a;
            Canvas canvas = r4.f۶۹۴۸a;
            r4.f۶۹۴۸a = recordingCanvasBeginRecording;
            C۰۱۷۲l r5 = bVar3.f۷۸۸۲i;
            r5.x(bVar);
            r5.z(kVar);
            r5.f۲۴۴۲c = bVar2;
            r5.A(this.f۷۹۸۷e);
            r5.w(r4);
            cVar.i(bVar3);
            r3.f۶۹۷۵a.f۶۹۴۸a = canvas;
        } finally {
            this.f۷۹۸۶d.endRecording();
        }
    }

    @Override // p۰۰۹d0.d
    public final Matrix v() {
        Matrix matrix = this.f۷۹۸۸f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f۷۹۸۸f = matrix;
        }
        this.f۷۹۸۶d.getMatrix(matrix);
        return matrix;
    }

    @Override // p۰۰۹d0.d
    public final void w(float f3) {
        this.f۷۹۹۶n = f3;
        this.f۷۹۸۶d.setElevation(f3);
    }

    @Override // p۰۰۹d0.d
    public final float x() {
        return this.f۷۹۹۵m;
    }

    @Override // p۰۰۹d0.d
    public final void y(int i3, int i4, long j3) {
        this.f۷۹۸۶d.setPosition(i3, i4, ((int) (j3 >> 32)) + i3, ((int) (4294967295L & j3)) + i4);
        this.f۷۹۸۷e = a.l0(j3);
    }

    @Override // p۰۰۹d0.d
    public final float z() {
        return this.f۸۰۰۰r;
    }
}
