package androidx.compose.material3.internal;

import F.C۰۱۵۵s;
import F.C۰۱۵۷u;
import T.p;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۵۴p.X;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
final class DraggableAnchorsElement<T> extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۱۵۵s f۷۱۸۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f۷۱۸۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final X f۷۱۸۴d;

    public DraggableAnchorsElement(C۰۱۵۵s r3, e eVar) {
        X x3 = X.f۹۷۹۵h;
        this.f۷۱۸۲b = r3;
        this.f۷۱۸۳c = eVar;
        this.f۷۱۸۴d = x3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraggableAnchorsElement)) {
            return false;
        }
        DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) obj;
        return j.a(this.f۷۱۸۲b, draggableAnchorsElement.f۷۱۸۲b) && this.f۷۱۸۳c == draggableAnchorsElement.f۷۱۸۳c && this.f۷۱۸۴d == draggableAnchorsElement.f۷۱۸۴d;
    }

    public final int hashCode() {
        return this.f۷۱۸۴d.hashCode() + ((this.f۷۱۸۳c.hashCode() + (this.f۷۱۸۲b.hashCode() * 31)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        C۰۱۵۷u r3 = new C۰۱۵۷u();
        r3.f۲۰۵۰u = this.f۷۱۸۲b;
        r3.f۲۰۵۱v = this.f۷۱۸۳c;
        r3.f۲۰۵۲w = this.f۷۱۸۴d;
        return r3;
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C۰۱۵۷u r3 = (C۰۱۵۷u) pVar;
        r3.f۲۰۵۰u = this.f۷۱۸۲b;
        r3.f۲۰۵۱v = this.f۷۱۸۳c;
        r3.f۲۰۵۲w = this.f۷۱۸۴d;
    }
}
