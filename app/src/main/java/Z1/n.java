package Z1;

import B.C۰۰۲۶x;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends t {
    public static ArrayList A0(Collection collection) {
        p۰۴۵m2.j.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final List B0(Iterable iterable) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return A0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        x0(iterable, arrayList);
        return arrayList;
    }

    public static Set C0(Iterable iterable) {
        p۰۴۵m2.j.f(iterable, "<this>");
        boolean z3 = iterable instanceof Collection;
        y yVar = y.f۶۸۷۹h;
        if (!z3) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            x0(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size != 0) {
                return size != 1 ? linkedHashSet : Y0.d.N(linkedHashSet.iterator().next());
            }
            return yVar;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return yVar;
        }
        if (size2 == 1) {
            return Y0.d.N(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(D.R(collection.size()));
        x0(iterable, linkedHashSet2);
        return linkedHashSet2;
    }

    public static ArrayList a0(int i3, List list) {
        ArrayList arrayList;
        p۰۴۵m2.j.f(list, "<this>");
        if (i3 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException(A.k.e(i3, "size ", " must be greater than zero.").toString());
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            arrayList = new ArrayList((size / i3) + (size % i3 == 0 ? 0 : 1));
            int i4 = 0;
            while (i4 >= 0 && i4 < size) {
                int i5 = size - i4;
                if (i3 <= i5) {
                    i5 = i3;
                }
                ArrayList arrayList2 = new ArrayList(i5);
                for (int i6 = 0; i6 < i5; i6++) {
                    arrayList2.add(list.get(i6 + i4));
                }
                arrayList.add(arrayList2);
                i4 += i3;
            }
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            p۰۴۵m2.j.f(it, "iterator");
            Iterator itH = !it.hasNext() ? v.f۶۸۷۶h : p۰۶۷t2.i.h(new I(i3, i3, it, null));
            while (itH.hasNext()) {
                arrayList.add((List) itH.next());
            }
        }
        return arrayList;
    }

    public static boolean b0(Iterable iterable, Object obj) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return h0(iterable, obj) >= 0;
    }

    public static List c0(int i3, List list) {
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.e(i3, "Requested element count ", " is less than zero.").toString());
        }
        if (i3 == 0) {
            return z0(list);
        }
        int size = list.size() - i3;
        if (size <= 0) {
            return w.f۶۸۷۷h;
        }
        if (size == 1) {
            return X.d.F(l0(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i3 < size2) {
                arrayList.add(list.get(i3));
                i3++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i3);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static Object d0(Iterable iterable) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if (iterable instanceof List) {
            return e0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object e0(List list) {
        p۰۴۵m2.j.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object f0(List list) {
        p۰۴۵m2.j.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object g0(int i3, List list) {
        p۰۴۵m2.j.f(list, "<this>");
        if (i3 < 0 || i3 >= list.size()) {
            return null;
        }
        return list.get(i3);
    }

    public static int h0(Iterable iterable, Object obj) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i3 = 0;
        for (Object obj2 : iterable) {
            if (i3 < 0) {
                o.V();
                throw null;
            }
            if (p۰۴۵m2.j.a(obj, obj2)) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    public static final void i0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, p۰۴۱l2.c cVar) {
        p۰۴۵m2.j.f(iterable, "<this>");
        p۰۴۵m2.j.f(charSequence, "separator");
        p۰۴۵m2.j.f(charSequence2, "prefix");
        p۰۴۵m2.j.f(charSequence3, "postfix");
        p۰۴۵m2.j.f(charSequence4, "truncated");
        sb.append(charSequence2);
        int i4 = 0;
        for (Object obj : iterable) {
            i4++;
            if (i4 > 1) {
                sb.append(charSequence);
            }
            if (i3 >= 0 && i4 > i3) {
                break;
            } else {
                p۰۶۸u.k.c(sb, obj, cVar);
            }
        }
        if (i3 >= 0 && i4 > i3) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static /* synthetic */ void j0(Iterable iterable, StringBuilder sb, C۰۰۲۶x r10, int i3) {
        if ((i3 & 64) != 0) {
            r10 = null;
        }
        i0(iterable, sb, "\n", "", "", -1, "...", r10);
    }

    public static String k0(Iterable iterable, String str, String str2, String str3, p۰۴۱l2.c cVar, int i3) {
        if ((i3 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i3 & 2) != 0 ? "" : str2;
        String str6 = (i3 & 4) != 0 ? "" : str3;
        if ((i3 & 32) != 0) {
            cVar = null;
        }
        p۰۴۵m2.j.f(iterable, "<this>");
        p۰۴۵m2.j.f(str4, "separator");
        p۰۴۵m2.j.f(str5, "prefix");
        p۰۴۵m2.j.f(str6, "postfix");
        StringBuilder sb = new StringBuilder();
        i0(iterable, sb, str4, str5, str6, -1, "...", cVar);
        String string = sb.toString();
        p۰۴۵m2.j.e(string, "toString(...)");
        return string;
    }

    public static Object l0(List list) {
        p۰۴۵m2.j.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(o.R(list));
    }

    public static Object m0(List list) {
        p۰۴۵m2.j.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable n0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static Float o0(Iterable iterable) {
        p۰۴۵m2.j.f(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static ArrayList p0(Iterable iterable, Object obj) {
        p۰۴۵m2.j.f(iterable, "<this>");
        ArrayList arrayList = new ArrayList(p.W(iterable));
        boolean z3 = false;
        for (Object obj2 : iterable) {
            boolean z4 = true;
            if (!z3 && p۰۴۵m2.j.a(obj2, obj)) {
                z3 = true;
                z4 = false;
            }
            if (z4) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static ArrayList q0(Collection collection, Iterable iterable) {
        p۰۴۵m2.j.f(collection, "<this>");
        p۰۴۵m2.j.f(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            t.Y(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList r0(Collection collection, Object obj) {
        p۰۴۵m2.j.f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List s0(Iterable iterable) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return z0(iterable);
        }
        List listB0 = B0(iterable);
        Collections.reverse(listB0);
        return listB0;
    }

    public static List t0(Iterable iterable) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listB0 = B0(iterable);
            if (((ArrayList) listB0).size() > 1) {
                Collections.sort(listB0);
            }
            return listB0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return z0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        p۰۴۵m2.j.f(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return m.V(array);
    }

    public static List u0(Iterable iterable, Comparator comparator) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listB0 = B0(iterable);
            s.X(listB0, comparator);
            return listB0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return z0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        p۰۴۵m2.j.f(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return m.V(array);
    }

    public static List v0(int i3, List list) {
        p۰۴۵m2.j.f(list, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.e(i3, "Requested element count ", " is less than zero.").toString());
        }
        if (i3 == 0) {
            return w.f۶۸۷۷h;
        }
        if (i3 >= list.size()) {
            return z0(list);
        }
        if (i3 == 1) {
            return X.d.F(d0(list));
        }
        ArrayList arrayList = new ArrayList(i3);
        Iterator it = list.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i4++;
            if (i4 == i3) {
                break;
            }
        }
        return o.U(arrayList);
    }

    public static List w0(int i3, List list) {
        p۰۴۵m2.j.f(list, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(A.k.e(i3, "Requested element count ", " is less than zero.").toString());
        }
        if (i3 == 0) {
            return w.f۶۸۷۷h;
        }
        int size = list.size();
        if (i3 >= size) {
            return z0(list);
        }
        if (i3 == 1) {
            return X.d.F(l0(list));
        }
        ArrayList arrayList = new ArrayList(i3);
        if (list instanceof RandomAccess) {
            for (int i4 = size - i3; i4 < size; i4++) {
                arrayList.add(list.get(i4));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i3);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static final void x0(Iterable iterable, AbstractCollection abstractCollection) {
        p۰۴۵m2.j.f(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static int[] y0(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            iArr[i3] = ((Number) it.next()).intValue();
            i3++;
        }
        return iArr;
    }

    public static List z0(Iterable iterable) {
        p۰۴۵m2.j.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return o.U(B0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return w.f۶۸۷۷h;
        }
        if (size != 1) {
            return A0(collection);
        }
        return X.d.F(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }
}
