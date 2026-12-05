package T;

/* JADX INFO: loaded from: classes.dex */
public final class k implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f۶۴۶۵b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f۶۴۶۶c;

    public k(q qVar, q qVar2) {
        this.f۶۴۶۵b = qVar;
        this.f۶۴۶۶c = qVar2;
    }

    @Override // T.q
    public final boolean a(p۰۴۱l2.c cVar) {
        return this.f۶۴۶۵b.a(cVar) && this.f۶۴۶۶c.a(cVar);
    }

    @Override // T.q
    public final Object b(Object obj, p۰۴۱l2.e eVar) {
        return this.f۶۴۶۶c.b(this.f۶۴۶۵b.b(obj, eVar), eVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (p۰۴۵m2.j.a(this.f۶۴۶۵b, kVar.f۶۴۶۵b) && p۰۴۵m2.j.a(this.f۶۴۶۶c, kVar.f۶۴۶۶c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f۶۴۶۶c.hashCode() * 31) + this.f۶۴۶۵b.hashCode();
    }

    public final String toString() {
        return "[" + ((String) b("", j.f۶۴۶۴i)) + ']';
    }
}
