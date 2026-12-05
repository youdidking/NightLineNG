package O1;

/* JADX INFO: renamed from: O1.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C۰۳۶۸i0 implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۵۵۳۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۵۵۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y1.c f۵۵۳۶j;

    public /* synthetic */ C۰۳۶۸i0(p۰۴۱l2.c cVar, boolean z3) {
        this.f۵۵۳۴h = 3;
        this.f۵۵۳۶j = cVar;
        this.f۵۵۳۵i = z3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۵۵۳۴h) {
            case 0:
                if (!this.f۵۵۳۵i) {
                    ((p۰۴۱l2.a) this.f۵۵۳۶j).invoke();
                }
                break;
            case 1:
                if (!this.f۵۵۳۵i) {
                    ((p۰۴۱l2.a) this.f۵۵۳۶j).invoke();
                }
                break;
            case 2:
                if (!this.f۵۵۳۵i) {
                    ((p۰۴۱l2.a) this.f۵۵۳۶j).invoke();
                }
                break;
            default:
                ((p۰۴۱l2.c) this.f۵۵۳۶j).i(Boolean.valueOf(!this.f۵۵۳۵i));
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    public /* synthetic */ C۰۳۶۸i0(boolean z3, p۰۴۱l2.a aVar, int i3) {
        this.f۵۵۳۴h = i3;
        this.f۵۵۳۵i = z3;
        this.f۵۵۳۶j = aVar;
    }
}
