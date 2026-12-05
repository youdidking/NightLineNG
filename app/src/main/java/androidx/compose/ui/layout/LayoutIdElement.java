package androidx.compose.ui.layout;

import T.p;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۳۳s;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class LayoutIdElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۷۲۴۳b;

    public LayoutIdElement(String str) {
        this.f۷۲۴۳b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && j.a(this.f۷۲۴۳b, ((LayoutIdElement) obj).f۷۲۴۳b);
    }

    public final int hashCode() {
        return this.f۷۲۴۳b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        C۰۷۳۳s r3 = new C۰۷۳۳s();
        r3.f۱۰۰۹۷u = this.f۷۲۴۳b;
        return r3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((C۰۷۳۳s) pVar).f۱۰۰۹۷u = this.f۷۲۴۳b;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f۷۲۴۳b + ')';
    }
}
