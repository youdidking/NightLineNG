package B;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements p۰۵۶q0.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f۲۰۹a = new Q();

    @Override // p۰۵۶q0.H
    public final p۰۵۶q0.I c(p۰۵۶q0.J j3, List list, long j4) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        Integer numValueOf = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(((p۰۵۶q0.G) list.get(i3)).a(j4));
        }
        int size2 = arrayList.size();
        Integer numValueOf2 = numValueOf;
        for (int i4 = 0; i4 < size2; i4++) {
            numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((p۰۵۶q0.P) arrayList.get(i4)).f۱۰۰۴۴h));
        }
        int iIntValue = numValueOf2.intValue();
        int size3 = arrayList.size();
        for (int i5 = 0; i5 < size3; i5++) {
            numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((p۰۵۶q0.P) arrayList.get(i5)).f۱۰۰۴۵i));
        }
        return j3.v0(iIntValue, numValueOf.intValue(), Z1.x.f۶۸۷۸h, new P(0, arrayList));
    }
}
