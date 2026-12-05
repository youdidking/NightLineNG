package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import com.youdidking.nightlineng.R;

/* JADX INFO: renamed from: O1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۲۸z implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۶۰۸۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۰۸۸i;

    public /* synthetic */ C۰۴۲۸z(int i3, InterfaceC۰۱۸۲d0 r3) {
        this.f۶۰۸۷h = i3;
        this.f۶۰۸۸i = r3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        p۰۶۱s.c cVar = (p۰۶۱s.c) obj;
        switch (this.f۶۰۸۷h) {
            case 0:
                C۰۲۰۷q r7 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f(cVar, "$this$item");
                if ((iIntValue & 17) == 16 && r7.F()) {
                    r7.U();
                } else {
                    InterfaceC۰۱۸۲d0 r11 = this.f۶۰۸۸i;
                    String str = (String) r11.getValue();
                    r7.Z(1317472022);
                    boolean zG = r7.g(r11);
                    Object objP = r7.P();
                    if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new C۰۳۷۹l(2, r11);
                        r7.j0(objP);
                    }
                    r7.r(false);
                    p۰۰۰a.a.v(str, (p۰۴۱l2.c) objP, p۰۶۸u.k.l(R.string.profile_name, r7), false, false, false, 0, r7, 3072, 112);
                }
                break;
            default:
                C۰۲۰۷q r12 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f(cVar, "$this$item");
                if ((iIntValue2 & 17) == 16 && r12.F()) {
                    r12.U();
                } else {
                    String strL = p۰۶۸u.k.l(R.string.add_server, r12);
                    r12.Z(506152830);
                    Object objP2 = r12.P();
                    if (objP2 == C۰۱۹۹m.f۲۷۷۱a) {
                        objP2 = new N0(11, this.f۶۰۸۸i);
                        r12.j0(objP2);
                    }
                    r12.r(false);
                    p۰۰۰a.a.y(strL, (p۰۴۱l2.a) objP2, false, null, r12, 48, 12);
                    p۰۰۰a.a.d(A.k.f(T.n.f۶۴۶۹b, 6, r12, R.string.import_note, r12), r12, 0);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
