package androidx.compose.foundation.text.handwriting;

import T.p;
import p۰۴۵m2.j;
import p۰۶۲s0.U;
import p۰۸۳y.c;

/* JADX INFO: loaded from: classes.dex */
final class StylusHandwritingElementWithNegativePadding extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۴۱l2.a f۷۱۵۵b;

    public StylusHandwritingElementWithNegativePadding(p۰۴۱l2.a aVar) {
        this.f۷۱۵۵b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StylusHandwritingElementWithNegativePadding) && j.a(this.f۷۱۵۵b, ((StylusHandwritingElementWithNegativePadding) obj).f۷۱۵۵b);
    }

    public final int hashCode() {
        return this.f۷۱۵۵b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new c(this.f۷۱۵۵b);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        ((c) pVar).f۱۲۱۶۸w = this.f۷۱۵۵b;
    }

    public final String toString() {
        return "StylusHandwritingElementWithNegativePadding(onHandwritingSlopExceeded=" + this.f۷۱۵۵b + ')';
    }
}
