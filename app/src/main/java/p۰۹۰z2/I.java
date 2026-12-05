package p۰۹۰z2;

import A2.AbstractC۰۰۰۱b;
import A2.AbstractC۰۰۰۳d;
import c2.d;
import p۰۷۸w2.C۰۸۶۵g;

/* JADX INFO: loaded from: classes.dex */
public final class I extends AbstractC۰۰۰۳d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f۱۲۵۰۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C۰۸۶۵g f۱۲۵۰۲b;

    @Override // A2.AbstractC۰۰۰۳d
    public final boolean a(AbstractC۰۰۰۱b r5) {
        G g3 = (G) r5;
        if (this.f۱۲۵۰۱a >= 0) {
            return false;
        }
        long j3 = g3.f۱۲۴۹۴p;
        if (j3 < g3.f۱۲۴۹۵q) {
            g3.f۱۲۴۹۵q = j3;
        }
        this.f۱۲۵۰۱a = j3;
        return true;
    }

    @Override // A2.AbstractC۰۰۰۳d
    public final d[] b(AbstractC۰۰۰۱b r5) {
        long j3 = this.f۱۲۵۰۱a;
        this.f۱۲۵۰۱a = -1L;
        this.f۱۲۵۰۲b = null;
        return ((G) r5).w(j3);
    }
}
