package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: renamed from: O1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۸۳m implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۶۳۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۶۳۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۶۳۷j;

    public /* synthetic */ C۰۳۸۳m(InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, int i3) {
        this.f۵۶۳۵h = i3;
        this.f۵۶۳۶i = r3;
        this.f۵۶۳۷j = r4;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        H.Y0 y3 = this.f۵۶۳۷j;
        InterfaceC۰۱۸۲d0 r5 = this.f۵۶۳۶i;
        int i3 = 0;
        switch (this.f۵۶۳۵h) {
            case 0:
                C۰۲۰۷q r15 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r15.F()) {
                    r15.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.transport_security, r15), r15, 0);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.transport, r15), r15, 0);
                    List listS = Z1.o.S("WS", "TCP", "gRPC");
                    List list = AbstractC۰۳۸۷n.f۵۷۱۱a;
                    int i4 = ((H1.o) y3.getValue()).f۳۲۰۱O;
                    r15.Z(1574735275);
                    Object objP = r15.P();
                    if (objP == x3) {
                        objP = new C۰۳۵۹g(10);
                        r15.j0(objP);
                    }
                    r15.r(false);
                    p۰۰۰a.a.C(listS, i4, (p۰۴۱l2.c) objP, null, r15, 390);
                    T.n nVar2 = T.n.f۶۴۶۹b;
                    float f3 = 8;
                    p۰۰۰a.a.i(A.k.f(nVar2, f3, r15, R.string.security, r15), r15, 0);
                    List listS2 = Z1.o.S("TLS", "None");
                    int i5 = ((H1.o) y3.getValue()).f۳۲۰۲P;
                    r15.Z(1574746282);
                    Object objP2 = r15.P();
                    if (objP2 == x3) {
                        objP2 = new C۰۳۵۹g(11);
                        r15.j0(objP2);
                    }
                    r15.r(false);
                    p۰۰۰a.a.C(listS2, i5, (p۰۴۱l2.c) objP2, null, r15, 390);
                    AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar2, f3));
                    String str = (String) r5.getValue();
                    r15.Z(1574753772);
                    boolean zG = r15.g(r5);
                    Object objP3 = r15.P();
                    if (zG || objP3 == x3) {
                        objP3 = new C۰۳۷۹l(0, r5);
                        r15.j0(objP3);
                    }
                    r15.r(false);
                    p۰۰۰a.a.v(str, (p۰۴۱l2.c) objP3, p۰۶۸u.k.l(R.string.sni_label, r15), false, false, false, 0, r15, 0, 120);
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.utls_note, r15), r15, 0);
                    p۰۰۰a.a.l(p۰۶۸u.k.l(R.string.allow_insecure, r15), p۰۶۸u.k.l(R.string.off_word, r15), false, null, r15, 384, 8);
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.allow_insecure_note, r15), r15, 0);
                }
                break;
            case 1:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r11.F()) {
                    r11.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1785019347, new C۰۳۸۳m(r5, (InterfaceC۰۱۸۲d0) y3, i3), r11), r11, 384, 3);
                }
                break;
            default:
                C۰۲۰۷q r16 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue3 & 17) == 16 && r16.F()) {
                    r16.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.dns_hosts_label, r16), r16, 0);
                    String str2 = (String) r5.getValue();
                    r16.Z(1574915333);
                    boolean zG2 = r16.g(r5);
                    Object objP4 = r16.P();
                    if (zG2 || objP4 == x3) {
                        objP4 = new C۰۳۷۹l(1, r5);
                        r16.j0(objP4);
                    }
                    r16.r(false);
                    p۰۰۰a.a.v(str2, (p۰۴۱l2.c) objP4, p۰۶۸u.k.l(R.string.dns_hosts_label, r16), false, false, false, 2, r16, 1772544, 16);
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.dns_hosts_note, r16), r16, 0);
                    String strL = p۰۶۸u.k.l(R.string.serve_stale, r16);
                    List list2 = AbstractC۰۳۸۷n.f۵۷۱۱a;
                    boolean z3 = ((H1.o) y3.getValue()).f۳۲۴۲o0;
                    r16.Z(1574933836);
                    Object objP5 = r16.P();
                    if (objP5 == x3) {
                        objP5 = new C۰۳۵۹g(23);
                        r16.j0(objP5);
                    }
                    r16.r(false);
                    p۰۰۰a.a.G(strL, z3, (p۰۴۱l2.c) objP5, null, false, r16, 384, 24);
                    String strL2 = p۰۶۸u.k.l(R.string.parallel_query, r16);
                    boolean z4 = ((H1.o) y3.getValue()).p0;
                    r16.Z(1574942031);
                    Object objP6 = r16.P();
                    if (objP6 == x3) {
                        objP6 = new C۰۳۵۹g(24);
                        r16.j0(objP6);
                    }
                    r16.r(false);
                    p۰۰۰a.a.G(strL2, z4, (p۰۴۱l2.c) objP6, null, false, r16, 384, 24);
                }
                break;
        }
        return nVar;
    }
}
