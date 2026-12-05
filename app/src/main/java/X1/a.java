package X1;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f۶۶۷۷c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f۶۶۷۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f۶۶۷۹b;

    @Override // X1.b
    public final Object get() {
        Object obj = this.f۶۶۷۹b;
        Object obj2 = f۶۶۷۷c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f۶۶۷۹b;
                    if (obj == obj2) {
                        obj = this.f۶۶۷۸a.get();
                        Object obj3 = this.f۶۶۷۹b;
                        if (obj3 != obj2 && obj3 != obj) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + obj + ". This is likely due to a circular dependency.");
                        }
                        this.f۶۶۷۹b = obj;
                        this.f۶۶۷۸a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
