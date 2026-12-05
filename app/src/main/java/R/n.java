package R;

import B.C۰۰۱۵l;
import G0.C۰۱۷۲l;
import H.C۰۱۸۵f;
import H.c1;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۱۷۲l f۶۳۱۹a = new C۰۱۷۲l(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f۶۳۲۰b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static l f۶۳۲۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f۶۳۲۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f۶۳۲۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C۰۰۱۵l f۶۳۲۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static List f۶۳۲۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static List f۶۳۲۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReference f۶۳۲۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f۶۳۲۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۱۸۵f f۶۳۲۹k;

    static {
        l lVar = l.f۶۳۱۱l;
        f۶۳۲۱c = lVar;
        f۶۳۲۲d = 2;
        j jVar = new j();
        jVar.f۶۳۰۲c = new int[16];
        jVar.f۶۳۰۳d = new int[16];
        int[] iArr = new int[16];
        int i3 = 0;
        while (i3 < 16) {
            int i4 = i3 + 1;
            iArr[i3] = i4;
            i3 = i4;
        }
        jVar.f۶۳۰۴e = iArr;
        f۶۳۲۳e = jVar;
        C۰۰۱۵l r3 = new C۰۰۱۵l();
        r3.f۳۲۱b = new int[16];
        r3.f۳۲۲c = new c1[16];
        f۶۳۲۴f = r3;
        Z1.w wVar = Z1.w.f۶۸۷۷h;
        f۶۳۲۵g = wVar;
        f۶۳۲۶h = wVar;
        int i5 = f۶۳۲۲d;
        f۶۳۲۲d = i5 + 1;
        C۰۴۳۳b r4 = new C۰۴۳۳b(i5, lVar);
        f۶۳۲۱c = f۶۳۲۱c.j(r4.f۶۲۹۶b);
        AtomicReference atomicReference = new AtomicReference(r4);
        f۶۳۲۷i = atomicReference;
        f۶۳۲۸j = (g) atomicReference.get();
        f۶۳۲۹k = new C۰۱۸۵f(0);
    }

    public static final void a() {
        f(m.f۶۳۱۶j);
    }

    public static final p۰۴۱l2.c b(p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2) {
        if (cVar == null || cVar2 == null || cVar == cVar2) {
            return cVar == null ? cVar2 : cVar;
        }
        return new C۰۴۳۲a(cVar, cVar2, 2);
    }

    public static final HashMap c(C۰۴۳۴c r21, C۰۴۳۴c r22, l lVar) {
        long[] jArr;
        int i3;
        l lVar2;
        long[] jArr2;
        y yVarS;
        p۰۳۱j.B bW = r22.w();
        int iD = r21.d();
        if (bW != null) {
            l lVarI = r22.e().j(r22.d()).i(r22.f۶۲۸۵j);
            Object[] objArr = bW.f۸۵۴۶b;
            long[] jArr3 = bW.f۸۵۴۵a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i4 = 0;
            HashMap map = null;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8;
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((255 & j3) < 128) {
                            w wVar = (w) objArr[(i4 << 3) + i7];
                            y yVarB = wVar.b();
                            y yVarS2 = s(yVarB, iD, lVar);
                            jArr2 = jArr3;
                            if (yVarS2 != null && (yVarS = s(yVarB, iD, lVarI)) != null && !yVarS2.equals(yVarS)) {
                                y yVarS3 = s(yVarB, r22.d(), r22.e());
                                if (yVarS3 == null) {
                                    r();
                                    throw null;
                                }
                                y yVarC = wVar.c(yVarS, yVarS2, yVarS3);
                                if (yVarC != null) {
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(yVarS2, yVarC);
                                    map = map;
                                }
                            }
                        } else {
                            jArr2 = jArr3;
                        }
                        j3 >>= 8;
                        i7++;
                        i5 = 8;
                        jArr3 = jArr2;
                        iD = iD;
                        lVarI = lVarI;
                    }
                    jArr = jArr3;
                    i3 = iD;
                    lVar2 = lVarI;
                    if (i6 == i5) {
                    }
                    return map;
                }
                jArr = jArr3;
                i3 = iD;
                lVar2 = lVarI;
                if (i4 == length) {
                    return map;
                }
                i4++;
                jArr3 = jArr;
                iD = i3;
                lVarI = lVar2;
            }
        }
        return null;
    }

    public static final void d(g gVar) {
        int i3;
        if (f۶۳۲۱c.g(gVar.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(gVar.d());
        sb.append(", disposed=");
        sb.append(gVar.f۶۲۹۷c);
        sb.append(", applied=");
        C۰۴۳۴c r3 = gVar instanceof C۰۴۳۴c ? (C۰۴۳۴c) gVar : null;
        sb.append(r3 != null ? Boolean.valueOf(r3.f۶۲۸۸m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f۶۳۲۰b) {
            j jVar = f۶۳۲۳e;
            i3 = jVar.f۶۳۰۰a > 0 ? ((int[]) jVar.f۶۳۰۲c)[0] : -1;
        }
        sb.append(i3);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final l e(l lVar, int i3, int i4) {
        while (i3 < i4) {
            lVar = lVar.j(i3);
            i3++;
        }
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[LOOP:1: B:30:0x0069->B:43:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[EDGE_INSN: B:58:0x00a6->B:44:0x00a6 BREAK  A[LOOP:1: B:30:0x0069->B:43:0x00a3], SYNTHETIC] */
    public static final Object f(p۰۴۱l2.c cVar) {
        Object obj;
        p۰۳۱j.B b3;
        Object objV;
        g gVar = f۶۳۲۸j;
        p۰۴۵m2.j.d(gVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (f۶۳۲۰b) {
            try {
                obj = f۶۳۲۷i.get();
                b3 = ((C۰۴۳۳b) obj).f۶۲۸۳h;
                if (b3 != null) {
                    f۶۳۲۹k.addAndGet(1);
                }
                objV = v((g) obj, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (b3 != null) {
            try {
                List list = f۶۳۲۵g;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((p۰۴۱l2.e) list.get(i3)).invoke(new J.f(b3), obj);
                }
                f۶۳۲۹k.addAndGet(-1);
            } catch (Throwable th2) {
                f۶۳۲۹k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (f۶۳۲۰b) {
            g();
            if (b3 != null) {
                Object[] objArr = b3.f۸۵۴۶b;
                long[] jArr = b3.f۸۵۴۵a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j3 = jArr[i4];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((255 & j3) < 128) {
                                    q((w) objArr[(i4 << 3) + i6]);
                                }
                                j3 >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            }
                            if (i4 != length) {
                                break;
                            }
                            i4++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void g() {
        C۰۰۱۵l r3 = f۶۳۲۴f;
        int i3 = r3.f۳۲۰a;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            c1 c1Var = ((c1[]) r3.f۳۲۲c)[i4];
            Object obj = c1Var != null ? c1Var.get() : null;
            if (obj != null && !(!p((w) obj))) {
                if (i5 != i4) {
                    ((c1[]) r3.f۳۲۲c)[i5] = c1Var;
                    int[] iArr = (int[]) r3.f۳۲۱b;
                    iArr[i5] = iArr[i4];
                }
                i5++;
            }
            i4++;
        }
        for (int i6 = i5; i6 < i3; i6++) {
            ((c1[]) r3.f۳۲۲c)[i6] = null;
            ((int[]) r3.f۳۲۱b)[i6] = 0;
        }
        if (i5 != i3) {
            r3.f۳۲۰a = i5;
        }
    }

    public static final g h(g gVar, p۰۴۱l2.c cVar, boolean z3) {
        boolean z4 = gVar instanceof C۰۴۳۴c;
        if (z4 || gVar == null) {
            return new B(z4 ? (C۰۴۳۴c) gVar : null, cVar, null, false, z3);
        }
        return new C(gVar, cVar, z3);
    }

    public static final y i(y yVar) {
        y yVarS;
        g gVarK = k();
        y yVarS2 = s(yVar, gVarK.d(), gVarK.e());
        if (yVarS2 != null) {
            return yVarS2;
        }
        synchronized (f۶۳۲۰b) {
            g gVarK2 = k();
            yVarS = s(yVar, gVarK2.d(), gVarK2.e());
        }
        if (yVarS != null) {
            return yVarS;
        }
        r();
        throw null;
    }

    public static final y j(y yVar, g gVar) {
        y yVarS = s(yVar, gVar.d(), gVar.e());
        if (yVarS != null) {
            return yVarS;
        }
        r();
        throw null;
    }

    public static final g k() {
        g gVar = (g) f۶۳۱۹a.g();
        return gVar == null ? (g) f۶۳۲۷i.get() : gVar;
    }

    public static final p۰۴۱l2.c l(p۰۴۱l2.c cVar, p۰۴۱l2.c cVar2, boolean z3) {
        if (!z3) {
            cVar2 = null;
        }
        if (cVar == null || cVar2 == null || cVar == cVar2) {
            return cVar == null ? cVar2 : cVar;
        }
        return new C۰۴۳۲a(cVar, cVar2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054 A[EDGE_INSN: B:31:0x0054->B:33:0x0059 BREAK  A[LOOP:0: B:6:0x0017->B:32:0x0056]] */
    /* JADX WARN: Code duplicated, block: B:40:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final R.y m(R.y r12, R.w r13) {
        /*
            R.y r0 = r13.b()
            int r1 = R.n.f۶۳۲۲d
            R.j r2 = R.n.f۶۳۲۳e
            int r3 = r2.f۶۳۰۰a
            r4 = 0
            if (r3 <= 0) goto L13
            java.lang.Object r1 = r2.f۶۳۰۲c
            int[] r1 = (int[]) r1
            r1 = r1[r4]
        L13:
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            r5 = r3
        L17:
            if (r0 == 0) goto L59
            int r6 = r0.f۶۳۶۶a
            if (r6 != 0) goto L1f
        L1d:
            r3 = r0
            goto L59
        L1f:
            if (r6 == 0) goto L56
            if (r6 > r1) goto L56
            int r6 = r6 + 0
            r7 = 0
            r9 = 1
            r11 = 64
            if (r6 < 0) goto L37
            if (r6 >= r11) goto L37
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L46
        L35:
            r6 = r2
            goto L47
        L37:
            if (r6 < r11) goto L46
            r11 = 128(0x80, float:1.8E-43)
            if (r6 >= r11) goto L46
            int r6 = r6 + (-64)
            long r9 = r9 << r6
            long r9 = r9 & r7
            int r6 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r6 == 0) goto L46
            goto L35
        L46:
            r6 = r4
        L47:
            if (r6 != 0) goto L56
            if (r5 != 0) goto L4d
            r5 = r0
            goto L56
        L4d:
            int r1 = r0.f۶۳۶۶a
            int r2 = r5.f۶۳۶۶a
            if (r1 >= r2) goto L54
            goto L1d
        L54:
            r3 = r5
            goto L59
        L56:
            R.y r0 = r0.f۶۳۶۷b
            goto L17
        L59:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto L61
            r3.f۶۳۶۶a = r0
            goto L70
        L61:
            R.y r3 = r12.b()
            r3.f۶۳۶۶a = r0
            R.y r12 = r13.b()
            r3.f۶۳۶۷b = r12
            r13.g(r3)
        L70:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: R.n.m(R.y, R.w):R.y");
    }

    public static final void n(g gVar, w wVar) {
        gVar.s(gVar.h() + 1);
        p۰۴۱l2.c cVarI = gVar.i();
        if (cVarI != null) {
            cVarI.i(wVar);
        }
    }

    public static final y o(y yVar, w wVar, g gVar, y yVar2) {
        y yVarM;
        if (gVar.g()) {
            gVar.n(wVar);
        }
        int iD = gVar.d();
        if (yVar2.f۶۳۶۶a == iD) {
            return yVar2;
        }
        synchronized (f۶۳۲۰b) {
            yVarM = m(yVar, wVar);
        }
        yVarM.f۶۳۶۶a = iD;
        if (yVar2.f۶۳۶۶a != 1) {
            gVar.n(wVar);
        }
        return yVarM;
    }

    public static final boolean p(w wVar) {
        y yVar;
        int i3 = f۶۳۲۲d;
        j jVar = f۶۳۲۳e;
        if (jVar.f۶۳۰۰a > 0) {
            i3 = ((int[]) jVar.f۶۳۰۲c)[0];
        }
        y yVar2 = null;
        y yVarB = null;
        int i4 = 0;
        for (y yVarB2 = wVar.b(); yVarB2 != null; yVarB2 = yVarB2.f۶۳۶۷b) {
            int i5 = yVarB2.f۶۳۶۶a;
            if (i5 != 0) {
                if (i5 >= i3) {
                    i4++;
                } else if (yVar2 == null) {
                    i4++;
                    yVar2 = yVarB2;
                } else {
                    if (i5 < yVar2.f۶۳۶۶a) {
                        yVar = yVar2;
                        yVar2 = yVarB2;
                    } else {
                        yVar = yVarB2;
                    }
                    if (yVarB == null) {
                        yVarB = wVar.b();
                        y yVar3 = yVarB;
                        while (true) {
                            if (yVarB == null) {
                                yVarB = yVar3;
                                break;
                            }
                            int i6 = yVarB.f۶۳۶۶a;
                            if (i6 >= i3) {
                                break;
                            }
                            if (yVar3.f۶۳۶۶a < i6) {
                                yVar3 = yVarB;
                            }
                            yVarB = yVarB.f۶۳۶۷b;
                        }
                    }
                    yVar2.f۶۳۶۶a = 0;
                    yVar2.a(yVarB);
                    yVar2 = yVar;
                }
            }
        }
        return i4 > 1;
    }

    public static final void q(w wVar) {
        if (p(wVar)) {
            C۰۰۱۵l r3 = f۶۳۲۴f;
            int i3 = r3.f۳۲۰a;
            int iIdentityHashCode = System.identityHashCode(wVar);
            int i4 = -1;
            if (i3 > 0) {
                int i5 = r3.f۳۲۰a - 1;
                int i6 = 0;
                while (true) {
                    if (i6 <= i5) {
                        int i7 = (i6 + i5) >>> 1;
                        int i8 = ((int[]) r3.f۳۲۱b)[i7];
                        if (i8 >= iIdentityHashCode) {
                            if (i8 <= iIdentityHashCode) {
                                c1 c1Var = ((c1[]) r3.f۳۲۲c)[i7];
                                if (wVar != (c1Var != null ? c1Var.get() : null)) {
                                    int i9 = i7 - 1;
                                    while (true) {
                                        if (-1 >= i9 || ((int[]) r3.f۳۲۱b)[i9] != iIdentityHashCode) {
                                            int i10 = r3.f۳۲۰a;
                                            i9 = i7 + 1;
                                            while (true) {
                                                if (i9 >= i10) {
                                                    i9 = -(r3.f۳۲۰a + 1);
                                                    break;
                                                } else {
                                                    if (((int[]) r3.f۳۲۱b)[i9] != iIdentityHashCode) {
                                                        i9 = -(i9 + 1);
                                                        break;
                                                    }
                                                    c1 c1Var2 = ((c1[]) r3.f۳۲۲c)[i9];
                                                    if ((c1Var2 != null ? c1Var2.get() : null) == wVar) {
                                                        break;
                                                    } else {
                                                        i9++;
                                                    }
                                                }
                                            }
                                        } else {
                                            c1 c1Var3 = ((c1[]) r3.f۳۲۲c)[i9];
                                            if ((c1Var3 != null ? c1Var3.get() : null) == wVar) {
                                                break;
                                            } else {
                                                i9--;
                                            }
                                        }
                                    }
                                    i4 = i9;
                                    break;
                                }
                                i4 = i7;
                                break;
                            }
                            i5 = i7 - 1;
                        } else {
                            i6 = i7 + 1;
                        }
                    } else {
                        i4 = -(i6 + 1);
                        break;
                    }
                }
                if (i4 >= 0) {
                    return;
                }
            }
            int i11 = -(i4 + 1);
            c1[] c1VarArr = (c1[]) r3.f۳۲۲c;
            int length = c1VarArr.length;
            if (i3 == length) {
                int i12 = length * 2;
                c1[] c1VarArr2 = new c1[i12];
                int[] iArr = new int[i12];
                int i13 = i11 + 1;
                Z1.m.a0(c1VarArr, c1VarArr2, i13, i11, i3);
                Z1.m.c0((c1[]) r3.f۳۲۲c, c1VarArr2, 0, i11, 6);
                Z1.m.Z((int[]) r3.f۳۲۱b, iArr, i13, i11, i3);
                Z1.m.b0((int[]) r3.f۳۲۱b, iArr, 0, i11, 6);
                r3.f۳۲۲c = c1VarArr2;
                r3.f۳۲۱b = iArr;
            } else {
                int i14 = i11 + 1;
                Z1.m.a0(c1VarArr, c1VarArr, i14, i11, i3);
                int[] iArr2 = (int[]) r3.f۳۲۱b;
                Z1.m.Z(iArr2, iArr2, i14, i11, i3);
            }
            ((c1[]) r3.f۳۲۲c)[i11] = new c1(wVar);
            ((int[]) r3.f۳۲۱b)[i11] = iIdentityHashCode;
            r3.f۳۲۰a++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied".toString());
    }

    public static final y s(y yVar, int i3, l lVar) {
        y yVar2 = null;
        while (yVar != null) {
            int i4 = yVar.f۶۳۶۶a;
            if (i4 != 0 && i4 <= i3 && !lVar.g(i4) && (yVar2 == null || yVar2.f۶۳۶۶a < yVar.f۶۳۶۶a)) {
                yVar2 = yVar;
            }
            yVar = yVar.f۶۳۶۷b;
        }
        if (yVar2 != null) {
            return yVar2;
        }
        return null;
    }

    public static final y t(y yVar, w wVar) {
        y yVarS;
        g gVarK = k();
        p۰۴۱l2.c cVarF = gVarK.f();
        if (cVarF != null) {
            cVarF.i(wVar);
        }
        y yVarS2 = s(yVar, gVarK.d(), gVarK.e());
        if (yVarS2 != null) {
            return yVarS2;
        }
        synchronized (f۶۳۲۰b) {
            g gVarK2 = k();
            y yVarB = wVar.b();
            p۰۴۵m2.j.d(yVarB, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            yVarS = s(yVarB, gVarK2.d(), gVarK2.e());
            if (yVarS == null) {
                r();
                throw null;
            }
        }
        return yVarS;
    }

    public static final void u(int i3) {
        int i4;
        j jVar = f۶۳۲۳e;
        int i5 = ((int[]) jVar.f۶۳۰۴e)[i3];
        jVar.b(i5, jVar.f۶۳۰۰a - 1);
        jVar.f۶۳۰۰a--;
        int[] iArr = (int[]) jVar.f۶۳۰۲c;
        int i6 = iArr[i5];
        int i7 = i5;
        while (i7 > 0) {
            int i8 = ((i7 + 1) >> 1) - 1;
            if (iArr[i8] <= i6) {
                break;
            }
            jVar.b(i8, i7);
            i7 = i8;
        }
        int[] iArr2 = (int[]) jVar.f۶۳۰۲c;
        int i9 = jVar.f۶۳۰۰a >> 1;
        while (i5 < i9) {
            int i10 = (i5 + 1) << 1;
            int i11 = i10 - 1;
            if (i10 < jVar.f۶۳۰۰a && (i4 = iArr2[i10]) < iArr2[i11]) {
                if (i4 >= iArr2[i5]) {
                    break;
                }
                jVar.b(i10, i5);
                i5 = i10;
            } else {
                if (iArr2[i11] >= iArr2[i5]) {
                    break;
                }
                jVar.b(i11, i5);
                i5 = i11;
            }
        }
        ((int[]) jVar.f۶۳۰۴e)[i3] = jVar.f۶۳۰۱b;
        jVar.f۶۳۰۱b = i3;
    }

    public static final Object v(g gVar, p۰۴۱l2.c cVar) {
        Object objI = cVar.i(f۶۳۲۱c.c(gVar.d()));
        synchronized (f۶۳۲۰b) {
            int i3 = f۶۳۲۲d;
            f۶۳۲۲d = i3 + 1;
            l lVarC = f۶۳۲۱c.c(gVar.d());
            f۶۳۲۱c = lVarC;
            f۶۳۲۷i.set(new C۰۴۳۳b(i3, lVarC));
            gVar.c();
            f۶۳۲۱c = f۶۳۲۱c.j(i3);
        }
        return objI;
    }

    public static final y w(y yVar, w wVar, g gVar) {
        y yVarS;
        if (gVar.g()) {
            gVar.n(wVar);
        }
        int iD = gVar.d();
        y yVarS2 = s(yVar, iD, gVar.e());
        if (yVarS2 == null) {
            r();
            throw null;
        }
        if (yVarS2.f۶۳۶۶a == gVar.d()) {
            return yVarS2;
        }
        synchronized (f۶۳۲۰b) {
            yVarS = s(wVar.b(), iD, gVar.e());
            if (yVarS == null) {
                r();
                throw null;
            }
            if (yVarS.f۶۳۶۶a != iD) {
                y yVarM = m(yVarS, wVar);
                yVarM.a(yVarS);
                yVarM.f۶۳۶۶a = gVar.d();
                yVarS = yVarM;
            }
        }
        if (yVarS2.f۶۳۶۶a != 1) {
            gVar.n(wVar);
        }
        return yVarS;
    }
}
