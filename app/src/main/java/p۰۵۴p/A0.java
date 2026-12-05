package p۰۵۴p;

import E.C0;
import G0.C۰۱۷۲l;
import N0.o;
import Y1.n;
import Z.c;
import androidx.compose.foundation.gestures.a;
import c2.d;
import p۰۳۹l0.f;
import p۰۴۱l2.e;
import p۰۴۵m2.t;
import p۰۴۶n.Z;
import p۰۴۶n.g0;
import p۰۶۲s0.AbstractC۰۷۷۲g;

/* JADX INFO: loaded from: classes.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC۰۷۰۳t0 f۹۶۲۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g0 f۹۶۲۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C۰۶۸۹m f۹۶۲۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X f۹۶۳۰d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f۹۶۳۱e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C۰۱۷۲l f۹۶۳۲f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f۹۶۳۳g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC۰۶۶۸b0 f۹۶۳۴h = a.f۷۰۹۰a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۷۱۱x0 f۹۶۳۵i = new C۰۷۱۱x0(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0 f۹۶۳۶j = new C0(28, this);

    public A0(InterfaceC۰۷۰۳t0 r3, g0 g0Var, C۰۶۸۹m r4, X x3, boolean z3, C۰۱۷۲l r6) {
        this.f۹۶۲۷a = r3;
        this.f۹۶۲۸b = g0Var;
        this.f۹۶۲۹c = r4;
        this.f۹۶۳۰d = x3;
        this.f۹۶۳۱e = z3;
        this.f۹۶۳۲f = r6;
    }

    public static final long a(A0 a1, InterfaceC۰۶۶۸b0 r16, long j3, int i3) {
        f fVar = (f) a1.f۹۶۳۲f.f۲۴۴۱b;
        f fVar2 = null;
        f fVar3 = (fVar == null || !fVar.f۶۴۸۲t) ? null : (f) AbstractC۰۷۷۲g.k(fVar);
        long jK = 0;
        long jC0 = fVar3 != null ? fVar3.c0(i3, j3) : 0L;
        long jG = c.g(j3, jC0);
        long jD = a1.d(a1.g(r16.a(a1.f(a1.d(c.a(jG, 0.0f, a1.f۹۶۳۰d == X.f۹۷۹۶i ? 1 : 2))))));
        long jG2 = c.g(jG, jD);
        f fVar4 = (f) a1.f۹۶۳۲f.f۲۴۴۱b;
        if (fVar4 != null && fVar4.f۶۴۸۲t) {
            fVar2 = (f) AbstractC۰۷۷۲g.k(fVar4);
        }
        f fVar5 = fVar2;
        if (fVar5 != null) {
            jK = fVar5.K(jD, jG2, i3);
        }
        return c.h(c.h(jC0, jD), jK);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j3, d dVar) throws Throwable {
        C۰۷۰۵u0 r3;
        t tVar;
        if (dVar instanceof C۰۷۰۵u0) {
            r3 = (C۰۷۰۵u0) dVar;
            int i3 = r3.f۹۹۵۷k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۹۹۵۷k = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۷۰۵u0(this, dVar);
            }
        } else {
            r3 = new C۰۷۰۵u0(this, dVar);
        }
        Object obj = r3.f۹۹۵۵i;
        Object obj2 = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.f۹۹۵۷k;
        if (i4 == 0) {
            Y0.d.T(obj);
            t tVar2 = new t();
            tVar2.f۹۳۱۱h = j3;
            Z z3 = Z.f۹۳۸۵h;
            e eVar = new C۰۷۰۹w0(this, tVar2, j3, null);
            r3.f۹۹۵۴h = tVar2;
            r3.f۹۹۵۷k = 1;
            if (e(z3, eVar, r3) == obj2) {
                return obj2;
            }
            tVar = tVar2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = r3.f۹۹۵۴h;
            Y0.d.T(obj);
        }
        return new o(tVar.f۹۳۱۱h);
    }

    public final float c(float f3) {
        return this.f۹۶۳۱e ? f3 * (-1) : f3;
    }

    public final long d(long j3) {
        return this.f۹۶۳۱e ? c.i(-1.0f, j3) : j3;
    }

    public final Object e(Z z3, e eVar, d dVar) {
        Object objE = this.f۹۶۲۷a.e(z3, new C۰۷۱۵z0(this, eVar, null), dVar);
        return objE == p۰۱۱d2.a.f۸۰۵۰h ? objE : n.f۶۷۷۲a;
    }

    public final float f(long j3) {
        return this.f۹۶۳۰d == X.f۹۷۹۶i ? c.d(j3) : c.e(j3);
    }

    public final long g(float f3) {
        if (f3 == 0.0f) {
            return 0L;
        }
        return this.f۹۶۳۰d == X.f۹۷۹۶i ? X.d.g(f3, 0.0f) : X.d.g(0.0f, f3);
    }
}
