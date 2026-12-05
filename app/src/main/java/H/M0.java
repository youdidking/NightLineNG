package H;

/* JADX INFO: loaded from: classes.dex */
public final class M0 extends R.y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f۲۶۶۵c;

    public M0(long j3) {
        this.f۲۶۶۵c = j3;
    }

    @Override // R.y
    public final void a(R.y yVar) {
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f۲۶۶۵c = ((M0) yVar).f۲۶۶۵c;
    }

    @Override // R.y
    public final R.y b() {
        return new M0(this.f۲۶۶۵c);
    }
}
