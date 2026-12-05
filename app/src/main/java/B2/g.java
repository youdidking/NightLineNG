package B2;

/* JADX INFO: loaded from: classes.dex */
public final class g extends RuntimeException {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient c2.i f۶۰۰h;

    public g(c2.i iVar) {
        this.f۶۰۰h = iVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.f۶۰۰h.toString();
    }
}
