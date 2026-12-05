package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۹۱d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۴۹۱d f۷۴۹۸c = new C۰۴۹۱d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f۷۴۹۹a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f۷۵۰۰b = new HashMap();

    public static void b(HashMap map, C۰۴۹۰c r4, EnumC۰۵۰۱n r5, Class cls) {
        EnumC۰۵۰۱n r3 = (EnumC۰۵۰۱n) map.get(r4);
        if (r3 == null || r5 == r3) {
            if (r3 == null) {
                map.put(r4, r5);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + r4.f۷۴۹۷b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + r3 + ", new value " + r5);
    }

    public final C۰۴۸۹b a(Class cls, Method[] methodArr) {
        int i3;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f۷۴۹۹a;
        if (superclass != null) {
            C۰۴۸۹b r4 = (C۰۴۸۹b) map2.get(superclass);
            if (r4 == null) {
                r4 = a(superclass, null);
            }
            map.putAll(r4.f۷۴۹۵b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C۰۴۸۹b r8 = (C۰۴۸۹b) map2.get(cls2);
            if (r8 == null) {
                r8 = a(cls2, null);
            }
            for (Map.Entry entry : r8.f۷۴۹۵b.entrySet()) {
                b(map, (C۰۴۹۰c) entry.getKey(), (EnumC۰۵۰۱n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e3) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e3);
            }
        }
        boolean z3 = false;
        for (Method method : methodArr) {
            x xVar = (x) method.getAnnotation(x.class);
            if (xVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i3 = 0;
                } else {
                    if (!InterfaceC۰۵۰۶t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i3 = 1;
                }
                EnumC۰۵۰۱n r7 = xVar.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC۰۵۰۱n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (r7 != EnumC۰۵۰۱n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i3 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C۰۴۹۰c(i3, method), r7, cls);
                z3 = true;
            }
        }
        C۰۴۸۹b r14 = new C۰۴۸۹b(map);
        map2.put(cls, r14);
        this.f۷۵۰۰b.put(cls, Boolean.valueOf(z3));
        return r14;
    }
}
