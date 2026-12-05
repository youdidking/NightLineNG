package p۰۳۲j0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۸۶۶۶a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f۸۶۶۶a == ((a) obj).f۸۶۶۶a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۸۶۶۶a);
    }

    public final String toString() {
        int i3 = this.f۸۶۶۶a;
        if (i3 == 1) {
            return "Touch";
        }
        return i3 == 2 ? "Keyboard" : "Error";
    }
}
