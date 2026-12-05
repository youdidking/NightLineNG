package p۰۷۵w;

import N0.b;
import Z.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۱۱۶۳۸a;

    public c(float f3) {
        this.f۱۱۶۳۸a = f3;
        if (f3 < 0.0f || f3 > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p۰۷۵w.a
    public final float a(long j3, b bVar) {
        return (this.f۱۱۶۳۸a / 100.0f) * f.c(j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f۱۱۶۳۸a, ((c) obj).f۱۱۶۳۸a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۱۱۶۳۸a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f۱۱۶۳۸a + "%)";
    }
}
