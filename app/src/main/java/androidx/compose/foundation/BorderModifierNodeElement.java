package androidx.compose.foundation;

import T.p;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.O;
import p۰۴۵m2.j;
import p۰۴۶n.C۰۶۵۷s;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNodeElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۰۳۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC۰۴۵۹p f۷۰۳۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f۷۰۳۵d;

    public BorderModifierNodeElement(float f3, AbstractC۰۴۵۹p r3, O o3) {
        this.f۷۰۳۳b = f3;
        this.f۷۰۳۴c = r3;
        this.f۷۰۳۵d = o3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return N0.e.a(this.f۷۰۳۳b, borderModifierNodeElement.f۷۰۳۳b) && j.a(this.f۷۰۳۴c, borderModifierNodeElement.f۷۰۳۴c) && j.a(this.f۷۰۳۵d, borderModifierNodeElement.f۷۰۳۵d);
    }

    public final int hashCode() {
        return this.f۷۰۳۵d.hashCode() + ((this.f۷۰۳۴c.hashCode() + (Float.hashCode(this.f۷۰۳۳b) * 31)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new C۰۶۵۷s(this.f۷۰۳۳b, this.f۷۰۳۴c, this.f۷۰۳۵d);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C۰۶۵۷s r4 = (C۰۶۵۷s) pVar;
        float f3 = r4.f۹۴۹۵x;
        float f4 = this.f۷۰۳۳b;
        boolean zA = N0.e.a(f3, f4);
        X.b bVar = r4.f۹۴۹۳A;
        if (!zA) {
            r4.f۹۴۹۵x = f4;
            bVar.I0();
        }
        AbstractC۰۴۵۹p r3 = r4.f۹۴۹۶y;
        AbstractC۰۴۵۹p r5 = this.f۷۰۳۴c;
        if (!j.a(r3, r5)) {
            r4.f۹۴۹۶y = r5;
            bVar.I0();
        }
        O o3 = r4.f۹۴۹۷z;
        O o4 = this.f۷۰۳۵d;
        if (j.a(o3, o4)) {
            return;
        }
        r4.f۹۴۹۷z = o4;
        bVar.I0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) N0.e.b(this.f۷۰۳۳b)) + ", brush=" + this.f۷۰۳۴c + ", shape=" + this.f۷۰۳۵d + ')';
    }
}
