package H1;

/* JADX INFO: loaded from: classes.dex */
public final class G extends p۰۱۵e2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f۳۰۴۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H f۳۰۴۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۳۰۴۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(H h3, c2.d dVar) {
        super(dVar);
        this.f۳۰۴۸i = h3;
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) {
        this.f۳۰۴۷h = obj;
        this.f۳۰۴۹j |= Integer.MIN_VALUE;
        return this.f۳۰۴۸i.h(null, this);
    }
}
