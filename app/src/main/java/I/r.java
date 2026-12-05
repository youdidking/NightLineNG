package I;

import B.C۰۰۱۸o;
import H.C۰۱۷۹c;
import H.C۰۲۱۴u;
import H.H0;
import H.InterfaceC۰۱۸۳e;
import H.J0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f۳۳۸۷c = new r(0, 2, 1);

    @Override // I.G
    public final void a(C۰۰۱۸o r3, InterfaceC۰۱۸۳e r4, J0 j3, C۰۲۱۴u r5) {
        H0 h1 = (H0) r3.e(1);
        C۰۱۷۹c r6 = (C۰۱۷۹c) r3.e(0);
        j3.d();
        r6.getClass();
        j3.v(h1, h1.b(r6));
        j3.j();
    }

    @Override // I.G
    public final String c(int i3) {
        if (p۰۳۶k0.c.X(i3, 0)) {
            return "anchor";
        }
        return p۰۳۶k0.c.X(i3, 1) ? "from" : super.c(i3);
    }
}
