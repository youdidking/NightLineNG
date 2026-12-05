package M;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g f۴۴۷۵k;

    public q(g gVar) {
        this.f۴۴۷۵k = gVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.f۴۴۷۳j;
        this.f۴۴۷۳j = i3 + 2;
        Object[] objArr = this.f۴۴۷۱h;
        return new b(this.f۴۴۷۵k, objArr[i3], objArr[i3 + 1]);
    }
}
