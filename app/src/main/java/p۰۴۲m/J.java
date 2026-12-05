package p۰۴۲m;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۸۹۵۸a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC۰۶۳۴x f۸۹۵۹b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f۸۹۶۰c;

    public J(Float f3, InterfaceC۰۶۳۴x r3) {
        this.f۸۹۵۸a = f3;
        this.f۸۹۵۹b = r3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j3 = (J) obj;
        return j.a(j3.f۸۹۵۸a, this.f۸۹۵۸a) && j.a(j3.f۸۹۵۹b, this.f۸۹۵۹b) && j3.f۸۹۶۰c == this.f۸۹۶۰c;
    }

    public final int hashCode() {
        Object obj = this.f۸۹۵۸a;
        return this.f۸۹۵۹b.hashCode() + AbstractC۰۶۲۱j.a(this.f۸۹۶۰c, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
