package O1;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import android.content.Context;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۵۸r.AbstractC۰۷۵۲l;
import p۰۵۸r.AbstractC۰۷۵۸s;
import p۰۵۸r.C۰۷۴۴d;
import p۰۵۸r.C۰۷۶۰u;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: loaded from: classes.dex */
public final class C0 implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۷۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f۴۷۶۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f۴۷۶۴j;

    public C0(boolean z3, boolean z4, Context context) {
        this.f۴۷۶۲h = z3;
        this.f۴۷۶۳i = z4;
        this.f۴۷۶۴j = context;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C۰۲۰۷q r9 = (C۰۲۰۷q) obj2;
        int iIntValue = ((Number) obj3).intValue();
        p۰۴۵m2.j.f((p۰۶۱s.c) obj, "$this$item");
        if ((iIntValue & 17) == 16 && r9.F()) {
            r9.U();
        } else {
            T.n nVar = T.n.f۶۴۶۹b;
            C۰۷۴۴d r10 = AbstractC۰۷۵۲l.f۱۰۲۴۴a;
            C۰۷۶۰u r11 = AbstractC۰۷۵۸s.a(T.b.f۶۴۵۳t, r9, 0);
            int i3 = r9.f۲۸۱۰P;
            InterfaceC۰۲۰۶p0 r3 = r9.n();
            T.q qVarD = T.a.d(r9, nVar);
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r5 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r9.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r9.d0();
            if (r9.f۲۸۰۹O) {
                r9.m(r5);
            } else {
                r9.m0();
            }
            C۰۱۸۱d.V(r9, r11, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r9, r3, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۷۷۴i r12 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r9.f۲۸۰۹O || !p۰۴۵m2.j.a(r9.P(), Integer.valueOf(i3))) {
                A.k.p(i3, r9, i3, r12);
            }
            C۰۱۸۱d.V(r9, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            r9.Z(292270740);
            Context context = this.f۴۷۶۴j;
            boolean zI = r9.i(context);
            Object objP = r9.P();
            if (zI || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = new C۰۴۰۰q0(context, 1);
                r9.j0(objP);
            }
            r9.r(false);
            boolean z3 = this.f۴۷۶۲h;
            boolean z4 = this.f۴۷۶۳i;
            p۰۵۳o2.a.c(z3, z4, (p۰۴۱l2.a) objP, r9, 0);
            r9.Z(292273080);
            if (z4) {
                AbstractC۰۷۴۵e.a(r9, androidx.compose.foundation.layout.c.e(nVar, 8));
                p۰۰۰a.a.z(1.0f, 4, r9, 54, 0);
            }
            r9.r(false);
            r9.r(true);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
