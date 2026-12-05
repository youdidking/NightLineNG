package H;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC۰۲۰۹r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f۲۵۴۶b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۲۵۴۷c;

    public A() {
        super(C۰۱۷۵a.f۲۷۳۳k);
        this.f۲۵۴۷c = new B();
    }

    @Override // H.AbstractC۰۲۰۹r0
    public final C۰۲۱۱s0 a(Object obj) {
        switch (this.f۲۵۴۶b) {
            case 0:
                return new C۰۲۱۱s0(this, obj, obj == null, null, true);
            default:
                return new C۰۲۱۱s0(this, obj, obj == null, (O0) this.f۲۵۴۷c, true);
        }
    }

    @Override // H.AbstractC۰۲۰۹r0
    public b1 b() {
        switch (this.f۲۵۴۶b) {
            case 0:
                return (B) this.f۲۵۴۷c;
            default:
                return super.b();
        }
    }

    public A(O0 o3, p۰۴۱l2.a aVar) {
        super(aVar);
        this.f۲۵۴۷c = o3;
    }
}
