package B;

import B0.C۰۰۳۴f;
import I1.C۰۲۹۱n;
import android.net.Uri;
import com.youdidking.nightlineng.MainActivity;
import java.util.Set;
import p۰۴۲m.InterfaceC۰۶۳۴x;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p۰۱۲e.b, H0.J, p۰۰۴b0.i, InterfaceC۰۶۳۴x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f۳۳۷b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۳۳۸a;

    public /* synthetic */ r(int i3) {
        this.f۳۳۸a = i3;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۳۴x
    public float a(float f3) {
        return f3;
    }

    @Override // H0.J
    public H0.H b(C۰۰۳۴f r3) {
        return new H0.H(r3, H0.s.f۲۹۹۹a);
    }

    @Override // p۰۱۲e.b
    public void c(Object obj) {
        Uri uri = (Uri) obj;
        Set set = MainActivity.f۷۹۲۱H;
        p۰۴۱l2.c cVar = C۰۲۹۱n.f۳۸۴۲e;
        C۰۲۹۱n.f۳۸۴۲e = null;
        if (cVar != null) {
            cVar.i(uri);
        }
    }

    @Override // p۰۰۴b0.i
    public double d(double d3) {
        double d4;
        switch (this.f۳۳۸a) {
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                double dPow = d3 < 0.0d ? -d3 : d3;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d4 = 0.9478672985781991d;
                } else {
                    d4 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d4, d3);
            case 9:
                double d5 = d3 < 0.0d ? -d3 : d3;
                return Math.copySign(d5 >= 0.04045d ? Math.pow((0.9478672985781991d * d5) + 0.05213270142180095d, 2.4d) : d5 * 0.07739938080495357d, d3);
            default:
                return d3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb A[PHI: r2 r6
  0x00cb: PHI (r2v25 int) = (r2v21 int), (r2v26 int) binds: [B:62:0x0106, B:47:0x00be] A[DONT_GENERATE, DONT_INLINE]
  0x00cb: PHI (r6v5 boolean) = (r6v2 boolean), (r6v1 boolean) binds: [B:62:0x0106, B:47:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    public C۰۰۲۰q e(T t3) {
        C۰۰۱۹p r3;
        C۰۰۱۹p r4;
        C۰۰۲۰q r5;
        String str;
        int length;
        boolean z3;
        boolean z4;
        int i3;
        int iL;
        C۰۰۲۰q r11;
        switch (this.f۳۳۸a) {
            case 0:
                C۰۰۱۸o r6 = (C۰۰۱۸o) t3.f۲۱۷d;
                return new C۰۰۲۰q(r6.a(r6.f۳۲۷b), r6.a(r6.f۳۲۸c), t3.e() == 1);
            case 1:
                return p۰۳۶k0.c.y(t3, C۰۰۲۱s.f۳۴۰c);
            case 2:
                return p۰۳۶k0.c.y(t3, C۰۰۲۱s.f۳۳۹b);
            default:
                C۰۰۲۰q r7 = (C۰۰۲۰q) t3.f۲۱۶c;
                if (r7 == null) {
                    return p۰۳۶k0.c.y(t3, C۰۰۲۱s.f۳۴۰c);
                }
                C۰۰۱۸o r8 = (C۰۰۱۸o) t3.f۲۱۷d;
                boolean z5 = t3.f۲۱۵b;
                C۰۰۱۹p r9 = r7.f۳۳۵b;
                C۰۰۱۹p r10 = r7.f۳۳۴a;
                if (z5) {
                    r3 = p۰۳۶k0.c.E(t3, r8, r10);
                    r4 = r9;
                    r9 = r10;
                    r10 = r3;
                } else {
                    r3 = p۰۳۶k0.c.E(t3, r8, r9);
                    r4 = r3;
                }
                if (!p۰۴۵m2.j.a(r3, r9)) {
                    boolean z6 = true;
                    if (t3.e() != 1 && (t3.e() != 3 || r10.f۳۳۲b <= r4.f۳۳۲b)) {
                        z6 = false;
                    }
                    r7 = new C۰۰۲۰q(r10, r4, z6);
                    C۰۰۱۸o r12 = (C۰۰۱۸o) t3.f۲۱۷d;
                    C۰۰۱۹p r13 = r7.f۳۳۴a;
                    long j3 = r13.f۳۳۳c;
                    C۰۰۱۹p r14 = r7.f۳۳۵b;
                    if (j3 != r14.f۳۳۳c) {
                        boolean z7 = r7.f۳۳۶c;
                        if ((z7 ? r13 : r14).f۳۳۲b == 0) {
                            if (z7) {
                                r13 = r14;
                            }
                            if (((B0.G) r12.f۳۳۰e).f۴۲۶a.f۴۱۶a.f۴۶۳a.length() == r13.f۳۳۲b) {
                                String str2 = ((B0.G) r12.f۳۳۰e).f۴۲۶a.f۴۱۶a.f۴۶۳a;
                                r5 = (C۰۰۲۰q) t3.f۲۱۶c;
                                if (r5 != null) {
                                    str = ((B0.G) r12.f۳۳۰e).f۴۲۶a.f۴۱۶a.f۴۶۳a;
                                    length = str.length();
                                    z3 = false;
                                    z4 = t3.f۲۱۵b;
                                    i3 = r12.f۳۲۷b;
                                    if (i3 == 0) {
                                        iL = p۰۷۹x.L.l(0, str);
                                        if (z4) {
                                            r11 = C۰۰۲۰q.a(r7, p۰۳۶k0.c.I(r7.f۳۳۴a, r12, iL), null, true, 2);
                                        } else {
                                            r11 = C۰۰۲۰q.a(r7, null, p۰۳۶k0.c.I(r7.f۳۳۵b, r12, iL), z3, 1);
                                        }
                                    } else {
                                        if (i3 == length) {
                                            iL = p۰۷۹x.L.o(length, str);
                                            if (z4) {
                                                r11 = C۰۰۲۰q.a(r7, null, p۰۳۶k0.c.I(r7.f۳۳۵b, r12, iL), true, 1);
                                            }
                                        } else {
                                            if (r5.f۳۳۶c) {
                                            }
                                            if (z4 ^ z3) {
                                                iL = p۰۷۹x.L.o(i3, str);
                                            } else {
                                                iL = p۰۷۹x.L.l(i3, str);
                                            }
                                            if (z4) {
                                                r11 = C۰۰۲۰q.a(r7, null, p۰۳۶k0.c.I(r7.f۳۳۵b, r12, iL), z3, 1);
                                            }
                                        }
                                        r11 = C۰۰۲۰q.a(r7, p۰۳۶k0.c.I(r7.f۳۳۴a, r12, iL), null, z3, 2);
                                    }
                                    r7 = r11;
                                }
                            }
                        }
                    } else if (r13.f۳۳۲b == r14.f۳۳۲b) {
                        String str3 = ((B0.G) r12.f۳۳۰e).f۴۲۶a.f۴۱۶a.f۴۶۳a;
                        r5 = (C۰۰۲۰q) t3.f۲۱۶c;
                        if (r5 != null && str3.length() != 0) {
                            str = ((B0.G) r12.f۳۳۰e).f۴۲۶a.f۴۱۶a.f۴۶۳a;
                            length = str.length();
                            z3 = false;
                            z4 = t3.f۲۱۵b;
                            i3 = r12.f۳۲۷b;
                            if (i3 == 0) {
                                iL = p۰۷۹x.L.l(0, str);
                                if (z4) {
                                    r11 = C۰۰۲۰q.a(r7, p۰۳۶k0.c.I(r7.f۳۳۴a, r12, iL), null, true, 2);
                                } else {
                                    r11 = C۰۰۲۰q.a(r7, null, p۰۳۶k0.c.I(r7.f۳۳۵b, r12, iL), z3, 1);
                                }
                            } else {
                                if (i3 == length) {
                                    iL = p۰۷۹x.L.o(length, str);
                                    if (z4) {
                                        r11 = C۰۰۲۰q.a(r7, null, p۰۳۶k0.c.I(r7.f۳۳۵b, r12, iL), true, 1);
                                    }
                                } else {
                                    z3 = r5.f۳۳۶c;
                                    if (z4 ^ z3) {
                                        iL = p۰۷۹x.L.o(i3, str);
                                    } else {
                                        iL = p۰۷۹x.L.l(i3, str);
                                    }
                                    if (z4) {
                                        r11 = C۰۰۲۰q.a(r7, null, p۰۳۶k0.c.I(r7.f۳۳۵b, r12, iL), z3, 1);
                                    }
                                }
                                r11 = C۰۰۲۰q.a(r7, p۰۳۶k0.c.I(r7.f۳۳۴a, r12, iL), null, z3, 2);
                            }
                            r7 = r11;
                        }
                    }
                }
                return r7;
        }
    }

    public boolean f(Z.d dVar, Z.d dVar2) {
        switch (this.f۳۳۸a) {
            case 4:
                return dVar.g(dVar2);
            default:
                return dVar2.a(dVar.b());
        }
    }
}
