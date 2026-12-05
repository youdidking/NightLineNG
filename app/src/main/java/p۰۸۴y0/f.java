package p۰۸۴y0;

import B2.e;
import C0.q;
import H.C۰۱۸۱d;
import N0.i;
import X.k;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import c2.d;
import java.util.function.Consumer;
import p۰۰۱a0.AbstractC۰۴۴۷d;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.K;
import p۰۱۱d2.a;
import p۰۳۸l.H;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۲s0.b0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.j0;
import p۰۷۸w2.n0;
import p۰۸۸z0.n;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f۱۲۱۹۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f۱۲۱۹۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f۱۲۱۹۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f۱۲۱۹۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f۱۲۲۰۰e;

    public f(n nVar, i iVar, e eVar, k kVar) {
        this.f۱۲۱۹۶a = nVar;
        this.f۱۲۱۹۷b = iVar;
        this.f۱۲۱۹۸c = kVar;
        this.f۱۲۱۹۹d = new e(eVar.f۵۹۸h.k(h.f۱۲۲۰۳h));
        this.f۱۲۲۰۰e = new q(iVar.a(), new e(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(f fVar, ScrollCaptureSession scrollCaptureSession, i iVar, d dVar) {
        c cVar;
        int i3;
        int i4;
        f fVar2;
        ScrollCaptureSession scrollCaptureSessionB;
        int i5;
        int i6;
        int iS;
        int iS2;
        int i7;
        b0 b0VarC;
        Canvas canvasLockHardwareCanvas;
        fVar.getClass();
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i8 = cVar.f۱۲۱۸۷o;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                cVar.f۱۲۱۸۷o = i8 - Integer.MIN_VALUE;
            } else {
                cVar = new c(fVar, dVar);
            }
        } else {
            cVar = new c(fVar, dVar);
        }
        Object obj = cVar.f۱۲۱۸۵m;
        a aVar = a.f۸۰۵۰h;
        int i9 = cVar.f۱۲۱۸۷o;
        if (i9 != 0) {
            if (i9 == 1) {
                int i10 = cVar.f۱۲۱۸۴l;
                int i11 = cVar.f۱۲۱۸۳k;
                iVar = cVar.f۱۲۱۸۲j;
                ScrollCaptureSession scrollCaptureSessionB2 = C0.n.b(cVar.f۱۲۱۸۱i);
                f fVar3 = cVar.f۱۲۱۸۰h;
                Y0.d.T(obj);
                i4 = i10;
                i3 = i11;
                scrollCaptureSession = scrollCaptureSessionB2;
                fVar = fVar3;
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i6 = cVar.f۱۲۱۸۴l;
                i5 = cVar.f۱۲۱۸۳k;
                iVar = cVar.f۱۲۱۸۲j;
                scrollCaptureSessionB = C0.n.b(cVar.f۱۲۱۸۱i);
                fVar2 = cVar.f۱۲۱۸۰h;
                Y0.d.T(obj);
            }
            q qVar = fVar2.f۱۲۲۰۰e;
            iS = k.s(i5 - p۰۵۳o2.a.r0(qVar.f۷۰۱b), 0, qVar.f۷۰۰a);
            q qVar2 = fVar2.f۱۲۲۰۰e;
            iS2 = k.s(i6 - p۰۵۳o2.a.r0(qVar2.f۷۰۱b), 0, qVar2.f۷۰۰a);
            i7 = iVar.f۴۶۰۲a;
            if (iS == iS2) {
                return i.f۴۶۰۱e;
            }
            b0VarC = fVar2.f۱۲۱۹۶a.c();
            if (b0VarC != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.".toString());
            }
            canvasLockHardwareCanvas = scrollCaptureSessionB.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                Canvas canvas = AbstractC۰۴۴۷d.f۶۹۵۱a;
                C۰۴۴۶c r4 = new C۰۴۴۶c();
                r4.f۶۹۴۸a = canvasLockHardwareCanvas;
                r4.t(-i7, -iS);
                b0VarC.I0(r4, null);
                int iR0 = p۰۵۳o2.a.r0(fVar2.f۱۲۲۰۰e.f۷۰۱b);
                return new i(i7, iS + iR0, iVar.f۴۶۰۴c, iS2 + iR0);
            } finally {
                scrollCaptureSessionB.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        Y0.d.T(obj);
        i3 = iVar.f۴۶۰۳b;
        q qVar3 = fVar.f۱۲۲۰۰e;
        cVar.f۱۲۱۸۰h = fVar;
        cVar.f۱۲۱۸۱i = scrollCaptureSession;
        cVar.f۱۲۱۸۲j = iVar;
        cVar.f۱۲۱۸۳k = i3;
        i4 = iVar.f۴۶۰۵d;
        cVar.f۱۲۱۸۴l = i4;
        cVar.f۱۲۱۸۷o = 1;
        if (i3 > i4) {
            qVar3.getClass();
            throw new IllegalArgumentException(("Expected min=" + i3 + " ≤ max=" + i4).toString());
        }
        int i12 = i4 - i3;
        int i13 = qVar3.f۷۰۰a;
        if (i12 > i13) {
            throw new IllegalArgumentException(H.d(i12, "Expected range (", ") to be ≤ viewportSize=", i13).toString());
        }
        float f3 = i3;
        float f4 = qVar3.f۷۰۱b;
        Object obj2 = Y1.n.f۶۷۷۲a;
        if (f3 < f4 || i4 > i13 + f4) {
            Object objB = qVar3.b((f3 < f4 ? i3 : i4 - i13) - f4, cVar);
            if (objB != aVar) {
                objB = obj2;
            }
            if (objB == aVar) {
                obj2 = objB;
            }
        }
        if (obj2 == aVar) {
            return aVar;
        }
        d dVar2 = d.f۱۲۱۸۸j;
        cVar.f۱۲۱۸۰h = fVar;
        cVar.f۱۲۱۸۱i = scrollCaptureSession;
        cVar.f۱۲۱۸۲j = iVar;
        cVar.f۱۲۱۸۳k = i3;
        cVar.f۱۲۱۸۴l = i4;
        cVar.f۱۲۱۸۷o = 2;
        if (C۰۱۸۱d.I(cVar.getContext()).i(dVar2, cVar) == aVar) {
            return aVar;
        }
        fVar2 = fVar;
        scrollCaptureSessionB = scrollCaptureSession;
        i5 = i3;
        i6 = i4;
        q qVar4 = fVar2.f۱۲۲۰۰e;
        iS = k.s(i5 - p۰۵۳o2.a.r0(qVar4.f۷۰۱b), 0, qVar4.f۷۰۰a);
        q qVar5 = fVar2.f۱۲۲۰۰e;
        iS2 = k.s(i6 - p۰۵۳o2.a.r0(qVar5.f۷۰۱b), 0, qVar5.f۷۰۰a);
        i7 = iVar.f۴۶۰۲a;
        if (iS == iS2) {
            return i.f۴۶۰۱e;
        }
        b0VarC = fVar2.f۱۲۱۹۶a.c();
        if (b0VarC != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.".toString());
        }
        canvasLockHardwareCanvas = scrollCaptureSessionB.getSurface().lockHardwareCanvas();
        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
        Canvas canvas2 = AbstractC۰۴۴۷d.f۶۹۵۱a;
        C۰۴۴۶c r5 = new C۰۴۴۶c();
        r5.f۶۹۴۸a = canvasLockHardwareCanvas;
        r5.t(-i7, -iS);
        b0VarC.I0(r5, null);
        int iR1 = p۰۵۳o2.a.r0(fVar2.f۱۲۲۰۰e.f۷۰۱b);
        return new i(i7, iS + iR1, iVar.f۴۶۰۴c, iS2 + iR1);
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC۰۸۸۳z.r(this.f۱۲۱۹۹d, j0.f۱۱۷۳۴i, 0, new a(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        n0 n0VarR = AbstractC۰۸۸۳z.r(this.f۱۲۱۹۹d, null, 0, new b(this, scrollCaptureSession, rect, consumer, null), 3);
        n0VarR.Q(new C۰۷۶۶a(16, cancellationSignal));
        cancellationSignal.setOnCancelListener(new g(0, n0VarR));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(K.z(this.f۱۲۱۹۷b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f۱۲۲۰۰e.f۷۰۱b = 0.0f;
        k kVar = this.f۱۲۱۹۸c;
        kVar.f۱۲۲۰۹a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
