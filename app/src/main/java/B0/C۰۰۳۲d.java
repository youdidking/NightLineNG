package B0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: B0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۳۲d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۴۵۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۶۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۴۶۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۶۲d;

    public C۰۰۳۲d(int i3, int i4, Object obj) {
        this(obj, i3, i4, "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۳۲d)) {
            return false;
        }
        C۰۰۳۲d r5 = (C۰۰۳۲d) obj;
        return p۰۴۵m2.j.a(this.f۴۵۹a, r5.f۴۵۹a) && this.f۴۶۰b == r5.f۴۶۰b && this.f۴۶۱c == r5.f۴۶۱c && p۰۴۵m2.j.a(this.f۴۶۲d, r5.f۴۶۲d);
    }

    public final int hashCode() {
        Object obj = this.f۴۵۹a;
        return this.f۴۶۲d.hashCode() + AbstractC۰۶۲۱j.a(this.f۴۶۱c, AbstractC۰۶۲۱j.a(this.f۴۶۰b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.f۴۵۹a + ", start=" + this.f۴۶۰b + ", end=" + this.f۴۶۱c + ", tag=" + this.f۴۶۲d + ')';
    }

    public C۰۰۳۲d(Object obj, int i3, int i4, String str) {
        this.f۴۵۹a = obj;
        this.f۴۶۰b = i3;
        this.f۴۶۱c = i4;
        this.f۴۶۲d = str;
        if (i3 > i4) {
            throw new IllegalArgumentException("Reversed range is not supported".toString());
        }
    }
}
