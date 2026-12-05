package B;

/* JADX INFO: renamed from: B.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۰۹f extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۰۱۷n f۲۹۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۲۹۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۲۹۳k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۰۹f(InterfaceC۰۰۱۷n r3, boolean z3, boolean z4) {
        super(1);
        this.f۲۹۱i = r3;
        this.f۲۹۲j = z3;
        this.f۲۹۳k = z4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        p۰۸۸z0.j jVar = (p۰۸۸z0.j) obj;
        long jA = this.f۲۹۱i.a();
        jVar.c(F.f۱۷۹c, new E(this.f۲۹۲j ? p۰۷۹x.D.f۱۱۷۸۴i : p۰۷۹x.D.f۱۱۷۸۵j, jA, this.f۲۹۳k ? 1 : 3, X.d.D(jA)));
        return Y1.n.f۶۷۷۲a;
    }
}
