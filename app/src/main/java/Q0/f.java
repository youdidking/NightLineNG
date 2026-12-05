package Q0;

import B0.G;
import B0.I;
import E.N0;
import H.Y0;
import android.os.Bundle;
import java.util.List;
import java.util.Map;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۳۸l.C۰۶۰۷l;
import p۰۳۸l.E;
import p۰۳۸l.F;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.T0;
import p۰۷۹x.O;
import p۰۷۹x.Z;
import p۰۷۹x.n0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۱۹۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۹۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۹۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۹۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۹۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f۶۱۹۹n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i3) {
        super(1);
        this.f۶۱۹۴i = i3;
        this.f۶۱۹۵j = obj;
        this.f۶۱۹۶k = obj2;
        this.f۶۱۹۷l = obj3;
        this.f۶۱۹۸m = obj4;
        this.f۶۱۹۹n = obj5;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        List listSubList;
        G g3;
        float fFloatValue = 0.0f;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj2 = this.f۶۱۹۹n;
        Object obj3 = this.f۶۱۹۸m;
        Object obj4 = this.f۶۱۹۷l;
        Object obj5 = this.f۶۱۹۵j;
        Object obj6 = this.f۶۱۹۶k;
        switch (this.f۶۱۹۴i) {
            case 0:
                w wVar = (w) obj5;
                wVar.f۶۲۵۲u.addView(wVar, wVar.f۶۲۵۳v);
                wVar.k((p۰۴۱l2.a) obj6, (A) obj4, (String) obj3, (N0.k) obj2);
                return new N0(2, wVar);
            case 1:
                s1.h hVar = (s1.h) obj;
                p۰۴۵m2.j.f(hVar, "entry");
                ((p۰۴۵m2.q) obj5).f۹۳۰۸h = true;
                List list = (List) obj6;
                int iIndexOf = list.indexOf(hVar);
                if (iIndexOf != -1) {
                    p۰۴۵m2.s sVar = (p۰۴۵m2.s) obj4;
                    int i3 = iIndexOf + 1;
                    listSubList = list.subList(sVar.f۹۳۱۰h, i3);
                    sVar.f۹۳۱۰h = i3;
                } else {
                    listSubList = Z1.w.f۶۸۷۷h;
                }
                ((s1.z) obj3).a(hVar.f۱۰۷۸۶i, (Bundle) obj2, hVar, listSubList);
                return nVar;
            case 2:
                C۰۶۰۷l r15 = (C۰۶۰۷l) obj;
                if (!((List) ((Y0) obj2).getValue()).contains(r15.b())) {
                    return new p۰۳۸l.u(E.f۸۷۵۱b, F.f۸۷۵۳b, 0.0f, 12);
                }
                Map map = (Map) obj5;
                Float f3 = (Float) map.get(((s1.h) r15.b()).f۱۰۷۹۰m);
                if (f3 != null) {
                    fFloatValue = f3.floatValue();
                } else {
                    map.put(((s1.h) r15.b()).f۱۰۷۹۰m, Float.valueOf(0.0f));
                }
                if (!p۰۴۵m2.j.a(((s1.h) r15.c()).f۱۰۷۹۰m, ((s1.h) r15.b()).f۱۰۷۹۰m)) {
                    fFloatValue = ((Boolean) ((p۰۶۶t1.i) obj6).f۱۱۴۶۴c.getValue()).booleanValue() ? fFloatValue - 1.0f : fFloatValue + 1.0f;
                }
                map.put(((s1.h) r15.c()).f۱۰۷۹۰m, Float.valueOf(fFloatValue));
                return new p۰۳۸l.u((E) ((p۰۴۱l2.c) obj4).i(r15), (F) ((p۰۴۱l2.c) obj3).i(r15), fFloatValue, 8);
            case 3:
                p۰۶۲s0.G g4 = (p۰۶۲s0.G) obj;
                g4.a();
                float fH = ((p۰۸۷z.m) obj5).f۱۲۳۰۰b.h();
                if (fH != 0.0f) {
                    long j3 = ((H0.A) obj4).f۲۹۲۰b;
                    int i4 = I.f۴۳۷c;
                    int iC = ((H0.t) obj6).c((int) (j3 >> 32));
                    n0 n0VarD = ((O) obj3).d();
                    Z.d dVar = (n0VarD == null || (g3 = n0VarD.f۱۲۰۳۳a) == null) ? new Z.d(0.0f, 0.0f, 0.0f, 0.0f) : g3.c(iC);
                    float fO = g4.O(Z.f۱۱۸۹۳a);
                    float f4 = fO / 2;
                    float fO2 = X.k.o(X.k.p(dVar.f۶۷۹۶a + f4, Z.f.d(g4.f۱۰۵۰۹h.f()) - f4), f4);
                    g4.d((AbstractC۰۴۵۹p) obj2, X.d.g(fO2, dVar.f۶۷۹۷b), X.d.g(fO2, dVar.f۶۷۹۹d), fO, 0, fH, null, 3);
                }
                return nVar;
            default:
                p۰۸۷z.y yVar = (p۰۸۷z.y) obj;
                p۰۸۷z.u uVar = ((p۰۸۷z.f) obj6).f۱۲۲۸۸a;
                yVar.f۱۲۳۴۰h = (H0.A) obj5;
                yVar.f۱۲۳۴۱i = (H0.m) obj4;
                yVar.f۱۲۳۳۵c = (p۰۴۱l2.c) obj3;
                yVar.f۱۲۳۳۶d = (p۰۴۱l2.c) obj2;
                yVar.f۱۲۳۳۷e = uVar != null ? uVar.f۱۲۳۱۱v : null;
                yVar.f۱۲۳۳۸f = uVar != null ? uVar.f۱۲۳۱۲w : null;
                yVar.f۱۲۳۳۹g = uVar != null ? (T0) AbstractC۰۷۷۲g.i(uVar, AbstractC۰۸۲۷j0.f۱۱۲۷۰q) : null;
                return nVar;
        }
    }
}
