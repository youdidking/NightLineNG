package p۰۷۸w2;

import java.util.concurrent.CancellationException;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class Y extends CancellationException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient X f۱۱۷۰۱h;

    public Y(String str, Throwable th, X x3) {
        super(str);
        this.f۱۱۷۰۱h = x3;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Y) {
                Y y3 = (Y) obj;
                if (!j.a(y3.getMessage(), getMessage()) || !j.a(y3.f۱۱۷۰۱h, this.f۱۱۷۰۱h) || !j.a(y3.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        j.c(message);
        int iHashCode = (this.f۱۱۷۰۱h.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f۱۱۷۰۱h;
    }
}
