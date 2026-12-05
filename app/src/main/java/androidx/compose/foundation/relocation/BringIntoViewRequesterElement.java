package androidx.compose.foundation.relocation;

import T.p;
import p۰۴۵m2.j;
import p۰۶۲s0.U;
import p۰۶۸u.c;
import p۰۶۸u.d;

/* JADX INFO: loaded from: classes.dex */
final class BringIntoViewRequesterElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f۷۱۴۸b;

    public BringIntoViewRequesterElement(c cVar) {
        this.f۷۱۴۸b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BringIntoViewRequesterElement) {
                if (j.a(this.f۷۱۴۸b, ((BringIntoViewRequesterElement) obj).f۷۱۴۸b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f۷۱۴۸b.hashCode();
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        d dVar = new d();
        dVar.f۱۱۵۴۱u = this.f۷۱۴۸b;
        return dVar;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        d dVar = (d) pVar;
        c cVar = dVar.f۱۱۵۴۱u;
        if (cVar instanceof c) {
            j.d(cVar, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            cVar.f۱۱۵۴۰a.n(dVar);
        }
        c cVar2 = this.f۷۱۴۸b;
        if (cVar2 instanceof c) {
            cVar2.f۱۱۵۴۰a.b(dVar);
        }
        dVar.f۱۱۵۴۱u = cVar2;
    }
}
