package B2;

/* JADX INFO: loaded from: classes.dex */
public final class A implements c2.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f۵۷۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThreadLocal f۵۷۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final B f۵۸۰j;

    public A(Integer num, ThreadLocal threadLocal) {
        this.f۵۷۸h = num;
        this.f۵۷۹i = threadLocal;
        this.f۵۸۰j = new B(threadLocal);
    }

    @Override // c2.i
    public final c2.i A(c2.h hVar) {
        return p۰۴۵m2.j.a(this.f۵۸۰j, hVar) ? c2.j.f۷۹۱۸h : this;
    }

    @Override // c2.i
    public final Object G(Object obj, p۰۴۱l2.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // c2.i
    public final c2.g O(c2.h hVar) {
        if (p۰۴۵m2.j.a(this.f۵۸۰j, hVar)) {
            return this;
        }
        return null;
    }

    public final void c(Object obj) {
        this.f۵۷۹i.set(obj);
    }

    public final Object d(c2.i iVar) {
        ThreadLocal threadLocal = this.f۵۷۹i;
        Object obj = threadLocal.get();
        threadLocal.set(this.f۵۷۸h);
        return obj;
    }

    @Override // c2.g
    public final c2.h getKey() {
        return this.f۵۸۰j;
    }

    @Override // c2.i
    public final c2.i k(c2.i iVar) {
        return X.k.I(this, iVar);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f۵۷۸h + ", threadLocal = " + this.f۵۷۹i + ')';
    }
}
