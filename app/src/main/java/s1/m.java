package s1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۸۱۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ z f۱۰۸۱۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(z zVar, int i3) {
        super(0);
        this.f۱۰۸۱۳i = i3;
        this.f۱۰۸۱۴j = zVar;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        switch (this.f۱۰۸۱۳i) {
            case 0:
                z zVar = this.f۱۰۸۱۴j;
                zVar.getClass();
                p۰۴۵m2.j.f(zVar.f۱۰۸۷۲a, "context");
                p۰۴۵m2.j.f(zVar.f۱۰۸۹۳v, "navigatorProvider");
                return new A();
            default:
                this.f۱۰۸۱۴j.k();
                return Y1.n.f۶۷۷۲a;
        }
    }
}
