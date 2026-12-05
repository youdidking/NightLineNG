package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import I1.C۰۳۲۳z;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: loaded from: classes.dex */
public final class J2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۴۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۹۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۹۴۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۹۴۴k;

    public /* synthetic */ J2(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, int i3) {
        this.f۴۹۴۱h = i3;
        this.f۴۹۴۲i = r3;
        this.f۴۹۴۳j = r4;
        this.f۴۹۴۴k = r5;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        String str;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        int i3 = 0;
        H.Y0 y3 = this.f۴۹۴۴k;
        H.Y0 y4 = this.f۴۹۴۳j;
        H.Y0 y5 = this.f۴۹۴۲i;
        switch (this.f۴۹۴۱h) {
            case 0:
                C۰۲۰۷q r15 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r15.F()) {
                    r15.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.live_statistics, r15), r15, 0);
                    String strL = p۰۶۸u.k.l(R.string.dl_ul_now, r15);
                    List list = S2.f۵۱۸۵a;
                    p۰۰۰a.a.l(strL, "↓ " + p۰۵۳o2.a.W(((Number) ((Y1.g) y5.getValue()).f۶۷۶۲i).longValue()) + " · ↑ " + p۰۵۳o2.a.W(((Number) ((Y1.g) y5.getValue()).f۶۷۶۱h).longValue()), true, null, r15, 384, 8);
                    String strL2 = p۰۶۸u.k.l(R.string.active_outbound, r15);
                    I1.D d3 = (I1.D) y4.getValue();
                    if (d3 instanceof C۰۳۲۳z) {
                        C۰۳۲۳z r5 = (C۰۳۲۳z) d3;
                        str = r5.f۳۹۷۵a + " · " + r5.f۳۹۷۶b.name();
                    } else {
                        str = d3 instanceof I1.A ? ((I1.A) d3).f۳۴۰۱a : "—";
                    }
                    p۰۰۰a.a.l(strL2, str, true, null, r15, 384, 8);
                    p۰۰۰a.a.i(A.k.t(T.n.f۶۴۶۹b, 6, r15, R.string.log_level, r15), r15, 0);
                    List list2 = S2.f۵۱۸۵a;
                    int iIndexOf = list2.indexOf(((H1.o) y3.getValue()).f۳۲۰۸V);
                    Integer numValueOf = Integer.valueOf(iIndexOf);
                    if (iIndexOf < 0) {
                        numValueOf = null;
                    }
                    int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 1;
                    r15.Z(-700250005);
                    Object objP = r15.P();
                    if (objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new C۰۴۰۲q2(1);
                        r15.j0(objP);
                    }
                    r15.r(false);
                    p۰۰۰a.a.C(list2, iIntValue2, (p۰۴۱l2.c) objP, null, r15, 384);
                }
                break;
            default:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && r11.F()) {
                    r11.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1092808805, new J2((InterfaceC۰۱۸۲d0) y5, (InterfaceC۰۱۸۲d0) y4, (InterfaceC۰۱۸۲d0) y3, i3), r11), r11, 384, 3);
                }
                break;
        }
        return nVar;
    }
}
