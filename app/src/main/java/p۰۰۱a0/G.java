package p۰۰۱a0;

import Z.d;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class G extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f۶۸۹۴a;

    public G(d dVar) {
        this.f۶۸۹۴a = dVar;
    }

    @Override // p۰۰۱a0.I
    public final d a() {
        return this.f۶۸۹۴a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof G) {
            return j.a(this.f۶۸۹۴a, ((G) obj).f۶۸۹۴a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f۶۸۹۴a.hashCode();
    }
}
