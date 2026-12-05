package E;

/* JADX INFO: loaded from: classes.dex */
public final class E extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f۹۲۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۹۲۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(float f3, long j3) {
        super(1);
        this.f۹۲۳i = f3;
        this.f۹۲۴j = j3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        p۰۰۷c0.d dVar = (p۰۰۷c0.d) obj;
        float f3 = this.f۹۲۳i;
        float f4 = 2;
        dVar.N(this.f۹۲۴j, X.d.g(0.0f, dVar.O(f3) / f4), X.d.g(Z.f.d(dVar.f()), dVar.O(f3) / f4), dVar.O(f3), 0, 1.0f, null, 3);
        return Y1.n.f۶۷۷۲a;
    }
}
