package androidx.compose.foundation.layout;

import T.p;
import p۰۴۵m2.j;
import p۰۵۸r.M;
import p۰۵۸r.O;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class PaddingValuesElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f۷۱۱۰b;

    public PaddingValuesElement(M m3) {
        this.f۷۱۱۰b = m3;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return j.a(this.f۷۱۱۰b, paddingValuesElement.f۷۱۱۰b);
    }

    public final int hashCode() {
        return this.f۷۱۱۰b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        O o3 = new O();
        o3.f۱۰۱۶۵u = this.f۷۱۱۰b;
        return o3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((O) pVar).f۱۰۱۶۵u = this.f۷۱۱۰b;
    }
}
