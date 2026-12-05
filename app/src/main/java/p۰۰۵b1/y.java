package p۰۰۵b1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class y extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f۷۸۶۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f۷۸۶۲b;

    public y(View view, E e3) {
        this.f۷۸۶۱a = e3;
        this.f۷۸۶۲b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        E e3 = this.f۷۸۶۱a;
        e3.f۷۸۰۰a.c(1.0f);
        A.d(this.f۷۸۶۲b, e3);
    }
}
