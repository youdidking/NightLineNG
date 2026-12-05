package androidx.datastore.preferences.protobuf;

import java.util.Collections;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۷۵m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C۰۴۷۵m f۷۳۸۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۴۷۵m f۷۳۸۸b;

    static {
        C۰۴۷۵m r3 = new C۰۴۷۵m();
        Collections.emptyMap();
        f۷۳۸۸b = r3;
    }

    public static C۰۴۷۵m a() {
        C۰۴۷۵m r3 = f۷۳۸۷a;
        if (r3 == null) {
            synchronized (C۰۴۷۵m.class) {
                try {
                    r3 = f۷۳۸۷a;
                    if (r3 == null) {
                        Class cls = AbstractC۰۴۷۴l.f۷۳۸۵a;
                        C۰۴۷۵m r4 = null;
                        if (cls != null) {
                            try {
                                r4 = (C۰۴۷۵m) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (r4 == null) {
                            r4 = f۷۳۸۸b;
                        }
                        f۷۳۸۷a = r4;
                        r3 = r4;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return r3;
    }
}
