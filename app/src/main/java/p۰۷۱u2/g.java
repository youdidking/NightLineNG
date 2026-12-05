package p۰۷۱u2;

import A.k;
import Z1.A;
import Z1.m;
import Z1.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p۰۴۵m2.j;
import p۰۶۰r2.d;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۷t2.e;
import p۰۶۷t2.h;
import p۰۶۷t2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends n {
    public static boolean A(CharSequence charSequence, char c3) {
        j.f(charSequence, "<this>");
        return charSequence.length() > 0 && i.d(charSequence.charAt(C(charSequence)), c3, false);
    }

    public static boolean B(CharSequence charSequence, String str) {
        j.f(charSequence, "<this>");
        return charSequence instanceof String ? n.o((String) charSequence, str, false) : M(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static final int C(CharSequence charSequence) {
        j.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int D(int i3, CharSequence charSequence, String str, boolean z3) {
        j.f(charSequence, "<this>");
        j.f(str, "string");
        if (!z3 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i3);
        }
        int length = charSequence.length();
        if (i3 < 0) {
            i3 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        d dVar = new d(i3, length, 1);
        boolean z4 = charSequence instanceof String;
        int i4 = dVar.f۱۰۳۰۳j;
        int i5 = dVar.f۱۰۳۰۲i;
        int i6 = dVar.f۱۰۳۰۱h;
        if (!z4 || !(str instanceof String)) {
            if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
                while (!M(str, 0, charSequence, i6, str.length(), z3)) {
                    if (i6 != i5) {
                        i6 += i4;
                    }
                }
                return i6;
            }
            return -1;
        }
        if ((i4 > 0 && i6 <= i5) || (i4 < 0 && i5 <= i6)) {
            while (!n.q(0, i6, str.length(), str, (String) charSequence, z3)) {
                if (i6 != i5) {
                    i6 += i4;
                }
            }
            return i6;
        }
        return -1;
    }

    public static int E(CharSequence charSequence, char c3, int i3, boolean z3, int i4) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z3 = false;
        }
        j.f(charSequence, "<this>");
        return (z3 || !(charSequence instanceof String)) ? G(charSequence, new char[]{c3}, i3, z3) : ((String) charSequence).indexOf(c3, i3);
    }

    public static /* synthetic */ int F(CharSequence charSequence, String str, int i3, boolean z3, int i4) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z3 = false;
        }
        return D(i3, charSequence, str, z3);
    }

    public static final int G(CharSequence charSequence, char[] cArr, int i3, boolean z3) {
        j.f(charSequence, "<this>");
        if (!z3 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(m.k0(cArr), i3);
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int iC = C(charSequence);
        if (i3 > iC) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i3);
            for (char c3 : cArr) {
                if (i.d(c3, cCharAt, z3)) {
                    return i3;
                }
            }
            if (i3 == iC) {
                return -1;
            }
            i3++;
        }
    }

    public static boolean H(CharSequence charSequence) {
        j.f(charSequence, "<this>");
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (!i.g(charSequence.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    public static int I(CharSequence charSequence, char c3) {
        int iC = C(charSequence);
        j.f(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c3, iC);
        }
        char[] cArr = {c3};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(m.k0(cArr), iC);
        }
        int iC2 = C(charSequence);
        if (iC > iC2) {
            iC = iC2;
        }
        while (-1 < iC) {
            if (i.d(cArr[0], charSequence.charAt(iC), false)) {
                return iC;
            }
            iC--;
        }
        return -1;
    }

    public static e J(CharSequence charSequence) {
        j.f(charSequence, "<this>");
        return new e(L(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0), new C۰۷۶۶a(12, charSequence), 2);
    }

    public static List K(CharSequence charSequence) {
        j.f(charSequence, "<this>");
        return h.p(J(charSequence));
    }

    public static c L(CharSequence charSequence, String[] strArr, boolean z3, int i3) {
        Q(i3);
        return new c(charSequence, 0, i3, new o(1, m.V(strArr), z3));
    }

    public static final boolean M(CharSequence charSequence, int i3, CharSequence charSequence2, int i4, int i5, boolean z3) {
        j.f(charSequence, "<this>");
        j.f(charSequence2, "other");
        if (i4 < 0 || i3 < 0 || i3 > charSequence.length() - i5 || i4 > charSequence2.length() - i5) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (!i.d(charSequence.charAt(i3 + i6), charSequence2.charAt(i4 + i6), z3)) {
                return false;
            }
        }
        return true;
    }

    public static String N(String str, String str2) {
        j.f(str, "<this>");
        j.f(str2, "prefix");
        if (!U(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String O(String str, String str2) {
        j.f(str, "<this>");
        if (!B(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String P(String str) {
        if (str.length() < "]".length() + "[".length() || !U(str, "[") || !B(str, "]")) {
            return str;
        }
        String strSubstring = str.substring("[".length(), str.length() - "]".length());
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void Q(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(k.d(i3, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List R(int i3, CharSequence charSequence, String str, boolean z3) {
        Q(i3);
        int length = 0;
        int iD = D(0, charSequence, str, z3);
        if (iD == -1 || i3 == 1) {
            return X.d.F(charSequence.toString());
        }
        boolean z4 = i3 > 0;
        int i4 = 10;
        if (z4 && i3 <= 10) {
            i4 = i3;
        }
        ArrayList arrayList = new ArrayList(i4);
        do {
            arrayList.add(charSequence.subSequence(length, iD).toString());
            length = str.length() + iD;
            if (z4 && arrayList.size() == i3 - 1) {
                break;
            }
            iD = D(length, charSequence, str, z3);
        } while (iD != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List S(CharSequence charSequence, char[] cArr, int i3, int i4) {
        boolean z3 = false;
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        j.f(charSequence, "<this>");
        if (cArr.length == 1) {
            return R(i3, charSequence, String.valueOf(cArr[0]), false);
        }
        Q(i3);
        c cVar = new c(charSequence, 0, i3, new o(0, cArr, z3));
        ArrayList arrayList = new ArrayList(p.W(new A(1, cVar)));
        Iterator it = cVar.iterator();
        while (it.hasNext()) {
            arrayList.add(W(charSequence, (d) it.next()));
        }
        return arrayList;
    }

    public static List T(String str, String[] strArr) {
        j.f(str, "<this>");
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return R(0, str, str2, false);
            }
        }
        c cVarL = L(str, strArr, false, 0);
        ArrayList arrayList = new ArrayList(p.W(new A(1, cVarL)));
        Iterator it = cVarL.iterator();
        while (it.hasNext()) {
            arrayList.add(W(str, (d) it.next()));
        }
        return arrayList;
    }

    public static boolean U(CharSequence charSequence, String str) {
        j.f(charSequence, "<this>");
        j.f(str, "prefix");
        return charSequence instanceof String ? n.u((String) charSequence, str, false) : M(charSequence, 0, str, 0, str.length(), false);
    }

    public static boolean V(String str, char c3) {
        j.f(str, "<this>");
        return str.length() > 0 && i.d(str.charAt(0), c3, false);
    }

    public static final String W(CharSequence charSequence, d dVar) {
        j.f(charSequence, "<this>");
        j.f(dVar, "range");
        return charSequence.subSequence(dVar.f۱۰۳۰۱h, dVar.f۱۰۳۰۲i + 1).toString();
    }

    public static String X(String str, char c3, String str2) {
        j.f(str, "<this>");
        j.f(str2, "missingDelimiterValue");
        int iE = E(str, c3, 0, false, 6);
        if (iE == -1) {
            return str2;
        }
        String strSubstring = str.substring(iE + 1, str.length());
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String Y(String str, String str2, String str3) {
        j.f(str, "<this>");
        j.f(str2, "delimiter");
        j.f(str3, "missingDelimiterValue");
        int iF = F(str, str2, 0, false, 6);
        if (iF == -1) {
            return str3;
        }
        String strSubstring = str.substring(str2.length() + iF, str.length());
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String Z(String str, char c3, String str2) {
        j.f(str, "<this>");
        j.f(str2, "missingDelimiterValue");
        int I3 = I(str, c3);
        if (I3 == -1) {
            return str2;
        }
        String strSubstring = str.substring(I3 + 1, str.length());
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String a0(String str, String str2, String str3) {
        j.f(str, "<this>");
        j.f(str3, "missingDelimiterValue");
        int iF = F(str, str2, 0, false, 6);
        if (iF == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iF);
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String b0(String str, char c3) {
        j.f(str, "<this>");
        j.f(str, "missingDelimiterValue");
        int iE = E(str, c3, 0, false, 6);
        if (iE == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iE);
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String c0(int i3, String str) {
        if (i3 < 0) {
            throw new IllegalArgumentException(k.e(i3, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i3 > length) {
            i3 = length;
        }
        String strSubstring = str.substring(0, i3);
        j.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence d0(CharSequence charSequence) {
        j.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i3 = 0;
        boolean z3 = false;
        while (i3 <= length) {
            boolean zG = i.g(charSequence.charAt(!z3 ? i3 : length));
            if (z3) {
                if (!zG) {
                    break;
                }
                length--;
            } else if (zG) {
                i3++;
            } else {
                z3 = true;
            }
        }
        return charSequence.subSequence(i3, length + 1);
    }

    public static String e0(String str, char... cArr) {
        j.f(str, "<this>");
        int length = str.length() - 1;
        int i3 = 0;
        boolean z3 = false;
        while (i3 <= length) {
            boolean zW = m.W(cArr, str.charAt(!z3 ? i3 : length));
            if (z3) {
                if (!zW) {
                    break;
                }
                length--;
            } else if (zW) {
                i3++;
            } else {
                z3 = true;
            }
        }
        return str.subSequence(i3, length + 1).toString();
    }

    public static String f0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        j.f(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i3 = length - 1;
            if (!m.W(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i3 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i3;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence g0(String str) {
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!i.g(str.charAt(i3))) {
                return str.subSequence(i3, str.length());
            }
        }
        return "";
    }

    public static String h0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        j.f(str, "<this>");
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!m.W(cArr, str.charAt(i3))) {
                charSequenceSubSequence = str.subSequence(i3, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    public static boolean y(CharSequence charSequence, String str, boolean z3) {
        j.f(charSequence, "<this>");
        j.f(str, "other");
        return F(charSequence, str, 0, z3, 2) >= 0;
    }

    public static boolean z(CharSequence charSequence, char c3) {
        j.f(charSequence, "<this>");
        return E(charSequence, c3, 0, false, 2) >= 0;
    }
}
