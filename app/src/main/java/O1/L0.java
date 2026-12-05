package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import com.youdidking.nightlineng.R;
import java.util.Arrays;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.C۰۷۶۱v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class L0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۹۷۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۷۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۹۸۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۴۹۸۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۸۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۸۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f۴۹۸۴o;

    public /* synthetic */ L0(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, B2.e eVar, String str, String str2, String str3, int i3) {
        this.f۴۹۷۷h = i3;
        this.f۴۹۷۸i = r3;
        this.f۴۹۷۹j = r4;
        this.f۴۹۸۰k = r5;
        this.f۴۹۸۱l = eVar;
        this.f۴۹۸۲m = str;
        this.f۴۹۸۳n = str2;
        this.f۴۹۸۴o = str3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C۰۲۰۷q r4;
        boolean z3;
        switch (this.f۴۹۷۷h) {
            case 0:
                C۰۲۰۷q r5 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r5.F()) {
                    r5.U();
                } else {
                    String strL = p۰۶۸u.k.l(R.string.masque_explain, r5);
                    H.Z0 z4 = E.j2.f۱۵۳۵a;
                    E.h2.b(strL, null, ((E.r) r5.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r5.l(z4)).f۱۵۲۳k, r5, 0, 0, 65530);
                    T.n nVar = T.n.f۶۴۶۹b;
                    AbstractC۰۷۴۵e.a(r5, androidx.compose.foundation.layout.c.e(nVar, 12));
                    InterfaceC۰۱۸۲d0 r3 = this.f۴۹۷۸i;
                    String strL2 = p۰۶۸u.k.l(((Boolean) r3.getValue()).booleanValue() ? R.string.masque_creating : R.string.masque_create, r5);
                    r5.Z(-1998535790);
                    boolean zG = r5.g(r3);
                    InterfaceC۰۱۸۲d0 r9 = this.f۴۹۷۹j;
                    boolean zG2 = zG | r5.g(r9);
                    InterfaceC۰۱۸۲d0 r13 = this.f۴۹۸۰k;
                    boolean zG3 = zG2 | r5.g(r13);
                    InterfaceC۰۸۸۲y r6 = this.f۴۹۸۱l;
                    boolean zI = zG3 | r5.i(r6);
                    String str = this.f۴۹۸۲m;
                    boolean zG4 = zI | r5.g(str) | r5.g(this.f۴۹۸۳n) | r5.g(this.f۴۹۸۴o);
                    Object objP = r5.P();
                    if (zG4 || objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new C۰۳۹۶p0((B2.e) r6, this.f۴۹۷۸i, this.f۴۹۷۹j, this.f۴۹۸۰k, this.f۴۹۸۴o, this.f۴۹۸۲m, this.f۴۹۸۳n);
                        r5.j0(objP);
                    }
                    r5.r(false);
                    p۰۰۰a.a.y(strL2, (p۰۴۱l2.a) objP, false, null, r5, 0, 12);
                    G1.d dVarA = G1.f.a(r5);
                    Integer num = (Integer) r9.getValue();
                    r5.Z(-1998444371);
                    if (num == null) {
                        z3 = false;
                        r4 = r5;
                    } else {
                        int iIntValue2 = num.intValue();
                        AbstractC۰۷۴۵e.a(r5, androidx.compose.foundation.layout.c.e(nVar, 10));
                        E.h2.b(String.format(str, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue2)}, 1)), null, dVarA.f۲۴۸۴a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r5.l(z4)).f۱۵۲۳k, r5, 0, 0, 65530);
                        r4 = r5;
                        z3 = false;
                    }
                    r4.r(z3);
                    String str2 = (String) r13.getValue();
                    if (str2 != null) {
                        AbstractC۰۷۴۵e.a(r4, androidx.compose.foundation.layout.c.e(nVar, 10));
                        E.h2.b(str2, null, dVarA.f۲۴۸۶c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r4.l(z4)).f۱۵۲۳k, r4, 0, 0, 65530);
                    }
                }
                break;
            default:
                C۰۲۰۷q r7 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && r7.F()) {
                    r7.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(467057968, new L0(this.f۴۹۷۸i, this.f۴۹۷۹j, this.f۴۹۸۰k, (B2.e) this.f۴۹۸۱l, this.f۴۹۸۲m, this.f۴۹۸۳n, this.f۴۹۸۴o, 0), r7), r7, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
