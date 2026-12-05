package I;

import B.C۰۰۱۸o;
import H.C۰۲۱۴u;
import H.InterfaceC۰۱۸۳e;
import H.J0;

/* JADX INFO: loaded from: classes.dex */
public final class x extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f۳۳۹۳c = new x(2, 0, 2);

    @Override // I.G
    public final void a(C۰۰۱۸o r3, InterfaceC۰۱۸۳e r4, J0 j3, C۰۲۱۴u r5) {
        r4.h(r3.d(0), r3.d(1));
    }

    @Override // I.G
    public final String b(int i3) {
        if (p۰۰۰a.a.T(i3, 0)) {
            return "removeIndex";
        }
        return p۰۰۰a.a.T(i3, 1) ? "count" : super.b(i3);
    }
}
