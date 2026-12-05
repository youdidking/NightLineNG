package p۰۷۹x;

import E.S0;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import T.n;
import T.q;
import androidx.compose.foundation.gestures.a;
import p۰۴۱l2.c;
import p۰۴۱l2.f;
import p۰۴۵m2.k;
import p۰۵۴p.C۰۶۹۷q;
import p۰۵۴p.InterfaceC۰۷۰۳t0;
import p۰۵۴p.X;
import p۰۵۵q.l;
import p۰۶۲s0.C۰۷۶۶a;
import p۰۶۵t0.AbstractC۰۸۲۷j0;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l0 f۱۲۰۰۰i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۰۰۱j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f۱۲۰۰۲k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var, boolean z3, l lVar) {
        super(3);
        this.f۱۲۰۰۰i = l0Var;
        this.f۱۲۰۰۱j = z3;
        this.f۱۲۰۰۲k = lVar;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r3.Z(805428266);
        boolean z3 = r3.l(AbstractC۰۸۲۷j0.f۱۱۲۶۵l) == N0.k.f۴۶۰۸i;
        l0 l0Var = this.f۱۲۰۰۰i;
        boolean z4 = ((X) l0Var.f۱۲۰۱۱e.getValue()) == X.f۹۷۹۵h || !z3;
        boolean zG = r3.g(l0Var);
        Object objP = r3.P();
        H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (zG || objP == x3) {
            objP = new C۰۷۶۶a(15, l0Var);
            r3.j0(objP);
        }
        InterfaceC۰۱۸۲d0 r4 = C۰۱۸۱d.R((c) objP, r3);
        Object objP2 = r3.P();
        if (objP2 == x3) {
            C۰۶۹۷q r5 = new C۰۶۹۷q(new S0(r4, 4));
            r3.j0(r5);
            objP2 = r5;
        }
        InterfaceC۰۷۰۳t0 r6 = (InterfaceC۰۷۰۳t0) objP2;
        boolean zG2 = r3.g(r6) | r3.g(l0Var);
        Object objP3 = r3.P();
        if (zG2 || objP3 == x3) {
            objP3 = new i0(r6, l0Var);
            r3.j0(objP3);
        }
        q qVarB = a.b(n.f۶۴۶۹b, (i0) objP3, (X) l0Var.f۱۲۰۱۱e.getValue(), null, this.f۱۲۰۰۱j && l0Var.f۱۲۰۰۸b.h() != 0.0f, z4, null, this.f۱۲۰۰۲k, null);
        r3.r(false);
        return qVarB;
    }
}
