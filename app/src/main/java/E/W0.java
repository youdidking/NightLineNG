package E;

/* JADX INFO: loaded from: classes.dex */
public final class W0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۷۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۷۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۱۱۷۶k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W0(boolean z3, p۰۴۱l2.a aVar, int i3) {
        super(1);
        this.f۱۱۷۴i = i3;
        this.f۱۱۷۵j = z3;
        this.f۱۱۷۶k = aVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        p۰۰۱a0.M m3 = (p۰۰۱a0.M) obj;
        switch (this.f۱۱۷۴i) {
            case 0:
                m3.a(this.f۱۱۷۵j ? 1.0f : ((Number) this.f۱۱۷۶k.invoke()).floatValue());
                break;
            default:
                m3.d(!this.f۱۱۷۵j && ((Boolean) this.f۱۱۷۶k.invoke()).booleanValue());
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
