package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC۰۴۶۳a f۷۳۱۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f۷۳۱۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f۷۳۱۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f۷۳۱۹d;

    public W(AbstractC۰۴۶۳a r4, String str, Object[] objArr) {
        char cCharAt;
        this.f۷۳۱۶a = r4;
        this.f۷۳۱۷b = str;
        this.f۷۳۱۸c = objArr;
        int iCharAt = str.charAt(0);
        if (iCharAt >= 55296) {
            int i3 = iCharAt & 8191;
            int i4 = 1;
            int i5 = 13;
            while (true) {
                int i6 = i4 + 1;
                cCharAt = str.charAt(i4);
                if (cCharAt < 55296) {
                    break;
                }
                i3 |= (cCharAt & 8191) << i5;
                i5 += 13;
                i4 = i6;
            }
            iCharAt = i3 | (cCharAt << i5);
        }
        this.f۷۳۱۹d = iCharAt;
    }

    public final AbstractC۰۴۶۳a a() {
        return this.f۷۳۱۶a;
    }

    public final Object[] b() {
        return this.f۷۳۱۸c;
    }

    public final String c() {
        return this.f۷۳۱۷b;
    }

    public final int d() {
        return (this.f۷۳۱۹d & 1) == 1 ? 1 : 2;
    }
}
