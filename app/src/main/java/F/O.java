package F;

import E.S0;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import H.Y0;
import p۰۴۲m.d0;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class O extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۹۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۹۳۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۱۹۳۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ B0.J f۱۹۳۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۹۳۹m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(d0 d0Var, long j3, B0.J j4, p۰۴۱l2.e eVar, int i3) {
        super(2);
        this.f۱۹۳۵i = i3;
        this.f۱۹۳۶j = d0Var;
        this.f۱۹۳۷k = j3;
        this.f۱۹۳۸l = j4;
        this.f۱۹۳۹m = eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۱۹۳۵i;
        C۰۲۰۷q r8 = (C۰۲۰۷q) obj;
        int iIntValue = ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                if ((iIntValue & 3) == 2 && r8.F()) {
                    r8.U();
                } else {
                    T.n nVar = T.n.f۶۴۶۹b;
                    Y0 y3 = this.f۱۹۳۶j;
                    boolean zG = r8.g(y3);
                    Object objP = r8.P();
                    if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                        objP = new S0((d0) y3, 2);
                        r8.j0(objP);
                    }
                    T.q qVarA = androidx.compose.ui.graphics.a.a(nVar, (p۰۴۱l2.c) objP);
                    p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
                    int i4 = r8.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r3 = r8.n();
                    T.q qVarD = T.a.d(r8, qVarA);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r4 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r8.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r8.d0();
                    if (r8.f۲۸۰۹O) {
                        r8.m(r4);
                    } else {
                        r8.m0();
                    }
                    C۰۱۸۱d.V(r8, hE, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r8, r3, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r8.f۲۸۰۹O || !p۰۴۵m2.j.a(r8.P(), Integer.valueOf(i4))) {
                        A.k.p(i4, r8, i4, r5);
                    }
                    C۰۱۸۱d.V(r8, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    U.b(this.f۱۹۳۷k, this.f۱۹۳۸l, this.f۱۹۳۹m, r8, 0);
                    r8.r(true);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                if ((iIntValue & 3) == 2 && r8.F()) {
                    r8.U();
                } else {
                    T.n nVar2 = T.n.f۶۴۶۹b;
                    Y0 y4 = this.f۱۹۳۶j;
                    boolean zG2 = r8.g(y4);
                    Object objP2 = r8.P();
                    if (zG2 || objP2 == C۰۱۹۹m.f۲۷۷۱a) {
                        objP2 = new S0((d0) y4, 3);
                        r8.j0(objP2);
                    }
                    T.q qVarA2 = androidx.compose.ui.graphics.a.a(nVar2, (p۰۴۱l2.c) objP2);
                    p۰۵۶q0.H hE2 = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
                    int i5 = r8.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r6 = r8.n();
                    T.q qVarD2 = T.a.d(r8, qVarA2);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r7 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r8.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r8.d0();
                    if (r8.f۲۸۰۹O) {
                        r8.m(r7);
                    } else {
                        r8.m0();
                    }
                    C۰۱۸۱d.V(r8, hE2, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r8, r6, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r9 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r8.f۲۸۰۹O || !p۰۴۵m2.j.a(r8.P(), Integer.valueOf(i5))) {
                        A.k.p(i5, r8, i5, r9);
                    }
                    C۰۱۸۱d.V(r8, qVarD2, C۰۷۷۵j.f۱۰۶۹۶c);
                    U.b(this.f۱۹۳۷k, this.f۱۹۳۸l, this.f۱۹۳۹m, r8, 0);
                    r8.r(true);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
