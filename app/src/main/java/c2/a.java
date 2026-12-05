package c2;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f۷۹۱۰h;

    public a(h hVar) {
        this.f۷۹۱۰h = hVar;
    }

    @Override // c2.i
    public i A(h hVar) {
        return X.k.F(this, hVar);
    }

    @Override // c2.i
    public final Object G(Object obj, p۰۴۱l2.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // c2.i
    public g O(h hVar) {
        return X.k.y(this, hVar);
    }

    @Override // c2.g
    public final h getKey() {
        return this.f۷۹۱۰h;
    }

    @Override // c2.i
    public final i k(i iVar) {
        return X.k.I(this, iVar);
    }
}
