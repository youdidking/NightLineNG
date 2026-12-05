package p۰۴۶n;

import B.X;
import G0.C۰۱۷۲l;
import N0.k;
import X.d;
import X.f;
import Z.c;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.r;
import p۰۰۷c0.b;
import p۰۵۳o2.a;
import p۰۶۲s0.G;
import p۰۶۵t0.M;

/* JADX INFO: loaded from: classes.dex */
public final class C extends M implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f۹۳۱۹f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۶۵۲m f۹۳۲۰g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D f۹۳۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۹۳۲۲i;

    public C(C۰۶۵۲m r3, D d3) {
        this.f۹۳۲۰g = r3;
        this.f۹۳۲۱h = d3;
    }

    public static boolean D(float f3, EdgeEffect edgeEffect, Canvas canvas) {
        if (f3 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f3);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public static boolean E(float f3, long j3, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f3);
        canvas.translate(c.d(j3), c.e(j3));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public RenderNode F() {
        RenderNode renderNode = (RenderNode) this.f۹۳۲۲i;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeS = p۰۰۹d0.f.s();
        this.f۹۳۲۲i = renderNodeS;
        return renderNodeS;
    }

    @Override // X.f
    public final void c(G g3) {
        boolean zE;
        boolean zD;
        float f3;
        switch (this.f۹۳۱۹f) {
            case 0:
                long jF = g3.f۱۰۵۰۹h.f();
                C۰۶۵۲m r4 = this.f۹۳۲۰g;
                r4.l(jF);
                b bVar = g3.f۱۰۵۰۹h;
                boolean zE2 = Z.f.e(bVar.f());
                g3.a();
                if (zE2) {
                    return;
                }
                r4.f۹۴۵۲j.getValue();
                Canvas canvasA = AbstractC۰۴۴۷d.a(bVar.f۷۸۸۲i.h());
                D d3 = this.f۹۳۲۱h;
                boolean zF = D.f(d3.f۹۳۲۸f);
                e0 e0Var = (e0) this.f۹۳۲۲i;
                if (zF) {
                    zE = E(270.0f, d.g(-Z.f.b(g3.f۱۰۵۰۹h.f()), g3.O(e0Var.f۹۴۲۷b.c(g3.getLayoutDirection()))), d3.c(), canvasA);
                } else {
                    zE = false;
                }
                if (D.f(d3.f۹۳۲۶d)) {
                    zE = E(0.0f, d.g(0.0f, g3.O(e0Var.f۹۴۲۷b.d())), d3.e(), canvasA) || zE;
                }
                if (D.f(d3.f۹۳۲۹g)) {
                    zE = E(90.0f, d.g(0.0f, g3.O(e0Var.f۹۴۲۷b.a(g3.getLayoutDirection())) + (-((float) a.r0(Z.f.d(g3.f۱۰۵۰۹h.f()))))), d3.d(), canvasA) || zE;
                }
                if (D.f(d3.f۹۳۲۷e)) {
                    EdgeEffect edgeEffectB = d3.b();
                    float fO = g3.O(e0Var.f۹۴۲۷b.b());
                    b bVar2 = g3.f۱۰۵۰۹h;
                    zE = E(180.0f, d.g(-Z.f.d(bVar2.f()), (-Z.f.b(bVar2.f())) + fO), edgeEffectB, canvasA) || zE;
                }
                if (zE) {
                    r4.g();
                    return;
                }
                return;
            default:
                long jF2 = g3.f۱۰۵۰۹h.f();
                C۰۶۵۲m r3 = this.f۹۳۲۰g;
                r3.l(jF2);
                b bVar3 = g3.f۱۰۵۰۹h;
                if (!Z.f.e(bVar3.f())) {
                    r3.f۹۴۵۲j.getValue();
                    float fO2 = g3.O(AbstractC۰۶۶۳y.f۹۵۳۹a);
                    Canvas canvasA2 = AbstractC۰۴۴۷d.a(bVar3.f۷۸۸۲i.h());
                    D d4 = this.f۹۳۲۱h;
                    boolean z3 = D.f(d4.f۹۳۲۶d) || D.g(d4.f۹۳۳۰h) || D.f(d4.f۹۳۲۷e) || D.g(d4.f۹۳۳۱i);
                    boolean z4 = D.f(d4.f۹۳۲۸f) || D.g(d4.f۹۳۳۲j) || D.f(d4.f۹۳۲۹g) || D.g(d4.f۹۳۳۳k);
                    if (z3 && z4) {
                        F().setPosition(0, 0, canvasA2.getWidth(), canvasA2.getHeight());
                    } else if (z3) {
                        F().setPosition(0, 0, (a.r0(fO2) * 2) + canvasA2.getWidth(), canvasA2.getHeight());
                    } else if (z4) {
                        F().setPosition(0, 0, canvasA2.getWidth(), (a.r0(fO2) * 2) + canvasA2.getHeight());
                    }
                    RecordingCanvas recordingCanvasBeginRecording = F().beginRecording();
                    if (D.g(d4.f۹۳۳۲j)) {
                        EdgeEffect edgeEffectA = d4.f۹۳۳۲j;
                        if (edgeEffectA == null) {
                            edgeEffectA = d4.a();
                            d4.f۹۳۳۲j = edgeEffectA;
                        }
                        D(90.0f, edgeEffectA, recordingCanvasBeginRecording);
                        edgeEffectA.finish();
                    }
                    boolean zF2 = D.f(d4.f۹۳۲۸f);
                    C۰۶۵۳n r14 = C۰۶۵۳n.f۹۴۵۹a;
                    if (zF2) {
                        EdgeEffect edgeEffectC = d4.c();
                        zD = D(270.0f, edgeEffectC, recordingCanvasBeginRecording);
                        if (D.g(d4.f۹۳۲۸f)) {
                            float fE = c.e(r3.b());
                            EdgeEffect edgeEffectA2 = d4.f۹۳۳۲j;
                            if (edgeEffectA2 == null) {
                                edgeEffectA2 = d4.a();
                                d4.f۹۳۳۲j = edgeEffectA2;
                            }
                            int i3 = Build.VERSION.SDK_INT;
                            float fB = i3 >= 31 ? r14.b(edgeEffectC) : 0.0f;
                            float f4 = 1 - fE;
                            if (i3 >= 31) {
                                r14.c(edgeEffectA2, fB, f4);
                            } else {
                                edgeEffectA2.onPull(fB, f4);
                            }
                        } else {
                            fO2 = fO2;
                        }
                    } else {
                        fO2 = fO2;
                        zD = false;
                    }
                    if (D.g(d4.f۹۳۳۰h)) {
                        EdgeEffect edgeEffectA3 = d4.f۹۳۳۰h;
                        if (edgeEffectA3 == null) {
                            edgeEffectA3 = d4.a();
                            d4.f۹۳۳۰h = edgeEffectA3;
                        }
                        D(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
                        edgeEffectA3.finish();
                    }
                    if (D.f(d4.f۹۳۲۶d)) {
                        EdgeEffect edgeEffectE = d4.e();
                        boolean z5 = D(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zD;
                        if (D.g(d4.f۹۳۲۶d)) {
                            float fD = c.d(r3.b());
                            EdgeEffect edgeEffectA4 = d4.f۹۳۳۰h;
                            if (edgeEffectA4 == null) {
                                edgeEffectA4 = d4.a();
                                d4.f۹۳۳۰h = edgeEffectA4;
                            }
                            int i4 = Build.VERSION.SDK_INT;
                            float fB2 = i4 >= 31 ? r14.b(edgeEffectE) : 0.0f;
                            if (i4 >= 31) {
                                r14.c(edgeEffectA4, fB2, fD);
                            } else {
                                edgeEffectA4.onPull(fB2, fD);
                            }
                        }
                        zD = z5;
                    }
                    if (D.g(d4.f۹۳۳۳k)) {
                        EdgeEffect edgeEffectA5 = d4.f۹۳۳۳k;
                        if (edgeEffectA5 == null) {
                            edgeEffectA5 = d4.a();
                            d4.f۹۳۳۳k = edgeEffectA5;
                        }
                        D(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
                        edgeEffectA5.finish();
                    }
                    if (D.f(d4.f۹۳۲۹g)) {
                        EdgeEffect edgeEffectD = d4.d();
                        boolean z6 = D(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zD;
                        if (D.g(d4.f۹۳۲۹g)) {
                            float fE2 = c.e(r3.b());
                            EdgeEffect edgeEffectA6 = d4.f۹۳۳۳k;
                            if (edgeEffectA6 == null) {
                                edgeEffectA6 = d4.a();
                                d4.f۹۳۳۳k = edgeEffectA6;
                            }
                            int i5 = Build.VERSION.SDK_INT;
                            float fB3 = i5 >= 31 ? r14.b(edgeEffectD) : 0.0f;
                            if (i5 >= 31) {
                                r14.c(edgeEffectA6, fB3, fE2);
                            } else {
                                edgeEffectA6.onPull(fB3, fE2);
                            }
                        }
                        zD = z6;
                    }
                    if (D.g(d4.f۹۳۳۱i)) {
                        EdgeEffect edgeEffectA7 = d4.f۹۳۳۱i;
                        if (edgeEffectA7 == null) {
                            edgeEffectA7 = d4.a();
                            d4.f۹۳۳۱i = edgeEffectA7;
                        }
                        f3 = 0.0f;
                        D(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
                        edgeEffectA7.finish();
                    } else {
                        f3 = 0.0f;
                    }
                    if (D.f(d4.f۹۳۲۷e)) {
                        EdgeEffect edgeEffectB2 = d4.b();
                        boolean z7 = D(180.0f, edgeEffectB2, recordingCanvasBeginRecording) || zD;
                        if (D.g(d4.f۹۳۲۷e)) {
                            float fD2 = c.d(r3.b());
                            EdgeEffect edgeEffectA8 = d4.f۹۳۳۱i;
                            if (edgeEffectA8 == null) {
                                edgeEffectA8 = d4.a();
                                d4.f۹۳۳۱i = edgeEffectA8;
                            }
                            int i6 = Build.VERSION.SDK_INT;
                            float fB4 = i6 >= 31 ? r14.b(edgeEffectB2) : f3;
                            float f5 = 1 - fD2;
                            if (i6 >= 31) {
                                r14.c(edgeEffectA8, fB4, f5);
                            } else {
                                edgeEffectA8.onPull(fB4, f5);
                            }
                        }
                        zD = z7;
                    }
                    if (zD) {
                        r3.g();
                    }
                    float f6 = z4 ? f3 : fO2;
                    if (!z3) {
                        f3 = fO2;
                    }
                    k layoutDirection = g3.getLayoutDirection();
                    C۰۴۴۶c r6 = new C۰۴۴۶c();
                    r6.f۶۹۴۸a = recordingCanvasBeginRecording;
                    long jF3 = bVar3.f();
                    N0.b bVarJ = g3.f۱۰۵۰۹h.f۷۸۸۲i.j();
                    b bVar4 = g3.f۱۰۵۰۹h;
                    k kVarM = bVar4.f۷۸۸۲i.m();
                    r rVarH = bVar4.f۷۸۸۲i.h();
                    long jN = bVar4.f۷۸۸۲i.n();
                    C۰۱۷۲l r15 = bVar4.f۷۸۸۲i;
                    p۰۰۹d0.b bVar5 = (p۰۰۹d0.b) r15.f۲۴۴۲c;
                    r15.x(g3);
                    r15.z(layoutDirection);
                    r15.w(r6);
                    r15.A(jF3);
                    r15.f۲۴۴۲c = null;
                    r6.f();
                    try {
                        ((X) g3.f۱۰۵۰۹h.f۷۸۸۲i.f۲۴۴۱b).t(f6, f3);
                        try {
                            g3.a();
                            float f7 = -f6;
                            float f8 = -f3;
                            ((X) g3.f۱۰۵۰۹h.f۷۸۸۲i.f۲۴۴۱b).t(f7, f8);
                            r6.b();
                            C۰۱۷۲l r5 = bVar4.f۷۸۸۲i;
                            r5.x(bVarJ);
                            r5.z(kVarM);
                            r5.w(rVarH);
                            r5.A(jN);
                            r5.f۲۴۴۲c = bVar5;
                            F().endRecording();
                            int iSave = canvasA2.save();
                            canvasA2.translate(f7, f8);
                            canvasA2.drawRenderNode(F());
                            canvasA2.restoreToCount(iSave);
                            return;
                        } catch (Throwable th) {
                            ((X) g3.f۱۰۵۰۹h.f۷۸۸۲i.f۲۴۴۱b).t(-f6, -f3);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        r6.b();
                        C۰۱۷۲l r7 = bVar4.f۷۸۸۲i;
                        r7.x(bVarJ);
                        r7.z(kVarM);
                        r7.w(rVarH);
                        r7.A(jN);
                        r7.f۲۴۴۲c = bVar5;
                        throw th2;
                    }
                }
                g3.a();
                return;
        }
    }

    public C(C۰۶۵۲m r3, D d3, e0 e0Var) {
        this.f۹۳۲۰g = r3;
        this.f۹۳۲۱h = d3;
        this.f۹۳۲۲i = e0Var;
    }
}
