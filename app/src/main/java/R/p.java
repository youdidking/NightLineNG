package R;

/* JADX INFO: loaded from: classes.dex */
public final class p extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public L.c f۶۳۳۰c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۶۳۳۱d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f۶۳۳۲e;

    public p(L.c cVar) {
        this.f۶۳۳۰c = cVar;
    }

    @Override // R.y
    public final void a(y yVar) {
        synchronized (s.f۶۳۳۷a) {
            p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.f۶۳۳۰c = ((p) yVar).f۶۳۳۰c;
            this.f۶۳۳۱d = ((p) yVar).f۶۳۳۱d;
            this.f۶۳۳۲e = ((p) yVar).f۶۳۳۲e;
        }
    }

    @Override // R.y
    public final y b() {
        return new p(this.f۶۳۳۰c);
    }
}
