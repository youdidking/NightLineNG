package p۰۴۶n;

import E.C0;
import H.C۰۱۸۱d;
import H.C۰۱۹۲i0;
import H.H;
import Q.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۴۱l2.e;
import p۰۵۴p.C۰۶۹۷q;
import p۰۵۴p.InterfaceC۰۷۰۳t0;
import p۰۵۵q.l;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public final class s0 implements InterfaceC۰۷۰۳t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final s f۹۴۹۸i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C۰۱۹۲i0 f۹۴۹۹a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f۹۵۰۳e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۹۲i0 f۹۵۰۰b = C۰۱۸۱d.N(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f۹۵۰۱c = new l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C۰۱۹۲i0 f۹۵۰۲d = C۰۱۸۱d.N(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۶۹۷q f۹۵۰۴f = new C۰۶۹۷q(new C0(25, this));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H f۹۵۰۵g = C۰۱۸۱d.F(new r0(this, 1));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H f۹۵۰۶h = C۰۱۸۱d.F(new r0(this, 0));

    static {
        q0 q0Var = q0.f۹۴۸۲i;
        C۰۶۵۶q r3 = C۰۶۵۶q.f۹۴۸۰l;
        s sVar = n.f۶۱۶۶a;
        f۹۴۹۸i = new s(q0Var, 12, r3);
    }

    public s0(int i3) {
        this.f۹۴۹۹a = C۰۱۸۱d.N(i3);
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean a() {
        return ((Boolean) this.f۹۵۰۵g.getValue()).booleanValue();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final float b(float f3) {
        return this.f۹۵۰۴f.b(f3);
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean c() {
        return ((Boolean) this.f۹۵۰۶h.getValue()).booleanValue();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final boolean d() {
        return this.f۹۵۰۴f.d();
    }

    @Override // p۰۵۴p.InterfaceC۰۷۰۳t0
    public final Object e(Z z3, e eVar, d dVar) throws Throwable {
        Object objE = this.f۹۵۰۴f.e(z3, eVar, dVar);
        return objE == a.f۸۰۵۰h ? objE : Y1.n.f۶۷۷۲a;
    }

    public final int f() {
        return this.f۹۴۹۹a.h();
    }
}
