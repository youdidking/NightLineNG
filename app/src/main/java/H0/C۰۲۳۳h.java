package H0;

/* JADX INFO: renamed from: H0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۳۳h implements InterfaceC۰۲۳۴i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۲۹۸۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۲۹۸۱b;

    public C۰۲۳۳h(int i3, int i4) {
        this.f۲۹۸۰a = i3;
        this.f۲۹۸۱b = i4;
        if (i3 < 0 || i4 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i3 + " and " + i4 + " respectively.").toString());
        }
    }

    @Override // H0.InterfaceC۰۲۳۴i
    public final void a(C۰۲۳۵j r8) {
        int i3 = 0;
        for (int i4 = 0; i4 < this.f۲۹۸۰a; i4++) {
            int i5 = i3 + 1;
            int i6 = r8.f۲۹۸۳b;
            if (i6 <= i5) {
                i3 = i6;
                break;
            }
            i3 = (Character.isHighSurrogate(r8.b((i6 - i5) + (-1))) && Character.isLowSurrogate(r8.b(r8.f۲۹۸۳b - i5))) ? i3 + 2 : i5;
        }
        int iB = 0;
        for (int i7 = 0; i7 < this.f۲۹۸۱b; i7++) {
            int i8 = iB + 1;
            int i9 = r8.f۲۹۸۴c + i8;
            D0.f fVar = r8.f۲۹۸۲a;
            if (i9 >= fVar.b()) {
                iB = fVar.b() - r8.f۲۹۸۴c;
                break;
            }
            iB = (Character.isHighSurrogate(r8.b((r8.f۲۹۸۴c + i8) + (-1))) && Character.isLowSurrogate(r8.b(r8.f۲۹۸۴c + i8))) ? iB + 2 : i8;
        }
        int i10 = r8.f۲۹۸۴c;
        r8.a(i10, iB + i10);
        int i11 = r8.f۲۹۸۳b;
        r8.a(i11 - i3, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۳۳h)) {
            return false;
        }
        C۰۲۳۳h r5 = (C۰۲۳۳h) obj;
        return this.f۲۹۸۰a == r5.f۲۹۸۰a && this.f۲۹۸۱b == r5.f۲۹۸۱b;
    }

    public final int hashCode() {
        return (this.f۲۹۸۰a * 31) + this.f۲۹۸۱b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb.append(this.f۲۹۸۰a);
        sb.append(", lengthAfterCursor=");
        return A.k.j(sb, this.f۲۹۸۱b, ')');
    }
}
