package I;

import B.C۰۰۱۸o;
import H.AbstractC۰۱۷۸b0;
import H.AbstractC۰۲۱۰s;
import H.C۰۱۸۱d;
import H.C۰۲۱۴u;
import H.InterfaceC۰۱۸۳e;
import H.J0;

/* JADX INFO: renamed from: I.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۵۱h extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۲۵۱h f۳۳۷۳c = new C۰۲۵۱h(0, 4, 1);

    @Override // I.G
    public final void a(C۰۰۱۸o r3, InterfaceC۰۱۸۳e r4, J0 j3, C۰۲۱۴u r5) {
        AbstractC۰۱۷۸b0 r6 = (AbstractC۰۱۷۸b0) r3.e(2);
        AbstractC۰۲۱۰s r7 = (AbstractC۰۲۱۰s) r3.e(1);
        r7.j(r6);
        C۰۱۸۱d.z("Could not resolve state for movable content");
        throw null;
    }

    @Override // I.G
    public final String c(int i3) {
        if (p۰۳۶k0.c.X(i3, 0)) {
            return "resolvedState";
        }
        if (p۰۳۶k0.c.X(i3, 1)) {
            return "resolvedCompositionContext";
        }
        if (p۰۳۶k0.c.X(i3, 2)) {
            return "from";
        }
        return p۰۳۶k0.c.X(i3, 3) ? "to" : super.c(i3);
    }
}
