package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۴۶۵c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f۷۳۳۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f۷۳۳۳b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f۷۳۳۲a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f۷۳۳۳b = cls2 != null;
    }

    public static boolean a() {
        return (f۷۳۳۲a == null || f۷۳۳۳b) ? false : true;
    }
}
