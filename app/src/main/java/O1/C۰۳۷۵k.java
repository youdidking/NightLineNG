package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: renamed from: O1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۷۵k implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۵۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۵۵۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۵۶۴j;

    public /* synthetic */ C۰۳۷۵k(boolean z3, InterfaceC۰۱۸۲d0 r3, int i3) {
        this.f۵۵۶۲h = i3;
        this.f۵۵۶۳i = z3;
        this.f۵۵۶۴j = r3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        long j3;
        switch (this.f۵۵۶۲h) {
            case 0:
                C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r9.F()) {
                    r9.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.alan_status_kicker, r9), r9, 0);
                    String strL = p۰۶۸u.k.l(R.string.alan_oob_label, r9);
                    boolean z3 = this.f۵۵۶۳i;
                    String strL2 = p۰۶۸u.k.l(z3 ? R.string.alan_oob_loaded : R.string.alan_oob_not_loaded, r9);
                    if (z3) {
                        r9.Z(-773103369);
                        j3 = G1.f.a(r9).f۲۴۸۴a;
                    } else {
                        r9.Z(-773102476);
                        j3 = G1.f.a(r9).f۲۴۹۰g;
                    }
                    r9.r(false);
                    p۰۰۰a.a.l(strL, strL2, false, new p۰۰۱a0.u(j3), r9, 384, 0);
                    p۰۰۰a.a.i(A.k.t(T.n.f۶۴۶۹b, 8, r9, R.string.alan_memory_guard_interval, r9), r9, 0);
                    List list = AbstractC۰۳۸۷n.f۵۷۱۳c;
                    ArrayList arrayList = new ArrayList(Z1.p.W(list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                    }
                    int iIndexOf = AbstractC۰۳۸۷n.f۵۷۱۳c.indexOf(Integer.valueOf(((H1.o) this.f۵۵۶۴j.getValue()).f۳۲۶۱y0));
                    Integer numValueOf = Integer.valueOf(iIndexOf);
                    if (iIndexOf < 0) {
                        numValueOf = null;
                    }
                    int iIntValue2 = numValueOf != null ? numValueOf.intValue() : 1;
                    r9.Z(-773089353);
                    Object objP = r9.P();
                    if (objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new C۰۳۵۹g(2);
                        r9.j0(objP);
                    }
                    r9.r(false);
                    p۰۰۰a.a.C(arrayList, iIntValue2, (p۰۴۱l2.c) objP, null, r9, 384);
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.alan_memory_guard_note, r9), r9, 0);
                }
                break;
            default:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1722887215, new C۰۳۷۵k(this.f۵۵۶۳i, (InterfaceC۰۱۸۲d0) this.f۵۵۶۴j, 0), r3), r3, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
