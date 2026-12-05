package H0;

/* JADX INFO: renamed from: H0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۳۲g implements InterfaceC۰۲۳۴i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۹۷۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۲۹۷۹b;

    public C۰۲۳۲g(int i3, int i4) {
        this.f۲۹۷۸a = i3;
        this.f۲۹۷۹b = i4;
        if (i3 < 0 || i4 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i4 + " respectively.").toString());
        }
    }

    @Override // H0.InterfaceC۰۲۳۴i
    public final void a(C۰۲۳۵j r4) {
        int i3 = r4.f۲۹۸۴c;
        int i4 = this.f۲۹۷۹b;
        int iB = i3 + i4;
        int i5 = (i3 ^ iB) & (i4 ^ iB);
        D0.f fVar = r4.f۲۹۸۲a;
        if (i5 < 0) {
            iB = fVar.b();
        }
        r4.a(r4.f۲۹۸۴c, Math.min(iB, fVar.b()));
        int i6 = r4.f۲۹۸۳b;
        int i7 = this.f۲۹۷۸a;
        int i8 = i6 - i7;
        if (((i6 ^ i8) & (i7 ^ i6)) < 0) {
            i8 = 0;
        }
        r4.a(Math.max(0, i8), r4.f۲۹۸۳b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۳۲g)) {
            return false;
        }
        C۰۲۳۲g r5 = (C۰۲۳۲g) obj;
        return this.f۲۹۷۸a == r5.f۲۹۷۸a && this.f۲۹۷۹b == r5.f۲۹۷۹b;
    }

    public final int hashCode() {
        return (this.f۲۹۷۸a * 31) + this.f۲۹۷۹b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.f۲۹۷۸a);
        sb.append(", lengthAfterCursor=");
        return A.k.j(sb, this.f۲۹۷۹b, ')');
    }
}
