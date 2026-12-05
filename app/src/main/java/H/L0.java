package H;

/* JADX INFO: loaded from: classes.dex */
public final class L0 extends R.y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۲۶۶۱c;

    public L0(int i3) {
        this.f۲۶۶۱c = i3;
    }

    @Override // R.y
    public final void a(R.y yVar) {
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f۲۶۶۱c = ((L0) yVar).f۲۶۶۱c;
    }

    @Override // R.y
    public final R.y b() {
        return new L0(this.f۲۶۶۱c);
    }
}
