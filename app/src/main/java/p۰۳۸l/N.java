package p۰۳۸l;

import p۰۴۱l2.c;
import p۰۴۲m.InterfaceC۰۶۳۶z;
import p۰۴۲m.l0;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f۸۷۶۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC۰۶۳۶z f۸۷۶۷b;

    public N(c cVar, l0 l0Var) {
        this.f۸۷۶۶a = cVar;
        this.f۸۷۶۷b = l0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n3 = (N) obj;
        return j.a(this.f۸۷۶۶a, n3.f۸۷۶۶a) && j.a(this.f۸۷۶۷b, n3.f۸۷۶۷b);
    }

    public final int hashCode() {
        return this.f۸۷۶۷b.hashCode() + (this.f۸۷۶۶a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f۸۷۶۶a + ", animationSpec=" + this.f۸۷۶۷b + ')';
    }
}
