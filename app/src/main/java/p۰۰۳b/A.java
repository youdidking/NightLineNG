package p۰۰۳b;

import android.window.OnBackInvokedCallback;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f۷۶۲۱a = new A();

    public final OnBackInvokedCallback a(c cVar, c cVar2, a aVar, a aVar2) {
        j.f(cVar, "onBackStarted");
        j.f(cVar2, "onBackProgressed");
        j.f(aVar, "onBackInvoked");
        j.f(aVar2, "onBackCancelled");
        return new z(cVar, cVar2, aVar, aVar2);
    }
}
