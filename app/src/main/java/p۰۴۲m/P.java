package p۰۴۲m;

import p۰۳۸l.H;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class P implements InterfaceC۰۶۳۶z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۸۹۸۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۸۹۸۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۸۹۸۵c;

    public P(float f3, float f4, Object obj) {
        this.f۸۹۸۳a = f3;
        this.f۸۹۸۴b = f4;
        this.f۸۹۸۵c = obj;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۳l
    public final o0 a(m0 m0Var) {
        Object obj = this.f۸۹۸۵c;
        return new q0(this.f۸۹۸۳a, this.f۸۹۸۴b, obj == null ? null : (r) m0Var.f۹۱۴۹a.i(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof P)) {
            return false;
        }
        P p3 = (P) obj;
        return p3.f۸۹۸۳a == this.f۸۹۸۳a && p3.f۸۹۸۴b == this.f۸۹۸۴b && j.a(p3.f۸۹۸۵c, this.f۸۹۸۵c);
    }

    public final int hashCode() {
        Object obj = this.f۸۹۸۵c;
        return Float.hashCode(this.f۸۹۸۴b) + H.a(this.f۸۹۸۳a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ P(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
