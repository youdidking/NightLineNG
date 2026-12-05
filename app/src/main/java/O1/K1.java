package O1;

import E.AbstractC۰۰۷۰d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۸۳k0;
import com.youdidking.nightlineng.R;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: loaded from: classes.dex */
public final class K1 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۶۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۶۲i;

    public K1(int i3, InterfaceC۰۱۸۲d0 r3) {
        this.f۴۹۶۱h = r3;
        this.f۴۹۶۲i = i3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C۰۲۰۷q r14 = (C۰۲۰۷q) obj2;
        int iIntValue = ((Number) obj3).intValue();
        p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$DropdownMenu");
        if ((iIntValue & 17) == 16 && r14.F()) {
            r14.U();
        } else {
            int i3 = 0;
            for (Object obj4 : Z1.o.S(Integer.valueOf(R.string.sort_name), Integer.valueOf(R.string.sort_date), Integer.valueOf(R.string.sort_manual))) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    Z1.o.V();
                    throw null;
                }
                P.a aVarC = P.b.c(-861729509, new I1(((Number) obj4).intValue()), r14);
                r14.Z(-899448434);
                boolean zE = r14.e(i3);
                Object objP = r14.P();
                if (zE || objP == C۰۱۹۹m.f۲۷۷۱a) {
                    objP = new C۰۲۸۳k0(i3, this.f۴۹۶۱h);
                    r14.j0(objP);
                }
                r14.r(false);
                AbstractC۰۰۷۰d.b(aVarC, (p۰۴۱l2.a) objP, null, null, P.b.c(-2045900649, new J1(this.f۴۹۶۲i, i3), r14), false, null, null, null, r14, 24582);
                i3 = i4;
            }
        }
        return Y1.n.f۶۷۷۲a;
    }
}
