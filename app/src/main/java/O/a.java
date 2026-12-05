package O;

import A.k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f۴۷۰۶a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f۴۷۰۶a == ((a) obj).f۴۷۰۶a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۴۷۰۶a);
    }

    public final String toString() {
        return k.j(new StringBuilder("DeltaCounter(count="), this.f۴۷۰۶a, ')');
    }
}
