package H1;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f۳۰۲۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۰۲۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H f۳۰۲۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۳۰۳۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(H h3, c2.d dVar) {
        super(dVar);
        this.f۳۰۲۹j = h3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۰۲۸i = obj;
        this.f۳۰۳۰k |= Integer.MIN_VALUE;
        return this.f۳۰۲۹j.d(null, this);
    }
}
