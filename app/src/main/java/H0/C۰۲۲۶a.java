package H0;

import B0.C۰۰۳۴f;

/* JADX INFO: renamed from: H0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۲۶a implements InterfaceC۰۲۳۴i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۰۳۴f f۲۹۵۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۲۹۵۲b;

    public C۰۲۲۶a(C۰۰۳۴f r3, int i3) {
        this.f۲۹۵۱a = r3;
        this.f۲۹۵۲b = i3;
    }

    @Override // H0.InterfaceC۰۲۳۴i
    public final void a(C۰۲۳۵j r8) {
        int i3;
        int i4 = r8.f۲۹۸۵d;
        boolean z3 = i4 != -1;
        C۰۰۳۴f r5 = this.f۲۹۵۱a;
        if (z3) {
            i3 = r8.f۲۹۸۶e;
        } else {
            i4 = r8.f۲۹۸۳b;
            i3 = r8.f۲۹۸۴c;
        }
        r8.d(i4, i3, r5.f۴۶۳a);
        int i5 = r8.f۲۹۸۳b;
        int i6 = r8.f۲۹۸۴c;
        int i7 = i5 == i6 ? i6 : -1;
        int i8 = this.f۲۹۵۲b;
        int i9 = i7 + i8;
        int iS = X.k.s(i8 > 0 ? i9 - 1 : i9 - r5.f۴۶۳a.length(), 0, r8.f۲۹۸۲a.b());
        r8.f(iS, iS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۲۶a)) {
            return false;
        }
        C۰۲۲۶a r5 = (C۰۲۲۶a) obj;
        return p۰۴۵m2.j.a(this.f۲۹۵۱a.f۴۶۳a, r5.f۲۹۵۱a.f۴۶۳a) && this.f۲۹۵۲b == r5.f۲۹۵۲b;
    }

    public final int hashCode() {
        return (this.f۲۹۵۱a.f۴۶۳a.hashCode() * 31) + this.f۲۹۵۲b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.f۲۹۵۱a.f۴۶۳a);
        sb.append("', newCursorPosition=");
        return A.k.j(sb, this.f۲۹۵۲b, ')');
    }

    public C۰۲۲۶a(String str, int i3) {
        this(new C۰۰۳۴f(str, null, 6), i3);
    }
}
