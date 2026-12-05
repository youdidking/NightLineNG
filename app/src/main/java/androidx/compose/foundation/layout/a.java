package androidx.compose.foundation.layout;

import N0.k;
import T.q;
import androidx.compose.ui.ZIndexElement;
import p۰۵۶q0.C۰۷۲۹n;
import p۰۵۸r.M;
import p۰۵۸r.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final N a(float f3, float f4, float f5, float f6) {
        return new N(f3, f4, f5, f6);
    }

    public static final float b(M m3, k kVar) {
        return kVar == k.f۴۶۰۷h ? m3.a(kVar) : m3.c(kVar);
    }

    public static final float c(M m3, k kVar) {
        return kVar == k.f۴۶۰۷h ? m3.c(kVar) : m3.a(kVar);
    }

    public static final q d(ZIndexElement zIndexElement, p۰۴۱l2.c cVar) {
        return zIndexElement.j(new OffsetPxElement(cVar));
    }

    public static final q e(q qVar, float f3, float f4) {
        return qVar.j(new OffsetElement(f3, f4));
    }

    public static final q f(q qVar, M m3) {
        return qVar.j(new PaddingValuesElement(m3));
    }

    public static final q g(q qVar, float f3) {
        return qVar.j(new PaddingElement(f3, f3, f3, f3));
    }

    public static final q h(q qVar, float f3, float f4) {
        return qVar.j(new PaddingElement(f3, f4, f3, f4));
    }

    public static q i(q qVar, float f3, float f4, int i3) {
        if ((i3 & 1) != 0) {
            f3 = 0;
        }
        if ((i3 & 2) != 0) {
            f4 = 0;
        }
        return h(qVar, f3, f4);
    }

    public static q j(q qVar, float f3, float f4, float f5, float f6, int i3) {
        if ((i3 & 1) != 0) {
            f3 = 0;
        }
        if ((i3 & 2) != 0) {
            f4 = 0;
        }
        if ((i3 & 4) != 0) {
            f5 = 0;
        }
        if ((i3 & 8) != 0) {
            f6 = 0;
        }
        return qVar.j(new PaddingElement(f3, f4, f5, f6));
    }

    public static q k(C۰۷۲۹n r3, float f3, float f4, int i3) {
        if ((i3 & 2) != 0) {
            f3 = Float.NaN;
        }
        if ((i3 & 4) != 0) {
            f4 = Float.NaN;
        }
        return new AlignmentLineOffsetDpElement(r3, f3, f4);
    }

    public static final q l(q qVar) {
        return qVar.j(new IntrinsicWidthElement());
    }
}
