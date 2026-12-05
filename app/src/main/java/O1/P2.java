package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import I1.C۰۳۱۳u1;
import android.content.Context;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.C۰۷۶۱v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class P2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۰۸۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۵۰۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۸۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۸۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۸۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۸۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۵۰۹۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۹۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f۵۰۹۲q;

    public P2(H1.o oVar, InterfaceC۰۱۸۲d0 r3, B2.e eVar, InterfaceC۰۱۸۲d0 r5, Context context, String str, String str2, String str3, String str4) {
        this.f۵۰۸۳h = 2;
        this.f۵۰۸۸m = oVar;
        this.f۵۰۸۶k = r3;
        this.f۵۰۹۰o = eVar;
        this.f۵۰۸۷l = r5;
        this.f۵۰۹۱p = context;
        this.f۵۰۸۴i = str;
        this.f۵۰۸۵j = str2;
        this.f۵۰۹۲q = str3;
        this.f۵۰۸۹n = str4;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:71:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:74:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:82:0x041d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0444  */
    /* JADX WARN: Code duplicated, block: B:87:0x0448  */
    /* JADX WARN: Code duplicated, block: B:89:0x0454  */
    /* JADX WARN: Code duplicated, block: B:90:0x0458  */
    /* JADX WARN: Code duplicated, block: B:94:0x0488  */
    /* JADX WARN: Code duplicated, block: B:95:0x048c  */
    /* JADX WARN: Code duplicated, block: B:99:0x04bd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        String str;
        long j3;
        C۰۳۱۳u1 r3;
        String str2;
        InterfaceC۰۱۸۲d0 r12;
        int i3;
        String strL;
        int i4;
        H.Y0 y3;
        boolean zG;
        Object objP;
        String strW;
        ?? r4;
        String strE = this.f۵۰۸۵j;
        String str3 = this.f۵۰۸۴i;
        InterfaceC۰۱۸۲d0 r5 = this.f۵۰۸۷l;
        InterfaceC۰۱۸۲d0 r6 = this.f۵۰۸۶k;
        T.n nVar = T.n.f۶۴۶۹b;
        Object obj4 = C۰۱۹۹m.f۲۷۷۱a;
        Y1.n nVar2 = Y1.n.f۶۷۷۲a;
        Object obj5 = this.f۵۰۸۹n;
        InterfaceC۰۸۸۲y r13 = this.f۵۰۹۰o;
        Object obj6 = this.f۵۰۹۲q;
        Object obj7 = this.f۵۰۸۸m;
        Object obj8 = this.f۵۰۹۱p;
        switch (this.f۵۰۸۳h) {
            case 0:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r11.F()) {
                    r11.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.nav_lab, r11), r11, 0);
                    G1.d dVarA = G1.f.a(r11);
                    r11.Z(176091068);
                    List list = S2.f۵۱۸۵a;
                    InterfaceC۰۱۸۲d0 r14 = (InterfaceC۰۱۸۲d0) obj8;
                    if (((Boolean) r6.getValue()).booleanValue()) {
                        strE = p۰۶۸u.k.l(R.string.running_bench, r11);
                    } else if (((C۰۳۱۳u1) r14.getValue()) == null) {
                        if (((Boolean) r5.getValue()).booleanValue()) {
                            str = str3;
                        }
                        r11.r(false);
                        B0.J j4 = G1.l.f۲۵۱۷d;
                        r11.Z(176106038);
                        if (((Boolean) r6.getValue()).booleanValue()) {
                            j3 = dVarA.f۲۴۸۸e;
                        } else if (((C۰۳۱۳u1) r14.getValue()) != null) {
                            j3 = dVarA.f۲۴۸۴a;
                        } else if (((Boolean) r5.getValue()).booleanValue()) {
                            j3 = dVarA.f۲۴۸۶c;
                        } else {
                            j3 = ((E.r) r11.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q;
                        }
                        long j5 = j3;
                        r11.r(false);
                        E.h2.b(str, null, j5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j4, r11, 0, 0, 65530);
                        float f3 = 6;
                        String strF = A.k.f(nVar, f3, r11, R.string.speed_download, r11);
                        r3 = (C۰۳۱۳u1) r14.getValue();
                        if (r3 != null || (strW = p۰۵۳o2.a.W(r3.f۳۹۴۹a)) == null) {
                            str2 = "—";
                        } else {
                            str2 = strW;
                        }
                        p۰۰۰a.a.l(strF, str2, true, null, r11, 384, 8);
                        String strL2 = p۰۶۸u.k.l(R.string.speed_route, r11);
                        r11.Z(176126463);
                        r12 = (InterfaceC۰۱۸۲d0) obj7;
                        if (((C۰۳۱۳u1) r14.getValue()) == null) {
                            strL = "—";
                        } else {
                            if (((Boolean) r12.getValue()).booleanValue()) {
                                i3 = R.string.speed_through_tunnel;
                            } else {
                                i3 = R.string.speed_direct;
                            }
                            strL = p۰۶۸u.k.l(i3, r11);
                        }
                        r11.r(false);
                        p۰۰۰a.a.l(strL2, strL, false, null, r11, 384, 8);
                        AbstractC۰۷۴۵e.a(r11, androidx.compose.foundation.layout.c.e(nVar, 8));
                        if (((Boolean) r6.getValue()).booleanValue()) {
                            i4 = R.string.running_bench;
                        } else {
                            i4 = R.string.run_test;
                        }
                        String strL3 = p۰۶۸u.k.l(i4, r11);
                        r11.Z(176140873);
                        boolean zG2 = r11.g(r6) | r11.g(r5) | r11.g(r12);
                        y3 = (H.Y0) obj5;
                        zG = zG2 | r11.g(y3) | r11.i(r13);
                        objP = r11.P();
                        if (zG || objP == obj4) {
                            objP = new C۰۳۹۶p0((B2.e) r13, this.f۵۰۸۶k, this.f۵۰۸۷l, (InterfaceC۰۱۸۲d0) y3, (InterfaceC۰۱۸۲d0) obj7, (InterfaceC۰۱۸۲d0) obj6, (InterfaceC۰۱۸۲d0) obj8);
                            r11.j0(objP);
                        }
                        r11.r(false);
                        p۰۰۰a.a.y(strL3, (p۰۴۱l2.a) objP, false, null, r11, 0, 12);
                        p۰۰۰a.a.d(A.k.f(nVar, f3, r11, R.string.gauge_byline, r11), r11, 0);
                    } else {
                        C۰۳۱۳u1 r7 = (C۰۳۱۳u1) r14.getValue();
                        p۰۴۵m2.j.c(r7);
                        strE = S2.e(r7);
                    }
                    str = strE;
                    r11.r(false);
                    B0.J j6 = G1.l.f۲۵۱۷d;
                    r11.Z(176106038);
                    if (((Boolean) r6.getValue()).booleanValue()) {
                        j3 = dVarA.f۲۴۸۸e;
                    } else if (((C۰۳۱۳u1) r14.getValue()) != null) {
                        j3 = dVarA.f۲۴۸۴a;
                    } else if (((Boolean) r5.getValue()).booleanValue()) {
                        j3 = dVarA.f۲۴۸۶c;
                    } else {
                        j3 = ((E.r) r11.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q;
                    }
                    long j7 = j3;
                    r11.r(false);
                    E.h2.b(str, null, j7, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j6, r11, 0, 0, 65530);
                    float f4 = 6;
                    String strF2 = A.k.f(nVar, f4, r11, R.string.speed_download, r11);
                    r3 = (C۰۳۱۳u1) r14.getValue();
                    if (r3 != null) {
                        str2 = "—";
                    } else {
                        str2 = "—";
                    }
                    p۰۰۰a.a.l(strF2, str2, true, null, r11, 384, 8);
                    String strL4 = p۰۶۸u.k.l(R.string.speed_route, r11);
                    r11.Z(176126463);
                    r12 = (InterfaceC۰۱۸۲d0) obj7;
                    if (((C۰۳۱۳u1) r14.getValue()) == null) {
                        strL = "—";
                    } else {
                        if (((Boolean) r12.getValue()).booleanValue()) {
                            i3 = R.string.speed_through_tunnel;
                        } else {
                            i3 = R.string.speed_direct;
                        }
                        strL = p۰۶۸u.k.l(i3, r11);
                    }
                    r11.r(false);
                    p۰۰۰a.a.l(strL4, strL, false, null, r11, 384, 8);
                    AbstractC۰۷۴۵e.a(r11, androidx.compose.foundation.layout.c.e(nVar, 8));
                    if (((Boolean) r6.getValue()).booleanValue()) {
                        i4 = R.string.running_bench;
                    } else {
                        i4 = R.string.run_test;
                    }
                    String strL5 = p۰۶۸u.k.l(i4, r11);
                    r11.Z(176140873);
                    boolean zG3 = r11.g(r6) | r11.g(r5) | r11.g(r12);
                    y3 = (H.Y0) obj5;
                    zG = zG3 | r11.g(y3) | r11.i(r13);
                    objP = r11.P();
                    if (zG) {
                        objP = new C۰۳۹۶p0((B2.e) r13, this.f۵۰۸۶k, this.f۵۰۸۷l, (InterfaceC۰۱۸۲d0) y3, (InterfaceC۰۱۸۲d0) obj7, (InterfaceC۰۱۸۲d0) obj6, (InterfaceC۰۱۸۲d0) obj8);
                        r11.j0(objP);
                    } else {
                        objP = new C۰۳۹۶p0((B2.e) r13, this.f۵۰۸۶k, this.f۵۰۸۷l, (InterfaceC۰۱۸۲d0) y3, (InterfaceC۰۱۸۲d0) obj7, (InterfaceC۰۱۸۲d0) obj6, (InterfaceC۰۱۸۲d0) obj8);
                        r11.j0(objP);
                    }
                    r11.r(false);
                    p۰۰۰a.a.y(strL5, (p۰۴۱l2.a) objP, false, null, r11, 0, 12);
                    p۰۰۰a.a.d(A.k.f(nVar, f4, r11, R.string.gauge_byline, r11), r11, 0);
                }
                break;
            case 1:
                C۰۲۰۷q r10 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r10.F()) {
                    r10.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1330005291, new P2(this.f۵۰۸۴i, this.f۵۰۸۵j, this.f۵۰۸۶k, this.f۵۰۸۷l, (InterfaceC۰۱۸۲d0) obj7, (InterfaceC۰۱۸۲d0) ((H.Y0) obj5), (B2.e) r13, (InterfaceC۰۱۸۲d0) obj8, (InterfaceC۰۱۸۲d0) obj6, 0), r10), r10, 384, 3);
                }
                break;
            default:
                C۰۲۰۷q r15 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue3 & 17) == 16 && r15.F()) {
                    r15.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.desk_rules, r15), r15, 0);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.iran_kicker, r15), r15, 0);
                    List listS = Z1.o.S(p۰۶۸u.k.l(R.string.iran_direct, r15), p۰۶۸u.k.l(R.string.iran_proxy, r15), p۰۶۸u.k.l(R.string.iran_block, r15), p۰۶۸u.k.l(R.string.custom_mode, r15));
                    H1.o oVar = (H1.o) obj7;
                    int i5 = oVar.f۳۲۵۶w;
                    r15.Z(1703995553);
                    Object objP2 = r15.P();
                    if (objP2 == obj4) {
                        objP2 = new M0(11);
                        r15.j0(objP2);
                    }
                    r15.r(false);
                    p۰۰۰a.a.C(listS, i5, (p۰۴۱l2.c) objP2, null, r15, 384);
                    float f5 = 8;
                    AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar, f5));
                    p۰۰۰a.a.l("Chocolate4U · geoip-ir.srs", "sing-box", true, null, r15, 438, 8);
                    p۰۰۰a.a.l("Chocolate4U · geosite-ir.srs", "sing-box", true, null, r15, 438, 8);
                    p۰۰۰a.a.l("v2fly · geoip.dat (bundled)", "Xray", true, null, r15, 438, 8);
                    p۰۰۰a.a.l("v2fly · geosite.dat (bundled)", "Xray", true, null, r15, 438, 8);
                    AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar, f5));
                    String strL6 = p۰۶۸u.k.l(((Boolean) r6.getValue()).booleanValue() ? R.string.updating_word : R.string.check_rule_updates, r15);
                    r15.Z(1704015221);
                    boolean zG4 = r15.g(strE) | r15.g(str3) | r15.g(r6) | r15.i(r13) | r15.g(r5) | r15.i((Context) obj8) | r15.g((String) obj6);
                    Object objP3 = r15.P();
                    if (zG4 || objP3 == obj4) {
                        objP3 = new C۰۳۹۶p0((B2.e) r13, this.f۵۰۸۶k, (Context) obj8, this.f۵۰۸۴i, this.f۵۰۸۵j, (String) obj6, this.f۵۰۸۷l);
                        r15.j0(objP3);
                    }
                    r15.r(false);
                    p۰۰۰a.a.y(strL6, (p۰۴۱l2.a) objP3, false, null, r15, 0, 12);
                    String str4 = (String) r5.getValue();
                    r15.Z(1704053340);
                    if (str4 == null) {
                        r4 = 0;
                    } else {
                        AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar, 6));
                        r4 = 0;
                        p۰۰۰a.a.d(str4, r15, 0);
                    }
                    r15.r(r4);
                    p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.rules_note, r15), r15, r4);
                    p۰۰۰a.a.n(A.k.f(nVar, 6, r15, R.string.custom_rules_kicker, r15), r15, r4);
                    r15.Z(1704063653);
                    Object objP4 = r15.P();
                    if (objP4 == obj4) {
                        objP4 = new M0(12);
                        r15.j0(objP4);
                    }
                    r15.r(false);
                    p۰۰۰a.a.v(oVar.f۳۲۵۸x, (p۰۴۱l2.c) objP4, p۰۶۸u.k.l(R.string.custom_direct, r15), false, false, false, 2, r15, 1772592, 16);
                    AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar, f5));
                    r15.Z(1704074564);
                    Object objP5 = r15.P();
                    if (objP5 == obj4) {
                        objP5 = new M0(13);
                        r15.j0(objP5);
                    }
                    r15.r(false);
                    p۰۰۰a.a.v(oVar.f۳۲۶۰y, (p۰۴۱l2.c) objP5, p۰۶۸u.k.l(R.string.custom_proxy, r15), false, false, false, 2, r15, 1772592, 16);
                    AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar, f5));
                    r15.Z(1704085412);
                    Object objP6 = r15.P();
                    if (objP6 == obj4) {
                        objP6 = new M0(14);
                        r15.j0(objP6);
                    }
                    r15.r(false);
                    p۰۰۰a.a.v(oVar.f۳۲۶۲z, (p۰۴۱l2.c) objP6, p۰۶۸u.k.l(R.string.custom_block, r15), false, false, false, 2, r15, 1772592, 16);
                    String strF3 = A.k.f(nVar, 10, r15, R.string.save_rules, r15);
                    r15.Z(1704096792);
                    String str5 = (String) obj5;
                    boolean zG5 = r15.g(str5);
                    Object objP7 = r15.P();
                    if (zG5 || objP7 == obj4) {
                        objP7 = new E1.p(4, str5);
                        r15.j0(objP7);
                    }
                    r15.r(false);
                    p۰۰۰a.a.B(strF3, (p۰۴۱l2.a) objP7, androidx.compose.foundation.layout.c.c(nVar, 1.0f), r15, 384, 0);
                }
                break;
        }
        return nVar2;
    }

    public /* synthetic */ P2(String str, String str2, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, B2.e eVar, InterfaceC۰۱۸۲d0 r8, InterfaceC۰۱۸۲d0 r9, int i3) {
        this.f۵۰۸۳h = i3;
        this.f۵۰۸۴i = str;
        this.f۵۰۸۵j = str2;
        this.f۵۰۸۶k = r3;
        this.f۵۰۸۷l = r4;
        this.f۵۰۸۸m = r5;
        this.f۵۰۸۹n = r6;
        this.f۵۰۹۰o = eVar;
        this.f۵۰۹۱p = r8;
        this.f۵۰۹۲q = r9;
    }
}
