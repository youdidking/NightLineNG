package H;

/* JADX INFO: loaded from: classes.dex */
public final class N0 extends R.y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f۲۶۷۱c;

    public N0(Object obj) {
        this.f۲۶۷۱c = obj;
    }

    @Override // R.y
    public final void a(R.y yVar) {
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f۲۶۷۱c = ((N0) yVar).f۲۶۷۱c;
    }

    @Override // R.y
    public final R.y b() {
        return new N0(this.f۲۶۷۱c);
    }
}
