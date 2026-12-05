package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import p۰۴۶n.C۰۶۵۸t;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۶۵t0.AbstractC۰۸۲۷j0;

/* JADX INFO: loaded from: classes.dex */
public final class Z1 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ T.q f۱۲۲۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۰۱a0.O f۱۲۲۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f۱۲۲۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۳۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C۰۶۵۸t f۱۲۳۱m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۳۲n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۱۲۳۳o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z1(T.q qVar, p۰۰۱a0.O o3, long j3, float f3, C۰۶۵۸t r6, float f4, P.a aVar) {
        super(2);
        this.f۱۲۲۷i = qVar;
        this.f۱۲۲۸j = o3;
        this.f۱۲۲۹k = j3;
        this.f۱۲۳۰l = f3;
        this.f۱۲۳۱m = r6;
        this.f۱۲۳۲n = f4;
        this.f۱۲۳۳o = aVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r11 = (C۰۲۰۷q) obj;
        int iIntValue = ((Number) obj2).intValue() & 3;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (iIntValue == 2 && r11.F()) {
            r11.U();
        } else {
            long jC = b2.c(this.f۱۲۲۹k, this.f۱۲۳۰l, r11);
            float fO = ((N0.b) r11.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f)).O(this.f۱۲۳۲n);
            T.q qVarA = p۰۴۳m0.w.a(p۰۸۸z0.l.a(b2.b(this.f۱۲۲۷i, this.f۱۲۲۸j, jC, this.f۱۲۳۱m, fO), false, C۰۱۰۰n.f۱۵۸۱p), nVar, new Y1(2, null));
            p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۱h, true);
            int i3 = r11.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r6 = r11.n();
            T.q qVarD = T.a.d(r11, qVarA);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r7 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r11.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r11.d0();
            if (r11.f۲۸۰۹O) {
                r11.m(r7);
            } else {
                r11.m0();
            }
            C۰۱۸۱d.V(r11, hE, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r11, r6, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r3 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r11.f۲۸۰۹O || !p۰۴۵m2.j.a(r11.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r11, i3, r3);
            }
            C۰۱۸۱d.V(r11, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            this.f۱۲۳۳o.invoke(r11, 0);
            r11.r(true);
        }
        return nVar;
    }
}
