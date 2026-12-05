package androidx.compose.foundation;

import B.I;
import H.Z0;
import T.q;
import p۰۴۶n.O;
import p۰۴۶n.Q;
import p۰۴۶n.U;
import p۰۵۵q.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z0 f۷۰۶۸a = new Z0(Q.f۹۳۵۸j);

    public static final q a(q qVar, k kVar, O o3) {
        if (o3 == null) {
            return qVar;
        }
        return o3 instanceof U ? qVar.j(new IndicationModifierElement(kVar, (U) o3)) : T.a.b(qVar, new I(o3, 2, kVar));
    }
}
