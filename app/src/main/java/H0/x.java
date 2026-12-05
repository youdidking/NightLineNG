package H0;

/* JADX INFO: loaded from: classes.dex */
public final class x implements InterfaceC۰۲۳۴i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۳۰۰۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۳۰۱۰b;

    public x(int i3, int i4) {
        this.f۳۰۰۹a = i3;
        this.f۳۰۱۰b = i4;
    }

    @Override // H0.InterfaceC۰۲۳۴i
    public final void a(C۰۲۳۵j r5) {
        if (r5.f۲۹۸۵d != -1) {
            r5.f۲۹۸۵d = -1;
            r5.f۲۹۸۶e = -1;
        }
        D0.f fVar = r5.f۲۹۸۲a;
        int iS = X.k.s(this.f۳۰۰۹a, 0, fVar.b());
        int iS2 = X.k.s(this.f۳۰۱۰b, 0, fVar.b());
        if (iS != iS2) {
            if (iS < iS2) {
                r5.e(iS, iS2);
            } else {
                r5.e(iS2, iS);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f۳۰۰۹a == xVar.f۳۰۰۹a && this.f۳۰۱۰b == xVar.f۳۰۱۰b;
    }

    public final int hashCode() {
        return (this.f۳۰۰۹a * 31) + this.f۳۰۱۰b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.f۳۰۰۹a);
        sb.append(", end=");
        return A.k.j(sb, this.f۳۰۱۰b, ')');
    }
}
