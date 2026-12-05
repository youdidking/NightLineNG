package I;

import B.C۰۰۱۸o;
import H.C۰۱۸۱d;
import H.C۰۲۱۴u;
import H.C۰۲۱۵u0;
import H.D0;
import H.InterfaceC۰۱۸۳e;
import H.J0;

/* JADX INFO: loaded from: classes.dex */
public final class B extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B f۳۳۳۹c = new B(1, 0, 2);

    @Override // I.G
    public final void a(C۰۰۱۸o r8, InterfaceC۰۱۸۳e r9, J0 j3, C۰۲۱۴u r11) {
        int iD = r8.d(0);
        int iO = j3.o();
        int i3 = j3.f۲۶۵۶u;
        int iG = j3.G(j3.f۲۶۳۷b, j3.p(i3));
        int iF = j3.f(j3.f۲۶۳۷b, j3.p(i3 + 1));
        for (int iMax = Math.max(iG, iF - iD); iMax < iF; iMax++) {
            Object obj = j3.f۲۶۳۸c[j3.g(iMax)];
            if (obj instanceof D0) {
                r11.h(((D0) obj).f۲۵۸۶a, iO - iMax, -1, -1);
            } else if (obj instanceof C۰۲۱۵u0) {
                ((C۰۲۱۵u0) obj).d();
            }
        }
        C۰۱۸۱d.T(iD > 0);
        int i4 = j3.f۲۶۵۶u;
        int iG2 = j3.G(j3.f۲۶۳۷b, j3.p(i4));
        int iF2 = j3.f(j3.f۲۶۳۷b, j3.p(i4 + 1)) - iD;
        C۰۱۸۱d.T(iF2 >= iG2);
        j3.D(iF2, iD, i4);
        int i5 = j3.f۲۶۴۴i;
        if (i5 >= iG2) {
            j3.f۲۶۴۴i = i5 - iD;
        }
    }

    @Override // I.G
    public final String b(int i3) {
        return p۰۰۰a.a.T(i3, 0) ? "count" : super.b(i3);
    }
}
