package E;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: E.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۰۷۴e0 implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۳۸۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۱۳۸۱b;

    public /* synthetic */ C۰۰۷۴e0(p۰۴۱l2.a aVar, int i3) {
        this.f۱۳۸۰a = i3;
        this.f۱۳۸۱b = aVar;
    }

    public final void onBackInvoked() {
        switch (this.f۱۳۸۰a) {
            case 0:
                this.f۱۳۸۱b.invoke();
                break;
            case 1:
                p۰۴۱l2.a aVar = this.f۱۳۸۱b;
                if (aVar != null) {
                    aVar.invoke();
                }
                break;
            default:
                p۰۴۱l2.a aVar2 = this.f۱۳۸۱b;
                p۰۴۵m2.j.f(aVar2, "$onBackInvoked");
                aVar2.invoke();
                break;
        }
    }
}
