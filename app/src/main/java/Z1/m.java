package Z1;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends Y0.d {
    public static List V(Object[] objArr) {
        p۰۴۵m2.j.f(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        p۰۴۵m2.j.e(listAsList, "asList(...)");
        return listAsList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    public static boolean W(char[] cArr, char c3) {
        int length = cArr.length;
        int i3 = 0;
        while (i3 < length) {
            if (c3 == cArr[i3]) {
                if (i3 >= 0) {
                    return true;
                }
                return false;
            }
            i3++;
        }
        i3 = -1;
        if (i3 >= 0) {
            return true;
        }
        return false;
    }

    public static void X(int i3, int i4, int i5, byte[] bArr, byte[] bArr2) {
        p۰۴۵m2.j.f(bArr, "<this>");
        p۰۴۵m2.j.f(bArr2, "destination");
        System.arraycopy(bArr, i4, bArr2, i3, i5 - i4);
    }

    public static void Y(char[] cArr, char[] cArr2, int i3, int i4, int i5) {
        p۰۴۵m2.j.f(cArr, "<this>");
        p۰۴۵m2.j.f(cArr2, "destination");
        System.arraycopy(cArr, i4, cArr2, i3, i5 - i4);
    }

    public static void Z(int[] iArr, int[] iArr2, int i3, int i4, int i5) {
        p۰۴۵m2.j.f(iArr, "<this>");
        p۰۴۵m2.j.f(iArr2, "destination");
        System.arraycopy(iArr, i4, iArr2, i3, i5 - i4);
    }

    public static void a0(Object[] objArr, Object[] objArr2, int i3, int i4, int i5) {
        p۰۴۵m2.j.f(objArr, "<this>");
        p۰۴۵m2.j.f(objArr2, "destination");
        System.arraycopy(objArr, i4, objArr2, i3, i5 - i4);
    }

    public static /* synthetic */ void b0(int[] iArr, int[] iArr2, int i3, int i4, int i5) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = iArr.length;
        }
        Z(iArr, iArr2, i3, 0, i4);
    }

    public static /* synthetic */ void c0(Object[] objArr, Object[] objArr2, int i3, int i4, int i5) {
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        a0(objArr, objArr2, 0, i3, i4);
    }

    public static byte[] d0(byte[] bArr, int i3, int i4) {
        p۰۴۵m2.j.f(bArr, "<this>");
        Y0.d.o(i4, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i4);
        p۰۴۵m2.j.e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] e0(Object[] objArr, int i3, int i4) {
        p۰۴۵m2.j.f(objArr, "<this>");
        Y0.d.o(i4, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i3, i4);
        p۰۴۵m2.j.e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static void f0(Object[] objArr, int i3, int i4) {
        p۰۴۵m2.j.f(objArr, "<this>");
        Arrays.fill(objArr, i3, i4, (Object) null);
    }

    public static void g0(long[] jArr) {
        int length = jArr.length;
        p۰۴۵m2.j.f(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static int h0(Object[] objArr, Object obj) {
        p۰۴۵m2.j.f(objArr, "<this>");
        int i3 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i3 < length) {
                if (objArr[i3] == null) {
                    return i3;
                }
                i3++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i3 < length2) {
            if (obj.equals(objArr[i3])) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public static String i0(byte[] bArr, String str, String str2, String str3, p۰۴۱l2.c cVar, int i3) {
        if ((i3 & 2) != 0) {
            str2 = "";
        }
        if ((i3 & 4) != 0) {
            str3 = "";
        }
        if ((i3 & 32) != 0) {
            cVar = null;
        }
        p۰۴۵m2.j.f(bArr, "<this>");
        p۰۴۵m2.j.f(str2, "prefix");
        p۰۴۵m2.j.f(str3, "postfix");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i4 = 0;
        for (byte b3 : bArr) {
            i4++;
            if (i4 > 1) {
                sb.append((CharSequence) str);
            }
            sb.append(cVar != null ? (CharSequence) cVar.i(Byte.valueOf(b3)) : String.valueOf((int) b3));
        }
        sb.append((CharSequence) str3);
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static byte[] j0(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        p۰۴۵m2.j.c(bArrCopyOf);
        return bArrCopyOf;
    }

    public static char k0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final void l0(Object[] objArr, AbstractSet abstractSet) {
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    public static List m0(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new k(objArr, false)) : X.d.F(objArr[0]);
        }
        return w.f۶۸۷۷h;
    }
}
