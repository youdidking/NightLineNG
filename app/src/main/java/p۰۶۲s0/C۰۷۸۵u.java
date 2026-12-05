package p۰۶۲s0;

import J.d;
import T.p;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.K;
import p۰۰۱a0.r;
import p۰۰۱a0.u;
import p۰۰۹d0.b;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۶q0.H;
import p۰۵۶q0.P;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۸۷z.s;

/* JADX INFO: renamed from: s0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۸۵u extends b0 {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final C۰۴۵۱h f۱۰۷۳۲U;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final p0 f۱۰۷۳۳S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Q f۱۰۷۳۴T;

    static {
        C۰۴۵۱h r3 = K.g();
        int i3 = u.f۶۹۸۳h;
        r3.e(u.f۶۹۷۹d);
        r3.k(1.0f);
        r3.l(1);
        f۱۰۷۳۲U = r3;
    }

    public C۰۷۸۵u(E e3) {
        super(e3);
        p0 p0Var = new p0();
        p0Var.f۶۴۷۳k = 0;
        this.f۱۰۷۳۳S = p0Var;
        p0Var.f۶۴۷۷o = this;
        this.f۱۰۷۳۴T = e3.f۱۰۴۸۲j != null ? new C۰۷۸۴t(this) : null;
    }

    @Override // p۰۵۶q0.G
    public final int A(int i3) {
        s sVarR = this.f۱۰۶۵۴s.r();
        H hB = sVarR.B();
        E e3 = (E) sVarR.f۱۲۳۰۵i;
        return hB.b((b0) e3.C.f۲۸۵۴d, e3.m(), i3);
    }

    @Override // p۰۶۲s0.b0
    public final void L0() {
        if (this.f۱۰۷۳۴T == null) {
            this.f۱۰۷۳۴T = new C۰۷۸۴t(this);
        }
    }

    @Override // p۰۵۶q0.G
    public final int M(int i3) {
        s sVarR = this.f۱۰۶۵۴s.r();
        H hB = sVarR.B();
        E e3 = (E) sVarR.f۱۲۳۰۵i;
        return hB.i((b0) e3.C.f۲۸۵۴d, e3.m(), i3);
    }

    @Override // p۰۶۲s0.b0
    public final Q O0() {
        return this.f۱۰۷۳۴T;
    }

    @Override // p۰۶۲s0.b0
    public final p Q0() {
        return this.f۱۰۷۳۳S;
    }

    @Override // p۰۵۶q0.G
    public final int V(int i3) {
        s sVarR = this.f۱۰۶۵۴s.r();
        H hB = sVarR.B();
        E e3 = (E) sVarR.f۱۲۳۰۵i;
        return hB.g((b0) e3.C.f۲۸۵۴d, e3.m(), i3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    @Override // p۰۶۲s0.b0
    public final void V0(C۰۷۷۰e r18, long j3, C۰۷۸۳s r21, boolean z3, boolean z4) {
        boolean z5;
        E e3 = this.f۱۰۶۵۴s;
        boolean z6 = false;
        if (r18.e(e3)) {
            if (o1(j3)) {
                z5 = z4;
            } else {
                if (z3) {
                    float fH0 = H0(j3, P0());
                    if (!Float.isInfinite(fH0) && !Float.isNaN(fH0)) {
                        z5 = false;
                    }
                }
                z5 = z4;
            }
            z6 = true;
        } else {
            z5 = z4;
        }
        if (z6) {
            int i3 = r21.f۱۰۷۲۶j;
            d dVarU = e3.u();
            int i4 = dVarU.f۴۰۱۵j;
            if (i4 > 0) {
                Object[] objArr = dVarU.f۴۰۱۳h;
                int i5 = i4 - 1;
                do {
                    E e4 = (E) objArr[i5];
                    if (e4.E()) {
                        r18.b(e4, j3, r21, z3, z5);
                        long jB = r21.b();
                        if (Float.intBitsToFloat((int) (jB >> 32)) < 0.0f && ((int) (jB & 4294967295L)) != 0) {
                            if (!r21.f۱۰۷۲۸l) {
                                break;
                            }
                            r21.f۱۰۷۲۶j = r21.f۱۰۷۲۷k - 1;
                            i5--;
                        } else {
                            i5--;
                        }
                    } else {
                        i5--;
                    }
                } while (i5 >= 0);
            }
            r21.f۱۰۷۲۶j = i3;
        }
    }

    @Override // p۰۵۶q0.G
    public final P a(long j3) {
        i0(j3);
        E e3 = this.f۱۰۶۵۴s;
        d dVarV = e3.v();
        int i3 = dVarV.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarV.f۴۰۱۳h;
            int i4 = 0;
            do {
                ((E) objArr[i4]).f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۵۳r = 3;
                i4++;
            } while (i4 < i3);
        }
        g1(e3.f۱۰۴۹۴v.c(this, e3.m(), j3));
        a1();
        return this;
    }

    @Override // p۰۵۶q0.G
    public final int c(int i3) {
        s sVarR = this.f۱۰۶۵۴s.r();
        H hB = sVarR.B();
        E e3 = (E) sVarR.f۱۲۳۰۵i;
        return hB.a((b0) e3.C.f۲۸۵۴d, e3.m(), i3);
    }

    @Override // p۰۶۲s0.b0
    public final void c1(r rVar, b bVar) {
        E e3 = this.f۱۰۶۵۴s;
        h0 h0VarA = H.a(e3);
        d dVarU = e3.u();
        int i3 = dVarU.f۴۰۱۵j;
        if (i3 > 0) {
            Object[] objArr = dVarU.f۴۰۱۳h;
            int i4 = 0;
            do {
                E e4 = (E) objArr[i4];
                if (e4.E()) {
                    e4.j(rVar, bVar);
                }
                i4++;
            } while (i4 < i3);
        }
        if (((C۰۸۴۵t) h0VarA).getShowLayoutBounds()) {
            J0(rVar, f۱۰۷۳۲U);
        }
    }

    @Override // p۰۶۲s0.b0
    public final void d1(long j3, float f3, b bVar) {
        if (this.f۱۰۶۵۵t) {
            Q qO0 = O0();
            j.c(qO0);
            e1(qO0.f۱۰۵۹۵t, f3, null, bVar);
        } else {
            e1(j3, f3, null, bVar);
        }
        if (this.f۱۰۵۸۹n) {
            return;
        }
        b1();
        this.f۱۰۶۵۴s.f۱۰۴۷۰D.f۱۰۵۸۳r.y0();
    }

    @Override // p۰۵۶q0.P
    public final void e0(long j3, float f3, c cVar) {
        b bVar;
        long j4;
        if (this.f۱۰۶۵۵t) {
            Q qO0 = O0();
            j.c(qO0);
            j4 = qO0.f۱۰۵۹۵t;
            bVar = null;
        } else {
            bVar = null;
            j4 = j3;
        }
        e1(j4, f3, cVar, bVar);
        if (this.f۱۰۵۸۹n) {
            return;
        }
        b1();
        this.f۱۰۶۵۴s.f۱۰۴۷۰D.f۱۰۵۸۳r.y0();
    }

    @Override // p۰۶۲s0.P
    public final int m0(C۰۷۲۹n r6) {
        Q q3 = this.f۱۰۷۳۴T;
        if (q3 != null) {
            return q3.m0(r6);
        }
        K k2 = this.f۱۰۶۵۴s.f۱۰۴۷۰D.f۱۰۵۸۳r;
        boolean z3 = k2.f۱۰۵۵۴s;
        F f3 = k2.f۱۰۵۳۵B;
        if (!z3) {
            N n3 = k2.f۱۰۵۴۷O;
            if (n3.f۱۰۵۶۸c == 1) {
                f3.f۱۰۵۰۴f = true;
                if (f3.f۱۰۵۰۰b) {
                    n3.f۱۰۵۷۰e = true;
                    n3.f۱۰۵۷۱f = true;
                }
            } else {
                f3.f۱۰۵۰۵g = true;
            }
        }
        k2.G().f۱۰۵۹۰o = true;
        k2.g();
        k2.G().f۱۰۵۹۰o = false;
        Integer num = (Integer) f3.f۱۰۵۰۷i.get(r6);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
