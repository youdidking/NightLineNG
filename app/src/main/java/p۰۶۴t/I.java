package p۰۶۴t;

import p۰۳۱j.D;
import p۰۳۱j.x;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f۱۰۹۲۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f۱۰۹۳۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f۱۰۹۳۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f۱۰۹۳۲d;

    public I() {
        int i3 = D.f۸۵۵۱a;
        this.f۱۰۹۲۹a = new x(6);
        this.f۱۰۹۳۰b = new x(6);
    }

    public static final long a(I i3, long j3, long j4) {
        i3.getClass();
        if (j4 == 0) {
            return j3;
        }
        long j5 = 4;
        return (j3 / j5) + ((j4 / j5) * ((long) 3));
    }
}
