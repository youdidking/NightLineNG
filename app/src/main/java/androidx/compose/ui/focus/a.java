package androidx.compose.ui.focus;

import T.q;
import Y.o;
import p۰۴۱l2.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(o oVar) {
        return new FocusRequesterElement(oVar);
    }

    public static final q b(q qVar, c cVar) {
        return qVar.j(new FocusChangedElement(cVar));
    }
}
