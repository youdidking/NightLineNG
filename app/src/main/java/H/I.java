package H;

/* JADX INFO: loaded from: classes.dex */
public final class I implements C0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p۰۴۱l2.c f۲۶۳۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public J f۲۶۳۲i;

    public I(p۰۴۱l2.c cVar) {
        this.f۲۶۳۱h = cVar;
    }

    @Override // H.C0
    public final void b() {
        J j3 = this.f۲۶۳۲i;
        if (j3 != null) {
            j3.a();
        }
        this.f۲۶۳۲i = null;
    }

    @Override // H.C0
    public final void c() {
        this.f۲۶۳۲i = (J) this.f۲۶۳۱h.i(C۰۱۸۱d.f۲۷۴۷h);
    }

    @Override // H.C0
    public final void d() {
    }
}
