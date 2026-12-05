package androidx.compose.foundation;

import T.p;
import p۰۴۵m2.j;
import p۰۴۶n.T;
import p۰۵۵q.k;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class IndicationModifierElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f۷۰۴۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p۰۴۶n.U f۷۰۴۴c;

    public IndicationModifierElement(k kVar, p۰۴۶n.U u3) {
        this.f۷۰۴۳b = kVar;
        this.f۷۰۴۴c = u3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return j.a(this.f۷۰۴۳b, indicationModifierElement.f۷۰۴۳b) && j.a(this.f۷۰۴۴c, indicationModifierElement.f۷۰۴۴c);
    }

    public final int hashCode() {
        return this.f۷۰۴۴c.hashCode() + (this.f۷۰۴۳b.hashCode() * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        InterfaceC۰۷۷۸m r3 = this.f۷۰۴۴c.b(this.f۷۰۴۳b);
        T t3 = new T();
        t3.f۹۳۶۲w = r3;
        t3.I0(r3);
        return t3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        T t3 = (T) pVar;
        InterfaceC۰۷۷۸m r3 = this.f۷۰۴۴c.b(this.f۷۰۴۳b);
        t3.J0(t3.f۹۳۶۲w);
        t3.f۹۳۶۲w = r3;
        t3.I0(r3);
    }
}
