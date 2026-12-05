package p۰۴۶n;

import H.C۰۱۹۲i0;
import H.C۰۲۱۳t0;
import N0.a;
import R.g;
import R.s;
import T.p;
import Y0.d;
import Z1.x;
import p۰۴۱l2.c;
import p۰۵۴p.X;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۰o;
import p۰۵۶q0.J;
import p۰۵۶q0.P;
import p۰۶۲s0.InterfaceC۰۷۸۸x;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends p implements InterfaceC۰۷۸۸x {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public s0 f۹۵۰۹u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f۹۵۱۰v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۹۵۱۱w;

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int d(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return this.f۹۵۱۱w ? g3.M(Integer.MAX_VALUE) : g3.M(i3);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int e(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return this.f۹۵۱۱w ? g3.c(i3) : g3.c(Integer.MAX_VALUE);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int g(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return this.f۹۵۱۱w ? g3.V(i3) : g3.V(Integer.MAX_VALUE);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final I h(J j3, G g3, long j4) {
        d.m(j4, this.f۹۵۱۱w ? X.f۹۷۹۵h : X.f۹۷۹۶i);
        P pA = g3.a(a.a(j4, 0, this.f۹۵۱۱w ? a.h(j4) : Integer.MAX_VALUE, 0, this.f۹۵۱۱w ? Integer.MAX_VALUE : a.g(j4), 5));
        int i3 = pA.f۱۰۰۴۴h;
        int iH = a.h(j4);
        if (i3 > iH) {
            i3 = iH;
        }
        int i4 = pA.f۱۰۰۴۵i;
        int iG = a.g(j4);
        if (i4 > iG) {
            i4 = iG;
        }
        int i5 = pA.f۱۰۰۴۵i - i4;
        int i6 = pA.f۱۰۰۴۴h - i3;
        if (!this.f۹۵۱۱w) {
            i5 = i6;
        }
        s0 s0Var = this.f۹۵۰۹u;
        C۰۱۹۲i0 r3 = s0Var.f۹۵۰۲d;
        C۰۱۹۲i0 r13 = s0Var.f۹۴۹۹a;
        r3.i(i5);
        g gVarC = s.c();
        c cVarF = gVarC != null ? gVarC.f() : null;
        g gVarD = s.d(gVarC);
        try {
            if (r13.h() > i5) {
                r13.i(i5);
            }
            s.f(gVarC, gVarD, cVarF);
            this.f۹۵۰۹u.f۹۵۰۰b.i(this.f۹۵۱۱w ? i4 : i3);
            return j3.v0(i3, i4, x.f۶۸۷۸h, new C۰۲۱۳t0(i5, 1, this, pA));
        } catch (Throwable th) {
            s.f(gVarC, gVarD, cVarF);
            throw th;
        }
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۸x
    public final int i(InterfaceC۰۷۳۰o r3, G g3, int i3) {
        return this.f۹۵۱۱w ? g3.A(Integer.MAX_VALUE) : g3.A(i3);
    }
}
