package I1;

import p۰۴۲m.AbstractC۰۶۲۱j;

/* JADX INFO: renamed from: I1.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۶۵e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC۰۲۶۸f0 f۳۶۹۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f۳۶۹۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۳۶۹۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f۳۶۹۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T f۳۷۰۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۳۷۰۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f۳۷۰۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۳۷۰۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۳۷۰۴i;

    public C۰۲۶۵e0(EnumC۰۲۶۸f0 r3, U u3, int i3, String str, T t3, boolean z3, int i4, int i5, int i6) {
        p۰۴۵m2.j.f(r3, "transport");
        p۰۴۵m2.j.f(u3, "endpointSet");
        p۰۴۵m2.j.f(str, "sni");
        p۰۴۵m2.j.f(t3, "dnsPreset");
        this.f۳۶۹۶a = r3;
        this.f۳۶۹۷b = u3;
        this.f۳۶۹۸c = i3;
        this.f۳۶۹۹d = str;
        this.f۳۷۰۰e = t3;
        this.f۳۷۰۱f = z3;
        this.f۳۷۰۲g = i4;
        this.f۳۷۰۳h = i5;
        this.f۳۷۰۴i = i6;
    }

    public static C۰۲۶۵e0 a(C۰۲۶۵e0 r10, EnumC۰۲۶۸f0 r11, U u3, int i3, String str, T t3, boolean z3, int i4, int i5, int i6, int i7) {
        EnumC۰۲۶۸f0 r3 = (i7 & 1) != 0 ? r10.f۳۶۹۶a : r11;
        U u4 = (i7 & 2) != 0 ? r10.f۳۶۹۷b : u3;
        int i8 = (i7 & 4) != 0 ? r10.f۳۶۹۸c : i3;
        String str2 = (i7 & 8) != 0 ? r10.f۳۶۹۹d : str;
        T t4 = (i7 & 16) != 0 ? r10.f۳۷۰۰e : t3;
        boolean z4 = (i7 & 32) != 0 ? r10.f۳۷۰۱f : z3;
        int i9 = (i7 & 64) != 0 ? r10.f۳۷۰۲g : i4;
        int i10 = (i7 & 128) != 0 ? r10.f۳۷۰۳h : i5;
        int i11 = (i7 & 256) != 0 ? r10.f۳۷۰۴i : i6;
        r10.getClass();
        p۰۴۵m2.j.f(r3, "transport");
        p۰۴۵m2.j.f(u4, "endpointSet");
        p۰۴۵m2.j.f(str2, "sni");
        p۰۴۵m2.j.f(t4, "dnsPreset");
        return new C۰۲۶۵e0(r3, u4, i8, str2, t4, z4, i9, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۲۶۵e0)) {
            return false;
        }
        C۰۲۶۵e0 r5 = (C۰۲۶۵e0) obj;
        return this.f۳۶۹۶a == r5.f۳۶۹۶a && this.f۳۶۹۷b == r5.f۳۶۹۷b && this.f۳۶۹۸c == r5.f۳۶۹۸c && p۰۴۵m2.j.a(this.f۳۶۹۹d, r5.f۳۶۹۹d) && this.f۳۷۰۰e == r5.f۳۷۰۰e && this.f۳۷۰۱f == r5.f۳۷۰۱f && this.f۳۷۰۲g == r5.f۳۷۰۲g && this.f۳۷۰۳h == r5.f۳۷۰۳h && this.f۳۷۰۴i == r5.f۳۷۰۴i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۳۷۰۴i) + AbstractC۰۶۲۱j.a(this.f۳۷۰۳h, AbstractC۰۶۲۱j.a(this.f۳۷۰۲g, p۰۳۸l.H.c((this.f۳۷۰۰e.hashCode() + A.k.b(AbstractC۰۶۲۱j.a(this.f۳۶۹۸c, (this.f۳۶۹۷b.hashCode() + (this.f۳۶۹۶a.hashCode() * 31)) * 31, 31), 31, this.f۳۶۹۹d)) * 31, 31, this.f۳۷۰۱f), 31), 31);
    }

    public final String toString() {
        return "MasqueSettings(transport=" + this.f۳۶۹۶a + ", endpointSet=" + this.f۳۶۹۷b + ", port=" + this.f۳۶۹۸c + ", sni=" + this.f۳۶۹۹d + ", dnsPreset=" + this.f۳۷۰۰e + ", tunnelIpv6=" + this.f۳۷۰۱f + ", mtu=" + this.f۳۷۰۲g + ", keepaliveSeconds=" + this.f۳۷۰۳h + ", nodeCount=" + this.f۳۷۰۴i + ")";
    }
}
