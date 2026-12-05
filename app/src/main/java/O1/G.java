package O1;

import H.C۰۱۹۲i0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import J1.EnumC۰۳۲۶b;
import com.youdidking.nightlineng.R;
import java.util.List;
import p۰۵۸r.C۰۷۶۱v;

/* JADX INFO: loaded from: classes.dex */
public final class G implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۸۶۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۱۹۲i0 f۴۸۶۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ EnumC۰۳۲۶b f۴۸۶۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۱۹۲i0 f۴۸۶۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۶۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C۰۱۹۲i0 f۴۸۶۸m;

    public /* synthetic */ G(C۰۱۹۲i0 r3, EnumC۰۳۲۶b r4, C۰۱۹۲i0 r5, InterfaceC۰۱۸۲d0 r6, C۰۱۹۲i0 r7, int i3) {
        this.f۴۸۶۳h = i3;
        this.f۴۸۶۴i = r3;
        this.f۴۸۶۵j = r4;
        this.f۴۸۶۶k = r5;
        this.f۴۸۶۷l = r6;
        this.f۴۸۶۸m = r7;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f۴۸۶۳h) {
            case 0:
                C۰۲۰۷q r13 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r13.F()) {
                    r13.U();
                } else {
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.aether_position, r13), r13, 0);
                    List listS = Z1.o.S(p۰۶۸u.k.l(R.string.aether_carrier_off, r13), p۰۶۸u.k.l(R.string.aether_carrier_chain, r13), p۰۶۸u.k.l(R.string.aether_carrier_reverse, r13), p۰۶۸u.k.l(R.string.aether_tor_only, r13));
                    C۰۱۹۲i0 r12 = this.f۴۸۶۴i;
                    int iH = r12.h();
                    r13.Z(122849175);
                    boolean zG = r13.g(r12);
                    Object objP = r13.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (zG || objP == x3) {
                        objP = new A(r12, 8);
                        r13.j0(objP);
                    }
                    r13.r(false);
                    p۰۰۰a.a.C(listS, iH, (p۰۴۱l2.c) objP, null, r13, 0);
                    if (this.f۴۸۶۵j != EnumC۰۳۲۶b.f۴۱۱۷j) {
                        p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.aether_tor_bridges, r13), r13, 0);
                        List listS2 = Z1.o.S(p۰۶۸u.k.l(R.string.aether_bridges_auto, r13), p۰۶۸u.k.l(R.string.aether_bridges_first, r13), p۰۶۸u.k.l(R.string.aether_bridges_never, r13), p۰۶۸u.k.l(R.string.aether_bridges_own, r13));
                        C۰۱۹۲i0 r14 = this.f۴۸۶۶k;
                        int iH2 = r14.h();
                        r13.Z(122869918);
                        boolean zG2 = r13.g(r14);
                        Object objP2 = r13.P();
                        if (zG2 || objP2 == x3) {
                            objP2 = new A(r14, 9);
                            r13.j0(objP2);
                        }
                        r13.r(false);
                        p۰۰۰a.a.C(listS2, iH2, (p۰۴۱l2.c) objP2, null, r13, 0);
                        r13.Z(122872545);
                        if (J1.E.f۴۰۷۷n.get(r14.h()) == J1.E.f۴۰۷۵l) {
                            InterfaceC۰۱۸۲d0 r15 = this.f۴۸۶۷l;
                            String str = (String) r15.getValue();
                            r13.Z(122878527);
                            boolean zG3 = r13.g(r15);
                            Object objP3 = r13.P();
                            if (zG3 || objP3 == x3) {
                                objP3 = new C۰۳۷۹l(19, r15);
                                r13.j0(objP3);
                            }
                            r13.r(false);
                            p۰۰۰a.a.v(str, (p۰۴۱l2.c) objP3, p۰۶۸u.k.l(R.string.aether_tor_bridge_lines, r13), false, false, false, 3, r13, 1769472, 24);
                            p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.aether_tor_bridge_lines_hint, r13), r13, 0);
                        }
                        r13.r(false);
                        p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.aether_tor_relays, r13), r13, 0);
                        List listS3 = Z1.o.S(p۰۶۸u.k.l(R.string.aether_relays_auto, r13), p۰۶۸u.k.l(R.string.aether_relays_only, r13), p۰۶۸u.k.l(R.string.aether_relays_off, r13));
                        C۰۱۹۲i0 r16 = this.f۴۸۶۸m;
                        int iH3 = r16.h();
                        r13.Z(122904509);
                        boolean zG4 = r13.g(r16);
                        Object objP4 = r13.P();
                        if (zG4 || objP4 == x3) {
                            objP4 = new A(r16, 10);
                            r13.j0(objP4);
                        }
                        r13.r(false);
                        p۰۰۰a.a.C(listS3, iH3, (p۰۴۱l2.c) objP4, null, r13, 0);
                    }
                }
                break;
            default:
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r3.F()) {
                    r3.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1333797103, new G(this.f۴۸۶۴i, this.f۴۸۶۵j, this.f۴۸۶۶k, this.f۴۸۶۷l, this.f۴۸۶۸m, 0), r3), r3, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
