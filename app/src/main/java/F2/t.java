package F2;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f۲۱۳۹a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f۲۱۴۰b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۲۱۴۱c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f۲۱۴۲d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۲۱۴۳e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t f۲۱۴۴f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t f۲۱۴۵g;

    public t() {
        this.f۲۱۳۹a = new byte[8192];
        this.f۲۱۴۳e = true;
        this.f۲۱۴۲d = false;
    }

    public final t a() {
        t tVar = this.f۲۱۴۴f;
        if (tVar == this) {
            tVar = null;
        }
        t tVar2 = this.f۲۱۴۵g;
        p۰۴۵m2.j.c(tVar2);
        tVar2.f۲۱۴۴f = this.f۲۱۴۴f;
        t tVar3 = this.f۲۱۴۴f;
        p۰۴۵m2.j.c(tVar3);
        tVar3.f۲۱۴۵g = this.f۲۱۴۵g;
        this.f۲۱۴۴f = null;
        this.f۲۱۴۵g = null;
        return tVar;
    }

    public final void b(t tVar) {
        p۰۴۵m2.j.f(tVar, "segment");
        tVar.f۲۱۴۵g = this;
        tVar.f۲۱۴۴f = this.f۲۱۴۴f;
        t tVar2 = this.f۲۱۴۴f;
        p۰۴۵m2.j.c(tVar2);
        tVar2.f۲۱۴۵g = tVar;
        this.f۲۱۴۴f = tVar;
    }

    public final t c() {
        this.f۲۱۴۲d = true;
        return new t(this.f۲۱۳۹a, this.f۲۱۴۰b, this.f۲۱۴۱c, true);
    }

    public final void d(t tVar, int i3) {
        p۰۴۵m2.j.f(tVar, "sink");
        if (!tVar.f۲۱۴۳e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i4 = tVar.f۲۱۴۱c;
        int i5 = i4 + i3;
        byte[] bArr = tVar.f۲۱۳۹a;
        if (i5 > 8192) {
            if (tVar.f۲۱۴۲d) {
                throw new IllegalArgumentException();
            }
            int i6 = tVar.f۲۱۴۰b;
            if (i5 - i6 > 8192) {
                throw new IllegalArgumentException();
            }
            Z1.m.X(0, i6, i4, bArr, bArr);
            tVar.f۲۱۴۱c -= tVar.f۲۱۴۰b;
            tVar.f۲۱۴۰b = 0;
        }
        int i7 = tVar.f۲۱۴۱c;
        int i8 = this.f۲۱۴۰b;
        Z1.m.X(i7, i8, i8 + i3, this.f۲۱۳۹a, bArr);
        tVar.f۲۱۴۱c += i3;
        this.f۲۱۴۰b += i3;
    }

    public t(byte[] bArr, int i3, int i4, boolean z3) {
        p۰۴۵m2.j.f(bArr, "data");
        this.f۲۱۳۹a = bArr;
        this.f۲۱۴۰b = i3;
        this.f۲۱۴۱c = i4;
        this.f۲۱۴۲d = z3;
        this.f۲۱۴۳e = false;
    }
}
