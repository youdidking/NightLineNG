package Z1;

/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractC۰۴۳۶b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۶۸۴۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f۶۸۴۳k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ G f۶۸۴۴l;

    public F(G g3) {
        this.f۶۸۴۴l = g3;
        this.f۶۸۴۲j = g3.b();
        this.f۶۸۴۳k = g3.f۶۸۴۷j;
    }

    @Override // Z1.AbstractC۰۴۳۶b
    public final void a() {
        int i3 = this.f۶۸۴۲j;
        if (i3 == 0) {
            this.f۶۸۵۹h = 2;
            return;
        }
        G g3 = this.f۶۸۴۴l;
        Object[] objArr = g3.f۶۸۴۵h;
        int i4 = this.f۶۸۴۳k;
        this.f۶۸۶۰i = objArr[i4];
        this.f۶۸۵۹h = 1;
        this.f۶۸۴۳k = (i4 + 1) % g3.f۶۸۴۶i;
        this.f۶۸۴۲j = i3 - 1;
    }
}
