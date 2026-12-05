package I1;

/* JADX INFO: renamed from: I1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۷۹j extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۷۳۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۲۹۱n f۳۷۳۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۷۳۸j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۷۹j(C۰۲۹۱n r3, c2.d dVar) {
        super(dVar);
        this.f۳۷۳۷i = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f۳۷۳۶h = obj;
        this.f۳۷۳۸j |= Integer.MIN_VALUE;
        Object objC = this.f۳۷۳۷i.c(null, null, this);
        return objC == p۰۱۱d2.a.f۸۰۵۰h ? objC : new Y1.j(objC);
    }
}
