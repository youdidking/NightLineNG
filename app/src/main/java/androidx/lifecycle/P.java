package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class P extends S {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static P f۷۴۸۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2.d f۷۴۸۵d = new V2.d(11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f۷۴۸۶b;

    public P(Application application) {
        this.f۷۴۸۶b = application;
    }

    @Override // androidx.lifecycle.S, androidx.lifecycle.Q
    public final O a(Class cls) {
        Application application = this.f۷۴۸۶b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.S, androidx.lifecycle.Q
    public final O b(Class cls, p1.c cVar) {
        if (this.f۷۴۸۶b != null) {
            return a(cls);
        }
        Application application = (Application) cVar.f۹۹۹۳a.get(f۷۴۸۵d);
        if (application != null) {
            return d(cls, application);
        }
        if (AbstractC۰۴۸۸a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return X.d.v(cls);
    }

    public final O d(Class cls, Application application) {
        if (!AbstractC۰۴۸۸a.class.isAssignableFrom(cls)) {
            return X.d.v(cls);
        }
        try {
            O o3 = (O) cls.getConstructor(Application.class).newInstance(application);
            p۰۴۵m2.j.e(o3, "{\n                try {\n…          }\n            }");
            return o3;
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        }
    }
}
