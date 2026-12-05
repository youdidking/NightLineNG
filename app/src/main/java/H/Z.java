package H;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۷۳۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۲۷۳۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z(int i3, p۰۴۱l2.c cVar) {
        super(1);
        this.f۲۷۳۰i = i3;
        this.f۲۷۳۱j = cVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3;
        switch (this.f۲۷۳۰i) {
            case 0:
                return this.f۲۷۳۱j.i(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 1:
                R.l lVar = (R.l) obj;
                synchronized (R.n.f۶۳۲۰b) {
                    i3 = R.n.f۶۳۲۲d;
                    R.n.f۶۳۲۲d = i3 + 1;
                }
                return new R.f(i3, lVar, this.f۲۷۳۱j);
            case 2:
                R.g gVar = (R.g) this.f۲۷۳۱j.i((R.l) obj);
                synchronized (R.n.f۶۳۲۰b) {
                    R.n.f۶۳۲۱c = R.n.f۶۳۲۱c.j(gVar.d());
                }
                return gVar;
            case 3:
                p۰۶۲s0.G g3 = (p۰۶۲s0.G) obj;
                this.f۲۷۳۱j.i(g3);
                g3.a();
                return Y1.n.f۶۷۷۲a;
            case 4:
                return new N0.h(p۰۵۳o2.a.j(((Number) this.f۲۷۳۱j.i(Integer.valueOf((int) (((N0.j) obj).f۴۶۰۶a >> 32)))).intValue(), 0));
            case 5:
                return new N0.h(p۰۵۳o2.a.j(((Number) this.f۲۷۳۱j.i(Integer.valueOf((int) (((N0.j) obj).f۴۶۰۶a >> 32)))).intValue(), 0));
            default:
                return this.f۲۷۳۱j.i(Long.valueOf(((Number) obj).longValue()));
        }
    }
}
