package p۰۰۱a0;

import N0.b;
import N0.k;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class M implements b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public k f۶۹۰۱A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public I f۶۹۰۲B;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۶۹۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f۶۹۰۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f۶۹۰۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f۶۹۰۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f۶۹۰۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f۶۹۰۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f۶۹۰۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f۶۹۱۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f۶۹۱۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f۶۹۱۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f۶۹۱۳r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f۶۹۱۴s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f۶۹۱۵t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f۶۹۱۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public O f۶۹۱۷v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۶۹۱۸w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f۶۹۱۹x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f۶۹۲۰y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public b f۶۹۲۱z;

    public final void a(float f3) {
        if (this.f۶۹۰۶k == f3) {
            return;
        }
        this.f۶۹۰۳h |= 4;
        this.f۶۹۰۶k = f3;
    }

    @Override // N0.b
    public final float b() {
        return this.f۶۹۲۱z.b();
    }

    public final void c(long j3) {
        if (u.c(this.f۶۹۱۰o, j3)) {
            return;
        }
        this.f۶۹۰۳h |= 64;
        this.f۶۹۱۰o = j3;
    }

    public final void d(boolean z3) {
        if (this.f۶۹۱۸w != z3) {
            this.f۶۹۰۳h |= 16384;
            this.f۶۹۱۸w = z3;
        }
    }

    public final void e(float f3) {
        if (this.f۶۹۰۴i == f3) {
            return;
        }
        this.f۶۹۰۳h |= 1;
        this.f۶۹۰۴i = f3;
    }

    public final void g(float f3) {
        if (this.f۶۹۰۵j == f3) {
            return;
        }
        this.f۶۹۰۳h |= 2;
        this.f۶۹۰۵j = f3;
    }

    public final void h(float f3) {
        if (this.f۶۹۰۹n == f3) {
            return;
        }
        this.f۶۹۰۳h |= 32;
        this.f۶۹۰۹n = f3;
    }

    public final void i(O o3) {
        if (j.a(this.f۶۹۱۷v, o3)) {
            return;
        }
        this.f۶۹۰۳h |= 8192;
        this.f۶۹۱۷v = o3;
    }

    public final void k(long j3) {
        if (u.c(this.f۶۹۱۱p, j3)) {
            return;
        }
        this.f۶۹۰۳h |= 128;
        this.f۶۹۱۱p = j3;
    }

    public final void m(long j3) {
        if (S.a(this.f۶۹۱۶u, j3)) {
            return;
        }
        this.f۶۹۰۳h |= 4096;
        this.f۶۹۱۶u = j3;
    }

    @Override // N0.b
    public final float r() {
        return this.f۶۹۲۱z.r();
    }
}
