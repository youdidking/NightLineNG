package p۰۸۲x2;

import android.os.Build;
import c2.a;
import c2.i;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p۰۷۸w2.C۰۸۷۹v;
import p۰۷۸w2.InterfaceC۰۸۸۰w;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a implements InterfaceC۰۸۸۰w {
    private volatile Object _preHandler;

    public b() {
        super(C۰۸۷۹v.f۱۱۷۶۱h);
        this._preHandler = this;
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۸۰w
    public void z(i iVar, Throwable th) {
        Method declaredMethod;
        int i3 = Build.VERSION.SDK_INT;
        if (26 > i3 || i3 >= 28) {
            return;
        }
        Object obj = this._preHandler;
        if (obj != this) {
            declaredMethod = (Method) obj;
        } else {
            try {
                declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
                if (!Modifier.isPublic(declaredMethod.getModifiers()) || !Modifier.isStatic(declaredMethod.getModifiers())) {
                    declaredMethod = null;
                }
            } catch (Throwable unused) {
            }
            this._preHandler = declaredMethod;
        }
        Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, null) : null;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
    }
}
