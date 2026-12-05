package p۰۰۳b;

import E.C۰۰۷۴e0;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import p۰۴۱l2.a;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f۷۷۰۴a = new y();

    public final OnBackInvokedCallback a(a aVar) {
        j.f(aVar, "onBackInvoked");
        return new C۰۰۷۴e0(aVar, 2);
    }

    public final void b(Object obj, int i3, Object obj2) {
        j.f(obj, "dispatcher");
        j.f(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i3, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        j.f(obj, "dispatcher");
        j.f(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
