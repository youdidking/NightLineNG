package p۰۴۲m;

import H0.t;
import H2.e;
import p۰۷۹x.p0;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements p0, t {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۹۱۷۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۹۱۷۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f۹۱۷۷j;

    public s0(int i3, int i4, InterfaceC۰۶۳۴x r5) {
        this.f۹۱۷۵h = i3;
        this.f۹۱۷۶i = i4;
        this.f۹۱۷۷j = new e(new C(i3, i4, r5));
    }

    @Override // H0.t
    public int b(int i3) {
        int iB = ((t) this.f۹۱۷۷j).b(i3);
        if (i3 >= 0 && i3 <= this.f۹۱۷۶i) {
            p0.c(iB, this.f۹۱۷۵h, i3);
        }
        return iB;
    }

    @Override // H0.t
    public int c(int i3) {
        int iC = ((t) this.f۹۱۷۷j).c(i3);
        if (i3 >= 0 && i3 <= this.f۹۱۷۵h) {
            p0.b(iC, this.f۹۱۷۶i, i3);
        }
        return iC;
    }

    public int d() {
        return this.f۹۱۷۶i;
    }

    @Override // p۰۴۲m.o0
    public r e(long j3, r rVar, r rVar2, r rVar3) {
        return ((e) this.f۹۱۷۷j).e(j3, rVar, rVar2, rVar3);
    }

    public int f() {
        return this.f۹۱۷۵h;
    }

    @Override // p۰۴۲m.o0
    public r g(long j3, r rVar, r rVar2, r rVar3) {
        return ((e) this.f۹۱۷۷j).g(j3, rVar, rVar2, rVar3);
    }

    @Override // p۰۴۲m.o0
    public long i(r rVar, r rVar2, r rVar3) {
        return ((long) (f() + d())) * 1000000;
    }

    public s0(t tVar, int i3, int i4) {
        this.f۹۱۷۷j = tVar;
        this.f۹۱۷۵h = i3;
        this.f۹۱۷۶i = i4;
    }
}
