package B0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: B0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۳۰b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۴۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۵۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۴۵۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۵۴d;

    public /* synthetic */ C۰۰۳۰b(int i3, int i4, Object obj) {
        this(obj, i3, i4, "");
    }

    public final C۰۰۳۲d a(int i3) {
        int i4 = this.f۴۵۳c;
        if (i4 != Integer.MIN_VALUE) {
            i3 = i4;
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first".toString());
        }
        return new C۰۰۳۲d(this.f۴۵۱a, this.f۴۵۲b, i3, this.f۴۵۴d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۳۰b)) {
            return false;
        }
        C۰۰۳۰b r5 = (C۰۰۳۰b) obj;
        return p۰۴۵m2.j.a(this.f۴۵۱a, r5.f۴۵۱a) && this.f۴۵۲b == r5.f۴۵۲b && this.f۴۵۳c == r5.f۴۵۳c && p۰۴۵m2.j.a(this.f۴۵۴d, r5.f۴۵۴d);
    }

    public final int hashCode() {
        Object obj = this.f۴۵۱a;
        return this.f۴۵۴d.hashCode() + AbstractC۰۶۲۱j.a(this.f۴۵۳c, AbstractC۰۶۲۱j.a(this.f۴۵۲b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "MutableRange(item=" + this.f۴۵۱a + ", start=" + this.f۴۵۲b + ", end=" + this.f۴۵۳c + ", tag=" + this.f۴۵۴d + ')';
    }

    public C۰۰۳۰b(Object obj, int i3, int i4, String str) {
        this.f۴۵۱a = obj;
        this.f۴۵۲b = i3;
        this.f۴۵۳c = i4;
        this.f۴۵۴d = str;
    }
}
