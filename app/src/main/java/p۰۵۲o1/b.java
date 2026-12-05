package p۰۵۲o1;

import H.AbstractC۰۲۰۹r0;
import H.Z0;
import Y0.d;
import Y1.a;
import Y1.i;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC۰۲۰۹r0 f۹۶۱۰a;

    static {
        Object objS;
        try {
            ClassLoader classLoader = InterfaceC۰۵۰۶t.class.getClassLoader();
            j.c(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC۰۲۰۹r0) {
                        objS = (AbstractC۰۲۰۹r0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i3] instanceof a)) {
                    i3++;
                }
                objS = null;
                break;
            }
        } catch (Throwable th) {
            objS = d.s(th);
        }
        AbstractC۰۲۰۹r0 z3 = (AbstractC۰۲۰۹r0) (objS instanceof i ? null : objS);
        if (z3 == null) {
            z3 = new Z0(a.f۹۶۰۹i);
        }
        f۹۶۱۰a = z3;
    }
}
