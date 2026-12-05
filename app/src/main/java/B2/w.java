package B2;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f۶۳۷a = 0;

    static {
        Object objS;
        Object objS2;
        Exception exc = new Exception();
        String simpleName = p۰۰۰a.a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objS = p۰۱۵e2.a.class.getCanonicalName();
        } catch (Throwable th) {
            objS = Y0.d.s(th);
        }
        if (Y1.j.a(objS) != null) {
            objS = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objS2 = w.class.getCanonicalName();
        } catch (Throwable th2) {
            objS2 = Y0.d.s(th2);
        }
        if (Y1.j.a(objS2) != null) {
            objS2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
