package A;

import B0.J;
import G0.o;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f۲h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N0.k f۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N0.b f۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f۸f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f۹g = Float.NaN;

    public b(N0.k kVar, J j3, N0.b bVar, o oVar) {
        this.f۳a = kVar;
        this.f۴b = j3;
        this.f۵c = bVar;
        this.f۶d = oVar;
        this.f۷e = p۰۵۳o2.a.o0(j3, kVar);
    }

    public final long a(int i3, long j3) {
        int i4;
        float f3 = this.f۹g;
        float f4 = this.f۸f;
        if (Float.isNaN(f3) || Float.isNaN(f4)) {
            float fB = p۰۰۰a.a.w(c.f۱۰a, this.f۷e, p۰۳۶k0.c.d(0, 0, 15), this.f۵c, this.f۶d, null, 1, 96).b();
            float fB2 = p۰۰۰a.a.w(c.f۱۱b, this.f۷e, p۰۳۶k0.c.d(0, 0, 15), this.f۵c, this.f۶d, null, 2, 96).b() - fB;
            this.f۹g = fB;
            this.f۸f = fB2;
            f4 = fB2;
            f3 = fB;
        }
        if (i3 != 1) {
            int iRound = Math.round((f4 * (i3 - 1)) + f3);
            i4 = iRound >= 0 ? iRound : 0;
            int iG = N0.a.g(j3);
            if (i4 > iG) {
                i4 = iG;
            }
        } else {
            i4 = N0.a.i(j3);
        }
        return p۰۳۶k0.c.c(N0.a.j(j3), N0.a.h(j3), i4, N0.a.g(j3));
    }
}
