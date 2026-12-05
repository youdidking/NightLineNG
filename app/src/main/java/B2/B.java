package B2;

/* JADX INFO: loaded from: classes.dex */
public final class B implements c2.h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThreadLocal f۵۸۱h;

    public B(ThreadLocal threadLocal) {
        this.f۵۸۱h = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B) && p۰۴۵m2.j.a(this.f۵۸۱h, ((B) obj).f۵۸۱h);
    }

    public final int hashCode() {
        return this.f۵۸۱h.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f۵۸۱h + ')';
    }
}
