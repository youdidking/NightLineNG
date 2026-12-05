package E;

/* JADX INFO: renamed from: E.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۷۳e extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۳۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۱۳۷۹j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۰۷۳e(String str, int i3) {
        super(1);
        this.f۱۳۷۸i = i3;
        this.f۱۳۷۹j = str;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        String str = this.f۱۳۷۹j;
        p۰۸۸z0.j jVar = (p۰۸۸z0.j) obj;
        switch (this.f۱۳۷۸i) {
            case 0:
                p۰۸۸z0.s.d(jVar, str);
                break;
            case 1:
                p۰۸۸z0.s.d(jVar, str);
                p۰۸۸z0.s.e(jVar, 5);
                break;
            case 2:
                p۰۶۳s2.e[] eVarArr = p۰۸۸z0.s.f۱۲۴۴۹a;
                p۰۸۸z0.t tVar = p۰۸۸z0.q.f۱۲۴۲۵d;
                p۰۶۳s2.e[] eVarArr2 = p۰۸۸z0.s.f۱۲۴۴۹a;
                p۰۶۳s2.e eVar = eVarArr2[2];
                tVar.a(jVar, str);
                p۰۸۸z0.t tVar2 = p۰۸۸z0.q.f۱۲۴۳۵n;
                p۰۶۳s2.e eVar2 = eVarArr2[9];
                tVar2.a(jVar, Float.valueOf(0.0f));
                break;
            case 3:
                p۰۶۳s2.e[] eVarArr3 = p۰۸۸z0.s.f۱۲۴۴۹a;
                jVar.c(p۰۸۸z0.q.f۱۲۴۱۸D, str);
                break;
            default:
                p۰۸۸z0.s.d(jVar, str);
                break;
        }
        return nVar;
    }
}
