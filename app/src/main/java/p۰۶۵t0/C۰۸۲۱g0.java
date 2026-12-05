package p۰۶۵t0;

import H.C۰۲۰۷q;
import Y1.n;
import android.graphics.Matrix;
import android.view.View;
import p۰۴۱l2.e;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: t0.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۲۱g0 extends k implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۸۲۱g0 f۱۱۲۲۹j = new C۰۸۲۱g0(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۸۲۱g0 f۱۱۲۳۰k = new C۰۸۲۱g0(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C۰۸۲۱g0 f۱۱۲۳۱l = new C۰۸۲۱g0(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۲۳۲i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۸۲۱g0(int i3, int i4) {
        super(i3);
        this.f۱۱۲۳۲i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f۱۱۲۳۲i) {
            case 0:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r3.F()) {
                    r3.U();
                }
                break;
            case 1:
                ((InterfaceC۰۸۳۳m0) obj).J((Matrix) obj2);
                break;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
        }
        return n.f۶۷۷۲a;
    }
}
