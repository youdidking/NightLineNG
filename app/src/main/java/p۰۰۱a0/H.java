package p۰۰۱a0;

import Y0.d;
import Z.e;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class H extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f۶۸۹۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C۰۴۵۳j f۶۸۹۶b;

    public H(e eVar) {
        C۰۴۵۳j r3;
        this.f۶۸۹۵a = eVar;
        if (d.G(eVar)) {
            r3 = null;
        } else {
            r3 = K.h();
            J.b(r3, eVar);
        }
        this.f۶۸۹۶b = r3;
    }

    @Override // p۰۰۱a0.I
    public final Z.d a() {
        e eVar = this.f۶۸۹۵a;
        return new Z.d(eVar.f۶۸۰۰a, eVar.f۶۸۰۱b, eVar.f۶۸۰۲c, eVar.f۶۸۰۳d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H) {
            return j.a(this.f۶۸۹۵a, ((H) obj).f۶۸۹۵a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۶۸۹۵a.hashCode();
    }
}
