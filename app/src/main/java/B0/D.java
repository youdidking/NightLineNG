package B0;

import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۶۰q;
import p۰۰۱a0.N;
import p۰۰۱a0.Q;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f۴۱۰a = p۰۳۶k0.c.h0(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f۴۱۱b = p۰۳۶k0.c.h0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f۴۱۲c = p۰۰۱a0.u.f۶۹۸۱f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M0.m f۴۱۳d;

    static {
        long j3 = p۰۰۱a0.u.f۶۹۷۷b;
        f۴۱۳d = j3 != 16 ? new M0.c(j3) : M0.l.f۴۴۹۸a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123  */
    public static final C a(C c3, long j3, AbstractC۰۴۵۹p r22, float f3, long j4, G0.z zVar, G0.v vVar, G0.w wVar, G0.p pVar, String str, long j5, M0.a aVar, M0.n nVar, I0.b bVar, long j6, M0.j jVar, N n3, w wVar2, p۰۰۷c0.e eVar) {
        M0.n nVar2;
        long j7;
        p۰۰۷c0.e eVar2;
        M0.m cVar;
        String str2 = str;
        M0.a aVar2 = aVar;
        if ((!p۰۳۶k0.c.l0(j4)) && !N0.m.a(j4, c3.f۳۹۵b)) {
            nVar2 = nVar;
            j7 = j6;
            eVar2 = eVar;
        } else if ((r22 != null || j3 == 16 || p۰۰۱a0.u.c(j3, c3.f۳۹۴a.b())) && ((vVar == null || vVar.equals(c3.f۳۹۷d)) && ((zVar == null || zVar.equals(c3.f۳۹۶c)) && ((pVar == null || pVar == c3.f۳۹۹f) && (!(!p۰۳۶k0.c.l0(j5)) || N0.m.a(j5, c3.f۴۰۱h)))))) {
            if ((jVar == null || jVar.equals(c3.f۴۰۶m)) && p۰۴۵m2.j.a(r22, c3.f۳۹۴a.c()) && ((r22 == null || f3 == c3.f۳۹۴a.a()) && ((wVar == null || wVar.equals(c3.f۳۹۸e)) && ((str2 == null || str2.equals(c3.f۴۰۰g)) && (aVar2 == null || aVar2.equals(c3.f۴۰۲i)))))) {
                nVar2 = nVar;
                if ((nVar2 == null || nVar2.equals(c3.f۴۰۳j)) && (bVar == null || bVar.equals(c3.f۴۰۴k))) {
                    j7 = j6;
                    if ((j7 == 16 || p۰۰۱a0.u.c(j7, c3.f۴۰۵l)) && ((n3 == null || n3.equals(c3.f۴۰۷n)) && (wVar2 == null || wVar2.equals(c3.f۴۰۸o)))) {
                        eVar2 = eVar;
                        if (eVar2 == null || eVar2.equals(c3.f۴۰۹p)) {
                            return c3;
                        }
                    }
                }
                eVar2 = eVar;
            } else {
                nVar2 = nVar;
            }
            j7 = j6;
            eVar2 = eVar;
        } else {
            nVar2 = nVar;
            j7 = j6;
            eVar2 = eVar;
        }
        M0.l lVar = M0.l.f۴۴۹۸a;
        if (r22 != null) {
            if (r22 instanceof Q) {
                long jM0 = p۰۳۶k0.c.m0(f3, ((Q) r22).f۶۹۴۲a);
                if (jM0 != 16) {
                    cVar = new M0.c(jM0);
                } else {
                    cVar = lVar;
                }
            } else {
                if (!(r22 instanceof C۰۴۶۰q)) {
                    throw new B1.c();
                }
                cVar = new M0.b((C۰۴۶۰q) r22, f3);
            }
        } else if (j3 != 16) {
            cVar = new M0.c(j3);
        } else {
            cVar = lVar;
        }
        M0.m mVar = c3.f۳۹۴a;
        mVar.getClass();
        boolean z3 = cVar instanceof M0.b;
        if (z3 && (mVar instanceof M0.b)) {
            M0.b bVar2 = (M0.b) cVar;
            float fA = ((M0.b) cVar).f۴۴۷۸b;
            if (Float.isNaN(fA)) {
                fA = mVar.a();
            }
            cVar = new M0.b(bVar2.f۴۴۷۷a, fA);
        } else if ((!z3 || (mVar instanceof M0.b)) && ((!z3 && (mVar instanceof M0.b)) || cVar.equals(lVar))) {
            cVar = mVar;
        }
        G0.p pVar2 = pVar == null ? c3.f۳۹۹f : pVar;
        long j8 = !p۰۳۶k0.c.l0(j4) ? j4 : c3.f۳۹۵b;
        G0.z zVar2 = zVar == null ? c3.f۳۹۶c : zVar;
        G0.v vVar2 = vVar == null ? c3.f۳۹۷d : vVar;
        G0.w wVar3 = wVar == null ? c3.f۳۹۸e : wVar;
        if (str2 == null) {
            str2 = c3.f۴۰۰g;
        }
        long j9 = !p۰۳۶k0.c.l0(j5) ? j5 : c3.f۴۰۱h;
        if (aVar2 == null) {
            aVar2 = c3.f۴۰۲i;
        }
        if (nVar2 == null) {
            nVar2 = c3.f۴۰۳j;
        }
        I0.b bVar3 = bVar == null ? c3.f۴۰۴k : bVar;
        if (j7 == 16) {
            j7 = c3.f۴۰۵l;
        }
        long j10 = j7;
        M0.j jVar2 = jVar == null ? c3.f۴۰۶m : jVar;
        N n4 = n3 == null ? c3.f۴۰۷n : n3;
        w wVar4 = c3.f۴۰۸o;
        if (wVar4 == null) {
            wVar4 = wVar2;
        }
        if (eVar2 == null) {
            eVar2 = c3.f۴۰۹p;
        }
        return new C(cVar, j8, zVar2, vVar2, wVar3, pVar2, str2, j9, aVar2, nVar2, bVar3, j10, jVar2, n4, wVar4, eVar2);
    }

    public static final Object b(Object obj, Object obj2, float f3) {
        return ((double) f3) < 0.5d ? obj : obj2;
    }

    public static final long c(long j3, long j4, float f3) {
        if (p۰۳۶k0.c.l0(j3) || p۰۳۶k0.c.l0(j4)) {
            return ((N0.m) b(new N0.m(j3), new N0.m(j4), f3)).f۴۶۱۳a;
        }
        if (p۰۳۶k0.c.l0(j3) || p۰۳۶k0.c.l0(j4)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
        if (N0.n.a(N0.m.b(j3), N0.m.b(j4))) {
            return p۰۳۶k0.c.q0(p۰۵۳o2.a.f0(N0.m.c(j3), N0.m.c(j4), f3), 1095216660480L & j3);
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) N0.n.b(N0.m.b(j3))) + " and " + ((Object) N0.n.b(N0.m.b(j4)))).toString());
    }
}
