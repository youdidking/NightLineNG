package p۰۷۹x;

import B.j0;
import B.k0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import T.n;
import T.q;
import androidx.compose.ui.draw.a;
import p۰۴۱l2.c;
import p۰۴۱l2.f;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: x.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۸۶c extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C۰۸۸۶c f۱۱۹۱۲i = new C۰۸۸۶c(3);

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        q qVar = (q) obj;
        C۰۲۰۷q r6 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r6.Z(-2126899193);
        long j3 = ((j0) r6.l(k0.f۳۱۸a)).f۳۱۶a;
        n nVar = n.f۶۴۶۹b;
        boolean zF = r6.f(j3);
        Object objP = r6.P();
        if (zF || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new C۰۸۸۵b(0, j3);
            r6.j0(objP);
        }
        q qVarJ = qVar.j(a.b(nVar, (c) objP));
        r6.r(false);
        return qVarJ;
    }
}
