package androidx.compose.foundation.layout;

import T.d;
import T.i;
import T.p;
import p۰۴۵m2.j;
import p۰۵۸r.C۰۷۵۳m;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class BoxChildDataElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f۷۰۹۶b;

    public BoxChildDataElement(i iVar) {
        this.f۷۰۹۶b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        BoxChildDataElement boxChildDataElement = obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null;
        if (boxChildDataElement == null) {
            return false;
        }
        return j.a(this.f۷۰۹۶b, boxChildDataElement.f۷۰۹۶b);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f۷۰۹۶b.hashCode() * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        C۰۷۵۳m r3 = new C۰۷۵۳m();
        r3.f۱۰۲۴۸u = this.f۷۰۹۶b;
        r3.f۱۰۲۴۹v = false;
        return r3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C۰۷۵۳m r3 = (C۰۷۵۳m) pVar;
        r3.f۱۰۲۴۸u = this.f۷۰۹۶b;
        r3.f۱۰۲۴۹v = false;
    }
}
