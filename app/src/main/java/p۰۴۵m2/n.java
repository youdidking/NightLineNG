package p۰۴۵m2;

/* JADX INFO: loaded from: classes.dex */
public final class n implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f۹۳۰۶a;

    public n(Class cls) {
        j.f(cls, "jClass");
        this.f۹۳۰۶a = cls;
    }

    @Override // p۰۴۵m2.c
    public final Class a() {
        return this.f۹۳۰۶a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            if (j.a(this.f۹۳۰۶a, ((n) obj).f۹۳۰۶a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f۹۳۰۶a.hashCode();
    }

    public final String toString() {
        return this.f۹۳۰۶a.toString() + " (Kotlin reflection is not available)";
    }
}
