package E;

/* JADX INFO: renamed from: E.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۹۶l1 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۴۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۴۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۴۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۴۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۵۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۵۱n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۵۲o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۵۳p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۵۴q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۵۵r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.P f۱۵۵۶s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C۰۰۹۹m1 f۱۵۵۷t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ p۰۵۶q0.J f۱۵۵۸u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۹۶l1(int i3, int i4, p۰۵۶q0.P p3, p۰۵۶q0.P p4, p۰۵۶q0.P p5, p۰۵۶q0.P p6, p۰۵۶q0.P p7, p۰۵۶q0.P p8, p۰۵۶q0.P p9, p۰۵۶q0.P p10, p۰۵۶q0.P p11, C۰۰۹۹m1 r12, p۰۵۶q0.J j3) {
        super(1);
        this.f۱۵۴۶i = i3;
        this.f۱۵۴۷j = i4;
        this.f۱۵۴۸k = p3;
        this.f۱۵۴۹l = p4;
        this.f۱۵۵۰m = p5;
        this.f۱۵۵۱n = p6;
        this.f۱۵۵۲o = p7;
        this.f۱۵۵۳p = p8;
        this.f۱۵۵۴q = p9;
        this.f۱۵۵۵r = p10;
        this.f۱۵۵۶s = p11;
        this.f۱۵۵۷t = r12;
        this.f۱۵۵۸u = j3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        int iRound;
        float f3;
        p۰۵۶q0.O o3 = (p۰۵۶q0.O) obj;
        C۰۰۹۹m1 r3 = this.f۱۵۵۷t;
        float f4 = r3.f۱۵۷۳c;
        p۰۵۶q0.J j3 = this.f۱۵۵۸u;
        float fB = j3.b();
        N0.k layoutDirection = j3.getLayoutDirection();
        float f5 = AbstractC۰۰۹۳k1.f۱۵۳۸a;
        p۰۵۶q0.O.e(o3, this.f۱۵۵۵r, 0L);
        p۰۵۶q0.P p3 = this.f۱۵۵۶s;
        int iE = this.f۱۵۴۶i - F.U.e(p3);
        p۰۵۸r.M m3 = r3.f۱۵۷۴d;
        int iR0 = p۰۵۳o2.a.r0(m3.d() * fB);
        int iR1 = p۰۵۳o2.a.r0(androidx.compose.foundation.layout.a.c(m3, layoutDirection) * fB);
        float f6 = F.U.f۱۹۶۶c * fB;
        p۰۵۶q0.P p4 = this.f۱۵۴۸k;
        if (p4 != null) {
            p۰۵۶q0.O.f(o3, p4, 0, Math.round((1 + 0.0f) * ((iE - p4.f۱۰۰۴۵i) / 2.0f)));
        }
        boolean z3 = r3.f۱۵۷۲b;
        p۰۵۶q0.P p5 = this.f۱۵۵۳p;
        if (p5 != null) {
            if (z3) {
                iRound = Math.round((1 + 0.0f) * ((iE - p5.f۱۰۰۴۵i) / 2.0f));
            } else {
                iRound = iR0;
            }
            int iG0 = p۰۵۳o2.a.g0(f4, iRound, -(p5.f۱۰۰۴۵i / 2));
            if (p4 == null) {
                f3 = 0.0f;
            } else {
                f3 = (1 - f4) * (F.U.f(p4) - f6);
            }
            p۰۵۶q0.O.f(o3, p5, p۰۵۳o2.a.r0(f3) + iR1, iG0);
        }
        p۰۵۶q0.P p6 = this.f۱۵۵۰m;
        if (p6 != null) {
            p۰۵۶q0.O.f(o3, p6, F.U.f(p4), AbstractC۰۰۹۳k1.e(z3, iE, iR0, p5, p6));
        }
        int iF = F.U.f(p6) + F.U.f(p4);
        p۰۵۶q0.P p7 = this.f۱۵۵۲o;
        p۰۵۶q0.O.f(o3, p7, iF, AbstractC۰۰۹۳k1.e(z3, iE, iR0, p5, p7));
        p۰۵۶q0.P p8 = this.f۱۵۵۴q;
        if (p8 != null) {
            p۰۵۶q0.O.f(o3, p8, iF, AbstractC۰۰۹۳k1.e(z3, iE, iR0, p5, p8));
        }
        int i3 = this.f۱۵۴۷j;
        p۰۵۶q0.P p9 = this.f۱۵۴۹l;
        p۰۵۶q0.P p10 = this.f۱۵۵۱n;
        if (p10 != null) {
            p۰۵۶q0.O.f(o3, p10, (i3 - F.U.f(p9)) - p10.f۱۰۰۴۴h, AbstractC۰۰۹۳k1.e(z3, iE, iR0, p5, p10));
        }
        if (p9 != null) {
            p۰۵۶q0.O.f(o3, p9, i3 - p9.f۱۰۰۴۴h, Math.round((1 + 0.0f) * ((iE - p9.f۱۰۰۴۵i) / 2.0f)));
        }
        if (p3 != null) {
            p۰۵۶q0.O.f(o3, p3, 0, iE);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
