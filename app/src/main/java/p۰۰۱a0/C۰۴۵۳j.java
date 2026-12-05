package p۰۰۱a0;

import Z.d;
import android.graphics.Path;
import android.graphics.RectF;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: a0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۵۳j implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f۶۹۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f۶۹۶۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f۶۹۶۵c;

    public C۰۴۵۳j(Path path) {
        this.f۶۹۶۳a = path;
    }

    public final d c() {
        if (this.f۶۹۶۴b == null) {
            this.f۶۹۶۴b = new RectF();
        }
        RectF rectF = this.f۶۹۶۴b;
        j.c(rectF);
        this.f۶۹۶۳a.computeBounds(rectF, true);
        return new d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void d(float f3, float f4) {
        this.f۶۹۶۳a.lineTo(f3, f4);
    }

    public final boolean e(J j3, J j4, int i3) {
        Path.Op op;
        if (i3 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i3 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i3 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i3 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(j3 instanceof C۰۴۵۳j)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C۰۴۵۳j) j3).f۶۹۶۳a;
        if (j4 instanceof C۰۴۵۳j) {
            return this.f۶۹۶۳a.op(path, ((C۰۴۵۳j) j4).f۶۹۶۳a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void f() {
        this.f۶۹۶۳a.reset();
    }

    public final void g(int i3) {
        this.f۶۹۶۳a.setFillType(i3 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }
}
