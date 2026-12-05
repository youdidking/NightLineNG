package E;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import p۰۴۲m.C۰۶۱۵d;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: E.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۸۹j0 implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۱۵۳۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۱۵۳۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۱۵۳۳c;

    public C۰۰۸۹j0(p۰۴۱l2.a aVar, C۰۶۱۵d r3, InterfaceC۰۸۸۲y r4) {
        this.f۱۵۳۱a = r4;
        this.f۱۵۳۲b = r3;
        this.f۱۵۳۳c = aVar;
    }

    public final void onBackCancelled() {
        AbstractC۰۸۸۳z.r(this.f۱۵۳۱a, null, 0, new C۰۰۸۰g0(this.f۱۵۳۲b, null), 3);
    }

    public final void onBackInvoked() {
        this.f۱۵۳۳c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC۰۸۸۳z.r(this.f۱۵۳۱a, null, 0, new C۰۰۸۳h0(this.f۱۵۳۲b, backEvent, null), 3);
    }

    public final void onBackStarted(BackEvent backEvent) {
        AbstractC۰۸۸۳z.r(this.f۱۵۳۱a, null, 0, new C۰۰۸۶i0(this.f۱۵۳۲b, backEvent, null), 3);
    }
}
