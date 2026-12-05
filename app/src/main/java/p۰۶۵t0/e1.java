package p۰۶۵t0;

import H.B0;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class e1 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f۱۱۲۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B0 f۱۱۲۲۶i;

    public e1(View view, B0 b3) {
        this.f۱۱۲۲۵h = view;
        this.f۱۱۲۲۶i = b3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) throws IllegalAccessException, InvocationTargetException {
        this.f۱۱۲۲۵h.removeOnAttachStateChangeListener(this);
        this.f۱۱۲۲۶i.t();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
