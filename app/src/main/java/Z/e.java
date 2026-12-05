package Z;

import X.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۶۸۰۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۶۸۰۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۶۸۰۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۶۸۰۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f۶۸۰۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۶۸۰۵f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f۶۸۰۶g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f۶۸۰۷h;

    static {
        long j3 = a.f۶۷۸۸a;
        k.b(a.b(j3), a.c(j3));
    }

    public e(float f3, float f4, float f5, float f6, long j3, long j4, long j5, long j6) {
        this.f۶۸۰۰a = f3;
        this.f۶۸۰۱b = f4;
        this.f۶۸۰۲c = f5;
        this.f۶۸۰۳d = f6;
        this.f۶۸۰۴e = j3;
        this.f۶۸۰۵f = j4;
        this.f۶۸۰۶g = j5;
        this.f۶۸۰۷h = j6;
    }

    public final float a() {
        return this.f۶۸۰۳d - this.f۶۸۰۱b;
    }

    public final float b() {
        return this.f۶۸۰۲c - this.f۶۸۰۰a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f۶۸۰۰a, eVar.f۶۸۰۰a) == 0 && Float.compare(this.f۶۸۰۱b, eVar.f۶۸۰۱b) == 0 && Float.compare(this.f۶۸۰۲c, eVar.f۶۸۰۲c) == 0 && Float.compare(this.f۶۸۰۳d, eVar.f۶۸۰۳d) == 0 && a.a(this.f۶۸۰۴e, eVar.f۶۸۰۴e) && a.a(this.f۶۸۰۵f, eVar.f۶۸۰۵f) && a.a(this.f۶۸۰۶g, eVar.f۶۸۰۶g) && a.a(this.f۶۸۰۷h, eVar.f۶۸۰۷h);
    }

    public final int hashCode() {
        int iA = H.a(this.f۶۸۰۳d, H.a(this.f۶۸۰۲c, H.a(this.f۶۸۰۱b, Float.hashCode(this.f۶۸۰۰a) * 31, 31), 31), 31);
        int i3 = a.f۶۷۸۹b;
        return Long.hashCode(this.f۶۸۰۷h) + H.b(H.b(H.b(iA, 31, this.f۶۸۰۴e), 31, this.f۶۸۰۵f), 31, this.f۶۸۰۶g);
    }

    public final String toString() {
        String str = Y0.d.U(this.f۶۸۰۰a) + ", " + Y0.d.U(this.f۶۸۰۱b) + ", " + Y0.d.U(this.f۶۸۰۲c) + ", " + Y0.d.U(this.f۶۸۰۳d);
        long j3 = this.f۶۸۰۴e;
        long j4 = this.f۶۸۰۵f;
        boolean zA = a.a(j3, j4);
        long j5 = this.f۶۸۰۶g;
        long j6 = this.f۶۸۰۷h;
        if (!zA || !a.a(j4, j5) || !a.a(j5, j6)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) a.d(j3)) + ", topRight=" + ((Object) a.d(j4)) + ", bottomRight=" + ((Object) a.d(j5)) + ", bottomLeft=" + ((Object) a.d(j6)) + ')';
        }
        if (a.b(j3) == a.c(j3)) {
            return "RoundRect(rect=" + str + ", radius=" + Y0.d.U(a.b(j3)) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + Y0.d.U(a.b(j3)) + ", y=" + Y0.d.U(a.c(j3)) + ')';
    }
}
