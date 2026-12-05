package p۰۷۸w2;

import B2.AbstractC۰۰۴۱a;
import X.k;
import Y1.n;
import c2.d;
import c2.i;
import p۰۴۱l2.e;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends n0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f۱۱۷۳۲k;

    public h0(i iVar, e eVar) {
        super(iVar, false);
        this.f۱۱۷۳۲k = k.w(this, this, eVar);
    }

    @Override // p۰۷۸w2.g0
    public final void a0() {
        try {
            AbstractC۰۰۴۱a.h(k.C(this.f۱۱۷۳۲k), n.f۶۷۷۲a, null);
        } catch (Throwable th) {
            resumeWith(Y0.d.s(th));
            throw th;
        }
    }
}
