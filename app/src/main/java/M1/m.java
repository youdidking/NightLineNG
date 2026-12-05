package M1;

import B0.J;
import E.AbstractC۰۰۶۳a1;
import E.AbstractC۰۰۷۱d0;
import E.AbstractC۰۱۱۷t;
import E.K1;
import E.Q0;
import E.W1;
import E.h2;
import E.i2;
import E.j2;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import H.X;
import H.Z0;
import I1.C۰۲۹۰m1;
import I1.H;
import O1.C۰۳۵۵f;
import O1.M0;
import O1.N0;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.youdidking.nightlineng.R;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p۰۰۱a0.K;
import p۰۰۱a0.O;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۴۹i;
import p۰۵۸r.C۰۷۶۰u;
import p۰۵۸r.C۰۷۶۱v;
import p۰۵۸r.S;
import p۰۵۸r.T;
import p۰۵۸r.U;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import s1.z;

/* JADX INFO: loaded from: classes.dex */
public final class m implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۵۳۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۴۵۳۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۴۵۳۹j;

    public /* synthetic */ m(Object obj, int i3, Object obj2) {
        this.f۴۵۳۷h = i3;
        this.f۴۵۳۸i = obj;
        this.f۴۵۳۹j = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        ?? r7;
        Object obj4;
        int i3;
        long j3;
        long j4;
        T.q qVar;
        boolean z3;
        O o3;
        long j5;
        long j6;
        long j7;
        int i4;
        V2.d dVar = K.f۶۸۹۷a;
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        T.n nVar = T.n.f۶۴۶۹b;
        Y1.n nVar2 = Y1.n.f۶۷۷۲a;
        Object obj5 = this.f۴۵۳۹j;
        Object obj6 = this.f۴۵۳۸i;
        switch (this.f۴۵۳۷h) {
            case 0:
                U u3 = (U) obj;
                C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                p۰۴۵m2.j.f(u3, "$this$NavigationBar");
                if ((6 & iIntValue) == 0) {
                    iIntValue |= r3.g(u3) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && r3.F()) {
                    r3.U();
                } else {
                    Iterator it = s.f۴۵۵۱a.iterator();
                    while (it.hasNext()) {
                        t tVar = (t) it.next();
                        boolean zA = p۰۴۵m2.j.a((String) obj6, tVar.f۴۵۵۳a);
                        r3.Z(-963345012);
                        z zVar = (z) obj5;
                        boolean zI = r3.i(zVar) | r3.g(tVar);
                        Object objP = r3.P();
                        if (zI || objP == x3) {
                            r7 = 0;
                            k kVar = new k(tVar, false ? 1 : 0, zVar);
                            r3.j0(kVar);
                            obj4 = kVar;
                        } else {
                            r7 = 0;
                            obj4 = objP;
                        }
                        p۰۴۱l2.a aVar = (p۰۴۱l2.a) obj4;
                        r3.r(r7);
                        P.a aVarC = P.b.c(-1023024411, new l(tVar, r7), r3);
                        P.a aVarC2 = P.b.c(-1280729086, new l(tVar, 1), r3);
                        Z0 z4 = AbstractC۰۱۱۷t.f۱۷۱۰a;
                        Object obj7 = obj6;
                        long j8 = ((E.r) r3.l(z4)).f۱۶۴۲b;
                        long j9 = ((E.r) r3.l(z4)).f۱۶۵۷q;
                        Object obj8 = obj5;
                        long j10 = ((E.r) r3.l(z4)).f۱۶۴۱a;
                        X x4 = x3;
                        long j11 = ((E.r) r3.l(z4)).f۱۶۵۹s;
                        Iterator it2 = it;
                        long j12 = ((E.r) r3.l(z4)).f۱۶۵۹s;
                        long j13 = p۰۰۱a0.u.f۶۹۸۲g;
                        Q0 q0I = AbstractC۰۰۷۱d0.i((E.r) r3.l(z4));
                        if (j8 == 16) {
                            j8 = q0I.f۱۰۷۰a;
                        }
                        long j14 = j8;
                        if (j9 == 16) {
                            j9 = q0I.f۱۰۷۱b;
                        }
                        long j15 = j9;
                        if (j10 == 16) {
                            j10 = q0I.f۱۰۷۲c;
                        }
                        long j16 = j10;
                        if (j11 == 16) {
                            j11 = q0I.f۱۰۷۳d;
                        }
                        long j17 = j11;
                        if (j12 == 16) {
                            j12 = q0I.f۱۰۷۴e;
                        }
                        AbstractC۰۰۶۳a1.b(u3, zA, aVar, aVarC, null, false, aVarC2, false, new Q0(j14, j15, j16, j17, j12, j13 != 16 ? j13 : q0I.f۱۰۷۵f, j13 != 16 ? j13 : q0I.f۱۰۷۶g), null, r3, (iIntValue & 14) | 1575936);
                        obj6 = obj7;
                        it = it2;
                        obj5 = obj8;
                        x3 = x4;
                    }
                }
                return nVar2;
            case 1:
                K1 k2 = (K1) obj;
                C۰۲۰۷q r4 = (C۰۲۰۷q) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f(k2, "data");
                if ((6 & iIntValue2) == 0) {
                    iIntValue2 |= r4.g(k2) ? 4 : 2;
                }
                if ((iIntValue2 & 19) == 18 && r4.F()) {
                    r4.U();
                } else {
                    List list = s.f۴۵۵۱a;
                    int iOrdinal = ((v) ((InterfaceC۰۱۸۲d0) obj5).getValue()).ordinal();
                    if (iOrdinal != 0) {
                        G1.d dVar2 = (G1.d) obj6;
                        if (iOrdinal == 1) {
                            r4.Z(-534663337);
                            j5 = dVar2.f۲۴۸۴a;
                            i3 = iIntValue2 & 14;
                            j3 = 0;
                            j4 = 0;
                            qVar = null;
                            z3 = false;
                            o3 = null;
                            j6 = dVar2.f۲۴۸۵b;
                        } else {
                            if (iOrdinal != 2) {
                                r4.Z(-534665091);
                                r4.r(false);
                                throw new B1.c();
                            }
                            r4.Z(-534655853);
                            j5 = dVar2.f۲۴۸۶c;
                            i3 = iIntValue2 & 14;
                            j3 = 0;
                            j4 = 0;
                            qVar = null;
                            z3 = false;
                            o3 = null;
                            j6 = dVar2.f۲۴۸۷d;
                        }
                        j7 = 0;
                        i4 = 462;
                    } else {
                        r4.Z(-534648586);
                        i3 = iIntValue2 & 14;
                        j3 = 0;
                        j4 = 0;
                        qVar = null;
                        z3 = false;
                        o3 = null;
                        j5 = 0;
                        j6 = 0;
                        j7 = 0;
                        i4 = 510;
                    }
                    W1.b(k2, qVar, z3, o3, j5, j6, j7, j3, j4, r4, i3, i4);
                    r4.r(false);
                }
                return nVar2;
            case 2:
                C۰۲۰۷q r5 = (C۰۲۰۷q) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue3 & 17) == 16 && r5.F()) {
                    r5.U();
                } else {
                    T.g gVar = T.b.f۶۴۵۴u;
                    T.q qVarC = androidx.compose.foundation.layout.c.c(nVar, 1.0f);
                    C۰۷۴۴d r6 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    C۰۷۶۰u r8 = AbstractC۰۷۵۸s.a(gVar, r5, 48);
                    int i5 = r5.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r9 = r5.n();
                    T.q qVarD = T.a.d(r5, qVarC);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r11 = C۰۷۷۵j.f۱۰۶۹۵b;
                    boolean z5 = r5.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
                    if (!z5) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r5.d0();
                    if (r5.f۲۸۰۹O) {
                        r5.m(r11);
                    } else {
                        r5.m0();
                    }
                    C۰۷۷۴i r15 = C۰۷۷۵j.f۱۰۶۹۸e;
                    C۰۱۸۱d.V(r5, r8, r15);
                    C۰۷۷۴i r10 = C۰۷۷۵j.f۱۰۶۹۷d;
                    C۰۱۸۱d.V(r5, r9, r10);
                    C۰۷۷۴i r12 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r5.f۲۸۰۹O || !p۰۴۵m2.j.a(r5.P(), Integer.valueOf(i5))) {
                        A.k.p(i5, r5, i5, r12);
                    }
                    C۰۷۷۴i r13 = C۰۷۷۵j.f۱۰۶۹۶c;
                    C۰۱۸۱d.V(r5, qVarD, r13);
                    String strL = p۰۶۸u.k.l(R.string.masthead, r5);
                    Z0 z6 = j2.f۱۵۳۵a;
                    J j18 = ((i2) r5.l(z6)).f۱۵۱۳a;
                    Z0 z7 = AbstractC۰۱۱۷t.f۱۷۱۰a;
                    h2.b(strL, null, ((E.r) r5.l(z7)).f۱۶۵۵o, 0L, null, null, null, 0L, null, new M0.i(3), 0L, 0, false, 0, 0, null, j18, r5, 0, 0, 65018);
                    h2.b(p۰۶۸u.k.l(R.string.gazette, r5), null, ((p۰۰۱a0.u) r5.l(G1.k.f۲۵۱۳h)).f۶۹۸۴a, 0L, null, null, null, 0L, null, new M0.i(3), 0L, 0, false, 0, 0, null, ((i2) r5.l(z6)).f۱۵۲۰h, r5, 0, 0, 65018);
                    AbstractC۰۷۴۵e.a(r5, androidx.compose.foundation.layout.c.e(nVar, 6));
                    p۰۰۰a.a.r(0, r5);
                    AbstractC۰۷۴۵e.a(r5, androidx.compose.foundation.layout.c.e(nVar, 8));
                    T.q qVarC2 = androidx.compose.foundation.layout.c.c(nVar, 1.0f);
                    T tA = S.a(AbstractC۰۷۵۲l.f۱۰۲۴۷d, T.b.f۶۴۵۰q, r5, 6);
                    int i6 = r5.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r14 = r5.n();
                    T.q qVarD2 = T.a.d(r5, qVarC2);
                    if (!z5) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r5.d0();
                    if (r5.f۲۸۰۹O) {
                        r5.m(r11);
                    } else {
                        r5.m0();
                    }
                    C۰۱۸۱d.V(r5, tA, r15);
                    C۰۱۸۱d.V(r5, r14, r10);
                    if (r5.f۲۸۰۹O || !p۰۴۵m2.j.a(r5.P(), Integer.valueOf(i6))) {
                        A.k.p(i6, r5, i6, r12);
                    }
                    C۰۱۸۱d.V(r5, qVarD2, r13);
                    String str = (String) obj6;
                    p۰۴۵m2.j.c(str);
                    J j19 = G1.l.f۲۵۱۶c;
                    h2.b(str, null, ((E.r) r5.l(z7)).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j19, r5, 0, 0, 65530);
                    r5.Z(-1296958021);
                    String str2 = (String) obj5;
                    if (str2.length() > 0) {
                        long j20 = ((E.r) r5.l(z7)).f۱۶۵۹s;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        h2.b(str2, new LayoutWeightElement(X.k.p(1.0f, Float.MAX_VALUE), false), j20, 0L, null, null, null, 0L, null, new M0.i(6), 0L, 2, false, 1, 0, null, j19, r5, 0, 3120, 54776);
                    }
                    r5.r(false);
                    r5.r(true);
                    p۰۰۰a.a.k(0, r5);
                    r5.r(true);
                }
                return nVar2;
            case 3:
                C۰۲۰۷q r16 = (C۰۲۰۷q) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue4 & 17) == 16 && r16.F()) {
                    r16.U();
                } else {
                    C۰۲۹۰m1 r17 = (C۰۲۹۰m1) obj6;
                    p۰۴۱l2.a aVar2 = (p۰۴۱l2.a) obj5;
                    if (r17 != null) {
                        r16.Z(16211164);
                        T.q qVarL = X.d.l(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.c.c(nVar, 1.0f), AbstractC۰۰۷۱d0.h(r16).f۱۶۵۶p, dVar), 1, AbstractC۰۰۷۱d0.h(r16).f۱۶۲۷A);
                        r16.Z(1386003526);
                        boolean zG = r16.g(aVar2);
                        Object objP2 = r16.P();
                        Object obj9 = objP2;
                        if (zG || objP2 == x3) {
                            N1.g gVar2 = new N1.g(aVar2, 4);
                            r16.j0(gVar2);
                            obj9 = gVar2;
                        }
                        r16.r(false);
                        T.q qVarG = androidx.compose.foundation.layout.a.g(androidx.compose.foundation.a.d(qVarL, false, null, (p۰۴۱l2.a) obj9, 7), 14);
                        C۰۷۴۴d r18 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                        C۰۷۶۰u r19 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r16, 0);
                        int i7 = r16.f۲۸۱۰P;
                        InterfaceC۰۲۰۶p0 r20 = r16.n();
                        T.q qVarD3 = T.a.d(r16, qVarG);
                        InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                        C۰۷۸۰o r21 = C۰۷۷۵j.f۱۰۶۹۵b;
                        boolean z8 = r16.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e;
                        if (!z8) {
                            C۰۱۸۱d.J();
                            throw null;
                        }
                        r16.d0();
                        if (r16.f۲۸۰۹O) {
                            r16.m(r21);
                        } else {
                            r16.m0();
                        }
                        C۰۷۷۴i r110 = C۰۷۷۵j.f۱۰۶۹۸e;
                        C۰۱۸۱d.V(r16, r19, r110);
                        C۰۷۷۴i r22 = C۰۷۷۵j.f۱۰۶۹۷d;
                        C۰۱۸۱d.V(r16, r20, r22);
                        C۰۷۷۴i r23 = C۰۷۷۵j.f۱۰۶۹۹f;
                        if (r16.f۲۸۰۹O || !p۰۴۵m2.j.a(r16.P(), Integer.valueOf(i7))) {
                            A.k.p(i7, r16, i7, r23);
                        }
                        C۰۷۷۴i r24 = C۰۷۷۵j.f۱۰۶۹۶c;
                        C۰۱۸۱d.V(r16, qVarD3, r24);
                        T tA2 = S.a(AbstractC۰۷۵۲l.f۱۰۲۴۴a, T.b.f۶۴۵۱r, r16, 48);
                        int i8 = r16.f۲۸۱۰P;
                        InterfaceC۰۲۰۶p0 r111 = r16.n();
                        T.q qVarD4 = T.a.d(r16, nVar);
                        if (!z8) {
                            C۰۱۸۱d.J();
                            throw null;
                        }
                        r16.d0();
                        if (r16.f۲۸۰۹O) {
                            r16.m(r21);
                        } else {
                            r16.m0();
                        }
                        C۰۱۸۱d.V(r16, tA2, r110);
                        C۰۱۸۱d.V(r16, r111, r22);
                        if (r16.f۲۸۰۹O || !p۰۴۵m2.j.a(r16.P(), Integer.valueOf(i8))) {
                            A.k.p(i8, r16, i8, r23);
                        }
                        C۰۱۸۱d.V(r16, qVarD4, r24);
                        String strL2 = p۰۶۸u.k.l(R.string.headline_kicker, r16);
                        Locale locale = Locale.ROOT;
                        String upperCase = strL2.toUpperCase(locale);
                        p۰۴۵m2.j.e(upperCase, "toUpperCase(...)");
                        J j21 = AbstractC۰۰۷۱d0.j(r16).f۱۵۲۶n;
                        long j22 = AbstractC۰۰۷۱d0.h(r16).f۱۶۵۹s;
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        h2.b(upperCase, new LayoutWeightElement(X.k.p(1.0f, Float.MAX_VALUE), true), j22, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j21, r16, 0, 0, 65528);
                        h2.b(p۰۶۸u.k.l(R.string.change_word, r16), null, G1.k.f۲۵۰۶a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC۰۰۷۱d0.j(r16).f۱۵۲۶n, r16, 0, 0, 65530);
                        r16.r(true);
                        AbstractC۰۷۴۵e.a(r16, androidx.compose.foundation.layout.c.e(nVar, 6));
                        h2.b(r17.f۳۷۹۱b, null, AbstractC۰۰۷۱d0.h(r16).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC۰۰۷۱d0.j(r16).f۱۵۱۸f, r16, 0, 3120, 55290);
                        AbstractC۰۷۴۵e.a(r16, androidx.compose.foundation.layout.c.e(nVar, 4));
                        String upperCase2 = r17.f۳۸۰۱g.toUpperCase(locale);
                        p۰۴۵m2.j.e(upperCase2, "toUpperCase(...)");
                        String upperCase3 = r17.f۳۸۰۹k.toUpperCase(locale);
                        StringBuilder sbM = A.k.m(upperCase3, "toUpperCase(...)");
                        A.k.s(sbM, r17.f۳۷۹۳c, " · ", upperCase2, " · ");
                        sbM.append(upperCase3);
                        sbM.append(" — ");
                        sbM.append(r17.f۳۷۹۵d);
                        sbM.append(":");
                        sbM.append(r17.f۳۷۹۷e);
                        h2.b(sbM.toString(), null, AbstractC۰۰۷۱d0.h(r16).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, G1.l.f۲۵۱۶c, r16, 0, 0, 65530);
                        r16.r(true);
                    } else {
                        r16.Z(18046178);
                        p۰۰۰a.a.t(null, false, P.b.c(1691502381, new C۰۳۵۵f(aVar2, 4), r16), r16, 384, 3);
                    }
                    r16.r(false);
                }
                return nVar2;
            case 4:
                C۰۲۰۷q r25 = (C۰۲۰۷q) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
                if ((iIntValue5 & 17) == 16 && r25.F()) {
                    r25.U();
                } else {
                    C۰۷۴۴d r26 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    T tA3 = S.a(new C۰۷۴۹i(8), T.b.f۶۴۵۰q, r25, 6);
                    int i9 = r25.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r27 = r25.n();
                    T.q qVarD5 = T.a.d(r25, nVar);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r28 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r25.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r25.d0();
                    if (r25.f۲۸۰۹O) {
                        r25.m(r28);
                    } else {
                        r25.m0();
                    }
                    C۰۱۸۱d.V(r25, tA3, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r25, r27, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r29 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r25.f۲۸۰۹O || !p۰۴۵m2.j.a(r25.P(), Integer.valueOf(i9))) {
                        A.k.p(i9, r25, i9, r29);
                    }
                    C۰۱۸۱d.V(r25, qVarD5, C۰۷۷۵j.f۱۰۶۹۶c);
                    U u4 = U.f۱۰۱۷۲a;
                    p۰۰۰a.a.B(p۰۶۸u.k.l(R.string.nav_lab, r25), (p۰۴۱l2.a) obj6, u4.a(nVar, true), r25, 0, 0);
                    p۰۰۰a.a.B(p۰۶۸u.k.l(R.string.desk_wire, r25), (p۰۴۱l2.a) obj5, u4.a(nVar, true), r25, 0, 0);
                    r25.r(true);
                }
                return nVar2;
            case 5:
                C۰۲۰۷q r30 = (C۰۲۰۷q) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperCard");
                if ((iIntValue6 & 17) == 16 && r30.F()) {
                    r30.U();
                } else {
                    p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.perapp_kicker, r30), r30, 0);
                    List listS = Z1.o.S(p۰۶۸u.k.l(R.string.all_apps, r30), p۰۶۸u.k.l(R.string.exclude_selected, r30), p۰۶۸u.k.l(R.string.only_selected, r30));
                    H1.o oVar = (H1.o) obj6;
                    int i10 = oVar.f۳۱۹۱E;
                    r30.Z(-759791735);
                    Object objP3 = r30.P();
                    if (objP3 == x3) {
                        objP3 = new M0(9);
                        r30.j0(objP3);
                    }
                    r30.r(false);
                    p۰۰۰a.a.C(listS, i10, (p۰۴۱l2.c) objP3, null, r30, 384);
                    p۰۰۰a.a.l(A.k.f(nVar, 8, r30, R.string.choose_apps, r30), p۰۶۸u.k.m(R.string.apps_selected, new Object[]{Integer.valueOf(oVar.f۳۱۹۲F.size())}, r30), false, null, r30, 384, 8);
                    String strL3 = p۰۶۸u.k.l(R.string.choose_apps, r30);
                    r30.Z(-759779161);
                    Object objP4 = r30.P();
                    if (objP4 == x3) {
                        objP4 = new N0(15, (InterfaceC۰۱۸۲d0) obj5);
                        r30.j0(objP4);
                    }
                    r30.r(false);
                    p۰۰۰a.a.B(strL3, (p۰۴۱l2.a) objP4, androidx.compose.foundation.layout.c.c(nVar, 1.0f), r30, 432, 0);
                }
                return nVar2;
            default:
                C۰۲۰۷q r31 = (C۰۲۰۷q) obj2;
                int iIntValue7 = ((Number) obj3).intValue();
                p۰۴۵m2.j.f((C۰۷۶۱v) obj, "$this$PaperDialog");
                if ((iIntValue7 & 17) == 16 && r31.F()) {
                    r31.U();
                    return nVar2;
                }
                p۰۰۰a.a.n(p۰۶۸u.k.l(R.string.last_crash, r31), r31, 0);
                H h3 = (H) obj6;
                String str3 = h3.f۳۴۸۴a;
                J j23 = G1.l.f۲۵۱۶c;
                Z0 z9 = AbstractC۰۱۱۷t.f۱۷۱۰a;
                h2.b(str3, null, ((E.r) r31.l(z9)).f۱۶۵۹s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j23, r31, 0, 0, 65530);
                AbstractC۰۷۴۵e.a(r31, androidx.compose.foundation.layout.c.e(nVar, 8));
                float f3 = 10;
                T.q qVarP = X.d.P(androidx.compose.foundation.layout.a.g(X.d.l(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.c(nVar, 1.0f), 420), ((E.r) r31.l(z9)).f۱۶۵۶p, dVar), 1, ((E.r) r31.l(z9)).f۱۶۲۷A), f3), X.d.J(r31));
                p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
                int i11 = r31.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r112 = r31.n();
                T.q qVarD6 = T.a.d(r31, qVarP);
                InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                C۰۷۸۰o r113 = C۰۷۷۵j.f۱۰۶۹۵b;
                if (!(r31.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r31.d0();
                if (r31.f۲۸۰۹O) {
                    r31.m(r113);
                } else {
                    r31.m0();
                }
                C۰۱۸۱d.V(r31, hE, C۰۷۷۵j.f۱۰۶۹۸e);
                C۰۱۸۱d.V(r31, r112, C۰۷۷۵j.f۱۰۶۹۷d);
                C۰۷۷۴i r32 = C۰۷۷۵j.f۱۰۶۹۹f;
                if (r31.f۲۸۰۹O || !p۰۴۵m2.j.a(r31.P(), Integer.valueOf(i11))) {
                    A.k.p(i11, r31, i11, r32);
                }
                C۰۱۸۱d.V(r31, qVarD6, C۰۷۷۵j.f۱۰۶۹۶c);
                h2.b(h3.f۳۴۸۵b, null, ((E.r) r31.l(z9)).f۱۶۵۷q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, j23, r31, 0, 0, 65530);
                r31.r(true);
                AbstractC۰۷۴۵e.a(r31, androidx.compose.foundation.layout.c.e(nVar, f3));
                String strL4 = p۰۶۸u.k.l(R.string.back, r31);
                r31.Z(-1560493219);
                Object objP5 = r31.P();
                if (objP5 == x3) {
                    objP5 = new N0(25, (InterfaceC۰۱۸۲d0) obj5);
                    r31.j0(objP5);
                }
                r31.r(false);
                p۰۰۰a.a.B(strL4, (p۰۴۱l2.a) objP5, androidx.compose.foundation.layout.c.c(nVar, 1.0f), r31, 432, 0);
                return nVar2;
        }
    }
}
