package I;

import B.C۰۰۱۸o;
import H.C۰۲۱۴u;
import H.InterfaceC۰۱۸۳e;
import H.J0;

/* JADX INFO: loaded from: classes.dex */
public abstract class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۳۳۴۴a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۳۳۴۵b;

    public G(int i3, int i4) {
        this.f۳۳۴۴a = i3;
        this.f۳۳۴۵b = i4;
    }

    public abstract void a(C۰۰۱۸o r3, InterfaceC۰۱۸۳e r4, J0 j3, C۰۲۱۴u r5);

    public String b(int i3) {
        return "IntParameter(" + i3 + ')';
    }

    public String c(int i3) {
        return "ObjectParameter(" + i3 + ')';
    }

    public final String toString() {
        String strB = p۰۴۵m2.v.a(getClass()).b();
        return strB == null ? "" : strB;
    }

    public /* synthetic */ G(int i3, int i4, int i5) {
        this((i5 & 1) != 0 ? 0 : i3, (i5 & 2) != 0 ? 0 : i4);
    }
}
