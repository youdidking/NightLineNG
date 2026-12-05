package M2;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۵۶۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۴۵۶۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H2.a f۴۵۶۶f;

    public b(String str, String str2, boolean z3, L2.a aVar, L2.a aVar2, H2.a aVar3) {
        super(str, aVar, aVar2);
        this.f۴۵۶۴d = str2;
        this.f۴۵۶۵e = z3;
        this.f۴۵۶۶f = aVar3;
    }

    @Override // M2.i, M2.e
    public final String a() {
        return super.a() + ", tag=" + this.f۴۵۶۴d + ", implicit=" + this.f۴۵۶۵e;
    }
}
