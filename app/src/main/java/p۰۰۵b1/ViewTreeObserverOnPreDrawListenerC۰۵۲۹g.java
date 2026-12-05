package p۰۰۵b1;

import B2.i;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: b1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC۰۵۲۹g implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f۷۸۴۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewTreeObserver f۷۸۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f۷۸۴۳j;

    public ViewTreeObserverOnPreDrawListenerC۰۵۲۹g(View view, i iVar) {
        this.f۷۸۴۱h = view;
        this.f۷۸۴۲i = view.getViewTreeObserver();
        this.f۷۸۴۳j = iVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f۷۸۴۲i.isAlive();
        View view = this.f۷۸۴۱h;
        (zIsAlive ? this.f۷۸۴۲i : view.getViewTreeObserver()).removeOnPreDrawListener(this);
        view.removeOnAttachStateChangeListener(this);
        this.f۷۸۴۳j.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f۷۸۴۲i = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f۷۸۴۲i.isAlive();
        View view2 = this.f۷۸۴۱h;
        (zIsAlive ? this.f۷۸۴۲i : view2.getViewTreeObserver()).removeOnPreDrawListener(this);
        view2.removeOnAttachStateChangeListener(this);
    }
}
