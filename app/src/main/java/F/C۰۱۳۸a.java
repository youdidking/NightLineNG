package F;

/* JADX INFO: renamed from: F.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۳۸a implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.c f۱۹۷۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T.c f۱۹۸۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۹۸۱c;

    public C۰۱۳۸a(T.g gVar, T.g gVar2, int i3) {
        this.f۱۹۷۹a = gVar;
        this.f۱۹۸۰b = gVar2;
        this.f۱۹۸۱c = i3;
    }

    @Override // F.E
    public final int a(N0.i iVar, long j3, int i3, N0.k kVar) {
        int i4 = iVar.f۴۶۰۴c;
        int i5 = iVar.f۴۶۰۲a;
        int iA = this.f۱۹۸۰b.a(0, i4 - i5, kVar);
        int i6 = -this.f۱۹۷۹a.a(0, i3, kVar);
        N0.k kVar2 = N0.k.f۴۶۰۷h;
        int i7 = this.f۱۹۸۱c;
        if (kVar != kVar2) {
            i7 = -i7;
        }
        return i5 + iA + i6 + i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۱۳۸a)) {
            return false;
        }
        C۰۱۳۸a r5 = (C۰۱۳۸a) obj;
        return p۰۴۵m2.j.a(this.f۱۹۷۹a, r5.f۱۹۷۹a) && p۰۴۵m2.j.a(this.f۱۹۸۰b, r5.f۱۹۸۰b) && this.f۱۹۸۱c == r5.f۱۹۸۱c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۹۸۱c) + ((this.f۱۹۸۰b.hashCode() + (this.f۱۹۷۹a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(menuAlignment=");
        sb.append(this.f۱۹۷۹a);
        sb.append(", anchorAlignment=");
        sb.append(this.f۱۹۸۰b);
        sb.append(", offset=");
        return A.k.j(sb, this.f۱۹۸۱c, ')');
    }
}
