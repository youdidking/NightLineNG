package p۰۷۸w2;

/* JADX INFO: loaded from: classes.dex */
public final class K extends M {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC۰۸۶۴f f۱۱۶۸۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O f۱۱۶۸۳k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(O o3, long j3, C۰۸۶۵g r4) {
        super(j3);
        this.f۱۱۶۸۳k = o3;
        this.f۱۱۶۸۲j = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f۱۱۶۸۲j.n(this.f۱۱۶۸۳k);
    }

    @Override // p۰۷۸w2.M
    public final String toString() {
        return super.toString() + this.f۱۱۶۸۲j;
    }
}
