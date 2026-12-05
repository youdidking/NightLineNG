package p۰۴۶n;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import T.n;
import T.q;
import androidx.compose.foundation.d;
import p۰۴۱l2.a;
import p۰۴۱l2.f;
import p۰۴۵m2.k;
import p۰۵۵q.l;
import p۰۸۸z0.g;

/* JADX INFO: renamed from: n.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۵۹u extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۹۵۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f۹۵۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f۹۵۱۴k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ a f۹۵۱۵l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۵۹u(boolean z3, String str, g gVar, a aVar) {
        super(3);
        this.f۹۵۱۲i = z3;
        this.f۹۵۱۳j = str;
        this.f۹۵۱۴k = gVar;
        this.f۹۵۱۵l = aVar;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        l lVar;
        C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r9.Z(-756081143);
        O o3 = (O) r9.l(d.f۷۰۶۸a);
        if (o3 instanceof U) {
            r9.Z(617140216);
            r9.r(false);
            lVar = null;
        } else {
            r9.Z(617248189);
            Object objP = r9.P();
            if (objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new l();
                r9.j0(objP);
            }
            lVar = (l) objP;
            r9.r(false);
        }
        l lVar2 = lVar;
        q qVarB = androidx.compose.foundation.a.b(n.f۶۴۶۹b, lVar2, o3, this.f۹۵۱۲i, this.f۹۵۱۳j, this.f۹۵۱۴k, this.f۹۵۱۵l);
        r9.r(false);
        return qVarB;
    }
}
