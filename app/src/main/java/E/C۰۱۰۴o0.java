package E;

/* JADX INFO: renamed from: E.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۰۴o0 extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۵۸۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ DialogC۰۱۰۷p0 f۱۵۹۰j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۱۰۴o0(DialogC۰۱۰۷p0 r3, int i3) {
        super(1);
        this.f۱۵۸۹i = i3;
        this.f۱۵۹۰j = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۵۸۹i) {
            case 0:
                DialogC۰۱۰۷p0 r3 = this.f۱۵۹۰j;
                if (r3.f۱۶۰۰l.f۱۰۳۲a) {
                    r3.f۱۵۹۹k.invoke();
                }
                return Y1.n.f۶۷۷۲a;
            default:
                DialogC۰۱۰۷p0 r4 = this.f۱۵۹۰j;
                r4.show();
                return new N0(0, r4);
        }
    }
}
