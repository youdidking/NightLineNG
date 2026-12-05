package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۸۹b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f۷۴۹۴a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f۷۴۹۵b;

    public C۰۴۸۹b(HashMap map) {
        this.f۷۴۹۵b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC۰۵۰۱n r3 = (EnumC۰۵۰۱n) entry.getValue();
            List arrayList = (List) this.f۷۴۹۴a.get(r3);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f۷۴۹۴a.put(r3, arrayList);
            }
            arrayList.add((C۰۴۹۰c) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC۰۵۰۶t r6, EnumC۰۵۰۱n r7, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C۰۴۹۰c r3 = (C۰۴۹۰c) list.get(size);
                r3.getClass();
                try {
                    int i3 = r3.f۷۴۹۶a;
                    Method method = r3.f۷۴۹۷b;
                    if (i3 == 0) {
                        method.invoke(obj, null);
                    } else if (i3 == 1) {
                        method.invoke(obj, r6);
                    } else if (i3 == 2) {
                        method.invoke(obj, r6, r7);
                    }
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Failed to call observer method", e4.getCause());
                }
            }
        }
    }
}
