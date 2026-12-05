package G0;

/* JADX INFO: renamed from: G0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۶۶f extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f۲۴۱۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۴۱۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۱۶۸h f۲۴۲۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۴۲۱k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۶۶f(C۰۱۶۸h r3, c2.d dVar) {
        super(dVar);
        this.f۲۴۲۰j = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۲۴۱۹i = obj;
        this.f۲۴۲۱k |= Integer.MIN_VALUE;
        return this.f۲۴۲۰j.c(null, this);
    }
}
