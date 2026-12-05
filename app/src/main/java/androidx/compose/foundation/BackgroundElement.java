package androidx.compose.foundation;

import T.p;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.O;
import p۰۰۱a0.u;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۴۶n.C۰۶۵۴o;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۷۰۲۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC۰۴۵۹p f۷۰۳۰c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۷۰۳۱d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O f۷۰۳۲e;

    public BackgroundElement(long j3, O o3) {
        this.f۷۰۲۹b = j3;
        this.f۷۰۳۲e = o3;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && u.c(this.f۷۰۲۹b, backgroundElement.f۷۰۲۹b) && j.a(this.f۷۰۳۰c, backgroundElement.f۷۰۳۰c) && this.f۷۰۳۱d == backgroundElement.f۷۰۳۱d && j.a(this.f۷۰۳۲e, backgroundElement.f۷۰۳۲e);
    }

    public final int hashCode() {
        int i3 = u.f۶۹۸۳h;
        int iHashCode = Long.hashCode(this.f۷۰۲۹b) * 31;
        AbstractC۰۴۵۹p r3 = this.f۷۰۳۰c;
        return this.f۷۰۳۲e.hashCode() + H.a(this.f۷۰۳۱d, (iHashCode + (r3 != null ? r3.hashCode() : 0)) * 31, 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        C۰۶۵۴o r3 = new C۰۶۵۴o();
        r3.f۹۴۶۳u = this.f۷۰۲۹b;
        r3.f۹۴۶۴v = this.f۷۰۳۰c;
        r3.f۹۴۶۵w = this.f۷۰۳۱d;
        r3.f۹۴۶۶x = this.f۷۰۳۲e;
        r3.f۹۴۶۷y = 9205357640488583168L;
        return r3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C۰۶۵۴o r3 = (C۰۶۵۴o) pVar;
        r3.f۹۴۶۳u = this.f۷۰۲۹b;
        r3.f۹۴۶۴v = this.f۷۰۳۰c;
        r3.f۹۴۶۵w = this.f۷۰۳۱d;
        r3.f۹۴۶۶x = this.f۷۰۳۲e;
    }
}
