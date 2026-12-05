package B;

/* JADX INFO: loaded from: classes.dex */
public final class B extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۶۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۷۹x.X f۱۶۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(p۰۷۹x.X x3, int i3) {
        super(1);
        this.f۱۶۵i = i3;
        this.f۱۶۶j = x3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۶۵i) {
            case 0:
                p۰۴۳m0.r rVar = (p۰۴۳m0.r) obj;
                this.f۱۶۶j.d(p۰۴۳m0.p.h(rVar, false));
                rVar.a();
                break;
            default:
                this.f۱۶۶j.c(((Z.c) obj).f۶۷۹۴a);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
