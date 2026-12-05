package p۰۴۵m2;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۴۱l2.g;
import p۰۴۹n2.a;
import p۰۴۹n2.b;
import p۰۴۹n2.c;
import p۰۴۹n2.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static Collection a(Object obj) {
        if ((obj instanceof a) && !(obj instanceof b)) {
            f(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e3) {
            j.i(e3, x.class.getName());
            throw e3;
        }
    }

    public static List b(Object obj) {
        if ((obj instanceof a) && !(obj instanceof c)) {
            f(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e3) {
            j.i(e3, x.class.getName());
            throw e3;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof a) && !(obj instanceof d)) {
            f(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e3) {
            j.i(e3, x.class.getName());
            throw e3;
        }
    }

    public static void d(int i3, Object obj) {
        if (obj == null || e(i3, obj)) {
            return;
        }
        f(obj, "kotlin.jvm.functions.Function" + i3);
        throw null;
    }

    public static boolean e(int i3, Object obj) {
        int arity;
        if (!(obj instanceof Y1.c)) {
            return false;
        }
        if (obj instanceof g) {
            arity = ((g) obj).getArity();
        } else if (obj instanceof p۰۴۱l2.a) {
            arity = 0;
        } else if (obj instanceof p۰۴۱l2.c) {
            arity = 1;
        } else if (obj instanceof e) {
            arity = 2;
        } else if (obj instanceof f) {
            arity = 3;
        } else if (obj instanceof g) {
            arity = 4;
        } else {
            boolean z3 = obj instanceof P.a;
            if (z3) {
                arity = 5;
            } else if (z3) {
                arity = 6;
            } else if (z3) {
                arity = 7;
            } else if (z3) {
                arity = 8;
            } else if (z3) {
                arity = 9;
            } else if (z3) {
                arity = 10;
            } else if (z3) {
                arity = 11;
            } else if (z3) {
                arity = 13;
            } else if (z3) {
                arity = 14;
            } else if (z3) {
                arity = 15;
            } else if (z3) {
                arity = 16;
            } else if (z3) {
                arity = 17;
            } else if (z3) {
                arity = 18;
            } else if (z3) {
                arity = 19;
            } else if (z3) {
                arity = 20;
            } else {
                arity = z3 ? 21 : -1;
            }
        }
        return arity == i3;
    }

    public static void f(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        j.i(classCastException, x.class.getName());
        throw classCastException;
    }
}
