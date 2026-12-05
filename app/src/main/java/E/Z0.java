package E;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۲۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۱۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۲۱۵l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۱۶m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۱۷n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۱۸o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۲۱۹p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۲۰q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۲۱r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۲۲۲s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۲۳t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ float f۱۲۲۴u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۲۵v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.J f۱۲۲۶w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(p۰۵۶q0.P p3, boolean z3, float f3, p۰۵۶q0.P p4, int i3, float f4, float f5, p۰۵۶q0.P p5, int i4, float f6, p۰۵۶q0.P p6, int i5, float f7, int i6, p۰۵۶q0.J j3) {
        super(1);
        this.f۱۲۱۲i = p3;
        this.f۱۲۱۳j = z3;
        this.f۱۲۱۴k = f3;
        this.f۱۲۱۵l = p4;
        this.f۱۲۱۶m = i3;
        this.f۱۲۱۷n = f4;
        this.f۱۲۱۸o = f5;
        this.f۱۲۱۹p = p5;
        this.f۱۲۲۰q = i4;
        this.f۱۲۲۱r = f6;
        this.f۱۲۲۲s = p6;
        this.f۱۲۲۳t = i5;
        this.f۱۲۲۴u = f7;
        this.f۱۲۲۵v = i6;
        this.f۱۲۲۶w = j3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
        float f3 = this.f۱۲۲۱r;
        float f4 = this.f۱۲۱۸o;
        p۰۵۶q0.P p3 = this.f۱۲۱۲i;
        if (p3 != null) {
            p۰۵۶q0.O.f(o3, p3, (this.f۱۲۲۵v - p3.f۱۰۰۴۴h) / 2, p۰۵۳o2.a.r0((f3 - this.f۱۲۲۶w.l(AbstractC۰۰۶۳a1.f۱۲۵۴e)) + f4));
        }
        if (this.f۱۲۱۳j || this.f۱۲۱۴k != 0.0f) {
            p۰۵۶q0.O.f(o3, this.f۱۲۱۵l, this.f۱۲۱۶m, p۰۵۳o2.a.r0(this.f۱۲۱۷n + f4));
        }
        p۰۵۶q0.O.f(o3, this.f۱۲۱۹p, this.f۱۲۲۰q, p۰۵۳o2.a.r0(f3 + f4));
        p۰۵۶q0.O.f(o3, this.f۱۲۲۲s, this.f۱۲۲۳t, p۰۵۳o2.a.r0(this.f۱۲۲۴u + f4));
        return Y1.n.f۶۷۷۲a;
    }
}
