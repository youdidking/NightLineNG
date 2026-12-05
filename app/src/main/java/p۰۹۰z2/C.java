package p۰۹۰z2;

import A2.r;
import c2.d;
import c2.i;

/* JADX INFO: loaded from: classes.dex */
public final class C implements T, InterfaceC۰۹۱۶e, r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ T f۱۲۴۷۸h;

    public C(V v3) {
        this.f۱۲۴۷۸h = v3;
    }

    @Override // p۰۹۰z2.T
    public final Object getValue() {
        return this.f۱۲۴۷۸h.getValue();
    }

    @Override // A2.r
    public final InterfaceC۰۹۱۶e h(i iVar, int i3, int i4) {
        return (((i3 < 0 || i3 >= 2) && i3 != -2) || i4 != 2) ? H.l(this, iVar, i3, i4) : this;
    }

    @Override // p۰۹۰z2.InterfaceC۰۹۱۶e
    public final Object k(InterfaceC۰۹۱۷f r3, d dVar) {
        return this.f۱۲۴۷۸h.k(r3, dVar);
    }
}
