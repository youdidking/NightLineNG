package G2;

import A.k;
import E.Y;
import F2.n;
import F2.o;
import F2.s;
import F2.v;
import Z1.D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import p۰۴۵m2.j;
import p۰۴۵m2.q;
import p۰۴۵m2.t;
import p۰۴۵m2.u;
import p۰۶۷t2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f۲۵۱۸a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final LinkedHashMap a(ArrayList arrayList) {
        String str = o.f۲۱۲۹i;
        o oVarQ = n.q("/", false);
        Y1.g[] gVarArr = {new Y1.g(oVarQ, new f(oVarQ))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(D.R(1));
        D.T(linkedHashMap, gVarArr);
        for (f fVar : Z1.n.u0(arrayList, new g())) {
            if (((f) linkedHashMap.put(fVar.f۲۵۳۲a, fVar)) == null) {
                while (true) {
                    o oVar = fVar.f۲۵۳۲a;
                    o oVarC = oVar.c();
                    if (oVarC == null) {
                        break;
                    }
                    f fVar2 = (f) linkedHashMap.get(oVarC);
                    if (fVar2 != null) {
                        fVar2.f۲۵۳۹h.add(oVar);
                        break;
                    }
                    f fVar3 = new f(oVarC);
                    linkedHashMap.put(oVarC, fVar3);
                    fVar3.f۲۵۳۹h.add(oVar);
                    fVar = fVar3;
                }
            }
        }
        return linkedHashMap;
    }

    public static final String b(int i3) {
        i.b(16);
        String string = Integer.toString(i3, 16);
        j.e(string, "toString(this, checkRadix(radix))");
        return "0x".concat(string);
    }

    public static final f c(s sVar) throws IOException {
        Long lValueOf;
        int iH = sVar.H();
        if (iH != 33639248) {
            throw new IOException("bad zip: expected " + b(33639248) + " but was " + b(iH));
        }
        sVar.r(4L);
        short sA = sVar.a();
        int i3 = sA & 65535;
        if ((sA & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i3));
        }
        int iA = sVar.a() & 65535;
        short sA2 = sVar.a();
        int i4 = sA2 & 65535;
        short sA3 = sVar.a();
        int i5 = sA3 & 65535;
        if (i4 == -1) {
            lValueOf = null;
        } else {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.set(14, 0);
            gregorianCalendar.set(((i5 >> 9) & 127) + 1980, ((i5 >> 5) & 15) - 1, sA3 & 31, (i4 >> 11) & 31, (i4 >> 5) & 63, (sA2 & 31) << 1);
            lValueOf = Long.valueOf(gregorianCalendar.getTime().getTime());
        }
        Long l3 = lValueOf;
        sVar.H();
        t tVar = new t();
        tVar.f۹۳۱۱h = ((long) sVar.H()) & 4294967295L;
        t tVar2 = new t();
        tVar2.f۹۳۱۱h = ((long) sVar.H()) & 4294967295L;
        int iA2 = sVar.a() & 65535;
        int iA3 = sVar.a() & 65535;
        int iA4 = sVar.a() & 65535;
        sVar.r(8L);
        t tVar3 = new t();
        tVar3.f۹۳۱۱h = ((long) sVar.H()) & 4294967295L;
        String strB = sVar.b(iA2);
        if (p۰۷۱u2.g.z(strB, (char) 0)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j3 = tVar2.f۹۳۱۱h == 4294967295L ? 8 : 0L;
        if (tVar.f۹۳۱۱h == 4294967295L) {
            j3 += (long) 8;
        }
        if (tVar3.f۹۳۱۱h == 4294967295L) {
            j3 += (long) 8;
        }
        long j4 = j3;
        q qVar = new q();
        d(sVar, iA3, new h(qVar, j4, tVar2, sVar, tVar, tVar3));
        if (j4 > 0 && !qVar.f۹۳۰۸h) {
            throw new IOException("bad zip: zip64 extra required but absent");
        }
        String strB2 = sVar.b(iA4);
        String str = o.f۲۱۲۹i;
        return new f(n.q("/", false).d(strB), p۰۷۱u2.n.o(strB, "/", false), strB2, tVar.f۹۳۱۱h, tVar2.f۹۳۱۱h, iA, l3, tVar3.f۹۳۱۱h);
    }

    public static final void d(s sVar, int i3, p۰۴۱l2.e eVar) throws IOException {
        long j3 = i3;
        while (j3 != 0) {
            if (j3 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iA = sVar.a() & 65535;
            long jA = ((long) sVar.a()) & 65535;
            long j4 = j3 - ((long) 4);
            if (j4 < jA) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            sVar.e(jA);
            F2.a aVar = sVar.f۲۱۳۷i;
            long j5 = aVar.f۲۰۹۸i;
            eVar.invoke(Integer.valueOf(iA), Long.valueOf(jA));
            long j6 = (aVar.f۲۰۹۸i + jA) - j5;
            if (j6 < 0) {
                throw new IOException(k.d(iA, "unsupported zip: too many bytes processed for "));
            }
            if (j6 > 0) {
                aVar.r(j6);
            }
            j3 = j4 - jA;
        }
    }

    public static final F2.f e(s sVar, F2.f fVar) throws IOException {
        u uVar = new u();
        uVar.f۹۳۱۲h = fVar != null ? fVar.f۲۱۱۳e : null;
        u uVar2 = new u();
        u uVar3 = new u();
        int iH = sVar.H();
        if (iH != 67324752) {
            throw new IOException("bad zip: expected " + b(67324752) + " but was " + b(iH));
        }
        sVar.r(2L);
        short sA = sVar.a();
        int i3 = sA & 65535;
        if ((sA & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + b(i3));
        }
        sVar.r(18L);
        long jA = ((long) sVar.a()) & 65535;
        int iA = sVar.a() & 65535;
        sVar.r(jA);
        if (fVar == null) {
            sVar.r(iA);
            return null;
        }
        d(sVar, iA, new Y(sVar, uVar, uVar2, uVar3));
        return new F2.f(fVar.f۲۱۰۹a, fVar.f۲۱۱۰b, fVar.f۲۱۱۱c, (Long) uVar3.f۹۳۱۲h, (Long) uVar.f۹۳۱۲h, (Long) uVar2.f۹۳۱۲h);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:21:? A[RETURN, SYNTHETIC] */
    public static final int f(v vVar, int i3) {
        int i4;
        j.f(vVar, "<this>");
        int i5 = i3 + 1;
        int length = vVar.f۲۱۴۹l.length;
        int[] iArr = vVar.f۲۱۵۰m;
        j.f(iArr, "<this>");
        int i6 = length - 1;
        int i7 = 0;
        while (i7 <= i6) {
            i4 = (i7 + i6) >>> 1;
            int i8 = iArr[i4];
            if (i8 < i5) {
                i7 = i4 + 1;
            } else {
                if (i8 <= i5) {
                    if (i4 >= 0) {
                        return i4;
                    }
                    return ~i4;
                }
                i6 = i4 - 1;
            }
        }
        i4 = (-i7) - 1;
        if (i4 >= 0) {
            return i4;
        }
        return ~i4;
    }
}
