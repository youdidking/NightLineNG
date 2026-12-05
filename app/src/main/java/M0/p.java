package M0;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f۴۵۰۵c = new p(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f۴۵۰۶d = new p(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۴۵۰۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۴۵۰۸b;

    public p(int i3, boolean z3) {
        this.f۴۵۰۷a = i3;
        this.f۴۵۰۸b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f۴۵۰۷a == pVar.f۴۵۰۷a && this.f۴۵۰۸b == pVar.f۴۵۰۸b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۴۵۰۸b) + (Integer.hashCode(this.f۴۵۰۷a) * 31);
    }

    public final String toString() {
        if (equals(f۴۵۰۵c)) {
            return "TextMotion.Static";
        }
        return equals(f۴۵۰۶d) ? "TextMotion.Animated" : "Invalid";
    }
}
