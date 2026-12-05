package F;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;
import p۰۷۹x.AbstractC۰۸۸۷d;

/* JADX INFO: loaded from: classes.dex */
public final class M extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۹۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۱۹۲۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۹۳۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ M(int i3, long j3, Object obj) {
        super(2);
        this.f۱۹۲۸i = i3;
        this.f۱۹۲۹j = j3;
        this.f۱۹۳۰k = obj;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f۱۹۲۸i;
        C۰۲۰۷q r11 = (C۰۲۰۷q) obj;
        int iIntValue = ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                if ((iIntValue & 3) == 2 && r11.F()) {
                    r11.U();
                } else {
                    U.c(this.f۱۹۲۹j, (p۰۴۱l2.e) this.f۱۹۳۰k, r11, 0);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                if ((iIntValue & 3) == 2 && r11.F()) {
                    r11.U();
                } else {
                    U.c(this.f۱۹۲۹j, (p۰۴۱l2.e) this.f۱۹۳۰k, r11, 0);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                if ((iIntValue & 3) == 2 && r11.F()) {
                    r11.U();
                } else {
                    long j3 = this.f۱۹۲۹j;
                    if (j3 != 9205357640488583168L) {
                        r11.Z(1828881000);
                        T.q qVarH = androidx.compose.foundation.layout.c.h((T.q) this.f۱۹۳۰k, Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), 0.0f, 0.0f, 12);
                        p۰۵۶q0.H hE = AbstractC۰۷۵۶p.e(T.b.f۶۴۴۲i, false);
                        int i4 = r11.f۲۸۱۰P;
                        InterfaceC۰۲۰۶p0 r3 = r11.n();
                        T.q qVarD = T.a.d(r11, qVarH);
                        InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
                        C۰۷۸۰o r4 = C۰۷۷۵j.f۱۰۶۹۵b;
                        if (!(r11.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                            C۰۱۸۱d.J();
                            throw null;
                        }
                        r11.d0();
                        if (r11.f۲۸۰۹O) {
                            r11.m(r4);
                        } else {
                            r11.m0();
                        }
                        C۰۱۸۱d.V(r11, hE, C۰۷۷۵j.f۱۰۶۹۸e);
                        C۰۱۸۱d.V(r11, r3, C۰۷۷۵j.f۱۰۶۹۷d);
                        C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۹f;
                        if (r11.f۲۸۰۹O || !p۰۴۵m2.j.a(r11.P(), Integer.valueOf(i4))) {
                            A.k.p(i4, r11, i4, r5);
                        }
                        C۰۱۸۱d.V(r11, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
                        AbstractC۰۸۸۷d.b(null, r11, 0, 1);
                        r11.r(true);
                    } else {
                        r11.Z(1829217412);
                        AbstractC۰۸۸۷d.b((T.q) this.f۱۹۳۰k, r11, 0, 0);
                    }
                    r11.r(false);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
