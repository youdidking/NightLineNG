package p۰۰۴b0;

import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۷۷۱۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۷۷۱۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۷۷۱۸c;

    public c(String str, long j3, int i3) {
        this.f۷۷۱۶a = str;
        this.f۷۷۱۷b = j3;
        this.f۷۷۱۸c = i3;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i3 < -1 || i3 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i3);

    public abstract float b(int i3);

    public boolean c() {
        return false;
    }

    public abstract long d(float f3, float f4, float f5);

    public abstract float e(float f3, float f4, float f5);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f۷۷۱۸c == cVar.f۷۷۱۸c && j.a(this.f۷۷۱۶a, cVar.f۷۷۱۶a)) {
            return b.a(this.f۷۷۱۷b, cVar.f۷۷۱۷b);
        }
        return false;
    }

    public abstract long f(float f3, float f4, float f5, float f6, c cVar);

    public int hashCode() {
        int iHashCode = this.f۷۷۱۶a.hashCode() * 31;
        int i3 = b.f۷۷۱۵e;
        return H.b(iHashCode, 31, this.f۷۷۱۷b) + this.f۷۷۱۸c;
    }

    public final String toString() {
        return this.f۷۷۱۶a + " (id=" + this.f۷۷۱۸c + ", model=" + ((Object) b.b(this.f۷۷۱۷b)) + ')';
    }
}
