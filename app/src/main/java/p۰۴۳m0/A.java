package p۰۴۳m0;

import N0.b;
import X.k;
import Z.f;
import c2.d;
import c2.i;
import c2.j;
import p۰۱۱d2.a;
import p۰۴۱l2.e;
import p۰۵۴p.C0;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۵t0.T0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.n0;

/* JADX INFO: loaded from: classes.dex */
public final class A implements b, d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f۹۱۹۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C f۹۱۹۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC۰۸۶۴f f۹۲۰۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f۹۲۰۱k = i.f۹۲۳۹i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C f۹۲۰۲l;

    public A(C c3, C۰۸۶۵g r3) {
        this.f۹۲۰۲l = c3;
        this.f۹۱۹۸h = r3;
        this.f۹۱۹۹i = c3;
    }

    @Override // N0.b
    public final long I(long j3) {
        return this.f۹۱۹۹i.I(j3);
    }

    @Override // N0.b
    public final long J(float f3) {
        return this.f۹۱۹۹i.J(f3);
    }

    @Override // N0.b
    public final long L(long j3) {
        return this.f۹۱۹۹i.L(j3);
    }

    @Override // N0.b
    public final float O(float f3) {
        return this.f۹۱۹۹i.b() * f3;
    }

    @Override // N0.b
    public final float Q(long j3) {
        return this.f۹۱۹۹i.Q(j3);
    }

    @Override // N0.b
    public final float b() {
        return this.f۹۱۹۹i.b();
    }

    @Override // N0.b
    public final long b0(float f3) {
        return this.f۹۱۹۹i.b0(f3);
    }

    public final Object c(i iVar, d dVar) {
        C۰۸۶۵g r3 = new C۰۸۶۵g(1, k.C(dVar));
        r3.t();
        this.f۹۲۰۱k = iVar;
        this.f۹۲۰۰j = r3;
        Object objS = r3.s();
        a aVar = a.f۸۰۵۰h;
        return objS;
    }

    public final long d() {
        C c3 = this.f۹۲۰۲l;
        c3.getClass();
        long jI = c3.I(AbstractC۰۷۷۲g.t(c3).f۱۰۴۹۸z.g());
        long j3 = c3.f۹۲۰۷D;
        return X.d.h(Math.max(0.0f, f.d(jI) - ((int) (j3 >> 32))) / 2.0f, Math.max(0.0f, f.b(jI) - ((int) (j3 & 4294967295L))) / 2.0f);
    }

    public final T0 e() {
        C c3 = this.f۹۲۰۲l;
        c3.getClass();
        return AbstractC۰۷۷۲g.t(c3).f۱۰۴۹۸z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [long] */
    /* JADX WARN: Type inference failed for: r7v1, types: [w2.X] */
    /* JADX WARN: Type inference failed for: r7v4, types: [w2.X] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [l2.e] */
    public final Object g(long j3, e eVar, d dVar) throws Throwable {
        x xVar;
        InterfaceC۰۸۶۴f r10;
        if (dVar instanceof x) {
            xVar = (x) dVar;
            int i3 = xVar.f۹۲۸۴k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                xVar.f۹۲۸۴k = i3 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, dVar);
            }
        } else {
            xVar = new x(this, dVar);
        }
        Object objInvoke = xVar.f۹۲۸۲i;
        a aVar = a.f۸۰۵۰h;
        int i4 = xVar.f۹۲۸۴k;
        try {
            if (i4 == 0) {
                Y0.d.T(objInvoke);
                if (j3 <= 0 && (r10 = this.f۹۲۰۰j) != null) {
                    r10.resumeWith(Y0.d.s(new j(j3)));
                }
                n0 n0VarR = AbstractC۰۸۸۳z.r(this.f۹۲۰۲l.w0(), null, 0, new y(j3, null, this), 3);
                xVar.f۹۲۸۱h = n0VarR;
                xVar.f۹۲۸۴k = 1;
                objInvoke = eVar.invoke(this, xVar);
                j3 = n0VarR;
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n0 n0Var = xVar.f۹۲۸۱h;
                Y0.d.T(objInvoke);
                j3 = n0Var;
            }
            j3.b(C۰۶۳۸b.f۹۲۱۵h);
            return objInvoke;
        } catch (Throwable th) {
            j3.b(C۰۶۳۸b.f۹۲۱۵h);
            throw th;
        }
    }

    @Override // c2.d
    public final i getContext() {
        return j.f۷۹۱۸h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(long j3, C0 c3, d dVar) throws Throwable {
        z zVar;
        if (dVar instanceof z) {
            zVar = (z) dVar;
            int i3 = zVar.f۹۲۹۰j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zVar.f۹۲۹۰j = i3 - Integer.MIN_VALUE;
            } else {
                zVar = new z(this, dVar);
            }
        } else {
            zVar = new z(this, dVar);
        }
        Object objG = zVar.f۹۲۸۸h;
        Object obj = a.f۸۰۵۰h;
        int i4 = zVar.f۹۲۹۰j;
        try {
            if (i4 == 0) {
                Y0.d.T(objG);
                zVar.f۹۲۹۰j = 1;
                objG = g(j3, c3, zVar);
                if (objG == obj) {
                    return obj;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(objG);
            }
            return objG;
        } catch (j unused) {
            return null;
        }
    }

    @Override // N0.b
    public final int l(float f3) {
        return this.f۹۱۹۹i.l(f3);
    }

    @Override // N0.b
    public final float l0(int i3) {
        return this.f۹۱۹۹i.l0(i3);
    }

    @Override // N0.b
    public final float n0(long j3) {
        return this.f۹۱۹۹i.n0(j3);
    }

    @Override // N0.b
    public final float o0(float f3) {
        return f3 / this.f۹۱۹۹i.b();
    }

    @Override // N0.b
    public final float r() {
        return this.f۹۱۹۹i.r();
    }

    @Override // c2.d
    public final void resumeWith(Object obj) {
        C c3 = this.f۹۲۰۲l;
        synchronized (c3.f۹۲۰۵A) {
            c3.f۹۲۰۵A.n(this);
        }
        this.f۹۱۹۸h.resumeWith(obj);
    }
}
