package p۰۰۳b;

import android.app.Activity;
import android.window.OnBackInvokedDispatcher;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: b.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۲۱g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۵۲۱g f۷۶۵۴a = new C۰۵۲۱g();

    public final OnBackInvokedDispatcher a(Activity activity) {
        j.f(activity, "activity");
        OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        j.e(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
        return onBackInvokedDispatcher;
    }
}
