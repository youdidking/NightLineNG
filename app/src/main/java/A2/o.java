package A2;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۹۰z2.InterfaceC۰۹۱۶e;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p۰۴۱l2.f f۱۴۳l;

    public o(p۰۴۱l2.f fVar, InterfaceC۰۹۱۶e r3, c2.i iVar, int i3, int i4) {
        super(i3, i4, iVar, r3);
        this.f۱۴۳l = fVar;
    }

    @Override // A2.g
    public final g c(c2.i iVar, int i3, int i4) {
        return new o(this.f۱۴۳l, this.f۱۲۴k, iVar, i3, i4);
    }

    @Override // A2.i
    public final Object f(InterfaceC۰۹۱۷f r3, c2.d dVar) throws Throwable {
        Object objE = AbstractC۰۸۸۳z.e(new n(this, r3, null), dVar);
        return objE == p۰۱۱d2.a.f۸۰۵۰h ? objE : Y1.n.f۶۷۷۲a;
    }
}
