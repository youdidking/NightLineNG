package B0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: B0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۰۳۵g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۰۳۴f f۴۶۷a = new C۰۰۳۴f("", null, 6);

    public static final ArrayList a(List list, int i3, int i4) {
        if (i3 > i4) {
            throw new IllegalArgumentException(("start (" + i3 + ") should be less than or equal to end (" + i4 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = list.get(i5);
            C۰۰۳۲d r6 = (C۰۰۳۲d) obj;
            if (c(i3, i4, r6.f۴۶۰b, r6.f۴۶۱c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            C۰۰۳۲d r4 = (C۰۰۳۲d) arrayList.get(i6);
            arrayList2.add(new C۰۰۳۲d(r4.f۴۵۹a, Math.max(i3, r4.f۴۶۰b) - i3, Math.min(i4, r4.f۴۶۱c) - i3, r4.f۴۶۲d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final List b(C۰۰۳۴f r7, int i3, int i4) {
        List list;
        if (i3 == i4 || (list = r7.f۴۶۴b) == null) {
            return null;
        }
        if (i3 == 0 && i4 >= r7.f۴۶۳a.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = list.get(i5);
            C۰۰۳۲d r5 = (C۰۰۳۲d) obj;
            if (c(i3, i4, r5.f۴۶۰b, r5.f۴۶۱c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            C۰۰۳۲d r3 = (C۰۰۳۲d) arrayList.get(i6);
            arrayList2.add(new C۰۰۳۲d(X.k.s(r3.f۴۶۰b, i3, i4) - i3, X.k.s(r3.f۴۶۱c, i3, i4) - i3, r3.f۴۵۹a));
        }
        return arrayList2;
    }

    public static final boolean c(int i3, int i4, int i5, int i6) {
        if (Math.max(i3, i5) < Math.min(i4, i6)) {
            return true;
        }
        if (i3 <= i5 && i6 <= i4) {
            if (i4 != i6) {
                return true;
            }
            if ((i5 == i6) == (i3 == i4)) {
                return true;
            }
        }
        if (i5 <= i3 && i4 <= i6) {
            if (i6 != i4) {
                return true;
            }
            if ((i3 == i4) == (i5 == i6)) {
                return true;
            }
        }
        return false;
    }
}
