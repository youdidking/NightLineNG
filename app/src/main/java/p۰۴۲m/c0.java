package p۰۴۲m;

import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f۹۰۶۱a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۹۰۶۲b;

    public c0(Object obj, Object obj2) {
        this.f۹۰۶۱a = obj;
        this.f۹۰۶۲b = obj2;
    }

    @Override // p۰۴۲m.b0
    public final Object b() {
        return this.f۹۰۶۱a;
    }

    @Override // p۰۴۲m.b0
    public final Object c() {
        return this.f۹۰۶۲b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (j.a(this.f۹۰۶۱a, b0Var.b())) {
                if (j.a(this.f۹۰۶۲b, b0Var.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f۹۰۶۱a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f۹۰۶۲b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
