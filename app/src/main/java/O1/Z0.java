package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import android.content.Context;
import com.youdidking.nightlineng.R;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۳۱۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f۵۳۱۴i;

    public /* synthetic */ Z0(Context context, int i3) {
        this.f۵۳۱۳h = i3;
        this.f۵۳۱۴i = context;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f۵۳۱۳h) {
            case 0:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.install_note, r3), r3, 0);
                    String strL = p۰۶۸u.k.l(R.string.open_web_installer, r3);
                    r3.Z(1034401909);
                    Context context = this.f۵۳۱۴i;
                    boolean zI = r3.i(context);
                    Object objP = r3.P();
                    if (zI || objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new C۰۴۰۰q0(context, 2);
                        r3.j0(objP);
                    }
                    r3.r(false);
                    p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP, null, r3, 0, 4);
                }
                break;
            default:
                C۰۲۰۷q r4 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r4.F()) {
                    r4.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1570826050, new Z0(this.f۵۳۱۴i, 0), r4), r4, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
