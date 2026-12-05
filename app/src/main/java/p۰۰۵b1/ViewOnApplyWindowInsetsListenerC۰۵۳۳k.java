package p۰۰۵b1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p۰۵۸r.C;

/* JADX INFO: renamed from: b1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC۰۵۳۳k implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f۷۸۴۶a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f۷۸۴۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۵۲۸f f۷۸۴۸c;

    public ViewOnApplyWindowInsetsListenerC۰۵۳۳k(View view, InterfaceC۰۵۲۸f r3) {
        this.f۷۸۴۷b = view;
        this.f۷۸۴۸c = r3;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        T tB = T.b(view, windowInsets);
        int i3 = Build.VERSION.SDK_INT;
        InterfaceC۰۵۲۸f r3 = this.f۷۸۴۸c;
        if (i3 < 30) {
            AbstractC۰۵۳۴l.a(windowInsets, this.f۷۸۴۷b);
            if (tB.equals(this.f۷۸۴۶a)) {
                return ((C) r3).a(view, tB).a();
            }
        }
        this.f۷۸۴۶a = tB;
        T tA = ((C) r3).a(view, tB);
        if (i3 >= 30) {
            return tA.a();
        }
        int i4 = AbstractC۰۵۴۰s.f۷۸۵۳a;
        AbstractC۰۵۳۲j.c(view);
        return tA.a();
    }
}
