package p۰۸۶y2;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f۱۲۲۵۱a;

    public g(Throwable th) {
        this.f۱۲۲۵۱a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (j.a(this.f۱۲۲۵۱a, ((g) obj).f۱۲۲۵۱a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f۱۲۲۵۱a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p۰۸۶y2.h
    public final String toString() {
        return "Closed(" + this.f۱۲۲۵۱a + ')';
    }
}
