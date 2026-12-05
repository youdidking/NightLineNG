package androidx.compose.ui;

import A.k;
import T.p;
import T.u;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
public final class ZIndexElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۱۸۵b;

    public ZIndexElement(float f3) {
        this.f۷۱۸۵b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZIndexElement) && Float.compare(this.f۷۱۸۵b, ((ZIndexElement) obj).f۷۱۸۵b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۷۱۸۵b);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        u uVar = new u();
        uVar.f۶۴۹۱u = this.f۷۱۸۵b;
        return uVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((u) pVar).f۶۴۹۱u = this.f۷۱۸۵b;
    }

    public final String toString() {
        return k.i(new StringBuilder("ZIndexElement(zIndex="), this.f۷۱۸۵b, ')');
    }
}
