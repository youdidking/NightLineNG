package O1;

import H.C۰۱۹۲i0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import J1.EnumC۰۳۲۶b;
import android.content.Context;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.List;
import p۰۵۸r.C۰۷۶۱v;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class F implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۸۱۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۱۹۲i0 f۴۸۱۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ EnumC۰۳۲۶b f۴۸۲۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۱۹۲i0 f۴۸۲۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۲۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۲۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۲۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۲۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۸۲۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Context f۴۸۲۷q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۴۸۲۸r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۲۹s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۳۰t;

    public /* synthetic */ F(C۰۱۹۲i0 r3, EnumC۰۳۲۶b r4, C۰۱۹۲i0 r5, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, InterfaceC۰۱۸۲d0 r8, InterfaceC۰۱۸۲d0 r9, boolean z3, Context context, InterfaceC۰۸۸۲y r10, InterfaceC۰۱۸۲d0 r11, InterfaceC۰۱۸۲d0 r12, int i3) {
        this.f۴۸۱۸h = i3;
        this.f۴۸۱۹i = r3;
        this.f۴۸۲۰j = r4;
        this.f۴۸۲۱k = r5;
        this.f۴۸۲۲l = r6;
        this.f۴۸۲۳m = r7;
        this.f۴۸۲۴n = r8;
        this.f۴۸۲۵o = r9;
        this.f۴۸۲۶p = z3;
        this.f۴۸۲۷q = context;
        this.f۴۸۲۸r = r10;
        this.f۴۸۲۹s = r11;
        this.f۴۸۳۰t = r12;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f۴۸۱۸h) {
            case 0:
                C۰۲۰۷q r12 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r12.F()) {
                    r12.U();
                } else {
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.aether_position, r12), r12, 0);
                    List listS = Z1.o.S(p۰۶۸u.k.l(R.string.aether_carrier_off, r12), p۰۶۸u.k.l(R.string.aether_carrier_chain, r12), p۰۶۸u.k.l(R.string.aether_carrier_reverse, r12), p۰۶۸u.k.l(R.string.aether_psiphon_only, r12));
                    C۰۱۹۲i0 r3 = this.f۴۸۱۹i;
                    int iH = r3.h();
                    r12.Z(122692795);
                    boolean zG = r12.g(r3);
                    Object objP = r12.P();
                    Object obj4 = C۰۱۹۹m.f۲۷۷۱a;
                    if (zG || objP == obj4) {
                        objP = new A(r3, 6);
                        r12.j0(objP);
                    }
                    r12.r(false);
                    p۰۰۰a.a.C(listS, iH, (p۰۴۱l2.c) objP, null, r12, 0);
                    if (this.f۴۸۲۰j != EnumC۰۳۲۶b.f۴۱۱۷j) {
                        p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.aether_psiphon_mode, r12), r12, 0);
                        List listS2 = Z1.o.S(p۰۶۸u.k.l(R.string.aether_mode_auto, r12), p۰۶۸u.k.l(R.string.aether_mode_cdn, r12), p۰۶۸u.k.l(R.string.aether_mode_direct, r12));
                        C۰۱۹۲i0 r4 = this.f۴۸۲۱k;
                        int iH2 = r4.h();
                        r12.Z(122711199);
                        boolean zG2 = r12.g(r4);
                        Object objP2 = r12.P();
                        if (zG2 || objP2 == obj4) {
                            objP2 = new A(r4, 7);
                            r12.j0(objP2);
                        }
                        r12.r(false);
                        p۰۰۰a.a.C(listS2, iH2, (p۰۴۱l2.c) objP2, null, r12, 0);
                        r12.Z(122714900);
                        if (J1.z.f۴۲۴۴m.get(r4.h()) != J1.z.f۴۲۴۲k) {
                            p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.aether_cdn_sets, r12), r12, 0);
                            F2.n nVar = J1.y.f۴۲۳۶i;
                            InterfaceC۰۱۸۲d0 r10 = this.f۴۸۲۹s;
                            String str = (String) r10.getValue();
                            nVar.getClass();
                            ArrayList arrayListT = F2.n.t(str);
                            r12.Z(122723089);
                            for (J1.y yVar : J1.y.f۴۲۳۸k) {
                                String str2 = yVar.f۴۲۳۹h;
                                boolean zContains = arrayListT.contains(yVar);
                                r12.Z(1515477573);
                                boolean zI = r12.i(arrayListT) | r12.g(yVar) | r12.g(r10);
                                Object objP3 = r12.P();
                                if (zI || objP3 == obj4) {
                                    objP3 = new I1.N1(arrayListT, yVar, r10, 3);
                                    r12.j0(objP3);
                                }
                                r12.r(false);
                                p۰۰۰a.a.G(str2, zContains, (p۰۴۱l2.c) objP3, null, false, r12, 0, 24);
                            }
                            r12.r(false);
                            InterfaceC۰۱۸۲d0 r5 = this.f۴۸۲۲l;
                            String str3 = (String) r5.getValue();
                            r12.Z(122746231);
                            boolean zG3 = r12.g(r5);
                            Object objP4 = r12.P();
                            if (zG3 || objP4 == obj4) {
                                objP4 = new C۰۳۷۹l(15, r5);
                                r12.j0(objP4);
                            }
                            r12.r(false);
                            p۰۰۰a.a.v(str3, (p۰۴۱l2.c) objP4, p۰۶۸u.k.l(R.string.aether_cdn_ips, r12), false, false, false, 2, r12, 1769472, 24);
                            p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.aether_cdn_ips_hint, r12), r12, 0);
                            InterfaceC۰۱۸۲d0 r6 = this.f۴۸۲۳m;
                            String str4 = (String) r6.getValue();
                            r12.Z(122759383);
                            boolean zG4 = r12.g(r6);
                            Object objP5 = r12.P();
                            if (zG4 || objP5 == obj4) {
                                objP5 = new C۰۳۷۹l(16, r6);
                                r12.j0(objP5);
                            }
                            r12.r(false);
                            p۰۰۰a.a.v(str4, (p۰۴۱l2.c) objP5, p۰۶۸u.k.l(R.string.aether_cdn_sni, r12), false, false, false, 0, r12, 0, 120);
                        }
                        r12.r(false);
                        InterfaceC۰۱۸۲d0 r7 = this.f۴۸۲۴n;
                        String str5 = (String) r7.getValue();
                        r12.Z(122767511);
                        boolean zG5 = r12.g(r7);
                        Object objP6 = r12.P();
                        if (zG5 || objP6 == obj4) {
                            objP6 = new C۰۳۷۹l(17, r7);
                            r12.j0(objP6);
                        }
                        r12.r(false);
                        p۰۰۰a.a.v(str5, (p۰۴۱l2.c) objP6, p۰۶۸u.k.l(R.string.aether_region, r12), false, false, false, 0, r12, 0, 120);
                        String strL = p۰۶۸u.k.l(R.string.aether_region_hint, r12);
                        InterfaceC۰۱۸۲d0 r8 = this.f۴۸۳۰t;
                        p۰۰۰a.a.d(strL + (((List) r8.getValue()).isEmpty() ^ true ? " ".concat(Z1.n.k0(Z1.n.v0(16, (List) r8.getValue()), " ", null, null, null, 62)) : ""), r12, 0);
                        String strL2 = p۰۶۸u.k.l(R.string.aether_bundled_list, r12);
                        InterfaceC۰۱۸۲d0 r9 = this.f۴۸۲۵o;
                        boolean zBooleanValue = ((Boolean) r9.getValue()).booleanValue();
                        r12.Z(122788444);
                        boolean zG6 = r12.g(r9);
                        Object objP7 = r12.P();
                        if (zG6 || objP7 == obj4) {
                            objP7 = new C۰۳۷۹l(18, r9);
                            r12.j0(objP7);
                        }
                        r12.r(false);
                        p۰۰۰a.a.G(strL2, zBooleanValue, (p۰۴۱l2.c) objP7, null, false, r12, 0, 24);
                        String strF = A.k.f(T.n.f۶۴۶۹b, 8, r12, R.string.aether_clear_psiphon, r12);
                        r12.Z(122797122);
                        boolean z3 = this.f۴۸۲۶p;
                        boolean zH = r12.h(z3);
                        Object obj5 = this.f۴۸۲۷q;
                        boolean zI2 = zH | r12.i(obj5);
                        Object obj6 = this.f۴۸۲۸r;
                        boolean zI3 = zI2 | r12.i(obj6);
                        Object objP8 = r12.P();
                        if (zI3 || objP8 == obj4) {
                            objP8 = new C(0, obj5, obj6, z3);
                            r12.j0(objP8);
                        }
                        r12.r(false);
                        p۰۰۰a.a.B(strF, (p۰۴۱l2.a) objP8, null, r12, 0, 4);
                    }
                }
                break;
            default:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r11.F()) {
                    r11.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(-1236561871, new F(this.f۴۸۱۹i, this.f۴۸۲۰j, this.f۴۸۲۱k, this.f۴۸۲۲l, this.f۴۸۲۳m, this.f۴۸۲۴n, this.f۴۸۲۵o, this.f۴۸۲۶p, this.f۴۸۲۷q, this.f۴۸۲۸r, this.f۴۸۲۹s, this.f۴۸۳۰t, 0), r11), r11, 384, 3);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
