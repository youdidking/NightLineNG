package s1;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Comparable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f۱۰۸۳۷h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f۱۰۸۳۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f۱۰۸۳۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f۱۰۸۴۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f۱۰۸۴۱l;

    public t(u uVar, Bundle bundle, boolean z3, int i3, boolean z4) {
        p۰۴۵m2.j.f(uVar, "destination");
        this.f۱۰۸۳۷h = uVar;
        this.f۱۰۸۳۸i = bundle;
        this.f۱۰۸۳۹j = z3;
        this.f۱۰۸۴۰k = i3;
        this.f۱۰۸۴۱l = z4;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(t tVar) {
        p۰۴۵m2.j.f(tVar, "other");
        boolean z3 = tVar.f۱۰۸۳۹j;
        boolean z4 = this.f۱۰۸۳۹j;
        if (z4 && !z3) {
            return 1;
        }
        if (!z4 && z3) {
            return -1;
        }
        int i3 = this.f۱۰۸۴۰k - tVar.f۱۰۸۴۰k;
        if (i3 > 0) {
            return 1;
        }
        if (i3 < 0) {
            return -1;
        }
        Bundle bundle = tVar.f۱۰۸۳۸i;
        Bundle bundle2 = this.f۱۰۸۳۸i;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            p۰۴۵m2.j.c(bundle);
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z5 = tVar.f۱۰۸۴۱l;
        boolean z6 = this.f۱۰۸۴۱l;
        if (!z6 || z5) {
            return (z6 || !z5) ? 0 : -1;
        }
        return 1;
    }
}
