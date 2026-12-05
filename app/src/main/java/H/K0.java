package H;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends R.y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f۲۶۵۹c;

    public K0(float f3) {
        this.f۲۶۵۹c = f3;
    }

    @Override // R.y
    public final void a(R.y yVar) {
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f۲۶۵۹c = ((K0) yVar).f۲۶۵۹c;
    }

    @Override // R.y
    public final R.y b() {
        return new K0(this.f۲۶۵۹c);
    }
}
