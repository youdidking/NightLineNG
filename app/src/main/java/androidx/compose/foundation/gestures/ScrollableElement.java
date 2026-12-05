package androidx.compose.foundation.gestures;

import T.p;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۴۶n.g0;
import p۰۵۴p.A0;
import p۰۵۴p.C۰۶۷۳e;
import p۰۵۴p.C۰۶۷۴e0;
import p۰۵۴p.C۰۶۸۵k;
import p۰۵۴p.C۰۶۸۹m;
import p۰۵۴p.C۰۷۰۱s0;
import p۰۵۴p.InterfaceC۰۶۷۱d;
import p۰۵۴p.InterfaceC۰۷۰۳t0;
import p۰۵۴p.X;
import p۰۵۵q.l;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class ScrollableElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC۰۷۰۳t0 f۷۰۸۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f۷۰۸۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0 f۷۰۸۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f۷۰۸۵e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۷۰۸۶f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۶۸۹m f۷۰۸۷g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f۷۰۸۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC۰۶۷۱d f۷۰۸۹i;

    public ScrollableElement(g0 g0Var, InterfaceC۰۶۷۱d r3, C۰۶۸۹m r4, X x3, InterfaceC۰۷۰۳t0 r5, l lVar, boolean z3, boolean z4) {
        this.f۷۰۸۲b = r5;
        this.f۷۰۸۳c = x3;
        this.f۷۰۸۴d = g0Var;
        this.f۷۰۸۵e = z3;
        this.f۷۰۸۶f = z4;
        this.f۷۰۸۷g = r4;
        this.f۷۰۸۸h = lVar;
        this.f۷۰۸۹i = r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return j.a(this.f۷۰۸۲b, scrollableElement.f۷۰۸۲b) && this.f۷۰۸۳c == scrollableElement.f۷۰۸۳c && j.a(this.f۷۰۸۴d, scrollableElement.f۷۰۸۴d) && this.f۷۰۸۵e == scrollableElement.f۷۰۸۵e && this.f۷۰۸۶f == scrollableElement.f۷۰۸۶f && j.a(this.f۷۰۸۷g, scrollableElement.f۷۰۸۷g) && j.a(this.f۷۰۸۸h, scrollableElement.f۷۰۸۸h) && j.a(this.f۷۰۸۹i, scrollableElement.f۷۰۸۹i);
    }

    public final int hashCode() {
        int iHashCode = (this.f۷۰۸۳c.hashCode() + (this.f۷۰۸۲b.hashCode() * 31)) * 31;
        g0 g0Var = this.f۷۰۸۴d;
        int iC = H.c(H.c((iHashCode + (g0Var != null ? g0Var.hashCode() : 0)) * 31, 31, this.f۷۰۸۵e), 31, this.f۷۰۸۶f);
        C۰۶۸۹m r3 = this.f۷۰۸۷g;
        int iHashCode2 = (iC + (r3 != null ? r3.hashCode() : 0)) * 31;
        l lVar = this.f۷۰۸۸h;
        int iHashCode3 = (iHashCode2 + (lVar != null ? lVar.hashCode() : 0)) * 31;
        InterfaceC۰۶۷۱d r4 = this.f۷۰۸۹i;
        return iHashCode3 + (r4 != null ? r4.hashCode() : 0);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        boolean z3 = this.f۷۰۸۵e;
        boolean z4 = this.f۷۰۸۶f;
        InterfaceC۰۷۰۳t0 r5 = this.f۷۰۸۲b;
        return new C۰۷۰۱s0(this.f۷۰۸۴d, this.f۷۰۸۹i, this.f۷۰۸۷g, this.f۷۰۸۳c, r5, this.f۷۰۸۸h, z3, z4);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        boolean z3;
        boolean z4;
        C۰۷۰۱s0 r12 = (C۰۷۰۱s0) pVar;
        boolean z5 = r12.f۹۷۳۳y;
        boolean z6 = this.f۷۰۸۵e;
        boolean z7 = false;
        if (z5 != z6) {
            r12.f۹۹۴۷K.f۹۸۸۲i = z6;
            r12.f۹۹۴۴H.f۹۸۳۶u = z6;
            z3 = true;
        } else {
            z3 = false;
        }
        C۰۶۸۹m r3 = this.f۷۰۸۷g;
        C۰۶۸۹m r4 = r3 == null ? r12.f۹۹۴۵I : r3;
        A0 a1 = r12.f۹۹۴۶J;
        InterfaceC۰۷۰۳t0 r7 = a1.f۹۶۲۷a;
        InterfaceC۰۷۰۳t0 r8 = this.f۷۰۸۲b;
        if (!j.a(r7, r8)) {
            a1.f۹۶۲۷a = r8;
            z7 = true;
        }
        g0 g0Var = this.f۷۰۸۴d;
        a1.f۹۶۲۸b = g0Var;
        X x3 = a1.f۹۶۳۰d;
        X x4 = this.f۷۰۸۳c;
        if (x3 != x4) {
            a1.f۹۶۳۰d = x4;
            z7 = true;
        }
        boolean z8 = a1.f۹۶۳۱e;
        boolean z9 = this.f۷۰۸۶f;
        if (z8 != z9) {
            a1.f۹۶۳۱e = z9;
            z4 = true;
        } else {
            z4 = z7;
        }
        a1.f۹۶۲۹c = r4;
        a1.f۹۶۳۲f = r12.f۹۹۴۳G;
        C۰۶۸۵k r5 = r12.f۹۹۴۸L;
        r5.f۹۸۸۶u = x4;
        r5.f۹۸۸۸w = z9;
        r5.f۹۸۸۹x = this.f۷۰۸۹i;
        r12.f۹۹۴۱E = g0Var;
        r12.f۹۹۴۲F = r3;
        C۰۶۷۴e0 r6 = a.f۷۰۹۰a;
        C۰۶۷۳e r9 = C۰۶۷۳e.f۹۸۵۰l;
        X x5 = a1.f۹۶۳۰d;
        X x6 = X.f۹۷۹۵h;
        r12.T0(r9, z6, this.f۷۰۸۸h, x5 == x6 ? x6 : X.f۹۷۹۶i, z4);
        if (z3) {
            r12.f۹۹۵۰N = null;
            r12.f۹۹۵۱O = null;
            AbstractC۰۷۷۲g.o(r12);
        }
    }
}
