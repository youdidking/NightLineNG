package p۰۰۱a0;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: renamed from: a0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۵۱h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f۶۹۵۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۶۹۵۸b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Shader f۶۹۵۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C۰۴۵۶m f۶۹۶۰d;

    public C۰۴۵۱h(Paint paint) {
        this.f۶۹۵۷a = paint;
    }

    public final int a() {
        Paint.Cap strokeCap = this.f۶۹۵۷a.getStrokeCap();
        int i3 = strokeCap == null ? -1 : AbstractC۰۴۵۲i.f۶۹۶۱a[strokeCap.ordinal()];
        if (i3 == 1) {
            return 0;
        }
        if (i3 != 2) {
            return i3 != 3 ? 0 : 2;
        }
        return 1;
    }

    public final int b() {
        Paint.Join strokeJoin = this.f۶۹۵۷a.getStrokeJoin();
        int i3 = strokeJoin == null ? -1 : AbstractC۰۴۵۲i.f۶۹۶۲b[strokeJoin.ordinal()];
        if (i3 == 1) {
            return 0;
        }
        if (i3 != 2) {
            return i3 != 3 ? 0 : 1;
        }
        return 2;
    }

    public final void c(float f3) {
        this.f۶۹۵۷a.setAlpha((int) Math.rint(f3 * 255.0f));
    }

    public final void d(int i3) {
        if (K.o(this.f۶۹۵۸b, i3)) {
            return;
        }
        this.f۶۹۵۸b = i3;
        int i4 = Build.VERSION.SDK_INT;
        Paint paint = this.f۶۹۵۷a;
        if (i4 >= 29) {
            T.f۶۹۴۶a.a(paint, i3);
        } else {
            paint.setXfermode(new PorterDuffXfermode(K.F(i3)));
        }
    }

    public final void e(long j3) {
        this.f۶۹۵۷a.setColor(K.C(j3));
    }

    public final void f(C۰۴۵۶m r3) {
        this.f۶۹۶۰d = r3;
        this.f۶۹۵۷a.setColorFilter(r3 != null ? r3.f۶۹۶۷a : null);
    }

    public final void g(int i3) {
        this.f۶۹۵۷a.setFilterBitmap(!K.q(i3, 0));
    }

    public final void h(Shader shader) {
        this.f۶۹۵۹c = shader;
        this.f۶۹۵۷a.setShader(shader);
    }

    public final void i(int i3) {
        Paint.Cap cap;
        if (K.r(i3, 2)) {
            cap = Paint.Cap.SQUARE;
        } else if (K.r(i3, 1)) {
            cap = Paint.Cap.ROUND;
        } else {
            K.r(i3, 0);
            cap = Paint.Cap.BUTT;
        }
        this.f۶۹۵۷a.setStrokeCap(cap);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public final void j(int i3) {
        Paint.Join join;
        if (K.s(i3, 0)) {
            join = Paint.Join.MITER;
        } else if (K.s(i3, 2)) {
            join = Paint.Join.BEVEL;
        } else if (K.s(i3, 1)) {
            join = Paint.Join.ROUND;
        } else {
            join = Paint.Join.MITER;
        }
        this.f۶۹۵۷a.setStrokeJoin(join);
    }

    public final void k(float f3) {
        this.f۶۹۵۷a.setStrokeWidth(f3);
    }

    public final void l(int i3) {
        this.f۶۹۵۷a.setStyle(i3 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
