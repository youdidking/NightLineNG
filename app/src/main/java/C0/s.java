package C0;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۷۰۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۷۰۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۷۰۶c;

    public s(int i3, int i4, boolean z3) {
        this.f۷۰۴a = i3;
        this.f۷۰۵b = i4;
        this.f۷۰۶c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f۷۰۴a == sVar.f۷۰۴a && this.f۷۰۵b == sVar.f۷۰۵b && this.f۷۰۶c == sVar.f۷۰۶c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۷۰۶c) + AbstractC۰۶۲۱j.a(this.f۷۰۵b, Integer.hashCode(this.f۷۰۴a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f۷۰۴a + ", end=" + this.f۷۰۵b + ", isRtl=" + this.f۷۰۶c + ')';
    }
}
