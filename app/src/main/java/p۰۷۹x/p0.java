package p۰۷۹x;

import A.k;
import B0.C۰۰۳۴f;
import H0.H;
import H0.J;
import H0.s;
import H0.t;
import p۰۴۲m.s0;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f۱۲۰۷۹a = new s0(s.f۲۹۹۹a, 0, 0);

    public static final H a(J j3, C۰۰۳۴f r9) {
        t tVar;
        H hB = j3.b(r9);
        int length = r9.f۴۶۳a.length();
        C۰۰۳۴f r3 = hB.f۲۹۴۸a;
        int length2 = r3.f۴۶۳a.length();
        int iMin = Math.min(length, 100);
        int i3 = 0;
        while (true) {
            tVar = hB.f۲۹۴۹b;
            if (i3 >= iMin) {
                break;
            }
            b(tVar.c(i3), length2, i3);
            i3++;
        }
        b(tVar.c(length), length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i4 = 0; i4 < iMin2; i4++) {
            c(tVar.b(i4), length, i4);
        }
        c(tVar.b(length2), length, length2);
        return new H(r3, new s0(tVar, r9.f۴۶۳a.length(), r3.f۴۶۳a.length()));
    }

    public static final void b(int i3, int i4, int i5) {
        if (i3 < 0 || i3 > i4) {
            StringBuilder sb = new StringBuilder("OffsetMapping.originalToTransformed returned invalid mapping: ");
            sb.append(i5);
            sb.append(" -> ");
            sb.append(i3);
            sb.append(" is not in range of transformed text [0, ");
            throw new IllegalStateException(k.j(sb, i4, ']').toString());
        }
    }

    public static final void c(int i3, int i4, int i5) {
        if (i3 < 0 || i3 > i4) {
            StringBuilder sb = new StringBuilder("OffsetMapping.transformedToOriginal returned invalid mapping: ");
            sb.append(i5);
            sb.append(" -> ");
            sb.append(i3);
            sb.append(" is not in range of original text [0, ");
            throw new IllegalStateException(k.j(sb, i4, ']').toString());
        }
    }
}
