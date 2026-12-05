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
public final class N extends p۰۴۵m2.k implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۹۳۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۱۹۳۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ B0.J f۱۹۳۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۹۳۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(d0 d0Var, long j3, B0.J j4, p۰۴۱l2.e eVar) {
        super(3);
        this.f۱۹۳۱i = d0Var;
        this.f۱۹۳۲j = j3;
        this.f۱۹۳۳k = j4;
        this.f۱۹۳۴l = eVar;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        T.q qVar = (T.q) obj;
        C۰۲۰۷q r8 = (C۰۲۰۷q) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= r8.g(qVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && r8.F()) {
            r8.U();
        } else {
            Y0 y3 = this.f۱۹۳۱i;
            boolean zG = r8.g(y3);
            Object objP = r8.P();
            if (zG || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new S0((d0) y3, 1);
                r8.j0(objP);
            }
            T.q qVarA = androidx.compose.ui.graphics.a.a(qVar, (p۰۴۱l2.c) objP);
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
            int i3 = r8.f۲۸۱۰P;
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
            C۰۷۷۴i r9 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r8.f۲۸۰۹O || !p۰۴۵m2.j.a(r8.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r8, i3, r9);
            }
            C۰۱۸۱d.V(r8, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            U.b(this.f۱۹۳۲j, this.f۱۹۳۳k, this.f۱۹۳۴l, r8, 0);
            r8.r(true);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
