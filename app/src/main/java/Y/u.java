package Y;

import java.util.Arrays;
import java.util.Comparator;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.E;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f۶۷۵۶a = new u();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        s sVar = (s) obj;
        s sVar2 = (s) obj2;
        if (sVar == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets".toString());
        }
        if (sVar2 == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets".toString());
        }
        int i3 = 0;
        if (!d.t(sVar) || !d.t(sVar2)) {
            if (d.t(sVar)) {
                return -1;
            }
            return d.t(sVar2) ? 1 : 0;
        }
        E eT = AbstractC۰۷۷۲g.t(sVar);
        E eT2 = AbstractC۰۷۷۲g.t(sVar2);
        if (p۰۴۵m2.j.a(eT, eT2)) {
            return 0;
        }
        Object[] objArrCopyOf = new E[16];
        int i4 = 0;
        while (eT != null) {
            int i5 = i4 + 1;
            if (objArrCopyOf.length < i5) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i5, objArrCopyOf.length * 2));
                p۰۴۵m2.j.e(objArrCopyOf, "copyOf(this, newSize)");
            }
            if (i4 != 0) {
                Z1.m.a0(objArrCopyOf, objArrCopyOf, 0 + 1, 0, i4);
            }
            objArrCopyOf[0] = eT;
            i4++;
            eT = eT.s();
        }
        Object[] objArrCopyOf2 = new E[16];
        int i6 = 0;
        while (eT2 != null) {
            int i7 = i6 + 1;
            if (objArrCopyOf2.length < i7) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i7, objArrCopyOf2.length * 2));
                p۰۴۵m2.j.e(objArrCopyOf2, "copyOf(this, newSize)");
            }
            if (i6 != 0) {
                Z1.m.a0(objArrCopyOf2, objArrCopyOf2, 0 + 1, 0, i6);
            }
            objArrCopyOf2[0] = eT2;
            i6++;
            eT2 = eT2.s();
        }
        int iMin = Math.min(i4 - 1, i6 - 1);
        if (iMin >= 0) {
            while (p۰۴۵m2.j.a(objArrCopyOf[i3], objArrCopyOf2[i3])) {
                if (i3 != iMin) {
                    i3++;
                }
            }
            return p۰۴۵m2.j.g(((E) objArrCopyOf[i3]).t(), ((E) objArrCopyOf2[i3]).t());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.".toString());
    }
}
