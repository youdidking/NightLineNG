package M2;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L2.a f۴۵۷۰a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final L2.a f۴۵۷۱b;

    public e(L2.a aVar, L2.a aVar2) {
        this.f۴۵۷۰a = aVar;
        this.f۴۵۷۱b = aVar2;
    }

    public String a() {
        return "";
    }

    public abstract int b();

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return toString().equals(obj.toString());
        }
        return false;
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final String toString() {
        return "<" + getClass().getName() + "(" + a() + ")>";
    }
}
