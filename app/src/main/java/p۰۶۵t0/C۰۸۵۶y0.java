package p۰۶۵t0;

import android.graphics.Matrix;
import p۰۰۱a0.E;
import p۰۰۱a0.K;
import p۰۴۱l2.e;

/* JADX INFO: renamed from: t0.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۵۶y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f۱۱۴۳۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f۱۱۴۴۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f۱۱۴۴۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f۱۱۴۴۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f۱۱۴۴۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۱۴۴۴f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۱۱۴۴۵g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۱۱۴۴۶h = true;

    public C۰۸۵۶y0(e eVar) {
        this.f۱۱۴۳۹a = eVar;
    }

    public final float[] a(Object obj) {
        float[] fArrA = this.f۱۱۴۴۳e;
        if (fArrA == null) {
            fArrA = E.a();
            this.f۱۱۴۴۳e = fArrA;
        }
        if (this.f۱۱۴۴۵g) {
            this.f۱۱۴۴۶h = M.s(b(obj), fArrA);
            this.f۱۱۴۴۵g = false;
        }
        if (this.f۱۱۴۴۶h) {
            return fArrA;
        }
        return null;
    }

    public final float[] b(Object obj) {
        float[] fArrA = this.f۱۱۴۴۲d;
        if (fArrA == null) {
            fArrA = E.a();
            this.f۱۱۴۴۲d = fArrA;
        }
        if (!this.f۱۱۴۴۴f) {
            return fArrA;
        }
        Matrix matrix = this.f۱۱۴۴۰b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f۱۱۴۴۰b = matrix;
        }
        this.f۱۱۴۳۹a.invoke(obj, matrix);
        Matrix matrix2 = this.f۱۱۴۴۱c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            K.x(matrix, fArrA);
            this.f۱۱۴۴۰b = matrix2;
            this.f۱۱۴۴۱c = matrix;
        }
        this.f۱۱۴۴۴f = false;
        return fArrA;
    }

    public final void c() {
        this.f۱۱۴۴۴f = true;
        this.f۱۱۴۴۵g = true;
    }
}
