package B;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۵۰o.n f۲۷۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z f۲۸۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(p۰۵۰o.n nVar, Z z3, int i3) {
        super(0);
        this.f۲۷۸i = i3;
        this.f۲۷۹j = nVar;
        this.f۲۸۰k = z3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۲۷۸i) {
            case 0:
                this.f۲۸۰k.f();
                this.f۲۷۹j.f۹۵۹۴a.setValue(p۰۵۰o.k.f۹۵۹۲a);
                break;
            case 1:
                this.f۲۸۰k.d(false);
                this.f۲۷۹j.f۹۵۹۴a.setValue(p۰۵۰o.k.f۹۵۹۲a);
                break;
            case 2:
                this.f۲۸۰k.n();
                this.f۲۷۹j.f۹۵۹۴a.setValue(p۰۵۰o.k.f۹۵۹۲a);
                break;
            default:
                this.f۲۸۰k.o();
                this.f۲۷۹j.f۹۵۹۴a.setValue(p۰۵۰o.k.f۹۵۹۲a);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
