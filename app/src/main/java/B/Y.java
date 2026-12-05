package B;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۳۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Z f۲۳۳j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Z z3, int i3) {
        super(0);
        this.f۲۳۲i = i3;
        this.f۲۳۳j = z3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۲۳۲i) {
            case 0:
                Z z3 = this.f۲۳۳j;
                z3.d(true);
                z3.m();
                return Y1.n.f۶۷۷۲a;
            case 1:
                Z z4 = this.f۲۳۳j;
                z4.f();
                z4.m();
                return Y1.n.f۶۷۷۲a;
            case 2:
                Z z5 = this.f۲۳۳j;
                z5.n();
                z5.m();
                return Y1.n.f۶۷۷۲a;
            case 3:
                this.f۲۳۳j.o();
                return Y1.n.f۶۷۷۲a;
            case 4:
                this.f۲۳۳j.n();
                return Boolean.TRUE;
            case 5:
                this.f۲۳۳j.h(true);
                return Boolean.TRUE;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f۲۳۳j.d(true);
                return Boolean.TRUE;
            default:
                this.f۲۳۳j.f();
                return Boolean.TRUE;
        }
    }
}
