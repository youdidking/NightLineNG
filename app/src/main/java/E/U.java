package E;

import H.InterfaceC۰۱۸۲d0;

/* JADX INFO: loaded from: classes.dex */
public final class U extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۳۰i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۳۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۳۲k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۳۳l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۳۴m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۱۱۳۵n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(p۰۴۵m2.q qVar, p۰۴۵m2.q qVar2, s1.z zVar, boolean z3, Z1.l lVar) {
        super(1);
        this.f۱۱۳۲k = qVar;
        this.f۱۱۳۳l = qVar2;
        this.f۱۱۳۴m = zVar;
        this.f۱۱۳۱j = z3;
        this.f۱۱۳۵n = lVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        float fFloatValue;
        switch (this.f۱۱۳۰i) {
            case 0:
                p۰۰۱a0.M m3 = (p۰۰۱a0.M) obj;
                float fFloatValue2 = 0.8f;
                H.Y0 y3 = (H.Y0) this.f۱۱۳۴m;
                float fFloatValue3 = 1.0f;
                p۰۴۲m.K k2 = (p۰۴۲m.K) this.f۱۱۳۲k;
                boolean z3 = this.f۱۱۳۱j;
                if (z3) {
                    fFloatValue = ((Boolean) k2.f۸۹۶۳c.getValue()).booleanValue() ? 1.0f : 0.8f;
                } else {
                    fFloatValue = ((Number) ((p۰۴۲m.d0) y3).f۹۰۸۱o.getValue()).floatValue();
                }
                m3.e(fFloatValue);
                if (!z3) {
                    fFloatValue2 = ((Number) ((p۰۴۲m.d0) y3).f۹۰۸۱o.getValue()).floatValue();
                } else if (((Boolean) k2.f۸۹۶۳c.getValue()).booleanValue()) {
                    fFloatValue2 = 1.0f;
                }
                m3.g(fFloatValue2);
                if (!z3) {
                    fFloatValue3 = ((Number) ((H.Y0) this.f۱۱۳۵n).getValue()).floatValue();
                } else if (!((Boolean) k2.f۸۹۶۳c.getValue()).booleanValue()) {
                    fFloatValue3 = 0.0f;
                }
                m3.a(fFloatValue3);
                m3.m(((p۰۰۱a0.S) ((InterfaceC۰۱۸۲d0) this.f۱۱۳۳l).getValue()).f۶۹۴۵a);
                break;
            default:
                s1.h hVar = (s1.h) obj;
                p۰۴۵m2.j.f(hVar, "entry");
                ((p۰۴۵m2.q) this.f۱۱۳۲k).f۹۳۰۸h = true;
                ((p۰۴۵m2.q) this.f۱۱۳۳l).f۹۳۰۸h = true;
                ((s1.z) this.f۱۱۳۴m).m(hVar, this.f۱۱۳۱j, (Z1.l) this.f۱۱۳۵n);
                break;
        }
        return Y1.n.f۶۷۷۲a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(boolean z3, p۰۴۲m.K k2, InterfaceC۰۱۸۲d0 r4, p۰۴۲m.d0 d0Var, p۰۴۲m.d0 d0Var2) {
        super(1);
        this.f۱۱۳۱j = z3;
        this.f۱۱۳۲k = k2;
        this.f۱۱۳۳l = r4;
        this.f۱۱۳۴m = d0Var;
        this.f۱۱۳۵n = d0Var2;
    }
}
