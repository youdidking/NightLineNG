package E;

import B0.C۰۰۲۹a;
import android.graphics.Matrix;
import android.graphics.Path;
import p۰۰۱a0.C۰۴۵۳j;

/* JADX INFO: renamed from: E.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۶۵b0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۸۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۲۸۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۸۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۸۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۶۵b0(int i3, p۰۵۶q0.P p3, int i4) {
        super(1);
        this.f۱۲۸۰i = 0;
        this.f۱۲۸۲k = i3;
        this.f۱۲۸۱j = p3;
        this.f۱۲۸۳l = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۲۸۰i) {
            case 0:
                p۰۵۶q0.P p3 = (p۰۵۶q0.P) this.f۱۲۸۱j;
                p۰۵۶q0.O.d((p۰۵۶q0.O) obj, p3, p۰۵۳o2.a.r0((this.f۱۲۸۲k - p3.f۱۰۰۴۴h) / 2.0f), p۰۵۳o2.a.r0((this.f۱۲۸۳l - p3.f۱۰۰۴۵i) / 2.0f));
                return Y1.n.f۶۷۷۲a;
            case 1:
                p۰۵۶q0.O.g((p۰۵۶q0.O) obj, (p۰۵۶q0.P) this.f۱۲۸۱j, this.f۱۲۸۲k, this.f۱۲۸۳l);
                return Y1.n.f۶۷۷۲a;
            case 2:
                p۰۵۶q0.O.d((p۰۵۶q0.O) obj, (p۰۵۶q0.P) this.f۱۲۸۱j, this.f۱۲۸۲k, this.f۱۲۸۳l);
                return Y1.n.f۶۷۷۲a;
            case 3:
                p۰۵۶q0.O.d((p۰۵۶q0.O) obj, (p۰۵۶q0.P) this.f۱۲۸۱j, -this.f۱۲۸۲k, -this.f۱۲۸۳l);
                return Y1.n.f۶۷۷۲a;
            default:
                B0.q qVar = (B0.q) obj;
                C۰۰۲۹a r3 = qVar.f۵۰۲a;
                int iB = qVar.b(this.f۱۲۸۲k);
                int iB2 = qVar.b(this.f۱۲۸۳l);
                CharSequence charSequence = r3.f۴۴۹e;
                if (iB < 0 || iB > iB2 || iB2 > charSequence.length()) {
                    throw new IllegalArgumentException(("start(" + iB + ") or end(" + iB2 + ") is out of range [0.." + charSequence.length() + "], or start > end!").toString());
                }
                Path path = new Path();
                C0.G g3 = r3.f۴۴۸d;
                g3.f۶۷۵f.getSelectionPath(iB, iB2, path);
                int i3 = g3.f۶۷۷h;
                if (i3 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i3);
                }
                long jG = X.d.g(0.0f, qVar.f۵۰۷f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(Z.c.d(jG), Z.c.e(jG));
                path.transform(matrix);
                ((C۰۴۵۳j) ((p۰۰۱a0.J) this.f۱۲۸۱j)).f۶۹۶۳a.addPath(path, Z.c.d(0L), Z.c.e(0L));
                return Y1.n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۰۶۵b0(Object obj, int i3, int i4, int i5) {
        super(1);
        this.f۱۲۸۰i = i5;
        this.f۱۲۸۱j = obj;
        this.f۱۲۸۲k = i3;
        this.f۱۲۸۳l = i4;
    }
}
