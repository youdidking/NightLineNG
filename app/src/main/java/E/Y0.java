package E;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۱۹۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۱۹۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۲۰۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۳n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۴o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۵p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۰۶q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(p۰۵۶q0.P p3, p۰۵۶q0.P p4, int i3, int i4, p۰۵۶q0.P p5, int i5, int i6, int i7, int i8) {
        super(1);
        this.f۱۱۹۸i = p3;
        this.f۱۱۹۹j = p4;
        this.f۱۲۰۰k = i3;
        this.f۱۲۰۱l = i4;
        this.f۱۲۰۲m = p5;
        this.f۱۲۰۳n = i5;
        this.f۱۲۰۴o = i6;
        this.f۱۲۰۵p = i7;
        this.f۱۲۰۶q = i8;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
        p۰۵۶q0.P p3 = this.f۱۱۹۸i;
        if (p3 != null) {
            p۰۵۶q0.O.f(o3, p3, (this.f۱۲۰۵p - p3.f۱۰۰۴۴h) / 2, (this.f۱۲۰۶q - p3.f۱۰۰۴۵i) / 2);
        }
        p۰۵۶q0.O.f(o3, this.f۱۱۹۹j, this.f۱۲۰۰k, this.f۱۲۰۱l);
        p۰۵۶q0.O.f(o3, this.f۱۲۰۲m, this.f۱۲۰۳n, this.f۱۲۰۴o);
        return Y1.n.f۶۷۷۲a;
    }
}
