package androidx.datastore.preferences.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class C extends E {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class f۷۲۷۵c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    public static List d(int i3, long j3, Object obj) {
        List list;
        List list2 = (List) q0.f۷۴۰۳c.i(j3, obj);
        if (list2.isEmpty()) {
            List a3 = list2 instanceof B ? new A(i3) : new ArrayList(i3);
            q0.s(j3, obj, a3);
            return a3;
        }
        if (f۷۲۷۵c.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i3);
            arrayList.addAll(list2);
            list = arrayList;
        } else {
            if (!(list2 instanceof l0)) {
                return list2;
            }
            A a4 = new A(list2.size() + i3);
            a4.addAll((l0) list2);
            list = a4;
        }
        q0.s(j3, obj, list);
        return list;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void a(long j3, Object obj) {
        Object objUnmodifiableList;
        List list = (List) q0.f۷۴۰۳c.i(j3, obj);
        if (list instanceof B) {
            objUnmodifiableList = ((B) list).a();
        } else {
            if (f۷۲۷۵c.isAssignableFrom(list.getClass())) {
                return;
            } else {
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
        }
        q0.s(j3, obj, objUnmodifiableList);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void b(long j3, Object obj, Object obj2) {
        List list = (List) q0.f۷۴۰۳c.i(j3, obj2);
        List listD = d(list.size(), j3, obj);
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        q0.s(j3, obj, list);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final List c(long j3, Object obj) {
        return d(10, j3, obj);
    }
}
