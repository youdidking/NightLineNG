package A2;

import java.util.concurrent.CancellationException;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: renamed from: A2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۰۰a extends CancellationException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient InterfaceC۰۹۱۷f f۱۰۴h;

    public C۰۰۰۰a(InterfaceC۰۹۱۷f r3) {
        super("Flow was aborted, no more elements needed");
        this.f۱۰۴h = r3;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
