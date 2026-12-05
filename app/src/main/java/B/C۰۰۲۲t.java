package B;

/* JADX INFO: renamed from: B.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۲۲t extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۰۱۸o f۳۴۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۳۴۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۳۴۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ T f۳۴۹l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Y1.d f۳۵۰m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۲۲t(C۰۰۱۸o r3, int i3, int i4, T t3, Y1.d dVar) {
        super(0);
        this.f۳۴۶i = r3;
        this.f۳۴۷j = i3;
        this.f۳۴۸k = i4;
        this.f۳۴۹l = t3;
        this.f۳۵۰m = dVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        int iIntValue = ((Number) this.f۳۵۰m.getValue()).intValue();
        T t3 = this.f۳۴۹l;
        boolean z3 = t3.f۲۱۵b;
        boolean z4 = t3.e() == 1;
        C۰۰۱۸o r5 = this.f۳۴۶i;
        B0.G g3 = (B0.G) r5.f۳۳۰e;
        int i3 = this.f۳۴۷j;
        long jK = g3.k(i3);
        int i4 = B0.I.f۴۳۷c;
        int iH = (int) (jK >> 32);
        B0.G g4 = (B0.G) r5.f۳۳۰e;
        int iE = g4.e(iH);
        B0.n nVar = g4.f۴۲۷b;
        if (iE != iIntValue) {
            int i5 = nVar.f۴۹۱f;
            iH = iIntValue >= i5 ? g4.h(i5 - 1) : g4.h(iIntValue);
        }
        int iD = (int) (jK & 4294967295L);
        if (g4.e(iD) != iIntValue) {
            int i6 = nVar.f۴۹۱f;
            iD = iIntValue >= i6 ? g4.d(i6 - 1, false) : g4.d(iIntValue, false);
        }
        int i7 = this.f۳۴۸k;
        if (iH == i7) {
            return r5.a(iD);
        }
        if (iD != i7 && (!(z3 ^ z4) ? i3 >= iH : i3 > iD)) {
            iH = iD;
        }
        return r5.a(iH);
    }
}
