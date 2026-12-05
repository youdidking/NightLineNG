package androidx.compose.ui.graphics;

import T.p;
import p۰۰۱a0.C۰۴۵۸o;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.U;
import p۰۶۲s0.b0;

/* JADX INFO: loaded from: classes.dex */
final class BlockGraphicsLayerElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۲۱۴b;

    public BlockGraphicsLayerElement(c cVar) {
        this.f۷۲۱۴b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && j.a(this.f۷۲۱۴b, ((BlockGraphicsLayerElement) obj).f۷۲۱۴b);
    }

    public final int hashCode() {
        return this.f۷۲۱۴b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new C۰۴۵۸o(this.f۷۲۱۴b);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C۰۴۵۸o r3 = (C۰۴۵۸o) pVar;
        r3.f۶۹۷۱u = this.f۷۲۱۴b;
        b0 b0Var = AbstractC۰۷۷۲g.r(r3, 2).f۱۰۶۵۶u;
        if (b0Var != null) {
            b0Var.m1(r3.f۶۹۷۱u, true);
        }
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f۷۲۱۴b + ')';
    }
}
