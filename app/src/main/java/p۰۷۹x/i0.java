package p۰۷۹x;

import H.C۰۱۸۱d;
import H.H;
import c2.d;
import p۰۴۱l2.e;
import p۰۴۶n.Z;
import p۰۵۴p.InterfaceC۰۷۰۳t0;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements InterfaceC۰۷۰۳t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۷۰۳t0 f۱۱۹۹۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f۱۱۹۹۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H f۱۱۹۹۳c;

    public i0(InterfaceC۰۷۰۳t0 r3, l0 l0Var) {
        this.f۱۱۹۹۱a = r3;
        this.f۱۱۹۹۲b = C۰۱۸۱d.F(new h0(l0Var, 1));
        this.f۱۱۹۹۳c = C۰۱۸۱d.F(new h0(l0Var, 0));
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean a() {
        return ((Boolean) this.f۱۱۹۹۲b.getValue()).booleanValue();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final float b(float f3) {
        return this.f۱۱۹۹۱a.b(f3);
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean c() {
        return ((Boolean) this.f۱۱۹۹۳c.getValue()).booleanValue();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean d() {
        return this.f۱۱۹۹۱a.d();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final Object e(Z z3, e eVar, d dVar) {
        return this.f۱۱۹۹۱a.e(z3, eVar, dVar);
    }
}
