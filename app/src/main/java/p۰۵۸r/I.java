package p۰۵۸r;

import N0.b;
import N0.k;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f۱۰۱۴۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۱۰۱۵۰b;

    public I(Z z3, int i3) {
        this.f۱۰۱۴۹a = z3;
        this.f۱۰۱۵۰b = i3;
    }

    @Override // p۰۵۸r.Z
    public final int a(b bVar) {
        if ((this.f۱۰۱۵۰b & 16) != 0) {
            return this.f۱۰۱۴۹a.a(bVar);
        }
        return 0;
    }

    @Override // p۰۵۸r.Z
    public final int b(b bVar, k kVar) {
        if (((kVar == k.f۴۶۰۷h ? 8 : 2) & this.f۱۰۱۵۰b) != 0) {
            return this.f۱۰۱۴۹a.b(bVar, kVar);
        }
        return 0;
    }

    @Override // p۰۵۸r.Z
    public final int c(b bVar, k kVar) {
        if (((kVar == k.f۴۶۰۷h ? 4 : 1) & this.f۱۰۱۵۰b) != 0) {
            return this.f۱۰۱۴۹a.c(bVar, kVar);
        }
        return 0;
    }

    @Override // p۰۵۸r.Z
    public final int d(b bVar) {
        if ((this.f۱۰۱۵۰b & 32) != 0) {
            return this.f۱۰۱۴۹a.d(bVar);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i3 = (I) obj;
        if (j.a(this.f۱۰۱۴۹a, i3.f۱۰۱۴۹a)) {
            if (this.f۱۰۱۵۰b == i3.f۱۰۱۵۰b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۱۰۱۵۰b) + (this.f۱۰۱۴۹a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f۱۰۱۴۹a);
        sb.append(" only ");
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i3 = this.f۱۰۱۵۰b;
        int i4 = AbstractC۰۷۴۵e.f۱۰۲۲۵c;
        if ((i3 & i4) == i4) {
            AbstractC۰۷۴۵e.f(sb3, "Start");
        }
        int i5 = AbstractC۰۷۴۵e.f۱۰۲۲۷e;
        if ((i3 & i5) == i5) {
            AbstractC۰۷۴۵e.f(sb3, "Left");
        }
        if ((i3 & 16) == 16) {
            AbstractC۰۷۴۵e.f(sb3, "Top");
        }
        int i6 = AbstractC۰۷۴۵e.f۱۰۲۲۶d;
        if ((i3 & i6) == i6) {
            AbstractC۰۷۴۵e.f(sb3, "End");
        }
        int i7 = AbstractC۰۷۴۵e.f۱۰۲۲۸f;
        if ((i3 & i7) == i7) {
            AbstractC۰۷۴۵e.f(sb3, "Right");
        }
        if ((i3 & 32) == 32) {
            AbstractC۰۷۴۵e.f(sb3, "Bottom");
        }
        String string = sb3.toString();
        j.e(string, "StringBuilder().apply(builderAction).toString()");
        sb2.append(string);
        sb2.append(')');
        sb.append((Object) sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
