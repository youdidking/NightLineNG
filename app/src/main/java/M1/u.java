package M1;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۴۵۵۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f۴۵۵۷b;

    public u(String str, v vVar) {
        p۰۴۵m2.j.f(str, "text");
        this.f۴۵۵۶a = str;
        this.f۴۵۵۷b = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return p۰۴۵m2.j.a(this.f۴۵۵۶a, uVar.f۴۵۵۶a) && this.f۴۵۵۷b == uVar.f۴۵۵۷b;
    }

    public final int hashCode() {
        return this.f۴۵۵۷b.hashCode() + (this.f۴۵۵۶a.hashCode() * 31);
    }

    public final String toString() {
        return "UiMessage(text=" + this.f۴۵۵۶a + ", kind=" + this.f۴۵۵۷b + ")";
    }
}
