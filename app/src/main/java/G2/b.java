package G2;

import A.k;
import F2.o;
import Z1.n;
import java.io.EOFException;
import java.util.ArrayList;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2.c f۲۵۱۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2.c f۲۵۲۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2.c f۲۵۲۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2.c f۲۵۲۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F2.c f۲۵۲۳e;

    static {
        F2.c cVar = F2.c.f۲۰۹۹k;
        f۲۵۱۹a = p۰۵۳o2.a.N("/");
        f۲۵۲۰b = p۰۵۳o2.a.N("\\");
        f۲۵۲۱c = p۰۵۳o2.a.N("/\\");
        f۲۵۲۲d = p۰۵۳o2.a.N(".");
        f۲۵۲۳e = p۰۵۳o2.a.N("..");
    }

    public static final int a(o oVar) {
        if (oVar.f۲۱۳۰h.b() == 0) {
            return -1;
        }
        F2.c cVar = oVar.f۲۱۳۰h;
        if (cVar.g(0) != 47) {
            if (cVar.g(0) != 92) {
                if (cVar.b() <= 2 || cVar.g(1) != 58 || cVar.g(2) != 92) {
                    return -1;
                }
                char cG = (char) cVar.g(0);
                return (('a' > cG || cG >= '{') && ('A' > cG || cG >= '[')) ? -1 : 3;
            }
            if (cVar.b() > 2 && cVar.g(1) == 92) {
                F2.c cVar2 = f۲۵۲۰b;
                j.f(cVar2, "other");
                int iD = cVar.d(2, cVar2.f۲۱۰۰h);
                return iD == -1 ? cVar.b() : iD;
            }
        }
        return 1;
    }

    public static final o b(o oVar, o oVar2, boolean z3) {
        j.f(oVar, "<this>");
        j.f(oVar2, "child");
        if (a(oVar2) != -1 || oVar2.g() != null) {
            return oVar2;
        }
        F2.c cVarC = c(oVar);
        if (cVarC == null && (cVarC = c(oVar2)) == null) {
            cVarC = f(o.f۲۱۲۹i);
        }
        F2.a aVar = new F2.a();
        aVar.B(oVar.f۲۱۳۰h);
        if (aVar.f۲۰۹۸i > 0) {
            aVar.B(cVarC);
        }
        aVar.B(oVar2.f۲۱۳۰h);
        return d(aVar, z3);
    }

    public static final F2.c c(o oVar) {
        F2.c cVar = oVar.f۲۱۳۰h;
        F2.c cVar2 = f۲۵۱۹a;
        if (F2.c.e(cVar, cVar2) != -1) {
            return cVar2;
        }
        F2.c cVar3 = f۲۵۲۰b;
        if (F2.c.e(oVar.f۲۱۳۰h, cVar3) != -1) {
            return cVar3;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0115 A[EDGE_INSN: B:104:0x0115->B:87:0x0115 BREAK  A[LOOP:1: B:54:0x00a4->B:66:0x00d3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0102  */
    /* JADX WARN: Code duplicated, block: B:82:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x011e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0135  */
    public static final o d(F2.a aVar, boolean z3) throws EOFException {
        F2.c cVar;
        F2.c cVar2;
        char cA;
        boolean z4;
        ArrayList arrayList;
        boolean zJ;
        F2.c cVar3;
        int size;
        int i3;
        long jB;
        F2.c cVarI;
        F2.c cVar4;
        F2.a aVar2 = new F2.a();
        F2.c cVarE = null;
        int i4 = 0;
        while (true) {
            if (!aVar.e(f۲۵۱۹a)) {
                cVar = f۲۵۲۰b;
                if (!aVar.e(cVar)) {
                    break;
                }
            }
            byte bP = aVar.P();
            if (cVarE == null) {
                cVarE = e(bP);
            }
            i4++;
        }
        boolean z5 = i4 >= 2 && j.a(cVarE, cVar);
        F2.c cVar5 = f۲۵۲۱c;
        if (!z5) {
            if (i4 > 0) {
                j.c(cVarE);
            } else {
                long jB2 = aVar.b(cVar5);
                if (cVarE == null) {
                    cVarE = jB2 == -1 ? f(o.f۲۱۲۹i) : e(aVar.a(jB2));
                }
                if (j.a(cVarE, cVar)) {
                    cVar2 = cVarE;
                    if (aVar.f۲۰۹۸i >= 2 && aVar.a(1L) == 58 && (('a' <= (cA = (char) aVar.a(0L)) && cA < '{') || ('A' <= cA && cA < '['))) {
                        aVar2.q(aVar, jB2 == 2 ? 3L : 2L);
                    }
                } else {
                    cVar2 = cVarE;
                }
                cVarE = cVar2;
            }
            if (aVar2.f۲۰۹۸i > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            arrayList = new ArrayList();
            while (true) {
                zJ = aVar.J();
                cVar3 = f۲۵۲۲d;
                if (!zJ) {
                    break;
                }
                jB = aVar.b(cVar5);
                if (jB == -1) {
                    cVarI = aVar.i(aVar.f۲۰۹۸i);
                } else {
                    cVarI = aVar.i(jB);
                    aVar.P();
                }
                cVar4 = f۲۵۲۳e;
                if (j.a(cVarI, cVar4)) {
                    if (z4 || !arrayList.isEmpty()) {
                        if (z3 || (!z4 && (arrayList.isEmpty() || j.a(n.l0(arrayList), cVar4)))) {
                            arrayList.add(cVarI);
                        } else if ((!z5 || arrayList.size() != 1) && !arrayList.isEmpty()) {
                            arrayList.remove(Z1.o.R(arrayList));
                        }
                    }
                } else if (j.a(cVarI, cVar3) && !j.a(cVarI, F2.c.f۲۰۹۹k)) {
                    arrayList.add(cVarI);
                }
            }
            size = arrayList.size();
            for (i3 = 0; i3 < size; i3++) {
                if (i3 > 0) {
                    aVar2.B(cVarE);
                }
                aVar2.B((F2.c) arrayList.get(i3));
            }
            if (aVar2.f۲۰۹۸i == 0) {
                aVar2.B(cVar3);
            }
            return new o(aVar2.i(aVar2.f۲۰۹۸i));
        }
        j.c(cVarE);
        aVar2.B(cVarE);
        aVar2.B(cVarE);
        if (aVar2.f۲۰۹۸i > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zJ = aVar.J();
            cVar3 = f۲۵۲۲d;
            if (!zJ) {
                break;
                break;
            }
            jB = aVar.b(cVar5);
            if (jB == -1) {
                cVarI = aVar.i(aVar.f۲۰۹۸i);
            } else {
                cVarI = aVar.i(jB);
                aVar.P();
            }
            cVar4 = f۲۵۲۳e;
            if (j.a(cVarI, cVar4)) {
                if (z4) {
                    if (z3) {
                        arrayList.add(cVarI);
                    } else {
                        arrayList.add(cVarI);
                    }
                } else if (z3) {
                    arrayList.add(cVarI);
                } else {
                    arrayList.add(cVarI);
                }
            } else if (j.a(cVarI, cVar3)) {
            }
        }
        size = arrayList.size();
        while (i3 < size) {
            if (i3 > 0) {
                aVar2.B(cVarE);
            }
            aVar2.B((F2.c) arrayList.get(i3));
        }
        if (aVar2.f۲۰۹۸i == 0) {
            aVar2.B(cVar3);
        }
        return new o(aVar2.i(aVar2.f۲۰۹۸i));
    }

    public static final F2.c e(byte b3) {
        if (b3 == 47) {
            return f۲۵۱۹a;
        }
        if (b3 == 92) {
            return f۲۵۲۰b;
        }
        throw new IllegalArgumentException(k.d(b3, "not a directory separator: "));
    }

    public static final F2.c f(String str) {
        if (j.a(str, "/")) {
            return f۲۵۱۹a;
        }
        if (j.a(str, "\\")) {
            return f۲۵۲۰b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
