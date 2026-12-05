package I;

import B.C۰۰۱۸o;
import H.C۰۱۷۹c;
import H.C۰۱۸۱d;
import H.C۰۲۱۴u;
import H.H0;
import H.InterfaceC۰۱۸۳e;
import H.J0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f۳۳۸۸c = new s(0, 3, 1);

    @Override // I.G
    public final void a(C۰۰۱۸o r7, InterfaceC۰۱۸۳e r8, J0 j3, C۰۲۱۴u r10) {
        H0 h1 = (H0) r7.e(1);
        C۰۱۷۹c r3 = (C۰۱۷۹c) r7.e(0);
        C۰۲۴۶c r9 = (C۰۲۴۶c) r7.e(2);
        J0 j0I = h1.i();
        try {
            if (!r9.f۳۳۶۸k.F0()) {
                C۰۱۸۱d.y("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            r9.f۳۳۶۷j.E0(r8, j0I, r10);
            j0I.e(true);
            j3.d();
            r3.getClass();
            j3.v(h1, h1.b(r3));
            j3.j();
        } catch (Throwable th) {
            j0I.e(false);
            throw th;
        }
    }

    @Override // I.G
    public final String c(int i3) {
        if (p۰۳۶k0.c.X(i3, 0)) {
            return "anchor";
        }
        if (p۰۳۶k0.c.X(i3, 1)) {
            return "from";
        }
        return p۰۳۶k0.c.X(i3, 2) ? "fixups" : super.c(i3);
    }
}
