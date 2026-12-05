package B0;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f۵۲۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f۵۲۲b = 0;

    static {
        N0.n[] nVarArr = N0.m.f۴۶۱۱b;
        f۵۲۱a = N0.m.f۴۶۱۲c;
    }

    public static final t a(t tVar, int i3, int i4, long j3, M0.o oVar, v vVar, M0.g gVar, int i5, int i6, M0.p pVar) {
        long j4;
        int i7 = i3;
        int i8 = i4;
        M0.o oVar2 = oVar;
        v vVar2 = vVar;
        M0.g gVar2 = gVar;
        int i9 = i5;
        int i10 = i6;
        M0.p pVar2 = pVar;
        if (M0.i.a(i3, Integer.MIN_VALUE) || M0.i.a(i3, tVar.f۵۱۲a)) {
            if (!p۰۳۶k0.c.l0(j3)) {
                j4 = j3;
                if (N0.m.a(j4, tVar.f۵۱۴c)) {
                }
            } else {
                j4 = j3;
            }
            if ((oVar2 == null || oVar2.equals(tVar.f۵۱۵d)) && ((M0.k.a(i8, Integer.MIN_VALUE) || M0.k.a(i8, tVar.f۵۱۳b)) && ((vVar2 == null || vVar2.equals(tVar.f۵۱۶e)) && ((gVar2 == null || gVar2.equals(tVar.f۵۱۷f)) && ((i9 == 0 || i9 == tVar.f۵۱۸g) && ((M0.d.a(i10, Integer.MIN_VALUE) || M0.d.a(i10, tVar.f۵۱۹h)) && (pVar2 == null || pVar2.equals(tVar.f۵۲۰i)))))))) {
                return tVar;
            }
        } else {
            j4 = j3;
        }
        long j5 = p۰۳۶k0.c.l0(j3) ? tVar.f۵۱۴c : j4;
        if (oVar2 == null) {
            oVar2 = tVar.f۵۱۵d;
        }
        if (M0.i.a(i3, Integer.MIN_VALUE)) {
            i7 = tVar.f۵۱۲a;
        }
        if (M0.k.a(i8, Integer.MIN_VALUE)) {
            i8 = tVar.f۵۱۳b;
        }
        v vVar3 = tVar.f۵۱۶e;
        if (vVar3 != null && vVar2 == null) {
            vVar2 = vVar3;
        }
        if (gVar2 == null) {
            gVar2 = tVar.f۵۱۷f;
        }
        if (i9 == 0) {
            i9 = tVar.f۵۱۸g;
        }
        if (M0.d.a(i10, Integer.MIN_VALUE)) {
            i10 = tVar.f۵۱۹h;
        }
        if (pVar2 == null) {
            pVar2 = tVar.f۵۲۰i;
        }
        return new t(i7, i8, j5, oVar2, vVar2, gVar2, i9, i10, pVar2);
    }
}
