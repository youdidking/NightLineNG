package B;

/* JADX INFO: renamed from: B.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۲۳u extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۰۱۸o f۳۵۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۳۵۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۲۳u(C۰۰۱۸o r3, int i3) {
        super(0);
        this.f۳۵۱i = r3;
        this.f۳۵۲j = i3;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() {
        return Integer.valueOf(((B0.G) this.f۳۵۱i.f۳۳۰e).e(this.f۳۵۲j));
    }
}
