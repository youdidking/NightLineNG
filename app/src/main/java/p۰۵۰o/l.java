package p۰۵۰o;

import X.d;
import Z.c;

/* JADX INFO: loaded from: classes.dex */
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۹۵۹۳a;

    public l(long j3) {
        this.f۹۵۹۳a = j3;
        if (!d.D(j3)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        return c.b(this.f۹۵۹۳a, ((l) obj).f۹۵۹۳a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f۹۵۹۳a);
    }

    public final String toString() {
        return "Open(offset=" + ((Object) c.j(this.f۹۵۹۳a)) + ')';
    }
}
