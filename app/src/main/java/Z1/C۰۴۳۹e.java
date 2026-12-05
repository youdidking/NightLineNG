package Z1;

import java.util.RandomAccess;

/* JADX INFO: renamed from: Z1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۳۹e extends AbstractC۰۴۴۰f implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC۰۴۴۰f f۶۸۶۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f۶۸۶۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f۶۸۶۷j;

    public C۰۴۳۹e(AbstractC۰۴۴۰f r3, int i3, int i4) {
        p۰۴۵m2.j.f(r3, "list");
        this.f۶۸۶۵h = r3;
        this.f۶۸۶۶i = i3;
        X.k.n(i3, i4, r3.b());
        this.f۶۸۶۷j = i4 - i3;
    }

    @Override // Z1.AbstractC۰۴۳۵a
    public final int b() {
        return this.f۶۸۶۷j;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        int i4 = this.f۶۸۶۷j;
        if (i3 < 0 || i3 >= i4) {
            throw new IndexOutOfBoundsException(p۰۳۸l.H.d(i3, "index: ", ", size: ", i4));
        }
        return this.f۶۸۶۵h.get(this.f۶۸۶۶i + i3);
    }
}
