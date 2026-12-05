package p۰۵۸r;

import A.k;
import E.C۰۰۹۵l0;
import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import H.C۰۲۱۵u0;
import H.InterfaceC۰۱۸۳e;
import H.InterfaceC۰۲۰۶p0;
import T.a;
import T.b;
import T.d;
import T.i;
import T.q;
import java.util.HashMap;
import p۰۴۵m2.j;
import p۰۵۶q0.G;
import p۰۵۶q0.H;
import p۰۵۶q0.O;
import p۰۵۶q0.P;
import p۰۶۲s0.C۰۷۷۴i;
import p۰۶۲s0.C۰۷۷۵j;
import p۰۶۲s0.C۰۷۸۰o;
import p۰۶۲s0.InterfaceC۰۷۷۶k;

/* JADX INFO: renamed from: r.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۷۵۶p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f۱۰۲۵۷a = c(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f۱۰۲۵۸b = c(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۷۵۵o f۱۰۲۵۹c = C۰۷۵۵o.f۱۰۲۵۴b;

    public static final void a(q qVar, C۰۲۰۷q r6, int i3) {
        int i4;
        r6.b0(-211209833);
        if ((i3 & 6) == 0) {
            i4 = (r6.g(qVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && r6.F()) {
            r6.U();
        } else {
            int i5 = r6.f۲۸۱۰P;
            q qVarD = a.d(r6, qVar);
            InterfaceC۰۲۰۶p0 r3 = r6.n();
            InterfaceC۰۷۷۶k.f۱۰۷۰۸d.getClass();
            C۰۷۸۰o r4 = C۰۷۷۵j.f۱۰۶۹۵b;
            if (!(r6.f۲۸۱۱a instanceof InterfaceC۰۱۸۳e)) {
                C۰۱۸۱d.J();
                throw null;
            }
            r6.d0();
            if (r6.f۲۸۰۹O) {
                r6.m(r4);
            } else {
                r6.m0();
            }
            C۰۱۸۱d.V(r6, f۱۰۲۵۹c, C۰۷۷۵j.f۱۰۶۹۸e);
            C۰۱۸۱d.V(r6, r3, C۰۷۷۵j.f۱۰۶۹۷d);
            C۰۱۸۱d.V(r6, qVarD, C۰۷۷۵j.f۱۰۶۹۶c);
            C۰۷۷۴i r5 = C۰۷۷۵j.f۱۰۶۹۹f;
            if (r6.f۲۸۰۹O || !j.a(r6.P(), Integer.valueOf(i5))) {
                k.p(i5, r6, i5, r5);
            }
            r6.r(true);
        }
        C۰۲۱۵u0 r7 = r6.v();
        if (r7 != null) {
            r7.f۲۸۶۳d = new C۰۰۹۵l0(i3, 4, qVar);
        }
    }

    public static final void b(O o3, P p3, G g3, N0.k kVar, int i3, int i4, d dVar) {
        d dVar2;
        Object objQ = g3.q();
        C۰۷۵۳m r8 = objQ instanceof C۰۷۵۳m ? (C۰۷۵۳m) objQ : null;
        O.e(o3, p3, ((r8 == null || (dVar2 = r8.f۱۰۲۴۸u) == null) ? dVar : dVar2).a(p۰۰۰a.a.m(p3.f۱۰۰۴۴h, p3.f۱۰۰۴۵i), p۰۰۰a.a.m(i3, i4), kVar));
    }

    public static final HashMap c(boolean z3) {
        HashMap map = new HashMap(9);
        d(map, z3, b.f۶۴۴۱h);
        d(map, z3, b.f۶۴۴۲i);
        d(map, z3, b.f۶۴۴۳j);
        d(map, z3, b.f۶۴۴۴k);
        d(map, z3, b.f۶۴۴۵l);
        d(map, z3, b.f۶۴۴۶m);
        d(map, z3, b.f۶۴۴۷n);
        d(map, z3, b.f۶۴۴۸o);
        d(map, z3, b.f۶۴۴۹p);
        return map;
    }

    public static final void d(HashMap map, boolean z3, i iVar) {
        map.put(iVar, new r(iVar, z3));
    }

    public static final H e(i iVar, boolean z3) {
        H h3 = (H) (z3 ? f۱۰۲۵۷a : f۱۰۲۵۸b).get(iVar);
        return h3 == null ? new r(iVar, z3) : h3;
    }
}
