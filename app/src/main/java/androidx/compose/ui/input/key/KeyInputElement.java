package androidx.compose.ui.input.key;

import T.p;
import p۰۳۶k0.e;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۲۳۱b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f۷۲۳۲c;

    public KeyInputElement(c cVar, c cVar2) {
        this.f۷۲۳۱b = cVar;
        this.f۷۲۳۲c = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return j.a(this.f۷۲۳۱b, keyInputElement.f۷۲۳۱b) && j.a(this.f۷۲۳۲c, keyInputElement.f۷۲۳۲c);
    }

    public final int hashCode() {
        c cVar = this.f۷۲۳۱b;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        c cVar2 = this.f۷۲۳۲c;
        return iHashCode + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        e eVar = new e();
        eVar.f۸۷۱۶u = this.f۷۲۳۱b;
        eVar.f۸۷۱۷v = this.f۷۲۳۲c;
        return eVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        e eVar = (e) pVar;
        eVar.f۸۷۱۶u = this.f۷۲۳۱b;
        eVar.f۸۷۱۷v = this.f۷۲۳۲c;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f۷۲۳۱b + ", onPreKeyEvent=" + this.f۷۲۳۲c + ')';
    }
}
