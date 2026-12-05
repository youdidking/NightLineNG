package p۰۸۴y0;

import B.Z;
import B0.I;
import android.os.CancellationSignal;
import p۰۷۸w2.X;
import p۰۷۹x.O;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements CancellationSignal.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۲۰۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f۱۲۲۰۲b;

    public /* synthetic */ g(int i3, Object obj) {
        this.f۱۲۲۰۱a = i3;
        this.f۱۲۲۰۲b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.f۱۲۲۰۱a) {
            case 0:
                ((X) this.f۱۲۲۰۲b).b(null);
                break;
            default:
                Z z3 = (Z) this.f۱۲۲۰۲b;
                if (z3 != null) {
                    O o3 = z3.f۲۳۷d;
                    if (o3 != null) {
                        o3.f(I.f۴۳۶b);
                    }
                    O o4 = z3.f۲۳۷d;
                    if (o4 != null) {
                        o4.g(I.f۴۳۶b);
                        break;
                    }
                }
                break;
        }
    }
}
