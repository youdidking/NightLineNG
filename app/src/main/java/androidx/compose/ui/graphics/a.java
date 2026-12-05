package androidx.compose.ui.graphics;

import T.q;
import p۰۰۱a0.C;
import p۰۰۱a0.K;
import p۰۰۱a0.O;
import p۰۰۱a0.S;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(q qVar, c cVar) {
        return qVar.j(new BlockGraphicsLayerElement(cVar));
    }

    public static q b(q qVar, float f3, float f4, float f5, float f6, O o3, boolean z3, int i3) {
        float f7 = (i3 & 1) != 0 ? 1.0f : f3;
        float f8 = (i3 & 2) != 0 ? 1.0f : f4;
        float f9 = (i3 & 4) != 0 ? 1.0f : f5;
        float f10 = (i3 & 32) != 0 ? 0.0f : f6;
        long j3 = S.f۶۹۴۳b;
        O o4 = (i3 & 2048) != 0 ? K.f۶۸۹۷a : o3;
        boolean z4 = (i3 & 4096) != 0 ? false : z3;
        long j4 = C.f۶۸۹۰a;
        return qVar.j(new GraphicsLayerElement(f7, f8, f9, 0.0f, 0.0f, f10, 0.0f, 0.0f, 0.0f, 8.0f, j3, o4, z4, j4, j4, 0));
    }
}
