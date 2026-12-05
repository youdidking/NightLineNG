package B0;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۴۴a;

    public L(String str) {
        this.f۴۴۴a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L) {
            return p۰۴۵m2.j.a(this.f۴۴۴a, ((L) obj).f۴۴۴a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۴۴۴a.hashCode();
    }

    public final String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f۴۴۴a + ')';
    }
}
