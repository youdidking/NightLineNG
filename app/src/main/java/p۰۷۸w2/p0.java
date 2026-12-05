package p۰۷۸w2;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f۱۱۷۴۴a = new ThreadLocal();

    public static P a() {
        ThreadLocal threadLocal = f۱۱۷۴۴a;
        P p3 = (P) threadLocal.get();
        if (p3 != null) {
            return p3;
        }
        C۰۸۶۲d r3 = new C۰۸۶۲d(Thread.currentThread());
        threadLocal.set(r3);
        return r3;
    }
}
