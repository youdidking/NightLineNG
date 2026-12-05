package p۰۷۵w;

import N0.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۱۱۶۳۷a;

    public b(float f3) {
        this.f۱۱۶۳۷a = f3;
    }

    @Override // p۰۷۵w.a
    public final float a(long j3, N0.b bVar) {
        return bVar.O(this.f۱۱۶۳۷a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && e.a(this.f۱۱۶۳۷a, ((b) obj).f۱۱۶۳۷a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f۱۱۶۳۷a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f۱۱۶۳۷a + ".dp)";
    }
}
