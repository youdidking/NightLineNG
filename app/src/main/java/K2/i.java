package K2;

import B.X;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f۴۳۶۷o = new f();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HashMap f۴۳۶۸p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[][] f۴۳۶۹q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f۴۳۷۰r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Pattern f۴۳۷۱s;

    static {
        HashMap map = new HashMap();
        f۴۳۶۸p = map;
        Boolean bool = Boolean.TRUE;
        map.put("yes", bool);
        Boolean bool2 = Boolean.FALSE;
        map.put("no", bool2);
        map.put("true", bool);
        map.put("false", bool2);
        map.put("on", bool);
        map.put("off", bool2);
        f۴۳۶۹q = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 17, 2);
        int[] iArr = {2, 8, 10, 16};
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = iArr[i3];
            f۴۳۶۹q[i4] = new int[]{Integer.toString(Integer.MAX_VALUE, i4).length(), Long.toString(Long.MAX_VALUE, i4).length()};
        }
        f۴۳۷۰r = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)(?:(?:[Tt]|[ \t]+)([0-9][0-9]?):([0-9][0-9]):([0-9][0-9])(?:\\.([0-9]*))?(?:[ \t]*(?:Z|([-+][0-9][0-9]?)(?::([0-9][0-9])?)?))?)?$");
        f۴۳۷۱s = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)$");
    }

    public i(X x3) {
        super(x3);
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۷m, new g(this, 4));
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۶l, new g(this, 1));
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۳i, new g(this, 3));
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۴j, new g(this, 2));
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۲h, new g(this, 0));
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۵k, new g());
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۱g, new g(this, 5));
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۰f, new g(this, 6));
        this.f۴۳۵۱b.put(S2.i.f۶۴۱۹e, new h(this, 2));
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۸n, new g(this, 7));
        this.f۴۳۵۱b.put(S2.i.f۶۴۲۹o, new h(this, 1));
        this.f۴۳۵۱b.put(S2.i.f۶۴۳۰p, new h(this, 0));
        HashMap map = this.f۴۳۵۱b;
        f fVar = f۴۳۶۷o;
        map.put(null, fVar);
        this.f۴۳۵۰a.put(S2.e.f۶۴۰۸h, fVar);
        this.f۴۳۵۰a.put(S2.e.f۶۴۰۹i, fVar);
        this.f۴۳۵۰a.put(S2.e.f۶۴۱۰j, fVar);
    }

    public static Number d(i iVar, int i3, String str, int i4) {
        iVar.getClass();
        int length = str != null ? str.length() : 0;
        if (i3 < 0) {
            str = "-" + str;
        }
        int[][] iArr = f۴۳۶۹q;
        int[] iArr2 = i4 < iArr.length ? iArr[i4] : null;
        if (iArr2 == null || length <= iArr2[0]) {
            try {
                try {
                    return Integer.valueOf(str, i4);
                } catch (NumberFormatException unused) {
                    return new BigInteger(str, i4);
                }
            } catch (NumberFormatException unused2) {
                return Long.valueOf(str, i4);
            }
        }
        if (length > iArr2[1]) {
            return new BigInteger(str, i4);
        }
        try {
            return Long.valueOf(str, i4);
        } catch (NumberFormatException unused3) {
            return new BigInteger(str, i4);
        }
    }

    public final void e(S2.c cVar, Map map) {
        g(cVar);
        for (S2.f fVar : cVar.f۶۴۰۰g) {
            S2.d dVar = fVar.f۶۴۱۳a;
            Object objA = a(dVar);
            if (objA != null) {
                try {
                    objA.hashCode();
                } catch (Exception e3) {
                    throw new J2.b("while constructing a mapping", cVar.f۶۴۰۳b, "found unacceptable key " + objA, fVar.f۶۴۱۳a.f۶۴۰۳b, e3);
                }
            }
            Object objA2 = a(fVar.f۶۴۱۴b);
            if (dVar.f۶۴۰۶e) {
                this.f۴۳۶۲m.getClass();
                throw new L2.b("Recursive key for mapping is detected but it is not configured to be allowed.");
            }
            map.put(objA, objA2);
        }
    }

    public final void f(S2.c cVar, Set set) {
        g(cVar);
        for (S2.f fVar : cVar.f۶۴۰۰g) {
            S2.d dVar = fVar.f۶۴۱۳a;
            Object objA = a(dVar);
            if (objA != null) {
                try {
                    objA.hashCode();
                } catch (Exception e3) {
                    throw new J2.b("while constructing a Set", cVar.f۶۴۰۳b, "found unacceptable key " + objA, fVar.f۶۴۱۳a.f۶۴۰۳b, e3);
                }
            }
            if (dVar.f۶۴۰۶e) {
                this.f۴۳۵۶g.add(0, new b(set, objA));
            } else {
                set.add(objA);
            }
        }
    }

    public final void g(S2.c cVar) {
        List<S2.f> list = cVar.f۶۴۰۰g;
        HashMap map = new HashMap(list.size());
        TreeSet treeSet = new TreeSet();
        int i3 = 0;
        for (S2.f fVar : list) {
            S2.d dVar = fVar.f۶۴۱۳a;
            if (!dVar.f۶۴۰۲a.equals(S2.i.f۶۴۱۸d)) {
                Object objA = a(dVar);
                if (objA != null && dVar.f۶۴۰۶e) {
                    this.f۴۳۶۲m.getClass();
                    throw new L2.b("Recursive key for mapping is detected but it is not configured to be allowed.");
                }
                Integer num = (Integer) map.put(objA, Integer.valueOf(i3));
                if (num == null) {
                    continue;
                } else {
                    if (!this.f۴۳۵۹j) {
                        throw new e("while constructing a mapping", cVar.f۶۴۰۳b, "found duplicate key " + objA, fVar.f۶۴۱۳a.f۶۴۰۳b, null);
                    }
                    treeSet.add(num);
                }
            }
            i3++;
        }
        Iterator itDescendingIterator = treeSet.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            list.remove(((Integer) itDescendingIterator.next()).intValue());
        }
        if (cVar.f۶۴۰۱h) {
            HashMap map2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            h(cVar, true, map2, arrayList);
            cVar.f۶۴۰۰g = arrayList;
        }
    }

    public final void h(S2.c cVar, boolean z3, HashMap map, ArrayList arrayList) {
        Iterator it = cVar.f۶۴۰۰g.iterator();
        while (it.hasNext()) {
            S2.f fVar = (S2.f) it.next();
            S2.d dVar = fVar.f۶۴۱۳a;
            if (dVar.f۶۴۰۲a.equals(S2.i.f۶۴۱۸d)) {
                it.remove();
                S2.d dVar2 = fVar.f۶۴۱۴b;
                int iOrdinal = dVar2.a().ordinal();
                L2.a aVar = cVar.f۶۴۰۳b;
                if (iOrdinal == 1) {
                    for (S2.d dVar3 : ((S2.h) dVar2).f۶۴۱۶g) {
                        if (!(dVar3 instanceof S2.c)) {
                            throw new J2.b("while constructing a mapping", aVar, "expected a mapping for merging, but found " + dVar3.a(), dVar3.f۶۴۰۳b, null);
                        }
                        h((S2.c) dVar3, false, map, arrayList);
                    }
                } else {
                    if (iOrdinal != 2) {
                        throw new J2.b("while constructing a mapping", aVar, "expected a mapping or list of mappings for merging, but found " + dVar2.a(), dVar2.f۶۴۰۳b, null);
                    }
                    h((S2.c) dVar2, false, map, arrayList);
                }
            } else {
                Object objA = a(dVar);
                if (!map.containsKey(objA)) {
                    arrayList.add(fVar);
                    map.put(objA, Integer.valueOf(arrayList.size() - 1));
                } else if (z3) {
                    arrayList.set(((Integer) map.get(objA)).intValue(), fVar);
                }
            }
        }
    }
}
