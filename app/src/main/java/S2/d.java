package S2;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f۶۴۰۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L2.a f۶۴۰۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public L2.a f۶۴۰۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Class f۶۴۰۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۶۴۰۶e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۶۴۰۷f;

    public d(i iVar, L2.a aVar, L2.a aVar2) {
        if (iVar == null) {
            throw new NullPointerException("tag in a Node is required.");
        }
        this.f۶۴۰۲a = iVar;
        this.f۶۴۰۳b = aVar;
        this.f۶۴۰۴c = aVar2;
        this.f۶۴۰۵d = Object.class;
        this.f۶۴۰۶e = false;
        this.f۶۴۰۷f = true;
    }

    public abstract e a();
}
