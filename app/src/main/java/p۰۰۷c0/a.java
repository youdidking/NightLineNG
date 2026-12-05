package p۰۰۷c0;

import N0.b;
import N0.k;
import Z.f;
import p۰۰۱a0.r;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f۷۸۷۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f۷۸۷۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f۷۸۷۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f۷۸۸۰d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.f۷۸۷۷a, aVar.f۷۸۷۷a) && this.f۷۸۷۸b == aVar.f۷۸۷۸b && j.a(this.f۷۸۷۹c, aVar.f۷۸۷۹c) && f.a(this.f۷۸۸۰d, aVar.f۷۸۸۰d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f۷۸۸۰d) + ((this.f۷۸۷۹c.hashCode() + ((this.f۷۸۷۸b.hashCode() + (this.f۷۸۷۷a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f۷۸۷۷a + ", layoutDirection=" + this.f۷۸۷۸b + ", canvas=" + this.f۷۸۷۹c + ", size=" + ((Object) f.f(this.f۷۸۸۰d)) + ')';
    }
}
