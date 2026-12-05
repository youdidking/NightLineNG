package p۰۴۲m;

import H2.e;

/* JADX INFO: loaded from: classes.dex */
public interface A extends InterfaceC۰۶۲۳l {
    @Override // p۰۴۲m.InterfaceC۰۶۲۳l
    default o0 a(m0 m0Var) {
        return new e(this);
    }

    float b(long j3, float f3, float f4, float f5);

    float c(long j3, float f3, float f4, float f5);

    long d(float f3, float f4, float f5);

    default float e(float f3, float f4, float f5) {
        return c(d(f3, f4, f5), f3, f4, f5);
    }
}
