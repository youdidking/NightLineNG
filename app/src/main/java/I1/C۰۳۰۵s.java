package I1;

/* JADX INFO: renamed from: I1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۳۰۵s extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۳۹۰۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۳۹۰۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۳۱۱u f۳۹۰۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۳۹۰۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۳۰۵s(C۰۳۱۱u r3, c2.d dVar) {
        super(dVar);
        this.f۳۹۰۴j = r3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۹۰۳i = obj;
        this.f۳۹۰۵k |= Integer.MIN_VALUE;
        return this.f۳۹۰۴j.e(null, this);
    }
}
