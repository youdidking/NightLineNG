package R;

/* JADX INFO: renamed from: R.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۳۲a extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۲۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۶۲۷۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.c f۶۲۷۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۴۳۲a(p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2, int i3) {
        super(1);
        this.f۶۲۷۶i = i3;
        this.f۶۲۷۷j = cVar;
        this.f۶۲۷۸k = cVar2;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int i3;
        switch (this.f۶۲۷۶i) {
            case 0:
                l lVar = (l) obj;
                synchronized (n.f۶۳۲۰b) {
                    i3 = n.f۶۳۲۲d;
                    n.f۶۳۲۲d = i3 + 1;
                }
                return new C۰۴۳۴c(i3, lVar, this.f۶۲۷۷j, this.f۶۲۷۸k);
            case 1:
                this.f۶۲۷۷j.i(obj);
                this.f۶۲۷۸k.i(obj);
                return Y1.n.f۶۷۷۲a;
            default:
                this.f۶۲۷۷j.i(obj);
                this.f۶۲۷۸k.i(obj);
                return Y1.n.f۶۷۷۲a;
        }
    }
}
