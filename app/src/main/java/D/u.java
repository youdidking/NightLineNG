package D;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import p۰۰۱a0.K;

/* JADX INFO: loaded from: classes.dex */
public final class u extends View {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f۸۰۲m = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f۸۰۳n = new int[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public H f۸۰۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f۸۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Long f۸۰۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t f۸۰۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p۰۴۱l2.a f۸۰۸l;

    private final void setRippleState(boolean z3) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f۸۰۷k;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l3 = this.f۸۰۶j;
        long jLongValue = jCurrentAnimationTimeMillis - (l3 != null ? l3.longValue() : 0L);
        if (z3 || jLongValue >= 5) {
            int[] iArr = z3 ? f۸۰۲m : f۸۰۳n;
            H h3 = this.f۸۰۴h;
            if (h3 != null) {
                h3.setState(iArr);
            }
        } else {
            t tVar = new t(0, this);
            this.f۸۰۷k = tVar;
            postDelayed(tVar, 50L);
        }
        this.f۸۰۶j = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(u uVar) {
        H h3 = uVar.f۸۰۴h;
        if (h3 != null) {
            h3.setState(f۸۰۳n);
        }
        uVar.f۸۰۷k = null;
    }

    public final void b(p۰۵۵q.n nVar, boolean z3, long j3, int i3, long j4, float f3, p۰۴۱l2.a aVar) {
        float fCenterX;
        float fCenterY;
        if (this.f۸۰۴h == null || !Boolean.valueOf(z3).equals(this.f۸۰۵i)) {
            H h3 = new H(z3);
            setBackground(h3);
            this.f۸۰۴h = h3;
            this.f۸۰۵i = Boolean.valueOf(z3);
        }
        H h4 = this.f۸۰۴h;
        p۰۴۵m2.j.c(h4);
        this.f۸۰۸l = aVar;
        Integer num = h4.f۷۳۵j;
        if (num == null || num.intValue() != i3) {
            h4.f۷۳۵j = Integer.valueOf(i3);
            G.f۷۳۲a.a(h4, i3);
        }
        e(j3, j4, f3);
        if (z3) {
            fCenterX = Z.c.d(nVar.f۱۰۰۰۹a);
            fCenterY = Z.c.e(nVar.f۱۰۰۰۹a);
        } else {
            fCenterX = h4.getBounds().centerX();
            fCenterY = h4.getBounds().centerY();
        }
        h4.setHotspot(fCenterX, fCenterY);
        setRippleState(true);
    }

    public final void c() {
        this.f۸۰۸l = null;
        t tVar = this.f۸۰۷k;
        if (tVar != null) {
            removeCallbacks(tVar);
            t tVar2 = this.f۸۰۷k;
            p۰۴۵m2.j.c(tVar2);
            tVar2.run();
        } else {
            H h3 = this.f۸۰۴h;
            if (h3 != null) {
                h3.setState(f۸۰۳n);
            }
        }
        H h4 = this.f۸۰۴h;
        if (h4 == null) {
            return;
        }
        h4.setVisible(false, false);
        unscheduleDrawable(h4);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j3, long j4, float f3) {
        H h3 = this.f۸۰۴h;
        if (h3 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            f3 *= 2;
        }
        long jB = p۰۰۱a0.u.b(X.k.p(f3, 1.0f), j4);
        p۰۰۱a0.u uVar = h3.f۷۳۴i;
        if (!(uVar == null ? false : p۰۰۱a0.u.c(uVar.f۶۹۸۴a, jB))) {
            h3.f۷۳۴i = new p۰۰۱a0.u(jB);
            h3.setColor(ColorStateList.valueOf(K.C(jB)));
        }
        Rect rect = new Rect(0, 0, p۰۵۳o2.a.r0(Z.f.d(j3)), p۰۵۳o2.a.r0(Z.f.b(j3)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        h3.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        p۰۴۱l2.a aVar = this.f۸۰۸l;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i4) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i3, int i4, int i5, int i6) {
    }
}
