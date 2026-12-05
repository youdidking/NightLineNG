package p۰۱۹f2;

import Z1.AbstractC۰۴۴۰f;
import java.io.Serializable;
import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC۰۴۴۰f implements a, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Enum[] f۸۰۹۲h;

    public b(Enum[] enumArr) {
        j.f(enumArr, "entries");
        this.f۸۰۹۲h = enumArr;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        return this.f۸۰۹۲h.length;
    }

    @Override // Z1.AbstractC۰۴۳۵a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        j.f(r5, "element");
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.f۸۰۹۲h;
        j.f(enumArr, "<this>");
        return ((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r5;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        Enum[] enumArr = this.f۸۰۹۲h;
        int length = enumArr.length;
        if (i3 < 0 || i3 >= length) {
            throw new IndexOutOfBoundsException(H.d(i3, "index: ", ", size: ", length));
        }
        return enumArr[i3];
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        j.f(r5, "element");
        int iOrdinal = r5.ordinal();
        Enum[] enumArr = this.f۸۰۹۲h;
        j.f(enumArr, "<this>");
        if (((iOrdinal < 0 || iOrdinal >= enumArr.length) ? null : enumArr[iOrdinal]) == r5) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // Z1.AbstractC۰۴۴۰f, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        j.f(r3, "element");
        return indexOf(r3);
    }
}
