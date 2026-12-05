package c2;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p۰۴۵m2.k implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f۷۹۱۱j = new b(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f۷۹۱۲k = new b(2, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۷۹۱۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i3, int i4) {
        super(i3);
        this.f۷۹۱۳i = i4;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        c cVar;
        switch (this.f۷۹۱۳i) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                p۰۴۵m2.j.f(str, "acc");
                p۰۴۵m2.j.f(gVar, "element");
                if (str.length() == 0) {
                    return gVar.toString();
                }
                return str + ", " + gVar;
            default:
                i iVar = (i) obj;
                g gVar2 = (g) obj2;
                p۰۴۵m2.j.f(iVar, "acc");
                p۰۴۵m2.j.f(gVar2, "element");
                i iVarA = iVar.A(gVar2.getKey());
                j jVar = j.f۷۹۱۸h;
                if (iVarA == jVar) {
                    return gVar2;
                }
                e eVar = e.f۷۹۱۶h;
                f fVar = (f) iVarA.O(eVar);
                if (fVar == null) {
                    cVar = new c(gVar2, iVarA);
                } else {
                    i iVarA2 = iVarA.A(eVar);
                    if (iVarA2 == jVar) {
                        return new c(fVar, gVar2);
                    }
                    cVar = new c(fVar, new c(gVar2, iVarA2));
                }
                return cVar;
        }
    }
}
