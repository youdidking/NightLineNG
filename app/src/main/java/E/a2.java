package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import androidx.compose.material3.MinimumInteractiveModifier;
import p۰۴۶n.C۰۶۵۸t;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.AbstractC۰۸۲۷j0;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T.q f۱۲۵۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۰۱a0.O f۱۲۵۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۱۲۵۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۵۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C۰۶۵۸t f۱۲۶۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p۰۵۵q.l f۱۲۶۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۶۲o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۱۲۶۳p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۶۴q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۲۶۵r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(T.q qVar, p۰۰۱a0.O o3, long j3, float f3, C۰۶۵۸t r6, p۰۵۵q.l lVar, boolean z3, p۰۴۱l2.a aVar, float f4, P.a aVar2) {
        super(2);
        this.f۱۲۵۶i = qVar;
        this.f۱۲۵۷j = o3;
        this.f۱۲۵۸k = j3;
        this.f۱۲۵۹l = f3;
        this.f۱۲۶۰m = r6;
        this.f۱۲۶۱n = lVar;
        this.f۱۲۶۲o = z3;
        this.f۱۲۶۳p = aVar;
        this.f۱۲۶۴q = f4;
        this.f۱۲۶۵r = aVar2;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r3.F()) {
            r3.U();
        } else {
            H.Z0 z3 = O.f۱۰۴۴a;
            T.q qVarC = androidx.compose.foundation.a.c(b2.b(this.f۱۲۵۶i.j(MinimumInteractiveModifier.f۷۱۸۱b), this.f۱۲۵۷j, b2.c(this.f۱۲۵۸k, this.f۱۲۵۹l, r3), this.f۱۲۶۰m, ((N0.b) r3.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f)).O(this.f۱۲۶۴q)), this.f۱۲۶۱n, AbstractC۰۱۰۵o1.a(false, 0.0f, r3, 0, 7), this.f۱۲۶۲o, null, this.f۱۲۶۳p, 24);
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, true);
            int i3 = r3.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r7 = r3.n();
            T.q qVarD = T.a.d(r3, qVarC);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r8 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r3.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r3.d0();
            if (r3.f۲۸۰۹O) {
                r3.m(r8);
            } else {
                r3.m0();
            }
            C۰۱۸۱d.V(r3, hE, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r3, r7, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r4 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r3.f۲۸۰۹O || !p۰۴۵m2.j.a(r3.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r3, i3, r4);
            }
            C۰۱۸۱d.V(r3, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            this.f۱۲۶۵r.invoke(r3, 0);
            r3.r(true);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
