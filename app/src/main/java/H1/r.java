package H1;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۲۷۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f۳۲۷۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۲۷۴j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, c2.d dVar) {
        super(dVar);
        this.f۳۲۷۳i = tVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۲۷۲h = obj;
        this.f۳۲۷۴j |= Integer.MIN_VALUE;
        Object objB = this.f۳۲۷۳i.b(null, this);
        return objB == p۰۱۱d2.a.f۸۰۵۰h ? objB : new Y1.j(objB);
    }
}
