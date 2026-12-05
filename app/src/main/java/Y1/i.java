package Y1;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Throwable f۶۷۶۳h;

    public i(Throwable th) {
        p۰۴۵m2.j.f(th, "exception");
        this.f۶۷۶۳h = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            if (p۰۴۵m2.j.a(this.f۶۷۶۳h, ((i) obj).f۶۷۶۳h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f۶۷۶۳h.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f۶۷۶۳h + ')';
    }
}
