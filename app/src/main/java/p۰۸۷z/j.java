package p۰۸۷z;

import B0.G;
import B0.n;
import Z.d;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, G g3, d dVar) {
        if (!dVar.f()) {
            int iC = g3.f۴۲۷b.c(dVar.f۶۷۹۷b);
            float f3 = dVar.f۶۷۹۹d;
            n nVar = g3.f۴۲۷b;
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
