package androidx.compose.foundation.layout;

import N0.e;
import T.p;
import p۰۵۸r.X;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۱۱۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۱۱۷c;

    public UnspecifiedConstraintsElement(float f3, float f4) {
        this.f۷۱۱۶b = f3;
        this.f۷۱۱۷c = f4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return e.a(this.f۷۱۱۶b, unspecifiedConstraintsElement.f۷۱۱۶b) && e.a(this.f۷۱۱۷c, unspecifiedConstraintsElement.f۷۱۱۷c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f۷۱۱۷c) + (Float.hashCode(this.f۷۱۱۶b) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        X x3 = new X();
        x3.f۱۰۱۸۰u = this.f۷۱۱۶b;
        x3.f۱۰۱۸۱v = this.f۷۱۱۷c;
        return x3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        X x3 = (X) pVar;
        x3.f۱۰۱۸۰u = this.f۷۱۱۶b;
        x3.f۱۰۱۸۱v = this.f۷۱۱۷c;
    }
}
