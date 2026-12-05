package androidx.compose.ui.input.nestedscroll;

import A.h;
import G0.C۰۱۷۲l;
import T.p;
import p۰۳۹l0.f;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class NestedScrollElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p۰۳۹l0.a f۷۲۳۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C۰۱۷۲l f۷۲۳۴c;

    public NestedScrollElement(p۰۳۹l0.a aVar, C۰۱۷۲l r3) {
        this.f۷۲۳۳b = aVar;
        this.f۷۲۳۴c = r3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return j.a(nestedScrollElement.f۷۲۳۳b, this.f۷۲۳۳b) && j.a(nestedScrollElement.f۷۲۳۴c, this.f۷۲۳۴c);
    }

    public final int hashCode() {
        int iHashCode = this.f۷۲۳۳b.hashCode() * 31;
        C۰۱۷۲l r3 = this.f۷۲۳۴c;
        return iHashCode + (r3 != null ? r3.hashCode() : 0);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new f(this.f۷۲۳۳b, this.f۷۲۳۴c);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        f fVar = (f) pVar;
        fVar.f۸۸۶۵u = this.f۷۲۳۳b;
        C۰۱۷۲l r3 = fVar.f۸۸۶۶v;
        if (((f) r3.f۲۴۴۱b) == fVar) {
            r3.f۲۴۴۱b = null;
        }
        C۰۱۷۲l r4 = this.f۷۲۳۴c;
        if (r4 == null) {
            fVar.f۸۸۶۶v = new C۰۱۷۲l(11);
        } else if (!r4.equals(r3)) {
            fVar.f۸۸۶۶v = r4;
        }
        if (fVar.f۶۴۸۲t) {
            C۰۱۷۲l r5 = fVar.f۸۸۶۶v;
            r5.f۲۴۴۱b = fVar;
            r5.f۲۴۴۲c = new h(21, fVar);
            r5.f۲۴۴۳d = fVar.w0();
        }
    }
}
