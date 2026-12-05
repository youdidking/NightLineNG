package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f۷۳۰۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final P f۷۳۰۹b;

    static {
        P p3 = null;
        try {
            p3 = (P) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f۷۳۰۸a = p3;
        f۷۳۰۹b = new P();
    }
}
