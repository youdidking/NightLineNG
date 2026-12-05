package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C۰۴۶۹g implements Iterable, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۴۶۹g f۷۳۵۱j = new C۰۴۶۹g(AbstractC۰۴۸۴w.f۷۴۱۵b);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۴۶۷e f۷۳۵۲k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۳۵۳h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f۷۳۵۴i;

    static {
        f۷۳۵۲k = AbstractC۰۴۶۵c.a() ? new C۰۴۶۷e(1) : new C۰۴۶۷e(0);
    }

    public C۰۴۶۹g(byte[] bArr) {
        bArr.getClass();
        this.f۷۳۵۴i = bArr;
    }

    public static int c(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) >= 0) {
            return i6;
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(A.k.e(i3, "Beginning index: ", " < 0"));
        }
        if (i4 < i3) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "Beginning index larger than ending index: ", ", ", i4));
        }
        throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i4, "End index: ", " >= ", i5));
    }

    public static C۰۴۶۹g g(byte[] bArr, int i3, int i4) {
        c(i3, i3 + i4, bArr.length);
        return new C۰۴۶۹g(f۷۳۵۲k.a(bArr, i3, i4));
    }

    public byte b(int i3) {
        return this.f۷۳۵۴i[i3];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C۰۴۶۹g) || size() != ((C۰۴۶۹g) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C۰۴۶۹g)) {
            return obj.equals(this);
        }
        C۰۴۶۹g r8 = (C۰۴۶۹g) obj;
        int i3 = this.f۷۳۵۳h;
        int i4 = r8.f۷۳۵۳h;
        if (i3 != 0 && i4 != 0 && i3 != i4) {
            return false;
        }
        int size = size();
        if (size > r8.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > r8.size()) {
            StringBuilder sbL = A.k.l(size, "Ran off end of other: 0, ", ", ");
            sbL.append(r8.size());
            throw new IllegalArgumentException(sbL.toString());
        }
        int iJ = j() + size;
        int iJ2 = j();
        int iJ3 = r8.j();
        while (iJ2 < iJ) {
            if (this.f۷۳۵۴i[iJ2] != r8.f۷۳۵۴i[iJ3]) {
                return false;
            }
            iJ2++;
            iJ3++;
        }
        return true;
    }

    public final int hashCode() {
        int i3 = this.f۷۳۵۳h;
        if (i3 == 0) {
            int size = size();
            int iJ = j();
            int i4 = size;
            for (int i5 = iJ; i5 < iJ + size; i5++) {
                i4 = (i4 * 31) + this.f۷۳۵۴i[i5];
            }
            i3 = i4 == 0 ? 1 : i4;
            this.f۷۳۵۳h = i3;
        }
        return i3;
    }

    public void i(int i3, byte[] bArr) {
        System.arraycopy(this.f۷۳۵۴i, 0, bArr, 0, i3);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C۰۴۶۶d(this);
    }

    public int j() {
        return 0;
    }

    public byte k(int i3) {
        return this.f۷۳۵۴i[i3];
    }

    public int size() {
        return this.f۷۳۵۴i.length;
    }

    public final String toString() {
        C۰۴۶۹g r3;
        String string;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            string = c0.c(this);
        } else {
            StringBuilder sb = new StringBuilder();
            int iC = c(0, 47, size());
            if (iC == 0) {
                r3 = f۷۳۵۱j;
            } else {
                r3 = new C۰۴۶۸f(this.f۷۳۵۴i, j(), iC);
            }
            sb.append(c0.c(r3));
            sb.append("...");
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return A.k.k(sb2, string, "\">");
    }
}
