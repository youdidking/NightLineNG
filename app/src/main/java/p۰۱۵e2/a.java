package p۰۱۵e2;

import G0.C۰۱۷۲l;
import c2.d;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements d, d, Serializable {
    private final d completion;

    public a(d dVar) {
        this.completion = dVar;
    }

    public d create(d dVar) {
        j.f(dVar, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public d getCallerFrame() {
        d dVar = this.completion;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public final d getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int iIntValue;
        String strC;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str = null;
        if (eVar == null) {
            return null;
        }
        int iV = eVar.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i3 = iIntValue >= 0 ? eVar.l()[iIntValue] : -1;
        C۰۱۷۲l r3 = f.f۸۰۷۷b;
        C۰۱۷۲l r4 = f.f۸۰۷۶a;
        if (r3 == null) {
            try {
                C۰۱۷۲l r7 = new C۰۱۷۲l(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), 10);
                f.f۸۰۷۷b = r7;
                r3 = r7;
            } catch (Exception unused2) {
                f.f۸۰۷۷b = r4;
                r3 = r4;
            }
        }
        if (r3 != r4) {
            Method method = (Method) r3.f۲۴۴۱b;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = (Method) r3.f۲۴۴۲c;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = (Method) r3.f۲۴۴۳d;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = eVar.c();
        } else {
            strC = str + '/' + eVar.c();
        }
        return new StackTraceElement(strC, eVar.m(), eVar.f(), i3);
    }

    public abstract Object invokeSuspend(Object obj);

    @Override // c2.d
    public final void resumeWith(Object obj) {
        d dVar = this;
        while (true) {
            a aVar = (a) dVar;
            d dVar2 = aVar.completion;
            j.c(dVar2);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == p۰۱۱d2.a.f۸۰۵۰h) {
                    return;
                }
            } catch (Throwable th) {
                obj = Y0.d.s(th);
            }
            aVar.releaseIntercepted();
            if (!(dVar2 instanceof a)) {
                dVar2.resumeWith(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public d create(Object obj, d dVar) {
        j.f(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
