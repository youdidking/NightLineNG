package B;

import p۰۴۲m.C۰۶۲۶o;

/* JADX INFO: loaded from: classes.dex */
public final class G extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final G f۱۸۰j = new G(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final G f۱۸۱k = new G(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final G f۱۸۲l = new G(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i3, int i4) {
        super(i3);
        this.f۱۸۳i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۱۸۳i) {
            case 0:
                long j3 = ((Z.c) obj).f۶۷۹۴a;
                return X.d.D(j3) ? new C۰۶۲۶o(Z.c.d(j3), Z.c.e(j3)) : M.f۱۹۹a;
            case 1:
                C۰۶۲۶o r4 = (C۰۶۲۶o) obj;
                return new Z.c(X.d.g(r4.f۹۱۶۱a, r4.f۹۱۶۲b));
            default:
                return Y1.n.f۶۷۷۲a;
        }
    }
}
