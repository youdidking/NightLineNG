package p۰۷۱u2;

import Z1.n;
import Z1.o;
import Z1.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p۰۴۵m2.j;
import p۰۶۷t2.i;
import p۰۶۸u.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends k {
    public static String n(String str) {
        int length;
        Comparable comparable;
        String strSubstring;
        j.f(str, "<this>");
        List listK = g.K(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (!g.H((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p.W(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!i.g(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listK.size();
        int iR = o.R(listK);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listK) {
            int i3 = length + 1;
            if (length < 0) {
                o.V();
                throw null;
            }
            String str3 = (String) obj2;
            if ((length == 0 || length == iR) && g.H(str3)) {
                strSubstring = null;
            } else {
                j.f(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(A.k.e(iIntValue, "Requested character count ", " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                j.e(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            length = i3;
        }
        StringBuilder sb = new StringBuilder(length3);
        n.j0(arrayList3, sb, null, 124);
        String string = sb.toString();
        j.e(string, "toString(...)");
        return string;
    }
}
