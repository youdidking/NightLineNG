package Q;

import G0.C۰۱۷۲l;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f۶۱۲۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ m f۶۱۳۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f۶۱۳۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f۶۱۳۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۳۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object[] f۶۱۳۴n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, m mVar, j jVar, String str, Object obj, Object[] objArr) {
        super(0);
        this.f۶۱۲۹i = bVar;
        this.f۶۱۳۰j = mVar;
        this.f۶۱۳۱k = jVar;
        this.f۶۱۳۲l = str;
        this.f۶۱۳۳m = obj;
        this.f۶۱۳۴n = objArr;
    }

    @Override // p۰۴۱l2.a
    public final Object invoke() throws Throwable {
        boolean z3;
        b bVar = this.f۶۱۲۹i;
        j jVar = bVar.f۶۱۳۶i;
        j jVar2 = this.f۶۱۳۱k;
        boolean z4 = true;
        if (jVar != jVar2) {
            bVar.f۶۱۳۶i = jVar2;
            z3 = true;
        } else {
            z3 = false;
        }
        String str = bVar.f۶۱۳۷j;
        String str2 = this.f۶۱۳۲l;
        if (p۰۴۵m2.j.a(str, str2)) {
            z4 = z3;
        } else {
            bVar.f۶۱۳۷j = str2;
        }
        bVar.f۶۱۳۵h = this.f۶۱۳۰j;
        bVar.f۶۱۳۸k = this.f۶۱۳۳m;
        bVar.f۶۱۳۹l = this.f۶۱۳۴n;
        C۰۱۷۲l r3 = bVar.f۶۱۴۰m;
        if (r3 != null && z4) {
            r3.B();
            bVar.f۶۱۴۰m = null;
            bVar.a();
        }
        return Y1.n.f۶۷۷۲a;
    }
}
