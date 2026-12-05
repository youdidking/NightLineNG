package p۰۶۵t0;

import E.C۰۱۰۱n0;
import V2.d;
import Z.b;
import Z.c;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p۰۰۱a0.C۰۴۴۶c;
import p۰۰۱a0.C۰۴۶۱s;
import p۰۰۱a0.E;
import p۰۰۱a0.I;
import p۰۰۱a0.J;
import p۰۰۱a0.K;
import p۰۰۱a0.M;
import p۰۰۱a0.S;
import p۰۰۱a0.r;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۶۲s0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class V0 extends View implements g0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static boolean f۱۱۱۵۸A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C۰۱۰۱n0 f۱۱۱۵۹w = new C۰۱۰۱n0(4);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Method f۱۱۱۶۰x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static Field f۱۱۱۶۱y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static boolean f۱۱۱۶۲z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۸۴۵t f۱۱۱۶۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۸۴۱q0 f۱۱۱۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f۱۱۱۶۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f۱۱۱۶۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final B0 f۱۱۱۶۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۱۱۱۶۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f۱۱۱۶۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f۱۱۱۷۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۱۱۱۷۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C۰۴۶۱s f۱۱۱۷۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C۰۸۵۶y0 f۱۱۱۷۳r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f۱۱۱۷۴s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f۱۱۱۷۵t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f۱۱۱۷۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f۱۱۱۷۷v;

    public V0(C۰۸۴۵t r3, C۰۸۴۱q0 r4, e eVar, a aVar) {
        super(r3.getContext());
        this.f۱۱۱۶۳h = r3;
        this.f۱۱۱۶۴i = r4;
        this.f۱۱۱۶۵j = eVar;
        this.f۱۱۱۶۶k = aVar;
        this.f۱۱۱۶۷l = new B0();
        this.f۱۱۱۷۲q = new C۰۴۶۱s();
        this.f۱۱۱۷۳r = new C۰۸۵۶y0(C۰۸۲۱g0.f۱۱۲۳۱l);
        int i3 = S.f۶۹۴۴c;
        this.f۱۱۱۷۴s = S.f۶۹۴۳b;
        this.f۱۱۱۷۵t = true;
        setWillNotDraw(false);
        r4.addView(this);
        this.f۱۱۱۷۶u = View.generateViewId();
    }

    private final J getManualClipPath() {
        if (getClipToOutline()) {
            B0 b3 = this.f۱۱۱۶۷l;
            if (!(!b3.f۱۱۰۱۵g)) {
                b3.d();
                return b3.f۱۱۰۱۳e;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z3) {
        if (z3 != this.f۱۱۱۷۰o) {
            this.f۱۱۱۷۰o = z3;
            this.f۱۱۱۶۳h.v(this, z3);
        }
    }

    @Override // p۰۶۲s0.g0
    public final void a(float[] fArr) {
        float[] fArrA = this.f۱۱۱۷۳r.a(this);
        if (fArrA != null) {
            E.g(fArr, fArrA);
        }
    }

    @Override // p۰۶۲s0.g0
    public final void b(e eVar, a aVar) {
        this.f۱۱۱۶۴i.addView(this);
        this.f۱۱۱۶۸m = false;
        this.f۱۱۱۷۱p = false;
        int i3 = S.f۶۹۴۴c;
        this.f۱۱۱۷۴s = S.f۶۹۴۳b;
        this.f۱۱۱۶۵j = eVar;
        this.f۱۱۱۶۶k = aVar;
    }

    @Override // p۰۶۲s0.g0
    public final void c() {
        setInvalidated(false);
        C۰۸۴۵t r3 = this.f۱۱۱۶۳h;
        r3.f۱۱۳۴۵F = true;
        this.f۱۱۱۶۵j = null;
        this.f۱۱۱۶۶k = null;
        r3.D(this);
        this.f۱۱۱۶۴i.removeViewInLayout(this);
    }

    @Override // p۰۶۲s0.g0
    public final long d(long j3, boolean z3) {
        C۰۸۵۶y0 r3 = this.f۱۱۱۷۳r;
        if (!z3) {
            return E.b(j3, r3.b(this));
        }
        float[] fArrA = r3.a(this);
        if (fArrA != null) {
            return E.b(j3, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z3;
        C۰۴۶۱s r3 = this.f۱۱۱۷۲q;
        C۰۴۴۶c r4 = r3.f۶۹۷۵a;
        Canvas canvas2 = r4.f۶۹۴۸a;
        r4.f۶۹۴۸a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z3 = false;
        } else {
            r4.f();
            this.f۱۱۱۶۷l.a(r4);
            z3 = true;
        }
        e eVar = this.f۱۱۱۶۵j;
        if (eVar != null) {
            eVar.invoke(r4, null);
        }
        if (z3) {
            r4.b();
        }
        r3.f۶۹۷۵a.f۶۹۴۸a = canvas2;
        setInvalidated(false);
    }

    @Override // p۰۶۲s0.g0
    public final void e(M m3) {
        a aVar;
        int i3 = m3.f۶۹۰۳h | this.f۱۱۱۷۷v;
        if ((i3 & 4096) != 0) {
            long j3 = m3.f۶۹۱۶u;
            this.f۱۱۱۷۴s = j3;
            setPivotX(S.b(j3) * getWidth());
            setPivotY(S.c(this.f۱۱۱۷۴s) * getHeight());
        }
        if ((i3 & 1) != 0) {
            setScaleX(m3.f۶۹۰۴i);
        }
        if ((i3 & 2) != 0) {
            setScaleY(m3.f۶۹۰۵j);
        }
        if ((i3 & 4) != 0) {
            setAlpha(m3.f۶۹۰۶k);
        }
        if ((i3 & 8) != 0) {
            setTranslationX(m3.f۶۹۰۷l);
        }
        if ((i3 & 16) != 0) {
            setTranslationY(m3.f۶۹۰۸m);
        }
        if ((i3 & 32) != 0) {
            setElevation(m3.f۶۹۰۹n);
        }
        if ((i3 & 1024) != 0) {
            setRotation(m3.f۶۹۱۴s);
        }
        if ((i3 & 256) != 0) {
            setRotationX(m3.f۶۹۱۲q);
        }
        if ((i3 & 512) != 0) {
            setRotationY(m3.f۶۹۱۳r);
        }
        if ((i3 & 2048) != 0) {
            setCameraDistancePx(m3.f۶۹۱۵t);
        }
        boolean z3 = true;
        boolean z4 = getManualClipPath() != null;
        boolean z5 = m3.f۶۹۱۸w;
        d dVar = K.f۶۸۹۷a;
        boolean z6 = z5 && m3.f۶۹۱۷v != dVar;
        if ((i3 & 24576) != 0) {
            this.f۱۱۱۶۸m = z5 && m3.f۶۹۱۷v == dVar;
            m();
            setClipToOutline(z6);
        }
        boolean zC = this.f۱۱۱۶۷l.c(m3.f۶۹۰۲B, m3.f۶۹۰۶k, z6, m3.f۶۹۰۹n, m3.f۶۹۲۰y);
        B0 b3 = this.f۱۱۱۶۷l;
        if (b3.f۱۱۰۱۴f) {
            setOutlineProvider(b3.b() != null ? f۱۱۱۵۹w : null);
        }
        boolean z7 = getManualClipPath() != null;
        if (z4 != z7 || (z7 && zC)) {
            invalidate();
        }
        if (!this.f۱۱۱۷۱p && getElevation() > 0.0f && (aVar = this.f۱۱۱۶۶k) != null) {
            aVar.invoke();
        }
        if ((i3 & 7963) != 0) {
            this.f۱۱۱۷۳r.c();
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            int i5 = i3 & 64;
            X0 x3 = X0.f۱۱۱۹۱a;
            if (i5 != 0) {
                x3.a(this, K.C(m3.f۶۹۱۰o));
            }
            if ((i3 & 128) != 0) {
                x3.b(this, K.C(m3.f۶۹۱۱p));
            }
        }
        if (i4 >= 31 && (131072 & i3) != 0) {
            Y0.f۱۱۱۹۲a.a(this, null);
        }
        if ((i3 & 32768) != 0) {
            int i6 = m3.f۶۹۱۹x;
            if (K.p(i6, 1)) {
                setLayerType(2, null);
            } else {
                boolean zP = K.p(i6, 2);
                setLayerType(0, null);
                if (zP) {
                    z3 = false;
                }
            }
            this.f۱۱۱۷۵t = z3;
        }
        this.f۱۱۱۷۷v = m3.f۶۹۰۳h;
    }

    @Override // p۰۶۲s0.g0
    public final void f(long j3) {
        int i3 = (int) (j3 >> 32);
        int left = getLeft();
        C۰۸۵۶y0 r3 = this.f۱۱۱۷۳r;
        if (i3 != left) {
            offsetLeftAndRight(i3 - getLeft());
            r3.c();
        }
        int i4 = (int) (j3 & 4294967295L);
        if (i4 != getTop()) {
            offsetTopAndBottom(i4 - getTop());
            r3.c();
        }
    }

    @Override // p۰۶۲s0.g0
    public final void g() {
        if (!this.f۱۱۱۷۰o || f۱۱۱۵۸A) {
            return;
        }
        M.C(this);
        setInvalidated(false);
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C۰۸۴۱q0 getContainer() {
        return this.f۱۱۱۶۴i;
    }

    public long getLayerId() {
        return this.f۱۱۱۷۶u;
    }

    public final C۰۸۴۵t getOwnerView() {
        return this.f۱۱۱۶۳h;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return U0.a(this.f۱۱۱۶۳h);
        }
        return -1L;
    }

    @Override // p۰۶۲s0.g0
    public final void h(long j3) {
        int i3 = (int) (j3 >> 32);
        int i4 = (int) (j3 & 4294967295L);
        if (i3 == getWidth() && i4 == getHeight()) {
            return;
        }
        setPivotX(S.b(this.f۱۱۱۷۴s) * i3);
        setPivotY(S.c(this.f۱۱۱۷۴s) * i4);
        setOutlineProvider(this.f۱۱۱۶۷l.b() != null ? f۱۱۱۵۹w : null);
        layout(getLeft(), getTop(), getLeft() + i3, getTop() + i4);
        m();
        this.f۱۱۱۷۳r.c();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f۱۱۱۷۵t;
    }

    @Override // p۰۶۲s0.g0
    public final void i(float[] fArr) {
        E.g(fArr, this.f۱۱۱۷۳r.b(this));
    }

    @Override // android.view.View, p۰۶۲s0.g0
    public final void invalidate() {
        if (this.f۱۱۱۷۰o) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f۱۱۱۶۳h.invalidate();
    }

    @Override // p۰۶۲s0.g0
    public final boolean j(long j3) {
        I i3;
        float fD = c.d(j3);
        float fE = c.e(j3);
        if (this.f۱۱۱۶۸m) {
            return 0.0f <= fD && fD < ((float) getWidth()) && 0.0f <= fE && fE < ((float) getHeight());
        }
        if (!getClipToOutline()) {
            return true;
        }
        B0 b3 = this.f۱۱۱۶۷l;
        if (b3.f۱۱۰۲۱m && (i3 = b3.f۱۱۰۱۱c) != null) {
            return M.v(i3, c.d(j3), c.e(j3), null, null);
        }
        return true;
    }

    @Override // p۰۶۲s0.g0
    public final void k(b bVar, boolean z3) {
        C۰۸۵۶y0 r3 = this.f۱۱۱۷۳r;
        if (!z3) {
            E.c(r3.b(this), bVar);
            return;
        }
        float[] fArrA = r3.a(this);
        if (fArrA != null) {
            E.c(fArrA, bVar);
            return;
        }
        bVar.f۶۷۹۰a = 0.0f;
        bVar.f۶۷۹۱b = 0.0f;
        bVar.f۶۷۹۲c = 0.0f;
        bVar.f۶۷۹۳d = 0.0f;
    }

    @Override // p۰۶۲s0.g0
    public final void l(r rVar, p۰۰۹d0.b bVar) {
        boolean z3 = getElevation() > 0.0f;
        this.f۱۱۱۷۱p = z3;
        if (z3) {
            rVar.p();
        }
        this.f۱۱۱۶۴i.a(rVar, this, getDrawingTime());
        if (this.f۱۱۱۷۱p) {
            rVar.h();
        }
    }

    public final void m() {
        Rect rect;
        if (this.f۱۱۱۶۸m) {
            Rect rect2 = this.f۱۱۱۶۹n;
            if (rect2 == null) {
                this.f۱۱۱۶۹n = new Rect(0, 0, getWidth(), getHeight());
            } else {
                j.c(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f۱۱۱۶۹n;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    public final void setCameraDistancePx(float f3) {
        setCameraDistance(f3 * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
    }
}
