package p۰۵۸r;

import N0.e;
import N0.k;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class N implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۱۰۱۶۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۱۰۱۶۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۱۰۱۶۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۱۰۱۶۴d;

    public N(float f3, float f4, float f5, float f6) {
        this.f۱۰۱۶۱a = f3;
        this.f۱۰۱۶۲b = f4;
        this.f۱۰۱۶۳c = f5;
        this.f۱۰۱۶۴d = f6;
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative".toString());
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative".toString());
        }
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative".toString());
        }
        if (f6 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative".toString());
        }
    }

    @Override // p۰۵۸r.M
    public final float a(k kVar) {
        return kVar == k.f۴۶۰۷h ? this.f۱۰۱۶۳c : this.f۱۰۱۶۱a;
    }

    @Override // p۰۵۸r.M
    public final float b() {
        return this.f۱۰۱۶۴d;
    }

    @Override // p۰۵۸r.M
    public final float c(k kVar) {
        return kVar == k.f۴۶۰۷h ? this.f۱۰۱۶۱a : this.f۱۰۱۶۳c;
    }

    @Override // p۰۵۸r.M
    public final float d() {
        return this.f۱۰۱۶۲b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof N)) {
            return false;
        }
        N n3 = (N) obj;
        return e.a(this.f۱۰۱۶۱a, n3.f۱۰۱۶۱a) && e.a(this.f۱۰۱۶۲b, n3.f۱۰۱۶۲b) && e.a(this.f۱۰۱۶۳c, n3.f۱۰۱۶۳c) && e.a(this.f۱۰۱۶۴d, n3.f۱۰۱۶۴d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f۱۰۱۶۴d) + H.a(this.f۱۰۱۶۳c, H.a(this.f۱۰۱۶۲b, Float.hashCode(this.f۱۰۱۶۱a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) e.b(this.f۱۰۱۶۱a)) + ", top=" + ((Object) e.b(this.f۱۰۱۶۲b)) + ", end=" + ((Object) e.b(this.f۱۰۱۶۳c)) + ", bottom=" + ((Object) e.b(this.f۱۰۱۶۴d)) + ')';
    }
}
