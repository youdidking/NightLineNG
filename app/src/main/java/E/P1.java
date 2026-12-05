package E;

/* JADX INFO: loaded from: classes.dex */
public final class P1 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۰۶۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۰۶۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۰۶۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۹p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P1(p۰۵۶q0.P p3, int i3, p۰۵۶q0.P p4, int i4, int i5, p۰۵۶q0.P p5, int i6, int i7) {
        super(1);
        this.f۱۰۶۲i = p3;
        this.f۱۰۶۳j = i3;
        this.f۱۰۶۴k = p4;
        this.f۱۰۶۵l = i4;
        this.f۱۰۶۶m = i5;
        this.f۱۰۶۷n = p5;
        this.f۱۰۶۸o = i6;
        this.f۱۰۶۹p = i7;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
        p۰۵۶q0.O.f(o3, this.f۱۰۶۲i, 0, this.f۱۰۶۳j);
        p۰۵۶q0.P p3 = this.f۱۰۶۴k;
        if (p3 != null) {
            p۰۵۶q0.O.f(o3, p3, this.f۱۰۶۵l, this.f۱۰۶۶m);
        }
        p۰۵۶q0.P p4 = this.f۱۰۶۷n;
        if (p4 != null) {
            p۰۵۶q0.O.f(o3, p4, this.f۱۰۶۸o, this.f۱۰۶۹p);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
