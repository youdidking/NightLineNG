package H0;

import B0.C۰۰۳۴f;

/* JADX INFO: loaded from: classes.dex */
public final class y implements InterfaceC۰۲۳۴i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۳۴f f۳۰۱۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۳۰۱۲b;

    public y(String str, int i3) {
        this.f۳۰۱۱a = new C۰۰۳۴f(str, null, 6);
        this.f۳۰۱۲b = i3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d A[PHI: r0 r4
  0x001d: PHI (r0v9 int) = (r0v1 int), (r0v0 int) binds: [B:12:0x0035, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]
  0x001d: PHI (r4v5 java.lang.String) = (r4v3 java.lang.String), (r4v9 java.lang.String) binds: [B:12:0x0035, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // H0.InterfaceC۰۲۳۴i
    public final void a(C۰۲۳۵j r8) {
        String str;
        int i3 = r8.f۲۹۸۵d;
        boolean z3 = i3 != -1;
        C۰۰۳۴f r5 = this.f۳۰۱۱a;
        if (z3) {
            r8.d(i3, r8.f۲۹۸۶e, r5.f۴۶۳a);
            str = r5.f۴۶۳a;
            if (str.length() > 0) {
                r8.e(i3, str.length() + i3);
            }
        } else {
            i3 = r8.f۲۹۸۳b;
            r8.d(i3, r8.f۲۹۸۴c, r5.f۴۶۳a);
            str = r5.f۴۶۳a;
            if (str.length() > 0) {
                r8.e(i3, str.length() + i3);
            }
        }
        int i4 = r8.f۲۹۸۳b;
        int i5 = r8.f۲۹۸۴c;
        int i6 = i4 == i5 ? i5 : -1;
        int i7 = this.f۳۰۱۲b;
        int i8 = i6 + i7;
        int iS = X.k.s(i7 > 0 ? i8 - 1 : i8 - r5.f۴۶۳a.length(), 0, r8.f۲۹۸۲a.b());
        r8.f(iS, iS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return p۰۴۵m2.j.a(this.f۳۰۱۱a.f۴۶۳a, yVar.f۳۰۱۱a.f۴۶۳a) && this.f۳۰۱۲b == yVar.f۳۰۱۲b;
    }

    public final int hashCode() {
        return (this.f۳۰۱۱a.f۴۶۳a.hashCode() * 31) + this.f۳۰۱۲b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.f۳۰۱۱a.f۴۶۳a);
        sb.append("', newCursorPosition=");
        return A.k.j(sb, this.f۳۰۱۲b, ')');
    }
}
