package H0;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: renamed from: H0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۲۲۸c {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, B0.G g3, Z.d dVar) {
        if (!dVar.f()) {
            int iC = g3.f۴۲۷b.c(dVar.f۶۷۹۷b);
            float f3 = dVar.f۶۷۹۹d;
            B0.n nVar = g3.f۴۲۷b;
            int iC2 = nVar.c(f3);
            if (iC <= iC2) {
                while (true) {
                    builder.addVisibleLineBounds(g3.f(iC), nVar.d(iC), g3.g(iC), nVar.b(iC));
                    if (iC == iC2) {
                        break;
                    }
                    iC++;
                }
            }
        }
        return builder;
    }
}
