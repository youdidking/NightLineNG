package p۰۷۸w2;

/* JADX INFO: loaded from: classes.dex */
public final class J implements U {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f۱۱۶۸۱h;

    public J(boolean z3) {
        this.f۱۱۶۸۱h = z3;
    }

    @Override // p۰۷۸w2.U
    public final boolean a() {
        return this.f۱۱۶۸۱h;
    }

    @Override // p۰۷۸w2.U
    public final i0 d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f۱۱۶۸۱h ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
