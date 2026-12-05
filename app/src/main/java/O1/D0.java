package O1;

import H.C۰۲۰۷q;
import com.youdidking.nightlineng.R;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: loaded from: classes.dex */
public final class D0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۷۸۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۷۸۷i;

    public /* synthetic */ D0(int i3, boolean z3) {
        this.f۴۷۸۶h = i3;
        this.f۴۷۸۷i = z3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f۴۷۸۶h) {
            case 0:
                C۰۲۰۷q r8 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r8.F()) {
                    r8.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.live_kicker, r8), r8, 0);
                    p۰۵۳o2.a.v(0, r8, this.f۴۷۸۷i);
                }
                break;
            default:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-422512435, new D0(0, this.f۴۷۸۷i), r3), r3, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
