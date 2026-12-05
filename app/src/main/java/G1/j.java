package G1;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۱s0;
import H.Z0;
import Y1.n;
import p۰۰۱a0.u;

/* JADX INFO: loaded from: classes.dex */
public final class j implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f۲۵۰۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۲۵۰۵i;

    public j(boolean z3, P.a aVar) {
        this.f۲۵۰۴h = z3;
        this.f۲۵۰۵i = aVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r5 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r5.F()) {
            r5.U();
        } else {
            Z0 z3 = f.f۲۴۹۵c;
            boolean z4 = this.f۲۵۰۴h;
            C۰۱۸۱d.b(new C۰۲۱۱s0[]{z3.a(z4 ? f.f۲۴۹۴b : f.f۲۴۹۳a), k.f۲۵۱۳h.a(new u(z4 ? k.f۲۵۱۲g : k.f۲۵۱۱f))}, P.b.c(-1459744289, new i((P.a) this.f۲۵۰۵i, 0), r5), r5, 56);
        }
        return n.f۶۷۷۲a;
    }
}
