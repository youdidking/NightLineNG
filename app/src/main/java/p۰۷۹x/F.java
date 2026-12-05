package p۰۷۹x;

import B0.C;
import B0.J;
import G0.o;
import G0.p;
import G0.q;
import G0.v;
import G0.w;
import G0.z;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.X;
import H.Y0;
import N0.b;
import T.n;
import androidx.compose.foundation.layout.c;
import p۰۴۱l2.f;
import p۰۴۵m2.k;
import p۰۵۳o2.a;
import p۰۶۵t0.AbstractC۰۸۲۷j0;

/* JADX INFO: loaded from: classes.dex */
public final class F extends k implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۷۹۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f۱۱۷۹۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ J f۱۱۷۹۳k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(int i3, int i4, J j3) {
        super(3);
        this.f۱۱۷۹۱i = i3;
        this.f۱۱۷۹۲j = i4;
        this.f۱۱۷۹۳k = j3;
    }

    @Override // p۰۴۱l2.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C۰۲۰۷q r3 = (C۰۲۰۷q) obj2;
        ((Number) obj3).intValue();
        r3.Z(408240218);
        int i3 = this.f۱۱۷۹۱i;
        int i4 = this.f۱۱۷۹۲j;
        L.r(i3, i4);
        n nVar = n.f۶۴۶۹b;
        if (i3 == 1 && i4 == Integer.MAX_VALUE) {
            r3.r(false);
            return nVar;
        }
        b bVar = (b) r3.l(AbstractC۰۸۲۷j0.f۱۱۲۵۹f);
        o oVar = (o) r3.l(AbstractC۰۸۲۷j0.f۱۱۲۶۲i);
        N0.k kVar = (N0.k) r3.l(AbstractC۰۸۲۷j0.f۱۱۲۶۵l);
        J j3 = this.f۱۱۷۹۳k;
        boolean zG = r3.g(j3) | r3.g(kVar);
        Object objP = r3.P();
        X x3 = C۰۱۹۹m.f۲۷۷۱a;
        if (zG || objP == x3) {
            objP = a.o0(j3, kVar);
            r3.j0(objP);
        }
        J j4 = (J) objP;
        boolean zG2 = r3.g(oVar) | r3.g(j4);
        Object objP2 = r3.P();
        if (zG2 || objP2 == x3) {
            C c3 = j4.f۴۴۰a;
            p pVar = c3.f۳۹۹f;
            z zVar = c3.f۳۹۶c;
            if (zVar == null) {
                zVar = z.f۲۴۶۶l;
            }
            v vVar = c3.f۳۹۷d;
            int i5 = vVar != null ? vVar.f۲۴۶۰a : 0;
            w wVar = c3.f۳۹۸e;
            objP2 = ((q) oVar).b(pVar, zVar, i5, wVar != null ? wVar.f۲۴۶۱a : 1);
            r3.j0(objP2);
        }
        Y0 y3 = (Y0) objP2;
        boolean zG3 = r3.g(y3.getValue()) | r3.g(bVar) | r3.g(oVar) | r3.g(j3) | r3.g(kVar);
        Object objP3 = r3.P();
        if (zG3 || objP3 == x3) {
            objP3 = Integer.valueOf((int) (a0.a(j4, bVar, oVar, a0.f۱۱۸۹۷a, 1) & 4294967295L));
            r3.j0(objP3);
        }
        int iIntValue = ((Number) objP3).intValue();
        boolean zG4 = r3.g(y3.getValue()) | r3.g(bVar) | r3.g(oVar) | r3.g(j3) | r3.g(kVar);
        Object objP4 = r3.P();
        if (zG4 || objP4 == x3) {
            StringBuilder sb = new StringBuilder();
            String str = a0.f۱۱۸۹۷a;
            sb.append(str);
            sb.append('\n');
            sb.append(str);
            objP4 = Integer.valueOf((int) (a0.a(j4, bVar, oVar, sb.toString(), 2) & 4294967295L));
            r3.j0(objP4);
        }
        int iIntValue2 = ((Number) objP4).intValue() - iIntValue;
        Integer numValueOf = i3 == 1 ? null : Integer.valueOf(((i3 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i4 != Integer.MAX_VALUE ? Integer.valueOf(((i4 - 1) * iIntValue2) + iIntValue) : null;
        T.q qVarF = c.f(nVar, numValueOf != null ? bVar.l0(numValueOf.intValue()) : Float.NaN, numValueOf2 != null ? bVar.l0(numValueOf2.intValue()) : Float.NaN);
        r3.r(false);
        return qVarF;
    }
}
