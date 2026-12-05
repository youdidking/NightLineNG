package O1;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۲۴z;
import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۵۸r.C۰۷۶۱v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: O1.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۹۰n2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۷۲۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۵۷۲۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۵۷۲۳j;

    public /* synthetic */ C۰۳۹۰n2(InterfaceC۰۱۸۲d0 r3, Context context, int i3) {
        this.f۵۷۲۱h = i3;
        this.f۵۷۲۲i = r3;
        this.f۵۷۲۳j = context;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f۵۷۲۱h) {
            case 0:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    Object objP = r3.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (objP == x3) {
                        C۰۲۲۴z r15 = new C۰۲۲۴z(C۰۱۸۱d.B(r3));
                        r3.j0(r15);
                        objP = r15;
                    }
                    InterfaceC۰۸۸۲y r13 = ((C۰۲۲۴z) objP).f۲۹۰۹h;
                    H.Y0 y3 = this.f۵۷۲۲i;
                    Integer numValueOf = Integer.valueOf(((H1.o) y3.getValue()).f۳۲۲۷h);
                    r3.Z(104709065);
                    boolean zG = r3.g(y3) | r3.i(r13);
                    Context context = this.f۵۷۲۳j;
                    boolean zI = zG | r3.i(context);
                    Object objP2 = r3.P();
                    if (zI || objP2 == x3) {
                        objP2 = new C۰۳۸۲l2((B2.e) r13, (InterfaceC۰۱۸۲d0) y3, context, null);
                        r3.j0(objP2);
                    }
                    r3.r(false);
                    C۰۱۸۱d.e(r3, numValueOf, (p۰۴۱l2.e) objP2);
                    p۰۰۰a.a.t(null, false, P.b.c(2063800394, new C۰۳۷۱j(19, (InterfaceC۰۱۸۲d0) y3), r3), r3, 384, 3);
                }
                break;
            case 1:
                C۰۲۰۷q r14 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue2 & 17) == 16 && r14.F()) {
                    r14.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.appearance_kicker, r14), r14, 0);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.edition_label, r14), r14, 0);
                    List listS = Z1.o.S(p۰۶۸u.k.l(R.string.edition_paper, r14), p۰۶۸u.k.l(R.string.edition_dark, r14));
                    H.Y0 y4 = this.f۵۷۲۲i;
                    boolean z3 = ((H1.o) y4.getValue()).f۳۲۱۳a;
                    r14.Z(-1724114294);
                    Object objP3 = r14.P();
                    H.X x4 = C۰۱۹۹m.f۲۷۷۱a;
                    Object obj4 = objP3;
                    if (objP3 == x4) {
                        M0 m3 = new M0(16);
                        r14.j0(m3);
                        obj4 = m3;
                    }
                    r14.r(false);
                    p۰۰۰a.a.C(listS, z3 ? 1 : 0, (p۰۴۱l2.c) obj4, null, r14, 384);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.language_label, r14), r14, 0);
                    List listS2 = Z1.o.S(p۰۶۸u.k.l(R.string.lang_name_en, r14), p۰۶۸u.k.l(R.string.lang_name_fa, r14));
                    boolean z4 = ((H1.o) y4.getValue()).f۳۲۱۵b;
                    r14.Z(-1724094399);
                    boolean zG2 = r14.g(y4);
                    Context context2 = this.f۵۷۲۳j;
                    boolean zI2 = zG2 | r14.i(context2);
                    Object objP4 = r14.P();
                    Object obj5 = objP4;
                    if (zI2 || objP4 == x4) {
                        E1.r rVar = new E1.r(context2, 7, (InterfaceC۰۱۸۲d0) y4);
                        r14.j0(rVar);
                        obj5 = rVar;
                    }
                    r14.r(false);
                    p۰۰۰a.a.C(listS2, z4 ? 1 : 0, (p۰۴۱l2.c) obj5, null, r14, 0);
                    String strL = p۰۶۸u.k.l(R.string.confirm_remove, r14);
                    boolean z5 = ((H1.o) y4.getValue()).f۳۲۱۸c0;
                    r14.Z(-1724066421);
                    Object objP5 = r14.P();
                    Object obj6 = objP5;
                    if (objP5 == x4) {
                        M0 m4 = new M0(17);
                        r14.j0(m4);
                        obj6 = m4;
                    }
                    r14.r(false);
                    p۰۰۰a.a.G(strL, z5, (p۰۴۱l2.c) obj6, null, false, r14, 24960, 8);
                }
                break;
            case 2:
                C۰۲۰۷q r4 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && r4.F()) {
                    r4.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-1340092280, new C۰۳۹۰n2((InterfaceC۰۱۸۲d0) this.f۵۷۲۲i, this.f۵۷۲۳j, 1), r4), r4, 384, 3);
                }
                break;
            case 3:
                C۰۷۶۱v r16 = (C۰۷۶۱v) obj;
                C۰۲۰۷q r17 = (C۰۲۰۷q) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f(r16, "$this$PaperCard");
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= r17.g(r16) ? 4 : 2;
                }
                if ((iIntValue4 & 19) == 18 && r17.F()) {
                    r17.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.vpn_network, r17), r17, 0);
                    List listS3 = Z1.o.S(p۰۶۸u.k.l(R.string.full_vpn, r17), p۰۶۸u.k.l(R.string.proxy_only, r17));
                    H.Y0 y5 = this.f۵۷۲۲i;
                    boolean z6 = ((H1.o) y5.getValue()).f۳۲۵۴v;
                    r17.Z(-1723966168);
                    Object objP6 = r17.P();
                    H.X x5 = C۰۱۹۹m.f۲۷۷۱a;
                    Object obj7 = objP6;
                    if (objP6 == x5) {
                        M0 m5 = new M0(20);
                        r17.j0(m5);
                        obj7 = m5;
                    }
                    r17.r(false);
                    p۰۰۰a.a.C(listS3, z6 ? 1 : 0, (p۰۴۱l2.c) obj7, null, r17, 384);
                    String strL2 = p۰۶۸u.k.l(R.string.lan_bypass, r17);
                    boolean z7 = ((H1.o) y5.getValue()).f۳۱۸۸A;
                    r17.Z(-1723959065);
                    Object objP7 = r17.P();
                    Object obj8 = objP7;
                    if (objP7 == x5) {
                        M0 m6 = new M0(21);
                        r17.j0(m6);
                        obj8 = m6;
                    }
                    r17.r(false);
                    p۰۰۰a.a.G(strL2, z7, (p۰۴۱l2.c) obj8, null, false, r17, 384, 24);
                    String strL3 = p۰۶۸u.k.l(R.string.auto_reconnect, r17);
                    boolean z8 = ((H1.o) y5.getValue()).C;
                    r17.Z(-1723951733);
                    Object objP8 = r17.P();
                    Object obj9 = objP8;
                    if (objP8 == x5) {
                        M0 m7 = new M0(22);
                        r17.j0(m7);
                        obj9 = m7;
                    }
                    r17.r(false);
                    p۰۰۰a.a.G(strL3, z8, (p۰۴۱l2.c) obj9, null, false, r17, 384, 24);
                    String strL4 = p۰۶۸u.k.l(R.string.net_changes, r17);
                    boolean z9 = ((H1.o) y5.getValue()).f۳۱۹۰D;
                    r17.Z(-1723944505);
                    Object objP9 = r17.P();
                    Object obj10 = objP9;
                    if (objP9 == x5) {
                        M0 m8 = new M0(23);
                        r17.j0(m8);
                        obj10 = m8;
                    }
                    r17.r(false);
                    p۰۰۰a.a.G(strL4, z9, (p۰۴۱l2.c) obj10, null, false, r17, 384, 24);
                    String strL5 = p۰۶۸u.k.l(R.string.append_http_proxy, r17);
                    boolean z10 = ((H1.o) y5.getValue()).f۳۲۲۲e0;
                    r17.Z(-1723937011);
                    Object objP10 = r17.P();
                    Object obj11 = objP10;
                    if (objP10 == x5) {
                        M0 m9 = new M0(24);
                        r17.j0(m9);
                        obj11 = m9;
                    }
                    r17.r(false);
                    p۰۰۰a.a.G(strL5, z10, (p۰۴۱l2.c) obj11, null, false, r17, 384, 24);
                    String strL6 = p۰۶۸u.k.l(R.string.ipv6_enabled, r17);
                    boolean z11 = ((H1.o) y5.getValue()).f۳۲۲۴f0;
                    r17.Z(-1723929623);
                    Object objP11 = r17.P();
                    Object obj12 = objP11;
                    if (objP11 == x5) {
                        M0 m10 = new M0(25);
                        r17.j0(m10);
                        obj12 = m10;
                    }
                    r17.r(false);
                    p۰۰۰a.a.G(strL6, z11, (p۰۴۱l2.c) obj12, null, false, r17, 384, 24);
                    String strL7 = p۰۶۸u.k.l(R.string.start_on_boot, r17);
                    boolean z12 = ((H1.o) y5.getValue()).f۳۲۲۰d0;
                    r17.Z(-1723922327);
                    Object objP12 = r17.P();
                    Object obj13 = objP12;
                    if (objP12 == x5) {
                        M0 m11 = new M0(26);
                        r17.j0(m11);
                        obj13 = m11;
                    }
                    r17.r(false);
                    p۰۰۰a.a.G(strL7, z12, (p۰۴۱l2.c) obj13, null, false, r17, 384, 24);
                    p۰۰۰a.a.l(p۰۶۸u.k.l(R.string.fg_service, r17), p۰۶۸u.k.l(R.string.fg_info, r17), false, null, r17, 384, 8);
                    T.n nVar = T.n.f۶۴۶۹b;
                    p۰۰۰a.a.i(A.k.f(nVar, 4, r17, R.string.kill_switch, r17), r17, 0);
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.kill_switch_info, r17), r17, 0);
                    String strL8 = p۰۶۸u.k.l(R.string.open_vpn_settings, r17);
                    r17.Z(-1723906224);
                    boolean z13 = (iIntValue4 & 14) == 4;
                    Context context3 = this.f۵۷۲۳j;
                    boolean zI3 = z13 | r17.i(context3);
                    Object objP13 = r17.P();
                    Object obj14 = objP13;
                    if (zI3 || objP13 == x5) {
                        C۰۴۰۰q0 r5 = new C۰۴۰۰q0(r16, context3, 4);
                        r17.j0(r5);
                        obj14 = r5;
                    }
                    r17.r(false);
                    p۰۰۰a.a.B(strL8, (p۰۴۱l2.a) obj14, androidx.compose.foundation.layout.c.c(nVar, 1.0f), r17, 384, 0);
                    p۰۰۰a.a.d(A.k.f(nVar, 8, r17, R.string.battery_note, r17), r17, 0);
                    p۰۵۳o2.a.k((H1.o) y5.getValue(), r17, 0);
                }
                break;
            default:
                C۰۲۰۷q r6 = (C۰۲۰۷q) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue5 & 17) == 16 && r6.F()) {
                    r6.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(442056964, new C۰۳۹۰n2(this.f۵۷۲۳j, (InterfaceC۰۱۸۲d0) this.f۵۷۲۲i, 3), r6), r6, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ C۰۳۹۰n2(Context context, InterfaceC۰۱۸۲d0 r3, int i3) {
        this.f۵۷۲۱h = i3;
        this.f۵۷۲۳j = context;
        this.f۵۷۲۲i = r3;
    }
}
