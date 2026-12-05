package H;

import A2.AbstractC۰۰۰۲c;

/* JADX INFO: loaded from: classes.dex */
public final class X implements c2.h, O0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ X f۲۷۲۲i = new X(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final X f۲۷۲۳j = new X(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final X f۲۷۲۴k = new X(2);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final X f۲۷۲۵l = new X(3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final X f۲۷۲۶m = new X(4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۲۷۲۷h;

    public /* synthetic */ X(int i3) {
        this.f۲۷۲۷h = i3;
    }

    public static final void b(X x3) {
        p۰۹۰z2.V v3;
        Object obj;
        N.b bVar;
        p۰۹۰z2.V v4 = B0.f۲۵۶۰v;
        do {
            v3 = B0.f۲۵۶۰v;
            obj = (K.c) v3.getValue();
            bVar = (N.b) obj;
            M.c cVarA = bVar.f۴۵۸۶j;
            N.a aVar = (N.a) cVarA.get(x3);
            if (aVar != null) {
                int iHashCode = x3 != null ? x3.hashCode() : 0;
                M.n nVar = cVarA.f۴۴۴۵h;
                M.n nVarV = nVar.v(iHashCode, 0, x3);
                if (nVar != nVarV) {
                    cVarA = nVarV == null ? M.c.f۴۴۴۴j : new M.c(nVarV, cVarA.f۴۴۴۶i - 1);
                }
                O.b bVar2 = O.b.f۴۷۰۷a;
                Object obj2 = aVar.f۴۵۸۱a;
                boolean z3 = obj2 != bVar2;
                Object obj3 = aVar.f۴۵۸۲b;
                if (z3) {
                    Object obj4 = cVarA.get(obj2);
                    p۰۴۵m2.j.c(obj4);
                    cVarA = cVarA.a(obj2, new N.a(((N.a) obj4).f۴۵۸۱a, obj3));
                }
                if (obj3 != bVar2) {
                    Object obj5 = cVarA.get(obj3);
                    p۰۴۵m2.j.c(obj5);
                    cVarA = cVarA.a(obj3, new N.a(obj2, ((N.a) obj5).f۴۵۸۲b));
                }
                Object obj6 = obj2 != bVar2 ? bVar.f۴۵۸۴h : obj3;
                if (obj3 != bVar2) {
                    obj2 = bVar.f۴۵۸۵i;
                }
                bVar = new N.b(obj6, obj2, cVarA);
            }
            if (obj == bVar) {
                return;
            }
            B2.x xVar = AbstractC۰۰۰۲c.f۱۱۰b;
            if (obj == null) {
                obj = xVar;
            }
        } while (!v3.l(obj, bVar));
    }

    @Override // H.O0
    public boolean a(Object obj, Object obj2) {
        switch (this.f۲۷۲۷h) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return p۰۴۵m2.j.a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f۲۷۲۷h) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
        }
    }
}
