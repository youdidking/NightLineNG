package p۰۷۹x;

import B.Z;
import B.i0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.X;
import H0.A;
import H0.t;
import I1.C۰۲۷۸i1;
import T.q;
import androidx.compose.ui.input.key.a;
import p۰۴۱l2.c;
import p۰۴۱l2.f;
import p۰۴۵m2.h;
import p۰۴۵m2.k;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O f۱۱۹۱۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Z f۱۱۹۱۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A f۱۱۹۱۵k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۹۱۶l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۱۹۱۷m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ t f۱۱۹۱۸n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ o0 f۱۱۹۱۹o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c f۱۱۹۲۰p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۹۲۱q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(O o3, Z z3, A a3, boolean z4, boolean z5, t tVar, o0 o0Var, C۰۹۰۰q r8, int i3) {
        super(3);
        this.f۱۱۹۱۳i = o3;
        this.f۱۱۹۱۴j = z3;
        this.f۱۱۹۱۵k = a3;
        this.f۱۱۹۱۶l = z4;
        this.f۱۱۹۱۷m = z5;
        this.f۱۱۹۱۸n = tVar;
        this.f۱۱۹۱۹o = o0Var;
        this.f۱۱۹۲۰p = r8;
        this.f۱۱۹۲۱q = i3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r3.Z(851809892);
        Object objP = r3.P();
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (objP == x3) {
            objP = new i0();
            r3.j0(objP);
        }
        i0 i0Var = (i0) objP;
        Object objP2 = r3.P();
        if (objP2 == x3) {
            objP2 = new B();
            r3.j0(objP2);
        }
        o0 o0Var = this.f۱۱۹۱۹o;
        C۰۹۰۰q r14 = (C۰۹۰۰q) this.f۱۱۹۲۰p;
        b0 b0Var = new b0(this.f۱۱۹۱۳i, this.f۱۱۹۱۴j, this.f۱۱۹۱۵k, this.f۱۱۹۱۶l, this.f۱۱۹۱۷m, i0Var, this.f۱۱۹۱۸n, o0Var, (B) objP2, r14, this.f۱۱۹۲۱q);
        boolean zI = r3.i(b0Var);
        Object objP3 = r3.P();
        if (zI || objP3 == x3) {
            objP3 = new C۰۲۷۸i1(1, b0Var, b0.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 3);
            r3.j0(objP3);
        }
        q qVarA = a.a((c) ((h) objP3));
        r3.r(false);
        return qVarA;
    }
}
