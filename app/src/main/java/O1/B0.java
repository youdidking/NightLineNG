package O1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import I1.C۰۲۹۰m1;
import I1.C۰۳۲۳z;
import com.youdidking.nightlineng.R;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class B0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۷۴۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۷۴۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۴۷۴۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۲۹۰m1 f۴۷۴۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۷۴۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۷۴۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۷۴۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۴۷۴۸o;

    public /* synthetic */ B0(boolean z3, p۰۴۱l2.a aVar, C۰۲۹۰m1 r3, boolean z4, boolean z5, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, int i3) {
        this.f۴۷۴۱h = i3;
        this.f۴۷۴۲i = z3;
        this.f۴۷۴۳j = aVar;
        this.f۴۷۴۴k = r3;
        this.f۴۷۴۵l = z4;
        this.f۴۷۴۶m = z5;
        this.f۴۷۴۷n = r6;
        this.f۴۷۴۸o = r7;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x026b  */
    /* JADX WARN: Code duplicated, block: B:83:0x026d  */
    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        String strL;
        long j3;
        boolean z3;
        String str;
        String str2;
        switch (this.f۴۷۴۱h) {
            case 0:
                C۰۲۰۷q r5 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue & 17) == 16 && r5.F()) {
                    r5.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.front_kicker, r5), r5, 0);
                    T.h hVar = T.b.f۶۴۵۱r;
                    T.n nVar = T.n.f۶۴۶۹b;
                    p۰۵۸r.T tA = p۰۵۸r.S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, hVar, r5, 48);
                    int i3 = r5.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r4 = r5.n();
                    T.q qVarD = T.a.d(r5, nVar);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r8 = C۰۷۷۵j.f۱۰۶۹۵b;
                    String strL2 = null;
                    if (!(r5.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r5.d0();
                    if (r5.f۲۸۰۹O) {
                        r5.m(r8);
                    } else {
                        r5.m0();
                    }
                    C۰۱۸۱d.V(r5, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r5, r4, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r5.f۲۸۰۹O || !p۰۴۵m2.j.a(r5.P(), Integer.valueOf(i3))) {
                        A.k.p(i3, r5, i3, r3);
                    }
                    C۰۱۸۱d.V(r5, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    boolean z4 = this.f۴۷۴۶m;
                    boolean z5 = this.f۴۷۴۵l;
                    boolean z6 = this.f۴۷۴۲i;
                    p۰۰۰a.a.D(z5, z4, z6, r5, 0);
                    AbstractC۰۷۴۵e.a(r5, androidx.compose.foundation.layout.c.l(10));
                    G1.d dVarA = G1.f.a(r5);
                    H.Y0 y3 = this.f۴۷۴۷n;
                    I1.D d3 = (I1.D) y3.getValue();
                    if (d3 instanceof C۰۳۲۳z) {
                        r5.Z(-1296909350);
                        strL = p۰۶۸u.k.l(R.string.status_connected, r5);
                    } else if (d3 instanceof I1.A) {
                        r5.Z(-1296906252);
                        strL = p۰۶۸u.k.l(R.string.connecting, r5);
                    } else if (d3 instanceof I1.C) {
                        r5.Z(-1296903497);
                        strL = p۰۶۸u.k.l(R.string.error_generic, r5);
                    } else {
                        r5.Z(-1296901091);
                        strL = p۰۶۸u.k.l(R.string.status_disconnected, r5);
                    }
                    r5.r(false);
                    String str3 = strL;
                    B0.J j4 = ((E.i2) r5.l(E.j2.f۱۵۳۵a)).f۱۵۱۸f;
                    I1.D d4 = (I1.D) y3.getValue();
                    if (d4 instanceof C۰۳۲۳z) {
                        j3 = dVarA.f۲۴۸۴a;
                    } else if (d4 instanceof I1.A) {
                        j3 = dVarA.f۲۴۸۸e;
                    } else {
                        j3 = d4 instanceof I1.C ? dVarA.f۲۴۸۶c : dVarA.f۲۴۹۰g;
                    }
                    E.h2.b(str3, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j4, r5, 0, 0, 65530);
                    r5.r(true);
                    if (z6) {
                        r5.Z(464564568);
                        AbstractC۰۷۴۵e.a(r5, androidx.compose.foundation.layout.c.e(nVar, 6));
                        I1.D d5 = (I1.D) y3.getValue();
                        I1.C c3 = d5 instanceof I1.C ? (I1.C) d5 : null;
                        if (c3 != null && (str2 = c3.f۳۴۱۴a) != null && (!p۰۷۱u2.g.H(str2))) {
                            strL2 = str2;
                        }
                        r5.Z(292091579);
                        if (strL2 == null) {
                            strL2 = p۰۶۸u.k.l(R.string.error_next_step, r5);
                        }
                        r5.r(false);
                        p۰۰۰a.a.d(strL2, r5, 0);
                        p۰۰۰a.a.B(p۰۶۸u.k.l(R.string.view_logs, r5), this.f۴۷۴۳j, androidx.compose.foundation.layout.c.c(nVar, 1.0f), r5, 384, 0);
                        AbstractC۰۷۴۵e.a(r5, androidx.compose.foundation.layout.c.e(nVar, 8));
                        z3 = false;
                    } else {
                        z3 = false;
                        r5.Z(465395771);
                        p۰۰۰a.a.d(p۰۶۸u.k.l(R.string.front_byline, r5), r5, 0);
                    }
                    r5.r(z3);
                    String strL3 = p۰۶۸u.k.l(R.string.engine_label, r5);
                    C۰۲۹۰m1 r6 = this.f۴۷۴۴k;
                    if (r6 == null) {
                        str = "—";
                    } else if (((I1.D) y3.getValue()) instanceof C۰۳۲۳z) {
                        I1.D d6 = (I1.D) y3.getValue();
                        p۰۴۵m2.j.d(d6, "null cannot be cast to non-null type com.youdidking.nightlineng.engine.ConnState.Connected");
                        int iOrdinal = ((C۰۳۲۳z) d6).f۳۹۷۶b.ordinal();
                        if (iOrdinal == 0) {
                            str = "Xray-core";
                        } else if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                throw new B1.c();
                            }
                            str = "Mihomo";
                        } else {
                            str = "sing-box";
                        }
                    } else {
                        p۰۴۱l2.c cVar = I1.E.f۳۴۳۵a;
                        int iOrdinal2 = I1.E.k(r6).ordinal();
                        if (iOrdinal2 == 0) {
                            str = "Xray-core";
                        } else if (iOrdinal2 != 1) {
                            if (iOrdinal2 != 2) {
                                throw new B1.c();
                            }
                            str = "Mihomo";
                        } else {
                            str = "sing-box";
                        }
                    }
                    p۰۰۰a.a.l(strL3, str, false, null, r5, 0, 12);
                    String strL4 = p۰۶۸u.k.l(R.string.local_proxy, r5);
                    H.Y0 y4 = this.f۴۷۴۸o;
                    p۰۰۰a.a.l(strL4, p۰۳۸l.H.d(((H1.o) y4.getValue()).f۳۱۹۸L, "SOCKS ", " · HTTP ", ((H1.o) y4.getValue()).f۳۱۹۹M), true, null, r5, 384, 8);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                C۰۲۰۷q r7 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue2 & 17) == 16 && r7.F()) {
                    r7.U();
                } else {
                    p۰۰۰a.a.t(null, false, P.b.c(1180480531, new B0(this.f۴۷۴۲i, this.f۴۷۴۳j, this.f۴۷۴۴k, this.f۴۷۴۵l, this.f۴۷۴۶m, (InterfaceC۰۱۸۲d0) this.f۴۷۴۷n, (InterfaceC۰۱۸۲d0) this.f۴۷۴۸o, 0), r7), r7, 384, 3);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
