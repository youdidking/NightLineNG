package p۰۵۸r;

import N0.b;
import N0.e;
import N0.k;
import p۰۳۸l.H;

/* JADX INFO: renamed from: r.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۴۹i implements InterfaceC۰۷۴۸h, InterfaceC۰۷۵۰j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۱۰۲۴۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۱۰۲۴۲b;

    public C۰۷۴۹i(float f3) {
        this.f۱۰۲۴۱a = f3;
        this.f۱۰۲۴۲b = f3;
    }

    @Override // p۰۵۸r.InterfaceC۰۷۴۸h, p۰۵۸r.InterfaceC۰۷۵۰j
    public final float a() {
        return this.f۱۰۲۴۲b;
    }

    @Override // p۰۵۸r.InterfaceC۰۷۴۸h
    public final void b(b bVar, int i3, int[] iArr, k kVar, int[] iArr2) {
        int i4;
        int iMin;
        if (iArr.length == 0) {
            return;
        }
        int iL = bVar.l(this.f۱۰۲۴۱a);
        boolean z3 = kVar == k.f۴۶۰۸i;
        C۰۷۴۴d r10 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
        if (z3) {
            i4 = 0;
            iMin = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i5 = iArr[length];
                int iMin2 = Math.min(i4, i3 - i5);
                iArr2[length] = iMin2;
                iMin = Math.min(iL, (i3 - iMin2) - i5);
                i4 = iArr2[length] + i5 + iMin;
            }
        } else {
            int length2 = iArr.length;
            int i6 = 0;
            i4 = 0;
            iMin = 0;
            int i7 = 0;
            while (i6 < length2) {
                int i8 = iArr[i6];
                int iMin3 = Math.min(i4, i3 - i8);
                iArr2[i7] = iMin3;
                int iMin4 = Math.min(iL, (i3 - iMin3) - i8);
                int i9 = iArr2[i7] + i8 + iMin4;
                i6++;
                i7++;
                iMin = iMin4;
                i4 = i9;
            }
        }
        int i10 = i4 - iMin;
        if (i10 < i3) {
            int iRound = Math.round((1 + (kVar != k.f۴۶۰۷h ? (-1.0f) * (-1) : -1.0f)) * ((i3 - i10) / 2.0f));
            int length3 = iArr2.length;
            for (int i11 = 0; i11 < length3; i11++) {
                iArr2[i11] = iArr2[i11] + iRound;
            }
        }
    }

    @Override // p۰۵۸r.InterfaceC۰۷۵۰j
    public final void c(b bVar, int i3, int[] iArr, int[] iArr2) {
        b(bVar, i3, iArr, k.f۴۶۰۷h, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۷۴۹i)) {
            return false;
        }
        if (!e.a(this.f۱۰۲۴۱a, ((C۰۷۴۹i) obj).f۱۰۲۴۱a)) {
            return false;
        }
        Object obj2 = C۰۷۵۱k.f۱۰۲۴۳i;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C۰۷۵۱k.f۱۰۲۴۳i.hashCode() + H.c(Float.hashCode(this.f۱۰۲۴۱a) * 31, 31, true);
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) e.b(this.f۱۰۲۴۱a)) + ", " + C۰۷۵۱k.f۱۰۲۴۳i + ')';
    }
}
