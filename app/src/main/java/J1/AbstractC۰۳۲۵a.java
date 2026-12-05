package J1;

import I1.C۰۲۹۰m1;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: J1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۳۲۵a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f۴۱۱۴a = Z1.D.S(new Y1.g("--bind", 1819), new Y1.g("--tor-bind", 1820), new Y1.g("--psiphon-bind", 1821));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p۰۶۰r2.d f۴۱۱۵b = new p۰۶۰r2.d(1024, 65532, 1);

    public static AbstractList a(C۰۲۹۰m1 r17, int i3) {
        int i4;
        int i5;
        Integer numValueOf;
        Integer numValueOf2;
        String strJ;
        String str;
        String str2;
        String str3;
        List listS;
        EnumC۰۳۲۶b r10;
        p۰۴۵m2.j.f(r17, "server");
        int iB = b(r17, i3);
        String string = p۰۷۱u2.g.d0(r17.f۳۸۱۰k0).toString();
        if (string.length() != 0) {
            ArrayList arrayListK = k(string);
            return (m("--bind", arrayListK) == null && m(e(arrayListK), arrayListK) == null) ? Z1.n.q0(arrayListK, Z1.o.S("--bind", A.k.d(iB, "127.0.0.1:"))) : arrayListK;
        }
        x.f۴۲۲۶j.getClass();
        x xVarK = F2.n.k(r17.f۳۷۸۰R);
        EnumC۰۳۲۶b.f۴۱۱۶i.getClass();
        EnumC۰۳۲۶b r3 = F2.n.g(r17.f۳۸۲۵s0);
        EnumC۰۳۲۶b r6 = F2.n.g(r17.f۳۸۱۲l0);
        EnumC۰۳۲۶b r7 = EnumC۰۳۲۶b.f۴۱۱۸k;
        boolean z3 = r6 == r7;
        boolean z4 = r3 == r7 && !z3;
        int i6 = iB + 1;
        if (z3 || z4) {
            i4 = iB + 2;
        } else {
            i4 = i6;
            i6 = iB;
        }
        int iOrdinal = r3.ordinal();
        if (iOrdinal == 0) {
            i5 = i4;
            numValueOf = null;
        } else {
            if (iOrdinal == 1) {
                if (z4) {
                    i5 = i4;
                    i4 = iB;
                }
                numValueOf = Integer.valueOf(i4);
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new B1.c();
                }
                i5 = i4;
                numValueOf = null;
            }
            i5 = i4 + 1;
            numValueOf = Integer.valueOf(i4);
        }
        int iOrdinal2 = r6.ordinal();
        if (iOrdinal2 == 0) {
            numValueOf2 = null;
        } else {
            if (iOrdinal2 != 1) {
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 != 3) {
                        throw new B1.c();
                    }
                    numValueOf2 = null;
                } else {
                    iB = 0;
                }
            } else if (!z3) {
                iB = i5;
            }
            numValueOf2 = Integer.valueOf(iB);
        }
        if (z3) {
            p۰۴۵m2.j.c(numValueOf2);
        } else if (z4) {
            p۰۴۵m2.j.c(numValueOf);
        }
        p۰۰۲a2.b bVarU = X.d.u();
        bVarU.addAll(Z1.o.S("--bind", A.k.d(i6, "127.0.0.1:")));
        EnumC۰۳۲۶b r5 = EnumC۰۳۲۶b.f۴۱۲۰m;
        if (r6 != r5 && r3 != r5) {
            bVarU.addAll(Z1.o.S("--protocol", xVarK.f۴۲۳۵i));
            if (xVarK == x.GOOL) {
                bVarU.add("--gool-classic");
            }
            C.f۴۰۶۴i.getClass();
            bVarU.addAll(Z1.o.S("--scan", F2.n.m(r17.f۳۷۸۴V).f۴۰۶۹h));
            G.f۴۰۸۴i.getClass();
            G gP = F2.n.p(r17.f۳۷۸۱S);
            q.f۴۱۹۷i.getClass();
            q qVarJ = F2.n.j(r17.f۳۷۸۵W);
            if (qVarJ == q.f۴۱۹۸j || (xVarK.a() && (gP == G.f۴۰۸۶k || r3 == (r10 = EnumC۰۳۲۶b.f۴۱۱۹l) || r6 == r10))) {
                qVarJ = null;
            }
            if (qVarJ != null) {
                bVarU.addAll(Z1.o.S("--noize", qVarJ.f۴۲۰۱h));
            }
            EnumC۰۳۳۲h.f۴۱۵۴i.getClass();
            bVarU.addAll(Z1.o.S("--ip", F2.n.i(r17.f۳۸۰۰f0).f۴۱۵۸h));
            String strJ2 = j(r17.f۳۸۰۲g0);
            if (strJ2 != null) {
                bVarU.addAll(Z1.o.S("--dns", strJ2));
            }
            String strE0 = p۰۰۰a.a.e0(r17.f۳۸۰۴h0);
            if (strE0 != null) {
                bVarU.addAll(Z1.o.S("--exit-loc", strE0));
            }
            if (xVarK.a()) {
                String strJ3 = j(r17.f۳۷۸۷Y);
                if (strJ3 == null) {
                    strJ3 = "www.cloudflare.com";
                }
                bVarU.addAll(Z1.o.S("--masque-sni", strJ3));
            }
            if (xVarK.a() && gP == G.f۴۰۸۶k) {
                bVarU.add("--h2");
                if (r17.f۳۷۸۸Z) {
                    bVarU.add("--fragment");
                    A aS0 = p۰۳۶k0.c.s0(r17.f۳۷۹۰a0, A.f۴۰۵۷c);
                    if (aS0 != null) {
                        bVarU.addAll(Z1.o.S("--fragment-size", aS0.toString()));
                    }
                    A aS1 = p۰۳۶k0.c.s0(r17.f۳۷۹۲b0, A.f۴۰۵۸d);
                    if (aS1 != null) {
                        bVarU.addAll(Z1.o.S("--fragment-delay", aS1.toString()));
                    }
                }
            }
            if (xVarK.a() && r17.f۳۷۹۴c0) {
                bVarU.addAll(Z1.o.S("--ech", "auto"));
                String strJ4 = j(r17.f۳۷۹۶d0);
                if (strJ4 == null) {
                    strJ4 = "udp://1.1.1.1";
                }
                bVarU.addAll(Z1.o.S("--ech-dns", strJ4));
                String strJ5 = j(r17.f۳۷۹۸e0);
                if (strJ5 == null) {
                    strJ5 = "cloudflare-ech.com";
                }
                bVarU.addAll(Z1.o.S("--ech-domain", strJ5));
            }
            if (xVarK.a()) {
                EnumC۰۳۲۸d.f۴۱۲۸y.getClass();
                bVarU.addAll(F2.n.h(r17.f۳۷۸۶X).a());
            }
            x xVar = x.WG_OVER_MASQUE;
            String str4 = r17.f۳۷۸۳U;
            String str5 = r17.f۳۷۸۲T;
            if (xVarK == xVar) {
                C۰۳۲۷c r4 = p۰۰۰a.a.g0(str5);
                if (r4 != null) {
                    bVarU.addAll(Z1.o.S("--peer", r4.toString()));
                }
                C۰۳۲۷c r8 = p۰۰۰a.a.g0(str4);
                if (r8 != null) {
                    listS = Z1.o.S("--gool-peer", r8.toString());
                    bVarU.addAll(listS);
                }
            } else if (xVarK.b()) {
                String str6 = xVarK == x.MIM ? "--mim" : "--wiw";
                C۰۳۲۷c r9 = p۰۰۰a.a.g0(str5);
                C۰۳۲۷c r11 = p۰۰۰a.a.g0(str4);
                if (r9 != null) {
                    bVarU.addAll(Z1.o.S(str6.concat("-outer"), r9.toString()));
                }
                if (r11 != null) {
                    bVarU.addAll(Z1.o.S(str6.concat("-inner"), r11.toString()));
                }
                if (r9 == null && r11 == null) {
                    bVarU.add(str6.concat("-scan"));
                }
            } else {
                C۰۳۲۷c r12 = p۰۰۰a.a.f0(r17.f۳۷۹۵d, Integer.valueOf(r17.f۳۷۹۷e).toString());
                if (r12 != null) {
                    listS = Z1.o.S("--peer", r12.toString());
                    bVarU.addAll(listS);
                }
            }
            bVarU.add("--quick-reconnect");
        }
        int iOrdinal3 = r3.ordinal();
        if (iOrdinal3 != 0) {
            if (iOrdinal3 == 1) {
                str3 = "--tor";
            } else if (iOrdinal3 == 2) {
                str3 = "--tor-reverse";
            } else {
                if (iOrdinal3 != 3) {
                    throw new B1.c();
                }
                str3 = "--tor-only";
            }
            bVarU.add(str3);
        }
        if (numValueOf != null) {
            bVarU.addAll(Z1.o.S("--tor-bind", A.k.d(numValueOf.intValue(), "127.0.0.1:")));
        }
        if (r3 != EnumC۰۳۲۶b.f۴۱۱۷j) {
            E.f۴۰۷۲i.getClass();
            E eN = F2.n.n(r17.f۳۸۲۷t0);
            int iOrdinal4 = eN.ordinal();
            if (iOrdinal4 != 0) {
                if (iOrdinal4 == 1) {
                    str2 = "--tor-bridges";
                } else if (iOrdinal4 == 2) {
                    str2 = "--no-tor-bridges";
                } else {
                    if (iOrdinal4 != 3) {
                        throw new B1.c();
                    }
                    ArrayList arrayListC = c(r17.f۳۸۲۹u0);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = arrayListC.iterator();
                    while (it.hasNext()) {
                        String strJ6 = j((String) it.next());
                        if (strJ6 != null) {
                            arrayList.add(strJ6);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        bVarU.addAll(Z1.o.S("--tor-bridge", (String) it2.next()));
                    }
                }
                bVarU.add(str2);
            }
            if (eN == E.f۴۰۷۳j || eN == E.f۴۰۷۴k) {
                F.f۴۰۷۹i.getClass();
                F fO = F2.n.o(r17.f۳۸۳۱v0);
                if (fO == F.f۴۰۸۰j) {
                    fO = null;
                }
                if (fO != null) {
                    bVarU.addAll(Z1.o.S("--tor-relays", fO.f۴۰۸۳h));
                }
            }
        }
        int iOrdinal5 = r6.ordinal();
        if (iOrdinal5 != 0) {
            if (iOrdinal5 == 1) {
                str = "--psiphon";
            } else if (iOrdinal5 == 2) {
                str = "--psiphon-reverse";
            } else {
                if (iOrdinal5 != 3) {
                    throw new B1.c();
                }
                str = "--psiphon-only";
            }
            bVarU.add(str);
        }
        if (numValueOf2 != null) {
            bVarU.addAll(Z1.o.S("--psiphon-bind", A.k.d(numValueOf2.intValue(), "127.0.0.1:")));
        }
        if (r6 != EnumC۰۳۲۶b.f۴۱۱۷j) {
            z.f۴۲۴۰i.getClass();
            z zVarL = F2.n.l(r17.f۳۸۱۴m0);
            bVarU.addAll(Z1.o.S("--psiphon-mode", zVarL.f۴۲۴۵h));
            String strJ7 = j(r17.f۳۸۱۸o0);
            if (strJ7 == null || zVarL == z.f۴۲۴۲k) {
                strJ7 = null;
            }
            if (strJ7 != null) {
                bVarU.addAll(Z1.o.S("--psiphon-cdn-ips", strJ7));
            }
            if (strJ7 != null && (strJ = j(r17.p0)) != null) {
                bVarU.addAll(Z1.o.S("--psiphon-cdn-sni", strJ));
            }
            if (zVarL != z.f۴۲۴۲k) {
                y.f۴۲۳۶i.getClass();
                String strS = F2.n.s(F2.n.t(r17.f۳۸۱۶n0));
                if (strS != null) {
                    bVarU.addAll(Z1.o.S("--psiphon-cdn-sets", strS));
                }
            }
            String strJ8 = j(r17.f۳۸۲۱q0);
            if (strJ8 != null) {
                bVarU.addAll(Z1.o.S("--psiphon-region", strJ8));
            }
            if (r17.f۳۸۲۳r0) {
                bVarU.addAll(Z1.o.S("--psiphon-server-entries", "shipped-list"));
            }
        }
        bVarU.addAll(Z1.o.S("--log-level", "info"));
        return X.d.m(bVarU);
    }

    public static int b(C۰۲۹۰m1 r3, int i3) {
        p۰۴۵m2.j.f(r3, "server");
        p۰۶۰r2.d dVar = f۴۱۱۵b;
        int i4 = dVar.f۱۰۳۰۱h;
        int i5 = dVar.f۱۰۳۰۲i;
        int i6 = r3.f۳۸۰۸j0;
        if (i6 <= i5 && i4 <= i6) {
            return i6;
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 > i5 || dVar.f۱۰۳۰۱h > i3) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 10819;
    }

    public static ArrayList c(String str) {
        if (str == null) {
            str = "";
        }
        List listK = p۰۷۱u2.g.K(str);
        ArrayList arrayList = new ArrayList(Z1.p.W(listK));
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            arrayList.add(p۰۷۱u2.g.d0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            if (str2.length() > 0 && !p۰۷۱u2.n.u(str2, "#", false)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(Z1.p.W(arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(p۰۷۱u2.g.d0(p۰۷۱u2.g.N(p۰۷۱u2.g.N((String) it2.next(), "Bridge "), "bridge ")).toString());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((String) obj2).length() > 0) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    public static int d(List list) {
        String strE = e(list);
        String strM = m(strE, list);
        Integer numW = strM != null ? p۰۷۱u2.n.w(p۰۷۱u2.g.Z(strM, ':', "")) : null;
        if (numW != null) {
            return numW.intValue();
        }
        Map map = f۴۱۱۴a;
        Integer num = (Integer) map.get(strE);
        return num != null ? num.intValue() : ((Number) Z1.D.Q("--bind", map)).intValue();
    }

    public static String e(List list) {
        p۰۴۵m2.j.f(list, "argv");
        EnumC۰۳۲۶b r3 = l(list);
        EnumC۰۳۲۶b r4 = EnumC۰۳۲۶b.f۴۱۲۰m;
        if (r3 == r4 || h(list) == r4) {
            return "--bind";
        }
        EnumC۰۳۲۶b r5 = h(list);
        EnumC۰۳۲۶b r6 = EnumC۰۳۲۶b.f۴۱۱۸k;
        if (r5 == r6) {
            return "--psiphon-bind";
        }
        return l(list) == r6 ? "--tor-bind" : "--bind";
    }

    public static List f(List list) {
        p۰۴۵m2.j.f(list, "argv");
        ArrayList arrayList = new ArrayList();
        boolean z3 = true;
        g(list, arrayList, "--bind", true);
        EnumC۰۳۲۶b r3 = l(list);
        EnumC۰۳۲۶b r4 = EnumC۰۳۲۶b.f۴۱۱۸k;
        g(list, arrayList, "--tor-bind", r3 == r4 || l(list) == EnumC۰۳۲۶b.f۴۱۱۹l);
        if (h(list) != r4 && h(list) != EnumC۰۳۲۶b.f۴۱۱۹l) {
            z3 = false;
        }
        g(list, arrayList, "--psiphon-bind", z3);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) obj).intValue() > 0) {
                arrayList2.add(obj);
            }
        }
        return Z1.n.z0(new LinkedHashSet(arrayList2));
    }

    public static final void g(List list, ArrayList arrayList, String str, boolean z3) {
        if (z3) {
            String strM = m(str, list);
            Integer numW = strM != null ? p۰۷۱u2.n.w(p۰۷۱u2.g.Z(strM, ':', "")) : null;
            if (numW == null && (numW = (Integer) f۴۱۱۴a.get(str)) == null) {
                return;
            }
            arrayList.add(Integer.valueOf(numW.intValue()));
        }
    }

    public static EnumC۰۳۲۶b h(List list) {
        p۰۴۵m2.j.f(list, "argv");
        EnumC۰۳۲۶b r3 = EnumC۰۳۲۶b.f۴۱۱۷j;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            int iHashCode = str.hashCode();
            if (iHashCode != -751144068) {
                if (iHashCode != 1099940861) {
                    if (iHashCode == 1860283666 && str.equals("--psiphon-reverse")) {
                        r3 = EnumC۰۳۲۶b.f۴۱۱۹l;
                    }
                } else if (str.equals("--psiphon")) {
                    r3 = EnumC۰۳۲۶b.f۴۱۱۸k;
                }
            } else if (str.equals("--psiphon-only")) {
                r3 = EnumC۰۳۲۶b.f۴۱۲۰m;
            }
        }
        return r3;
    }

    public static String i(String str) {
        p۰۴۵m2.j.f(str, "word");
        if (str.length() > 0) {
            for (int i3 = 0; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (!p۰۶۷t2.i.g(cCharAt) && cCharAt != '\"' && cCharAt != '\'') {
                }
            }
            return str;
        }
        return A.k.g("\"", p۰۷۱u2.n.t(p۰۷۱u2.n.t(str, "\\", "\\\\"), "\"", "\\\""), "\"");
    }

    public static String j(String str) {
        String string;
        if (str == null || (string = p۰۷۱u2.g.d0(str).toString()) == null || string.length() == 0 || p۰۷۱u2.g.V(string, '-')) {
            return null;
        }
        return string;
    }

    public static ArrayList k(String str) {
        p۰۴۵m2.j.f(str, "command");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        Character chValueOf = null;
        int i3 = 0;
        boolean z3 = false;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (chValueOf != null && chValueOf.charValue() == '\'') {
                if (cCharAt == '\'') {
                    chValueOf = null;
                } else {
                    sb.append(cCharAt);
                }
                i3++;
            } else if (chValueOf == null || chValueOf.charValue() != '\"') {
                if (cCharAt == '\'' || cCharAt == '\"') {
                    chValueOf = Character.valueOf(cCharAt);
                    i3++;
                } else if (cCharAt == '\\') {
                    int i4 = i3 + 1;
                    if (i4 < str.length()) {
                        sb.append(str.charAt(i4));
                    }
                    i3 += 2;
                } else if (p۰۶۷t2.i.g(cCharAt)) {
                    if (z3 || sb.length() > 0) {
                        arrayList.add(sb.toString());
                        sb.setLength(0);
                        z3 = false;
                    }
                    i3++;
                } else {
                    sb.append(cCharAt);
                    i3++;
                }
                z3 = true;
            } else if (cCharAt == '\"') {
                i3++;
                chValueOf = null;
            } else if (cCharAt != '\\') {
                sb.append(cCharAt);
                i3++;
            } else {
                int i5 = i3 + 1;
                if (i5 < str.length()) {
                    sb.append(str.charAt(i5));
                }
                i3 += 2;
            }
        }
        if (z3 || sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static EnumC۰۳۲۶b l(List list) {
        p۰۴۵m2.j.f(list, "argv");
        EnumC۰۳۲۶b r3 = EnumC۰۳۲۶b.f۴۱۱۷j;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            int iHashCode = str.hashCode();
            if (iHashCode != -939318270) {
                if (iHashCode != 43014071) {
                    if (iHashCode == 894953164 && str.equals("--tor-reverse")) {
                        r3 = EnumC۰۳۲۶b.f۴۱۱۹l;
                    }
                } else if (str.equals("--tor")) {
                    r3 = EnumC۰۳۲۶b.f۴۱۱۸k;
                }
            } else if (str.equals("--tor-only")) {
                r3 = EnumC۰۳۲۶b.f۴۱۲۰m;
            }
        }
        return r3;
    }

    public static String m(String str, List list) {
        p۰۴۵m2.j.f(list, "argv");
        p۰۴۵m2.j.f(str, "flag");
        int iIndexOf = list.indexOf(str);
        if (iIndexOf >= 0) {
            return (String) Z1.n.g0(iIndexOf + 1, list);
        }
        return null;
    }
}
