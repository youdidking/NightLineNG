package T;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f۶۴۵۸a;

    public e(float f3) {
        this.f۶۴۵۸a = f3;
    }

    @Override // T.c
    public final int a(int i3, int i4, N0.k kVar) {
        return Math.round((1 + this.f۶۴۵۸a) * ((i4 - i3) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f۶۴۵۸a, ((e) obj).f۶۴۵۸a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f۶۴۵۸a);
    }

    public final String toString() {
        return A.k.i(new StringBuilder("Horizontal(bias="), this.f۶۴۵۸a, ')');
    }
}
