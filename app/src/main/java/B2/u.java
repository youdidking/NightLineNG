package B2;

import p۰۷۸w2.AbstractC۰۸۵۹a;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: loaded from: classes.dex */
public class u extends AbstractC۰۸۵۹a implements p۰۱۵e2.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c2.d f۶۳۴k;

    public u(c2.d dVar, c2.i iVar) {
        super(iVar, true);
        this.f۶۳۴k = dVar;
    }

    @Override // p۰۷۸w2.g0
    public final boolean T() {
        return true;
    }

    @Override // p۰۱۵e2.d
    public final p۰۱۵e2.d getCallerFrame() {
        c2.d dVar = this.f۶۳۴k;
        if (dVar instanceof p۰۱۵e2.d) {
            return (p۰۱۵e2.d) dVar;
        }
        return null;
    }

    @Override // p۰۷۸w2.g0
    public void s(Object obj) {
        AbstractC۰۰۴۱a.h(X.k.C(this.f۶۳۴k), AbstractC۰۸۸۳z.s(obj), null);
    }

    @Override // p۰۷۸w2.g0
    public void t(Object obj) {
        this.f۶۳۴k.resumeWith(AbstractC۰۸۸۳z.s(obj));
    }
}
