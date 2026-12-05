package p۰۷۱u2;

import p۰۴۵m2.j;
import p۰۶۷t2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends m {
    public static boolean o(String str, String str2, boolean z3) {
        j.f(str, "<this>");
        j.f(str2, "suffix");
        return !z3 ? str.endsWith(str2) : q(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    public static boolean p(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final boolean q(int i3, int i4, int i5, String str, String str2, boolean z3) {
        j.f(str, "<this>");
        j.f(str2, "other");
        return !z3 ? str.regionMatches(i3, str2, i4, i5) : str.regionMatches(z3, i3, str2, i4, i5);
    }

    public static String r(int i3, String str) {
        j.f(str, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i3 + '.').toString());
        }
        if (i3 == 0) {
            return "";
        }
        int i4 = 1;
        if (i3 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                cArr[i5] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i3);
        if (1 <= i3) {
            while (true) {
                sb.append((CharSequence) str);
                if (i4 == i3) {
                    break;
                }
                i4++;
            }
        }
        String string = sb.toString();
        j.c(string);
        return string;
    }

    public static String s(String str, char c3, char c4) {
        j.f(str, "<this>");
        String strReplace = str.replace(c3, c4);
        j.e(strReplace, "replace(...)");
        return strReplace;
    }

    public static String t(String str, String str2, String str3) {
        j.f(str, "<this>");
        j.f(str2, "oldValue");
        j.f(str3, "newValue");
        int iD = g.D(0, str, str2, false);
        if (iD < 0) {
            return str;
        }
        int length = str2.length();
        int i3 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i4 = 0;
        do {
            sb.append((CharSequence) str, i4, iD);
            sb.append(str3);
            i4 = iD + length;
            if (iD >= str.length()) {
                break;
            }
            iD = g.D(iD + i3, str, str2, false);
        } while (iD > 0);
        sb.append((CharSequence) str, i4, str.length());
        String string = sb.toString();
        j.e(string, "toString(...)");
        return string;
    }

    public static boolean u(String str, String str2, boolean z3) {
        j.f(str, "<this>");
        j.f(str2, "prefix");
        return !z3 ? str.startsWith(str2) : q(0, 0, str2.length(), str, str2, z3);
    }

    public static Integer v(int i3, String str) {
        boolean z3;
        int i4;
        int i5;
        j.f(str, "<this>");
        i.b(i3);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i6 = 0;
        char cCharAt = str.charAt(0);
        int i7 = -2147483647;
        if (j.g(cCharAt, 48) < 0) {
            i4 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z3 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i7 = Integer.MIN_VALUE;
                z3 = true;
            }
        } else {
            z3 = false;
            i4 = 0;
        }
        int i8 = -59652323;
        while (i4 < length) {
            int iDigit = Character.digit((int) str.charAt(i4), i3);
            if (iDigit < 0) {
                return null;
            }
            if ((i6 < i8 && (i8 != -59652323 || i6 < (i8 = i7 / i3))) || (i5 = i6 * i3) < i7 + iDigit) {
                return null;
            }
            i6 = i5 - iDigit;
            i4++;
        }
        return z3 ? Integer.valueOf(i6) : Integer.valueOf(-i6);
    }

    public static Integer w(String str) {
        j.f(str, "<this>");
        return v(10, str);
    }

    public static Long x(String str) {
        boolean z3;
        j.f(str, "<this>");
        i.b(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        long j3 = -9223372036854775807L;
        if (j.g(cCharAt, 48) < 0) {
            z3 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z3 = false;
                i3 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j3 = Long.MIN_VALUE;
                i3 = 1;
            }
        } else {
            z3 = false;
        }
        long j4 = -256204778801521550L;
        long j5 = 0;
        long j6 = -256204778801521550L;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j5 < j6) {
                if (j6 != j4) {
                    return null;
                }
                j6 = j3 / ((long) 10);
                if (j5 < j6) {
                    return null;
                }
            }
            long j7 = j5 * ((long) 10);
            long j8 = iDigit;
            if (j7 < j3 + j8) {
                return null;
            }
            j5 = j7 - j8;
            i3++;
            j4 = -256204778801521550L;
        }
        return z3 ? Long.valueOf(j5) : Long.valueOf(-j5);
    }
}
