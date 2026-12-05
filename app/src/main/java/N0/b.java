package N0;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    default long I(long j3) {
        if (j3 != 9205357640488583168L) {
            return X.d.h(O(Float.intBitsToFloat((int) (j3 >> 32))), O(Float.intBitsToFloat((int) (j3 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default long J(float f3) {
        float[] fArr = O0.b.f۴۷۰۸a;
        if (!(r() >= 1.03f)) {
            return p۰۳۶k0.c.q0(f3 / r(), 4294967296L);
        }
        O0.a aVarA = O0.b.a(r());
        return p۰۳۶k0.c.q0(aVarA != null ? aVarA.a(f3) : f3 / r(), 4294967296L);
    }

    default long L(long j3) {
        if (j3 != 9205357640488583168L) {
            return p۰۰۰a.a.h(o0(Z.f.d(j3)), o0(Z.f.b(j3)));
        }
        return 9205357640488583168L;
    }

    default float O(float f3) {
        return b() * f3;
    }

    default float Q(long j3) {
        if (n.a(m.b(j3), 4294967296L)) {
            return O(n0(j3));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    float b();

    default long b0(float f3) {
        return J(o0(f3));
    }

    default int l(float f3) {
        float fO = O(f3);
        if (Float.isInfinite(fO)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fO);
    }

    default float l0(int i3) {
        return i3 / b();
    }

    default float n0(long j3) {
        if (!n.a(m.b(j3), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = O0.b.f۴۷۰۸a;
        if (r() < 1.03f) {
            return r() * m.c(j3);
        }
        O0.a aVarA = O0.b.a(r());
        float fC = m.c(j3);
        return aVarA == null ? r() * fC : aVarA.b(fC);
    }

    default float o0(float f3) {
        return f3 / b();
    }

    float r();
}
