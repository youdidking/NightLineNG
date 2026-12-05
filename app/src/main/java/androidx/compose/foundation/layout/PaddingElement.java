package androidx.compose.foundation.layout;

import N0.e;
import T.p;
import p۰۳۸l.H;
import p۰۵۸r.L;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class PaddingElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۱۰۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۱۰۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۷۱۰۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۷۱۰۹e;

    public PaddingElement(float f3, float f4, float f5, float f6) {
        this.f۷۱۰۶b = f3;
        this.f۷۱۰۷c = f4;
        this.f۷۱۰۸d = f5;
        this.f۷۱۰۹e = f6;
        if ((f3 < 0.0f && !e.a(f3, Float.NaN)) || ((f4 < 0.0f && !e.a(f4, Float.NaN)) || ((f5 < 0.0f && !e.a(f5, Float.NaN)) || (f6 < 0.0f && !e.a(f6, Float.NaN))))) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement = obj instanceof PaddingElement ? (PaddingElement) obj : null;
        return paddingElement != null && e.a(this.f۷۱۰۶b, paddingElement.f۷۱۰۶b) && e.a(this.f۷۱۰۷c, paddingElement.f۷۱۰۷c) && e.a(this.f۷۱۰۸d, paddingElement.f۷۱۰۸d) && e.a(this.f۷۱۰۹e, paddingElement.f۷۱۰۹e);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + H.a(this.f۷۱۰۹e, H.a(this.f۷۱۰۸d, H.a(this.f۷۱۰۷c, Float.hashCode(this.f۷۱۰۶b) * 31, 31), 31), 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        L l3 = new L();
        l3.f۱۰۱۵۶u = this.f۷۱۰۶b;
        l3.f۱۰۱۵۷v = this.f۷۱۰۷c;
        l3.f۱۰۱۵۸w = this.f۷۱۰۸d;
        l3.f۱۰۱۵۹x = this.f۷۱۰۹e;
        l3.f۱۰۱۶۰y = true;
        return l3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        L l3 = (L) pVar;
        l3.f۱۰۱۵۶u = this.f۷۱۰۶b;
        l3.f۱۰۱۵۷v = this.f۷۱۰۷c;
        l3.f۱۰۱۵۸w = this.f۷۱۰۸d;
        l3.f۱۰۱۵۹x = this.f۷۱۰۹e;
        l3.f۱۰۱۶۰y = true;
    }
}
