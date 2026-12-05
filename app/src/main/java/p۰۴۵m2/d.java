package p۰۴۵m2;

import Z1.D;
import Z1.o;
import Z1.p;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۴۱l2.g;
import p۰۶۳s2.b;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f۹۲۹۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f۹۲۹۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f۹۳۰۰d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f۹۳۰۱a;

    static {
        List listS = o.S(a.class, c.class, e.class, f.class, g.class, P.a.class, P.a.class, P.a.class, P.a.class, P.a.class, P.a.class, P.a.class, p۰۴۱l2.b.class, P.a.class, P.a.class, P.a.class, P.a.class, P.a.class, P.a.class, P.a.class, P.a.class, P.a.class, p۰۴۱l2.d.class);
        ArrayList arrayList = new ArrayList(p.W(listS));
        int i3 = 0;
        for (Object obj : listS) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                o.V();
                throw null;
            }
            arrayList.add(new Y1.g((Class) obj, Integer.valueOf(i3)));
            i3 = i4;
        }
        f۹۲۹۸b = D.U(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        j.e(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            j.c(str);
            sb.append(p۰۷۱u2.g.Z(str, '.', str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f۹۲۹۸b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        f۹۲۹۹c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(D.R(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, p۰۷۱u2.g.Z(str2, '.', str2));
        }
        f۹۳۰۰d = linkedHashMap;
    }

    public d(Class cls) {
        j.f(cls, "jClass");
        this.f۹۳۰۱a = cls;
    }

    @Override // p۰۴۵m2.c
    public final Class a() {
        return this.f۹۳۰۱a;
    }

    public final String b() {
        String str;
        String str2;
        Class cls = this.f۹۳۰۱a;
        j.f(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = f۹۳۰۰d;
            if (!zIsArray) {
                String str3 = (String) linkedHashMap.get(cls.getName());
                return str3 == null ? cls.getSimpleName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            str2 = enclosingMethod.getName() + '$';
        } else {
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                return p۰۷۱u2.g.X(simpleName, '$', simpleName);
            }
            str2 = enclosingConstructor.getName() + '$';
        }
        return p۰۷۱u2.g.Y(simpleName, str2, simpleName);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && Y0.d.E(this).equals(Y0.d.E((b) obj));
    }

    public final int hashCode() {
        return Y0.d.E(this).hashCode();
    }

    public final String toString() {
        return this.f۹۳۰۱a.toString() + " (Kotlin reflection is not available)";
    }
}
