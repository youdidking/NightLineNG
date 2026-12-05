package F;

/* JADX INFO: loaded from: classes.dex */
public final class W implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.c f۱۹۷۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۹۷۶b = 0;

    public W(T.e eVar) {
        this.f۱۹۷۵a = eVar;
    }

    @Override // F.E
    public final int a(N0.i iVar, long j3, int i3, N0.k kVar) {
        int i4 = (int) (j3 >> 32);
        int i5 = this.f۱۹۷۶b;
        if (i3 >= i4 - (i5 * 2)) {
            return Math.round((1 + (kVar != N0.k.f۴۶۰۷h ? 0.0f * (-1) : 0.0f)) * ((i4 - i3) / 2.0f));
        }
        return X.k.s(this.f۱۹۷۵a.a(i3, i4, kVar), i5, (i4 - i5) - i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w3 = (W) obj;
        return p۰۴۵m2.j.a(this.f۱۹۷۵a, w3.f۱۹۷۵a) && this.f۱۹۷۶b == w3.f۱۹۷۶b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۹۷۶b) + (this.f۱۹۷۵a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(alignment=");
        sb.append(this.f۱۹۷۵a);
        sb.append(", margin=");
        return A.k.j(sb, this.f۱۹۷۶b, ')');
    }
}
