package p۰۲۴h;

import X.d;

/* JADX INFO: loaded from: classes.dex */
public final class b extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f۸۴۶۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f۸۴۶۹c = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۸۴۷۰a = new d();

    public static b Q() {
        if (f۸۴۶۸b != null) {
            return f۸۴۶۸b;
        }
        synchronized (b.class) {
            try {
                if (f۸۴۶۸b == null) {
                    f۸۴۶۸b = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f۸۴۶۸b;
    }
}
