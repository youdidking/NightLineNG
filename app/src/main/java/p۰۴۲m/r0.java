package p۰۴۲m;

/* JADX INFO: loaded from: classes.dex */
public final class r0 implements o0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s0 f۹۱۷۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۹۱۷۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f۹۱۷۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f۹۱۷۴k;

    public r0(s0 s0Var, int i3, long j3) {
        this.f۹۱۷۱h = s0Var;
        this.f۹۱۷۲i = i3;
        this.f۹۱۷۳j = ((long) (s0Var.f() + s0Var.d())) * 1000000;
        this.f۹۱۷۴k = j3 * 1000000;
    }

    @Override // p۰۴۲m.o0
    public final boolean a() {
        return true;
    }

    public final long b(long j3) {
        long j4 = j3 + this.f۹۱۷۴k;
        if (j4 <= 0) {
            return 0L;
        }
        long j5 = this.f۹۱۷۳j;
        long j6 = j4 / j5;
        return (this.f۹۱۷۲i == 1 || j6 % ((long) 2) == 0) ? j4 - (j6 * j5) : ((j6 + 1) * j5) - j4;
    }

    public final r c(long j3, r rVar, r rVar2, r rVar3) {
        long j4 = this.f۹۱۷۴k;
        long j5 = j3 + j4;
        long j6 = this.f۹۱۷۳j;
        return j5 > j6 ? this.f۹۱۷۱h.e(j6 - j4, rVar, rVar3, rVar2) : rVar2;
    }

    @Override // p۰۴۲m.o0
    public final r e(long j3, r rVar, r rVar2, r rVar3) {
        return this.f۹۱۷۱h.e(b(j3), rVar, rVar2, c(j3, rVar, rVar3, rVar2));
    }

    @Override // p۰۴۲m.o0
    public final r g(long j3, r rVar, r rVar2, r rVar3) {
        return this.f۹۱۷۱h.g(b(j3), rVar, rVar2, c(j3, rVar, rVar3, rVar2));
    }

    @Override // p۰۴۲m.o0
    public final long i(r rVar, r rVar2, r rVar3) {
        return Long.MAX_VALUE;
    }
}
