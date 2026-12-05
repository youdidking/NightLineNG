package androidx.compose.foundation.layout;

import N0.e;
import T.p;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۸r.C۰۷۴۲b;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class AlignmentLineOffsetDpElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۷۲۹n f۷۰۹۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۷۰۹۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۷۰۹۵d;

    public AlignmentLineOffsetDpElement(C۰۷۲۹n r3, float f3, float f4) {
        this.f۷۰۹۳b = r3;
        this.f۷۰۹۴c = f3;
        this.f۷۰۹۵d = f4;
        if ((f3 < 0.0f && !e.a(f3, Float.NaN)) || (f4 < 0.0f && !e.a(f4, Float.NaN))) {
            throw new IllegalArgumentException("Padding from alignment line must be a non-negative number".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AlignmentLineOffsetDpElement alignmentLineOffsetDpElement = obj instanceof AlignmentLineOffsetDpElement ? (AlignmentLineOffsetDpElement) obj : null;
        if (alignmentLineOffsetDpElement == null) {
            return false;
        }
        return j.a(this.f۷۰۹۳b, alignmentLineOffsetDpElement.f۷۰۹۳b) && e.a(this.f۷۰۹۴c, alignmentLineOffsetDpElement.f۷۰۹۴c) && e.a(this.f۷۰۹۵d, alignmentLineOffsetDpElement.f۷۰۹۵d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f۷۰۹۵d) + H.a(this.f۷۰۹۴c, this.f۷۰۹۳b.hashCode() * 31, 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        C۰۷۴۲b r3 = new C۰۷۴۲b();
        r3.f۱۰۲۱۳u = this.f۷۰۹۳b;
        r3.f۱۰۲۱۴v = this.f۷۰۹۴c;
        r3.f۱۰۲۱۵w = this.f۷۰۹۵d;
        return r3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C۰۷۴۲b r3 = (C۰۷۴۲b) pVar;
        r3.f۱۰۲۱۳u = this.f۷۰۹۳b;
        r3.f۱۰۲۱۴v = this.f۷۰۹۴c;
        r3.f۱۰۲۱۵w = this.f۷۰۹۵d;
    }
}
