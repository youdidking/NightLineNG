package H;

/* JADX INFO: renamed from: H.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۱۱s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC۰۲۰۹r0 f۲۸۴۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f۲۸۴۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0 f۲۸۴۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f۲۸۴۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f۲۸۴۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۲۸۴۵f = true;

    public C۰۲۱۱s0(AbstractC۰۲۰۹r0 r3, Object obj, boolean z3, O0 o3, boolean z4) {
        this.f۲۸۴۰a = r3;
        this.f۲۸۴۱b = z3;
        this.f۲۸۴۲c = o3;
        this.f۲۸۴۳d = z4;
        this.f۲۸۴۴e = obj;
    }

    public final Object a() {
        if (this.f۲۸۴۱b) {
            return null;
        }
        Object obj = this.f۲۸۴۴e;
        if (obj != null) {
            return obj;
        }
        C۰۱۸۱d.z("Unexpected form of a provided value");
        throw null;
    }
}
