package E;

import B.C۰۰۲۶x;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import p۰۵۴p.C۰۷۱۱x0;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۶۰u;
import p۰۵۸r.C۰۷۶۱v;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class V extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۴۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۴۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۴۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۴۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V(Object obj, Object obj2, Object obj3, int i3) {
        super(2);
        this.f۱۱۴۴i = i3;
        this.f۱۱۴۵j = obj;
        this.f۱۱۴۶k = obj2;
        this.f۱۱۴۷l = obj3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj3 = this.f۱۱۴۷l;
        Object obj4 = this.f۱۱۴۶k;
        Object obj5 = this.f۱۱۴۵j;
        int i3 = 3;
        switch (this.f۱۱۴۴i) {
            case 0:
                C۰۲۰۷q r10 = (C۰۲۰۷q) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && r10.F()) {
                    r10.U();
                } else {
                    T.q qVarP = X.d.P(androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.a.i((T.q) obj5, 0.0f, AbstractC۰۰۶۲a0.f۱۲۴۷d, 1)), (p۰۴۶n.s0) obj4);
                    C۰۷۴۴d r7 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
                    C۰۷۶۰u r3 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r10, 0);
                    int i4 = r10.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r8 = r10.n();
                    T.q qVarD = T.a.d(r10, qVarP);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r9 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r10.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r10.d0();
                    if (r10.f۲۸۰۹O) {
                        r10.m(r9);
                    } else {
                        r10.m0();
                    }
                    C۰۱۸۱d.V(r10, r3, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r10, r8, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r4 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r10.f۲۸۰۹O || !p۰۴۵m2.j.a(r10.P(), Integer.valueOf(i4))) {
                        A.k.p(i4, r10, i4, r4);
                    }
                    C۰۱۸۱d.V(r10, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    ((p۰۴۱l2.f) obj3).f(C۰۷۶۱v.f۱۰۲۷۶a, r10, 6);
                    r10.r(true);
                }
                return nVar;
            case 1:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && r11.F()) {
                    r11.U();
                } else {
                    T.q qVarC = androidx.compose.ui.layout.a.c(T.n.f۶۴۶۹b, "Container");
                    F.K k2 = new F.K(0, 0, InterfaceC۰۱۸۲d0.class, (InterfaceC۰۱۸۲d0) obj5, "value", "getValue()Ljava/lang/Object;");
                    float f3 = AbstractC۰۰۹۳k1.f۱۵۳۸a;
                    T.q qVarC2 = androidx.compose.ui.draw.a.c(qVarC, new C۰۰۲۶x(k2, 4, (p۰۵۸r.M) obj4));
                    p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, true);
                    int i5 = r11.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r12 = r11.n();
                    T.q qVarD2 = T.a.d(r11, qVarC2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r13 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r11.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r11.d0();
                    if (r11.f۲۸۰۹O) {
                        r11.m(r13);
                    } else {
                        r11.m0();
                    }
                    C۰۱۸۱d.V(r11, hE, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r11, r12, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r11.f۲۸۰۹O || !p۰۴۵m2.j.a(r11.P(), Integer.valueOf(i5))) {
                        A.k.p(i5, r11, i5, r5);
                    }
                    C۰۱۸۱d.V(r11, qVarD2, C۰۷۷۵j.f۱۰۶۹۶c);
                    ((p۰۴۱l2.e) obj3).invoke(r11, 0);
                    r11.r(true);
                }
                return nVar;
            case 2:
                C۰۲۰۷q r6 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r6.F()) {
                    r6.U();
                } else {
                    p۰۵۰o.b bVar = (p۰۵۰o.b) obj4;
                    p۰۵۰o.p.a(bVar, (T.q) obj5, P.b.c(1156688164, new B.I(i3, bVar, (C۰۰۲۶x) ((p۰۴۱l2.c) obj3)), r6), r6, 384);
                }
                return nVar;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                p۰۴۵m2.r rVar = (p۰۴۵m2.r) obj5;
                p۰۵۴p.A0 a1 = (p۰۵۴p.A0) obj4;
                long jG = a1.g(a1.c(fFloatValue - rVar.f۹۳۰۹h));
                p۰۵۴p.A0 a3 = ((C۰۷۱۱x0) obj3).f۹۹۷۶a;
                rVar.f۹۳۰۹h += a1.c(a1.f(p۰۵۴p.A0.a(a3, a3.f۹۶۳۴h, jG, 1)));
                return nVar;
            default:
                C۰۲۰۷q r14 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r14.F()) {
                    r14.U();
                } else {
                    AbstractC۰۸۲۷j0.a((C۰۸۴۵t) obj5, (p۰۶۵t0.Y) obj4, (p۰۴۱l2.e) obj3, r14, 0);
                }
                return nVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(p۰۵۰o.b bVar, T.q qVar, C۰۰۲۶x r4) {
        super(2);
        this.f۱۱۴۴i = 2;
        this.f۱۱۴۶k = bVar;
        this.f۱۱۴۵j = qVar;
        this.f۱۱۴۷l = r4;
    }
}
