package p۰۸۳y;

import E.C۰۰۶۵b0;
import Y.r;
import Z1.x;
import p۰۴۱l2.a;
import p۰۴۳m0.C;
import p۰۴۳m0.h;
import p۰۴۳m0.i;
import p۰۴۳m0.w;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.InterfaceC۰۷۸۸x;
import p۰۶۲s0.m0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC۰۷۷۹n implements InterfaceC۰۷۸۸x, m0, Y.c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a f۱۲۱۶۸w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۱۲۱۶۹x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C f۱۲۱۷۰y;

    public c(a aVar) {
        this.f۱۲۱۶۸w = aVar;
        b bVar = new b(this, null);
        h hVar = w.f۹۲۷۹a;
        C c3 = new C(null, null, null, bVar);
        I0(c3);
        this.f۱۲۱۷۰y = c3;
    }

    @Override // p۰۶۲s0.m0
    public final void T() {
        this.f۱۲۱۷۰y.T();
    }

    @Override // Y.c
    public final void f0(r rVar) {
        this.f۱۲۱۶۹x = rVar.a();
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        int iL = j3.l(androidx.compose.foundation.text.handwriting.a.f۷۱۵۶a);
        int iL2 = j3.l(androidx.compose.foundation.text.handwriting.a.f۷۱۵۷b);
        int i3 = iL2 * 2;
        int i4 = iL * 2;
        P pA = g3.a(p۰۳۶k0.c.o0(i3, i4, j4));
        int i5 = pA.f۱۰۰۴۵i - i4;
        return j3.v0(pA.f۱۰۰۴۴h - i3, i5, x.f۶۸۷۸h, new C۰۰۶۵b0(pA, iL2, iL, 3));
    }

    @Override // p۰۶۲s0.m0
    public final void m0(h hVar, i iVar, long j3) {
        this.f۱۲۱۷۰y.m0(hVar, iVar, j3);
    }
}
