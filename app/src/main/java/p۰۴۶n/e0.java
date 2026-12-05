package p۰۴۶n;

import p۰۰۱a0.K;
import p۰۰۱a0.u;
import p۰۳۸l.H;
import p۰۴۵m2.j;
import p۰۵۸r.M;
import p۰۵۸r.N;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۹۴۲۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M f۹۴۲۷b;

    public e0() {
        long jD = K.d(4284900966L);
        float f3 = 0;
        N n3 = new N(f3, f3, f3, f3);
        this.f۹۴۲۶a = jD;
        this.f۹۴۲۷b = n3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!e0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        j.d(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        e0 e0Var = (e0) obj;
        return u.c(this.f۹۴۲۶a, e0Var.f۹۴۲۶a) && j.a(this.f۹۴۲۷b, e0Var.f۹۴۲۷b);
    }

    public final int hashCode() {
        int i3 = u.f۶۹۸۳h;
        return this.f۹۴۲۷b.hashCode() + (Long.hashCode(this.f۹۴۲۶a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        H.f(this.f۹۴۲۶a, sb, ", drawPadding=");
        sb.append(this.f۹۴۲۷b);
        sb.append(')');
        return sb.toString();
    }
}
