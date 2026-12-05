package p۰۳۸l;

import p۰۰۱a0.K;
import p۰۰۱a0.S;
import p۰۰۱a0.u;
import p۰۰۴b0.d;
import p۰۴۱l2.c;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.C۰۶۲۶o;
import p۰۴۲m.C۰۶۲۸q;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class t extends k implements c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final t f۸۸۲۰j = new t(1, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t f۸۸۲۱k = new t(1, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t f۸۸۲۲l = new t(1, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t f۸۸۲۳m = new t(1, 3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t f۸۸۲۴n = new t(1, 4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۸۸۲۵i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(int i3, int i4) {
        super(i3);
        this.f۸۸۲۵i = i4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۸۸۲۵i) {
            case 0:
                long jA = u.a(((u) obj).f۶۹۸۴a, d.f۷۷۳۸t);
                return new C۰۶۲۸q(u.d(jA), u.h(jA), u.g(jA), u.e(jA));
            case 1:
                long j3 = ((S) obj).f۶۹۴۵a;
                return new C۰۶۲۶o(S.b(j3), S.c(j3));
            case 2:
                C۰۶۲۶o r5 = (C۰۶۲۶o) obj;
                return new S(K.i(r5.f۹۱۶۱a, r5.f۹۱۶۲b));
            case 3:
                return AbstractC۰۶۱۶e.h(0.0f, null, 7);
            default:
                return z.f۸۸۴۶c;
        }
    }
}
