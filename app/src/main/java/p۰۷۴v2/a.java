package p۰۷۴v2;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Comparable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f۱۱۶۳۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f۱۱۶۳۱i;

    static {
        int i3 = b.f۱۱۶۳۲a;
        f۱۱۶۳۰h = Long.MAX_VALUE;
        f۱۱۶۳۱i = -9223372036854775805L;
    }

    public static final long a() {
        int i3 = ((int) 0) & 1;
        long j3 = f۱۱۶۳۱i;
        long j4 = f۱۱۶۳۰h;
        if (i3 == 1) {
            if (true ^ (0 == j4 || 0 == j3)) {
                return 0L;
            }
        }
        c cVar = c.MILLISECONDS;
        j.f(cVar, "unit");
        if (0 == j4) {
            return Long.MAX_VALUE;
        }
        if (0 == j3) {
            return Long.MIN_VALUE;
        }
        c cVar2 = i3 == 0 ? c.NANOSECONDS : cVar;
        j.f(cVar2, "sourceUnit");
        return cVar.f۱۱۶۳۶h.convert(0L, cVar2.f۱۱۶۳۶h);
    }
}
