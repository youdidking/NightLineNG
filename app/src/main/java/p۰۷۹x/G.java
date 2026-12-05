package p۰۷۹x;

import H0.H;
import Z1.x;
import p۰۴۱l2.a;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;
import p۰۵۶q0.I;
import p۰۵۶q0.InterfaceC۰۷۳۴t;
import p۰۵۶q0.J;
import p۰۵۶q0.P;

/* JADX INFO: loaded from: classes.dex */
public final class G implements InterfaceC۰۷۳۴t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f۱۱۷۹۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f۱۱۷۹۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f۱۱۷۹۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f۱۱۷۹۷e;

    public G(l0 l0Var, int i3, H h3, a aVar) {
        this.f۱۱۷۹۴b = l0Var;
        this.f۱۱۷۹۵c = i3;
        this.f۱۱۷۹۶d = h3;
        this.f۱۱۷۹۷e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g3 = (G) obj;
        return j.a(this.f۱۱۷۹۴b, g3.f۱۱۷۹۴b) && this.f۱۱۷۹۵c == g3.f۱۱۷۹۵c && j.a(this.f۱۱۷۹۶d, g3.f۱۱۷۹۶d) && j.a(this.f۱۱۷۹۷e, g3.f۱۱۷۹۷e);
    }

    @Override // p۰۵۶q0.InterfaceC۰۷۳۴t
    public final I h(J j3, p۰۵۶q0.G g3, long j4) {
        P pA = g3.a(g3.M(N0.a.g(j4)) < N0.a.h(j4) ? j4 : N0.a.a(j4, 0, Integer.MAX_VALUE, 0, 0, 13));
        int iMin = Math.min(pA.f۱۰۰۴۴h, N0.a.h(j4));
        return j3.v0(iMin, pA.f۱۰۰۴۵i, x.f۶۸۷۸h, new H.G(j3, this, pA, iMin, 4));
    }

    public final int hashCode() {
        return this.f۱۱۷۹۷e.hashCode() + ((this.f۱۱۷۹۶d.hashCode() + AbstractC۰۶۲۱j.a(this.f۱۱۷۹۵c, this.f۱۱۷۹۴b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f۱۱۷۹۴b + ", cursorOffset=" + this.f۱۱۷۹۵c + ", transformedText=" + this.f۱۱۷۹۶d + ", textLayoutResultProvider=" + this.f۱۱۷۹۷e + ')';
    }
}
