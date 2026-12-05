package p۰۵۴p;

import E2.d;
import N0.b;
import Y1.n;
import p۰۱۱d2.a;

/* JADX INFO: renamed from: p.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۶۶a0 implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b f۹۸۱۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f۹۸۲۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۹۸۲۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f۹۸۲۲k = new d(false);

    public C۰۶۶۶a0(b bVar) {
        this.f۹۸۱۹h = bVar;
    }

    @Override // N0.b
    public final long I(long j3) {
        return this.f۹۸۱۹h.I(j3);
    }

    @Override // N0.b
    public final long J(float f3) {
        return this.f۹۸۱۹h.J(f3);
    }

    @Override // N0.b
    public final long L(long j3) {
        return this.f۹۸۱۹h.L(j3);
    }

    @Override // N0.b
    public final float O(float f3) {
        return this.f۹۸۱۹h.O(f3);
    }

    @Override // N0.b
    public final float Q(long j3) {
        return this.f۹۸۱۹h.Q(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c2.d dVar) throws Throwable {
        Y y3;
        C۰۶۶۶a0 r3;
        if (dVar instanceof Y) {
            y3 = (Y) dVar;
            int i3 = y3.f۹۸۰۸k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                y3.f۹۸۰۸k = i3 - Integer.MIN_VALUE;
            } else {
                y3 = new Y(this, dVar);
            }
        } else {
            y3 = new Y(this, dVar);
        }
        Object obj = y3.f۹۸۰۶i;
        a aVar = a.f۸۰۵۰h;
        int i4 = y3.f۹۸۰۸k;
        if (i4 == 0) {
            Y0.d.T(obj);
            y3.f۹۸۰۵h = this;
            y3.f۹۸۰۸k = 1;
            if (this.f۹۸۲۲k.c(y3, null) == aVar) {
                return aVar;
            }
            r3 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3 = y3.f۹۸۰۵h;
            Y0.d.T(obj);
        }
        r3.f۹۸۲۰i = false;
        r3.f۹۸۲۱j = false;
        return n.f۶۷۷۲a;
    }

    @Override // N0.b
    public final float b() {
        return this.f۹۸۱۹h.b();
    }

    @Override // N0.b
    public final long b0(float f3) {
        return this.f۹۸۱۹h.b0(f3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(c2.d dVar) throws Throwable {
        Z z3;
        C۰۶۶۶a0 r3;
        if (dVar instanceof Z) {
            z3 = (Z) dVar;
            int i3 = z3.f۹۸۱۶k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                z3.f۹۸۱۶k = i3 - Integer.MIN_VALUE;
            } else {
                z3 = new Z(this, dVar);
            }
        } else {
            z3 = new Z(this, dVar);
        }
        Object obj = z3.f۹۸۱۴i;
        a aVar = a.f۸۰۵۰h;
        int i4 = z3.f۹۸۱۶k;
        if (i4 == 0) {
            Y0.d.T(obj);
            if (this.f۹۸۲۰i || this.f۹۸۲۱j) {
                r3 = this;
            } else {
                z3.f۹۸۱۳h = this;
                z3.f۹۸۱۶k = 1;
                if (this.f۹۸۲۲k.c(z3, null) == aVar) {
                    return aVar;
                }
                r3 = this;
            }
            return Boolean.valueOf(r3.f۹۸۲۰i);
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r3 = z3.f۹۸۱۳h;
        Y0.d.T(obj);
        r3.f۹۸۲۲k.e(null);
        return Boolean.valueOf(r3.f۹۸۲۰i);
    }

    @Override // N0.b
    public final int l(float f3) {
        return this.f۹۸۱۹h.l(f3);
    }

    @Override // N0.b
    public final float l0(int i3) {
        return this.f۹۸۱۹h.l0(i3);
    }

    @Override // N0.b
    public final float n0(long j3) {
        return this.f۹۸۱۹h.n0(j3);
    }

    @Override // N0.b
    public final float o0(float f3) {
        return this.f۹۸۱۹h.o0(f3);
    }

    @Override // N0.b
    public final float r() {
        return this.f۹۸۱۹h.r();
    }
}
