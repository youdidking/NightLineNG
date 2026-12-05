package X2;

import B.X;
import H.X0;
import Y2.e;
import Y2.f;
import Y2.g;
import Y2.h;
import Y2.i;
import Y2.j;
import Y2.k;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f۶۶۸۹l = Pattern.compile("[^0-9A-Fa-f]");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap f۶۶۹۰m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f۶۶۹۱n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U2.b f۶۶۹۲a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f۶۶۹۵d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f۶۶۹۶e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X0 f۶۶۹۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final X f۶۷۰۰i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f۶۷۰۲k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f۶۶۹۳b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۶۶۹۴c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f۶۶۹۷f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۶۶۹۸g = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۶۷۰۱j = true;

    static {
        HashMap map = new HashMap();
        f۶۶۹۰m = map;
        HashMap map2 = new HashMap();
        f۶۶۹۱n = map2;
        map.put('0', "\u0000");
        map.put('a', "\u0007");
        map.put('b', "\b");
        map.put('t', "\t");
        map.put('n', "\n");
        map.put('v', "\u000b");
        map.put('f', "\f");
        map.put('r', "\r");
        map.put('e', "\u001b");
        map.put(' ', " ");
        map.put('\"', "\"");
        map.put('\\', "\\");
        map.put('N', "\u0085");
        map.put('_', " ");
        map.put('L', "\u2028");
        map.put('P', "\u2029");
        map2.put('x', 2);
        map2.put('u', 4);
        map2.put('U', 8);
    }

    public c(U2.b bVar, X x3) {
        if (x3 == null) {
            throw new NullPointerException("LoaderOptions must be provided.");
        }
        this.f۶۶۹۲a = bVar;
        this.f۶۶۹۵d = new ArrayList(100);
        this.f۶۶۹۹h = new X0(10);
        this.f۶۷۰۲k = new LinkedHashMap();
        this.f۶۷۰۰i = x3;
        L2.a aVarC = bVar.c();
        b(new i(aVarC, aVarC));
    }

    public final boolean a(int i3) {
        int i4 = this.f۶۶۹۸g;
        if (i4 >= i3) {
            return false;
        }
        this.f۶۶۹۹h.c(Integer.valueOf(i4));
        this.f۶۶۹۸g = i3;
        return true;
    }

    public final void b(k kVar) {
        this.f۶۶۹۶e = kVar;
        this.f۶۶۹۵d.add(kVar);
    }

    public final boolean c(int... iArr) {
        while (k()) {
            i();
        }
        ArrayList arrayList = this.f۶۶۹۵d;
        if (!arrayList.isEmpty()) {
            if (iArr.length == 0) {
                return true;
            }
            int iA = ((k) arrayList.get(0)).a();
            for (int i3 : iArr) {
                if (iA == i3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d(char c3) {
        Boolean bool;
        int i3;
        int iMax;
        String str;
        L2.a aVar;
        L2.a aVar2;
        this.f۶۷۰۱j = true;
        m();
        boolean z3 = c3 == '>';
        StringBuilder sb = new StringBuilder();
        U2.b bVar = this.f۶۶۹۲a;
        L2.a aVarC = bVar.c();
        bVar.b(1);
        int iD = bVar.d();
        if (iD == 45 || iD == 43) {
            Boolean bool2 = iD == 43 ? Boolean.TRUE : Boolean.FALSE;
            bVar.b(1);
            int iD2 = bVar.d();
            if (Character.isDigit(iD2)) {
                int i4 = Integer.parseInt(String.valueOf(Character.toChars(iD2)));
                if (i4 == 0) {
                    throw new J2.b("while scanning a block scalar", aVarC, "expected indentation indicator in the range 1-9, but found 0", bVar.c(), null);
                }
                bVar.b(1);
                bool = bool2;
                i3 = i4;
            } else {
                bool = bool2;
                i3 = -1;
            }
        } else {
            if (Character.isDigit(iD)) {
                i3 = Integer.parseInt(String.valueOf(Character.toChars(iD)));
                if (i3 == 0) {
                    throw new J2.b("while scanning a block scalar", aVarC, "expected indentation indicator in the range 1-9, but found 0", bVar.c(), null);
                }
                bVar.b(1);
                int iD3 = bVar.d();
                if (iD3 == 45 || iD3 == 43) {
                    bool = iD3 == 43 ? Boolean.TRUE : Boolean.FALSE;
                    bVar.b(1);
                }
            } else {
                i3 = -1;
            }
            bool = null;
        }
        int iD4 = bVar.d();
        if (a.f۶۶۸۲f.c(iD4)) {
            throw new J2.b("while scanning a block scalar", aVarC, "expected chomping or indentation indicators, but found " + String.valueOf(Character.toChars(iD4)) + "(" + iD4 + ")", bVar.c(), null);
        }
        while (bVar.d() == 32) {
            bVar.b(1);
        }
        e eVarQ = bVar.d() == 35 ? q(3) : null;
        int iD5 = bVar.d();
        if (t().length() == 0 && iD5 != 0) {
            throw new J2.b("while scanning a block scalar", aVarC, "expected a comment or a line break, but found " + String.valueOf(Character.toChars(iD5)) + "(" + iD5 + ")", bVar.c(), null);
        }
        int i5 = this.f۶۶۹۸g + 1;
        if (i5 < 1) {
            i5 = 1;
        }
        if (i3 == -1) {
            StringBuilder sb2 = new StringBuilder();
            L2.a aVarC2 = bVar.c();
            int i6 = 0;
            while (a.f۶۶۸۰d.b(bVar.d(), " \r")) {
                if (bVar.d() != 32) {
                    sb2.append(t());
                    aVarC2 = bVar.c();
                } else {
                    bVar.b(1);
                    int i7 = bVar.f۶۵۴۸j;
                    if (i7 > i6) {
                        i6 = i7;
                    }
                }
            }
            Object[] objArr = {sb2.toString(), Integer.valueOf(i6), aVarC2};
            str = (String) objArr[0];
            int iIntValue = ((Integer) objArr[1]).intValue();
            aVar = (L2.a) objArr[2];
            iMax = Math.max(i5, iIntValue);
        } else {
            iMax = (i5 + i3) - 1;
            Object[] objArrP = p(iMax);
            str = (String) objArrP[0];
            aVar = (L2.a) objArrP[1];
        }
        String str2 = "";
        while (true) {
            if (bVar.f۶۵۴۸j != iMax || bVar.d() == 0) {
                aVar2 = aVar;
            } else {
                sb.append(str);
                boolean z4 = " \t".indexOf(bVar.d()) == -1;
                int i8 = 0;
                while (a.f۶۶۸۱e.c(bVar.e(i8))) {
                    i8++;
                }
                sb.append(bVar.g(i8));
                String strT = t();
                Object[] objArrP2 = p(iMax);
                String str3 = (String) objArrP2[0];
                L2.a aVar3 = (L2.a) objArrP2[1];
                if (bVar.f۶۵۴۸j != iMax || bVar.d() == 0) {
                    str2 = strT;
                    str = str3;
                    aVar2 = aVar3;
                } else {
                    if (z3 && "\n".equals(strT) && z4) {
                        if (" \t".indexOf(bVar.d()) == -1) {
                            if (str3.length() == 0) {
                                sb.append(" ");
                            }
                        }
                        str2 = strT;
                        aVar = aVar3;
                        str = str3;
                    }
                    sb.append(strT);
                    str2 = strT;
                    aVar = aVar3;
                    str = str3;
                }
            }
            if (bool == null || bool.booleanValue()) {
                sb.append(str2);
            }
            if (bool != null && bool.booleanValue()) {
                sb.append(str);
            }
            k[] kVarArr = {eVarQ, new g(sb.toString(), false, aVarC, aVar2, H2.b.a(Character.valueOf(c3)))};
            ArrayList arrayList = new ArrayList();
            for (int i9 = 0; i9 < 2; i9++) {
                k kVar = kVarArr[i9];
                if (kVar != null && !(kVar instanceof e)) {
                    arrayList.add(kVar);
                }
            }
            this.f۶۶۹۶e = (k) arrayList.get(arrayList.size() - 1);
            this.f۶۶۹۵d.addAll(arrayList);
            return;
        }
    }

    public final void e(boolean z3) {
        y(-1);
        m();
        this.f۶۷۰۱j = false;
        U2.b bVar = this.f۶۶۹۲a;
        L2.a aVarC = bVar.c();
        bVar.b(3);
        L2.a aVarC2 = bVar.c();
        b(z3 ? new Y2.c(aVarC, aVarC2, 4) : new Y2.c(aVarC, aVarC2, 3));
    }

    public final void f(boolean z3) {
        m();
        this.f۶۶۹۴c--;
        this.f۶۷۰۱j = false;
        U2.b bVar = this.f۶۶۹۲a;
        L2.a aVarC = bVar.c();
        bVar.b(1);
        L2.a aVarC2 = bVar.c();
        b(z3 ? new Y2.c(aVarC, aVarC2, 6) : new Y2.c(aVarC, aVarC2, 8));
    }

    public final void g(boolean z3) {
        n();
        this.f۶۶۹۴c++;
        this.f۶۷۰۱j = true;
        U2.b bVar = this.f۶۶۹۲a;
        L2.a aVarC = bVar.c();
        bVar.b(1);
        L2.a aVarC2 = bVar.c();
        b(z3 ? new Y2.c(aVarC, aVarC2, 7) : new Y2.c(aVarC, aVarC2, 9));
    }

    public final void h(char c3) {
        n();
        this.f۶۷۰۱j = false;
        boolean z3 = c3 == '\"';
        StringBuilder sb = new StringBuilder();
        U2.b bVar = this.f۶۶۹۲a;
        L2.a aVarC = bVar.c();
        int iD = bVar.d();
        bVar.b(1);
        while (true) {
            sb.append(s(z3, aVarC));
            if (bVar.d() == iD) {
                bVar.b(1);
                b(new g(sb.toString(), false, aVarC, bVar.c(), H2.b.a(Character.valueOf(c3))));
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i3 = 0;
            while (" \t".indexOf(bVar.e(i3)) != -1) {
                i3++;
            }
            String strG = bVar.g(i3);
            if (bVar.d() == 0) {
                throw new J2.b("while scanning a quoted scalar", aVarC, "found unexpected end of stream", bVar.c(), null);
            }
            String strT = t();
            if (strT.length() != 0) {
                strG = r(aVarC);
                if (!"\n".equals(strT)) {
                    sb2.append(strT);
                } else if (strG.length() == 0) {
                    strT = " ";
                    sb2.append(strT);
                }
            }
            sb2.append(strG);
            sb.append(sb2.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:298:0x066e  */
    /* JADX WARN: Code duplicated, block: B:368:0x07bd  */
    /* JADX WARN: Instruction removed from duplicated block: B:368:0x07bd, please report this as an issue */
    public final void i() {
        int i3;
        String strV;
        L2.a aVarC;
        ArrayList arrayList;
        k kVar;
        U2.b bVar = this.f۶۶۹۲a;
        int i4 = bVar.f۶۵۴۶h;
        this.f۶۷۰۰i.getClass();
        if (i4 > 3145728) {
            throw new L2.b("The incoming YAML document exceeds the limit: 3145728 code points.");
        }
        if (bVar.f۶۵۴۵g == 0 && bVar.d() == 65279) {
            bVar.b(1);
        }
        boolean z3 = false;
        int i5 = -1;
        while (true) {
            int i6 = 3;
            if (z3) {
                break;
            }
            int i7 = bVar.f۶۵۴۸j;
            int i8 = 0;
            while (bVar.e(i8) == 32) {
                i8++;
            }
            if (i8 > 0) {
                bVar.b(i8);
            }
            if (bVar.d() == 35) {
                if (i7 != 0 && ((kVar = this.f۶۶۹۶e) == null || kVar.a() != 4)) {
                    i5 = bVar.f۶۵۴۸j;
                } else if (i5 != bVar.f۶۵۴۸j) {
                    i6 = 2;
                    i5 = -1;
                }
                q(i6);
            }
            if (t().length() == 0) {
                z3 = true;
            } else if (this.f۶۶۹۴c == 0) {
                this.f۶۷۰۱j = true;
            }
        }
        x();
        y(bVar.f۶۵۴۸j);
        int iD = bVar.d();
        LinkedHashMap linkedHashMap = this.f۶۷۰۲k;
        if (iD == 0) {
            y(-1);
            m();
            this.f۶۷۰۱j = false;
            linkedHashMap.clear();
            L2.a aVarC2 = bVar.c();
            b(new h(aVarC2, aVarC2));
            this.f۶۶۹۳b = true;
            return;
        }
        if (iD == 42) {
            n();
            this.f۶۷۰۱j = false;
            b(o(false));
            return;
        }
        ArrayList arrayList2 = this.f۶۶۹۵d;
        String strU = null;
        if (iD != 58) {
            if (iD == 91) {
                g(false);
                return;
            }
            if (iD == 93) {
                f(false);
                return;
            }
            if (iD == 33) {
                n();
                this.f۶۷۰۱j = false;
                L2.a aVarC3 = bVar.c();
                int iE = bVar.e(1);
                if (iE == 60) {
                    bVar.b(2);
                    strV = v("tag", aVarC3);
                    int iD2 = bVar.d();
                    if (iD2 != 62) {
                        throw new J2.b("while scanning a tag", aVarC3, "expected '>', but found '" + String.valueOf(Character.toChars(iD2)) + "' (" + iD2 + ")", bVar.c(), null);
                    }
                    bVar.b(1);
                } else if (a.f۶۶۸۳g.a(iE)) {
                    bVar.b(1);
                    strV = "!";
                } else {
                    int i9 = 1;
                    while (true) {
                        if (!a.f۶۶۸۲f.c(iE)) {
                            bVar.b(1);
                            strU = "!";
                            break;
                        } else if (iE == 33) {
                            strU = u("tag", aVarC3);
                            break;
                        } else {
                            i9++;
                            iE = bVar.e(i9);
                        }
                    }
                    strV = v("tag", aVarC3);
                }
                String str = strU;
                int iD3 = bVar.d();
                if (!a.f۶۶۸۲f.c(iD3)) {
                    b(new j(new s(str, strV), aVarC3, bVar.c()));
                    return;
                }
                throw new J2.b("while scanning a tag", aVarC3, "expected ' ', but found '" + String.valueOf(Character.toChars(iD3)) + "' (" + iD3 + ")", bVar.c(), null);
            }
            if (iD == 34) {
                h('\"');
                return;
            }
            if (iD != 62) {
                if (iD != 63) {
                    switch (iD) {
                        case 37:
                            if (bVar.f۶۵۴۸j == 0) {
                                y(-1);
                                m();
                                this.f۶۷۰۱j = false;
                                L2.a aVarC4 = bVar.c();
                                bVar.b(1);
                                int iE2 = bVar.e(0);
                                int i10 = 0;
                                while (a.f۶۶۸۵i.a(iE2)) {
                                    i10++;
                                    iE2 = bVar.e(i10);
                                }
                                if (i10 == 0) {
                                    throw new J2.b("while scanning a directive", aVarC4, "expected alphabetic or numeric character, but found " + String.valueOf(Character.toChars(iE2)) + "(" + iE2 + ")", bVar.c(), null);
                                }
                                String strG = bVar.g(i10);
                                int iD4 = bVar.d();
                                if (a.f۶۶۸۲f.c(iD4)) {
                                    throw new J2.b("while scanning a directive", aVarC4, "expected alphabetic or numeric character, but found " + String.valueOf(Character.toChars(iD4)) + "(" + iD4 + ")", bVar.c(), null);
                                }
                                if ("YAML".equals(strG)) {
                                    while (bVar.d() == 32) {
                                        bVar.b(1);
                                    }
                                    Integer numW = w(aVarC4);
                                    int iD5 = bVar.d();
                                    if (iD5 != 46) {
                                        throw new J2.b("while scanning a directive", aVarC4, "expected a digit or '.', but found " + String.valueOf(Character.toChars(iD5)) + "(" + iD5 + ")", bVar.c(), null);
                                    }
                                    bVar.b(1);
                                    Integer numW2 = w(aVarC4);
                                    int iD6 = bVar.d();
                                    if (a.f۶۶۸۲f.c(iD6)) {
                                        throw new J2.b("while scanning a directive", aVarC4, "expected a digit or ' ', but found " + String.valueOf(Character.toChars(iD6)) + "(" + iD6 + ")", bVar.c(), null);
                                    }
                                    arrayList = new ArrayList(2);
                                    arrayList.add(numW);
                                    arrayList.add(numW2);
                                    aVarC = bVar.c();
                                } else if ("TAG".equals(strG)) {
                                    while (bVar.d() == 32) {
                                        bVar.b(1);
                                    }
                                    String strU2 = u("directive", aVarC4);
                                    int iD7 = bVar.d();
                                    if (iD7 != 32) {
                                        throw new J2.b("while scanning a directive", aVarC4, "expected ' ', but found " + String.valueOf(Character.toChars(iD7)) + "(" + iD7 + ")", bVar.c(), null);
                                    }
                                    while (bVar.d() == 32) {
                                        bVar.b(1);
                                    }
                                    String strV2 = v("directive", aVarC4);
                                    int iD8 = bVar.d();
                                    if (a.f۶۶۸۲f.c(iD8)) {
                                        throw new J2.b("while scanning a directive", aVarC4, "expected ' ', but found " + String.valueOf(Character.toChars(iD8)) + "(" + iD8 + ")", bVar.c(), null);
                                    }
                                    ArrayList arrayList3 = new ArrayList(2);
                                    arrayList3.add(strU2);
                                    arrayList3.add(strV2);
                                    aVarC = bVar.c();
                                    arrayList = arrayList3;
                                } else {
                                    aVarC = bVar.c();
                                    int i11 = 0;
                                    while (a.f۶۶۸۱e.c(bVar.e(i11))) {
                                        i11++;
                                    }
                                    if (i11 > 0) {
                                        bVar.b(i11);
                                    }
                                    arrayList = null;
                                }
                                while (bVar.d() == 32) {
                                    bVar.b(1);
                                }
                                if (bVar.d() == 35) {
                                    q(3);
                                }
                                int iD9 = bVar.d();
                                if (t().length() == 0 && iD9 != 0) {
                                    throw new J2.b("while scanning a directive", aVarC4, "expected a comment or a line break, but found " + String.valueOf(Character.toChars(iD9)) + "(" + iD9 + ")", bVar.c(), null);
                                }
                                k[] kVarArr = {new f(strG, arrayList, aVarC4, aVarC), null};
                                ArrayList arrayList4 = new ArrayList();
                                for (int i12 = 0; i12 < 2; i12++) {
                                    k kVar2 = kVarArr[i12];
                                    if (kVar2 != null && !(kVar2 instanceof e)) {
                                        arrayList4.add(kVar2);
                                    }
                                }
                                this.f۶۶۹۶e = (k) arrayList4.get(arrayList4.size() - 1);
                                arrayList2.addAll(arrayList4);
                                return;
                            }
                            break;
                        case 38:
                            n();
                            this.f۶۷۰۱j = false;
                            b(o(true));
                            return;
                        case 39:
                            h('\'');
                            return;
                        default:
                            switch (iD) {
                                case 44:
                                    this.f۶۷۰۱j = true;
                                    m();
                                    L2.a aVarC5 = bVar.c();
                                    bVar.b(1);
                                    b(new Y2.c(aVarC5, bVar.c(), 5));
                                    return;
                                case 45:
                                    if (bVar.f۶۵۴۸j == 0 && "---".equals(bVar.f(3)) && a.f۶۶۸۳g.a(bVar.e(3))) {
                                        e(true);
                                        return;
                                    }
                                    if (a.f۶۶۸۳g.a(bVar.e(1))) {
                                        if (this.f۶۶۹۴c == 0) {
                                            if (!this.f۶۷۰۱j) {
                                                throw new J2.b(null, null, "sequence entries are not allowed here", bVar.c(), null);
                                            }
                                            if (a(bVar.f۶۵۴۸j)) {
                                                L2.a aVarC6 = bVar.c();
                                                b(new Y2.c(aVarC6, aVarC6, 2));
                                            }
                                        }
                                        this.f۶۷۰۱j = true;
                                        m();
                                        L2.a aVarC7 = bVar.c();
                                        bVar.b(1);
                                        b(new Y2.d(aVarC7, bVar.c()));
                                        return;
                                    }
                                    break;
                                case 46:
                                    if (bVar.f۶۵۴۸j == 0 && "...".equals(bVar.f(3)) && a.f۶۶۸۳g.a(bVar.e(3))) {
                                        e(false);
                                        return;
                                    }
                                    break;
                                default:
                                    switch (iD) {
                                        case 123:
                                            g(true);
                                            return;
                                        case 124:
                                            if (this.f۶۶۹۴c == 0) {
                                                d('|');
                                                return;
                                            }
                                            break;
                                        case 125:
                                            f(true);
                                            return;
                                    }
                                    break;
                            }
                            break;
                    }
                } else if (this.f۶۶۹۴c != 0 ? true : a.f۶۶۸۳g.a(bVar.e(1))) {
                    if (this.f۶۶۹۴c == 0) {
                        if (!this.f۶۷۰۱j) {
                            throw new J2.b(null, null, "mapping keys are not allowed here", bVar.c(), null);
                        }
                        if (a(bVar.f۶۵۴۸j)) {
                            L2.a aVarC8 = bVar.c();
                            b(new Y2.c(aVarC8, aVarC8, 1));
                        }
                    }
                    this.f۶۷۰۱j = this.f۶۶۹۴c == 0;
                    m();
                    L2.a aVarC9 = bVar.c();
                    bVar.b(1);
                    b(new Y2.c(aVarC9, bVar.c(), 10));
                    return;
                }
            } else if (this.f۶۶۹۴c == 0) {
                d('>');
                return;
            }
        } else if (this.f۶۶۹۴c != 0 ? true : a.f۶۶۸۳g.a(bVar.e(1))) {
            d dVar = (d) linkedHashMap.remove(Integer.valueOf(this.f۶۶۹۴c));
            if (dVar != null) {
                int i13 = this.f۶۶۹۷f;
                int i14 = dVar.f۶۷۰۳a;
                int i15 = i14 - i13;
                L2.a aVar = dVar.f۶۷۰۸f;
                Y2.c cVar = new Y2.c(aVar, aVar, 10);
                if (i15 == arrayList2.size()) {
                    this.f۶۶۹۶e = cVar;
                }
                arrayList2.add(i15, cVar);
                if (this.f۶۶۹۴c == 0 && a(dVar.f۶۷۰۷e)) {
                    int i16 = i14 - this.f۶۶۹۷f;
                    Y2.c cVar2 = new Y2.c(aVar, aVar, 1);
                    if (i16 == arrayList2.size()) {
                        this.f۶۶۹۶e = cVar2;
                    }
                    arrayList2.add(i16, cVar2);
                }
                this.f۶۷۰۱j = false;
            } else {
                int i17 = this.f۶۶۹۴c;
                if (i17 == 0 && !this.f۶۷۰۱j) {
                    throw new J2.b(null, null, "mapping values are not allowed here", bVar.c(), null);
                }
                if (i17 == 0 && a(bVar.f۶۵۴۸j)) {
                    L2.a aVarC10 = bVar.c();
                    b(new Y2.c(aVarC10, aVarC10, 1));
                }
                this.f۶۷۰۱j = this.f۶۶۹۴c == 0;
                m();
            }
            L2.a aVarC11 = bVar.c();
            bVar.b(1);
            b(new Y2.c(aVarC11, bVar.c(), 11));
            return;
        }
        int iD10 = bVar.d();
        a aVar2 = a.f۶۶۸۳g;
        if (!((aVar2.b(iD10, "-?:,[]{}#&*!|>'\"%@`") ^ true) || (aVar2.c(bVar.e(1)) && (iD10 == 45 || (this.f۶۶۹۴c == 0 && "?:".indexOf(iD10) != -1))))) {
            String strValueOf = String.valueOf(Character.toChars(iD));
            HashMap map = f۶۶۹۰m;
            for (Character ch : map.keySet()) {
                if (((String) map.get(ch)).equals(strValueOf)) {
                    strValueOf = "\\" + ch;
                    if (iD == 9) {
                        strValueOf = strValueOf + "(TAB)";
                    }
                    throw new J2.b("while scanning for the next token", null, "found character '" + strValueOf + "' that cannot start any token. (Do not use " + strValueOf + " for indentation)", bVar.c(), null);
                }
            }
            if (iD == 9) {
                strValueOf = strValueOf + "(TAB)";
            }
            throw new J2.b("while scanning for the next token", null, "found character '" + strValueOf + "' that cannot start any token. (Do not use " + strValueOf + " for indentation)", bVar.c(), null);
        }
        n();
        this.f۶۷۰۱j = false;
        StringBuilder sb = new StringBuilder();
        L2.a aVarC12 = bVar.c();
        int i18 = this.f۶۶۹۸g + 1;
        String str2 = "";
        L2.a aVarC13 = aVarC12;
        for (i3 = 35; bVar.d() != i3; i3 = 35) {
            int i19 = 0;
            while (true) {
                int iE3 = bVar.e(i19);
                a aVar3 = a.f۶۶۸۳g;
                if (!aVar3.a(iE3)) {
                    if (iE3 != 58) {
                        if (this.f۶۶۹۴c != 0) {
                        }
                        i19++;
                    } else if (!aVar3.b(bVar.e(i19 + 1), this.f۶۶۹۴c != 0 ? ",[]{}" : "")) {
                        if (this.f۶۶۹۴c != 0 || ",?[]{}".indexOf(iE3) == -1) {
                            i19++;
                        }
                    }
                }
            }
            if (i19 != 0) {
                this.f۶۷۰۱j = false;
                sb.append(str2);
                sb.append(bVar.g(i19));
                aVarC13 = bVar.c();
                int i20 = 0;
                while (true) {
                    if (bVar.e(i20) == 32 || bVar.e(i20) == 9) {
                        i20++;
                    } else {
                        String strG2 = bVar.g(i20);
                        String strT = t();
                        if (strT.length() != 0) {
                            this.f۶۷۰۱j = true;
                            String strF = bVar.f(3);
                            if (!"---".equals(strF) && (!"...".equals(strF) || !a.f۶۶۸۳g.a(bVar.e(3)))) {
                                StringBuilder sb2 = new StringBuilder();
                                while (true) {
                                    if (bVar.d() == 32) {
                                        bVar.b(1);
                                    } else {
                                        String strT2 = t();
                                        if (strT2.length() != 0) {
                                            sb2.append(strT2);
                                            String strF2 = bVar.f(3);
                                            if ("---".equals(strF2) || ("...".equals(strF2) && a.f۶۶۸۳g.a(bVar.e(3)))) {
                                            }
                                        } else if ("\n".equals(strT)) {
                                            strG2 = sb2.length() == 0 ? " " : sb2.toString();
                                        } else {
                                            strG2 = strT + ((Object) sb2);
                                        }
                                    }
                                }
                            }
                            str2 = "";
                            if (str2.length() == 0 && bVar.d() != 35 && (this.f۶۶۹۴c != 0 || bVar.f۶۵۴۸j >= i18)) {
                            }
                        }
                        str2 = strG2;
                        if (str2.length() == 0) {
                        }
                    }
                }
            }
            b(new g(sb.toString(), true, aVarC12, aVarC13, H2.b.PLAIN));
        }
        b(new g(sb.toString(), true, aVarC12, aVarC13, H2.b.PLAIN));
    }

    public final k j() {
        this.f۶۶۹۷f++;
        return (k) this.f۶۶۹۵d.remove(0);
    }

    public final boolean k() {
        if (this.f۶۶۹۳b) {
            return false;
        }
        if (this.f۶۶۹۵d.isEmpty()) {
            return true;
        }
        x();
        LinkedHashMap linkedHashMap = this.f۶۷۰۲k;
        return (!linkedHashMap.isEmpty() ? ((d) linkedHashMap.values().iterator().next()).f۶۷۰۳a : -1) == this.f۶۶۹۷f;
    }

    public final k l() {
        while (k()) {
            i();
        }
        return (k) this.f۶۶۹۵d.get(0);
    }

    public final void m() {
        d dVar = (d) this.f۶۷۰۲k.remove(Integer.valueOf(this.f۶۶۹۴c));
        if (dVar == null || !dVar.f۶۷۰۴b) {
            return;
        }
        throw new J2.b("while scanning a simple key", dVar.f۶۷۰۸f, "could not find expected ':'", this.f۶۶۹۲a.c(), null);
    }

    public final void n() {
        int i3 = this.f۶۶۹۴c;
        U2.b bVar = this.f۶۶۹۲a;
        boolean z3 = i3 == 0 && this.f۶۶۹۸g == bVar.f۶۵۴۸j;
        boolean z4 = this.f۶۷۰۱j;
        if (!z4 && z3) {
            throw new L2.b("A simple key is required only if it is the first token in the current line");
        }
        if (z4) {
            m();
            this.f۶۷۰۲k.put(Integer.valueOf(this.f۶۶۹۴c), new d(this.f۶۶۹۵d.size() + this.f۶۶۹۷f, z3, bVar.f۶۵۴۵g, bVar.f۶۵۴۷i, bVar.f۶۵۴۸j, bVar.c()));
        }
    }

    public final k o(boolean z3) {
        int iE;
        a aVar;
        U2.b bVar = this.f۶۶۹۲a;
        L2.a aVarC = bVar.c();
        String str = bVar.d() == 42 ? "alias" : "anchor";
        bVar.b(1);
        int i3 = 0;
        while (true) {
            iE = bVar.e(i3);
            aVar = a.f۶۶۸۳g;
            if (!(!aVar.b(iE, ":,[]{}/.*&"))) {
                break;
            }
            i3++;
        }
        if (i3 == 0) {
            String strValueOf = String.valueOf(Character.toChars(iE));
            throw new J2.b("while scanning an ".concat(str), aVarC, "unexpected character found " + strValueOf + "(" + iE + ")", bVar.c(), null);
        }
        String strG = bVar.g(i3);
        int iD = bVar.d();
        if (!(true ^ aVar.b(iD, "?:,]}%@`"))) {
            L2.a aVarC2 = bVar.c();
            return z3 ? new Y2.b(strG, aVarC, aVarC2) : new Y2.a(strG, aVarC, aVarC2);
        }
        String strValueOf2 = String.valueOf(Character.toChars(iD));
        throw new J2.b("while scanning an ".concat(str), aVarC, "unexpected character found " + strValueOf2 + "(" + iD + ")", bVar.c(), null);
    }

    public final Object[] p(int i3) {
        StringBuilder sb = new StringBuilder();
        U2.b bVar = this.f۶۶۹۲a;
        L2.a aVarC = bVar.c();
        for (int i4 = bVar.f۶۵۴۸j; i4 < i3 && bVar.d() == 32; i4++) {
            bVar.b(1);
        }
        while (true) {
            String strT = t();
            if (strT.length() == 0) {
                return new Object[]{sb.toString(), aVarC};
            }
            sb.append(strT);
            aVarC = bVar.c();
            for (int i5 = bVar.f۶۵۴۸j; i5 < i3 && bVar.d() == 32; i5++) {
                bVar.b(1);
            }
        }
    }

    public final e q(int i3) {
        U2.b bVar = this.f۶۶۹۲a;
        L2.a aVarC = bVar.c();
        bVar.b(1);
        int i4 = 0;
        while (a.f۶۶۸۱e.c(bVar.e(i4))) {
            i4++;
        }
        return new e(i3, bVar.g(i4), aVarC, bVar.c());
    }

    public final String r(L2.a aVar) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            U2.b bVar = this.f۶۶۹۲a;
            String strF = bVar.f(3);
            if (("---".equals(strF) || "...".equals(strF)) && a.f۶۶۸۳g.a(bVar.e(3))) {
                throw new J2.b("while scanning a quoted scalar", aVar, "found unexpected document separator", bVar.c(), null);
            }
            while (" \t".indexOf(bVar.d()) != -1) {
                bVar.b(1);
            }
            String strT = t();
            if (strT.length() == 0) {
                return sb.toString();
            }
            sb.append(strT);
        }
    }

    public final String s(boolean z3, L2.a aVar) {
        U2.b bVar;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i3 = 0;
            while (true) {
                a aVar2 = a.f۶۶۸۳g;
                bVar = this.f۶۶۹۲a;
                if (!(!aVar2.b(bVar.e(i3), "'\"\\"))) {
                    break;
                }
                i3++;
            }
            if (i3 != 0) {
                sb.append(bVar.g(i3));
            }
            int iD = bVar.d();
            if (!z3 && iD == 39 && bVar.e(1) == 39) {
                sb.append("'");
                bVar.b(2);
            } else if ((z3 && iD == 39) || (!z3 && "\"\\".indexOf(iD) != -1)) {
                sb.appendCodePoint(iD);
                bVar.b(1);
            } else {
                if (!z3 || iD != 92) {
                    break;
                }
                bVar.b(1);
                int iD2 = bVar.d();
                if (!Character.isSupplementaryCodePoint(iD2)) {
                    HashMap map = f۶۶۹۰m;
                    char c3 = (char) iD2;
                    if (map.containsKey(Character.valueOf(c3))) {
                        sb.append((String) map.get(Character.valueOf(c3)));
                        bVar.b(1);
                    }
                }
                if (!Character.isSupplementaryCodePoint(iD2)) {
                    HashMap map2 = f۶۶۹۱n;
                    char c4 = (char) iD2;
                    if (map2.containsKey(Character.valueOf(c4))) {
                        int iIntValue = ((Integer) map2.get(Character.valueOf(c4))).intValue();
                        bVar.b(1);
                        String strF = bVar.f(iIntValue);
                        if (f۶۶۸۹l.matcher(strF).find()) {
                            throw new J2.b("while scanning a double-quoted scalar", aVar, "expected escape sequence of " + iIntValue + " hexadecimal numbers, but found: " + strF, bVar.c(), null);
                        }
                        try {
                            sb.append(new String(Character.toChars(Integer.parseInt(strF, 16))));
                            bVar.b(iIntValue);
                        } catch (IllegalArgumentException unused) {
                            throw new J2.b("while scanning a double-quoted scalar", aVar, "found unknown escape character ".concat(strF), bVar.c(), null);
                        }
                    }
                }
                if (t().length() == 0) {
                    throw new J2.b("while scanning a double-quoted scalar", aVar, "found unknown escape character " + String.valueOf(Character.toChars(iD2)) + "(" + iD2 + ")", bVar.c(), null);
                }
                sb.append(r(aVar));
            }
        }
        return sb.toString();
    }

    public final String t() {
        U2.b bVar = this.f۶۶۹۲a;
        int iD = bVar.d();
        if (iD != 13 && iD != 10 && iD != 133) {
            if (iD != 8232 && iD != 8233) {
                return "";
            }
            bVar.b(1);
            return String.valueOf(Character.toChars(iD));
        }
        if (iD == 13 && 10 == bVar.e(1)) {
            bVar.b(2);
            return "\n";
        }
        bVar.b(1);
        return "\n";
    }

    public final String u(String str, L2.a aVar) {
        U2.b bVar = this.f۶۶۹۲a;
        int iD = bVar.d();
        if (iD != 33) {
            String strValueOf = String.valueOf(Character.toChars(iD));
            throw new J2.b("while scanning a ".concat(str), aVar, "expected '!', but found " + strValueOf + "(" + iD + ")", bVar.c(), null);
        }
        int i3 = 1;
        int iE = bVar.e(1);
        if (iE != 32) {
            int i4 = 1;
            while (a.f۶۶۸۵i.a(iE)) {
                i4++;
                iE = bVar.e(i4);
            }
            if (iE != 33) {
                bVar.b(i4);
                String strValueOf2 = String.valueOf(Character.toChars(iE));
                throw new J2.b("while scanning a ".concat(str), aVar, "expected '!', but found " + strValueOf2 + "(" + iE + ")", bVar.c(), null);
            }
            i3 = 1 + i4;
        }
        return bVar.g(i3);
    }

    public final String v(String str, L2.a aVar) {
        StringBuilder sb = new StringBuilder();
        U2.b bVar = this.f۶۶۹۲a;
        int iE = bVar.e(0);
        int i3 = 0;
        while (a.f۶۶۸۴h.a(iE)) {
            if (iE == 37) {
                sb.append(bVar.g(i3));
                int i4 = 1;
                while (bVar.e(i4 * 3) == 37) {
                    i4++;
                }
                L2.a aVarC = bVar.c();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i4);
                while (bVar.d() == 37) {
                    bVar.b(1);
                    try {
                        byteBufferAllocate.put((byte) Integer.parseInt(bVar.f(2), 16));
                        bVar.b(2);
                    } catch (NumberFormatException unused) {
                        int iD = bVar.d();
                        String strValueOf = String.valueOf(Character.toChars(iD));
                        int iE2 = bVar.e(1);
                        String strValueOf2 = String.valueOf(Character.toChars(iE2));
                        throw new J2.b("while scanning a ".concat(str), aVar, "expected URI escape sequence of 2 hexadecimal numbers, but found " + strValueOf + "(" + iD + ") and " + strValueOf2 + "(" + iE2 + ")", bVar.c(), null);
                    }
                }
                byteBufferAllocate.flip();
                try {
                    sb.append(Z2.a.f۶۸۸۲a.decode(byteBufferAllocate).toString());
                    i3 = 0;
                } catch (CharacterCodingException e3) {
                    throw new J2.b("while scanning a ".concat(str), aVar, "expected URI in UTF-8: " + e3.getMessage(), aVarC, null);
                }
            } else {
                i3++;
            }
            iE = bVar.e(i3);
        }
        if (i3 != 0) {
            sb.append(bVar.g(i3));
        }
        if (sb.length() != 0) {
            return sb.toString();
        }
        String strValueOf3 = String.valueOf(Character.toChars(iE));
        throw new J2.b("while scanning a ".concat(str), aVar, "expected URI, but found " + strValueOf3 + "(" + iE + ")", bVar.c(), null);
    }

    public final Integer w(L2.a aVar) {
        U2.b bVar = this.f۶۶۹۲a;
        int iD = bVar.d();
        if (Character.isDigit(iD)) {
            int i3 = 0;
            while (Character.isDigit(bVar.e(i3))) {
                i3++;
            }
            String strG = bVar.g(i3);
            if (i3 <= 3) {
                return Integer.valueOf(Integer.parseInt(strG));
            }
            throw new J2.b("while scanning a YAML directive", aVar, "found a number which cannot represent a valid version: ".concat(strG), bVar.c(), null);
        }
        throw new J2.b("while scanning a directive", aVar, "expected a digit, but found " + String.valueOf(Character.toChars(iD)) + "(" + iD + ")", bVar.c(), null);
    }

    public final void x() {
        LinkedHashMap linkedHashMap = this.f۶۷۰۲k;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i3 = dVar.f۶۷۰۶d;
            U2.b bVar = this.f۶۶۹۲a;
            if (i3 != bVar.f۶۵۴۷i || bVar.f۶۵۴۵g - dVar.f۶۷۰۵c > 1024) {
                if (dVar.f۶۷۰۴b) {
                    throw new J2.b("while scanning a simple key", dVar.f۶۷۰۸f, "could not find expected ':'", bVar.c(), null);
                }
                it.remove();
            }
        }
    }

    public final void y(int i3) {
        if (this.f۶۶۹۴c != 0) {
            return;
        }
        while (this.f۶۶۹۸g > i3) {
            L2.a aVarC = this.f۶۶۹۲a.c();
            this.f۶۶۹۸g = ((Integer) this.f۶۶۹۹h.b()).intValue();
            b(new Y2.c(aVarC, aVarC, 0));
        }
    }
}
