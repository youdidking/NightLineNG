package p۰۵۰o;

import p۰۰۱a0.u;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۹۵۵۵a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۹۵۵۶b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۹۵۵۷c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f۹۵۵۸d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f۹۵۵۹e;

    public b(long j3, long j4, long j5, long j6, long j7) {
        this.f۹۵۵۵a = j3;
        this.f۹۵۵۶b = j4;
        this.f۹۵۵۷c = j5;
        this.f۹۵۵۸d = j6;
        this.f۹۵۵۹e = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return u.c(this.f۹۵۵۵a, bVar.f۹۵۵۵a) && u.c(this.f۹۵۵۶b, bVar.f۹۵۵۶b) && u.c(this.f۹۵۵۷c, bVar.f۹۵۵۷c) && u.c(this.f۹۵۵۸d, bVar.f۹۵۵۸d) && u.c(this.f۹۵۵۹e, bVar.f۹۵۵۹e);
    }

    public final int hashCode() {
        int i3 = u.f۶۹۸۳h;
        return Long.hashCode(this.f۹۵۵۹e) + H.b(H.b(H.b(Long.hashCode(this.f۹۵۵۵a) * 31, 31, this.f۹۵۵۶b), 31, this.f۹۵۵۷c), 31, this.f۹۵۵۸d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        H.f(this.f۹۵۵۵a, sb, ", textColor=");
        H.f(this.f۹۵۵۶b, sb, ", iconColor=");
        H.f(this.f۹۵۵۷c, sb, ", disabledTextColor=");
        H.f(this.f۹۵۵۸d, sb, ", disabledIconColor=");
        sb.append((Object) u.i(this.f۹۵۵۹e));
        sb.append(')');
        return sb.toString();
    }
}
