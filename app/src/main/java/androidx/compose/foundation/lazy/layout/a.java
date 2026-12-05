package androidx.compose.foundation.lazy.layout;

import B.C۰۰۱۵l;
import T.p;
import T.q;
import Z1.n;
import Z1.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p۰۳۱j.B;
import p۰۳۱j.E;
import p۰۳۱j.G;
import p۰۳۱j.y;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۵۶q0.P;
import p۰۶۱s.k;
import p۰۶۱s.o;
import p۰۶۲s0.U;
import p۰۶۴t.C۰۸۰۴g;
import p۰۶۴t.m;
import p۰۶۴t.r;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f۷۱۳۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f۷۱۳۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f۷۱۳۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f۷۱۳۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f۷۱۳۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f۷۱۴۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f۷۱۴۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f۷۱۴۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f۷۱۴۳i;

    public a() {
        long[] jArr = E.f۸۵۵۲a;
        this.f۷۱۳۵a = new y();
        int i3 = G.f۸۵۵۴a;
        this.f۷۱۳۷c = new B();
        this.f۷۱۳۸d = new ArrayList();
        this.f۷۱۳۹e = new ArrayList();
        this.f۷۱۴۰f = new ArrayList();
        this.f۷۱۴۱g = new ArrayList();
        this.f۷۱۴۲h = new ArrayList();
        this.f۷۱۴۳i = new U(this) { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final a f۷۱۲۸b;

            {
                this.f۷۱۲۸b = this;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) && j.a(this.f۷۱۲۸b, ((LazyLayoutItemAnimator$DisplayingDisappearingItemsElement) obj).f۷۱۲۸b);
            }

            public final int hashCode() {
                return this.f۷۱۲۸b.hashCode();
            }

            @Override // p۰۶۲s0.U
            public final p l() {
                m mVar = new m();
                mVar.f۱۰۹۶۵u = this.f۷۱۲۸b;
                return mVar;
            }

            @Override // p۰۶۲s0.U
            public final void m(p pVar) {
                m mVar = (m) pVar;
                a aVar = mVar.f۱۰۹۶۵u;
                a aVar2 = this.f۷۱۲۸b;
                if (j.a(aVar, aVar2) || !mVar.f۶۴۷۰h.f۶۴۸۲t) {
                    return;
                }
                mVar.f۱۰۹۶۵u.d();
                aVar2.getClass();
                mVar.f۱۰۹۶۵u = aVar2;
            }

            public final String toString() {
                return "DisplayingDisappearingItemsElement(animator=" + this.f۷۱۲۸b + ')';
            }
        };
    }

    public static int f(int[] iArr, o oVar) {
        oVar.getClass();
        int iMax = 0;
        for (int i3 = 0; i3 < 1; i3++) {
            int i4 = iArr[i3] + oVar.f۱۰۴۱۷o;
            iArr[i3] = i4;
            iMax = Math.max(iMax, i4);
        }
        return iMax;
    }

    public final long a() {
        ArrayList arrayList = this.f۷۱۴۲h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        H.h(arrayList.get(0));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x00a7 A[EDGE_INSN: B:130:0x00a7->B:35:0x00a7 BREAK  A[LOOP:2: B:23:0x0067->B:34:0x009e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009e A[LOOP:2: B:23:0x0067->B:34:0x009e, LOOP_END] */
    public final void b(int i3, int i4, ArrayList arrayList, C۰۰۱۵l r33, k kVar, boolean z3, boolean z4, int i5, int i6) {
        ArrayList arrayList2;
        boolean z5;
        B b3;
        r rVar = this.f۷۱۳۶b;
        this.f۷۱۳۶b = r33;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            o oVar = (o) arrayList.get(i7);
            int size2 = oVar.f۱۰۴۰۴b.size();
            for (int i8 = 0; i8 < size2; i8++) {
                ((P) oVar.f۱۰۴۰۴b.get(i8)).q();
            }
        }
        y yVar = this.f۷۱۳۵a;
        if (yVar.f۸۶۵۲e == 0) {
            d();
            return;
        }
        o oVar2 = (o) n.f0(arrayList);
        if (oVar2 != null) {
            int i9 = oVar2.f۱۰۴۰۳a;
        }
        boolean z6 = z3 || !z4;
        Object[] objArr = yVar.f۸۶۴۹b;
        long[] jArr = yVar.f۸۶۴۸a;
        int length = jArr.length - 2;
        long j3 = 255;
        B b4 = this.f۷۱۳۷c;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j4 = jArr[i10];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j4 & j3) < 128) {
                            b4.a(objArr[(i10 << 3) + i12]);
                        }
                        j4 >>= 8;
                        i12++;
                        j3 = 255;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                    j3 = 255;
                } else if (i10 != length) {
                    break;
                    break;
                } else {
                    i10++;
                    j3 = 255;
                }
            }
        }
        int size3 = arrayList.size();
        for (int i13 = 0; i13 < size3; i13++) {
            o oVar3 = (o) arrayList.get(i13);
            b4.j(oVar3.f۱۰۴۱۲j);
            int size4 = oVar3.f۱۰۴۰۴b.size();
            for (int i14 = 0; i14 < size4; i14++) {
                ((P) oVar3.f۱۰۴۰۴b.get(i14)).q();
            }
            c(oVar3.f۱۰۴۱۲j);
        }
        int[] iArr = {0};
        ArrayList arrayList3 = this.f۷۱۳۹e;
        ArrayList arrayList4 = this.f۷۱۳۸d;
        if (z6 && rVar != null) {
            if (!arrayList4.isEmpty()) {
                if (arrayList4.size() > 1) {
                    s.X(arrayList4, new p۰۶۴t.o(rVar, 2));
                }
                if (arrayList4.size() > 0) {
                    o oVar4 = (o) arrayList4.get(0);
                    f(iArr, oVar4);
                    Object objE = yVar.e(oVar4.f۱۰۴۱۲j);
                    j.c(objE);
                    H.h(objE);
                    oVar4.a(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, 1, 0);
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    s.X(arrayList3, new p۰۶۴t.o(rVar, 0));
                }
                if (arrayList3.size() > 0) {
                    o oVar5 = (o) arrayList3.get(0);
                    f(iArr, oVar5);
                    Object objE2 = yVar.e(oVar5.f۱۰۴۱۲j);
                    j.c(objE2);
                    H.h(objE2);
                    oVar5.a(0);
                    throw null;
                }
                Arrays.fill(iArr, 0, 1, 0);
            }
        }
        Object[] objArr2 = b4.f۸۵۴۶b;
        long[] jArr2 = b4.f۸۵۴۵a;
        int length2 = jArr2.length - 2;
        ArrayList arrayList5 = this.f۷۱۴۱g;
        ArrayList arrayList6 = this.f۷۱۴۰f;
        if (length2 >= 0) {
            z5 = z6;
            int i15 = 0;
            while (true) {
                long j5 = jArr2[i15];
                arrayList2 = arrayList3;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8;
                    int i17 = 8 - ((~(i15 - length2)) >>> 31);
                    long j6 = j5;
                    int i18 = 0;
                    while (i18 < i17) {
                        if ((j6 & 255) < 128) {
                            Object obj = objArr2[(i15 << 3) + i18];
                            Object objE3 = yVar.e(obj);
                            j.c(objE3);
                            H.h(objE3);
                            r33.c(obj);
                            throw null;
                        }
                        j6 >>= i16;
                        i18++;
                        i16 = 8;
                    }
                    if (i17 != i16) {
                        break;
                    }
                }
                if (i15 == length2) {
                    break;
                }
                i15++;
                arrayList3 = arrayList2;
            }
        } else {
            arrayList2 = arrayList3;
            z5 = z6;
        }
        int i19 = 1;
        long j7 = 4294967295L;
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 1) {
                s.X(arrayList6, new p۰۶۴t.o(r33, 3));
            }
            int size5 = arrayList6.size();
            int i20 = 0;
            while (i20 < size5) {
                o oVar6 = (o) arrayList6.get(i20);
                Object objE4 = yVar.e(oVar6.f۱۰۴۱۲j);
                j.c(objE4);
                H.h(objE4);
                int iF = f(iArr, oVar6);
                if (!z3) {
                    throw null;
                }
                o oVar7 = (o) n.e0(arrayList);
                long jA = oVar7.a(0);
                oVar6.c((oVar7.f۱۰۴۰۵c ? (int) (jA & j7) : (int) (jA >> 32)) - iF, i3, i4);
                if (z5) {
                    e(oVar6, true);
                    throw null;
                }
                i20++;
                b4 = b4;
                j7 = 4294967295L;
            }
            b3 = b4;
            i19 = 1;
            Arrays.fill(iArr, 0, 1, 0);
        } else {
            b3 = b4;
        }
        if (((arrayList5.isEmpty() ? 1 : 0) ^ i19) != 0) {
            if (arrayList5.size() > i19) {
                s.X(arrayList5, new p۰۶۴t.o(r33, 1));
            }
            int size6 = arrayList5.size();
            int i21 = 0;
            while (i21 < size6) {
                o oVar8 = (o) arrayList5.get(i21);
                Object objE5 = yVar.e(oVar8.f۱۰۴۱۲j);
                j.c(objE5);
                H.h(objE5);
                int iF2 = f(iArr, oVar8);
                if (!z3) {
                    throw null;
                }
                o oVar9 = (o) n.l0(arrayList);
                long jA2 = oVar9.a(0);
                oVar8.c((oVar9.f۱۰۴۰۵c ? (int) (jA2 & 4294967295L) : (int) (jA2 >> 32)) + iF2, i3, i4);
                if (z5) {
                    e(oVar8, true);
                    throw null;
                }
                i21++;
                size6 = size6;
                iArr = iArr;
            }
        }
        Collections.reverse(arrayList6);
        arrayList.addAll(0, arrayList6);
        arrayList.addAll(arrayList5);
        arrayList4.clear();
        arrayList2.clear();
        arrayList6.clear();
        arrayList5.clear();
        b3.b();
    }

    public final void c(Object obj) {
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[LOOP:0: B:7:0x0011->B:18:0x0048, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b A[EDGE_INSN: B:23:0x004b->B:19:0x004b BREAK  A[LOOP:0: B:7:0x0011->B:18:0x0048], SYNTHETIC] */
    public final void d() {
        y yVar = this.f۷۱۳۵a;
        if (yVar.f۸۶۵۲e != 0) {
            Object[] objArr = yVar.f۸۶۵۰c;
            long[] jArr = yVar.f۸۶۴۸a;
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
                                H.h(objArr[(i3 << 3) + i5]);
                                throw null;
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
            yVar.a();
        }
        this.f۷۱۳۶b = C۰۸۰۴g.f۱۰۹۵۰b;
    }

    public final void e(o oVar, boolean z3) {
        Object objE = this.f۷۱۳۵a.e(oVar.f۱۰۴۱۲j);
        j.c(objE);
        H.h(objE);
        throw null;
    }
}
