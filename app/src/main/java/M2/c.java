package M2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۴۵۶۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۴۵۶۸d;

    public c(int i3, String str, L2.a aVar, L2.a aVar2) {
        super(aVar, aVar2);
        if (i3 == 0) {
            throw new NullPointerException("Event Type must be provided.");
        }
        this.f۴۵۶۷c = i3;
        if (str == null) {
            throw new NullPointerException("Value must be provided.");
        }
        this.f۴۵۶۸d = str;
    }

    @Override // M2.e
    public final String a() {
        return "type=" + A.k.v(this.f۴۵۶۷c) + ", value=" + this.f۴۵۶۸d;
    }

    @Override // M2.e
    public final int b() {
        return 2;
    }
}
