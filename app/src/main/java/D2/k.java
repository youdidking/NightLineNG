package D2;

import B2.AbstractC۰۰۴۱a;
import B2.y;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f۸۷۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f۸۷۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f۸۷۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f۸۷۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f۸۷۹e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f۸۸۰f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f۸۸۱g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f۸۸۲h;

    static {
        String property;
        int i3 = y.f۶۴۰a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f۸۷۵a = property;
        f۸۷۶b = AbstractC۰۰۴۱a.i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i4 = y.f۶۴۰a;
        if (i4 < 2) {
            i4 = 2;
        }
        f۸۷۷c = AbstractC۰۰۴۱a.j("kotlinx.coroutines.scheduler.core.pool.size", i4, 1, 0, 8);
        f۸۷۸d = AbstractC۰۰۴۱a.j("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f۸۷۹e = TimeUnit.SECONDS.toNanos(AbstractC۰۰۴۱a.i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f۸۸۰f = f.f۸۶۹a;
        f۸۸۱g = new i(0);
        f۸۸۲h = new i(1);
    }
}
