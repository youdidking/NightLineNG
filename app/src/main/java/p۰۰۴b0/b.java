package p۰۰۴b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f۷۷۱۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f۷۷۱۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f۷۷۱۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f۷۷۱۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f۷۷۱۵e = 0;

    static {
        long j3 = 3;
        long j4 = j3 << 32;
        f۷۷۱۱a = (((long) 0) & 4294967295L) | j4;
        f۷۷۱۲b = (((long) 1) & 4294967295L) | j4;
        f۷۷۱۳c = j4 | (((long) 2) & 4294967295L);
        f۷۷۱۴d = (j3 & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j3, long j4) {
        return j3 == j4;
    }

    public static String b(long j3) {
        if (a(j3, f۷۷۱۱a)) {
            return "Rgb";
        }
        if (a(j3, f۷۷۱۲b)) {
            return "Xyz";
        }
        if (a(j3, f۷۷۱۳c)) {
            return "Lab";
        }
        return a(j3, f۷۷۱۴d) ? "Cmyk" : "Unknown";
    }
}
