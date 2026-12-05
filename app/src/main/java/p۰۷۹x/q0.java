package p۰۷۹x;

import H0.H;
import Z1.x;
import p۰۴۱l2.a;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۵۶q0.G;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۴t;
import p۰۵۶q0.J;
import p۰۵۶q0.P;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements InterfaceC۰۷۳۴t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f۱۲۰۸۲b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۲۰۸۳c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f۱۲۰۸۴d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f۱۲۰۸۵e;

    public q0(l0 l0Var, int i3, H h3, a aVar) {
        this.f۱۲۰۸۲b = l0Var;
        this.f۱۲۰۸۳c = i3;
        this.f۱۲۰۸۴d = h3;
        this.f۱۲۰۸۵e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return j.a(this.f۱۲۰۸۲b, q0Var.f۱۲۰۸۲b) && this.f۱۲۰۸۳c == q0Var.f۱۲۰۸۳c && j.a(this.f۱۲۰۸۴d, q0Var.f۱۲۰۸۴d) && j.a(this.f۱۲۰۸۵e, q0Var.f۱۲۰۸۵e);
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۴t
    public final I h(J j3, G g3, long j4) {
        P pA = g3.a(N0.a.a(j4, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(pA.f۱۰۰۴۵i, N0.a.g(j4));
        return j3.v0(pA.f۱۰۰۴۴h, iMin, x.f۶۸۷۸h, new H.G(j3, this, pA, iMin, 5));
    }

    public final int hashCode() {
        return this.f۱۲۰۸۵e.hashCode() + ((this.f۱۲۰۸۴d.hashCode() + AbstractC۰۶۲۱j.a(this.f۱۲۰۸۳c, this.f۱۲۰۸۲b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f۱۲۰۸۲b + ", cursorOffset=" + this.f۱۲۰۸۳c + ", transformedText=" + this.f۱۲۰۸۴d + ", textLayoutResultProvider=" + this.f۱۲۰۸۵e + ')';
    }
}
