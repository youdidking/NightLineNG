package p۰۱۷f0;

import N0.h;
import Z.f;
import p۰۰۱a0.C۰۴۵۰g;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۰۱a0.K;
import p۰۰۷c0.d;
import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۴۵۰g f۸۰۸۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f۸۰۸۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f۸۰۸۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۸۰۸۳h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f۸۰۸۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f۸۰۸۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C۰۴۵۶m f۸۰۸۶k;

    public a(C۰۴۵۰g r6) {
        int i3;
        int i4;
        long jM = p۰۰۰a.a.m(r6.f۶۹۵۶a.getWidth(), r6.f۶۹۵۶a.getHeight());
        this.f۸۰۸۰e = r6;
        this.f۸۰۸۱f = 0L;
        this.f۸۰۸۲g = jM;
        this.f۸۰۸۳h = 1;
        if (((int) 0) < 0 || ((int) 0) < 0 || (i3 = (int) (jM >> 32)) < 0 || (i4 = (int) (4294967295L & jM)) < 0 || i3 > r6.f۶۹۵۶a.getWidth() || i4 > r6.f۶۹۵۶a.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.f۸۰۸۴i = jM;
        this.f۸۰۸۵j = 1.0f;
    }

    @Override // p۰۱۷f0.b
    public final void a(float f3) {
        this.f۸۰۸۵j = f3;
    }

    @Override // p۰۱۷f0.b
    public final void b(C۰۴۵۶m r3) {
        this.f۸۰۸۶k = r3;
    }

    @Override // p۰۱۷f0.b
    public final long d() {
        return p۰۰۰a.a.l0(this.f۸۰۸۴i);
    }

    @Override // p۰۱۷f0.b
    public final void e(d dVar) {
        long jM = p۰۰۰a.a.m(Math.round(f.d(dVar.f())), Math.round(f.b(dVar.f())));
        float f3 = this.f۸۰۸۵j;
        C۰۴۵۶m r11 = this.f۸۰۸۶k;
        d.D(dVar, this.f۸۰۸۰e, this.f۸۰۸۱f, this.f۸۰۸۲g, jM, f3, r11, this.f۸۰۸۳h, 328);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.a(this.f۸۰۸۰e, aVar.f۸۰۸۰e) && h.a(this.f۸۰۸۱f, aVar.f۸۰۸۱f) && N0.j.a(this.f۸۰۸۲g, aVar.f۸۰۸۲g) && K.q(this.f۸۰۸۳h, aVar.f۸۰۸۳h);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f۸۰۸۳h) + H.b(H.b(this.f۸۰۸۰e.hashCode() * 31, 31, this.f۸۰۸۱f), 31, this.f۸۰۸۲g);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f۸۰۸۰e);
        sb.append(", srcOffset=");
        sb.append((Object) h.d(this.f۸۰۸۱f));
        sb.append(", srcSize=");
        sb.append((Object) N0.j.d(this.f۸۰۸۲g));
        sb.append(", filterQuality=");
        int i3 = this.f۸۰۸۳h;
        if (K.q(i3, 0)) {
            str = "None";
        } else if (K.q(i3, 1)) {
            str = "Low";
        } else if (K.q(i3, 2)) {
            str = "Medium";
        } else {
            str = K.q(i3, 3) ? "High" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
