package androidx.compose.ui.draw;

import T.q;
import p۰۰۱a0.C۰۴۵۶m;
import p۰۱۷f0.b;
import p۰۴۱l2.c;
import p۰۵۶q0.C۰۷۲۶k;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(q qVar, c cVar) {
        return qVar.j(new DrawBehindElement(cVar));
    }

    public static final q b(q qVar, c cVar) {
        return qVar.j(new DrawWithCacheElement(cVar));
    }

    public static final q c(q qVar, c cVar) {
        return qVar.j(new DrawWithContentElement(cVar));
    }

    public static q d(q qVar, b bVar, C۰۴۵۶m r10) {
        return qVar.j(new PainterElement(bVar, true, T.b.f۶۴۴۵l, C۰۷۲۶k.f۱۰۰۸۴a, 1.0f, r10));
    }
}
