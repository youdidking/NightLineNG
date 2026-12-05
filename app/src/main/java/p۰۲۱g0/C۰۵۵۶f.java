package p۰۲۱g0;

import N0.e;
import V2.d;
import p۰۰۱a0.K;
import p۰۰۱a0.u;
import p۰۳۸l.H;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: g0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۵۶f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final d f۸۱۸۹k = new d(14);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f۸۱۹۰l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۸۱۹۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۸۱۹۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۸۱۹۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۸۱۹۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۸۱۹۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f۸۱۹۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f۸۱۹۷g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۸۱۹۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f۸۱۹۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۸۲۰۰j;

    public C۰۵۵۶f(String str, float f3, float f4, float f5, float f6, F f7, long j3, int i3, boolean z3) {
        int i4;
        synchronized (f۸۱۸۹k) {
            i4 = f۸۱۹۰l;
            f۸۱۹۰l = i4 + 1;
        }
        this.f۸۱۹۱a = str;
        this.f۸۱۹۲b = f3;
        this.f۸۱۹۳c = f4;
        this.f۸۱۹۴d = f5;
        this.f۸۱۹۵e = f6;
        this.f۸۱۹۶f = f7;
        this.f۸۱۹۷g = j3;
        this.f۸۱۹۸h = i3;
        this.f۸۱۹۹i = z3;
        this.f۸۲۰۰j = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۵۵۶f)) {
            return false;
        }
        C۰۵۵۶f r8 = (C۰۵۵۶f) obj;
        return j.a(this.f۸۱۹۱a, r8.f۸۱۹۱a) && e.a(this.f۸۱۹۲b, r8.f۸۱۹۲b) && e.a(this.f۸۱۹۳c, r8.f۸۱۹۳c) && this.f۸۱۹۴d == r8.f۸۱۹۴d && this.f۸۱۹۵e == r8.f۸۱۹۵e && j.a(this.f۸۱۹۶f, r8.f۸۱۹۶f) && u.c(this.f۸۱۹۷g, r8.f۸۱۹۷g) && K.o(this.f۸۱۹۸h, r8.f۸۱۹۸h) && this.f۸۱۹۹i == r8.f۸۱۹۹i;
    }

    public final int hashCode() {
        int iHashCode = (this.f۸۱۹۶f.hashCode() + H.a(this.f۸۱۹۵e, H.a(this.f۸۱۹۴d, H.a(this.f۸۱۹۳c, H.a(this.f۸۱۹۲b, this.f۸۱۹۱a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i3 = u.f۶۹۸۳h;
        return Boolean.hashCode(this.f۸۱۹۹i) + AbstractC۰۶۲۱j.a(this.f۸۱۹۸h, H.b(iHashCode, 31, this.f۸۱۹۷g), 31);
    }
}
