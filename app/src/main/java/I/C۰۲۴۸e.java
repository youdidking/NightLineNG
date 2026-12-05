package I;

import B.C۰۰۱۸o;
import H.C۰۱۷۹c;
import H.C۰۱۸۱d;
import H.C۰۲۱۴u;
import H.D0;
import H.InterfaceC۰۱۸۳e;
import H.J0;
import java.util.ArrayList;

/* JADX INFO: renamed from: I.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۴۸e extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۲۴۸e f۳۳۷۰c = new C۰۲۴۸e(0, 2, 1);

    @Override // I.G
    public final void a(C۰۰۱۸o r5, InterfaceC۰۱۸۳e r6, J0 j3, C۰۲۱۴u r8) {
        C۰۱۷۹c r7 = (C۰۱۷۹c) r5.e(0);
        Object objE = r5.e(1);
        if (objE instanceof D0) {
            ((ArrayList) r8.f۲۸۵۳c).add(((D0) objE).f۲۵۸۶a);
        }
        if (j3.f۲۶۴۹n != 0) {
            C۰۱۸۱d.y("Can only append a slot if not current inserting");
            throw null;
        }
        int i3 = j3.f۲۶۴۴i;
        int i4 = j3.f۲۶۴۵j;
        int iC = j3.c(r7);
        int iF = j3.f(j3.f۲۶۳۷b, j3.p(iC + 1));
        j3.f۲۶۴۴i = iF;
        j3.f۲۶۴۵j = iF;
        j3.t(1, iC);
        if (i3 >= iF) {
            i3++;
            i4++;
        }
        j3.f۲۶۳۸c[iF] = objE;
        j3.f۲۶۴۴i = i3;
        j3.f۲۶۴۵j = i4;
    }

    @Override // I.G
    public final String c(int i3) {
        if (p۰۳۶k0.c.X(i3, 0)) {
            return "anchor";
        }
        return p۰۳۶k0.c.X(i3, 1) ? "value" : super.c(i3);
    }
}
