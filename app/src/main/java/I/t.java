package I;

import B.C۰۰۱۸o;
import H.C۰۱۷۹c;
import H.C۰۱۸۱d;
import H.C۰۲۱۴u;
import H.InterfaceC۰۱۸۳e;
import H.J0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f۳۳۸۹c = new t(1, 0, 2);

    @Override // I.G
    public final void a(C۰۰۱۸o r21, InterfaceC۰۱۸۳e r22, J0 j3, C۰۲۱۴u r24) {
        C۰۱۷۹c r10;
        int iC;
        int iD = r21.d(0);
        if (!(j3.f۲۶۴۹n == 0)) {
            C۰۱۸۱d.y("Cannot move a group while inserting");
            throw null;
        }
        if (!(iD >= 0)) {
            C۰۱۸۱d.y("Parameter offset is out of bounds");
            throw null;
        }
        if (iD == 0) {
            return;
        }
        int i3 = j3.f۲۶۵۴s;
        int i4 = j3.f۲۶۵۶u;
        int i5 = j3.f۲۶۵۵t;
        int iJ = i3;
        while (iD > 0) {
            iJ += C۰۱۸۱d.j(j3.f۲۶۳۷b, j3.p(iJ));
            if (iJ > i5) {
                C۰۱۸۱d.y("Parameter offset is out of bounds");
                throw null;
            }
            iD--;
        }
        int iJ2 = C۰۱۸۱d.j(j3.f۲۶۳۷b, j3.p(iJ));
        int iF = j3.f(j3.f۲۶۳۷b, j3.p(j3.f۲۶۵۴s));
        int iF2 = j3.f(j3.f۲۶۳۷b, j3.p(iJ));
        int i6 = iJ + iJ2;
        int iF3 = j3.f(j3.f۲۶۳۷b, j3.p(i6));
        int i7 = iF3 - iF2;
        j3.t(i7, Math.max(j3.f۲۶۵۴s - 1, 0));
        j3.s(iJ2);
        int[] iArr = j3.f۲۶۳۷b;
        int iP = j3.p(i6) * 5;
        Z1.m.Z(iArr, iArr, j3.p(i3) * 5, iP, (iJ2 * 5) + iP);
        if (i7 > 0) {
            Object[] objArr = j3.f۲۶۳۸c;
            Z1.m.a0(objArr, objArr, iF, j3.g(iF2 + i7), j3.g(iF3 + i7));
        }
        int i8 = iF2 + i7;
        int i9 = i8 - iF;
        int i10 = j3.f۲۶۴۶k;
        int i11 = j3.f۲۶۴۷l;
        int length = j3.f۲۶۳۸c.length;
        int i12 = j3.f۲۶۴۸m;
        int i13 = i3 + iJ2;
        int i14 = i3;
        while (i14 < i13) {
            int iP2 = j3.p(i14);
            int i15 = i13;
            int i16 = i9;
            iArr[(iP2 * 5) + 4] = J0.h(J0.h(j3.f(iArr, iP2) - i9, i12 < iP2 ? 0 : i10, i11, length), j3.f۲۶۴۶k, j3.f۲۶۴۷l, j3.f۲۶۳۸c.length);
            i14++;
            i9 = i16;
            i13 = i15;
            i10 = i10;
            i11 = i11;
        }
        int i17 = i6 + iJ2;
        int iN = j3.n();
        int iN2 = C۰۱۸۱d.n(j3.f۲۶۳۹d, i6, iN);
        ArrayList arrayList = new ArrayList();
        if (iN2 >= 0) {
            while (iN2 < j3.f۲۶۳۹d.size() && (iC = j3.c((r10 = (C۰۱۷۹c) j3.f۲۶۳۹d.get(iN2)))) >= i6 && iC < i17) {
                arrayList.add(r10);
                j3.f۲۶۳۹d.remove(iN2);
            }
        }
        int i18 = i3 - i6;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            C۰۱۷۹c r12 = (C۰۱۷۹c) arrayList.get(i19);
            int iC2 = j3.c(r12) + i18;
            if (iC2 >= j3.f۲۶۴۲g) {
                r12.f۲۷۳۸a = -(iN - iC2);
            } else {
                r12.f۲۷۳۸a = iC2;
            }
            j3.f۲۶۳۹d.add(C۰۱۸۱d.n(j3.f۲۶۳۹d, iC2, iN), r12);
        }
        if (!(!j3.C(i6, iJ2))) {
            C۰۱۸۱d.y("Unexpectedly removed anchors");
            throw null;
        }
        j3.l(i4, j3.f۲۶۵۵t, i3);
        if (i7 > 0) {
            j3.D(i8, i7, i6 - 1);
        }
    }

    @Override // I.G
    public final String b(int i3) {
        return p۰۰۰a.a.T(i3, 0) ? "offset" : super.b(i3);
    }
}
