package M0;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f۴۵۰۲c = new o(p۰۳۶k0.c.h0(0), p۰۳۶k0.c.h0(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f۴۵۰۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f۴۵۰۴b;

    public o(long j3, long j4) {
        this.f۴۵۰۳a = j3;
        this.f۴۵۰۴b = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return N0.m.a(this.f۴۵۰۳a, oVar.f۴۵۰۳a) && N0.m.a(this.f۴۵۰۴b, oVar.f۴۵۰۴b);
    }

    public final int hashCode() {
        N0.n[] nVarArr = N0.m.f۴۶۱۱b;
        return Long.hashCode(this.f۴۵۰۴b) + (Long.hashCode(this.f۴۵۰۳a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) N0.m.d(this.f۴۵۰۳a)) + ", restLine=" + ((Object) N0.m.d(this.f۴۵۰۴b)) + ')';
    }
}
