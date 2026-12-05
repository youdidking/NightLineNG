package H;

import G0.C۰۱۷۲l;

/* JADX INFO: loaded from: classes.dex */
public final class H extends R.x implements Y0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p۰۴۱l2.a f۲۶۱۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O0 f۲۶۱۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public F f۲۶۲۰k = new F();

    public H(O0 o3, p۰۴۱l2.a aVar) {
        this.f۲۶۱۸i = aVar;
        this.f۲۶۱۹j = o3;
    }

    @Override // R.w
    public final R.y b() {
        return this.f۲۶۲۰k;
    }

    @Override // R.w
    public final void g(R.y yVar) {
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f۲۶۲۰k = (F) yVar;
    }

    @Override // H.Y0
    public final Object getValue() {
        p۰۴۱l2.c cVarF = R.n.k().f();
        if (cVarF != null) {
            cVarF.i(this);
        }
        R.g gVarK = R.n.k();
        return h((F) R.n.j(this.f۲۶۲۰k, gVarK), gVarK, true, this.f۲۶۱۸i).f۲۵۹۶f;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x00a4 A[EDGE_INSN: B:119:0x00a4->B:34:0x00a4 BREAK  A[LOOP:1: B:18:0x004b->B:33:0x009d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009d A[Catch: all -> 0x003a, LOOP:1: B:18:0x004b->B:33:0x009d, LOOP_END, TryCatch #2 {all -> 0x003a, blocks: (B:10:0x0025, B:12:0x0031, B:15:0x003d, B:18:0x004b, B:20:0x005e, B:22:0x006a, B:24:0x0074, B:26:0x008a, B:29:0x0091, B:33:0x009d, B:34:0x00a4), top: B:113:0x0025 }] */
    public final F h(F f3, R.g gVar, boolean z3, p۰۴۱l2.a aVar) {
        int i3;
        O0 o3;
        int i4;
        F f4 = f3;
        if (!f4.c(this, gVar)) {
            p۰۳۱j.v vVar = new p۰۳۱j.v();
            C۰۱۷۲l r3 = P0.f۲۶۷۵a;
            P.c cVar = (P.c) r3.g();
            if (cVar == null) {
                i3 = 0;
                cVar = new P.c(0);
                r3.v(cVar);
            } else {
                i3 = 0;
            }
            P.c cVar2 = cVar;
            int i5 = cVar2.f۶۱۱۸a;
            J.d dVarE = C۰۱۸۱d.E();
            int i6 = dVarE.f۴۰۱۵j;
            if (i6 > 0) {
                Object[] objArr = dVarE.f۴۰۱۳h;
                int i7 = i3;
                do {
                    ((C۰۲۰۵p) objArr[i7]).b();
                    i7++;
                } while (i7 < i6);
            }
            try {
                cVar2.f۶۱۱۸a = i5 + 1;
                Object objE = R.s.e(aVar, new G(this, cVar2, vVar, i5, 0));
                cVar2.f۶۱۱۸a = i5;
                int i8 = dVarE.f۴۰۱۵j;
                if (i8 > 0) {
                    Object[] objArr2 = dVarE.f۴۰۱۳h;
                    do {
                        ((C۰۲۰۵p) objArr2[i3]).a();
                        i3++;
                    } while (i3 < i8);
                }
                Object obj = R.n.f۶۳۲۰b;
                synchronized (obj) {
                    try {
                        R.g gVarK = R.n.k();
                        Object obj2 = f4.f۲۵۹۶f;
                        if (obj2 == F.f۲۵۹۲h || (o3 = this.f۲۶۱۹j) == null || !o3.a(objE, obj2)) {
                            F f5 = this.f۲۶۲۰k;
                            synchronized (obj) {
                                R.y yVarM = R.n.m(f5, this);
                                yVarM.a(f5);
                                yVarM.f۶۳۶۶a = gVarK.d();
                                f4 = (F) yVarM;
                                f4.f۲۵۹۵e = vVar;
                                f4.f۲۵۹۷g = f4.d(this, gVarK);
                                f4.f۲۵۹۶f = objE;
                            }
                            return f4;
                        }
                        f4.f۲۵۹۵e = vVar;
                        f4.f۲۵۹۷g = f4.d(this, gVarK);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                P.c cVar3 = (P.c) P0.f۲۶۷۵a.g();
                if (cVar3 != null && cVar3.f۶۱۱۸a == 0) {
                    R.n.k().m();
                    synchronized (obj) {
                        R.g gVarK2 = R.n.k();
                        f4.f۲۵۹۳c = gVarK2.d();
                        f4.f۲۵۹۴d = gVarK2.h();
                    }
                }
                return f4;
            } catch (Throwable th2) {
                int i9 = dVarE.f۴۰۱۵j;
                if (i9 > 0) {
                    Object[] objArr3 = dVarE.f۴۰۱۳h;
                    do {
                        ((C۰۲۰۵p) objArr3[i3]).a();
                        i3++;
                    } while (i3 < i9);
                }
                throw th2;
            }
        }
        if (z3) {
            J.d dVarE2 = C۰۱۸۱d.E();
            int i10 = dVarE2.f۴۰۱۵j;
            if (i10 > 0) {
                Object[] objArr4 = dVarE2.f۴۰۱۳h;
                int i11 = 0;
                do {
                    ((C۰۲۰۵p) objArr4[i11]).b();
                    i11++;
                } while (i11 < i10);
            }
            try {
                p۰۳۱j.v vVar2 = f4.f۲۵۹۵e;
                C۰۱۷۲l r4 = P0.f۲۶۷۵a;
                P.c cVar4 = (P.c) r4.g();
                if (cVar4 == null) {
                    cVar4 = new P.c(0);
                    r4.v(cVar4);
                }
                int i12 = cVar4.f۶۱۱۸a;
                Object[] objArr5 = vVar2.f۸۶۳۵b;
                int[] iArr = vVar2.f۸۶۳۶c;
                long[] jArr = vVar2.f۸۶۳۴a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j3 = jArr[i13];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i13 != length) {
                                break;
                                break;
                            }
                            i13++;
                        } else {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            int i16 = 0;
                            while (i16 < i15) {
                                if ((j3 & 255) < 128) {
                                    int i17 = (i13 << 3) + i16;
                                    R.w wVar = (R.w) objArr5[i17];
                                    cVar4.f۶۱۱۸a = i12 + iArr[i17];
                                    p۰۴۱l2.c cVarF = gVar.f();
                                    if (cVarF != null) {
                                        cVarF.i(wVar);
                                    }
                                    i4 = 8;
                                } else {
                                    i4 = i14;
                                }
                                j3 >>= i4;
                                i16++;
                                i14 = i4;
                            }
                            if (i15 != i14) {
                                break;
                            }
                            if (i13 != length) {
                                break;
                            }
                            i13++;
                        }
                    }
                }
                cVar4.f۶۱۱۸a = i12;
                int i18 = dVarE2.f۴۰۱۵j;
                if (i18 > 0) {
                    Object[] objArr6 = dVarE2.f۴۰۱۳h;
                    int i19 = 0;
                    do {
                        ((C۰۲۰۵p) objArr6[i19]).a();
                        i19++;
                    } while (i19 < i18);
                }
            } catch (Throwable th3) {
                int i20 = dVarE2.f۴۰۱۵j;
                if (i20 > 0) {
                    Object[] objArr7 = dVarE2.f۴۰۱۳h;
                    int i21 = 0;
                    do {
                        ((C۰۲۰۵p) objArr7[i21]).a();
                        i21++;
                    } while (i21 < i20);
                }
                throw th3;
            }
        }
        return f4;
    }

    public final F i() {
        R.g gVarK = R.n.k();
        return h((F) R.n.j(this.f۲۶۲۰k, gVarK), gVarK, false, this.f۲۶۱۸i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        F f3 = (F) R.n.i(this.f۲۶۲۰k);
        sb.append(f3.c(this, R.n.k()) ? String.valueOf(f3.f۲۵۹۶f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
