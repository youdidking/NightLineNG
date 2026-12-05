package androidx.compose.ui.input.rotary;

import T.p;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.U;
import p۰۶۵t0.C۰۸۳۲m;

/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۲۴۱b = C۰۸۳۲m.f۱۱۲۹۱l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RotaryInputElement) {
            return j.a(this.f۷۲۴۱b, ((RotaryInputElement) obj).f۷۲۴۱b) && j.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        c cVar = this.f۷۲۴۱b;
        return (cVar == null ? 0 : cVar.hashCode()) * 31;
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        p۰۵۱o0.a aVar = new p۰۵۱o0.a();
        aVar.f۹۶۰۳u = this.f۷۲۴۱b;
        aVar.f۹۶۰۴v = null;
        return aVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        p۰۵۱o0.a aVar = (p۰۵۱o0.a) pVar;
        aVar.f۹۶۰۳u = this.f۷۲۴۱b;
        aVar.f۹۶۰۴v = null;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.f۷۲۴۱b + ", onPreRotaryScrollEvent=null)";
    }
}
