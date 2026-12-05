package B;

import H.C۰۱۹۹m;
import H.C۰۲۰۷q;

/* JADX INFO: renamed from: B.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۱۳j extends p۰۴۵m2.k implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۳۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۳۱۵j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۰۱۳j(p۰۴۱l2.a aVar, boolean z3) {
        super(3);
        this.f۳۱۴i = aVar;
        this.f۳۱۵j = z3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        T.q qVar = (T.q) obj;
        C۰۲۰۷q r7 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r7.Z(-196777734);
        long j3 = ((j0) r7.l(k0.f۳۱۸a)).f۳۱۶a;
        boolean zF = r7.f(j3);
        p۰۴۱l2.a aVar = this.f۳۱۴i;
        boolean zG = zF | r7.g(aVar);
        boolean z3 = this.f۳۱۵j;
        boolean zH = zG | r7.h(z3);
        Object objP = r7.P();
        if (zH || objP == C۰۱۹۹m.f۲۷۷۱a) {
            objP = new C۰۰۱۲i(j3, aVar, z3);
            r7.j0(objP);
        }
        T.q qVarB = androidx.compose.ui.draw.a.b(qVar, (p۰۴۱l2.c) objP);
        r7.r(false);
        return qVarB;
    }
}
