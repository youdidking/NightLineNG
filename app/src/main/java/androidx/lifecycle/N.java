package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f۷۴۸۱a = Z1.o.S(Application.class, G.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f۷۴۸۲b = X.d.F(G.class);

    public static final Constructor a(Class cls, List list) {
        p۰۴۵m2.j.f(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        p۰۴۵m2.j.e(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            p۰۴۵m2.j.e(parameterTypes, "constructor.parameterTypes");
            List listM0 = Z1.m.m0(parameterTypes);
            if (list.equals(listM0)) {
                return constructor;
            }
            if (list.size() == listM0.size() && listM0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final O b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (O) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Failed to access " + cls, e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e4);
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e5.getCause());
        }
    }
}
