package M1;

import E.AbstractC۰۱۱۷t;
import E.h2;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.X;
import I1.C۰۳۱۷w;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۵۸r.C۰۷۶۱v;
import p۰۵۸r.M;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public final class r implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۵۴۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۵۵۰i;

    public /* synthetic */ r(int i3, Object obj) {
        this.f۴۵۴۹h = i3;
        this.f۴۵۵۰i = obj;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f۴۵۴۹h) {
            case 0:
                M m3 = (M) obj;
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f(m3, "padding");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= r11.g(m3) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && r11.F()) {
                    r11.U();
                } else {
                    T.q qVarF = androidx.compose.foundation.layout.a.f(T.n.f۶۴۶۹b, m3);
                    r11.Z(-22734807);
                    Object objP = r11.P();
                    X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (objP == x3) {
                        objP = new C۰۳۱۷w(22);
                        r11.j0(objP);
                    }
                    p۰۴۱l2.c cVar = (p۰۴۱l2.c) objP;
                    Object objC = A.k.c(-22723091, r11, false);
                    if (objC == x3) {
                        objC = new C۰۳۱۷w(23);
                        r11.j0(objC);
                    }
                    p۰۴۱l2.c cVar2 = (p۰۴۱l2.c) objC;
                    Object objC2 = A.k.c(-22711301, r11, false);
                    if (objC2 == x3) {
                        objC2 = new C۰۳۱۷w(24);
                        r11.j0(objC2);
                    }
                    p۰۴۱l2.c cVar3 = (p۰۴۱l2.c) objC2;
                    Object objC3 = A.k.c(-22705060, r11, false);
                    if (objC3 == x3) {
                        objC3 = new C۰۳۱۷w(25);
                        r11.j0(objC3);
                    }
                    p۰۴۱l2.c cVar4 = (p۰۴۱l2.c) objC3;
                    r11.r(false);
                    r11.Z(-22696739);
                    z zVar = (z) this.f۴۵۵۰i;
                    boolean zI = r11.i(zVar);
                    Object objP2 = r11.P();
                    if (zI || objP2 == x3) {
                        objP2 = new g(zVar, 1);
                        r11.j0(objP2);
                    }
                    r11.r(false);
                    Y0.d.e((z) this.f۴۵۵۰i, qVarF, null, null, cVar, cVar2, cVar3, cVar4, (p۰۴۱l2.c) objP2, r11, 115015728);
                }
                break;
            default:
                C۰۲۰۷q r4 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue2 & 17) == 16 && r4.F()) {
                    r4.U();
                } else {
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.aether_path, r4), r4, 0);
                    h2.b(Z1.n.k0((List) this.f۴۵۵۰i, " → ", null, null, null, 62), null, ((E.r) r4.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G1.l.f۲۵۱۶c, r4, 0, 0, 65530);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
