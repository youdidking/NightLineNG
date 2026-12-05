package G0;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Comparable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z f۲۴۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z f۲۴۶۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z f۲۴۶۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final z f۲۴۶۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z f۲۴۶۷m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final z f۲۴۶۸n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final z f۲۴۶۹o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۲۴۷۰h;

    static {
        z zVar = new z(100);
        z zVar2 = new z(200);
        z zVar3 = new z(300);
        z zVar4 = new z(400);
        f۲۴۶۳i = zVar4;
        z zVar5 = new z(500);
        f۲۴۶۴j = zVar5;
        z zVar6 = new z(600);
        f۲۴۶۵k = zVar6;
        z zVar7 = new z(700);
        z zVar8 = new z(800);
        z zVar9 = new z(900);
        f۲۴۶۶l = zVar4;
        f۲۴۶۷m = zVar5;
        f۲۴۶۸n = zVar7;
        f۲۴۶۹o = zVar8;
        Z1.o.S(zVar, zVar2, zVar3, zVar4, zVar5, zVar6, zVar7, zVar8, zVar9);
    }

    public z(int i3) {
        this.f۲۴۷۰h = i3;
        if (1 > i3 || i3 >= 1001) {
            throw new IllegalArgumentException(A.k.d(i3, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(z zVar) {
        return p۰۴۵m2.j.g(this.f۲۴۷۰h, zVar.f۲۴۷۰h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z) {
            return this.f۲۴۷۰h == ((z) obj).f۲۴۷۰h;
        }
        return false;
    }

    public final int hashCode() {
        return this.f۲۴۷۰h;
    }

    public final String toString() {
        return A.k.j(new StringBuilder("FontWeight(weight="), this.f۲۴۷۰h, ')');
    }
}
