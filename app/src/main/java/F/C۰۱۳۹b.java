package F;

/* JADX INFO: renamed from: F.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۳۹b implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.h f۱۹۸۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T.h f۱۹۸۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۹۸۴c;

    public C۰۱۳۹b(T.h hVar, T.h hVar2, int i3) {
        this.f۱۹۸۲a = hVar;
        this.f۱۹۸۳b = hVar2;
        this.f۱۹۸۴c = i3;
    }

    @Override // F.F
    public final int a(N0.i iVar, long j3, int i3) {
        int iA = this.f۱۹۸۳b.a(0, iVar.a());
        return iVar.f۴۶۰۳b + iA + (-this.f۱۹۸۲a.a(0, i3)) + this.f۱۹۸۴c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۱۳۹b)) {
            return false;
        }
        C۰۱۳۹b r5 = (C۰۱۳۹b) obj;
        return p۰۴۵m2.j.a(this.f۱۹۸۲a, r5.f۱۹۸۲a) && p۰۴۵m2.j.a(this.f۱۹۸۳b, r5.f۱۹۸۳b) && this.f۱۹۸۴c == r5.f۱۹۸۴c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۹۸۴c) + ((this.f۱۹۸۳b.hashCode() + (this.f۱۹۸۲a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
        sb.append(this.f۱۹۸۲a);
        sb.append(", anchorAlignment=");
        sb.append(this.f۱۹۸۳b);
        sb.append(", offset=");
        return A.k.j(sb, this.f۱۹۸۴c, ')');
    }
}
