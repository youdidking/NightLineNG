package p۰۳۸l;

import p۰۰۱a0.u;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class H {
    public static int a(float f3, int i3, int i4) {
        return (Float.hashCode(f3) + i3) * i4;
    }

    public static int b(int i3, int i4, long j3) {
        return (Long.hashCode(j3) + i3) * i4;
    }

    public static int c(int i3, int i4, boolean z3) {
        return (Boolean.hashCode(z3) + i3) * i4;
    }

    public static String d(int i3, String str, String str2, int i4) {
        return str + i3 + str2 + i4;
    }

    public static /* synthetic */ void e(int i3, String str) {
        if (i3 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = j.class.getName();
            int i4 = 0;
            while (!stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            while (stackTrace[i4].getClassName().equals(name)) {
                i4++;
            }
            StackTraceElement stackTraceElement = stackTrace[i4];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            j.i(nullPointerException, j.class.getName());
            throw nullPointerException;
        }
    }

    public static void f(long j3, StringBuilder sb, String str) {
        sb.append((Object) u.i(j3));
        sb.append(str);
    }

    public static /* synthetic */ void g(Object obj) {
        throw new ClassCastException();
    }

    public static /* synthetic */ void h(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ String i(int i3) {
        if (i3 == 1) {
            return "Measuring";
        }
        if (i3 == 2) {
            return "LookaheadMeasuring";
        }
        if (i3 == 3) {
            return "LayingOut";
        }
        if (i3 != 4) {
            return i3 != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }

    public static /* synthetic */ String j(int i3) {
        if (i3 == 1) {
            return "SUSPEND";
        }
        if (i3 != 2) {
            return i3 != 3 ? "null" : "DROP_LATEST";
        }
        return "DROP_OLDEST";
    }
}
