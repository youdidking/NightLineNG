package J1;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p۰۷۱u2.e f۴۱۱۲a = new p۰۷۱u2.e("[A-Za-z0-9_]([A-Za-z0-9_-]{0,61}[A-Za-z0-9_])?");

    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101 A[LOOP:1: B:59:0x00f3->B:63:0x0101, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119  */
    /* JADX WARN: Code duplicated, block: B:87:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static boolean a(String str) {
        String strF0;
        int i3;
        C۰۳۲۷c r11;
        String strSubstring;
        p۰۴۵m2.j.f(str, "value");
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (p۰۶۷t2.i.g(cCharAt) || cCharAt == '\"' || cCharAt == '\'') {
                return false;
            }
        }
        String lowerCase = p۰۷۱u2.g.a0(str, "://", "").toLowerCase(Locale.ROOT);
        p۰۴۵m2.j.e(lowerCase, "toLowerCase(...)");
        String strY = p۰۷۱u2.g.Y(str, "://", "");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 114657) {
                if (iHashCode != 115649) {
                    if (iHashCode == 99617003 && lowerCase.equals("https") && strY.length() != 0) {
                        String strB0 = p۰۷۱u2.g.b0(strY, '/');
                        String str2 = null;
                        if (p۰۷۱u2.g.V(strB0, '[')) {
                            int iE = p۰۷۱u2.g.E(strB0, ']', 0, false, 6);
                            if (iE >= 0) {
                                strSubstring = strB0.substring(1, iE);
                                p۰۴۵m2.j.e(strSubstring, "substring(...)");
                                String strSubstring2 = strB0.substring(iE + 1);
                                p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                                String strN = p۰۷۱u2.g.N(strSubstring2, ":");
                                if (strN.length() != 0) {
                                    str2 = strN;
                                }
                            }
                        } else {
                            String strB1 = p۰۷۱u2.g.b0(strB0, ':');
                            String strX = p۰۷۱u2.g.X(strB0, ':', "");
                            str2 = strX.length() != 0 ? strX : null;
                            strSubstring = strB1;
                        }
                        if (str2 == null) {
                            return !c(strSubstring) ? true : true;
                        }
                        p۰۶۰r2.d dVar = new p۰۶۰r2.d(1, 65535, 1);
                        Integer numW = p۰۷۱u2.n.w(str2);
                        if (numW != null && dVar.b(numW.intValue())) {
                            if (!c(strSubstring) || b(strSubstring)) {
                            }
                        }
                    }
                } else if (lowerCase.equals("udp")) {
                    strF0 = p۰۷۱u2.g.f0(strY, '/');
                    for (i3 = 0; i3 < strF0.length(); i3++) {
                        if (strF0.charAt(i3) < 128) {
                        }
                    }
                    if (p۰۷۱u2.g.V(strF0, '[') || p۰۷۱u2.g.z(p۰۷۱u2.g.b0(strF0, ']'), ':')) {
                        r11 = p۰۰۰a.a.g0(strF0);
                        if (r11 == null) {
                            r11 = p۰۰۰a.a.f0(strF0, "53");
                        }
                        if (r11 != null) {
                            return true;
                        }
                    }
                }
            } else if (lowerCase.equals("tcp")) {
                strF0 = p۰۷۱u2.g.f0(strY, '/');
                while (i3 < strF0.length()) {
                    if (strF0.charAt(i3) < 128) {
                    }
                }
                if (p۰۷۱u2.g.V(strF0, '[')) {
                    r11 = p۰۰۰a.a.g0(strF0);
                    if (r11 == null) {
                        r11 = p۰۰۰a.a.f0(strF0, "53");
                    }
                    if (r11 != null) {
                        return true;
                    }
                } else {
                    r11 = p۰۰۰a.a.g0(strF0);
                    if (r11 == null) {
                        r11 = p۰۰۰a.a.f0(strF0, "53");
                    }
                    if (r11 != null) {
                        return true;
                    }
                }
            }
        } else if (lowerCase.equals("")) {
            C۰۳۲۷c r3 = p۰۰۰a.a.g0(str);
            if (r3 == null) {
                r3 = p۰۰۰a.a.f0(str, "53");
            }
            if (r3 != null) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str) {
        p۰۴۵m2.j.f(str, "value");
        String strO = p۰۷۱u2.g.O(str, ".");
        if (strO.length() > 0 && strO.length() <= 253) {
            List<String> listS = p۰۷۱u2.g.S(strO, new char[]{'.'}, 0, 6);
            if (listS.isEmpty()) {
                return true;
            }
            for (String str2 : listS) {
                p۰۷۱u2.e eVar = f۴۱۱۲a;
                eVar.getClass();
                p۰۴۵m2.j.f(str2, "input");
                if (!eVar.f۱۱۶۱۶h.matcher(str2).matches()) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean c(String str) {
        p۰۴۵m2.j.f(str, "value");
        Integer num = 443;
        return p۰۰۰a.a.f0(str, num.toString()) != null;
    }

    public static boolean d(String str) {
        p۰۴۵m2.j.f(str, "value");
        String strO = p۰۷۱u2.g.O(str, ".");
        return (p۰۷۱u2.g.A(str, '.') || c(strO) || !b(strO)) ? false : true;
    }
}
