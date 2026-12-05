package E;

import B.C۰۰۱۵l;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import p۰۵۸r.AbstractC۰۷۵۶p;
import p۰۶۴t.C۰۸۰۵h;
import p۰۶۵t0.C۰۸۲۵i0;

/* JADX INFO: renamed from: E.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۹۵l0 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۴۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۴۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۵۴۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۰۹۵l0(int i3, int i4, Object obj) {
        super(2);
        this.f۱۵۴۳i = i4;
        this.f۱۵۴۵k = obj;
        this.f۱۵۴۴j = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        Number number = (Number) obj2;
        switch (this.f۱۵۴۳i) {
            case 0:
                number.intValue();
                ((C۰۰۹۸m0) this.f۱۵۴۵k).a(C۰۱۸۱d.Z(this.f۱۵۴۴j | 1), r4);
                break;
            case 1:
                number.intValue();
                ((Q0.r) this.f۱۵۴۵k).a(C۰۱۸۱d.Z(this.f۱۵۴۴j | 1), r4);
                break;
            case 2:
                number.intValue();
                ((Q0.w) this.f۱۵۴۵k).a(C۰۱۸۱d.Z(this.f۱۵۴۴j | 1), r4);
                break;
            case 3:
                number.intValue();
                ((p۰۴۲m.H) this.f۱۵۴۵k).a(C۰۱۸۱d.Z(this.f۱۵۴۴j | 1), r4);
                break;
            case 4:
                number.intValue();
                AbstractC۰۷۵۶p.a((T.q) this.f۱۵۴۵k, r4, C۰۱۸۱d.Z(this.f۱۵۴۴j | 1));
                break;
            case 5:
                if ((number.intValue() & 3) == 2 && r4.F()) {
                    r4.U();
                } else {
                    p۰۶۱s.i iVar = (p۰۶۱s.i) this.f۱۵۴۵k;
                    C۰۰۱۵l r3 = iVar.f۱۰۳۳۹b.f۱۰۳۳۳a;
                    int i3 = this.f۱۵۴۴j;
                    C۰۸۰۵h r5 = r3.f(i3);
                    int i4 = i3 - r5.f۱۰۹۵۱a;
                    ((p۰۶۱s.f) r5.f۱۰۹۵۳c).f۱۰۳۳۲c.e(iVar.f۱۰۳۴۰c, Integer.valueOf(i4), r4, 0);
                }
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                number.intValue();
                X.d.e((P.a) ((p۰۴۱l2.f) this.f۱۵۴۵k), r4, C۰۱۸۱d.Z(this.f۱۵۴۴j | 1));
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                number.intValue();
                ((C۰۸۲۵i0) this.f۱۵۴۵k).a(C۰۱۸۱d.Z(this.f۱۵۴۴j | 1), r4);
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                number.intValue();
                X.k.c((p۰۶۶t1.o) this.f۱۵۴۵k, r4, C۰۱۸۱d.Z(this.f۱۵۴۴j | 1));
                break;
            default:
                number.intValue();
                p۰۷۹x.L.e((B.Z) this.f۱۵۴۵k, r4, C۰۱۸۱d.Z(this.f۱۵۴۴j | 1));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
