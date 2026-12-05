package A2;

/* JADX INFO: loaded from: classes.dex */
public final class A implements c2.d, p۰۱۵e2.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c2.d f۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c2.i f۹۶i;

    public A(c2.d dVar, c2.i iVar) {
        this.f۹۵h = dVar;
        this.f۹۶i = iVar;
    }

    @Override // p۰۱۵e2.d
    public final p۰۱۵e2.d getCallerFrame() {
        c2.d dVar = this.f۹۵h;
        if (dVar instanceof p۰۱۵e2.d) {
            return (p۰۱۵e2.d) dVar;
        }
        return null;
    }

    @Override // c2.d
    public final c2.i getContext() {
        return this.f۹۶i;
    }

    @Override // c2.d
    public final void resumeWith(Object obj) {
        this.f۹۵h.resumeWith(obj);
    }
}
