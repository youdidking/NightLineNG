package p۰۷۸w2;

/* JADX INFO: loaded from: classes.dex */
public final class L extends M {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f۱۱۶۸۴j;

    public L(long j3, Runnable runnable) {
        super(j3);
        this.f۱۱۶۸۴j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f۱۱۶۸۴j.run();
    }

    @Override // p۰۷۸w2.M
    public final String toString() {
        return super.toString() + this.f۱۱۶۸۴j;
    }
}
