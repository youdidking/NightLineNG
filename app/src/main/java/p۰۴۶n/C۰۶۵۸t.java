package p۰۴۶n;

import N0.e;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.Q;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: n.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۵۸t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۹۵۰۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC۰۴۵۹p f۹۵۰۸b;

    public C۰۶۵۸t(float f3, Q q3) {
        this.f۹۵۰۷a = f3;
        this.f۹۵۰۸b = q3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۶۵۸t)) {
            return false;
        }
        C۰۶۵۸t r5 = (C۰۶۵۸t) obj;
        return e.a(this.f۹۵۰۷a, r5.f۹۵۰۷a) && j.a(this.f۹۵۰۸b, r5.f۹۵۰۸b);
    }

    public final int hashCode() {
        return this.f۹۵۰۸b.hashCode() + (Float.hashCode(this.f۹۵۰۷a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) e.b(this.f۹۵۰۷a)) + ", brush=" + this.f۹۵۰۸b + ')';
    }
}
