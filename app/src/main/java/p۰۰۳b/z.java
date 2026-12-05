package p۰۰۳b;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class z implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f۷۷۰۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f۷۷۰۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f۷۷۰۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f۷۷۰۸d;

    public z(c cVar, c cVar2, a aVar, a aVar2) {
        this.f۷۷۰۵a = cVar;
        this.f۷۷۰۶b = cVar2;
        this.f۷۷۰۷c = aVar;
        this.f۷۷۰۸d = aVar2;
    }

    public final void onBackCancelled() {
        this.f۷۷۰۸d.invoke();
    }

    public final void onBackInvoked() {
        this.f۷۷۰۷c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        j.f(backEvent, "backEvent");
        this.f۷۷۰۶b.i(new C۰۵۱۶b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        j.f(backEvent, "backEvent");
        this.f۷۷۰۵a.i(new C۰۵۱۶b(backEvent));
    }
}
