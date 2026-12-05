package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f۷۳۸۹b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n0(Unsafe unsafe, int i3) {
        super(unsafe);
        this.f۷۳۸۹b = i3;
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final boolean c(long j3, Object obj) {
        switch (this.f۷۳۸۹b) {
            case 0:
                if (q0.f۷۴۰۷g) {
                    if (q0.h(j3, obj) == 0) {
                        return false;
                    }
                } else if (q0.i(j3, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (q0.f۷۴۰۷g) {
                    if (q0.h(j3, obj) == 0) {
                        return false;
                    }
                } else if (q0.i(j3, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final byte d(long j3, Object obj) {
        switch (this.f۷۳۸۹b) {
            case 0:
                return q0.f۷۴۰۷g ? q0.h(j3, obj) : q0.i(j3, obj);
            default:
                return q0.f۷۴۰۷g ? q0.h(j3, obj) : q0.i(j3, obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final double e(long j3, Object obj) {
        switch (this.f۷۳۸۹b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(h(j3, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final float f(long j3, Object obj) {
        switch (this.f۷۳۸۹b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(g(j3, obj));
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void k(Object obj, long j3, boolean z3) {
        switch (this.f۷۳۸۹b) {
            case 0:
                if (!q0.f۷۴۰۷g) {
                    q0.p(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    q0.o(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!q0.f۷۴۰۷g) {
                    q0.p(obj, j3, z3 ? (byte) 1 : (byte) 0);
                } else {
                    q0.o(obj, j3, z3 ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void l(Object obj, long j3, byte b3) {
        switch (this.f۷۳۸۹b) {
            case 0:
                if (!q0.f۷۴۰۷g) {
                    q0.p(obj, j3, b3);
                } else {
                    q0.o(obj, j3, b3);
                }
                break;
            default:
                if (!q0.f۷۴۰۷g) {
                    q0.p(obj, j3, b3);
                } else {
                    q0.o(obj, j3, b3);
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void m(Object obj, long j3, double d3) {
        switch (this.f۷۳۸۹b) {
            case 0:
                p(obj, j3, Double.doubleToLongBits(d3));
                break;
            default:
                p(obj, j3, Double.doubleToLongBits(d3));
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final void n(Object obj, long j3, float f3) {
        switch (this.f۷۳۸۹b) {
            case 0:
                o(Float.floatToIntBits(f3), j3, obj);
                break;
            default:
                o(Float.floatToIntBits(f3), j3, obj);
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.p0
    public final boolean s() {
        switch (this.f۷۳۸۹b) {
        }
        return false;
    }
}
