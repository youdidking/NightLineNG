package M;

/* JADX INFO: loaded from: classes.dex */
public final class p extends o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f۴۴۷۴k;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f۴۴۷۴k) {
            case 0:
                int i3 = this.f۴۴۷۳j;
                this.f۴۴۷۳j = i3 + 2;
                Object[] objArr = this.f۴۴۷۱h;
                return new a(objArr[i3], objArr[i3 + 1]);
            case 1:
                int i4 = this.f۴۴۷۳j;
                this.f۴۴۷۳j = i4 + 2;
                return this.f۴۴۷۱h[i4];
            default:
                int i5 = this.f۴۴۷۳j;
                this.f۴۴۷۳j = i5 + 2;
                return this.f۴۴۷۱h[i5 + 1];
        }
    }
}
