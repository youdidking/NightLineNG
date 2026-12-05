package B;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۳۱۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۳۱۷b;

    public j0(long j3, long j4) {
        this.f۳۱۶a = j3;
        this.f۳۱۷b = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return p۰۰۱a0.u.c(this.f۳۱۶a, j0Var.f۳۱۶a) && p۰۰۱a0.u.c(this.f۳۱۷b, j0Var.f۳۱۷b);
    }

    public final int hashCode() {
        int i3 = p۰۰۱a0.u.f۶۹۸۳h;
        return Long.hashCode(this.f۳۱۷b) + (Long.hashCode(this.f۳۱۶a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        p۰۳۸l.H.f(this.f۳۱۶a, sb, ", selectionBackgroundColor=");
        sb.append((Object) p۰۰۱a0.u.i(this.f۳۱۷b));
        sb.append(')');
        return sb.toString();
    }
}
