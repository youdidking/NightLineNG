package androidx.compose.foundation.layout;

import T.p;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۵۸r.C۰۷۶۵z;
import p۰۶۲s0.U;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class FillElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۷۰۹۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۰۹۸c;

    public FillElement(float f3, int i3) {
        this.f۷۰۹۷b = i3;
        this.f۷۰۹۸c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f۷۰۹۷b == fillElement.f۷۰۹۷b && this.f۷۰۹۸c == fillElement.f۷۰۹۸c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۷۰۹۸c) + (AbstractC۰۶۲۱j.c(this.f۷۰۹۷b) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        C۰۷۶۵z r3 = new C۰۷۶۵z();
        r3.f۱۰۲۸۲u = this.f۷۰۹۷b;
        r3.f۱۰۲۸۳v = this.f۷۰۹۸c;
        return r3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C۰۷۶۵z r3 = (C۰۷۶۵z) pVar;
        r3.f۱۰۲۸۲u = this.f۷۰۹۷b;
        r3.f۱۰۲۸۳v = this.f۷۰۹۸c;
    }
}
