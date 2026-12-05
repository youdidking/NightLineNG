package D;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f۷۶۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۷۶۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p f۷۶۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۷۷۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, c2.d dVar) {
        super(dVar);
        this.f۷۶۹j = pVar;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۷۶۸i = obj;
        this.f۷۷۰k |= Integer.MIN_VALUE;
        return this.f۷۶۹j.a(this);
    }
}
