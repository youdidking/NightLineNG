package F;

/* JADX INFO: renamed from: F.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۴۴g extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A2.D f۱۹۹۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۱۹۹۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۱۹۹۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A2.D f۲۰۰۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۲۰۰۱l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۴۴g(A2.D d3, c2.d dVar) {
        super(dVar);
        this.f۲۰۰۰k = d3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۱۹۹۹j = obj;
        this.f۲۰۰۱l |= Integer.MIN_VALUE;
        return this.f۲۰۰۰k.c(null, this);
    }
}
