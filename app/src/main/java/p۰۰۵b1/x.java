package p۰۰۵b1;

import W0.c;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class x implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f۷۸۵۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T f۷۸۵۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T f۷۸۵۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f۷۸۵۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f۷۸۶۰e;

    public x(E e3, T t3, T t4, int i3, View view) {
        this.f۷۸۵۶a = e3;
        this.f۷۸۵۷b = t3;
        this.f۷۸۵۸c = t4;
        this.f۷۸۵۹d = i3;
        this.f۷۸۶۰e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        J h3;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        E e3 = this.f۷۸۵۶a;
        e3.f۷۸۰۰a.c(animatedFraction);
        float fB = e3.f۷۸۰۰a.b();
        PathInterpolator pathInterpolator = A.f۷۷۹۰d;
        int i3 = Build.VERSION.SDK_INT;
        T t3 = this.f۷۸۵۷b;
        if (i3 >= 30) {
            h3 = new I(t3);
        } else {
            h3 = i3 >= 29 ? new H(t3) : new G(t3);
        }
        int i4 = 1;
        while (i4 <= 256) {
            if ((this.f۷۸۵۹d & i4) == 0) {
                h3.c(i4, t3.f۷۸۳۲a.f(i4));
            } else {
                c cVarF = t3.f۷۸۳۲a.f(i4);
                c cVarF2 = this.f۷۸۵۸c.f۷۸۳۲a.f(i4);
                int i5 = cVarF.f۶۶۲۴a;
                float f3 = 1.0f - fB;
                int i6 = (int) (((double) ((i5 - cVarF2.f۶۶۲۴a) * f3)) + 0.5d);
                int i7 = cVarF2.f۶۶۲۵b;
                int i8 = cVarF.f۶۶۲۵b;
                int i9 = (int) (((double) ((i8 - i7) * f3)) + 0.5d);
                int i10 = cVarF2.f۶۶۲۶c;
                int i11 = cVarF.f۶۶۲۶c;
                int i12 = (int) (((double) ((i11 - i10) * f3)) + 0.5d);
                int i13 = cVarF2.f۶۶۲۷d;
                int i14 = cVarF.f۶۶۲۷d;
                int i15 = (int) (((double) ((i14 - i13) * f3)) + 0.5d);
                int iMax = Math.max(0, i5 - i6);
                int iMax2 = Math.max(0, i8 - i9);
                int iMax3 = Math.max(0, i11 - i12);
                int iMax4 = Math.max(0, i14 - i15);
                h3.c(i4, (iMax == i6 && iMax2 == i9 && iMax3 == i12 && iMax4 == i15) ? cVarF : c.b(iMax, iMax2, iMax3, iMax4));
            }
            i4 <<= 1;
            fB = fB;
            t3 = t3;
            e3 = e3;
        }
        T tB = h3.b();
        Collections.singletonList(e3);
        A.f(this.f۷۸۶۰e, tB);
    }
}
