package Y2;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L2.a f۶۷۸۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L2.a f۶۷۸۷b;

    public k(L2.a aVar, L2.a aVar2) {
        if (aVar == null || aVar2 == null) {
            throw new L2.b("Token requires marks.");
        }
        this.f۶۷۸۶a = aVar;
        this.f۶۷۸۷b = aVar2;
    }

    public abstract int a();
}
