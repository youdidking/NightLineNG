package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import java.io.IOException;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۹۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۹۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۹۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۹۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۹۷m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(F2.s sVar, p۰۴۵m2.u uVar, p۰۴۵m2.u uVar2, p۰۴۵m2.u uVar3) {
        super(2);
        this.f۱۱۹۳i = 1;
        this.f۱۱۹۴j = sVar;
        this.f۱۱۹۵k = uVar;
        this.f۱۱۹۶l = uVar2;
        this.f۱۱۹۷m = uVar3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) throws IOException {
        switch (this.f۱۱۹۳i) {
            case 0:
                C۰۲۰۷q r12 = (C۰۲۰۷q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && r12.F()) {
                    r12.U();
                } else {
                    T.q qVarJ = androidx.compose.foundation.layout.a.j(((p۰۵۸r.U) this.f۱۱۹۴j).a(T.n.f۶۴۶۹b, true), ((p۰۴۱l2.e) this.f۱۱۹۵k) != null ? AbstractC۰۰۶۲a0.f۱۲۴۶c : 0, 0.0f, ((p۰۴۱l2.e) this.f۱۱۹۶l) != null ? AbstractC۰۰۶۲a0.f۱۲۴۶c : 0, 0.0f, 10);
                    p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, false);
                    int i3 = r12.f۲۸۱۰P;
                    InterfaceC۰۲۰۶p0 r3 = r12.n();
                    T.q qVarD = T.a.d(r12, qVarJ);
                    InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                    C۰۷۸۰o r4 = C۰۷۷۵j.f۱۰۶۹۵b;
                    if (!(r12.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                        C۰۱۸۱d.J();
                        throw null;
                    }
                    r12.d0();
                    if (r12.f۲۸۰۹O) {
                        r12.m(r4);
                    } else {
                        r12.m0();
                    }
                    C۰۱۸۱d.V(r12, hE, C۰۷۷۵j.f۱۰۶۹۸e);
                    C۰۱۸۱d.V(r12, r3, C۰۷۷۵j.f۱۰۶۹۷d);
                    C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۹f;
                    if (r12.f۲۸۰۹O || !p۰۴۵m2.j.a(r12.P(), Integer.valueOf(i3))) {
                        A.k.p(i3, r12, i3, r5);
                    }
                    C۰۱۸۱d.V(r12, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                    ((p۰۴۱l2.e) this.f۱۱۹۷m).invoke(r12, 0);
                    r12.r(true);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                int iIntValue = ((Number) obj).intValue();
                long jLongValue = ((Number) obj2).longValue();
                if (iIntValue == 21589) {
                    if (jLongValue < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    F2.b bVar = (F2.b) this.f۱۱۹۴j;
                    byte bP = bVar.P();
                    boolean z3 = (bP & 1) == 1;
                    boolean z4 = (bP & 2) == 2;
                    boolean z5 = (bP & 4) == 4;
                    long j3 = z3 ? 5L : 1L;
                    if (z4) {
                        j3 += 4;
                    }
                    if (z5) {
                        j3 += 4;
                    }
                    if (jLongValue < j3) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z3) {
                        ((p۰۴۵m2.u) this.f۱۱۹۵k).f۹۳۱۲h = Long.valueOf(((long) bVar.H()) * 1000);
                    }
                    if (z4) {
                        ((p۰۴۵m2.u) this.f۱۱۹۶l).f۹۳۱۲h = Long.valueOf(((long) bVar.H()) * 1000);
                    }
                    if (z5) {
                        ((p۰۴۵m2.u) this.f۱۱۹۷m).f۹۳۱۲h = Long.valueOf(((long) bVar.H()) * 1000);
                    }
                }
                return Y1.n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(p۰۴۱l2.e eVar, p۰۴۱l2.e eVar2, P.a aVar) {
        super(2);
        this.f۱۱۹۳i = 0;
        this.f۱۱۹۴j = p۰۵۸r.U.f۱۰۱۷۲a;
        this.f۱۱۹۵k = eVar;
        this.f۱۱۹۶l = eVar2;
        this.f۱۱۹۷m = aVar;
    }
}
