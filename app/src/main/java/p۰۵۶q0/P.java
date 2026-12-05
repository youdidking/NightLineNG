package p۰۵۶q0;

import N0.j;
import X.k;
import p۰۰۰a.a;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class P {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۰۰۴۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۱۰۰۴۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f۱۰۰۴۶j = a.m(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f۱۰۰۴۷k = S.f۱۰۰۵۲a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f۱۰۰۴۸l = 0;

    public abstract int Z(C۰۷۲۹n r3);

    public final int c0() {
        return (int) (this.f۱۰۰۴۶j >> 32);
    }

    public final void d0() {
        this.f۱۰۰۴۴h = k.s((int) (this.f۱۰۰۴۶j >> 32), N0.a.j(this.f۱۰۰۴۷k), N0.a.h(this.f۱۰۰۴۷k));
        int iS = k.s((int) (this.f۱۰۰۴۶j & 4294967295L), N0.a.i(this.f۱۰۰۴۷k), N0.a.g(this.f۱۰۰۴۷k));
        this.f۱۰۰۴۵i = iS;
        int i3 = this.f۱۰۰۴۴h;
        long j3 = this.f۱۰۰۴۶j;
        this.f۱۰۰۴۸l = p۰۵۳o2.a.j((i3 - ((int) (j3 >> 32))) / 2, (iS - ((int) (j3 & 4294967295L))) / 2);
    }

    public abstract void e0(long j3, float f3, c cVar);

    public final void f0(long j3) {
        if (j.a(this.f۱۰۰۴۶j, j3)) {
            return;
        }
        this.f۱۰۰۴۶j = j3;
        d0();
    }

    public final void i0(long j3) {
        if (N0.a.b(this.f۱۰۰۴۷k, j3)) {
            return;
        }
        this.f۱۰۰۴۷k = j3;
        d0();
    }

    public Object q() {
        return null;
    }
}
