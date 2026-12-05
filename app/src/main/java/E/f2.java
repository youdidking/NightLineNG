package E;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public final class f2 extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۴۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۴۰۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۱۴۰۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۴۰۷l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f2(int i3, int i4, Object obj, Object obj2) {
        super(2);
        this.f۱۴۰۴i = i4;
        this.f۱۴۰۷l = obj;
        this.f۱۴۰۵j = obj2;
        this.f۱۴۰۶k = i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r4 = (C۰۲۰۷q) obj;
        Number number = (Number) obj2;
        switch (this.f۱۴۰۴i) {
            case 0:
                number.intValue();
                int iZ = C۰۱۸۱d.Z(this.f۱۴۰۶k | 1);
                h2.a((B0.J) this.f۱۴۰۷l, (P.a) ((p۰۴۱l2.e) this.f۱۴۰۵j), r4, iZ);
                break;
            case 1:
                number.intValue();
                C۰۲۱۱s0[] r5 = (C۰۲۱۱s0[]) this.f۱۴۰۷l;
                C۰۱۸۱d.b((C۰۲۱۱s0[]) Arrays.copyOf(r5, r5.length), (p۰۴۱l2.e) this.f۱۴۰۵j, r4, C۰۱۸۱d.Z(this.f۱۴۰۶k | 1));
                break;
            case 2:
                number.intValue();
                C۰۱۸۱d.a((C۰۲۱۱s0) this.f۱۴۰۷l, (p۰۴۱l2.e) this.f۱۴۰۵j, r4, C۰۱۸۱d.Z(this.f۱۴۰۶k | 1));
                break;
            case 3:
                number.intValue();
                ((P.a) this.f۱۴۰۷l).a(this.f۱۴۰۵j, r4, C۰۱۸۱d.Z(this.f۱۴۰۶k) | 1);
                break;
            case 4:
                number.intValue();
                ((p۰۴۲m.g0) this.f۱۴۰۷l).a(this.f۱۴۰۵j, r4, C۰۱۸۱d.Z(this.f۱۴۰۶k | 1));
                break;
            case 5:
                number.intValue();
                X.k.a((T.q) this.f۱۴۰۷l, (p۰۴۱l2.c) this.f۱۴۰۵j, r4, C۰۱۸۱d.Z(this.f۱۴۰۶k | 1));
                break;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                number.intValue();
                ((p۰۵۰o.i) this.f۱۴۰۷l).a((p۰۵۰o.b) this.f۱۴۰۵j, r4, C۰۱۸۱d.Z(this.f۱۴۰۶k | 1));
                break;
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                if ((number.intValue() & 3) == 2 && r4.F()) {
                    r4.U();
                } else {
                    ((p۰۶۱s.i) this.f۱۴۰۷l).a(this.f۱۴۰۶k, this.f۱۴۰۵j, r4, 0);
                }
                break;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                number.intValue();
                AndroidCompositionLocals_androidKt.a((C۰۸۴۵t) this.f۱۴۰۷l, (p۰۴۱l2.e) this.f۱۴۰۵j, r4, C۰۱۸۱d.Z(this.f۱۴۰۶k | 1));
                break;
            case 9:
                number.intValue();
                X.k.f((R.r) ((List) this.f۱۴۰۷l), (List) ((Collection) this.f۱۴۰۵j), r4, C۰۱۸۱d.Z(this.f۱۴۰۶k | 1));
                break;
            default:
                number.intValue();
                int iZ2 = C۰۱۸۱d.Z(this.f۱۴۰۶k | 1);
                p۰۷۹x.L.b((B.Z) this.f۱۴۰۷l, (P.a) ((p۰۴۱l2.e) this.f۱۴۰۵j), r4, iZ2);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(int i3, Object obj, p۰۶۱s.i iVar) {
        super(2);
        this.f۱۴۰۴i = 7;
        this.f۱۴۰۷l = iVar;
        this.f۱۴۰۶k = i3;
        this.f۱۴۰۵j = obj;
    }
}
