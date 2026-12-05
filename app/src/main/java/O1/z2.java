package O1;

import E.AbstractC۰۱۱۷t;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import com.youdidking.nightlineng.R;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class z2 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۰۹۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۰۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۰۹۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۶۰۹۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f۶۰۹۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f۶۰۹۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۶۰۹۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f۶۱۰۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f۶۱۰۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f۶۱۰۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۱۰۳r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۱۸۲d0 f۶۱۰۴s;

    public z2(B2.e eVar, InterfaceC۰۱۸۲d0 r3, InterfaceC۰۱۸۲d0 r4, InterfaceC۰۱۸۲d0 r5, InterfaceC۰۱۸۲d0 r6, InterfaceC۰۱۸۲d0 r7, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f۶۰۹۳h = r3;
        this.f۶۰۹۴i = r4;
        this.f۶۰۹۵j = r5;
        this.f۶۰۹۶k = str;
        this.f۶۰۹۷l = str2;
        this.f۶۰۹۸m = str3;
        this.f۶۰۹۹n = eVar;
        this.f۶۱۰۰o = str4;
        this.f۶۱۰۱p = str5;
        this.f۶۱۰۲q = str6;
        this.f۶۱۰۳r = r6;
        this.f۶۱۰۴s = r7;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        H.X x3;
        C۰۲۰۷q r3;
        boolean z3;
        boolean z4;
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj2;
        int iIntValue = ((Number) obj3).intValue();
        p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperDialog");
        if ((iIntValue & 17) == 16 && r4.F()) {
            r4.U();
        } else {
            String strL = p۰۶۸u.k.l(R.string.add_subscription, r4);
            H.Z0 z5 = E.j2.f۱۵۳۵a;
            E.h2.b(strL, null, ((E.r) r4.l(AbstractC۰۱۱۷t.f۱۷۱۰a)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r4.l(z5)).f۱۵۲۰h, r4, 0, 0, 65530);
            T.n nVar = T.n.f۶۴۶۹b;
            float f3 = 10;
            AbstractC۰۷۴۵e.a(r4, androidx.compose.foundation.layout.c.e(nVar, f3));
            InterfaceC۰۱۸۲d0 r5 = this.f۶۰۹۳h;
            String str = (String) r5.getValue();
            r4.Z(509914659);
            Object objP = r4.P();
            H.X x4 = C۰۱۹۹m.f۲۷۷۱a;
            if (objP == x4) {
                objP = new Z1(5, r5);
                r4.j0(objP);
            }
            r4.r(false);
            p۰۰۰a.a.v(str, (p۰۴۱l2.c) objP, p۰۶۸u.k.l(R.string.sub_name_label, r4), false, false, false, 0, r4, 3120, 112);
            float f4 = 8;
            AbstractC۰۷۴۵e.a(r4, androidx.compose.foundation.layout.c.e(nVar, f4));
            InterfaceC۰۱۸۲d0 r6 = this.f۶۰۹۴i;
            String str2 = (String) r6.getValue();
            r4.Z(509920371);
            Object objP2 = r4.P();
            InterfaceC۰۱۸۲d0 r10 = this.f۶۰۹۵j;
            if (objP2 == x4) {
                objP2 = new T0(r6, r10, 4);
                r4.j0(objP2);
            }
            r4.r(false);
            p۰۰۰a.a.v(str2, (p۰۴۱l2.c) objP2, p۰۶۸u.k.l(R.string.sub_url_label, r4), false, false, false, 0, r4, 48, 120);
            String str3 = (String) r10.getValue();
            r4.Z(509923831);
            if (str3 == null) {
                x3 = x4;
                r3 = r4;
                z3 = false;
            } else {
                AbstractC۰۷۴۵e.a(r4, androidx.compose.foundation.layout.c.e(nVar, 6));
                x3 = x4;
                E.h2.b(str3, null, G1.f.a(r4).f۲۴۸۶c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((E.i2) r4.l(z5)).f۱۵۲۴l, r4, 0, 0, 65530);
                r3 = r4;
                z3 = false;
            }
            r3.r(z3);
            AbstractC۰۷۴۵e.a(r3, androidx.compose.foundation.layout.c.e(nVar, f3));
            C۰۷۴۴d r7 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
            p۰۵۸r.T tA = p۰۵۸r.S.a(new C۰۷۴۹i(f4), T.b.f۶۴۵۰q, r3, 6);
            int i3 = r3.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r8 = r3.n();
            T.q qVarD = T.a.d(r3, nVar);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r9 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r3.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r3.d0();
            if (r3.f۲۸۰۹O) {
                r3.m(r9);
            } else {
                r3.m0();
            }
            C۰۱۸۱d.V(r3, tA, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r3, r8, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r11 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r3, i3, r11);
            }
            C۰۱۸۱d.V(r3, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            p۰۵۸r.U u3 = p۰۵۸r.U.f۱۰۱۷۲a;
            String strL2 = p۰۶۸u.k.l(R.string.cancel_word, r3);
            r3.Z(271806885);
            Object objP3 = r3.P();
            final InterfaceC۰۱۸۲d0 r15 = this.f۶۱۰۳r;
            H.X x5 = x3;
            if (objP3 == x5) {
                objP3 = new N0(19, r15);
                r3.j0(objP3);
            }
            r3.r(z3);
            p۰۰۰a.a.B(strL2, (p۰۴۱l2.a) objP3, u3.a(nVar, true), r3, 48, 0);
            String strL3 = p۰۶۸u.k.l(R.string.add_word, r3);
            r3.Z(271814672);
            final String str4 = this.f۶۰۹۶k;
            boolean zG = r3.g(str4);
            final String str5 = this.f۶۰۹۷l;
            boolean zG2 = zG | r3.g(str5);
            final String str6 = this.f۶۰۹۸m;
            boolean zG3 = zG2 | r3.g(str6);
            InterfaceC۰۸۸۲y r12 = this.f۶۰۹۹n;
            boolean zI = zG3 | r3.i(r12);
            final String str7 = this.f۶۱۰۰o;
            boolean zG4 = zI | r3.g(str7);
            final String str8 = this.f۶۱۰۱p;
            boolean zG5 = zG4 | r3.g(str8);
            final String str9 = this.f۶۱۰۲q;
            boolean zG6 = zG5 | r3.g(str9);
            Object objP4 = r3.P();
            if (zG6 || objP4 == x5) {
                final InterfaceC۰۱۸۲d0 r14 = this.f۶۰۹۵j;
                final B2.e eVar = (B2.e) r12;
                final InterfaceC۰۱۸۲d0 r13 = this.f۶۰۹۴i;
                final InterfaceC۰۱۸۲d0 r16 = this.f۶۰۹۳h;
                final InterfaceC۰۱۸۲d0 r17 = this.f۶۱۰۴s;
                z4 = true;
                p۰۴۱l2.a aVar = new p۰۴۱l2.a() { // from class: O1.x2
                    @Override // p۰۴۱l2.a
                    public final Object invoke() {
                        String str10;
                        String string = p۰۷۱u2.g.d0((String) r13.getValue()).toString();
                        boolean zU = p۰۷۱u2.n.u(string, "http://", false);
                        InterfaceC۰۱۸۲d0 r18 = r14;
                        if (!zU) {
                            if (p۰۷۱u2.n.u(string, "https://", false)) {
                                String string2 = p۰۷۱u2.g.d0((String) r16.getValue()).toString();
                                if (p۰۷۱u2.g.H(string2)) {
                                    string2 = str6;
                                }
                                String str11 = string2;
                                r15.setValue(Boolean.FALSE);
                                String str12 = str9;
                                InterfaceC۰۸۸۲y r19 = eVar;
                                AbstractC۰۸۸۳z.r(r19, null, 0, new y2(str11, string, str7, (B2.e) r19, r17, str8, str12, null), 3);
                            } else {
                                str10 = str5;
                            }
                            return Y1.n.f۶۷۷۲a;
                        }
                        str10 = str4;
                        r18.setValue(str10);
                        return Y1.n.f۶۷۷۲a;
                    }
                };
                r3.j0(aVar);
                objP4 = aVar;
            } else {
                z4 = true;
            }
            r3.r(false);
            p۰۰۰a.a.B(strL3, (p۰۴۱l2.a) objP4, u3.a(nVar, z4), r3, 0, 0);
            r3.r(z4);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
