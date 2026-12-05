package F;

/* JADX INFO: renamed from: F.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۴۶i extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C۰۱۵۵s f۲۰۰۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۰۰۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۱۵۵s f۲۰۰۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۲۰۰۹k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۴۶i(C۰۱۵۵s r3, c2.d dVar) {
        super(dVar);
        this.f۲۰۰۸j = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۲۰۰۷i = obj;
        this.f۲۰۰۹k |= Integer.MIN_VALUE;
        return this.f۲۰۰۸j.b(null, null, this);
    }
}
