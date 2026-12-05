package O1;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import I1.C۰۲۹۰m1;
import android.content.Context;
import androidx.compose.ui.ZIndexElement;
import java.util.List;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;

/* JADX INFO: loaded from: classes.dex */
public final class G1 extends p۰۴۵m2.k implements p۰۴۱l2.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۴۸۷۵i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f۴۸۷۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۴۸۷۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۴۸۷۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۴۸۷۹m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۴۸۸۰n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۴۸۸۱o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f۴۸۸۲p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f۴۸۸۳q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f۴۸۸۴r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f۴۸۸۵s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f۴۸۸۶t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۸۸۷u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G1(List list, String str, InterfaceC۰۱۸۲d0 r4, p۰۴۱l2.a aVar, p۰۴۱l2.a aVar2, InterfaceC۰۸۱۹f0 r7, String str2, String str3, InterfaceC۰۱۸۲d0 r10, Context context, InterfaceC۰۱۸۲d0 r12, InterfaceC۰۱۸۲d0 r13) {
        super(4);
        this.f۴۸۷۶j = list;
        this.f۴۸۷۷k = str;
        this.f۴۸۸۰n = r4;
        this.f۴۸۷۸l = aVar;
        this.f۴۸۸۱o = aVar2;
        this.f۴۸۸۲p = r7;
        this.f۴۸۸۳q = str2;
        this.f۴۸۸۴r = str3;
        this.f۴۸۸۵s = r10;
        this.f۴۸۸۶t = context;
        this.f۴۸۸۷u = r12;
        this.f۴۸۷۹m = r13;
    }

    @Override // p۰۴۱l2.g
    public final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        int i3;
        int i4;
        switch (this.f۴۸۷۵i) {
            case 0:
                p۰۶۱s.c cVar = (p۰۶۱s.c) obj;
                int iIntValue = ((Number) obj2).intValue();
                C۰۲۰۷q r15 = (C۰۲۰۷q) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i3 = (r15.g(cVar) ? 4 : 2) | iIntValue2;
                } else {
                    i3 = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i3 |= r15.e(iIntValue) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && r15.F()) {
                    r15.U();
                } else {
                    C۰۲۹۰m1 r3 = (C۰۲۹۰m1) this.f۴۸۷۶j.get(iIntValue);
                    r15.Z(1700429314);
                    boolean zA = p۰۴۵m2.j.a((String) this.f۴۸۷۹m.getValue(), r3.f۳۷۸۹a);
                    String str = this.f۴۸۷۷k;
                    String str2 = r3.f۳۷۸۹a;
                    boolean zA2 = p۰۴۵m2.j.a(str2, str);
                    r15.Z(-1469164279);
                    p۰۴۱l2.c cVar2 = (p۰۴۱l2.c) this.f۴۸۸۱o;
                    boolean zG = r15.g(cVar2) | r15.g(r3);
                    Object objP = r15.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (zG || objP == x3) {
                        objP = new C۰۴۳۰z1(cVar2, r3, 0);
                        r15.j0(objP);
                    }
                    p۰۴۱l2.a aVar = (p۰۴۱l2.a) objP;
                    r15.r(false);
                    r15.Z(-1469162777);
                    p۰۴۱l2.c cVar3 = (p۰۴۱l2.c) this.f۴۸۸۲p;
                    boolean zG2 = r15.g(cVar3) | r15.g(r3);
                    Object objP2 = r15.P();
                    if (zG2 || objP2 == x3) {
                        objP2 = new C۰۴۳۰z1(cVar3, r3, 1);
                        r15.j0(objP2);
                    }
                    p۰۴۱l2.a aVar2 = (p۰۴۱l2.a) objP2;
                    r15.r(false);
                    r15.Z(-1469161304);
                    p۰۴۱l2.c cVar4 = (p۰۴۱l2.c) this.f۴۸۸۳q;
                    boolean zG3 = r15.g(cVar4) | r15.g(r3);
                    Object objP3 = r15.P();
                    if (zG3 || objP3 == x3) {
                        objP3 = new C۰۴۳۰z1(cVar4, r3, 2);
                        r15.j0(objP3);
                    }
                    p۰۴۱l2.a aVar3 = (p۰۴۱l2.a) objP3;
                    r15.r(false);
                    r15.Z(-1469159767);
                    p۰۴۱l2.c cVar5 = (p۰۴۱l2.c) this.f۴۸۸۴r;
                    boolean zG4 = r15.g(cVar5) | r15.g(r3);
                    Object objP4 = r15.P();
                    if (zG4 || objP4 == x3) {
                        objP4 = new C۰۴۳۰z1(cVar5, r3, 3);
                        r15.j0(objP4);
                    }
                    p۰۴۱l2.a aVar4 = (p۰۴۱l2.a) objP4;
                    r15.r(false);
                    T.n nVar = T.n.f۶۴۶۹b;
                    ZIndexElement zIndexElement = new ZIndexElement(zA ? 1.0f : 0.0f);
                    r15.Z(-1469153547);
                    boolean zH = r15.h(zA);
                    Object objP5 = r15.P();
                    if (zH || objP5 == x3) {
                        objP5 = new C۰۳۵۴e2(2, (InterfaceC۰۱۸۲d0) this.f۴۸۸۶t, zA);
                        r15.j0(objP5);
                    }
                    r15.r(false);
                    T.q qVarD = androidx.compose.foundation.layout.a.d(zIndexElement, (p۰۴۱l2.c) objP5);
                    r15.Z(-1469147724);
                    boolean zG5 = r15.g(r3) | r15.g((p۰۶۱s.v) this.f۴۸۸۵s);
                    Object objP6 = r15.P();
                    if (zG5 || objP6 == x3) {
                        E1 e3 = new E1(r3, this.f۴۸۷۹m, (InterfaceC۰۱۸۲d0) this.f۴۸۸۶t, (InterfaceC۰۱۸۲d0) this.f۴۸۸۷u, (p۰۶۱s.v) this.f۴۸۸۵s, null);
                        r15.j0(e3);
                        objP6 = e3;
                    }
                    r15.r(false);
                    p۰۳۶k0.c.o(r3, zA2, (I1.D) this.f۴۸۸۰n, aVar, aVar2, aVar3, aVar4, this.f۴۸۷۸l, p۰۴۳m0.w.a(qVarD, str2, (p۰۴۱l2.e) objP6), r15, 0, 0);
                    AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar, 10));
                    r15.r(false);
                }
                break;
            default:
                p۰۶۱s.c cVar6 = (p۰۶۱s.c) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                C۰۲۰۷q r16 = (C۰۲۰۷q) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i4 = (r16.g(cVar6) ? 4 : 2) | iIntValue4;
                } else {
                    i4 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i4 |= r16.e(iIntValue3) ? 32 : 16;
                }
                if ((i4 & 147) == 146 && r16.F()) {
                    r16.U();
                } else {
                    C۰۲۹۰m1 r4 = (C۰۲۹۰m1) this.f۴۸۷۶j.get(iIntValue3);
                    r16.Z(-1490502736);
                    boolean zA3 = p۰۴۵m2.j.a(r4.f۳۷۸۹a, this.f۴۸۷۷k);
                    I1.D d3 = (I1.D) this.f۴۸۸۷u.getValue();
                    r16.Z(506114311);
                    H.Y0 y3 = (H.Y0) this.f۴۸۸۰n;
                    boolean zG6 = r16.g(y3) | r16.g(r4);
                    Object objP7 = r16.P();
                    H.X x4 = C۰۱۹۹m.f۲۷۷۱a;
                    if (zG6 || objP7 == x4) {
                        objP7 = new C1(y3, r4, 1);
                        r16.j0(objP7);
                    }
                    p۰۴۱l2.a aVar5 = (p۰۴۱l2.a) objP7;
                    r16.r(false);
                    r16.Z(506121440);
                    p۰۴۱l2.a aVar6 = this.f۴۸۷۸l;
                    boolean zG7 = r16.g(aVar6);
                    p۰۴۱l2.a aVar7 = (p۰۴۱l2.a) this.f۴۸۸۱o;
                    boolean zG8 = zG7 | r16.g(aVar7) | r16.g(r4);
                    Object objP8 = r16.P();
                    if (zG8 || objP8 == x4) {
                        objP8 = new B1(r4, aVar6, aVar7, 1);
                        r16.j0(objP8);
                    }
                    p۰۴۱l2.a aVar8 = (p۰۴۱l2.a) objP8;
                    r16.r(false);
                    r16.Z(506123865);
                    boolean zG9 = r16.g(r4);
                    InterfaceC۰۸۱۹f0 r9 = (InterfaceC۰۸۱۹f0) this.f۴۸۸۲p;
                    boolean zI = zG9 | r16.i(r9);
                    String str3 = (String) this.f۴۸۸۳q;
                    boolean zG10 = zI | r16.g(str3);
                    String str4 = (String) this.f۴۸۸۴r;
                    boolean zG11 = zG10 | r16.g(str4);
                    Object objP9 = r16.P();
                    if (zG11 || objP9 == x4) {
                        objP9 = new N1(r4, r9, str3, str4);
                        r16.j0(objP9);
                    }
                    p۰۴۱l2.a aVar9 = (p۰۴۱l2.a) objP9;
                    r16.r(false);
                    r16.Z(506139555);
                    H.Y0 y4 = (H.Y0) this.f۴۸۸۵s;
                    boolean zG12 = r16.g(y4) | r16.g(r4);
                    Object objP10 = r16.P();
                    if (zG12 || objP10 == x4) {
                        objP10 = new B1(r4, y4, this.f۴۸۷۹m);
                        r16.j0(objP10);
                    }
                    p۰۴۱l2.a aVar10 = (p۰۴۱l2.a) objP10;
                    r16.r(false);
                    r16.Z(506141900);
                    Context context = (Context) this.f۴۸۸۶t;
                    boolean zI2 = r16.i(context);
                    Object objP11 = r16.P();
                    if (zI2 || objP11 == x4) {
                        objP11 = new O1(context);
                        r16.j0(objP11);
                    }
                    r16.r(false);
                    p۰۳۶k0.c.o(r4, zA3, d3, aVar5, aVar8, aVar9, aVar10, (p۰۴۱l2.a) objP11, null, r16, 0, 256);
                    AbstractC۰۷۴۵e.a(r16, androidx.compose.foundation.layout.c.e(T.n.f۶۴۶۹b, 10));
                    r16.r(false);
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G1(List list, String str, I1.D d3, p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2, p۰۴۱l2.c cVar3, p۰۴۱l2.c cVar4, p۰۴۱l2.a aVar, p۰۶۱s.v vVar, InterfaceC۰۱۸۲d0 r11, InterfaceC۰۱۸۲d0 r12, InterfaceC۰۱۸۲d0 r13) {
        super(4);
        this.f۴۸۷۶j = list;
        this.f۴۸۷۷k = str;
        this.f۴۸۸۰n = d3;
        this.f۴۸۸۱o = cVar;
        this.f۴۸۸۲p = cVar2;
        this.f۴۸۸۳q = cVar3;
        this.f۴۸۸۴r = cVar4;
        this.f۴۸۷۸l = aVar;
        this.f۴۸۸۵s = vVar;
        this.f۴۸۷۹m = r11;
        this.f۴۸۸۶t = r12;
        this.f۴۸۸۷u = r13;
    }
}
