package F;

/* JADX INFO: renamed from: F.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۵۰m extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۱۵۵s f۲۰۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۰۲۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۱۵۵s f۲۰۲۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۰۲۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۵۰m(C۰۱۵۵s r3, c2.d dVar) {
        super(dVar);
        this.f۲۰۲۱j = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۲۰۲۰i = obj;
        this.f۲۰۲۲k |= Integer.MIN_VALUE;
        return this.f۲۰۲۱j.a(null, null, null, this);
    }
}
