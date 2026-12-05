package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f۷۲۸۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J f۷۲۸۷b;

    static {
        J j3 = null;
        try {
            j3 = (J) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f۷۲۸۶a = j3;
        f۷۲۸۷b = new J();
    }
}
