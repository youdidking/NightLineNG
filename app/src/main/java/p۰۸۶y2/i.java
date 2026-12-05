package p۰۸۶y2;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f۱۲۲۵۲a = new h();

    public static b a(int i3, int i4, int i5) {
        b mVar;
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = 1;
        }
        if (i3 != -2) {
            if (i3 == -1) {
                if (i4 == 1) {
                    return new m(1, 2, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i3 != 0) {
                if (i3 != Integer.MAX_VALUE) {
                    return i4 == 1 ? new b(i3, null) : new m(i3, i4, null);
                }
                return new b(Integer.MAX_VALUE, null);
            }
            mVar = i4 == 1 ? new b(0, null) : new m(1, i4, null);
        } else if (i4 == 1) {
            f.f۱۲۲۵۰g.getClass();
            mVar = new b(e.f۱۲۲۴۹b, null);
        } else {
            mVar = new m(1, i4, null);
        }
        return mVar;
    }
}
