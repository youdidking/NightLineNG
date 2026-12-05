package I;

import B.C۰۰۱۸o;
import H.C۰۱۷۹c;
import H.C۰۱۸۱d;
import H.C۰۲۱۴u;
import H.InterfaceC۰۱۸۳e;
import H.J0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f۳۳۷۵c = new j(0, 2, 1);

    @Override // I.G
    public final void a(C۰۰۱۸o r8, InterfaceC۰۱۸۳e r9, J0 j3, C۰۲۱۴u r11) {
        int i3;
        P.c cVar = (P.c) r8.e(0);
        C۰۱۷۹c r10 = (C۰۱۷۹c) r8.e(1);
        p۰۴۵m2.j.d(r9, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        int iC = j3.c(r10);
        C۰۱۸۱d.T(j3.f۲۶۵۴s < iC);
        p۰۵۳o2.a.j0(j3, r9, iC);
        int i4 = j3.f۲۶۵۴s;
        int iZ = j3.f۲۶۵۶u;
        while (iZ >= 0 && !C۰۱۸۱d.m(j3.f۲۶۳۷b, j3.p(iZ))) {
            iZ = j3.z(j3.f۲۶۳۷b, iZ);
        }
        int iQ = iZ + 1;
        int iE = 0;
        while (iQ < i4) {
            if (j3.r(i4, iQ)) {
                if (C۰۱۸۱d.m(j3.f۲۶۳۷b, j3.p(iQ))) {
                    iE = 0;
                }
                iQ++;
            } else {
                iE += C۰۱۸۱d.m(j3.f۲۶۳۷b, j3.p(iQ)) ? 1 : C۰۱۸۱d.o(j3.f۲۶۳۷b, j3.p(iQ));
                iQ += j3.q(iQ);
            }
        }
        while (true) {
            i3 = j3.f۲۶۵۴s;
            if (i3 >= iC) {
                break;
            }
            if (j3.r(iC, i3)) {
                int i5 = j3.f۲۶۵۴s;
                if (i5 < j3.f۲۶۵۵t && C۰۱۸۱d.m(j3.f۲۶۳۷b, j3.p(i5))) {
                    r9.b(j3.y(j3.f۲۶۵۴s));
                    iE = 0;
                }
                j3.J();
            } else {
                iE += j3.E();
            }
        }
        C۰۱۸۱d.T(i3 == iC);
        cVar.f۶۱۱۸a = iE;
    }

    @Override // I.G
    public final String c(int i3) {
        if (p۰۳۶k0.c.X(i3, 0)) {
            return "effectiveNodeIndexOut";
        }
        return p۰۳۶k0.c.X(i3, 1) ? "anchor" : super.c(i3);
    }
}
