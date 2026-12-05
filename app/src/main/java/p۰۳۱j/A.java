package p۰۳۱j;

import N.c;
import java.util.Collection;
import java.util.Iterator;
import p۰۴۵m2.j;
import p۰۴۹n2.e;

/* JADX INFO: loaded from: classes.dex */
public final class A extends F implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ B f۸۵۴۴i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(B b3) {
        super(b3);
        this.f۸۵۴۴i = b3;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f۸۵۴۴i.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        j.f(collection, "elements");
        B b3 = this.f۸۵۴۴i;
        b3.getClass();
        int i3 = b3.f۸۵۴۸d;
        for (Object obj : collection) {
            b3.f۸۵۴۶b[b3.d(obj)] = obj;
        }
        return i3 != b3.f۸۵۴۸d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f۸۵۴۴i.b();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f۸۵۴۴i);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f۸۵۴۴i.j(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iHashCode;
        int iNumberOfTrailingZeros;
        j.f(collection, "elements");
        B b3 = this.f۸۵۴۴i;
        int i3 = b3.f۸۵۴۸d;
        Iterator it = collection.iterator();
        while (true) {
            int i4 = 1;
            int i5 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                b3.getClass();
                iHashCode = next.hashCode();
            } else {
                iHashCode = 0;
            }
            int i6 = iHashCode * (-862048943);
            int i7 = i6 ^ (i6 << 16);
            int i8 = i7 & 127;
            int i9 = b3.f۸۵۴۷c;
            int i10 = (i7 >>> 7) & i9;
            while (true) {
                long[] jArr = b3.f۸۵۴۵a;
                int i11 = i10 >> 3;
                int i12 = (i10 & 7) << 3;
                int i13 = i5;
                long j3 = (((-i12) >> 63) & (jArr[i11 + i4] << (64 - i12))) | (jArr[i11] >>> i12);
                long j4 = (((long) i8) * 72340172838076673L) ^ j3;
                for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i10) & i9;
                    if (j.a(b3.f۸۵۴۶b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                }
                if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i5 = i13 + 8;
                i10 = (i10 + i5) & i9;
                i4 = 1;
            }
            if (iNumberOfTrailingZeros >= 0) {
                b3.k(iNumberOfTrailingZeros);
            }
        }
        return i3 != b3.f۸۵۴۸d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        j.f(collection, "elements");
        B b3 = this.f۸۵۴۴i;
        long[] jArr = b3.f۸۵۴۵a;
        int length = jArr.length - 2;
        boolean z3 = false;
        if (length >= 0) {
            int i3 = 0;
            boolean z4 = false;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            int i6 = (i3 << 3) + i5;
                            if (!collection.contains(b3.f۸۵۴۶b[i6])) {
                                b3.k(i6);
                                z4 = true;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        return z4;
                    }
                }
                if (i3 != length) {
                    i3++;
                } else {
                    z3 = z4;
                }
            }
        }
        return z3;
    }
}
