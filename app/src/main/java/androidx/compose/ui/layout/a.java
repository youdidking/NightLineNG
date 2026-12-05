package androidx.compose.ui.layout;

import T.q;
import p۰۴۱l2.c;
import p۰۴۱l2.f;
import p۰۵۶q0.C۰۷۳۳s;
import p۰۵۶q0.G;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Object a(G g3) {
        Object objQ = g3.q();
        C۰۷۳۳s r3 = objQ instanceof C۰۷۳۳s ? (C۰۷۳۳s) objQ : null;
        if (r3 != null) {
            return r3.f۱۰۰۹۷u;
        }
        return null;
    }

    public static final q b(f fVar) {
        return new LayoutElement(fVar);
    }

    public static final q c(q qVar, String str) {
        return qVar.j(new LayoutIdElement(str));
    }

    public static final q d(q qVar, c cVar) {
        return qVar.j(new OnGloballyPositionedElement(cVar));
    }

    public static final q e(q qVar, c cVar) {
        return qVar.j(new OnSizeChangedModifier(cVar));
    }
}
