package p۰۰۵b1;

import A.k;
import W0.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f۷۸۱۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c[] f۷۸۱۳b;

    public J() {
        this(new T());
    }

    public final void a() {
        c[] cVarArr = this.f۷۸۱۳b;
        if (cVarArr != null) {
            c cVarF = cVarArr[0];
            c cVarF2 = cVarArr[1];
            T t3 = this.f۷۸۱۲a;
            if (cVarF2 == null) {
                cVarF2 = t3.f۷۸۳۲a.f(2);
            }
            if (cVarF == null) {
                cVarF = t3.f۷۸۳۲a.f(1);
            }
            g(c.a(cVarF, cVarF2));
            c cVar = this.f۷۸۱۳b[4];
            if (cVar != null) {
                f(cVar);
            }
            c cVar2 = this.f۷۸۱۳b[5];
            if (cVar2 != null) {
                d(cVar2);
            }
            c cVar3 = this.f۷۸۱۳b[6];
            if (cVar3 != null) {
                h(cVar3);
            }
        }
    }

    public abstract T b();

    public void c(int i3, c cVar) {
        char c3;
        if (this.f۷۸۱۳b == null) {
            this.f۷۸۱۳b = new c[9];
        }
        for (int i4 = 1; i4 <= 256; i4 <<= 1) {
            if ((i3 & i4) != 0) {
                c[] cVarArr = this.f۷۸۱۳b;
                if (i4 != 1) {
                    c3 = 2;
                    if (i4 == 2) {
                        c3 = 1;
                    } else if (i4 != 4) {
                        c3 = '\b';
                        if (i4 == 8) {
                            c3 = 3;
                        } else if (i4 == 16) {
                            c3 = 4;
                        } else if (i4 == 32) {
                            c3 = 5;
                        } else if (i4 == 64) {
                            c3 = 6;
                        } else if (i4 == 128) {
                            c3 = 7;
                        } else if (i4 != 256) {
                            throw new IllegalArgumentException(k.d(i4, "type needs to be >= FIRST and <= LAST, type="));
                        }
                    }
                } else {
                    c3 = 0;
                }
                cVarArr[c3] = cVar;
            }
        }
    }

    public abstract void e(c cVar);

    public abstract void g(c cVar);

    public J(T t3) {
        this.f۷۸۱۲a = t3;
    }

    public void d(c cVar) {
    }

    public void f(c cVar) {
    }

    public void h(c cVar) {
    }
}
