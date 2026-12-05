package p۰۴۰l1;

/* JADX INFO: loaded from: classes.dex */
public final class o implements n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f۸۸۹۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۸۹۱i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۸۸۹۲j = -1;

    public o(int i3) {
        this.f۸۸۹۰h = i3;
    }

    @Override // p۰۴۰l1.n
    public final boolean e(CharSequence charSequence, int i3, int i4, t tVar) {
        int i5 = this.f۸۸۹۰h;
        if (i3 > i5 || i5 >= i4) {
            return i4 <= i5;
        }
        this.f۸۸۹۱i = i3;
        this.f۸۸۹۲j = i4;
        return false;
    }

    @Override // p۰۴۰l1.n
    public final Object c() {
        return this;
    }
}
