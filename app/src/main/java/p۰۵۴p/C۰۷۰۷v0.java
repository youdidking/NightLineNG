package p۰۵۴p;

import p۰۴۶n.g0;

/* JADX INFO: renamed from: p.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۰۷v0 implements InterfaceC۰۶۶۸b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A0 f۹۹۵۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C۰۷۱۱x0 f۹۹۵۹b;

    public C۰۷۰۷v0(A0 a1, C۰۷۱۱x0 r3) {
        this.f۹۹۵۸a = a1;
        this.f۹۹۵۹b = r3;
    }

    @Override // p۰۵۴p.InterfaceC۰۶۶۸b0
    public final float a(float f3) {
        A0 a1 = this.f۹۹۵۸a;
        long jD = a1.d(a1.g(f3));
        A0 a3 = this.f۹۹۵۹b.f۹۹۷۶a;
        a3.f۹۶۳۳g = 2;
        g0 g0Var = a3.f۹۶۲۸b;
        return a1.c(a1.f((g0Var == null || !(a3.f۹۶۲۷a.a() || a3.f۹۶۲۷a.c())) ? A0.a(a3, a3.f۹۶۳۴h, jD, 2) : g0Var.e(jD, a3.f۹۶۳۳g, a3.f۹۶۳۶j)));
    }
}
