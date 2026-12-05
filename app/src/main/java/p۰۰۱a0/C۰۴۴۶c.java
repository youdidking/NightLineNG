package p۰۰۱a0;

import Z.c;
import Z.d;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: a0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۴۶c implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f۶۹۴۸a = AbstractC۰۴۴۷d.f۶۹۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f۶۹۴۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f۶۹۵۰c;

    @Override // p۰۰۱a0.r
    public final void a(float f3, float f4, float f5, float f6, float f7, float f8, C۰۴۵۱h r15) {
        this.f۶۹۴۸a.drawRoundRect(f3, f4, f5, f6, f7, f8, r15.f۶۹۵۷a);
    }

    @Override // p۰۰۱a0.r
    public final void b() {
        this.f۶۹۴۸a.restore();
    }

    @Override // p۰۰۱a0.r
    public final void c(long j3, long j4, C۰۴۵۱h r11) {
        this.f۶۹۴۸a.drawLine(c.d(j3), c.e(j3), c.d(j4), c.e(j4), r11.f۶۹۵۷a);
    }

    @Override // p۰۰۱a0.r
    public final void d(J j3, C۰۴۵۱h r4) {
        Canvas canvas = this.f۶۹۴۸a;
        if (!(j3 instanceof C۰۴۵۳j)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C۰۴۵۳j) j3).f۶۹۶۳a, r4.f۶۹۵۷a);
    }

    @Override // p۰۰۱a0.r
    public final void e(float f3, float f4) {
        this.f۶۹۴۸a.scale(f3, f4);
    }

    @Override // p۰۰۱a0.r
    public final void f() {
        this.f۶۹۴۸a.save();
    }

    @Override // p۰۰۱a0.r
    public final void g(float f3, long j3, C۰۴۵۱h r6) {
        this.f۶۹۴۸a.drawCircle(c.d(j3), c.e(j3), f3, r6.f۶۹۵۷a);
    }

    @Override // p۰۰۱a0.r
    public final void h() {
        K.n(this.f۶۹۴۸a, false);
    }

    @Override // p۰۰۱a0.r
    public final void i(C۰۴۵۰g r13, long j3, long j4, long j5, long j6, C۰۴۵۱h r22) {
        if (this.f۶۹۴۹b == null) {
            this.f۶۹۴۹b = new Rect();
            this.f۶۹۵۰c = new Rect();
        }
        Canvas canvas = this.f۶۹۴۸a;
        Bitmap bitmapL = K.l(r13);
        Rect rect = this.f۶۹۴۹b;
        j.c(rect);
        int i3 = (int) (j3 >> 32);
        rect.left = i3;
        int i4 = (int) (j3 & 4294967295L);
        rect.top = i4;
        rect.right = i3 + ((int) (j4 >> 32));
        rect.bottom = i4 + ((int) (j4 & 4294967295L));
        Rect rect2 = this.f۶۹۵۰c;
        j.c(rect2);
        int i5 = (int) (j5 >> 32);
        rect2.left = i5;
        int i6 = (int) (j5 & 4294967295L);
        rect2.top = i6;
        rect2.right = i5 + ((int) (j6 >> 32));
        rect2.bottom = i6 + ((int) (j6 & 4294967295L));
        canvas.drawBitmap(bitmapL, rect, rect2, r22.f۶۹۵۷a);
    }

    @Override // p۰۰۱a0.r
    public final void j(d dVar, C۰۴۵۱h r9) {
        Canvas canvas = this.f۶۹۴۸a;
        Paint paint = r9.f۶۹۵۷a;
        canvas.saveLayer(dVar.f۶۷۹۶a, dVar.f۶۷۹۷b, dVar.f۶۷۹۸c, dVar.f۶۷۹۹d, paint, 31);
    }

    @Override // p۰۰۱a0.r
    public final void k(float f3, float f4, float f5, float f6, C۰۴۵۱h r11) {
        this.f۶۹۴۸a.drawRect(f3, f4, f5, f6, r11.f۶۹۵۷a);
    }

    @Override // p۰۰۱a0.r
    public final void l(float f3, float f4, float f5, float f6, float f7, float f8, C۰۴۵۱h r17) {
        this.f۶۹۴۸a.drawArc(f3, f4, f5, f6, f7, f8, false, r17.f۶۹۵۷a);
    }

    @Override // p۰۰۱a0.r
    public final void m(C۰۴۵۰g r3, long j3, C۰۴۵۱h r6) {
        this.f۶۹۴۸a.drawBitmap(K.l(r3), c.d(j3), c.e(j3), r6.f۶۹۵۷a);
    }

    @Override // p۰۰۱a0.r
    public final void o(float[] fArr) {
        int i3 = 0;
        while (i3 < 4) {
            int i4 = 0;
            while (i4 < 4) {
                if (fArr[(i3 * 4) + i4] != (i3 == i4 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    K.w(matrix, fArr);
                    this.f۶۹۴۸a.concat(matrix);
                    return;
                }
                i4++;
            }
            i3++;
        }
    }

    @Override // p۰۰۱a0.r
    public final void p() {
        K.n(this.f۶۹۴۸a, true);
    }

    @Override // p۰۰۱a0.r
    public final void q(J j3, int i3) {
        Canvas canvas = this.f۶۹۴۸a;
        if (!(j3 instanceof C۰۴۵۳j)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C۰۴۵۳j) j3).f۶۹۶۳a, i3 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p۰۰۱a0.r
    public final void s(float f3, float f4, float f5, float f6, int i3) {
        this.f۶۹۴۸a.clipRect(f3, f4, f5, f6, i3 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // p۰۰۱a0.r
    public final void t(float f3, float f4) {
        this.f۶۹۴۸a.translate(f3, f4);
    }

    @Override // p۰۰۱a0.r
    public final void u() {
        this.f۶۹۴۸a.rotate(45.0f);
    }

    public final Canvas v() {
        return this.f۶۹۴۸a;
    }

    public final void w(Canvas canvas) {
        this.f۶۹۴۸a = canvas;
    }
}
