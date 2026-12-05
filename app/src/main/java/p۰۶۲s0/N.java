package p۰۶۲s0;

import p۰۳۶k0.c;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f۱۰۵۶۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۱۰۵۶۷b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۱۰۵۶۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۱۰۵۷۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f۱۰۵۷۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f۱۰۵۷۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f۱۰۵۷۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۱۰۵۷۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۱۰۵۷۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۱۰۵۷۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f۱۰۵۷۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۱۰۵۷۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f۱۰۵۷۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f۱۰۵۸۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f۱۰۵۸۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f۱۰۵۸۲q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public J f۱۰۵۸۴s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۱۰۵۶۸c = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final K f۱۰۵۸۳r = new K(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f۱۰۵۸۵t = c.d(0, 0, 15);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final M f۱۰۵۸۶u = new M(0, this);

    public N(E e3) {
        this.f۱۰۵۶۶a = e3;
    }

    public final b0 a() {
        return (b0) this.f۱۰۵۶۶a.C.f۲۸۵۴d;
    }

    public final void b(int i3) {
        int i4 = this.f۱۰۵۷۹n;
        this.f۱۰۵۷۹n = i3;
        if ((i4 == 0) != (i3 == 0)) {
            E eS = this.f۱۰۵۶۶a.s();
            N n3 = eS != null ? eS.f۱۰۴۷۰D : null;
            if (n3 != null) {
                n3.b(i3 == 0 ? n3.f۱۰۵۷۹n - 1 : n3.f۱۰۵۷۹n + 1);
            }
        }
    }

    public final void c(int i3) {
        int i4 = this.f۱۰۵۸۲q;
        this.f۱۰۵۸۲q = i3;
        if ((i4 == 0) != (i3 == 0)) {
            E eS = this.f۱۰۵۶۶a.s();
            N n3 = eS != null ? eS.f۱۰۴۷۰D : null;
            if (n3 != null) {
                n3.c(i3 == 0 ? n3.f۱۰۵۸۲q - 1 : n3.f۱۰۵۸۲q + 1);
            }
        }
    }

    public final void d(boolean z3) {
        int i3;
        if (this.f۱۰۵۷۸m != z3) {
            this.f۱۰۵۷۸m = z3;
            if (z3 && !this.f۱۰۵۷۷l) {
                i3 = this.f۱۰۵۷۹n + 1;
            } else if (z3 || this.f۱۰۵۷۷l) {
                return;
            } else {
                i3 = this.f۱۰۵۷۹n - 1;
            }
            b(i3);
        }
    }

    public final void e(boolean z3) {
        int i3;
        if (this.f۱۰۵۷۷l != z3) {
            this.f۱۰۵۷۷l = z3;
            if (z3 && !this.f۱۰۵۷۸m) {
                i3 = this.f۱۰۵۷۹n + 1;
            } else if (z3 || this.f۱۰۵۷۸m) {
                return;
            } else {
                i3 = this.f۱۰۵۷۹n - 1;
            }
            b(i3);
        }
    }

    public final void f(boolean z3) {
        int i3;
        if (this.f۱۰۵۸۱p != z3) {
            this.f۱۰۵۸۱p = z3;
            if (z3 && !this.f۱۰۵۸۰o) {
                i3 = this.f۱۰۵۸۲q + 1;
            } else if (z3 || this.f۱۰۵۸۰o) {
                return;
            } else {
                i3 = this.f۱۰۵۸۲q - 1;
            }
            c(i3);
        }
    }

    public final void g(boolean z3) {
        int i3;
        if (this.f۱۰۵۸۰o != z3) {
            this.f۱۰۵۸۰o = z3;
            if (z3 && !this.f۱۰۵۸۱p) {
                i3 = this.f۱۰۵۸۲q + 1;
            } else if (z3 || this.f۱۰۵۸۱p) {
                return;
            } else {
                i3 = this.f۱۰۵۸۲q - 1;
            }
            c(i3);
        }
    }

    public final void h() {
        K k2 = this.f۱۰۵۸۳r;
        Object obj = k2.f۱۰۵۶۰y;
        E e3 = this.f۱۰۵۶۶a;
        N n3 = k2.f۱۰۵۴۷O;
        if ((obj != null || n3.a().q() != null) && k2.f۱۰۵۵۹x) {
            k2.f۱۰۵۵۹x = false;
            k2.f۱۰۵۶۰y = n3.a().q();
            E eS = e3.s();
            if (eS != null) {
                E.U(eS, false, 7);
            }
        }
        J j3 = this.f۱۰۵۸۴s;
        if (j3 != null) {
            Object obj2 = j3.f۱۰۵۱۷D;
            N n4 = j3.f۱۰۵۱۹F;
            if (obj2 == null) {
                Q qO0 = n4.a().O0();
                j.c(qO0);
                if (qO0.f۱۰۵۹۴s.q() == null) {
                    return;
                }
            }
            if (j3.C) {
                j3.C = false;
                Q qO1 = n4.a().O0();
                j.c(qO1);
                j3.f۱۰۵۱۷D = qO1.f۱۰۵۹۴s.q();
                if (AbstractC۰۷۷۲g.p(e3)) {
                    E eS2 = e3.s();
                    if (eS2 != null) {
                        E.U(eS2, false, 7);
                        return;
                    }
                    return;
                }
                E eS3 = e3.s();
                if (eS3 != null) {
                    E.S(eS3, false, 7);
                }
            }
        }
    }
}
