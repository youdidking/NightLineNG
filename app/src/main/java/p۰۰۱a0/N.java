package p۰۰۱a0;

import A.k;
import Z.c;
import p۰۳۸l.H;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final N f۶۹۲۲d = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۶۹۲۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۶۹۲۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f۶۹۲۵c;

    public /* synthetic */ N() {
        this(K.d(4278190080L), 0L, 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n3 = (N) obj;
        return u.c(this.f۶۹۲۳a, n3.f۶۹۲۳a) && c.b(this.f۶۹۲۴b, n3.f۶۹۲۴b) && this.f۶۹۲۵c == n3.f۶۹۲۵c;
    }

    public final int hashCode() {
        int i3 = u.f۶۹۸۳h;
        return Float.hashCode(this.f۶۹۲۵c) + H.b(Long.hashCode(this.f۶۹۲۳a) * 31, 31, this.f۶۹۲۴b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        H.f(this.f۶۹۲۳a, sb, ", offset=");
        sb.append((Object) c.j(this.f۶۹۲۴b));
        sb.append(", blurRadius=");
        return k.i(sb, this.f۶۹۲۵c, ')');
    }

    public N(long j3, long j4, float f3) {
        this.f۶۹۲۳a = j3;
        this.f۶۹۲۴b = j4;
        this.f۶۹۲۵c = f3;
    }
}
