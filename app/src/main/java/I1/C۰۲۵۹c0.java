package I1;

/* JADX INFO: renamed from: I1.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۵۹c0 extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۶۷۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C۰۳۱۱u f۳۶۸۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۶۸۱j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۲۵۹c0(C۰۳۱۱u r3, c2.d dVar) {
        super(dVar);
        this.f۳۶۸۰i = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۶۷۹h = obj;
        this.f۳۶۸۱j |= Integer.MIN_VALUE;
        Object objC = this.f۳۶۸۰i.c(null, this);
        return objC == p۰۱۱d2.a.f۸۰۵۰h ? objC : new Y1.j(objC);
    }
}
