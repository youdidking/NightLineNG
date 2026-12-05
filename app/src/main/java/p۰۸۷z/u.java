package p۰۸۷z;

import B.Z;
import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import T.p;
import p۰۶۲s0.InterfaceC۰۷۷۷l;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.InterfaceC۰۷۸۲q;
import p۰۶۲s0.b0;
import p۰۷۹x.O;

/* JADX INFO: loaded from: classes.dex */
public final class u extends p implements InterfaceC۰۷۷۷l, InterfaceC۰۷۸۲q, InterfaceC۰۷۷۸m {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f f۱۲۳۱۰u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public O f۱۲۳۱۱v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Z f۱۲۳۱۲w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C۰۱۹۸l0 f۱۲۳۱۳x = C۰۱۸۱d.O(null, X.f۲۷۲۶m);

    public u(f fVar, O o3, Z z3) {
        this.f۱۲۳۱۰u = fVar;
        this.f۱۲۳۱۱v = o3;
        this.f۱۲۳۱۲w = z3;
    }

    @Override // T.p
    public final void A0() {
        f fVar = this.f۱۲۳۱۰u;
        if (fVar.f۱۲۲۸۸a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
        }
        fVar.f۱۲۲۸۸a = this;
    }

    @Override // T.p
    public final void B0() {
        this.f۱۲۳۱۰u.k(this);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۲q
    public final void z(b0 b0Var) {
        this.f۱۲۳۱۳x.setValue(b0Var);
    }
}
