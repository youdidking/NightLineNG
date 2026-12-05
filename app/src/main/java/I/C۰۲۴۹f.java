package I;

import B.C۰۰۱۸o;
import H.C۰۱۸۴e0;
import H.C۰۲۱۴u;
import H.InterfaceC۰۱۸۳e;
import H.J0;

/* JADX INFO: renamed from: I.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۴۹f extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۲۴۹f f۳۳۷۱c = new C۰۲۴۹f(0, 2, 1);

    @Override // I.G
    public final void a(C۰۰۱۸o r3, InterfaceC۰۱۸۳e r4, J0 j3, C۰۲۱۴u r6) {
        P.c cVar = (P.c) r3.e(1);
        int i3 = cVar != null ? cVar.f۶۱۱۸a : 0;
        C۰۲۴۴a r5 = (C۰۲۴۴a) r3.e(0);
        if (i3 > 0) {
            r4 = new C۰۱۸۴e0(r4, i3);
        }
        r5.C0(r4, j3, r6);
    }

    @Override // I.G
    public final String c(int i3) {
        if (p۰۳۶k0.c.X(i3, 0)) {
            return "changes";
        }
        return p۰۳۶k0.c.X(i3, 1) ? "effectiveNodeIndex" : super.c(i3);
    }
}
