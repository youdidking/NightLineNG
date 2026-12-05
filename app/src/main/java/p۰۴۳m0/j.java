package p۰۴۳m0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends CancellationException {
    public j(long j3) {
        super("Timed out waiting for " + j3 + " ms");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(w.f۹۲۸۰b);
        return this;
    }
}
