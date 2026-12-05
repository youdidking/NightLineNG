package p۰۵۸r;

import N0.b;
import N0.k;

/* JADX INFO: loaded from: classes.dex */
public final class A implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۱۰۱۲۵a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۰۱۲۶b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۰۱۲۷c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۱۰۱۲۸d = 0;

    @Override // p۰۵۸r.Z
    public final int a(b bVar) {
        return this.f۱۰۱۲۶b;
    }

    @Override // p۰۵۸r.Z
    public final int b(b bVar, k kVar) {
        return this.f۱۰۱۲۵a;
    }

    @Override // p۰۵۸r.Z
    public final int c(b bVar, k kVar) {
        return this.f۱۰۱۲۷c;
    }

    @Override // p۰۵۸r.Z
    public final int d(b bVar) {
        return this.f۱۰۱۲۸d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        return this.f۱۰۱۲۵a == a3.f۱۰۱۲۵a && this.f۱۰۱۲۶b == a3.f۱۰۱۲۶b && this.f۱۰۱۲۷c == a3.f۱۰۱۲۷c && this.f۱۰۱۲۸d == a3.f۱۰۱۲۸d;
    }

    public final int hashCode() {
        return (((((this.f۱۰۱۲۵a * 31) + this.f۱۰۱۲۶b) * 31) + this.f۱۰۱۲۷c) * 31) + this.f۱۰۱۲۸d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        sb.append(this.f۱۰۱۲۵a);
        sb.append(", top=");
        sb.append(this.f۱۰۱۲۶b);
        sb.append(", right=");
        sb.append(this.f۱۰۱۲۷c);
        sb.append(", bottom=");
        return A.k.j(sb, this.f۱۰۱۲۸d, ')');
    }
}
