package p۰۷۹x;

import B0.I;
import E.X;
import H.C۰۱۸۱d;
import H.C۰۱۹۰h0;
import H.C۰۱۹۸l0;
import Q.n;
import X.k;
import Z.d;
import p۰۴۵m2.x;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f۱۲۰۰۶f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۱۹۰h0 f۱۲۰۰۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۹۰h0 f۱۲۰۰۸b = C۰۱۸۱d.M(0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f۱۲۰۰۹c = d.f۶۷۹۵e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f۱۲۰۱۰d = I.f۴۳۶b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۲۰۱۱e;

    static {
        k0 k0Var = k0.f۱۲۰۰۵i;
        C۰۸۸۸e r3 = C۰۸۸۸e.f۱۱۹۳۹t;
        X x3 = new X(k0Var, 3);
        x.d(1, r3);
        s sVar = n.f۶۱۶۶a;
        f۱۲۰۰۶f = new s(x3, 12, r3);
    }

    public l0(p۰۵۴p.X x3, float f3) {
        this.f۱۲۰۰۷a = C۰۱۸۱d.M(f3);
        this.f۱۲۰۱۱e = C۰۱۸۱d.O(x3, H.X.f۲۷۲۶m);
    }

    public final float a() {
        return this.f۱۲۰۰۷a.h();
    }

    public final void b(p۰۵۴p.X x3, d dVar, int i3, int i4) {
        float f3;
        float f4 = i4 - i3;
        this.f۱۲۰۰۸b.i(f4);
        d dVar2 = this.f۱۲۰۰۹c;
        float f5 = dVar2.f۶۷۹۶a;
        float f6 = dVar.f۶۷۹۶a;
        C۰۱۹۰h0 r3 = this.f۱۲۰۰۷a;
        float f7 = dVar.f۶۷۹۷b;
        if (f6 != f5 || f7 != dVar2.f۶۷۹۷b) {
            boolean z3 = x3 == p۰۵۴p.X.f۹۷۹۵h;
            if (z3) {
                f6 = f7;
            }
            float f8 = z3 ? dVar.f۶۷۹۹d : dVar.f۶۷۹۸c;
            float fH = r3.h();
            float f9 = i3;
            float f10 = fH + f9;
            if (f8 <= f10 && (f6 >= fH || f8 - f6 <= f9)) {
                f3 = (f6 >= fH || f8 - f6 > f9) ? 0.0f : f6 - fH;
            } else {
                f3 = f8 - f10;
            }
            r3.i(r3.h() + f3);
            this.f۱۲۰۰۹c = dVar;
        }
        r3.i(k.r(r3.h(), 0.0f, f4));
    }
}
