package F;

/* JADX INFO: loaded from: classes.dex */
public final class X implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.h f۱۹۷۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۹۷۸b;

    public X(T.h hVar, int i3) {
        this.f۱۹۷۷a = hVar;
        this.f۱۹۷۸b = i3;
    }

    @Override // F.F
    public final int a(N0.i iVar, long j3, int i3) {
        int i4 = (int) (j3 & 4294967295L);
        int i5 = this.f۱۹۷۸b;
        if (i3 < i4 - (i5 * 2)) {
            return X.k.s(this.f۱۹۷۷a.a(i3, i4), i5, (i4 - i5) - i3);
        }
        return Math.round((1 + 0.0f) * ((i4 - i3) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X)) {
            return false;
        }
        X x3 = (X) obj;
        return p۰۴۵m2.j.a(this.f۱۹۷۷a, x3.f۱۹۷۷a) && this.f۱۹۷۸b == x3.f۱۹۷۸b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۹۷۸b) + (this.f۱۹۷۷a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(alignment=");
        sb.append(this.f۱۹۷۷a);
        sb.append(", margin=");
        return A.k.j(sb, this.f۱۹۷۸b, ')');
    }
}
