package M2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۵۷۷d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H2.b f۴۵۷۸e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f۴۵۷۹f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f۴۵۸۰g;

    public j(String str, String str2, f fVar, String str3, L2.a aVar, L2.a aVar2, H2.b bVar) {
        super(str, aVar, aVar2);
        this.f۴۵۷۷d = str2;
        this.f۴۵۸۰g = fVar;
        if (str3 == null) {
            throw new NullPointerException("Value must be provided.");
        }
        this.f۴۵۷۹f = str3;
        if (bVar == null) {
            throw new NullPointerException("Style must be provided.");
        }
        this.f۴۵۷۸e = bVar;
    }

    @Override // M2.i, M2.e
    public final String a() {
        return super.a() + ", tag=" + this.f۴۵۷۷d + ", " + this.f۴۵۸۰g + ", value=" + this.f۴۵۷۹f;
    }

    @Override // M2.e
    public final int b() {
        return 7;
    }
}
