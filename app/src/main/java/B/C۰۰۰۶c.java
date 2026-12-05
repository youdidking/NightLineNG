package B;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.C۰۷۴۴d;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: renamed from: B.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۰۶c extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f۲۶۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۲۶۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ T.q f۲۷۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۰۱۷n f۲۷۱l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۰۶c(long j3, boolean z3, T.q qVar, InterfaceC۰۰۱۷n r5) {
        super(2);
        this.f۲۶۸i = j3;
        this.f۲۶۹j = z3;
        this.f۲۷۰k = qVar;
        this.f۲۷۱l = r5;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r14 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r14.F()) {
            r14.U();
        } else {
            long j3 = this.f۲۶۸i;
            H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
            InterfaceC۰۰۱۷n r3 = this.f۲۷۱l;
            boolean z3 = this.f۲۶۹j;
            if (j3 != 9205357640488583168L) {
                r14.Z(-837727128);
                C۰۷۴۴d r15 = z3 ? AbstractC۰۷۴۵e.f۱۰۲۲۴b : AbstractC۰۷۴۵e.f۱۰۲۲۳a;
                T.q qVarH = androidx.compose.foundation.layout.c.h(this.f۲۷۰k, Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), 0.0f, 0.0f, 12);
                p۰۵۸r.T tA = p۰۵۸r.S.a(r15, T.b.f۶۴۵۰q, r14, 0);
                int i3 = r14.f۲۸۱۰P;
                InterfaceC۰۲۰۶p0 r6 = r14.n();
                T.q qVarD = T.a.d(r14, qVarH);
                InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                C۰۷۸۰o r7 = C۰۷۷۵j.f۱۰۶۹۵b;
                if (!(r14.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                    C۰۱۸۱d.J();
                    throw null;
                }
                r14.d0();
                if (r14.f۲۸۰۹O) {
                    r14.m(r7);
                } else {
                    r14.m0();
                }
                C۰۱۸۱d.V(r14, tA, C۰۷۷۵j.f۱۰۶۹۸e);
                C۰۱۸۱d.V(r14, r6, C۰۷۷۵j.f۱۰۶۹۷d);
                C۰۷۷۴i r16 = C۰۷۷۵j.f۱۰۶۹۹f;
                if (r14.f۲۸۰۹O || !p۰۴۵m2.j.a(r14.P(), Integer.valueOf(i3))) {
                    A.k.p(i3, r14, i3, r16);
                }
                C۰۱۸۱d.V(r14, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                T.n nVar = T.n.f۶۴۶۹b;
                boolean zI = r14.i(r3);
                Object objP = r14.P();
                if (zI || objP == x3) {
                    objP = new C۰۰۰۵b(r3, 0);
                    r14.j0(objP);
                }
                p۰۵۳o2.a.q(nVar, (p۰۴۱l2.a) objP, z3, r14, 6);
                r14.r(true);
            } else {
                r14.Z(-836867312);
                boolean zI2 = r14.i(r3);
                Object objP2 = r14.P();
                if (zI2 || objP2 == x3) {
                    objP2 = new C۰۰۰۵b(r3, 1);
                    r14.j0(objP2);
                }
                p۰۵۳o2.a.q(this.f۲۷۰k, (p۰۴۱l2.a) objP2, z3, r14, 0);
            }
            r14.r(false);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
