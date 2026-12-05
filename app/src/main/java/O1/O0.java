package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import I1.C۰۲۶۵e0;
import I1.EnumC۰۲۶۸f0;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.youdidking.nightlineng.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class O0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۰۳۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۲۶۵e0 f۵۰۳۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f۵۰۴۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۵۰۴۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۴۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۴۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۵۰۴۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Map f۵۰۴۵o;

    public /* synthetic */ O0(C۰۲۶۵e0 r3, List list, int i3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, Map map, int i4) {
        this.f۵۰۳۸h = i4;
        this.f۵۰۳۹i = r3;
        this.f۵۰۴۰j = list;
        this.f۵۰۴۱k = i3;
        this.f۵۰۴۲l = r4;
        this.f۵۰۴۳m = r5;
        this.f۵۰۴۴n = r6;
        this.f۵۰۴۵o = map;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        T.n nVar;
        switch (this.f۵۰۳۸h) {
            case 0:
                C۰۲۰۷q r15 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r15.F()) {
                    r15.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.masque_settings, r15), r15, 0);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.masque_transport, r15), r15, 0);
                    List listS = Z1.o.S("H3", "H2");
                    C۰۲۶۵e0 r3 = this.f۵۰۳۹i;
                    int i3 = r3.f۳۶۹۶a == EnumC۰۲۶۸f0.f۳۷۰۸h ? 0 : 1;
                    r15.Z(-1998413369);
                    Object objP = r15.P();
                    H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                    if (objP == x3) {
                        objP = new M0(0);
                        r15.j0(objP);
                    }
                    r15.r(false);
                    p۰۰۰a.a.C(listS, i3, (p۰۴۱l2.c) objP, null, r15, 390);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.masque_endpoint, r15), r15, 0);
                    r15.Z(-1998404668);
                    for (Y1.g gVar : this.f۵۰۴۰j) {
                        I1.U u3 = (I1.U) gVar.f۶۷۶۱h;
                        Y1.g gVar2 = (Y1.g) gVar.f۶۷۶۲i;
                        String str = (String) gVar2.f۶۷۶۱h;
                        String str2 = (String) gVar2.f۶۷۶۲i;
                        boolean z3 = r3.f۳۶۹۷b == u3;
                        r15.Z(-596515904);
                        boolean zG = r15.g(u3);
                        Object objP2 = r15.P();
                        if (zG || objP2 == x3) {
                            objP2 = new E1.p(2, u3);
                            r15.j0(objP2);
                        }
                        r15.r(false);
                        p۰۰۰a.a.p(str, str2, z3, (p۰۴۱l2.a) objP2, r15, 0);
                    }
                    r15.r(false);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.masque_port, r15), r15, 0);
                    List listSubList = I1.S.f۳۵۸۱a.subList(0, 4);
                    ArrayList arrayList = new ArrayList(Z1.p.W(listSubList));
                    Iterator it = listSubList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                    }
                    int i4 = this.f۵۰۴۱k;
                    int i5 = (i4 < 0 || i4 >= 4) ? -1 : i4;
                    r15.Z(-1998384973);
                    Object objP3 = r15.P();
                    if (objP3 == x3) {
                        objP3 = new M0(3);
                        r15.j0(objP3);
                    }
                    r15.r(false);
                    p۰۰۰a.a.C(arrayList, i5, (p۰۴۱l2.c) objP3, null, r15, 384);
                    T.n nVar2 = T.n.f۶۴۶۹b;
                    float f3 = 6;
                    AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar2, f3));
                    List listSubList2 = I1.S.f۳۵۸۱a.subList(4, 7);
                    ArrayList arrayList2 = new ArrayList(Z1.p.W(listSubList2));
                    Iterator it2 = listSubList2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(String.valueOf(((Number) it2.next()).intValue()));
                    }
                    ArrayList arrayListR0 = Z1.n.r0(arrayList2, p۰۶۸u.k.l(R.string.masque_port_all, r15));
                    int i6 = r3.f۳۶۹۸c == -1 ? 3 : (4 > i4 || i4 >= 7) ? -1 : i4 - 4;
                    r15.Z(-1998368347);
                    Object objP4 = r15.P();
                    if (objP4 == x3) {
                        objP4 = new M0(4);
                        r15.j0(objP4);
                    }
                    r15.r(false);
                    p۰۰۰a.a.C(arrayListR0, i6, (p۰۴۱l2.c) objP4, null, r15, 384);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.masque_sni, r15), r15, 0);
                    T.h hVar = T.b.f۶۴۵۱r;
                    p۰۵۸r.T tA = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, hVar, r15, 48);
                    int i7 = r15.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r6 = r15.n();
                    T.q qVarD = T.a.d(r15, nVar2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r8 = C۰۷۷۵j.f۱۰۶۹۵b;
                    boolean z4 = r15.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
                    if (!z4) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r15.d0();
                    if (r15.f۲۸۰۹O) {
                        r15.m(r8);
                    } else {
                        r15.m0();
                    }
                    C۰۱۸۱d.V(r15, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r15, r6, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r4 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r15.f۲۸۰۹O || !p۰۴۵m2.j.a(r15.P(), Integer.valueOf(i7))) {
                        A.k.p(i7, r15, i7, r4);
                    }
                    C۰۱۸۱d.V(r15, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    B0.J j3 = G1.l.f۲۵۱۶c;
                    long j4 = ((E.r) r15.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    E.h2.b(r3.f۳۶۹۹d, new LayoutWeightElement(X.k.p(1.0f, Float.MAX_VALUE), true), j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j3, r15, 0, 0, 65528);
                    String strL = p۰۶۸u.k.l(R.string.masque_change, r15);
                    r15.Z(-596464331);
                    InterfaceC۰۱۸۲d0 r9 = this.f۵۰۴۴n;
                    boolean zG2 = r15.g(r9);
                    Object objP5 = r15.P();
                    if (zG2 || objP5 == x3) {
                        objP5 = new N0(0, r9);
                        r15.j0(objP5);
                    }
                    r15.r(false);
                    p۰۰۰a.a.B(strL, (p۰۴۱l2.a) objP5, null, r15, 0, 4);
                    r15.r(true);
                    r15.Z(-1998341052);
                    if (((Boolean) r9.getValue()).booleanValue()) {
                        nVar = nVar2;
                        AbstractC۰۷۴۵e.a(r15, androidx.compose.foundation.layout.c.e(nVar, f3));
                        for (String str3 : I1.S.f۳۵۸۲b) {
                            boolean zA = p۰۴۵m2.j.a(r3.f۳۶۹۹d, str3);
                            r15.Z(-596450392);
                            boolean zG3 = r15.g(str3) | r15.g(r9);
                            Object objP6 = r15.P();
                            if (zG3 || objP6 == x3) {
                                objP6 = new M1.k(str3, 3, r9);
                                r15.j0(objP6);
                            }
                            r15.r(false);
                            p۰۰۰a.a.p(str3, null, zA, (p۰۴۱l2.a) objP6, r15, 48);
                        }
                    } else {
                        nVar = nVar2;
                    }
                    r15.r(false);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.masque_dns, r15), r15, 0);
                    r15.Z(-1998320026);
                    I1.T[] tArrValues = I1.T.values();
                    int length = tArrValues.length;
                    for (int i8 = 0; i8 < length; i8++) {
                        I1.T t3 = tArrValues[i8];
                        String str4 = (String) Z1.D.Q(t3, this.f۵۰۴۵o);
                        String strK0 = Z1.n.k0(t3.f۳۵۹۴h, ", ", null, null, null, 62);
                        boolean z5 = r3.f۳۷۰۰e == t3;
                        r15.Z(-596431231);
                        boolean zG4 = r15.g(t3);
                        Object objP7 = r15.P();
                        if (zG4 || objP7 == x3) {
                            objP7 = new E1.p(3, t3);
                            r15.j0(objP7);
                        }
                        r15.r(false);
                        p۰۰۰a.a.p(str4, strK0, z5, (p۰۴۱l2.a) objP7, r15, 0);
                    }
                    r15.r(false);
                    String strL2 = p۰۶۸u.k.l(R.string.masque_tunnel_ipv6, r15);
                    r15.Z(-1998302801);
                    Object objP8 = r15.P();
                    if (objP8 == x3) {
                        objP8 = new M0(5);
                        r15.j0(objP8);
                    }
                    r15.r(false);
                    p۰۰۰a.a.G(strL2, r3.f۳۷۰۱f, (p۰۴۱l2.c) objP8, p۰۶۸u.k.l(R.string.masque_tunnel_ipv6_note, r15), false, r15, 384, 16);
                    InterfaceC۰۱۸۲d0 r5 = this.f۵۰۴۲l;
                    String str5 = (String) r5.getValue();
                    r15.Z(-1998294565);
                    boolean zG5 = r15.g(r5);
                    Object objP9 = r15.P();
                    if (zG5 || objP9 == x3) {
                        objP9 = new M(4, r5);
                        r15.j0(objP9);
                    }
                    r15.r(false);
                    T.n nVar3 = nVar;
                    p۰۰۰a.a.v(str5, (p۰۴۱l2.c) objP9, p۰۶۸u.k.l(R.string.masque_mtu, r15), false, false, false, 0, r15, 0, 120);
                    InterfaceC۰۱۸۲d0 r7 = this.f۵۰۴۳m;
                    String str6 = (String) r7.getValue();
                    r15.Z(-1998283186);
                    boolean zG6 = r15.g(r7);
                    Object objP10 = r15.P();
                    if (zG6 || objP10 == x3) {
                        objP10 = new M(5, r7);
                        r15.j0(objP10);
                    }
                    r15.r(false);
                    p۰۰۰a.a.v(str6, (p۰۴۱l2.c) objP10, p۰۶۸u.k.l(R.string.masque_keepalive, r15), false, false, false, 0, r15, 0, 120);
                    p۰۰۰a.a.i(p۰۶۸u.k.l(R.string.masque_node_count, r15), r15, 0);
                    p۰۵۸r.T tA2 = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, hVar, r15, 48);
                    int i9 = r15.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r10 = r15.n();
                    T.q qVarD2 = T.a.d(r15, nVar3);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r11 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!z4) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r15.d0();
                    if (r15.f۲۸۰۹O) {
                        r15.m(r11);
                    } else {
                        r15.m0();
                    }
                    C۰۱۸۱d.V(r15, tA2, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r15, r10, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r12 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r15.f۲۸۰۹O || !p۰۴۵m2.j.a(r15.P(), Integer.valueOf(i9))) {
                        A.k.p(i9, r15, i9, r12);
                    }
                    C۰۱۸۱d.V(r15, qVarD2, C۰۷۷۵j.f۱۰۶۹۶c);
                    r15.Z(-596386478);
                    Object objP11 = r15.P();
                    if (objP11 == x3) {
                        objP11 = new G1.e(25);
                        r15.j0(objP11);
                    }
                    r15.r(false);
                    p۰۰۰a.a.B("−", (p۰۴۱l2.a) objP11, null, r15, 54, 4);
                    E.h2.b(String.valueOf(r3.f۳۷۰۴i), androidx.compose.foundation.layout.a.i(nVar3, 16, 0.0f, 2), ((E.r) r15.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r15.l(E.j2.f۱۵۳۵a)).f۱۵۲۰h, r15, 48, 0, 65528);
                    r15.Z(-596368334);
                    Object objP12 = r15.P();
                    if (objP12 == x3) {
                        objP12 = new G1.e(26);
                        r15.j0(objP12);
                    }
                    r15.r(false);
                    p۰۰۰a.a.B("+", (p۰۴۱l2.a) objP12, null, r15, 54, 4);
                    r15.r(true);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                C۰۲۰۷q r13 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r13.F()) {
                    r13.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1448012782, new O0(this.f۵۰۳۹i, this.f۵۰۴۰j, this.f۵۰۴۱k, this.f۵۰۴۲l, this.f۵۰۴۳m, this.f۵۰۴۴n, this.f۵۰۴۵o, 0), r13), r13, 384, 3);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
