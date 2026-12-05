package A2;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f۱۲۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f۱۳۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۱۳۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ m f۱۳۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۱۳۳l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, c2.d dVar) {
        super(dVar);
        this.f۱۳۲k = mVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۱۳۱j = obj;
        this.f۱۳۳l |= Integer.MIN_VALUE;
        return this.f۱۳۲k.c(null, this);
    }
}
