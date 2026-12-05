package p۰۰۵b1;

import B2.i;
import W0.c;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.util.Objects;
import p۰۵۸r.C;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class z implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f۷۸۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f۷۸۶۴b;

    public z(View view, C c3) {
        T tB;
        this.f۷۸۶۳a = c3;
        int i3 = AbstractC۰۵۴۰s.f۷۸۵۳a;
        T tA = AbstractC۰۵۳۵m.a(view);
        if (tA != null) {
            int i4 = Build.VERSION.SDK_INT;
            tB = (i4 >= 30 ? new I(tA) : i4 >= 29 ? new H(tA) : new G(tA)).b();
        } else {
            tB = null;
        }
        this.f۷۸۶۴b = tB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        P p3;
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.f۷۸۶۴b = T.b(view, windowInsets);
            return A.h(view, windowInsets);
        }
        T tB = T.b(view, windowInsets);
        if (this.f۷۸۶۴b == null) {
            int i3 = AbstractC۰۵۴۰s.f۷۸۵۳a;
            this.f۷۸۶۴b = AbstractC۰۵۳۵m.a(view);
        }
        if (this.f۷۸۶۴b == null) {
            this.f۷۸۶۴b = tB;
            return A.h(view, windowInsets);
        }
        C cI = A.i(view);
        if (cI != null && Objects.equals(cI.f۱۰۱۳۰h, windowInsets)) {
            return A.h(view, windowInsets);
        }
        T t3 = this.f۷۸۶۴b;
        int i4 = 1;
        int i5 = 0;
        while (true) {
            p3 = tB.f۷۸۳۲a;
            if (i4 > 256) {
                break;
            }
            if (!p3.f(i4).equals(t3.f۷۸۳۲a.f(i4))) {
                i5 |= i4;
            }
            i4 <<= 1;
        }
        if (i5 == 0) {
            return A.h(view, windowInsets);
        }
        T t4 = this.f۷۸۶۴b;
        if ((i5 & 8) != 0) {
            interpolator = p3.f(8).f۶۶۲۷d > t4.f۷۸۳۲a.f(8).f۶۶۲۷d ? A.f۷۷۹۰d : A.f۷۷۹۱e;
        } else {
            interpolator = A.f۷۷۹۲f;
        }
        E e3 = new E(i5, interpolator, 160L);
        e3.f۷۸۰۰a.c(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(e3.f۷۸۰۰a.a());
        c cVarF = p3.f(i5);
        c cVarF2 = t4.f۷۸۳۲a.f(i5);
        int iMin = Math.min(cVarF.f۶۶۲۴a, cVarF2.f۶۶۲۴a);
        int i6 = cVarF.f۶۶۲۵b;
        int i7 = cVarF2.f۶۶۲۵b;
        int iMin2 = Math.min(i6, i7);
        int i8 = cVarF.f۶۶۲۶c;
        int i9 = cVarF2.f۶۶۲۶c;
        int iMin3 = Math.min(i8, i9);
        int i10 = cVarF.f۶۶۲۷d;
        int i11 = i5;
        int i12 = cVarF2.f۶۶۲۷d;
        s sVar = new s(c.b(iMin, iMin2, iMin3, Math.min(i10, i12)), 17, c.b(Math.max(cVarF.f۶۶۲۴a, cVarF2.f۶۶۲۴a), Math.max(i6, i7), Math.max(i8, i9), Math.max(i10, i12)));
        A.e(view, windowInsets, false);
        duration.addUpdateListener(new x(e3, tB, t4, i11, view));
        duration.addListener(new y(view, e3));
        ViewTreeObserverOnPreDrawListenerC۰۵۲۹g r3 = new ViewTreeObserverOnPreDrawListenerC۰۵۲۹g(view, new i(view, e3, sVar, duration));
        view.getViewTreeObserver().addOnPreDrawListener(r3);
        view.addOnAttachStateChangeListener(r3);
        this.f۷۸۶۴b = tB;
        return A.h(view, windowInsets);
    }
}
