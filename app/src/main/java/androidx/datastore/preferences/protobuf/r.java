package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class r implements L {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f۷۴۰۸b = new r(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f۷۴۰۹a;

    public /* synthetic */ r(int i3) {
        this.f۷۴۰۹a = i3;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final boolean a(Class cls) {
        switch (this.f۷۴۰۹a) {
            case 0:
                return AbstractC۰۴۸۲u.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final W b(Class cls) {
        switch (this.f۷۴۰۹a) {
            case 0:
                if (!AbstractC۰۴۸۲u.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (W) AbstractC۰۴۸۲u.g(cls.asSubclass(AbstractC۰۴۸۲u.class)).f(3);
                } catch (Exception e3) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e3);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
