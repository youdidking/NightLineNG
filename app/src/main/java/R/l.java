package R;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterable, p۰۴۹n2.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final l f۶۳۱۱l = new l(0, 0, 0, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f۶۳۱۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f۶۳۱۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۶۳۱۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f۶۳۱۵k;

    public l(long j3, long j4, int i3, int[] iArr) {
        this.f۶۳۱۲h = j3;
        this.f۶۳۱۳i = j4;
        this.f۶۳۱۴j = i3;
        this.f۶۳۱۵k = iArr;
    }

    public final l b(l lVar) {
        l lVarC;
        int[] iArr;
        l lVar2 = f۶۳۱۱l;
        if (lVar == lVar2) {
            return this;
        }
        if (this == lVar2) {
            return lVar2;
        }
        int i3 = lVar.f۶۳۱۴j;
        int[] iArr2 = lVar.f۶۳۱۵k;
        long j3 = lVar.f۶۳۱۳i;
        long j4 = lVar.f۶۳۱۲h;
        int i4 = this.f۶۳۱۴j;
        if (i3 == i4 && iArr2 == (iArr = this.f۶۳۱۵k)) {
            return new l(this.f۶۳۱۲h & (~j4), this.f۶۳۱۳i & (~j3), i4, iArr);
        }
        if (iArr2 != null) {
            lVarC = this;
            for (int i5 : iArr2) {
                lVarC = lVarC.c(i5);
            }
        } else {
            lVarC = this;
        }
        int i6 = lVar.f۶۳۱۴j;
        if (j3 != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                if (((1 << i7) & j3) != 0) {
                    lVarC = lVarC.c(i7 + i6);
                }
            }
        }
        if (j4 != 0) {
            for (int i8 = 0; i8 < 64; i8++) {
                if (((1 << i8) & j4) != 0) {
                    lVarC = lVarC.c(i8 + 64 + i6);
                }
            }
        }
        return lVarC;
    }

    public final l c(int i3) {
        int[] iArr;
        int iB;
        int i4 = this.f۶۳۱۴j;
        int i5 = i3 - i4;
        if (i5 >= 0 && i5 < 64) {
            long j3 = 1 << i5;
            long j4 = this.f۶۳۱۳i;
            if ((j4 & j3) != 0) {
                return new l(this.f۶۳۱۲h, j4 & (~j3), i4, this.f۶۳۱۵k);
            }
        } else if (i5 >= 64 && i5 < 128) {
            long j5 = 1 << (i5 - 64);
            long j6 = this.f۶۳۱۲h;
            if ((j6 & j5) != 0) {
                return new l(j6 & (~j5), this.f۶۳۱۳i, i4, this.f۶۳۱۵k);
            }
        } else if (i5 < 0 && (iArr = this.f۶۳۱۵k) != null && (iB = s.b(iArr, i3)) >= 0) {
            int length = iArr.length;
            int i6 = length - 1;
            if (i6 == 0) {
                return new l(this.f۶۳۱۲h, this.f۶۳۱۳i, this.f۶۳۱۴j, null);
            }
            int[] iArr2 = new int[i6];
            if (iB > 0) {
                Z1.m.Z(iArr, iArr2, 0, 0, iB);
            }
            if (iB < i6) {
                Z1.m.Z(iArr, iArr2, iB, iB + 1, length);
            }
            return new l(this.f۶۳۱۲h, this.f۶۳۱۳i, this.f۶۳۱۴j, iArr2);
        }
        return this;
    }

    public final boolean g(int i3) {
        int[] iArr;
        int i4 = i3 - this.f۶۳۱۴j;
        if (i4 >= 0 && i4 < 64) {
            return ((1 << i4) & this.f۶۳۱۳i) != 0;
        }
        if (i4 >= 64 && i4 < 128) {
            return ((1 << (i4 - 64)) & this.f۶۳۱۲h) != 0;
        }
        if (i4 <= 0 && (iArr = this.f۶۳۱۵k) != null) {
            return s.b(iArr, i3) >= 0;
        }
        return false;
    }

    public final l i(l lVar) {
        l lVarJ;
        int[] iArr;
        l lVarJ2 = lVar;
        l lVar2 = f۶۳۱۱l;
        if (lVarJ2 == lVar2) {
            return this;
        }
        if (this == lVar2) {
            return lVarJ2;
        }
        int i3 = lVarJ2.f۶۳۱۴j;
        long j3 = this.f۶۳۱۳i;
        long j4 = this.f۶۳۱۲h;
        int[] iArr2 = lVarJ2.f۶۳۱۵k;
        long j5 = lVarJ2.f۶۳۱۳i;
        long j6 = lVarJ2.f۶۳۱۲h;
        int i4 = this.f۶۳۱۴j;
        if (i3 == i4 && iArr2 == (iArr = this.f۶۳۱۵k)) {
            return new l(j4 | j6, j3 | j5, i4, iArr);
        }
        int[] iArr3 = this.f۶۳۱۵k;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i5 : iArr3) {
                    lVarJ2 = lVarJ2.j(i5);
                }
            }
            int i6 = this.f۶۳۱۴j;
            if (j3 != 0) {
                for (int i7 = 0; i7 < 64; i7++) {
                    if (((1 << i7) & j3) != 0) {
                        lVarJ2 = lVarJ2.j(i7 + i6);
                    }
                }
            }
            if (j4 == 0) {
                return lVarJ2;
            }
            for (int i8 = 0; i8 < 64; i8++) {
                if (((1 << i8) & j4) != 0) {
                    lVarJ2 = lVarJ2.j(i8 + 64 + i6);
                }
            }
            return lVarJ2;
        }
        if (iArr2 != null) {
            lVarJ = this;
            for (int i9 : iArr2) {
                lVarJ = lVarJ.j(i9);
            }
        } else {
            lVarJ = this;
        }
        int i10 = lVarJ2.f۶۳۱۴j;
        if (j5 != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                if (((1 << i11) & j5) != 0) {
                    lVarJ = lVarJ.j(i11 + i10);
                }
            }
        }
        if (j6 != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if (((1 << i12) & j6) != 0) {
                    lVarJ = lVarJ.j(i12 + 64 + i10);
                }
            }
        }
        return lVarJ;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return p۰۶۷t2.i.h(new k(this, null));
    }

    public final l j(int i3) {
        long j3;
        int i4;
        int i5 = this.f۶۳۱۴j;
        int i6 = i3 - i5;
        long j4 = this.f۶۳۱۳i;
        if (i6 < 0 || i6 >= 64) {
            long j5 = this.f۶۳۱۲h;
            if (i6 < 64 || i6 >= 128) {
                int[] iArrY0 = this.f۶۳۱۵k;
                if (i6 < 128) {
                    if (iArrY0 == null) {
                        return new l(j5, j4, i5, new int[]{i3});
                    }
                    int iB = s.b(iArrY0, i3);
                    if (iB < 0) {
                        int i7 = -(iB + 1);
                        int length = iArrY0.length;
                        int[] iArr = new int[length + 1];
                        Z1.m.Z(iArrY0, iArr, 0, 0, i7);
                        Z1.m.Z(iArrY0, iArr, i7 + 1, i7, length);
                        iArr[i7] = i3;
                        return new l(this.f۶۳۱۲h, this.f۶۳۱۳i, this.f۶۳۱۴j, iArr);
                    }
                } else if (!g(i3)) {
                    int i8 = ((i3 + 1) / 64) * 64;
                    int i9 = this.f۶۳۱۴j;
                    ArrayList arrayList = null;
                    long j6 = j5;
                    while (true) {
                        if (i9 >= i8) {
                            j3 = j4;
                            i4 = i9;
                            break;
                        }
                        if (j4 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArrY0 != null) {
                                    for (int i10 : iArrY0) {
                                        arrayList.add(Integer.valueOf(i10));
                                    }
                                }
                            }
                            for (int i11 = 0; i11 < 64; i11++) {
                                if (((1 << i11) & j4) != 0) {
                                    arrayList.add(Integer.valueOf(i11 + i9));
                                }
                            }
                        }
                        if (j6 == 0) {
                            i4 = i8;
                            j3 = 0;
                            break;
                        }
                        i9 += 64;
                        j4 = j6;
                        j6 = 0;
                    }
                    if (arrayList != null) {
                        iArrY0 = Z1.n.y0(arrayList);
                    }
                    return new l(j6, j3, i4, iArrY0).j(i3);
                }
            } else {
                long j7 = 1 << (i6 - 64);
                if ((j5 & j7) == 0) {
                    return new l(j5 | j7, j4, i5, this.f۶۳۱۵k);
                }
            }
        } else {
            long j8 = 1 << i6;
            if ((j4 & j8) == 0) {
                return new l(this.f۶۳۱۲h, j4 | j8, i5, this.f۶۳۱۵k);
            }
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequenceValueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(Z1.p.W(this));
        Iterator it = iterator();
        while (true) {
            p۰۶۷t2.g gVar = (p۰۶۷t2.g) it;
            if (!gVar.hasNext()) {
                break;
            }
            arrayList.add(String.valueOf(((Number) gVar.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = arrayList.get(i4);
            i3++;
            if (i3 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                charSequenceValueOf = (CharSequence) obj;
            } else {
                if (obj instanceof Character) {
                    sb2.append(((Character) obj).charValue());
                } else {
                    charSequenceValueOf = String.valueOf(obj);
                }
            }
            sb2.append(charSequenceValueOf);
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
