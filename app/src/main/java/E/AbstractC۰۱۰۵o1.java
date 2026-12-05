package E;

import D.C۰۰۵۸f;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;

/* JADX INFO: renamed from: E.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۱۰۵o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H.Z0 f۱۵۹۱a = new H.Z0(C۰۱۱۴s.f۱۶۸۸r);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H.A f۱۵۹۲b = new H.A(H.X.f۲۷۲۶m, C۰۱۱۴s.f۱۶۸۷q);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۱۰۸p1 f۱۵۹۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C۰۱۰۸p1 f۱۵۹۴d;

    static {
        long j3 = p۰۰۱a0.u.f۶۹۸۲g;
        f۱۵۹۳c = new C۰۱۰۸p1(true, Float.NaN, j3);
        f۱۵۹۴d = new C۰۱۰۸p1(false, Float.NaN, j3);
    }

    public static final p۰۴۶n.O a(boolean z3, float f3, C۰۲۰۷q r7, int i3, int i4) {
        C۰۱۰۸p1 r5;
        p۰۴۶n.O o3;
        boolean z4 = true;
        if ((i4 & 1) != 0) {
            z3 = true;
        }
        if ((i4 & 2) != 0) {
            f3 = Float.NaN;
        }
        long j3 = p۰۰۱a0.u.f۶۹۸۲g;
        r7.Z(-1280632857);
        if (((Boolean) r7.l(f۱۵۹۱a)).booleanValue()) {
            p۰۴۲m.l0 l0Var = D.w.f۸۱۱a;
            InterfaceC۰۱۸۲d0 r9 = C۰۱۸۱d.R(new p۰۰۱a0.u(j3), r7);
            boolean z5 = (((i3 & 14) ^ 6) > 4 && r7.h(z3)) || (i3 & 6) == 4;
            if ((((i3 & 112) ^ 48) <= 32 || !r7.d(f3)) && (i3 & 48) != 32) {
                z4 = false;
            }
            boolean z6 = z5 | z4;
            Object objP = r7.P();
            if (z6 || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new C۰۰۵۸f(z3, f3, r9);
                r7.j0(objP);
            }
            o3 = (C۰۰۵۸f) objP;
        } else {
            if (N0.e.a(f3, Float.NaN) && p۰۰۱a0.u.c(j3, j3)) {
                r5 = z3 ? f۱۵۹۳c : f۱۵۹۴d;
            } else {
                r5 = new C۰۱۰۸p1(z3, f3, j3);
            }
            o3 = r5;
        }
        r7.r(false);
        return o3;
    }
}
