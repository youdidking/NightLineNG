package p۰۶۵t0;

import Y1.n;
import android.os.SystemClock;
import android.view.MotionEvent;
import p۰۴۱l2.a;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class r extends k implements a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۳۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۸۴۵t f۱۱۳۲۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(C۰۸۴۵t r3, int i3) {
        super(0);
        this.f۱۱۳۲۲i = i3;
        this.f۱۱۳۲۳j = r3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        int actionMasked;
        switch (this.f۱۱۳۲۲i) {
            case 0:
                C۰۸۴۵t r3 = this.f۱۱۳۲۳j;
                MotionEvent motionEvent = r3.f۱۱۳۹۴t0;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    r3.f۱۱۳۹۶u0 = SystemClock.uptimeMillis();
                    r3.post(r3.f۱۱۴۰۲x0);
                }
                return n.f۶۷۷۲a;
            default:
                return this.f۱۱۳۲۳j.get_viewTreeOwners();
        }
    }
}
