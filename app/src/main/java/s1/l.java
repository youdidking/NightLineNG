package s1;

/* JADX INFO: loaded from: classes.dex */
public final class l extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۸۱۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ z f۱۰۸۱۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(z zVar, int i3) {
        super(1);
        this.f۱۰۸۱۱i = i3;
        this.f۱۰۸۱۲j = zVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        u uVar = (u) obj;
        switch (this.f۱۰۸۱۱i) {
            case 0:
                p۰۴۵m2.j.f(uVar, "destination");
                break;
            default:
                p۰۴۵m2.j.f(uVar, "destination");
                break;
        }
        return Boolean.valueOf(!this.f۱۰۸۱۲j.f۱۰۸۸۴m.containsKey(Integer.valueOf(uVar.f۱۰۸۴۹n)));
    }
}
