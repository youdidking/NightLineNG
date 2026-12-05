package p۰۵۴p;

import B1.c;
import N0.j;
import T.p;
import Z.d;
import Z.f;
import p۰۰۰a.a;
import p۰۴۳m0.g;
import p۰۵۶q0.r;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.InterfaceC۰۷۷۷l;
import p۰۶۲s0.InterfaceC۰۷۸۷w;
import p۰۶۲s0.b0;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: p.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۸۵k extends p implements InterfaceC۰۷۸۷w, InterfaceC۰۷۷۷l {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public d f۹۸۸۳A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f۹۸۸۴B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f۹۸۸۵D;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public X f۹۸۸۶u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final A0 f۹۸۸۷v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f۹۸۸۸w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public InterfaceC۰۶۷۱d f۹۸۸۹x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public r f۹۸۹۱z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final g f۹۸۹۰y = new g(1);
    public long C = 0;

    public C۰۶۸۵k(X x3, A0 a1, boolean z3, InterfaceC۰۶۷۱d r4) {
        this.f۹۸۸۶u = x3;
        this.f۹۸۸۷v = a1;
        this.f۹۸۸۸w = z3;
        this.f۹۸۸۹x = r4;
    }

    public static final float I0(C۰۶۸۵k r12, InterfaceC۰۶۷۱d r13) {
        d dVar;
        float f3;
        float f4;
        float fB;
        int iCompare;
        if (j.a(r12.C, 0L)) {
            return 0.0f;
        }
        J.d dVar2 = r12.f۹۸۹۰y.f۹۲۳۴a;
        int i3 = dVar2.f۴۰۱۵j;
        if (i3 > 0) {
            int i4 = i3 - 1;
            Object[] objArr = dVar2.f۴۰۱۳h;
            dVar = null;
            do {
                d dVar3 = (d) ((C۰۶۷۹h) objArr[i4]).f۹۸۵۹a.invoke();
                if (dVar3 != null) {
                    long jH = X.d.h(dVar3.d(), dVar3.c());
                    long jL0 = a.l0(r12.C);
                    int iOrdinal = r12.f۹۸۸۶u.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(f.b(jH), f.b(jL0));
                    } else {
                        if (iOrdinal != 1) {
                            throw new c();
                        }
                        iCompare = Float.compare(f.d(jH), f.d(jL0));
                    }
                    if (iCompare > 0) {
                        if (dVar != null) {
                            break;
                        }
                        dVar = dVar3;
                        break;
                    }
                    dVar = dVar3;
                    i4--;
                } else {
                    i4--;
                }
            } while (i4 >= 0);
        } else {
            dVar = null;
        }
        if (dVar == null) {
            d dVarJ0 = r12.f۹۸۸۴B ? r12.J0() : null;
            if (dVarJ0 == null) {
                return 0.0f;
            }
            dVar = dVarJ0;
        }
        long jL1 = a.l0(r12.C);
        int iOrdinal2 = r12.f۹۸۸۶u.ordinal();
        if (iOrdinal2 == 0) {
            float f5 = dVar.f۶۷۹۹d;
            f3 = dVar.f۶۷۹۷b;
            f4 = f5 - f3;
            fB = f.b(jL1);
        } else {
            if (iOrdinal2 != 1) {
                throw new c();
            }
            float f6 = dVar.f۶۷۹۸c;
            f3 = dVar.f۶۷۹۶a;
            f4 = f6 - f3;
            fB = f.d(jL1);
        }
        return r13.a(f3, f4, fB);
    }

    @Override // p۰۶۲s0.InterfaceC۰۷۸۷w
    public final void G(long j3) {
        int iG;
        d dVarJ0;
        long j4 = this.C;
        this.C = j3;
        int iOrdinal = this.f۹۸۸۶u.ordinal();
        if (iOrdinal == 0) {
            iG = p۰۴۵m2.j.g((int) (j3 & 4294967295L), (int) (4294967295L & j4));
        } else {
            if (iOrdinal != 1) {
                throw new c();
            }
            iG = p۰۴۵m2.j.g((int) (j3 >> 32), (int) (j4 >> 32));
        }
        if (iG < 0 && (dVarJ0 = J0()) != null) {
            d dVar = this.f۹۸۸۳A;
            if (dVar == null) {
                dVar = dVarJ0;
            }
            if (!this.f۹۸۸۵D && !this.f۹۸۸۴B && K0(dVar, j4) && !K0(dVarJ0, j3)) {
                this.f۹۸۸۴B = true;
                L0();
            }
            this.f۹۸۸۳A = dVarJ0;
        }
    }

    public final d J0() {
        if (!this.f۶۴۸۲t) {
            return null;
        }
        b0 b0VarS = AbstractC۰۷۷۲g.s(this);
        r rVar = this.f۹۸۹۱z;
        if (rVar != null) {
            if (!rVar.p()) {
                rVar = null;
            }
            if (rVar != null) {
                return b0VarS.Y(rVar, false);
            }
        }
        return null;
    }

    public final boolean K0(d dVar, long j3) {
        long jM0 = M0(dVar, j3);
        return Math.abs(Z.c.d(jM0)) <= 0.5f && Math.abs(Z.c.e(jM0)) <= 0.5f;
    }

    public final void L0() {
        InterfaceC۰۶۷۱d r3 = this.f۹۸۸۹x;
        if (r3 == null) {
            r3 = (InterfaceC۰۶۷۱d) AbstractC۰۷۷۲g.i(this, AbstractC۰۶۷۷g.f۹۸۵۳a);
        }
        if (!(!this.f۹۸۸۵D)) {
            throw new IllegalStateException("launchAnimation called when previous animation was running".toString());
        }
        AbstractC۰۸۸۳z.r(w0(), null, 4, new C۰۶۸۳j(this, new d1(r3.b()), r3, null), 1);
    }

    public final long M0(d dVar, long j3) {
        long jL0 = a.l0(j3);
        int iOrdinal = this.f۹۸۸۶u.ordinal();
        if (iOrdinal == 0) {
            InterfaceC۰۶۷۱d r3 = this.f۹۸۸۹x;
            if (r3 == null) {
                r3 = (InterfaceC۰۶۷۱d) AbstractC۰۷۷۲g.i(this, AbstractC۰۶۷۷g.f۹۸۵۳a);
            }
            float f3 = dVar.f۶۷۹۹d;
            float f4 = dVar.f۶۷۹۷b;
            return X.d.g(0.0f, r3.a(f4, f3 - f4, f.b(jL0)));
        }
        if (iOrdinal != 1) {
            throw new c();
        }
        InterfaceC۰۶۷۱d r4 = this.f۹۸۸۹x;
        if (r4 == null) {
            r4 = (InterfaceC۰۶۷۱d) AbstractC۰۷۷۲g.i(this, AbstractC۰۶۷۷g.f۹۸۵۳a);
        }
        float f5 = dVar.f۶۷۹۸c;
        float f6 = dVar.f۶۷۹۶a;
        return X.d.g(r4.a(f6, f5 - f6, f.d(jL0)), 0.0f);
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }
}
