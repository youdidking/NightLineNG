package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class O0 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۴۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۱۰۴۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O0(int i3, InterfaceC۰۱۸۲d0 r3) {
        super(2);
        this.f۱۰۴۵i = i3;
        this.f۱۰۴۶j = r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = 1;
        T.n nVar = T.n.f۶۴۶۹b;
        Y1.n nVar2 = Y1.n.f۶۷۷۲a;
        H.Y0 y3 = this.f۱۰۴۶j;
        int i4 = this.f۱۰۴۵i;
        C۰۲۰۷q r10 = (C۰۲۰۷q) obj;
        int iIntValue = ((Number) obj2).intValue();
        switch (i4) {
            case 0:
                if ((iIntValue & 3) == 2 && r10.F()) {
                    r10.U();
                } else {
                    T.q qVarA = p۰۸۸z0.l.a(nVar, false, C۰۱۰۰n.f۱۵۷۸m);
                    p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
                    int i5 = r10.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r6 = r10.n();
                    T.q qVarD = T.a.d(r10, qVarA);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r7 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r10.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r10.d0();
                    if (r10.f۲۸۰۹O) {
                        r10.m(r7);
                    } else {
                        r10.m0();
                    }
                    C۰۱۸۱d.V(r10, hE, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r10, r6, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r10.f۲۸۰۹O || !p۰۴۵m2.j.a(r10.P(), Integer.valueOf(i5))) {
                        A.k.p(i5, r10, i5, r3);
                    }
                    C۰۱۸۱d.V(r10, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    ((p۰۴۱l2.e) y3.getValue()).invoke(r10, 0);
                    r10.r(true);
                }
                return nVar2;
            case 1:
                if ((iIntValue & 3) == 2 && r10.F()) {
                    r10.U();
                } else {
                    ((p۰۴۱l2.e) y3.getValue()).invoke(r10, 0);
                }
                return nVar2;
            case 2:
                if ((iIntValue & 3) == 2 && r10.F()) {
                    r10.U();
                } else {
                    p۰۰۰a.a.J(p۰۸۸z0.l.a(nVar, false, Q0.c.f۶۱۸۰j), P.b.c(-533674951, new O0(i3, (InterfaceC۰۱۸۲d0) y3), r10), r10, 48);
                }
                return nVar2;
            default:
                if ((iIntValue & 3) == 2 && r10.F()) {
                    r10.U();
                } else {
                    H.A a3 = Q0.m.f۶۲۱۸a;
                    ((p۰۴۱l2.e) y3.getValue()).invoke(r10, 0);
                }
                return nVar2;
        }
    }
}
