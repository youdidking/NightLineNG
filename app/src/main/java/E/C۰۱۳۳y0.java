package E;

/* JADX INFO: renamed from: E.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۳۳y0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۷۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D1 f۱۷۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۱۷۹۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۱۳۳y0(D1 d3, p۰۴۱l2.a aVar, int i3) {
        super(1);
        this.f۱۷۹۶i = i3;
        this.f۱۷۹۷j = d3;
        this.f۱۷۹۸k = aVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۷۹۶i) {
            case 0:
                if (!this.f۱۷۹۷j.c()) {
                    this.f۱۷۹۸k.invoke();
                }
                break;
            default:
                if (!this.f۱۷۹۷j.c()) {
                    this.f۱۷۹۸k.invoke();
                }
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }
}
