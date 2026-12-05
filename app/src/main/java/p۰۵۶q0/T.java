package p۰۵۶q0;

import A.i;
import B.P;
import N0.a;
import Z1.x;
import java.util.ArrayList;
import java.util.List;
import p۰۳۶k0.c;
import p۰۶۲s0.C;

/* JADX INFO: loaded from: classes.dex */
public final class T extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T f۱۰۰۵۴b = new T("Undefined intrinsics block and it is required");

    @Override // p۰۵۶q0.H
    public final I c(J j3, List list, long j4) {
        boolean zIsEmpty = list.isEmpty();
        x xVar = x.f۶۸۷۸h;
        if (zIsEmpty) {
            return j3.v0(a.j(j4), a.i(j4), xVar, Q.f۱۰۰۵۰k);
        }
        if (list.size() == 1) {
            P pA = ((G) list.get(0)).a(j4);
            return j3.v0(c.R(pA.f۱۰۰۴۴h, j4), c.Q(pA.f۱۰۰۴۵i, j4), xVar, new i(pA, 6));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(((G) list.get(i3)).a(j4));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i4 = 0; i4 < size2; i4++) {
            P p3 = (P) arrayList.get(i4);
            iMax = Math.max(p3.f۱۰۰۴۴h, iMax);
            iMax2 = Math.max(p3.f۱۰۰۴۵i, iMax2);
        }
        return j3.v0(c.R(iMax, j4), c.Q(iMax2, j4), xVar, new P(8, arrayList));
    }
}
