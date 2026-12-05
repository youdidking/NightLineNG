package androidx.compose.foundation;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import T.n;
import T.q;
import p۰۴۱l2.f;
import p۰۴۵m2.k;
import p۰۴۶n.O;
import p۰۵۵q.l;
import p۰۸۸z0.g;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O f۷۰۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۷۰۶۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f۷۰۶۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f۷۰۶۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۷۰۶۷m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(O o3, boolean z3, String str, g gVar, p۰۴۱l2.a aVar) {
        super(3);
        this.f۷۰۶۳i = o3;
        this.f۷۰۶۴j = z3;
        this.f۷۰۶۵k = str;
        this.f۷۰۶۶l = gVar;
        this.f۷۰۶۷m = aVar;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r9.Z(-1525724089);
        Object objP = r9.P();
        if (objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new l();
            r9.j0(objP);
        }
        l lVar = (l) objP;
        q qVarJ = d.a(n.f۶۴۶۹b, lVar, this.f۷۰۶۳i).j(new ClickableElement(lVar, null, this.f۷۰۶۴j, this.f۷۰۶۵k, this.f۷۰۶۶l, this.f۷۰۶۷m));
        r9.r(false);
        return qVarJ;
    }
}
