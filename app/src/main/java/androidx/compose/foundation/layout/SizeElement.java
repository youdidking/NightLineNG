package androidx.compose.foundation.layout;

import N0.e;
import T.p;
import p۰۳۸l.H;
import p۰۵۸r.V;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class SizeElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۱۱۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۱۱۲c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۷۱۱۳d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۷۱۱۴e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f۷۱۱۵f;

    public /* synthetic */ SizeElement(float f3, float f4, float f5, float f6, int i3) {
        this((i3 & 1) != 0 ? Float.NaN : f3, (i3 & 2) != 0 ? Float.NaN : f4, (i3 & 4) != 0 ? Float.NaN : f5, (i3 & 8) != 0 ? Float.NaN : f6, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        return e.a(this.f۷۱۱۱b, sizeElement.f۷۱۱۱b) && e.a(this.f۷۱۱۲c, sizeElement.f۷۱۱۲c) && e.a(this.f۷۱۱۳d, sizeElement.f۷۱۱۳d) && e.a(this.f۷۱۱۴e, sizeElement.f۷۱۱۴e) && this.f۷۱۱۵f == sizeElement.f۷۱۱۵f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f۷۱۱۵f) + H.a(this.f۷۱۱۴e, H.a(this.f۷۱۱۳d, H.a(this.f۷۱۱۲c, Float.hashCode(this.f۷۱۱۱b) * 31, 31), 31), 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        V v3 = new V();
        v3.f۱۰۱۷۳u = this.f۷۱۱۱b;
        v3.f۱۰۱۷۴v = this.f۷۱۱۲c;
        v3.f۱۰۱۷۵w = this.f۷۱۱۳d;
        v3.f۱۰۱۷۶x = this.f۷۱۱۴e;
        v3.f۱۰۱۷۷y = this.f۷۱۱۵f;
        return v3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        V v3 = (V) pVar;
        v3.f۱۰۱۷۳u = this.f۷۱۱۱b;
        v3.f۱۰۱۷۴v = this.f۷۱۱۲c;
        v3.f۱۰۱۷۵w = this.f۷۱۱۳d;
        v3.f۱۰۱۷۶x = this.f۷۱۱۴e;
        v3.f۱۰۱۷۷y = this.f۷۱۱۵f;
    }

    public SizeElement(float f3, float f4, float f5, float f6, boolean z3) {
        this.f۷۱۱۱b = f3;
        this.f۷۱۱۲c = f4;
        this.f۷۱۱۳d = f5;
        this.f۷۱۱۴e = f6;
        this.f۷۱۱۵f = z3;
    }
}
