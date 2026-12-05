package F;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۱۹۰۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۹۰۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ B.K f۱۹۰۶j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(B.K k2, c2.d dVar) {
        super(dVar);
        this.f۱۹۰۶j = k2;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۱۹۰۴h = obj;
        this.f۱۹۰۵i |= Integer.MIN_VALUE;
        return this.f۱۹۰۶j.c(null, this);
    }
}
