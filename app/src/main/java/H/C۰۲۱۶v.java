package H;

import I.C۰۲۴۴a;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: H.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۱۶v implements r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f۲۸۶۷A;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC۰۲۱۰s f۲۸۶۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC۰۱۸۳e f۲۸۶۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f۲۸۷۰j = new AtomicReference(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f۲۸۷۱k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p۰۳۱j.A f۲۸۷۲l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final H0 f۲۸۷۳m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final B.X f۲۸۷۴n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p۰۳۱j.B f۲۸۷۵o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p۰۳۱j.B f۲۸۷۶p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final B.X f۲۸۷۷q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C۰۲۴۴a f۲۸۷۸r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C۰۲۴۴a f۲۸۷۹s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final B.X f۲۸۸۰t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public B.X f۲۸۸۱u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۲۸۸۲v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C۰۲۱۶v f۲۸۸۳w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f۲۸۸۴x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C۰۲۲۲y f۲۸۸۵y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C۰۲۰۷q f۲۸۸۶z;

    public C۰۲۱۶v(AbstractC۰۲۱۰s r11, p۰۶۲s0.t0 t0Var) {
        this.f۲۸۶۸h = r11;
        this.f۲۸۶۹i = t0Var;
        p۰۳۱j.A a3 = new p۰۳۱j.A(new p۰۳۱j.B());
        this.f۲۸۷۲l = a3;
        H0 h1 = new H0();
        if (r11.c()) {
            h1.f۲۶۳۰q = new p۰۳۱j.q();
        }
        if (r11.e()) {
            h1.c();
        }
        this.f۲۸۷۳m = h1;
        this.f۲۸۷۴n = new B.X(11);
        this.f۲۸۷۵o = new p۰۳۱j.B();
        this.f۲۸۷۶p = new p۰۳۱j.B();
        this.f۲۸۷۷q = new B.X(11);
        C۰۲۴۴a r7 = new C۰۲۴۴a();
        this.f۲۸۷۸r = r7;
        C۰۲۴۴a r8 = new C۰۲۴۴a();
        this.f۲۸۷۹s = r8;
        this.f۲۸۸۰t = new B.X(11);
        this.f۲۸۸۱u = new B.X(11);
        C۰۲۲۲y r3 = new C۰۲۲۲y();
        r3.f۲۹۰۲a = false;
        this.f۲۸۸۵y = r3;
        C۰۲۰۷q r4 = new C۰۲۰۷q(t0Var, r11, h1, a3, r7, r8, this);
        r11.l(r4);
        this.f۲۸۸۶z = r4;
        boolean z3 = r11 instanceof B0;
        int i3 = AbstractC۰۱۹۳j.f۲۷۶۶a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060), top: B:29:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    public final void A(Object obj) {
        synchronized (this.f۲۸۷۱k) {
            try {
                t(obj);
                Object objE = ((p۰۳۱j.y) this.f۲۸۷۷q.f۲۳۱h).e(obj);
                if (objE != null) {
                    if (objE instanceof p۰۳۱j.B) {
                        p۰۳۱j.B b3 = (p۰۳۱j.B) objE;
                        Object[] objArr = b3.f۸۵۴۶b;
                        long[] jArr = b3.f۸۵۴۵a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j3 = jArr[i3];
                                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i3 != length) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                } else {
                                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                                    for (int i5 = 0; i5 < i4; i5++) {
                                        if ((255 & j3) < 128) {
                                            t((H) objArr[(i3 << 3) + i5]);
                                        }
                                        j3 >>= 8;
                                    }
                                    if (i4 != 8) {
                                        break;
                                    } else if (i3 != length) {
                                        break;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    } else {
                        t((H) objE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H.r
    public final void a() {
        synchronized (this.f۲۸۷۱k) {
            try {
                C۰۲۰۷q r3 = this.f۲۸۸۶z;
                if (!(!r3.f۲۷۹۹E)) {
                    C۰۱۸۱d.Y("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                    throw null;
                }
                if (!this.f۲۸۶۷A) {
                    this.f۲۸۶۷A = true;
                    int i3 = AbstractC۰۱۹۳j.f۲۷۶۶a;
                    C۰۲۴۴a r4 = r3.f۲۸۰۵K;
                    if (r4 != null) {
                        g(r4);
                    }
                    boolean z3 = this.f۲۸۷۳m.f۲۶۲۲i > 0;
                    if (z3 || (!this.f۲۸۷۲l.f۸۵۵۳h.g())) {
                        C۰۲۱۴u r5 = new C۰۲۱۴u(this.f۲۸۷۲l);
                        if (z3) {
                            this.f۲۸۶۹i.getClass();
                            J0 j0I = this.f۲۸۷۳m.i();
                            try {
                                C۰۱۸۱d.S(j0I, r5);
                                j0I.e(true);
                                this.f۲۸۶۹i.clear();
                                this.f۲۸۶۹i.e();
                                r5.e();
                            } catch (Throwable th) {
                                j0I.e(false);
                                throw th;
                            }
                        }
                        r5.d();
                    }
                    C۰۲۰۷q r6 = this.f۲۸۸۶z;
                    r6.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        r6.f۲۸۱۲b.o(r6);
                        r6.f۲۷۹۸D.f۲۷۲۸h.clear();
                        r6.f۲۸۲۸r.clear();
                        r6.f۲۸۱۵e.f۳۳۵۴j.D0();
                        r6.f۲۸۳۱u = null;
                        r6.f۲۸۱۱a.clear();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f۲۸۶۸h.p(this);
    }

    public final void b() {
        this.f۲۸۷۰j.set(null);
        this.f۲۸۷۸r.f۳۳۵۴j.D0();
        this.f۲۸۷۹s.f۳۳۵۴j.D0();
        p۰۳۱j.A a3 = this.f۲۸۷۲l;
        if (!a3.f۸۵۵۳h.g()) {
            new ArrayList();
            new ArrayList();
            new ArrayList();
            new ArrayList();
            if (!a3.f۸۵۵۳h.g()) {
                Trace.beginSection("Compose:abandons");
                try {
                    Iterator it = a3.iterator();
                    while (((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).hasNext()) {
                        C0 c3 = (C0) ((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).next();
                        ((N.c) it).remove();
                        c3.d();
                    }
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
        }
    }

    @Override // H.r
    public final void c(p۰۴۱l2.e eVar) {
        l((P.a) eVar);
    }

    public final void d(Object obj, boolean z3) {
        int i3;
        Object objE = ((p۰۳۱j.y) this.f۲۸۷۴n.f۲۳۱h).e(obj);
        if (objE == null) {
            return;
        }
        boolean z4 = objE instanceof p۰۳۱j.B;
        p۰۳۱j.B b3 = this.f۲۸۷۵o;
        p۰۳۱j.B b4 = this.f۲۸۷۶p;
        B.X x3 = this.f۲۸۸۰t;
        if (!z4) {
            C۰۲۱۵u0 r3 = (C۰۲۱۵u0) objE;
            if (x3.o(obj, r3) || r3.c(obj) == 1) {
                return;
            }
            if (r3.f۲۸۶۶g == null || z3) {
                b3.a(r3);
                return;
            } else {
                b4.a(r3);
                return;
            }
        }
        p۰۳۱j.B b5 = (p۰۳۱j.B) objE;
        Object[] objArr = b5.f۸۵۴۶b;
        long[] jArr = b5.f۸۵۴۵a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j3 = jArr[i4];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8;
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                int i7 = 0;
                while (i7 < i6) {
                    if ((j3 & 255) < 128) {
                        C۰۲۱۵u0 r9 = (C۰۲۱۵u0) objArr[(i4 << 3) + i7];
                        if (!x3.o(obj, r9) && r9.c(obj) != 1) {
                            if (r9.f۲۸۶۶g == null || z3) {
                                b3.a(r9);
                            } else {
                                b4.a(r9);
                            }
                        }
                        i3 = 8;
                    } else {
                        i3 = i5;
                    }
                    j3 >>= i3;
                    i7++;
                    i5 = i3;
                }
                if (i6 != i5) {
                    return;
                }
            }
            if (i4 == length) {
                return;
            } else {
                i4++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x00d4 A[EDGE_INSN: B:194:0x00d4->B:37:0x00d4 BREAK  A[LOOP:2: B:24:0x007b->B:35:0x00bf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0194 A[EDGE_INSN: B:216:0x0194->B:72:0x0194 BREAK  A[LOOP:13: B:59:0x0150->B:70:0x018c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf A[LOOP:2: B:24:0x007b->B:35:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x018c A[LOOP:13: B:59:0x0150->B:70:0x018c, LOOP_END] */
    public final void e(Set set, boolean z3) {
        B.X x3;
        long[] jArr;
        String str;
        int i3;
        String str2;
        boolean zC;
        Object[] objArr;
        String str3;
        Object[] objArr2;
        String str4;
        long[] jArr2;
        int i4;
        String str5;
        long[] jArr3;
        int i5;
        int i6;
        long j3;
        boolean zG;
        long[] jArr4;
        Object[] objArr3;
        long[] jArr5;
        Object[] objArr4;
        Object[] objArr5;
        B.X x4;
        Object[] objArr6;
        B.X x5;
        int i7;
        int i8;
        int i9;
        boolean z4 = set instanceof J.f;
        B.X x6 = this.f۲۸۷۷q;
        char c3 = 7;
        long j4 = -9187201950435737472L;
        int i10 = 8;
        if (z4) {
            p۰۳۱j.B b3 = ((J.f) set).f۴۰۲۶h;
            Object[] objArr7 = b3.f۸۵۴۶b;
            long[] jArr6 = b3.f۸۵۴۵a;
            int length = jArr6.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j5 = jArr6[i11];
                    if ((((~j5) << c3) & j5 & j4) != j4) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j5 & 255) < 128) {
                                Object obj = objArr7[(i11 << 3) + i13];
                                if (obj instanceof C۰۲۱۵u0) {
                                    ((C۰۲۱۵u0) obj).c(null);
                                } else {
                                    d(obj, z3);
                                    Object objE = ((p۰۳۱j.y) x6.f۲۳۱h).e(obj);
                                    if (objE != null) {
                                        if (objE instanceof p۰۳۱j.B) {
                                            p۰۳۱j.B b4 = (p۰۳۱j.B) objE;
                                            Object[] objArr8 = b4.f۸۵۴۶b;
                                            long[] jArr7 = b4.f۸۵۴۵a;
                                            int length2 = jArr7.length - 2;
                                            if (length2 >= 0) {
                                                objArr6 = objArr7;
                                                x5 = x6;
                                                int i14 = 0;
                                                while (true) {
                                                    long j6 = jArr7[i14];
                                                    i7 = i12;
                                                    i8 = i13;
                                                    if ((((~j6) << c3) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i14 != length2) {
                                                            break;
                                                            break;
                                                        }
                                                        i14++;
                                                        i12 = i7;
                                                        i13 = i8;
                                                        c3 = 7;
                                                    } else {
                                                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                        for (int i16 = 0; i16 < i15; i16++) {
                                                            if ((j6 & 255) < 128) {
                                                                d((H) objArr8[(i14 << 3) + i16], z3);
                                                            }
                                                            j6 >>= 8;
                                                        }
                                                        if (i15 != 8) {
                                                            break;
                                                        }
                                                        if (i14 != length2) {
                                                            break;
                                                        }
                                                        i14++;
                                                        i12 = i7;
                                                        i13 = i8;
                                                        c3 = 7;
                                                    }
                                                }
                                            }
                                        } else {
                                            objArr6 = objArr7;
                                            x5 = x6;
                                            i7 = i12;
                                            i8 = i13;
                                            d((H) objE, z3);
                                        }
                                    }
                                    i9 = 8;
                                }
                                objArr6 = objArr7;
                                x5 = x6;
                                i7 = i12;
                                i8 = i13;
                                i9 = 8;
                            } else {
                                objArr6 = objArr7;
                                x5 = x6;
                                i7 = i12;
                                i8 = i13;
                                i9 = i10;
                            }
                            j5 >>= i9;
                            i13 = i8 + 1;
                            i10 = i9;
                            x6 = x5;
                            i12 = i7;
                            c3 = 7;
                            objArr7 = objArr6;
                        }
                        objArr5 = objArr7;
                        x4 = x6;
                        if (i12 != i10) {
                            break;
                        }
                    } else {
                        objArr5 = objArr7;
                        x4 = x6;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                    objArr7 = objArr5;
                    x6 = x4;
                    c3 = 7;
                    j4 = -9187201950435737472L;
                    i10 = 8;
                }
            }
        } else {
            B.X x7 = x6;
            for (Object obj2 : set) {
                if (obj2 instanceof C۰۲۱۵u0) {
                    ((C۰۲۱۵u0) obj2).c(null);
                    x3 = x7;
                } else {
                    d(obj2, z3);
                    x3 = x7;
                    Object objE2 = ((p۰۳۱j.y) x3.f۲۳۱h).e(obj2);
                    if (objE2 != null) {
                        if (objE2 instanceof p۰۳۱j.B) {
                            p۰۳۱j.B b5 = (p۰۳۱j.B) objE2;
                            Object[] objArr9 = b5.f۸۵۴۶b;
                            long[] jArr8 = b5.f۸۵۴۵a;
                            int length3 = jArr8.length - 2;
                            if (length3 >= 0) {
                                int i17 = 0;
                                while (true) {
                                    long j7 = jArr8[i17];
                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i17 != length3) {
                                            break;
                                            break;
                                        }
                                        i17++;
                                    } else {
                                        int i18 = 8 - ((~(i17 - length3)) >>> 31);
                                        for (int i19 = 0; i19 < i18; i19++) {
                                            if ((j7 & 255) < 128) {
                                                d((H) objArr9[(i17 << 3) + i19], z3);
                                            }
                                            j7 >>= 8;
                                        }
                                        if (i18 != 8) {
                                            break;
                                        } else if (i17 != length3) {
                                            break;
                                        } else {
                                            i17++;
                                        }
                                    }
                                }
                            }
                        } else {
                            d((H) objE2, z3);
                        }
                    }
                }
                x7 = x3;
            }
        }
        String str6 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        B.X x8 = this.f۲۸۷۴n;
        p۰۳۱j.B b6 = this.f۲۸۷۵o;
        if (z3) {
            p۰۳۱j.B b7 = this.f۲۸۷۶p;
            if (b7.h()) {
                p۰۳۱j.y yVar = (p۰۳۱j.y) x8.f۲۳۱h;
                long[] jArr9 = yVar.f۸۶۴۸a;
                int length4 = jArr9.length - 2;
                if (length4 >= 0) {
                    int i20 = 0;
                    while (true) {
                        long j8 = jArr9[i20];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i21 = 8 - ((~(i20 - length4)) >>> 31);
                            int i22 = 0;
                            while (i22 < i21) {
                                if ((j8 & 255) < 128) {
                                    int i23 = (i20 << 3) + i22;
                                    Object obj3 = yVar.f۸۶۴۹b[i23];
                                    Object obj4 = yVar.f۸۶۵۰c[i23];
                                    if (obj4 instanceof p۰۳۱j.B) {
                                        p۰۴۵m2.j.d(obj4, str6);
                                        p۰۳۱j.B b8 = (p۰۳۱j.B) obj4;
                                        Object[] objArr10 = b8.f۸۵۴۶b;
                                        long[] jArr10 = b8.f۸۵۴۵a;
                                        jArr3 = jArr9;
                                        int length5 = jArr10.length - 2;
                                        str5 = str6;
                                        i5 = length4;
                                        i6 = i20;
                                        if (length5 >= 0) {
                                            int i24 = 0;
                                            while (true) {
                                                long j9 = jArr10[i24];
                                                j3 = j8;
                                                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i25 = 8 - ((~(i24 - length5)) >>> 31);
                                                    int i26 = 0;
                                                    while (i26 < i25) {
                                                        if ((j9 & 255) < 128) {
                                                            jArr5 = jArr10;
                                                            int i27 = (i24 << 3) + i26;
                                                            objArr4 = objArr10;
                                                            C۰۲۱۵u0 r3 = (C۰۲۱۵u0) objArr10[i27];
                                                            if (b7.c(r3) || b6.c(r3)) {
                                                                b8.k(i27);
                                                            }
                                                        } else {
                                                            jArr5 = jArr10;
                                                            objArr4 = objArr10;
                                                        }
                                                        j9 >>= 8;
                                                        i26++;
                                                        jArr10 = jArr5;
                                                        objArr10 = objArr4;
                                                    }
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                    if (i25 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr4 = jArr10;
                                                    objArr3 = objArr10;
                                                }
                                                if (i24 == length5) {
                                                    break;
                                                }
                                                i24++;
                                                j8 = j3;
                                                jArr10 = jArr4;
                                                objArr10 = objArr3;
                                            }
                                        } else {
                                            j3 = j8;
                                        }
                                        zG = b8.g();
                                    } else {
                                        str5 = str6;
                                        jArr3 = jArr9;
                                        i5 = length4;
                                        i6 = i20;
                                        j3 = j8;
                                        p۰۴۵m2.j.d(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                        C۰۲۱۵u0 r15 = (C۰۲۱۵u0) obj4;
                                        zG = b7.c(r15) || b6.c(r15);
                                    }
                                    if (zG) {
                                        yVar.h(i23);
                                    }
                                } else {
                                    str5 = str6;
                                    jArr3 = jArr9;
                                    i5 = length4;
                                    i6 = i20;
                                    j3 = j8;
                                }
                                j8 = j3 >> 8;
                                i22++;
                                length4 = i5;
                                jArr9 = jArr3;
                                str6 = str5;
                                i20 = i6;
                            }
                            str4 = str6;
                            jArr2 = jArr9;
                            int i28 = length4;
                            int i29 = i20;
                            if (i21 != 8) {
                                break;
                            }
                            length4 = i28;
                            i4 = i29;
                        } else {
                            str4 = str6;
                            jArr2 = jArr9;
                            i4 = i20;
                        }
                        if (i4 == length4) {
                            break;
                        }
                        i20 = i4 + 1;
                        jArr9 = jArr2;
                        str6 = str4;
                    }
                }
                b7.b();
                j();
                return;
            }
        }
        String str7 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>";
        if (b6.h()) {
            p۰۳۱j.y yVar2 = (p۰۳۱j.y) x8.f۲۳۱h;
            long[] jArr11 = yVar2.f۸۶۴۸a;
            int length6 = jArr11.length - 2;
            if (length6 >= 0) {
                int i30 = 0;
                while (true) {
                    long j10 = jArr11[i30];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i31 = 8 - ((~(i30 - length6)) >>> 31);
                        int i32 = 0;
                        while (i32 < i31) {
                            if ((j10 & 255) < 128) {
                                int i33 = (i30 << 3) + i32;
                                Object obj5 = yVar2.f۸۶۴۹b[i33];
                                Object obj6 = yVar2.f۸۶۵۰c[i33];
                                if (obj6 instanceof p۰۳۱j.B) {
                                    String str8 = str7;
                                    p۰۴۵m2.j.d(obj6, str8);
                                    p۰۳۱j.B b9 = (p۰۳۱j.B) obj6;
                                    Object[] objArr11 = b9.f۸۵۴۶b;
                                    long[] jArr12 = b9.f۸۵۴۵a;
                                    int length7 = jArr12.length - 2;
                                    if (length7 >= 0) {
                                        int i34 = 0;
                                        while (true) {
                                            long j11 = jArr12[i34];
                                            long[] jArr13 = jArr12;
                                            i3 = i31;
                                            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i35 = 8 - ((~(i34 - length7)) >>> 31);
                                                int i36 = 0;
                                                while (i36 < i35) {
                                                    if ((j11 & 255) < 128) {
                                                        str3 = str8;
                                                        int i37 = (i34 << 3) + i36;
                                                        objArr2 = objArr11;
                                                        if (b6.c((C۰۲۱۵u0) objArr11[i37])) {
                                                            b9.k(i37);
                                                        }
                                                    } else {
                                                        str3 = str8;
                                                        objArr2 = objArr11;
                                                    }
                                                    j11 >>= 8;
                                                    i36++;
                                                    str8 = str3;
                                                    objArr11 = objArr2;
                                                }
                                                str2 = str8;
                                                objArr = objArr11;
                                                if (i35 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str8;
                                                objArr = objArr11;
                                            }
                                            if (i34 == length7) {
                                                break;
                                            }
                                            i34++;
                                            i31 = i3;
                                            jArr12 = jArr13;
                                            str8 = str2;
                                            objArr11 = objArr;
                                        }
                                    } else {
                                        str2 = str8;
                                        i3 = i31;
                                    }
                                    zC = b9.g();
                                } else {
                                    i3 = i31;
                                    str2 = str7;
                                    p۰۴۵m2.j.d(obj6, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                    zC = b6.c((C۰۲۱۵u0) obj6);
                                }
                                if (zC) {
                                    yVar2.h(i33);
                                }
                            } else {
                                jArr11 = jArr11;
                                i30 = i30;
                                i3 = i31;
                                str2 = str7;
                                i32 = i32;
                            }
                            j10 >>= 8;
                            i32++;
                            i30 = i30;
                            jArr11 = jArr11;
                            i31 = i3;
                            str7 = str2;
                        }
                        jArr = jArr11;
                        int i38 = i30;
                        str = str7;
                        if (i31 != 8) {
                            break;
                        } else {
                            i30 = i38;
                        }
                    } else {
                        jArr = jArr11;
                        str = str7;
                    }
                    if (i30 == length6) {
                        break;
                    }
                    i30++;
                    jArr11 = jArr;
                    str7 = str;
                }
            }
            j();
            b6.b();
        }
    }

    public final void f() {
        synchronized (this.f۲۸۷۱k) {
            try {
                g(this.f۲۸۷۸r);
                o();
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f۲۸۷۲l.f۸۵۵۳h.g()) {
                            p۰۳۱j.A a3 = this.f۲۸۷۲l;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!a3.f۸۵۵۳h.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = a3.iterator();
                                    while (((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).hasNext()) {
                                        C0 c3 = (C0) ((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).next();
                                        ((N.c) it).remove();
                                        c3.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e3) {
                        b();
                        throw e3;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0208  */
    public final void g(C۰۲۴۴a r32) throws Throwable {
        C۰۲۱۴u r24;
        boolean z3;
        long[] jArr;
        int i3;
        boolean z4;
        C۰۲۱۴u r25;
        long[] jArr2;
        int i4;
        int i5;
        char c3;
        long j3;
        int i6;
        boolean zG;
        long[] jArr3;
        long[] jArr4;
        InterfaceC۰۱۸۳e r3 = this.f۲۸۶۹i;
        C۰۲۴۴a r4 = this.f۲۸۷۹s;
        C۰۲۱۴u r5 = new C۰۲۱۴u(this.f۲۸۷۲l);
        try {
            if (r32.f۳۳۵۴j.F0()) {
                if (r4.f۳۳۵۴j.F0()) {
                    r5.d();
                    return;
                }
                return;
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    r3.getClass();
                    J0 j0I = this.f۲۸۷۳m.i();
                    int i7 = 0;
                    try {
                        r32.C0(r3, j0I, r5);
                        boolean z5 = true;
                        j0I.e(true);
                        r3.e();
                        Trace.endSection();
                        r5.e();
                        ArrayList arrayList = (ArrayList) r5.f۲۸۵۵e;
                        if (!arrayList.isEmpty()) {
                            Trace.beginSection("Compose:sideeffects");
                            try {
                                int size = arrayList.size();
                                for (int i8 = 0; i8 < size; i8++) {
                                    ((p۰۴۱l2.a) arrayList.get(i8)).invoke();
                                }
                                arrayList.clear();
                                Trace.endSection();
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        }
                        if (this.f۲۸۸۲v) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.f۲۸۸۲v = false;
                                p۰۳۱j.y yVar = (p۰۳۱j.y) this.f۲۸۷۴n.f۲۳۱h;
                                long[] jArr5 = yVar.f۸۶۴۸a;
                                int length = jArr5.length - 2;
                                if (length >= 0) {
                                    int i9 = 0;
                                    while (true) {
                                        long j4 = jArr5[i9];
                                        char c4 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i10 = 8;
                                            int i11 = 8 - ((~(i9 - length)) >>> 31);
                                            while (i7 < i11) {
                                                if ((j4 & 255) < 128) {
                                                    int i12 = (i9 << 3) + i7;
                                                    Object obj = yVar.f۸۶۴۹b[i12];
                                                    Object obj2 = yVar.f۸۶۵۰c[i12];
                                                    if (obj2 instanceof p۰۳۱j.B) {
                                                        p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        p۰۳۱j.B b3 = (p۰۳۱j.B) obj2;
                                                        Object[] objArr = b3.f۸۵۴۶b;
                                                        long[] jArr6 = b3.f۸۵۴۵a;
                                                        int length2 = jArr6.length - 2;
                                                        r25 = r5;
                                                        jArr2 = jArr5;
                                                        if (length2 >= 0) {
                                                            int i13 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr6[i13];
                                                                    i4 = length;
                                                                    i5 = i9;
                                                                    c3 = 7;
                                                                    j3 = -9187201950435737472L;
                                                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                                        int i15 = 0;
                                                                        while (i15 < i14) {
                                                                            if ((j6 & 255) < 128) {
                                                                                jArr4 = jArr6;
                                                                                int i16 = (i13 << 3) + i15;
                                                                                if (!((C۰۲۱۵u0) objArr[i16]).b()) {
                                                                                    b3.k(i16);
                                                                                }
                                                                            } else {
                                                                                jArr4 = jArr6;
                                                                            }
                                                                            j6 >>= 8;
                                                                            i15++;
                                                                            jArr6 = jArr4;
                                                                        }
                                                                        jArr3 = jArr6;
                                                                        z4 = true;
                                                                        if (i14 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr3 = jArr6;
                                                                        z4 = true;
                                                                    }
                                                                    if (i13 == length2) {
                                                                        break;
                                                                    }
                                                                    i13++;
                                                                    length = i4;
                                                                    i9 = i5;
                                                                    jArr6 = jArr3;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            i4 = length;
                                                            i5 = i9;
                                                            c3 = 7;
                                                            j3 = -9187201950435737472L;
                                                            z4 = true;
                                                        }
                                                        zG = b3.g();
                                                    } else {
                                                        r25 = r5;
                                                        jArr2 = jArr5;
                                                        i4 = length;
                                                        i5 = i9;
                                                        c3 = c4;
                                                        j3 = -9187201950435737472L;
                                                        z4 = true;
                                                        p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zG = !((C۰۲۱۵u0) obj2).b();
                                                    }
                                                    if (zG) {
                                                        yVar.h(i12);
                                                    }
                                                    i6 = 8;
                                                } else {
                                                    z4 = z5;
                                                    r25 = r5;
                                                    jArr2 = jArr5;
                                                    i4 = length;
                                                    i5 = i9;
                                                    c3 = c4;
                                                    j3 = j5;
                                                    i6 = i10;
                                                }
                                                j4 >>= i6;
                                                i7++;
                                                i10 = i6;
                                                c4 = c3;
                                                j5 = j3;
                                                r5 = r25;
                                                jArr5 = jArr2;
                                                length = i4;
                                                i9 = i5;
                                                z5 = z4;
                                            }
                                            z3 = z5;
                                            r24 = r5;
                                            jArr = jArr5;
                                            int i17 = length;
                                            int i18 = i9;
                                            if (i11 != i10) {
                                                break;
                                            }
                                            length = i17;
                                            i3 = i18;
                                        } else {
                                            z3 = z5;
                                            r24 = r5;
                                            jArr = jArr5;
                                            i3 = i9;
                                        }
                                        if (i3 == length) {
                                            break;
                                        }
                                        i9 = i3 + 1;
                                        r5 = r24;
                                        jArr5 = jArr;
                                        z5 = z3;
                                        i7 = 0;
                                    }
                                } else {
                                    r24 = r5;
                                }
                                j();
                                Trace.endSection();
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            r24 = r5;
                        }
                        if (r4.f۳۳۵۴j.F0()) {
                            r24.d();
                        }
                    } catch (Throwable th4) {
                        try {
                            j0I.e(false);
                            throw th4;
                        } catch (Throwable th5) {
                            th = th5;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                if (r4.f۳۳۵۴j.F0()) {
                    r5.d();
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            if (r4.f۳۳۵۴j.F0()) {
                r5.d();
            }
            throw th;
        }
    }

    public final void h() {
        synchronized (this.f۲۸۷۱k) {
            try {
                if (this.f۲۸۷۹s.f۳۳۵۴j.G0()) {
                    g(this.f۲۸۷۹s);
                }
            } catch (Throwable th) {
                try {
                    try {
                        if (!this.f۲۸۷۲l.f۸۵۵۳h.g()) {
                            p۰۳۱j.A a3 = this.f۲۸۷۲l;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!a3.f۸۵۵۳h.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = a3.iterator();
                                    while (((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).hasNext()) {
                                        C0 c3 = (C0) ((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).next();
                                        ((N.c) it).remove();
                                        c3.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e3) {
                        b();
                        throw e3;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void i() {
        synchronized (this.f۲۸۷۱k) {
            try {
                this.f۲۸۸۶z.f۲۸۳۱u = null;
                if (!this.f۲۸۷۲l.f۸۵۵۳h.g()) {
                    p۰۳۱j.A a3 = this.f۲۸۷۲l;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!a3.f۸۵۵۳h.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = a3.iterator();
                            while (((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).hasNext()) {
                                C0 c3 = (C0) ((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).next();
                                ((N.c) it).remove();
                                c3.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    try {
                        if (!this.f۲۸۷۲l.f۸۵۵۳h.g()) {
                            p۰۳۱j.A a4 = this.f۲۸۷۲l;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!a4.f۸۵۵۳h.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it2 = a4.iterator();
                                    while (((p۰۶۷t2.g) ((N.c) it2).f۴۵۸۹j).hasNext()) {
                                        C0 c4 = (C0) ((p۰۶۷t2.g) ((N.c) it2).f۴۵۸۹j).next();
                                        ((N.c) it2).remove();
                                        c4.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            }
                        }
                        throw th2;
                    } catch (Exception e3) {
                        b();
                        throw e3;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void j() {
        long[] jArr;
        long[] jArr2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean zG;
        Object[] objArr;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        C۰۲۱۶v r3 = this;
        p۰۳۱j.y yVar = (p۰۳۱j.y) r3.f۲۸۷۷q.f۲۳۱h;
        long[] jArr5 = yVar.f۸۶۴۸a;
        int length = jArr5.length - 2;
        long j3 = 255;
        char c3 = 7;
        long j4 = -9187201950435737472L;
        int i7 = 8;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j5 = jArr5[i8];
                if ((((~j5) << c3) & j5 & j4) != j4) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j5 & j3) < 128) {
                            int i11 = (i8 << 3) + i10;
                            Object obj = yVar.f۸۶۴۹b[i11];
                            Object obj2 = yVar.f۸۶۵۰c[i11];
                            boolean z3 = obj2 instanceof p۰۳۱j.B;
                            B.X x3 = r3.f۲۸۷۴n;
                            if (z3) {
                                p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                p۰۳۱j.B b3 = (p۰۳۱j.B) obj2;
                                Object[] objArr3 = b3.f۸۵۴۶b;
                                long[] jArr6 = b3.f۸۵۴۵a;
                                int length2 = jArr6.length - 2;
                                jArr2 = jArr5;
                                i3 = length;
                                if (length2 >= 0) {
                                    int i12 = 0;
                                    while (true) {
                                        long j6 = jArr6[i12];
                                        i4 = i9;
                                        i5 = i10;
                                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j6 & 255) < 128) {
                                                    jArr4 = jArr6;
                                                    int i15 = (i12 << 3) + i14;
                                                    objArr2 = objArr3;
                                                    if (!((p۰۳۱j.y) x3.f۲۳۱h).b((H) objArr3[i15])) {
                                                        b3.k(i15);
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    jArr4 = jArr6;
                                                }
                                                j6 >>= 8;
                                                i14++;
                                                jArr6 = jArr4;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                            if (i13 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            jArr3 = jArr6;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        i9 = i4;
                                        i10 = i5;
                                        jArr6 = jArr3;
                                        objArr3 = objArr;
                                    }
                                } else {
                                    i4 = i9;
                                    i5 = i10;
                                }
                                zG = b3.g();
                            } else {
                                jArr2 = jArr5;
                                i3 = length;
                                i4 = i9;
                                i5 = i10;
                                p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zG = !((p۰۳۱j.y) x3.f۲۳۱h).b((H) obj2);
                            }
                            if (zG) {
                                yVar.h(i11);
                            }
                            i6 = 8;
                        } else {
                            jArr2 = jArr5;
                            i3 = length;
                            i4 = i9;
                            i5 = i10;
                            i6 = i7;
                        }
                        j5 >>= i6;
                        i10 = i5 + 1;
                        i7 = i6;
                        jArr5 = jArr2;
                        length = i3;
                        i9 = i4;
                        j3 = 255;
                        r3 = this;
                    }
                    jArr = jArr5;
                    int i16 = length;
                    if (i9 != i7) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr5;
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                r3 = this;
                jArr5 = jArr;
                j3 = 255;
                c3 = 7;
                j4 = -9187201950435737472L;
                i7 = 8;
            }
        }
        p۰۳۱j.B b4 = this.f۲۸۷۶p;
        if (!b4.h()) {
            return;
        }
        Object[] objArr4 = b4.f۸۵۴۶b;
        long[] jArr7 = b4.f۸۵۴۵a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j7 = jArr7[i17];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j7 & 255) < 128) {
                        int i20 = (i17 << 3) + i19;
                        if (!(((C۰۲۱۵u0) objArr4[i20]).f۲۸۶۶g != null)) {
                            b4.k(i20);
                        }
                    }
                    j7 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final void k(P.a aVar) throws Exception {
        try {
            synchronized (this.f۲۸۷۱k) {
                n();
                B.X x3 = this.f۲۸۸۱u;
                this.f۲۸۸۱u = new B.X(11);
                try {
                    u();
                    C۰۲۰۷q r3 = this.f۲۸۸۶z;
                    if (!r3.f۲۸۱۵e.f۳۳۵۴j.F0()) {
                        C۰۱۸۱d.y("Expected applyChanges() to have been called");
                        throw null;
                    }
                    r3.p(x3, aVar);
                } catch (Exception e3) {
                    this.f۲۸۸۱u = x3;
                    throw e3;
                }
            }
        } catch (Throwable th) {
            try {
                if (!this.f۲۸۷۲l.f۸۵۵۳h.g()) {
                    p۰۳۱j.A a3 = this.f۲۸۷۲l;
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!a3.f۸۵۵۳h.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = a3.iterator();
                            while (((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).hasNext()) {
                                C0 c3 = (C0) ((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).next();
                                ((N.c) it).remove();
                                c3.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    }
                }
                throw th;
            } catch (Exception e4) {
                b();
                throw e4;
            }
        }
    }

    public final void l(P.a aVar) {
        if (!this.f۲۸۶۷A) {
            this.f۲۸۶۸h.a(this, aVar);
        } else {
            C۰۱۸۱d.Y("The composition is disposed");
            throw null;
        }
    }

    public final void m() {
        synchronized (this.f۲۸۷۱k) {
            try {
                boolean z3 = this.f۲۸۷۳m.f۲۶۲۲i > 0;
                if (z3 || (!this.f۲۸۷۲l.f۸۵۵۳h.g())) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        C۰۲۱۴u r4 = new C۰۲۱۴u(this.f۲۸۷۲l);
                        if (z3) {
                            this.f۲۸۶۹i.getClass();
                            J0 j0I = this.f۲۸۷۳m.i();
                            try {
                                C۰۱۸۱d.D(j0I, r4);
                                j0I.e(true);
                                this.f۲۸۶۹i.e();
                                r4.e();
                            } catch (Throwable th) {
                                j0I.e(false);
                                throw th;
                            }
                        }
                        r4.d();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                ((p۰۳۱j.y) this.f۲۸۷۴n.f۲۳۱h).a();
                ((p۰۳۱j.y) this.f۲۸۷۷q.f۲۳۱h).a();
                ((p۰۳۱j.y) this.f۲۸۸۱u.f۲۳۱h).a();
                this.f۲۸۷۸r.f۳۳۵۴j.D0();
                this.f۲۸۷۹s.f۳۳۵۴j.D0();
                C۰۲۰۷q r3 = this.f۲۸۸۶z;
                r3.f۲۷۹۸D.f۲۷۲۸h.clear();
                r3.f۲۸۲۸r.clear();
                r3.f۲۸۱۵e.f۳۳۵۴j.D0();
                r3.f۲۸۳۱u = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void n() {
        AtomicReference atomicReference = this.f۲۸۷۰j;
        Object obj = C۰۱۸۱d.f۲۷۴۶g;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C۰۱۸۱d.z("pending composition has not been applied");
                throw null;
            }
            if (andSet instanceof Set) {
                e((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C۰۱۸۱d.z("corrupt pendingModifications drain: " + atomicReference);
                throw null;
            }
            for (Set set : (Set[]) andSet) {
                e(set, true);
            }
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.f۲۸۷۰j;
        Object andSet = atomicReference.getAndSet(null);
        if (p۰۴۵m2.j.a(andSet, C۰۱۸۱d.f۲۷۴۶g)) {
            return;
        }
        if (andSet instanceof Set) {
            e((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                e(set, false);
            }
            return;
        }
        if (andSet == null) {
            C۰۱۸۱d.z("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw null;
        }
        C۰۱۸۱d.z("corrupt pendingModifications drain: " + atomicReference);
        throw null;
    }

    public final void p(ArrayList arrayList) throws Exception {
        int size = arrayList.size();
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z3 = true;
                break;
            }
            ((AbstractC۰۱۷۸b0) ((Y1.g) arrayList.get(i3)).f۶۷۶۱h).getClass();
            if (!p۰۴۵m2.j.a(null, this)) {
                break;
            } else {
                i3++;
            }
        }
        C۰۱۸۱d.T(z3);
        try {
            C۰۲۰۷q r3 = this.f۲۸۸۶z;
            r3.getClass();
            try {
                r3.G(arrayList);
                r3.j();
            } catch (Throwable th) {
                r3.a();
                throw th;
            }
        } catch (Throwable th2) {
            p۰۳۱j.A a3 = this.f۲۸۷۲l;
            try {
                if (!a3.f۸۵۵۳h.g()) {
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    new ArrayList();
                    if (!a3.f۸۵۵۳h.g()) {
                        Trace.beginSection("Compose:abandons");
                        try {
                            Iterator it = a3.iterator();
                            while (((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).hasNext()) {
                                C0 c3 = (C0) ((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).next();
                                ((N.c) it).remove();
                                c3.d();
                            }
                            Trace.endSection();
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                }
                throw th2;
            } catch (Exception e3) {
                b();
                throw e3;
            }
        }
    }

    public final int q(C۰۲۱۵u0 r5, Object obj) {
        C۰۲۱۶v r3;
        int i3 = r5.f۲۸۶۰a;
        if ((i3 & 2) != 0) {
            r5.f۲۸۶۰a = i3 | 4;
        }
        C۰۱۷۹c r4 = r5.f۲۸۶۲c;
        if (r4 != null && r4.a()) {
            if (!this.f۲۸۷۳m.j(r4)) {
                synchronized (this.f۲۸۷۱k) {
                    r3 = this.f۲۸۸۳w;
                }
                if (r3 != null) {
                    C۰۲۰۷q r6 = r3.f۲۸۸۶z;
                    if (r6.f۲۷۹۹E && r6.f0(r5, obj)) {
                        return 4;
                    }
                }
                return 1;
            }
            if (r5.f۲۸۶۳d != null) {
                return s(r5, r4, obj);
            }
        }
        return 1;
    }

    public final void r() {
        C۰۲۱۶v r5;
        synchronized (this.f۲۸۷۱k) {
            try {
                for (Object obj : this.f۲۸۷۳m.f۲۶۲۳j) {
                    C۰۲۱۵u0 r4 = obj instanceof C۰۲۱۵u0 ? (C۰۲۱۵u0) obj : null;
                    if (r4 != null && (r5 = r4.f۲۸۶۱b) != null) {
                        r5.q(r4, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d8 A[Catch: all -> 0x0043, LOOP:0: B:51:0x0096->B:66:0x00d8, LOOP_END, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000b, B:6:0x0011, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:19:0x0037, B:20:0x003c, B:21:0x003d, B:22:0x0042, B:27:0x0049, B:29:0x004f, B:37:0x005c, B:39:0x0061, B:40:0x0069, B:41:0x006e, B:43:0x0072, B:44:0x007b, B:46:0x0087, B:48:0x008b, B:51:0x0096, B:53:0x00a9, B:55:0x00b5, B:57:0x00bf, B:62:0x00ce, B:66:0x00d8, B:67:0x00dc, B:70:0x00e1), top: B:82:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1 A[Catch: all -> 0x0043, EDGE_INSN: B:70:0x00e1->B:71:0x00e6 BREAK  A[LOOP:0: B:51:0x0096->B:66:0x00d8], TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:4:0x000b, B:6:0x0011, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:19:0x0037, B:20:0x003c, B:21:0x003d, B:22:0x0042, B:27:0x0049, B:29:0x004f, B:37:0x005c, B:39:0x0061, B:40:0x0069, B:41:0x006e, B:43:0x0072, B:44:0x007b, B:46:0x0087, B:48:0x008b, B:51:0x0096, B:53:0x00a9, B:55:0x00b5, B:57:0x00bf, B:62:0x00ce, B:66:0x00d8, B:67:0x00dc, B:70:0x00e1), top: B:82:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1 A[SYNTHETIC] */
    public final int s(C۰۲۱۵u0 r22, C۰۱۷۹c r23, Object obj) {
        int i3;
        X x3;
        p۰۳۱j.y yVar;
        synchronized (this.f۲۸۷۱k) {
            try {
                C۰۲۱۶v r5 = this.f۲۸۸۳w;
                C۰۲۱۶v r6 = null;
                if (r5 != null) {
                    H0 h1 = this.f۲۸۷۳m;
                    int i4 = this.f۲۸۸۴x;
                    if (!(!h1.f۲۶۲۶m)) {
                        C۰۱۸۱d.y("Writer is active");
                        throw null;
                    }
                    if (i4 < 0 || i4 >= h1.f۲۶۲۲i) {
                        C۰۱۸۱d.y("Invalid group index");
                        throw null;
                    }
                    if (h1.j(r23)) {
                        int iJ = C۰۱۸۱d.j(h1.f۲۶۲۱h, i4) + i4;
                        int i5 = r23.f۲۷۳۸a;
                        if (i4 > i5 || i5 >= iJ) {
                            r5 = null;
                        }
                    } else {
                        r5 = null;
                    }
                    r6 = r5;
                }
                if (r6 == null) {
                    C۰۲۰۷q r8 = this.f۲۸۸۶z;
                    if (r8.f۲۷۹۹E && r8.f0(r22, obj)) {
                        return 4;
                    }
                    u();
                    if (obj != null) {
                        if (obj instanceof H) {
                            Object objE = ((p۰۳۱j.y) this.f۲۸۸۱u.f۲۳۱h).e(r22);
                            if (objE != null) {
                                if (!(objE instanceof p۰۳۱j.B)) {
                                    if (objE != X.f۲۷۲۵l) {
                                        this.f۲۸۸۱u.d(r22, obj);
                                        break;
                                    }
                                } else {
                                    p۰۳۱j.B b3 = (p۰۳۱j.B) objE;
                                    Object[] objArr = b3.f۸۵۴۶b;
                                    long[] jArr = b3.f۸۵۴۵a;
                                    int length = jArr.length - 2;
                                    if (length < 0) {
                                        this.f۲۸۸۱u.d(r22, obj);
                                        break;
                                    }
                                    int i6 = 0;
                                    loop0: while (true) {
                                        long j3 = jArr[i6];
                                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i6 == length) {
                                                this.f۲۸۸۱u.d(r22, obj);
                                                break;
                                            }
                                            i6++;
                                        } else {
                                            int i7 = 8;
                                            int i8 = 8 - ((~(i6 - length)) >>> 31);
                                            int i9 = 0;
                                            while (i9 < i8) {
                                                if ((j3 & 255) >= 128) {
                                                    i3 = i7;
                                                } else {
                                                    if (objArr[(i6 << 3) + i9] == X.f۲۷۲۵l) {
                                                        break loop0;
                                                    }
                                                    i3 = 8;
                                                }
                                                j3 >>= i3;
                                                i9++;
                                                i7 = i3;
                                            }
                                            if (i8 == i7) {
                                                if (i6 == length) {
                                                    i6++;
                                                }
                                            }
                                            this.f۲۸۸۱u.d(r22, obj);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                this.f۲۸۸۱u.d(r22, obj);
                                break;
                            }
                        } else {
                            B.X x4 = this.f۲۸۸۱u;
                            x3 = X.f۲۷۲۵l;
                            yVar = (p۰۳۱j.y) x4.f۲۳۱h;
                        }
                    } else {
                        B.X x5 = this.f۲۸۸۱u;
                        x3 = X.f۲۷۲۵l;
                        yVar = (p۰۳۱j.y) x5.f۲۳۱h;
                    }
                    yVar.j(r22, x3);
                }
                if (r6 != null) {
                    return r6.s(r22, r23, obj);
                }
                this.f۲۸۶۸h.i(this);
                return this.f۲۸۸۶z.f۲۷۹۹E ? 3 : 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(Object obj) {
        Object objE = ((p۰۳۱j.y) this.f۲۸۷۴n.f۲۳۱h).e(obj);
        if (objE == null) {
            return;
        }
        boolean z3 = objE instanceof p۰۳۱j.B;
        B.X x3 = this.f۲۸۸۰t;
        if (!z3) {
            C۰۲۱۵u0 r3 = (C۰۲۱۵u0) objE;
            if (r3.c(obj) == 4) {
                x3.d(obj, r3);
                return;
            }
            return;
        }
        p۰۳۱j.B b3 = (p۰۳۱j.B) objE;
        Object[] objArr = b3.f۸۵۴۶b;
        long[] jArr = b3.f۸۵۴۵a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        C۰۲۱۵u0 r14 = (C۰۲۱۵u0) objArr[(i3 << 3) + i5];
                        if (r14.c(obj) == 4) {
                            x3.d(obj, r14);
                        }
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void u() {
        if (this.f۲۸۸۵y.f۲۹۰۲a) {
            return;
        }
        this.f۲۸۶۸h.getClass();
        p۰۴۵m2.j.a(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[LOOP:0: B:7:0x001c->B:21:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b A[SYNTHETIC] */
    public final boolean v(Set set) {
        boolean z3 = set instanceof J.f;
        B.X x3 = this.f۲۸۷۷q;
        B.X x4 = this.f۲۸۷۴n;
        if (z3) {
            p۰۳۱j.B b3 = ((J.f) set).f۴۰۲۶h;
            Object[] objArr = b3.f۸۵۴۶b;
            long[] jArr = b3.f۸۵۴۵a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                loop0: while (true) {
                    long j3 = jArr[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((255 & j3) < 128) {
                                Object obj = objArr[(i3 << 3) + i5];
                                if (((p۰۳۱j.y) x4.f۲۳۱h).b(obj) || ((p۰۳۱j.y) x3.f۲۳۱h).b(obj)) {
                                    break loop0;
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i4 == 8) {
                            if (i3 != length) {
                                i3++;
                            }
                        }
                    } else if (i3 != length) {
                        i3++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (((p۰۳۱j.y) x4.f۲۳۱h).b(obj2) || ((p۰۳۱j.y) x3.f۲۳۱h).b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean w() {
        boolean zJ;
        synchronized (this.f۲۸۷۱k) {
            try {
                n();
                try {
                    B.X x3 = this.f۲۸۸۱u;
                    this.f۲۸۸۱u = new B.X(11);
                    try {
                        u();
                        zJ = this.f۲۸۸۶z.J(x3);
                        if (!zJ) {
                            o();
                        }
                    } catch (Exception e3) {
                        this.f۲۸۸۱u = x3;
                        throw e3;
                    }
                } catch (Throwable th) {
                    try {
                        if (!this.f۲۸۷۲l.f۸۵۵۳h.g()) {
                            p۰۳۱j.A a3 = this.f۲۸۷۲l;
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            new ArrayList();
                            if (!a3.f۸۵۵۳h.g()) {
                                Trace.beginSection("Compose:abandons");
                                try {
                                    Iterator it = a3.iterator();
                                    while (((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).hasNext()) {
                                        C0 c3 = (C0) ((p۰۶۷t2.g) ((N.c) it).f۴۵۸۹j).next();
                                        ((N.c) it).remove();
                                        c3.d();
                                    }
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    Trace.endSection();
                                    throw th2;
                                }
                            }
                        }
                        throw th;
                    } catch (Exception e4) {
                        b();
                        throw e4;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return zJ;
    }

    public final void x() {
        this.f۲۸۸۲v = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(J.f fVar) {
        Object obj;
        while (true) {
            Object obj2 = this.f۲۸۷۰j.get();
            if (obj2 == null ? true : obj2.equals(C۰۱۸۱d.f۲۷۴۶g)) {
                obj = fVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, fVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f۲۸۷۰j).toString());
                }
                p۰۴۵m2.j.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                Set[] setArr = (Set[]) obj2;
                p۰۴۵m2.j.f(setArr, "<this>");
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = fVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.f۲۸۷۰j;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.f۲۸۷۱k) {
                            o();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    public final void z(Object obj) {
        C۰۲۱۵u0 r3;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        C۰۲۰۷q r4 = this.f۲۸۸۶z;
        if (r4.f۲۸۳۶z <= 0 && (r3 = r4.C()) != null) {
            boolean z5 = true;
            int i5 = r3.f۲۸۶۰a | 1;
            r3.f۲۸۶۰a = i5;
            if ((i5 & 32) == 0) {
                p۰۳۱j.v vVar = r3.f۲۸۶۵f;
                if (vVar == null) {
                    vVar = new p۰۳۱j.v();
                    r3.f۲۸۶۵f = vVar;
                }
                int i6 = r3.f۲۸۶۴e;
                int iB = vVar.b(obj);
                if (iB < 0) {
                    iB = ~iB;
                    i4 = -1;
                } else {
                    i4 = vVar.f۸۶۳۶c[iB];
                }
                vVar.f۸۶۳۵b[iB] = obj;
                vVar.f۸۶۳۶c[iB] = i6;
                if (i4 == r3.f۲۸۶۴e) {
                    return;
                }
            }
            if (obj instanceof R.x) {
                ((R.x) obj).f(1);
            }
            this.f۲۸۷۴n.d(obj, r3);
            if (obj instanceof H) {
                H h3 = (H) obj;
                F fI = h3.i();
                B.X x3 = this.f۲۸۷۷q;
                x3.p(obj);
                p۰۳۱j.v vVar2 = fI.f۲۵۹۵e;
                Object[] objArr = vVar2.f۸۶۳۵b;
                long[] jArr = vVar2.f۸۶۳۴a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i7 = 0;
                    while (true) {
                        long j3 = jArr[i7];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i8 = 8;
                            int i9 = 8 - ((~(i7 - length)) >>> 31);
                            int i10 = 0;
                            while (i10 < i9) {
                                if ((j3 & 255) < 128) {
                                    R.w wVar = (R.w) objArr[(i7 << 3) + i10];
                                    if (wVar instanceof R.x) {
                                        z4 = true;
                                        ((R.x) wVar).f(1);
                                    } else {
                                        z4 = true;
                                    }
                                    x3.d(wVar, obj);
                                    i3 = 8;
                                } else {
                                    z4 = z5;
                                    i3 = i8;
                                }
                                j3 >>= i3;
                                i10++;
                                i8 = i3;
                                z5 = z4;
                            }
                            z3 = z5;
                            if (i9 != i8) {
                                break;
                            }
                        } else {
                            z3 = z5;
                        }
                        if (i7 == length) {
                            break;
                        }
                        i7++;
                        z5 = z3;
                    }
                }
                Object obj2 = fI.f۲۵۹۶f;
                p۰۳۱j.y yVar = r3.f۲۸۶۶g;
                if (yVar == null) {
                    yVar = new p۰۳۱j.y();
                    r3.f۲۸۶۶g = yVar;
                }
                yVar.j(h3, obj2);
            }
        }
    }
}
