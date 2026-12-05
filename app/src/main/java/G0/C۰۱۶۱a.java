package G0;

/* JADX INFO: renamed from: G0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۶۱a extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۱۶۲b f۲۴۰۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F f۲۴۰۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۲۴۰۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۱۶۲b f۲۴۰۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f۲۴۰۴l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۶۱a(C۰۱۶۲b r3, c2.d dVar) {
        super(dVar);
        this.f۲۴۰۳k = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۲۴۰۲j = obj;
        this.f۲۴۰۴l |= Integer.MIN_VALUE;
        return this.f۲۴۰۳k.b(null, this);
    }
}
