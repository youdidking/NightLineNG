package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۶۸f extends C۰۴۶۹g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f۷۳۴۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f۷۳۴۸m;

    public C۰۴۶۸f(byte[] bArr, int i3, int i4) {
        super(bArr);
        C۰۴۶۹g.c(i3, i3 + i4, bArr.length);
        this.f۷۳۴۷l = i3;
        this.f۷۳۴۸m = i4;
    }

    @Override // androidx.datastore.preferences.protobuf.C۰۴۶۹g
    public final byte b(int i3) {
        int i4 = this.f۷۳۴۸m;
        if (((i4 - (i3 + 1)) | i3) >= 0) {
            return this.f۷۳۵۴i[this.f۷۳۴۷l + i3];
        }
        if (i3 < 0) {
            throw new ArrayIndexOutOfBoundsException(A.k.d(i3, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(p۰۳۸l.H.d(i3, "Index > length: ", ", ", i4));
    }

    @Override // androidx.datastore.preferences.protobuf.C۰۴۶۹g
    public final void i(int i3, byte[] bArr) {
        System.arraycopy(this.f۷۳۵۴i, this.f۷۳۴۷l, bArr, 0, i3);
    }

    @Override // androidx.datastore.preferences.protobuf.C۰۴۶۹g
    public final int j() {
        return this.f۷۳۴۷l;
    }

    @Override // androidx.datastore.preferences.protobuf.C۰۴۶۹g
    public final byte k(int i3) {
        return this.f۷۳۵۴i[this.f۷۳۴۷l + i3];
    }

    @Override // androidx.datastore.preferences.protobuf.C۰۴۶۹g
    public final int size() {
        return this.f۷۳۴۸m;
    }
}
