package M0;

import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.u;

/* JADX INFO: loaded from: classes.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۴۴۷۹a;

    public c(long j3) {
        this.f۴۴۷۹a = j3;
        if (j3 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString());
        }
    }

    @Override // M0.m
    public final float a() {
        return u.d(this.f۴۴۷۹a);
    }

    @Override // M0.m
    public final long b() {
        return this.f۴۴۷۹a;
    }

    @Override // M0.m
    public final AbstractC۰۴۵۹p c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && u.c(this.f۴۴۷۹a, ((c) obj).f۴۴۷۹a);
    }

    public final int hashCode() {
        int i3 = u.f۶۹۸۳h;
        return Long.hashCode(this.f۴۴۷۹a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) u.i(this.f۴۴۷۹a)) + ')';
    }
}
