package androidx.compose.foundation;

import T.n;
import T.q;
import p۰۰۱a0.O;
import p۰۴۶n.C۰۶۵۹u;
import p۰۴۶n.U;
import p۰۵۵q.l;
import p۰۸۸z0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final q a(q qVar, long j3, O o3) {
        return qVar.j(new BackgroundElement(j3, o3));
    }

    public static final q b(q qVar, l lVar, p۰۴۶n.O o3, boolean z3, String str, g gVar, p۰۴۱l2.a aVar) {
        q qVarJ;
        if (o3 instanceof U) {
            qVarJ = new ClickableElement(lVar, (U) o3, z3, str, gVar, aVar);
        } else if (o3 == null) {
            qVarJ = new ClickableElement(lVar, null, z3, str, gVar, aVar);
        } else {
            n nVar = n.f۶۴۶۹b;
            qVarJ = lVar != null ? d.a(nVar, lVar, o3).j(new ClickableElement(lVar, null, z3, str, gVar, aVar)) : T.a.b(nVar, new b(o3, z3, str, gVar, aVar));
        }
        return qVar.j(qVarJ);
    }

    public static /* synthetic */ q c(q qVar, l lVar, p۰۴۶n.O o3, boolean z3, g gVar, p۰۴۱l2.a aVar, int i3) {
        if ((i3 & 4) != 0) {
            z3 = true;
        }
        boolean z4 = z3;
        if ((i3 & 16) != 0) {
            gVar = null;
        }
        return b(qVar, lVar, o3, z4, null, gVar, aVar);
    }

    public static q d(q qVar, boolean z3, String str, p۰۴۱l2.a aVar, int i3) {
        if ((i3 & 1) != 0) {
            z3 = true;
        }
        if ((i3 & 2) != 0) {
            str = null;
        }
        return T.a.b(qVar, new C۰۶۵۹u(z3, str, null, aVar));
    }
}
