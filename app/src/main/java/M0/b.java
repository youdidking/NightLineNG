package M0;

import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۶۰q;
import p۰۰۱a0.u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۴۶۰q f۴۴۷۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۴۴۷۸b;

    public b(C۰۴۶۰q r3, float f3) {
        this.f۴۴۷۷a = r3;
        this.f۴۴۷۸b = f3;
    }

    @Override // M0.m
    public final float a() {
        return this.f۴۴۷۸b;
    }

    @Override // M0.m
    public final long b() {
        int i3 = u.f۶۹۸۳h;
        return u.f۶۹۸۲g;
    }

    @Override // M0.m
    public final AbstractC۰۴۵۹p c() {
        return this.f۴۴۷۷a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return p۰۴۵m2.j.a(this.f۴۴۷۷a, bVar.f۴۴۷۷a) && Float.compare(this.f۴۴۷۸b, bVar.f۴۴۷۸b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۴۴۷۸b) + (this.f۴۴۷۷a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.f۴۴۷۷a);
        sb.append(", alpha=");
        return A.k.i(sb, this.f۴۴۷۸b, ')');
    }
}
