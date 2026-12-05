package p۰۵۰o;

import B.Z;
import B0.C۰۰۳۴f;
import B0.I;
import H.C۰۲۰۷q;
import H0.A;
import H0.t;
import T.q;
import Y1.n;
import p۰۳۶k0.c;
import p۰۴۱l2.a;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۴۵m2.k;
import p۰۷۱u2.g;
import p۰۷۹x.E;
import p۰۷۹x.O;

/* JADX INFO: loaded from: classes.dex */
public final class h extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۹۵۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۹۵۷۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۹۵۷۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۹۵۷۴l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۹۵۷۵m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۹۵۷۶n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Object obj, boolean z3, Object obj2, Object obj3, Object obj4, int i3) {
        super(3);
        this.f۹۵۷۱i = i3;
        this.f۹۵۷۳k = obj;
        this.f۹۵۷۲j = z3;
        this.f۹۵۷۴l = obj2;
        this.f۹۵۷۵m = obj3;
        this.f۹۵۷۶n = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f۹۵۷۶n;
        boolean z3 = true;
        Object obj5 = this.f۹۵۷۵m;
        Object obj6 = this.f۹۵۷۴l;
        Object obj7 = this.f۹۵۷۳k;
        switch (this.f۹۵۷۱i) {
            case 0:
                b bVar = (b) obj;
                C۰۲۰۷q r6 = (C۰۲۰۷q) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= r6.g(bVar) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && r6.F()) {
                    r6.U();
                } else {
                    String str = (String) ((e) obj7).invoke(r6, 0);
                    if (!(true ^ g.H(str))) {
                        throw new IllegalStateException("Label must not be blank".toString());
                    }
                    p.b(str, this.f۹۵۷۲j, bVar, (q) obj6, (f) obj5, (a) obj4, r6, (iIntValue << 6) & 896);
                }
                return n.f۶۷۷۲a;
            default:
                int iIntValue2 = ((Number) obj).intValue();
                int iIntValue3 = ((Number) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                t tVar = (t) obj7;
                if (!zBooleanValue) {
                    iIntValue2 = tVar.b(iIntValue2);
                }
                if (!zBooleanValue) {
                    iIntValue3 = tVar.b(iIntValue3);
                }
                if (this.f۹۵۷۲j) {
                    A a3 = (A) obj6;
                    long j3 = a3.f۲۹۲۰b;
                    int i3 = I.f۴۳۷c;
                    if (iIntValue2 == ((int) (j3 >> 32)) && iIntValue3 == ((int) (j3 & 4294967295L))) {
                        z3 = false;
                    } else {
                        int iMin = Math.min(iIntValue2, iIntValue3);
                        E e3 = E.f۱۱۷۸۷h;
                        Z z4 = (Z) obj5;
                        if (iMin >= 0) {
                            int iMax = Math.max(iIntValue2, iIntValue3);
                            C۰۰۳۴f r3 = a3.f۲۹۱۹a;
                            if (iMax <= r3.f۴۶۳a.length()) {
                                if (zBooleanValue || iIntValue2 == iIntValue3) {
                                    z4.t(false);
                                    z4.r(e3);
                                } else {
                                    z4.h(true);
                                }
                                ((O) obj4).f۱۱۸۳۵t.i(new A(r3, c.u(iIntValue2, iIntValue3), (I) null));
                            }
                        }
                        z4.t(false);
                        z4.r(e3);
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }
}
