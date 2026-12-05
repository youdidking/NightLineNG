package I1;

/* JADX INFO: renamed from: I1.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۱۶v1 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۹۵۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x1 f۳۹۵۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۹۵۷j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۱۶v1(x1 x1Var, c2.d dVar) {
        super(dVar);
        this.f۳۹۵۶i = x1Var;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۹۵۵h = obj;
        this.f۳۹۵۷j |= Integer.MIN_VALUE;
        Object objD = this.f۳۹۵۶i.d(null, this);
        return objD == p۰۱۱d2.a.f۸۰۵۰h ? objD : new Y1.j(objD);
    }
}
