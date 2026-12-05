package E;

import F.AbstractC۰۱۵۶t;
import H.C۰۲۰۷q;
import p۰۴۲m.AbstractC۰۶۱۶e;

/* JADX INFO: loaded from: classes.dex */
public final class V0 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Q0 f۱۱۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۴۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۵۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۱۵۱l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V0(Q0 q3, boolean z3, boolean z4, p۰۴۱l2.e eVar) {
        super(2);
        this.f۱۱۴۸i = q3;
        this.f۱۱۴۹j = z3;
        this.f۱۱۵۰k = z4;
        this.f۱۱۵۱l = eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        long j3;
        C۰۲۰۷q r8 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r8.F()) {
            r8.U();
        } else {
            B0.J jA = j2.a(G.h.f۲۲۳۴g, r8);
            boolean z3 = this.f۱۱۵۰k;
            Q0 q3 = this.f۱۱۴۸i;
            if (z3) {
                j3 = this.f۱۱۴۹j ? q3.f۱۰۷۱b : q3.f۱۰۷۴e;
            } else {
                j3 = q3.f۱۰۷۶g;
            }
            AbstractC۰۱۵۶t.a(((p۰۰۱a0.u) p۰۳۸l.L.a(j3, AbstractC۰۶۱۶e.i(100, 0, null, 6), null, r8, 48, 12).getValue()).f۶۹۸۴a, jA, this.f۱۱۵۱l, r8, 0);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
