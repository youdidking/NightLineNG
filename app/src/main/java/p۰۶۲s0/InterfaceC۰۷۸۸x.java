package p۰۶۲s0;

import p۰۳۶k0.c;
import p۰۵۶q0.C۰۷۲۷l;
import p۰۵۶q0.C۰۷۳۲q;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;

/* JADX INFO: renamed from: s0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC۰۷۸۸x extends InterfaceC۰۷۷۸m {
    default int d(InterfaceC۰۷۳۰o r5, G g3, int i3) {
        return h(new C۰۷۳۲q(r5, r5.getLayoutDirection()), new C۰۷۲۷l(g3, 2, 1, 2), c.d(0, i3, 7)).f();
    }

    default int e(InterfaceC۰۷۳۰o r4, G g3, int i3) {
        int i4 = 2;
        return h(new C۰۷۳۲q(r4, r4.getLayoutDirection()), new C۰۷۲۷l(g3, i4, i4, 2), c.d(i3, 0, 13)).h();
    }

    default int g(InterfaceC۰۷۳۰o r5, G g3, int i3) {
        return h(new C۰۷۳۲q(r5, r5.getLayoutDirection()), new C۰۷۲۷l(g3, 1, 2, 2), c.d(i3, 0, 13)).h();
    }

    I h(J j3, G g3, long j4);

    default int i(InterfaceC۰۷۳۰o r4, G g3, int i3) {
        int i4 = 1;
        return h(new C۰۷۳۲q(r4, r4.getLayoutDirection()), new C۰۷۲۷l(g3, i4, i4, 2), c.d(0, i3, 7)).f();
    }
}
