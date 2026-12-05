package A2;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class p extends CancellationException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۴۴h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p() {
        super("The coroutine scope left the composition");
        this.f۱۴۴h = 1;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.f۱۴۴h) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 1:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 2:
                setStackTrace(T.a.f۶۴۴۰e);
                break;
            case 3:
                setStackTrace(new StackTraceElement[0]);
                break;
            case 4:
                setStackTrace(p۰۴۳m0.w.f۹۲۸۰b);
                break;
            default:
                setStackTrace(new StackTraceElement[0]);
                break;
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(String str, int i3) {
        super(str);
        this.f۱۴۴h = i3;
    }
}
