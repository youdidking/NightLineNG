package D;

/* JADX INFO: renamed from: D.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۶۰h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۷۶۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۶۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۶۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۷۶۶d;

    public C۰۰۶۰h(float f3, float f4, float f5, float f6) {
        this.f۷۶۳a = f3;
        this.f۷۶۴b = f4;
        this.f۷۶۵c = f5;
        this.f۷۶۶d = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۰۶۰h)) {
            return false;
        }
        C۰۰۶۰h r5 = (C۰۰۶۰h) obj;
        return this.f۷۶۳a == r5.f۷۶۳a && this.f۷۶۴b == r5.f۷۶۴b && this.f۷۶۵c == r5.f۷۶۵c && this.f۷۶۶d == r5.f۷۶۶d;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۷۶۶d) + p۰۳۸l.H.a(this.f۷۶۵c, p۰۳۸l.H.a(this.f۷۶۴b, Float.hashCode(this.f۷۶۳a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.f۷۶۳a);
        sb.append(", focusedAlpha=");
        sb.append(this.f۷۶۴b);
        sb.append(", hoveredAlpha=");
        sb.append(this.f۷۶۵c);
        sb.append(", pressedAlpha=");
        return A.k.i(sb, this.f۷۶۶d, ')');
    }
}
