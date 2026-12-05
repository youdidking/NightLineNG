package p۰۳۸l;

import A2.y;
import B.h0;
import E.G1;
import H.C۰۱۹۸l0;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.X;
import P.a;
import P.b;
import R.r;
import T.q;
import Y1.n;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۴۱l2.g;
import p۰۴۲m.g0;
import p۰۴۵m2.j;
import p۰۴۵m2.k;

/* JADX INFO: renamed from: l.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۹۹d extends k implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g0 f۸۷۷۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۸۷۷۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f۸۷۸۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C۰۶۰۷l f۸۷۸۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f۸۷۸۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ g f۸۷۸۳n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۹۹d(g0 g0Var, Object obj, c cVar, C۰۶۰۷l r4, r rVar, a aVar) {
        super(2);
        this.f۸۷۷۸i = g0Var;
        this.f۸۷۷۹j = obj;
        this.f۸۷۸۰k = cVar;
        this.f۸۷۸۱l = r4;
        this.f۸۷۸۲m = rVar;
        this.f۸۷۸۳n = aVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        C۰۲۰۷q r7 = (C۰۲۰۷q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && r7.F()) {
            r7.U();
        } else {
            Object objP = r7.P();
            X x3 = C۰۱۹۹m.f۲۷۷۱a;
            c cVar = this.f۸۷۸۰k;
            C۰۶۰۷l r4 = this.f۸۷۸۱l;
            if (objP == x3) {
                objP = (u) cVar.i(r4);
                r7.j0(objP);
            }
            u uVar = (u) objP;
            g0 g0Var = this.f۸۷۷۸i;
            Object objC = g0Var.f().c();
            Object obj3 = this.f۸۷۷۹j;
            boolean zH = r7.h(j.a(objC, obj3));
            Object objP2 = r7.P();
            if (zH || objP2 == x3) {
                objP2 = j.a(g0Var.f().c(), obj3) ? F.f۸۷۵۳b : ((u) cVar.i(r4)).f۸۸۲۷b;
                r7.j0(objP2);
            }
            F f3 = (F) objP2;
            Object objP3 = r7.P();
            C۰۱۹۸l0 r3 = g0Var.f۹۱۱۵d;
            if (objP3 == x3) {
                objP3 = new C۰۶۰۴i(j.a(obj3, r3.getValue()));
                r7.j0(objP3);
            }
            C۰۶۰۴i r5 = (C۰۶۰۴i) objP3;
            E e3 = uVar.f۸۸۲۶a;
            boolean zI = r7.i(uVar);
            Object objP4 = r7.P();
            if (zI || objP4 == x3) {
                objP4 = new h0(2, uVar);
                r7.j0(objP4);
            }
            q qVarB = androidx.compose.ui.layout.a.b((f) objP4);
            r5.f۸۷۹۱b.setValue(Boolean.valueOf(j.a(obj3, r3.getValue())));
            q qVarJ = qVarB.j(r5);
            boolean zI2 = r7.i(obj3);
            Object objP5 = r7.P();
            if (zI2 || objP5 == x3) {
                objP5 = new C۰۵۹۸c(0, obj3);
                r7.j0(objP5);
            }
            c cVar2 = (c) objP5;
            boolean zG = r7.g(f3);
            Object objP6 = r7.P();
            if (zG || objP6 == x3) {
                objP6 = new y(10, f3);
                r7.j0(objP6);
            }
            androidx.compose.animation.a.a(this.f۸۷۷۸i, cVar2, qVarJ, e3, f3, (e) objP6, b.c(-616195562, new G1(this.f۸۷۸۲m, obj3, r4, (a) this.f۸۷۸۳n, 1), r7), r7, 12582912);
        }
        return n.f۶۷۷۲a;
    }
}
