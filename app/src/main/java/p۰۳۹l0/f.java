package p۰۳۹l0;

import A.h;
import G0.C۰۱۷۲l;
import N0.o;
import T.p;
import Z.c;
import c2.d;
import p۰۱۱d2.a;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.r0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p implements r0, a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f۸۸۶۵u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C۰۱۷۲l f۸۸۶۶v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f۸۸۶۷w;

    public f(a aVar, C۰۱۷۲l r3) {
        this.f۸۸۶۵u = aVar;
        this.f۸۸۶۶v = r3 == null ? new C۰۱۷۲l(11) : r3;
        this.f۸۸۶۷w = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // T.p
    public final void A0() {
        C۰۱۷۲l r3 = this.f۸۸۶۶v;
        r3.f۲۴۴۱b = this;
        r3.f۲۴۴۲c = new h(21, this);
        r3.f۲۴۴۳d = w0();
    }

    @Override // T.p
    public final void B0() {
        C۰۱۷۲l r3 = this.f۸۸۶۶v;
        if (((f) r3.f۲۴۴۱b) == this) {
            r3.f۲۴۴۱b = null;
        }
    }

    public final InterfaceC۰۸۸۲y I0() {
        f fVar = this.f۶۴۸۲t ? (f) AbstractC۰۷۷۲g.k(this) : null;
        if (fVar != null) {
            return fVar.I0();
        }
        InterfaceC۰۸۸۲y r3 = (InterfaceC۰۸۸۲y) this.f۸۸۶۶v.f۲۴۴۳d;
        if (r3 != null) {
            return r3;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    @Override // p۰۳۹l0.a
    public final long K(long j3, long j4, int i3) {
        long jK = this.f۸۸۶۵u.K(j3, j4, i3);
        boolean z3 = this.f۶۴۸۲t;
        f fVar = null;
        if (z3 && z3) {
            fVar = (f) AbstractC۰۷۷۲g.k(this);
        }
        f fVar2 = fVar;
        return c.h(jK, fVar2 != null ? fVar2.K(c.h(j3, jK), c.g(j4, jK), i3) : 0L);
    }

    @Override // p۰۳۹l0.a
    public final long c0(int i3, long j3) {
        boolean z3 = this.f۶۴۸۲t;
        f fVar = null;
        if (z3 && z3) {
            fVar = (f) AbstractC۰۷۷۲g.k(this);
        }
        long jC0 = fVar != null ? fVar.c0(i3, j3) : 0L;
        return c.h(jC0, this.f۸۸۶۵u.c0(i3, c.g(j3, jC0)));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p۰۳۹l0.a
    public final Object q(long j3, d dVar) {
        e eVar;
        long j4;
        f fVar;
        long j5;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i3 = eVar.f۸۸۶۴l;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eVar.f۸۸۶۴l = i3 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, dVar);
            }
        } else {
            eVar = new e(this, dVar);
        }
        Object objQ = eVar.f۸۸۶۲j;
        a aVar = a.f۸۰۵۰h;
        int i4 = eVar.f۸۸۶۴l;
        if (i4 != 0) {
            if (i4 == 1) {
                j3 = eVar.f۸۸۶۱i;
                fVar = eVar.f۸۸۶۰h;
                Y0.d.T(objQ);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j5 = eVar.f۸۸۶۱i;
                Y0.d.T(objQ);
            }
            return new o(o.e(j5, ((o) objQ).f۴۶۱۵a));
        }
        Y0.d.T(objQ);
        boolean z3 = this.f۶۴۸۲t;
        f fVar2 = (z3 && z3) ? (f) AbstractC۰۷۷۲g.k(this) : null;
        if (fVar2 != null) {
            eVar.f۸۸۶۰h = this;
            eVar.f۸۸۶۱i = j3;
            eVar.f۸۸۶۴l = 1;
            objQ = fVar2.q(j3, eVar);
            if (objQ == aVar) {
                return aVar;
            }
            fVar = this;
        } else {
            j4 = 0;
            fVar = this;
        }
        long j6 = j3;
        j5 = j4;
        a aVar2 = fVar.f۸۸۶۵u;
        long jD = o.d(j6, j5);
        eVar.f۸۸۶۰h = null;
        eVar.f۸۸۶۱i = j5;
        eVar.f۸۸۶۴l = 2;
        objQ = aVar2.q(jD, eVar);
        if (objQ == aVar) {
            return aVar;
        }
        return new o(o.e(j5, ((o) objQ).f۴۶۱۵a));
        j4 = ((o) objQ).f۴۶۱۵a;
        long j7 = j3;
        j5 = j4;
        a aVar3 = fVar.f۸۸۶۵u;
        long jD2 = o.d(j7, j5);
        eVar.f۸۸۶۰h = null;
        eVar.f۸۸۶۱i = j5;
        eVar.f۸۸۶۴l = 2;
        objQ = aVar3.q(jD2, eVar);
        if (objQ == aVar) {
            return aVar;
        }
        return new o(o.e(j5, ((o) objQ).f۴۶۱۵a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // p۰۳۹l0.a
    public final Object v(long j3, long j4, d dVar) {
        d dVar2;
        long j5;
        long j6;
        f fVar;
        long j7;
        long j8;
        long j9;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i3 = dVar2.f۸۸۵۹m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar2.f۸۸۵۹m = i3 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(this, dVar);
            }
        } else {
            dVar2 = new d(this, dVar);
        }
        Object objV = dVar2.f۸۸۵۷k;
        a aVar = a.f۸۰۵۰h;
        int i4 = dVar2.f۸۸۵۹m;
        if (i4 != 0) {
            if (i4 == 1) {
                long j10 = dVar2.f۸۸۵۶j;
                long j11 = dVar2.f۸۸۵۵i;
                fVar = dVar2.f۸۸۵۴h;
                Y0.d.T(objV);
                j6 = j10;
                j5 = j11;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j9 = dVar2.f۸۸۵۵i;
                Y0.d.T(objV);
            }
            j8 = ((o) objV).f۴۶۱۵a;
            j7 = j9;
            return new o(o.e(j7, j8));
        }
        Y0.d.T(objV);
        a aVar2 = this.f۸۸۶۵u;
        dVar2.f۸۸۵۴h = this;
        j5 = j3;
        dVar2.f۸۸۵۵i = j5;
        j6 = j4;
        dVar2.f۸۸۵۶j = j6;
        dVar2.f۸۸۵۹m = 1;
        objV = aVar2.v(j3, j4, dVar2);
        if (objV == aVar) {
            return aVar;
        }
        fVar = this;
        long j12 = ((o) objV).f۴۶۱۵a;
        boolean z3 = fVar.f۶۴۸۲t;
        f fVar2 = (z3 && z3) ? (f) AbstractC۰۷۷۲g.k(fVar) : null;
        if (fVar2 != null) {
            long jE = o.e(j5, j12);
            long jD = o.d(j6, j12);
            dVar2.f۸۸۵۴h = null;
            dVar2.f۸۸۵۵i = j12;
            dVar2.f۸۸۵۹m = 2;
            objV = fVar2.v(jE, jD, dVar2);
            if (objV == aVar) {
                return aVar;
            }
            j9 = j12;
            j8 = ((o) objV).f۴۶۱۵a;
            j7 = j9;
        } else {
            j7 = j12;
            j8 = 0;
        }
        return new o(o.e(j7, j8));
    }

    @Override // p۰۶۲s0.r0
    public final Object x() {
        return this.f۸۸۶۷w;
    }
}
