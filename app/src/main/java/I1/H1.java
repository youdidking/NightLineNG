package I1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: loaded from: classes.dex */
public final class H1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f۳۴۸۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۳۴۹۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۳۴۹۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۳۴۹۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f۳۴۹۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۳۴۹۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۳۴۹۵g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f۳۴۹۶h;

    public H1(D d3, long j3, long j4, long j5, String str, long j6, int i3, String str2) {
        this.f۳۴۸۹a = d3;
        this.f۳۴۹۰b = j3;
        this.f۳۴۹۱c = j4;
        this.f۳۴۹۲d = j5;
        this.f۳۴۹۳e = str;
        this.f۳۴۹۴f = j6;
        this.f۳۴۹۵g = i3;
        this.f۳۴۹۶h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H1)) {
            return false;
        }
        H1 h1 = (H1) obj;
        return p۰۴۵m2.j.a(this.f۳۴۸۹a, h1.f۳۴۸۹a) && this.f۳۴۹۰b == h1.f۳۴۹۰b && this.f۳۴۹۱c == h1.f۳۴۹۱c && this.f۳۴۹۲d == h1.f۳۴۹۲d && p۰۴۵m2.j.a(this.f۳۴۹۳e, h1.f۳۴۹۳e) && this.f۳۴۹۴f == h1.f۳۴۹۴f && this.f۳۴۹۵g == h1.f۳۴۹۵g && p۰۴۵m2.j.a(this.f۳۴۹۶h, h1.f۳۴۹۶h);
    }

    public final int hashCode() {
        return this.f۳۴۹۶h.hashCode() + AbstractC۰۶۲۱j.a(this.f۳۴۹۵g, p۰۳۸l.H.b(A.k.b(p۰۳۸l.H.b(p۰۳۸l.H.b(p۰۳۸l.H.b(this.f۳۴۸۹a.hashCode() * 31, 31, this.f۳۴۹۰b), 31, this.f۳۴۹۱c), 31, this.f۳۴۹۲d), 31, this.f۳۴۹۳e), 31, this.f۳۴۹۴f), 31);
    }

    public final String toString() {
        return "StatePacket(state=" + this.f۳۴۸۹a + ", trafficUp=" + this.f۳۴۹۰b + ", trafficDown=" + this.f۳۴۹۱c + ", connectedSinceMs=" + this.f۳۴۹۲d + ", sender=" + this.f۳۴۹۳e + ", seq=" + this.f۳۴۹۴f + ", proxyHttpPort=" + this.f۳۴۹۵g + ", epoch=" + this.f۳۴۹۶h + ")";
    }
}
