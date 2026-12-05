package E;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d2 implements p۰۰۱a0.v, p۰۴۵m2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۱۳۷۷a;

    public d2(B2.k kVar) {
        this.f۱۳۷۷a = kVar;
    }

    @Override // p۰۰۱a0.v
    public final /* synthetic */ long a() {
        return ((p۰۰۱a0.u) this.f۱۳۷۷a.invoke()).f۶۹۸۴a;
    }

    @Override // p۰۴۵m2.f
    public final Y1.c b() {
        return this.f۱۳۷۷a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p۰۰۱a0.v) || !(obj instanceof p۰۴۵m2.f)) {
            return false;
        }
        return p۰۴۵m2.j.a(this.f۱۳۷۷a, ((p۰۴۵m2.f) obj).b());
    }

    public final int hashCode() {
        return this.f۱۳۷۷a.hashCode();
    }
}
