package H0;

/* JADX INFO: loaded from: classes.dex */
public final class z implements InterfaceC۰۲۳۴i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۳۰۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۳۰۱۴b;

    public z(int i3, int i4) {
        this.f۳۰۱۳a = i3;
        this.f۳۰۱۴b = i4;
    }

    @Override // H0.InterfaceC۰۲۳۴i
    public final void a(C۰۲۳۵j r5) {
        int iS = X.k.s(this.f۳۰۱۳a, 0, r5.f۲۹۸۲a.b());
        int iS2 = X.k.s(this.f۳۰۱۴b, 0, r5.f۲۹۸۲a.b());
        if (iS < iS2) {
            r5.f(iS, iS2);
        } else {
            r5.f(iS2, iS);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f۳۰۱۳a == zVar.f۳۰۱۳a && this.f۳۰۱۴b == zVar.f۳۰۱۴b;
    }

    public final int hashCode() {
        return (this.f۳۰۱۳a * 31) + this.f۳۰۱۴b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.f۳۰۱۳a);
        sb.append(", end=");
        return A.k.j(sb, this.f۳۰۱۴b, ')');
    }
}
