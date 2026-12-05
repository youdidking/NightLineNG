package p۰۸۲x2;

import Y0.d;
import Y1.i;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f۱۲۱۵۹a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object objS;
        try {
            objS = new d(a(Looper.getMainLooper()));
        } catch (Throwable th) {
            objS = d.s(th);
        }
        if (objS instanceof i) {
            objS = null;
        }
    }

    public static final Handler a(Looper looper) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        if (Build.VERSION.SDK_INT >= 28) {
            objNewInstance = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            j.d(objNewInstance, "null cannot be cast to non-null type android.os.Handler");
        } else {
            try {
                objNewInstance = Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        return (Handler) objNewInstance;
    }
}
