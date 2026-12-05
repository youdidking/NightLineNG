package B;

import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.C۰۲۲۴z;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import android.graphics.Typeface;
import android.text.Spannable;
import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.C۰۶۲۴m;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class I extends p۰۴۵m2.k implements p۰۴۱l2.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۸۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(int i3, Object obj, p۰۴۱l2.c cVar) {
        super(3);
        this.f۱۸۶i = i3;
        this.f۱۸۸k = cVar;
        this.f۱۸۷j = obj;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        switch (this.f۱۸۶i) {
            case 0:
                C۰۲۰۷q r10 = (C۰۲۰۷q) obj2;
                ((Number) obj3).intValue();
                r10.Z(759876635);
                Object objP = r10.P();
                H.X x3 = C۰۱۹۹m.f۲۷۷۱a;
                if (objP == x3) {
                    objP = C۰۱۸۱d.F((p۰۴۱l2.a) this.f۱۸۷j);
                    r10.j0(objP);
                }
                Y0 y3 = (Y0) objP;
                Object objP2 = r10.P();
                if (objP2 == x3) {
                    objP2 = new C۰۶۱۵d(new Z.c(((Z.c) y3.getValue()).f۶۷۹۴a), M.f۲۰۰b, new Z.c(M.f۲۰۱c), 8);
                    r10.j0(objP2);
                }
                C۰۶۱۵d r3 = (C۰۶۱۵d) objP2;
                Y1.n nVar = Y1.n.f۶۷۷۲a;
                boolean zI = r10.i(r3);
                Object objP3 = r10.P();
                if (zI || objP3 == x3) {
                    objP3 = new L(y3, r3, null);
                    r10.j0(objP3);
                }
                C۰۱۸۱d.e(r10, nVar, (p۰۴۱l2.e) objP3);
                C۰۶۲۴m r9 = r3.f۹۰۶۵c;
                boolean zG = r10.g(r9);
                Object objP4 = r10.P();
                if (zG || objP4 == x3) {
                    objP4 = new H(r9, 0);
                    r10.j0(objP4);
                }
                T.q qVar = (T.q) ((p۰۴۱l2.c) this.f۱۸۸k).i((p۰۴۱l2.a) objP4);
                r10.r(false);
                return qVar;
            case 1:
                B0.C c3 = (B0.C) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                G0.p pVar = c3.f۳۹۹f;
                G0.z zVar = c3.f۳۹۶c;
                if (zVar == null) {
                    zVar = G0.z.f۲۴۶۶l;
                }
                G0.v vVar = c3.f۳۹۷d;
                G0.v vVar2 = new G0.v(vVar != null ? vVar.f۲۴۶۰a : 0);
                G0.w wVar = c3.f۳۹۸e;
                ((Spannable) this.f۱۸۷j).setSpan(new E0.b(1, (Typeface) ((p۰۴۱l2.g) this.f۱۸۸k).e(pVar, zVar, vVar2, new G0.w(wVar != null ? wVar.f۲۴۶۱a : 1))), iIntValue, iIntValue2, 33);
                return Y1.n.f۶۷۷۲a;
            case 2:
                C۰۲۰۷q r11 = (C۰۲۰۷q) obj2;
                ((Number) obj3).intValue();
                r11.Z(-353972293);
                p۰۴۶n.P pA = ((p۰۴۶n.O) this.f۱۸۷j).a((p۰۵۵q.k) this.f۱۸۸k, r11);
                boolean zG2 = r11.g(pA);
                Object objP5 = r11.P();
                if (zG2 || objP5 == C۰۱۹۹m.f۲۷۷۱a) {
                    objP5 = new p۰۴۶n.S(pA);
                    r11.j0(objP5);
                }
                p۰۴۶n.S s3 = (p۰۴۶n.S) objP5;
                r11.r(false);
                return s3;
            case 3:
                C۰۲۰۷q r12 = (C۰۲۰۷q) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && r12.F()) {
                    r12.U();
                } else {
                    Object objP6 = r12.P();
                    if (objP6 == C۰۱۹۹m.f۲۷۷۱a) {
                        objP6 = new p۰۵۰o.i();
                        r12.j0(objP6);
                    }
                    p۰۵۰o.i iVar = (p۰۵۰o.i) objP6;
                    iVar.f۹۵۷۷a.clear();
                    ((p۰۴۱l2.c) this.f۱۸۸k).i(iVar);
                    iVar.a((p۰۵۰o.b) this.f۱۸۷j, r12, 0);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                C۰۲۰۷q r13 = (C۰۲۰۷q) obj2;
                ((Number) obj3).intValue();
                r13.Z(-102778667);
                Object objP7 = r13.P();
                H.X x4 = C۰۱۹۹m.f۲۷۷۱a;
                if (objP7 == x4) {
                    C۰۲۲۴z r4 = new C۰۲۲۴z(C۰۱۸۱d.B(r13));
                    r13.j0(r4);
                    objP7 = r4;
                }
                InterfaceC۰۸۸۲y r14 = ((C۰۲۲۴z) objP7).f۲۹۰۹h;
                Object objP8 = r13.P();
                if (objP8 == x4) {
                    objP8 = C۰۱۸۱d.O(null, H.X.f۲۷۲۶m);
                    r13.j0(objP8);
                }
                InterfaceC۰۱۸۲d0 r5 = (InterfaceC۰۱۸۲d0) objP8;
                InterfaceC۰۱۸۲d0 r6 = C۰۱۸۱d.R((p۰۴۱l2.c) this.f۱۸۸k, r13);
                p۰۵۵q.l lVar = (p۰۵۵q.l) this.f۱۸۷j;
                boolean zG3 = r13.g(lVar);
                Object objP9 = r13.P();
                if (zG3 || objP9 == x4) {
                    objP9 = new p۰۴۶n.G(r5, lVar);
                    r13.j0(objP9);
                }
                C۰۱۸۱d.d(lVar, (p۰۴۱l2.c) objP9, r13);
                T.n nVar2 = T.n.f۶۴۶۹b;
                boolean zI2 = r13.i(r14) | r13.g(lVar) | r13.g(r6);
                Object objP10 = r13.P();
                if (zI2 || objP10 == x4) {
                    p۰۷۹x.g0 g0Var = new p۰۷۹x.g0((B2.e) r14, r5, (p۰۵۵q.l) this.f۱۸۷j, r6, null);
                    r13.j0(g0Var);
                    objP10 = g0Var;
                }
                T.q qVarA = p۰۴۳m0.w.a(nVar2, lVar, (p۰۴۱l2.e) objP10);
                r13.r(false);
                return qVarA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I(Object obj, int i3, Object obj2) {
        super(3);
        this.f۱۸۶i = i3;
        this.f۱۸۷j = obj;
        this.f۱۸۸k = obj2;
    }
}
