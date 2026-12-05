package S2;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۶۴۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f۶۴۱۴b;

    public f(d dVar, d dVar2) {
        if (dVar2 == null) {
            throw new NullPointerException("Nodes must be provided.");
        }
        this.f۶۴۱۳a = dVar;
        this.f۶۴۱۴b = dVar2;
    }

    public final String toString() {
        return "<NodeTuple keyNode=" + this.f۶۴۱۳a + "; valueNode=" + this.f۶۴۱۴b + ">";
    }
}
