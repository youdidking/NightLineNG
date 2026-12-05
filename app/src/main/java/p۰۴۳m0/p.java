package p۰۴۳m0;

import Z.c;
import Z.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۶۳۷a f۹۲۴۹a = new C۰۶۳۷a(1000);

    static {
        new C۰۶۳۷a(1007);
        new C۰۶۳۷a(1008);
        new C۰۶۳۷a(1002);
    }

    public static final boolean a(r rVar) {
        return !rVar.f۹۲۵۸h && rVar.f۹۲۵۴d;
    }

    public static final boolean b(r rVar) {
        return (rVar.b() || !rVar.f۹۲۵۸h || rVar.f۹۲۵۴d) ? false : true;
    }

    public static final boolean c(r rVar) {
        return rVar.f۹۲۵۸h && !rVar.f۹۲۵۴d;
    }

    public static final boolean d(int i3, int i4) {
        return i3 == i4;
    }

    public static final boolean e(int i3, int i4) {
        return i3 == i4;
    }

    public static final boolean f(r rVar, long j3) {
        long j4 = rVar.f۹۲۵۳c;
        float fD = c.d(j4);
        float fE = c.e(j4);
        return fD < 0.0f || fD > ((float) ((int) (j3 >> 32))) || fE < 0.0f || fE > ((float) ((int) (j3 & 4294967295L)));
    }

    public static final boolean g(r rVar, long j3, long j4) {
        if (!e(rVar.f۹۲۵۹i, 1)) {
            return f(rVar, j3);
        }
        long j5 = rVar.f۹۲۵۳c;
        float fD = c.d(j5);
        float fE = c.e(j5);
        return fD < (-f.d(j4)) || fD > f.d(j4) + ((float) ((int) (j3 >> 32))) || fE < (-f.b(j4)) || fE > f.b(j4) + ((float) ((int) (j3 & 4294967295L)));
    }

    public static final long h(r rVar, boolean z3) {
        long jG = c.g(rVar.f۹۲۵۳c, rVar.f۹۲۵۷g);
        if (z3 || !rVar.b()) {
            return jG;
        }
        return 0L;
    }
}
