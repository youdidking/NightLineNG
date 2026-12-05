package p۰۴۰l1;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f۸۹۱۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f۸۹۱۴b;

    public s(int i3) {
        this.f۸۹۱۳a = new SparseArray(i3);
    }

    public final void a(t tVar, int i3, int i4) {
        int iA = tVar.a(i3);
        SparseArray sparseArray = this.f۸۹۱۳a;
        s sVar = sparseArray == null ? null : (s) sparseArray.get(iA);
        if (sVar == null) {
            sVar = new s(1);
            sparseArray.put(tVar.a(i3), sVar);
        }
        if (i4 > i3) {
            sVar.a(tVar, i3 + 1, i4);
        } else {
            sVar.f۸۹۱۴b = tVar;
        }
    }
}
