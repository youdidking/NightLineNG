package R;

import B.X;
import H.C۰۱۸۱d;
import H.C۰۲۰۵p;
import H.F;
import H.H;
import java.util.HashMap;
import p۰۶۲s0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۴۱l2.c f۶۳۳۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f۶۳۳۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p۰۳۱j.v f۶۳۴۰c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۳۴۷j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۶۳۴۱d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X f۶۳۴۲e = new X(11);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p۰۳۱j.y f۶۳۴۳f = new p۰۳۱j.y();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p۰۳۱j.B f۶۳۴۴g = new p۰۳۱j.B();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J.d f۶۳۴۵h = new J.d(new H[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۲۰۵p f۶۳۴۶i = new C۰۲۰۵p(1, this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final X f۶۳۴۸k = new X(11);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f۶۳۴۹l = new HashMap();

    public t(p۰۴۱l2.c cVar) {
        this.f۶۳۳۸a = cVar;
    }

    public final void a(Object obj, p۰۴۱l2.c cVar, p۰۴۱l2.a aVar) {
        long[] jArr;
        int i3;
        Object obj2 = this.f۶۳۳۹b;
        p۰۳۱j.v vVar = this.f۶۳۴۰c;
        int i4 = this.f۶۳۴۱d;
        this.f۶۳۳۹b = obj;
        this.f۶۳۴۰c = (p۰۳۱j.v) this.f۶۳۴۳f.e(obj);
        if (this.f۶۳۴۱d == -1) {
            this.f۶۳۴۱d = n.k().d();
        }
        C۰۲۰۵p r3 = this.f۶۳۴۶i;
        J.d dVarE = C۰۱۸۱d.E();
        try {
            dVarE.b(r3);
            s.e(aVar, cVar);
            dVarE.o(dVarE.f۴۰۱۵j - 1);
            Object obj3 = this.f۶۳۳۹b;
            p۰۴۵m2.j.c(obj3);
            int i5 = this.f۶۳۴۱d;
            p۰۳۱j.v vVar2 = this.f۶۳۴۰c;
            if (vVar2 != null) {
                long[] jArr2 = vVar2.f۸۶۳۴a;
                int length = jArr2.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j3 = jArr2[i6];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8;
                            int i8 = 8 - ((~(i6 - length)) >>> 31);
                            int i9 = 0;
                            while (i9 < i8) {
                                if ((j3 & 255) < 128) {
                                    int i10 = (i6 << 3) + i9;
                                    Object obj4 = vVar2.f۸۶۳۵b[i10];
                                    boolean z3 = vVar2.f۸۶۳۶c[i10] != i5;
                                    if (z3) {
                                        d(obj3, obj4);
                                    }
                                    if (z3) {
                                        vVar2.e(i10);
                                    }
                                    i3 = 8;
                                } else {
                                    i3 = i7;
                                }
                                j3 >>= i3;
                                i9++;
                                i7 = i3;
                                jArr2 = jArr2;
                            }
                            jArr = jArr2;
                            if (i8 != i7) {
                                break;
                            }
                        } else {
                            jArr = jArr2;
                        }
                        if (i6 == length) {
                            break;
                        }
                        i6++;
                        jArr2 = jArr;
                    }
                }
            }
            this.f۶۳۳۹b = obj2;
            this.f۶۳۴۰c = vVar;
            this.f۶۳۴۱d = i4;
        } catch (Throwable th) {
            dVarE.o(dVarE.f۴۰۱۵j - 1);
            throw th;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18541. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final boolean b(java.util.Set r46) {
        /*
            Method dump skipped, instruction units count: 1854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: R.t.b(java.util.Set):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008c A[LOOP:0: B:15:0x0047->B:28:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x008f A[EDGE_INSN: B:37:0x008f->B:29:0x008f BREAK  A[LOOP:0: B:15:0x0047->B:28:0x008c], SYNTHETIC] */
    public final void c(Object obj, int i3, Object obj2, p۰۳۱j.v vVar) {
        int i4;
        if (this.f۶۳۴۷j > 0) {
            return;
        }
        int iB = vVar.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i4 = -1;
        } else {
            i4 = vVar.f۸۶۳۶c[iB];
        }
        vVar.f۸۶۳۵b[iB] = obj;
        vVar.f۸۶۳۶c[iB] = i3;
        if ((obj instanceof H) && i4 != i3) {
            F fI = ((H) obj).i();
            this.f۶۳۴۹l.put(obj, fI.f۲۵۹۶f);
            p۰۳۱j.v vVar2 = fI.f۲۵۹۵e;
            X x3 = this.f۶۳۴۸k;
            x3.p(obj);
            Object[] objArr = vVar2.f۸۶۳۵b;
            long[] jArr = vVar2.f۸۶۳۴a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j3 = jArr[i5];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i5 != length) {
                            break;
                            break;
                        }
                        i5++;
                    } else {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        for (int i7 = 0; i7 < i6; i7++) {
                            if ((j3 & 255) < 128) {
                                w wVar = (w) objArr[(i5 << 3) + i7];
                                if (wVar instanceof x) {
                                    ((x) wVar).f(2);
                                }
                                x3.d(wVar, obj);
                            }
                            j3 >>= 8;
                        }
                        if (i6 != 8) {
                            break;
                        } else if (i5 != length) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
        }
        if (i4 == -1) {
            if (obj instanceof x) {
                ((x) obj).f(2);
            }
            this.f۶۳۴۲e.d(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        X x3 = this.f۶۳۴۲e;
        x3.o(obj2, obj);
        if (!(obj2 instanceof H) || ((p۰۳۱j.y) x3.f۲۳۱h).b(obj2)) {
            return;
        }
        this.f۶۳۴۸k.p(obj2);
        this.f۶۳۴۹l.remove(obj2);
    }

    public final void e() {
        long[] jArr;
        int i3;
        long[] jArr2;
        int i4;
        long j3;
        int i5;
        char c3;
        long j4;
        int i6;
        long[] jArr3;
        p۰۳۱j.y yVar = this.f۶۳۴۳f;
        long[] jArr4 = yVar.f۸۶۴۸a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j5 = jArr4[i7];
            char c4 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8;
                int i9 = 8 - ((~(i7 - length)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((j5 & 255) < 128) {
                        int i11 = (i7 << 3) + i10;
                        Object obj = yVar.f۸۶۴۹b[i11];
                        p۰۳۱j.v vVar = (p۰۳۱j.v) yVar.f۸۶۵۰c[i11];
                        p۰۴۵m2.j.d(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
                        Boolean boolValueOf = Boolean.valueOf(!((i0) obj).R());
                        if (boolValueOf.booleanValue()) {
                            Object[] objArr = vVar.f۸۶۳۵b;
                            int[] iArr = vVar.f۸۶۳۶c;
                            long[] jArr5 = vVar.f۸۶۳۴a;
                            int length2 = jArr5.length - 2;
                            jArr2 = jArr4;
                            i4 = i7;
                            j3 = j5;
                            if (length2 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j7 = jArr5[i12];
                                    i5 = i9;
                                    c3 = 7;
                                    j4 = -9187201950435737472L;
                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            if ((j7 & 255) < 128) {
                                                int i15 = (i12 << 3) + i14;
                                                Object obj2 = objArr[i15];
                                                int i16 = iArr[i15];
                                                d(obj, obj2);
                                            }
                                            j7 >>= 8;
                                            i14++;
                                            jArr5 = jArr5;
                                        }
                                        jArr3 = jArr5;
                                        if (i13 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr5;
                                    }
                                    if (i12 == length2) {
                                        break;
                                    }
                                    i12++;
                                    i9 = i5;
                                    jArr5 = jArr3;
                                }
                            } else {
                                i5 = i9;
                                j4 = -9187201950435737472L;
                                c3 = 7;
                            }
                        } else {
                            jArr2 = jArr4;
                            i4 = i7;
                            j3 = j5;
                            i5 = i9;
                            c3 = c4;
                            j4 = j6;
                        }
                        if (boolValueOf.booleanValue()) {
                            yVar.h(i11);
                        }
                        i6 = 8;
                    } else {
                        jArr2 = jArr4;
                        i4 = i7;
                        j3 = j5;
                        i5 = i9;
                        c3 = c4;
                        j4 = j6;
                        i6 = i8;
                    }
                    j5 = j3 >> i6;
                    i10++;
                    i8 = i6;
                    j6 = j4;
                    c4 = c3;
                    jArr4 = jArr2;
                    i7 = i4;
                    i9 = i5;
                }
                jArr = jArr4;
                int i17 = i7;
                if (i9 != i8) {
                    return;
                } else {
                    i3 = i17;
                }
            } else {
                jArr = jArr4;
                i3 = i7;
            }
            if (i3 == length) {
                return;
            }
            i7 = i3 + 1;
            jArr4 = jArr;
        }
    }
}
