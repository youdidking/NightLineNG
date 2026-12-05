package E;

/* JADX INFO: loaded from: classes.dex */
public final class S0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H.Y0 f۱۰۹۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S0(H.Y0 y3, int i3) {
        super(1);
        this.f۱۰۹۴i = i3;
        this.f۱۰۹۵j = y3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۰۹۴i) {
            case 0:
                ((p۰۰۱a0.M) obj).a(((Number) this.f۱۰۹۵j.getValue()).floatValue());
                return Y1.n.f۶۷۷۲a;
            case 1:
                ((p۰۰۱a0.M) obj).a(((Number) this.f۱۰۹۵j.getValue()).floatValue());
                return Y1.n.f۶۷۷۲a;
            case 2:
                ((p۰۰۱a0.M) obj).a(((Number) this.f۱۰۹۵j.getValue()).floatValue());
                return Y1.n.f۶۷۷۲a;
            case 3:
                ((p۰۰۱a0.M) obj).a(((Number) this.f۱۰۹۵j.getValue()).floatValue());
                return Y1.n.f۶۷۷۲a;
            case 4:
                return (Float) ((p۰۴۱l2.c) this.f۱۰۹۵j.getValue()).i(Float.valueOf(((Number) obj).floatValue()));
            default:
                ((p۰۴۱l2.c) this.f۱۰۹۵j.getValue()).i(new Z.c(((Z.c) obj).f۶۷۹۴a));
                return Y1.n.f۶۷۷۲a;
        }
    }
}
