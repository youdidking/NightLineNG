package p۰۶۲s0;

import B.e0;
import Y0.d;
import java.util.Map;
import p۰۳۱j.u;
import p۰۳۸l.H;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۱۹d;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۶q0.E;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.r;
import p۰۶۵t0.C۰۸۴۵t;

/* JADX INFO: loaded from: classes.dex */
public abstract class P extends p۰۵۶q0.P implements J, V {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f۱۰۵۸۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f۱۰۵۸۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f۱۰۵۹۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final E f۱۰۵۹۱p = new E(0, this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public u f۱۰۵۹۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public u f۱۰۵۹۳r;

    public static void C0(b0 b0Var) {
        F f3;
        b0 b0Var2 = b0Var.f۱۰۶۵۶u;
        E e3 = b0Var2 != null ? b0Var2.f۱۰۶۵۴s : null;
        E e4 = b0Var.f۱۰۶۵۴s;
        if (j.a(e3, e4)) {
            InterfaceC۰۷۶۷b r3 = e4.f۱۰۴۷۰D.f۱۰۵۸۳r.e();
            if (r3 == null || (f3 = ((K) r3).f۱۰۵۳۵B) == null) {
                return;
            }
        } else {
            f3 = e4.f۱۰۴۷۰D.f۱۰۵۸۳r.f۱۰۵۳۵B;
        }
        f3.g();
    }

    public abstract P A0();

    public abstract long B0();

    public abstract void D0();

    @Override // p۰۵۶q0.InterfaceC۰۷۳۰o
    public boolean H() {
        return false;
    }

    @Override // p۰۵۶q0.P
    public final int Z(C۰۷۲۹n r5) {
        int iM0;
        if (x0() && (iM0 = m0(r5)) != Integer.MIN_VALUE) {
            return iM0 + ((int) (this.f۱۰۰۴۸l & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract int m0(C۰۷۲۹n r3);

    public final void p0(l0 l0Var) {
        P pA0;
        j0 snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        float[] fArr2;
        long[] jArr2;
        int i3;
        int i4;
        if (!this.f۱۰۵۹۰o && l0Var.f۱۰۷۰۹h.k() != null) {
            u uVar = this.f۱۰۵۹۳r;
            if (uVar == null) {
                uVar = new u();
                this.f۱۰۵۹۳r = uVar;
            }
            u uVar2 = this.f۱۰۵۹۲q;
            if (uVar2 == null) {
                uVar2 = new u();
                this.f۱۰۵۹۲q = uVar2;
            }
            Object[] objArr2 = uVar2.f۸۶۲۹b;
            float[] fArr3 = uVar2.f۸۶۳۰c;
            long[] jArr3 = uVar2.f۸۶۲۸a;
            int length = jArr3.length - 2;
            char c3 = 7;
            long j3 = -9187201950435737472L;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j4 = jArr3[i5];
                    int i6 = i5;
                    if ((((~j4) << c3) & j4 & j3) != j3) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j4 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                Object obj = objArr2[i9];
                                float f3 = fArr3[i9];
                                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                                int i10 = iHashCode ^ (iHashCode << 16);
                                int i11 = i10 >>> 7;
                                int i12 = i10 & 127;
                                int i13 = uVar.f۸۶۳۱d;
                                int i14 = i11 & i13;
                                int i15 = 0;
                                while (true) {
                                    long[] jArr4 = uVar.f۸۶۲۸a;
                                    int i16 = i14 >> 3;
                                    fArr2 = fArr3;
                                    int i17 = (i14 & 7) << 3;
                                    long j5 = (jArr4[i16] >>> i17) | ((jArr4[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                    long j6 = i12;
                                    jArr2 = jArr3;
                                    i3 = length;
                                    long j7 = j5 ^ (j6 * 72340172838076673L);
                                    long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
                                    while (j8 != 0) {
                                        int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j8) >> 3)) & i13;
                                        int i18 = i12;
                                        if (j.a(uVar.f۸۶۲۹b[iNumberOfTrailingZeros], obj)) {
                                            i4 = iNumberOfTrailingZeros;
                                            break;
                                        } else {
                                            j8 &= j8 - 1;
                                            i12 = i18;
                                        }
                                    }
                                    int i19 = i12;
                                    if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                                        int iB = uVar.b(i11);
                                        if (uVar.f۸۶۳۳f == 0 && ((uVar.f۸۶۲۸a[iB >> 3] >> ((iB & 7) << 3)) & 255) != 254) {
                                            int i20 = uVar.f۸۶۳۱d;
                                            if (i20 > 8) {
                                                Long.compare((((long) uVar.f۸۶۳۲e) * 32) ^ Long.MIN_VALUE, (((long) i20) * 25) ^ Long.MIN_VALUE);
                                            }
                                            uVar.e(p۰۳۱j.E.b(uVar.f۸۶۳۱d));
                                            iB = uVar.b(i11);
                                        }
                                        uVar.f۸۶۳۲e++;
                                        int i21 = uVar.f۸۶۳۳f;
                                        long[] jArr5 = uVar.f۸۶۲۸a;
                                        int i22 = iB >> 3;
                                        long j9 = jArr5[i22];
                                        int i23 = (iB & 7) << 3;
                                        uVar.f۸۶۳۳f = i21 - (((j9 >> i23) & 255) != 128 ? 0 : 1);
                                        jArr5[i22] = ((~(255 << i23)) & j9) | (j6 << i23);
                                        int i24 = uVar.f۸۶۳۱d;
                                        int i25 = ((iB - 7) & i24) + (i24 & 7);
                                        int i26 = i25 >> 3;
                                        int i27 = (i25 & 7) << 3;
                                        jArr5[i26] = (j6 << i27) | ((~(255 << i27)) & jArr5[i26]);
                                        i4 = ~iB;
                                        break;
                                    }
                                    i15 += 8;
                                    i14 = (i14 + i15) & i13;
                                    jArr3 = jArr2;
                                    fArr3 = fArr2;
                                    i12 = i19;
                                    length = i3;
                                }
                                if (i4 < 0) {
                                    i4 = ~i4;
                                }
                                uVar.f۸۶۲۹b[i4] = obj;
                                uVar.f۸۶۳۰c[i4] = f3;
                            } else {
                                fArr2 = fArr3;
                                jArr2 = jArr3;
                                i3 = length;
                                i7 = i7;
                            }
                            j4 >>= 8;
                            i8++;
                            i7 = i7;
                            objArr2 = objArr2;
                            jArr3 = jArr2;
                            fArr3 = fArr2;
                            length = i3;
                        }
                        objArr = objArr2;
                        fArr = fArr3;
                        jArr = jArr3;
                        int i28 = length;
                        if (i7 != 8) {
                            break;
                        } else {
                            length = i28;
                        }
                    } else {
                        objArr = objArr2;
                        fArr = fArr3;
                        jArr = jArr3;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i5 = i6 + 1;
                    objArr2 = objArr;
                    jArr3 = jArr;
                    fArr3 = fArr;
                    c3 = 7;
                    j3 = -9187201950435737472L;
                }
            }
            uVar2.a();
            h0 h0Var = y0().f۱۰۴۸۸p;
            if (h0Var != null && (snapshotObserver = ((C۰۸۴۵t) h0Var).getSnapshotObserver()) != null) {
                snapshotObserver.a(l0Var, C۰۷۷۱f.f۱۰۶۷۱k, new e0(l0Var, 11, this));
            }
            Object[] objArr3 = uVar2.f۸۶۲۹b;
            long[] jArr6 = uVar2.f۸۶۲۸a;
            int length2 = jArr6.length - 2;
            if (length2 >= 0) {
                int i29 = 0;
                while (true) {
                    long j10 = jArr6[i29];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i30 = 8 - ((~(i29 - length2)) >>> 31);
                        for (int i31 = 0; i31 < i30; i31++) {
                            if ((j10 & 255) < 128) {
                                H.h(objArr3[(i29 << 3) + i31]);
                                if (uVar.c(null) < 0 && (pA0 = A0()) != null) {
                                    P pA1 = pA0;
                                    do {
                                        u uVar3 = pA1.f۱۰۵۹۲q;
                                        if (uVar3 != null && uVar3.c(null) >= 0) {
                                            break;
                                        } else {
                                            pA1 = pA1.A0();
                                        }
                                    } while (pA1 != null);
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i30 != 8) {
                            break;
                        }
                    }
                    if (i29 == length2) {
                        break;
                    } else {
                        i29++;
                    }
                }
            }
            uVar.a();
        }
    }

    public abstract P q0();

    @Override // p۰۵۶q0.J
    public final I s(int i3, int i4, Map map, c cVar) {
        if ((i3 & (-16777216)) == 0 && ((-16777216) & i4) == 0) {
            return new C۰۷۱۹d(i3, i4, map, cVar, this, 1);
        }
        d.R("Size(" + i3 + " x " + i4 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // p۰۶۲s0.V
    public final void w(boolean z3) {
        this.f۱۰۵۸۸m = z3;
    }

    public abstract r w0();

    public abstract boolean x0();

    public abstract E y0();

    public abstract I z0();
}
