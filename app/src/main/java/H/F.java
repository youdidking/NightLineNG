package H;

/* JADX INFO: loaded from: classes.dex */
public final class F extends R.y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f۲۵۹۲h = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۲۵۹۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f۲۵۹۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p۰۳۱j.v f۲۵۹۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f۲۵۹۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۲۵۹۷g;

    public F() {
        p۰۳۱j.v vVar = p۰۳۱j.C.f۸۵۵۰a;
        p۰۴۵m2.j.d(vVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f۲۵۹۵e = vVar;
        this.f۲۵۹۶f = f۲۵۹۲h;
    }

    @Override // R.y
    public final void a(R.y yVar) {
        p۰۴۵m2.j.d(yVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        F f3 = (F) yVar;
        this.f۲۵۹۵e = f3.f۲۵۹۵e;
        this.f۲۵۹۶f = f3.f۲۵۹۶f;
        this.f۲۵۹۷g = f3.f۲۵۹۷g;
    }

    @Override // R.y
    public final R.y b() {
        return new F();
    }

    public final boolean c(H h3, R.g gVar) {
        boolean z3;
        boolean z4;
        Object obj = R.n.f۶۳۲۰b;
        synchronized (obj) {
            z3 = true;
            z4 = (this.f۲۵۹۳c == gVar.d() && this.f۲۵۹۴d == gVar.h()) ? false : true;
        }
        if (this.f۲۵۹۶f == f۲۵۹۲h || (z4 && this.f۲۵۹۷g != d(h3, gVar))) {
            z3 = false;
        }
        if (z3 && z4) {
            synchronized (obj) {
                this.f۲۵۹۳c = gVar.d();
                this.f۲۵۹۴d = gVar.h();
            }
        }
        return z3;
    }

    public final int d(H h3, R.g gVar) throws Throwable {
        p۰۳۱j.v vVar;
        int i3;
        int i4;
        int i5;
        int i6;
        R.y yVarJ;
        synchronized (R.n.f۶۳۲۰b) {
            vVar = this.f۲۵۹۵e;
        }
        char c3 = 7;
        if (vVar.f۸۶۳۸e == 0) {
            return 7;
        }
        J.d dVarE = C۰۱۸۱d.E();
        int i7 = dVarE.f۴۰۱۵j;
        int i8 = 1;
        if (i7 > 0) {
            Object[] objArr = dVarE.f۴۰۱۳h;
            int i9 = 0;
            do {
                ((C۰۲۰۵p) objArr[i9]).b();
                i9++;
            } while (i9 < i7);
        }
        try {
            Object[] objArr2 = vVar.f۸۶۳۵b;
            int[] iArr = vVar.f۸۶۳۶c;
            long[] jArr = vVar.f۸۶۳۴a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int iIdentityHashCode = 7;
                int i10 = 0;
                while (true) {
                    long j3 = jArr[i10];
                    if ((((~j3) << c3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8;
                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j3 & 255) < 128) {
                                int i14 = (i10 << 3) + i13;
                                R.w wVar = (R.w) objArr2[i14];
                                if (iArr[i14] == i8) {
                                    if (wVar instanceof H) {
                                        H h4 = (H) wVar;
                                        i3 = 0;
                                        try {
                                            yVarJ = h4.h((F) R.n.j(h4.f۲۶۲۰k, gVar), gVar, false, h4.f۲۶۱۸i);
                                        } catch (Throwable th) {
                                            th = th;
                                            int i15 = dVarE.f۴۰۱۵j;
                                            if (i15 > 0) {
                                                Object[] objArr3 = dVarE.f۴۰۱۳h;
                                                int i16 = i3;
                                                do {
                                                    ((C۰۲۰۵p) objArr3[i16]).a();
                                                    i16++;
                                                } while (i16 < i15);
                                            }
                                            throw th;
                                        }
                                    } else {
                                        yVarJ = R.n.j(wVar.b(), gVar);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(yVarJ)) * 31) + yVarJ.f۶۳۶۶a;
                                }
                                i6 = 8;
                            } else {
                                i6 = i11;
                            }
                            j3 >>= i6;
                            i13++;
                            i11 = i6;
                            i8 = 1;
                        }
                        i4 = 0;
                        if (i12 != i11) {
                            break;
                        }
                    } else {
                        i4 = 0;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    c3 = 7;
                    i8 = 1;
                }
                i5 = iIdentityHashCode;
            } else {
                i4 = 0;
                i5 = 7;
            }
            int i17 = dVarE.f۴۰۱۵j;
            if (i17 <= 0) {
                return i5;
            }
            Object[] objArr4 = dVarE.f۴۰۱۳h;
            int i18 = i4;
            do {
                ((C۰۲۰۵p) objArr4[i18]).a();
                i18++;
            } while (i18 < i17);
            return i5;
        } catch (Throwable th2) {
            th = th2;
            i3 = 0;
        }
    }
}
