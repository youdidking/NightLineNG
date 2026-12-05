package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class F implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L[] f۷۲۷۸a;

    @Override // androidx.datastore.preferences.protobuf.L
    public final boolean a(Class cls) {
        for (L l3 : this.f۷۲۷۸a) {
            if (l3.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final W b(Class cls) {
        for (L l3 : this.f۷۲۷۸a) {
            if (l3.a(cls)) {
                return l3.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
