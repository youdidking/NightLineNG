package I;

import B.C۰۰۱۸o;
import H.C۰۲۱۴u;
import H.InterfaceC۰۱۸۳e;
import H.J0;
import java.util.List;

/* JADX INFO: renamed from: I.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۲۵۰g extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۲۵۰g f۳۳۷۲c = new C۰۲۵۰g(0, 2, 1);

    @Override // I.G
    public final void a(C۰۰۱۸o r4, InterfaceC۰۱۸۳e r5, J0 j3, C۰۲۱۴u r7) {
        int i3 = ((P.c) r4.e(0)).f۶۱۱۸a;
        List list = (List) r4.e(1);
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Object obj = list.get(i4);
            p۰۴۵m2.j.d(r5, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            int i5 = i3 + i4;
            r5.a(i5, obj);
            r5.d(i5, obj);
        }
    }

    @Override // I.G
    public final String c(int i3) {
        if (p۰۳۶k0.c.X(i3, 0)) {
            return "effectiveNodeIndex";
        }
        return p۰۳۶k0.c.X(i3, 1) ? "nodes" : super.c(i3);
    }
}
