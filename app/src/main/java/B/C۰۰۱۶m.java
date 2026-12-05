package B;

/* JADX INFO: renamed from: B.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۱۶m implements Q0.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T.d f۳۲۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC۰۰۱۷n f۳۲۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f۳۲۵c = 0;

    public C۰۰۱۶m(T.d dVar, InterfaceC۰۰۱۷n r3) {
        this.f۳۲۳a = dVar;
        this.f۳۲۴b = r3;
    }

    @Override // Q0.z
    public final long a(N0.i iVar, long j3, N0.k kVar, long j4) {
        long jA = this.f۳۲۴b.a();
        if (!X.d.D(jA)) {
            jA = this.f۳۲۵c;
        }
        this.f۳۲۵c = jA;
        return N0.h.c(N0.h.c(p۰۵۳o2.a.j(iVar.f۴۶۰۲a, iVar.f۴۶۰۳b), p۰۵۳o2.a.q0(jA)), this.f۳۲۳a.a(j4, 0L, kVar));
    }
}
