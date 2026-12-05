package androidx.room;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p۰۸۷z.s f۷۵۸۲a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f۷۵۸۳b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f۷۵۸۴c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f۷۵۸۵d;

    public n(p۰۸۷z.s sVar, int[] iArr, String[] strArr) {
        this.f۷۵۸۲a = sVar;
        this.f۷۵۸۳b = iArr;
        this.f۷۵۸۴c = strArr;
        this.f۷۵۸۵d = (strArr.length == 0) ^ true ? Y0.d.N(strArr[0]) : Z1.y.f۶۸۷۹h;
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final void a(Set set) {
        p۰۴۵m2.j.f(set, "invalidatedTablesIds");
        int[] iArr = this.f۷۵۸۳b;
        int length = iArr.length;
        Set setL = Z1.y.f۶۸۷۹h;
        if (length != 0) {
            int i3 = 0;
            if (length != 1) {
                p۰۰۲a2.h hVar = new p۰۰۲a2.h();
                int length2 = iArr.length;
                int i4 = 0;
                while (i3 < length2) {
                    int i5 = i4 + 1;
                    if (set.contains(Integer.valueOf(iArr[i3]))) {
                        hVar.add(this.f۷۵۸۴c[i4]);
                    }
                    i3++;
                    i4 = i5;
                }
                setL = Y0.d.l(hVar);
            } else if (set.contains(Integer.valueOf(iArr[0]))) {
                setL = this.f۷۵۸۵d;
            }
        }
        if (!setL.isEmpty()) {
            this.f۷۵۸۲a.H(setL);
        }
    }
}
