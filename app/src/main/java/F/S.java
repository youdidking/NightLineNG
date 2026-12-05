package F;

import H.C۰۲۰۷q;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.AbstractC۰۶۳۵y;
import p۰۴۲m.b0;
import p۰۴۲m.l0;

/* JADX INFO: loaded from: classes.dex */
public final class S extends p۰۴۵m2.k implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final S f۱۹۶۲i = new S(3);

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Object l0Var;
        b0 b0Var = (b0) obj;
        C۰۲۰۷q r6 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r6.Z(-1154662212);
        EnumC۰۱۶۰x r7 = EnumC۰۱۶۰x.f۲۰۷۰h;
        EnumC۰۱۶۰x r3 = EnumC۰۱۶۰x.f۲۰۷۱i;
        if (b0Var.a(r7, r3)) {
            l0Var = AbstractC۰۶۱۶e.i(67, 0, AbstractC۰۶۳۵y.f۹۱۹۷c, 2);
        } else {
            l0Var = (b0Var.a(r3, r7) || b0Var.a(EnumC۰۱۶۰x.f۲۰۷۲j, r3)) ? new l0(83, 67, AbstractC۰۶۳۵y.f۹۱۹۷c) : AbstractC۰۶۱۶e.h(0.0f, null, 7);
        }
        r6.r(false);
        return l0Var;
    }
}
