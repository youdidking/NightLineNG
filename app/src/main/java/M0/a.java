package M0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۴۴۷۶a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Float.compare(this.f۴۴۷۶a, ((a) obj).f۴۴۷۶a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۴۴۷۶a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f۴۴۷۶a + ')';
    }
}
