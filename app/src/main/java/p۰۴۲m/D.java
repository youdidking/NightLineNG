package p۰۴۲m;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC۰۶۲۳l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f۸۹۳۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۸۹۳۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f۸۹۳۵c;

    public D(l0 l0Var, int i3, long j3) {
        this.f۸۹۳۳a = l0Var;
        this.f۸۹۳۴b = i3;
        this.f۸۹۳۵c = j3;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۳l
    public final o0 a(m0 m0Var) {
        return new r0(this.f۸۹۳۳a.f(m0Var), this.f۸۹۳۴b, this.f۸۹۳۵c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof D)) {
            return false;
        }
        D d3 = (D) obj;
        if (j.a(d3.f۸۹۳۳a, this.f۸۹۳۳a) && d3.f۸۹۳۴b == this.f۸۹۳۴b) {
            return d3.f۸۹۳۵c == this.f۸۹۳۵c;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f۸۹۳۵c) + ((AbstractC۰۶۲۱j.c(this.f۸۹۳۴b) + (this.f۸۹۳۳a.hashCode() * 31)) * 31);
    }
}
