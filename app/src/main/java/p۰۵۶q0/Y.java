package p۰۵۶q0;

/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f۱۰۰۶۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f۱۰۰۶۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f۱۰۰۶۲c = new X(this, 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X f۱۰۰۶۳d = new X(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X f۱۰۰۶۴e = new X(this, 1);

    public Y(b0 b0Var) {
        this.f۱۰۰۶۰a = b0Var;
    }

    public final D a() {
        D d3 = this.f۱۰۰۶۱b;
        if (d3 != null) {
            return d3;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }
}
