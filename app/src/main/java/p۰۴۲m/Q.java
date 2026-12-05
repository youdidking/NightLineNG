package p۰۴۲m;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements InterfaceC۰۶۲۳l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC۰۶۲۳l f۸۹۸۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۸۹۸۷b;

    public Q(InterfaceC۰۶۳۶z r3, long j3) {
        this.f۸۹۸۶a = r3;
        this.f۸۹۸۷b = j3;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۳l
    public final o0 a(m0 m0Var) {
        return new S(this.f۸۹۸۶a.a(m0Var), this.f۸۹۸۷b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q3 = (Q) obj;
        return q3.f۸۹۸۷b == this.f۸۹۸۷b && j.a(q3.f۸۹۸۶a, this.f۸۹۸۶a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f۸۹۸۷b) + (this.f۸۹۸۶a.hashCode() * 31);
    }
}
