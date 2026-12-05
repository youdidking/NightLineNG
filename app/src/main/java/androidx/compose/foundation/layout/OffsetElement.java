package androidx.compose.foundation.layout;

import N0.e;
import T.p;
import p۰۳۸l.H;
import p۰۵۸r.J;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class OffsetElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۱۰۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۱۰۴c;

    public OffsetElement(float f3, float f4) {
        this.f۷۱۰۳b = f3;
        this.f۷۱۰۴c = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        OffsetElement offsetElement = obj instanceof OffsetElement ? (OffsetElement) obj : null;
        if (offsetElement == null) {
            return false;
        }
        return e.a(this.f۷۱۰۳b, offsetElement.f۷۱۰۳b) && e.a(this.f۷۱۰۴c, offsetElement.f۷۱۰۴c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + H.a(this.f۷۱۰۴c, Float.hashCode(this.f۷۱۰۳b) * 31, 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        J j3 = new J();
        j3.f۱۰۱۵۱u = this.f۷۱۰۳b;
        j3.f۱۰۱۵۲v = this.f۷۱۰۴c;
        j3.f۱۰۱۵۳w = true;
        return j3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        J j3 = (J) pVar;
        j3.f۱۰۱۵۱u = this.f۷۱۰۳b;
        j3.f۱۰۱۵۲v = this.f۷۱۰۴c;
        j3.f۱۰۱۵۳w = true;
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) e.b(this.f۷۱۰۳b)) + ", y=" + ((Object) e.b(this.f۷۱۰۴c)) + ", rtlAware=true)";
    }
}
