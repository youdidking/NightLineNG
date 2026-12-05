package p۰۵۹r0;

import H.C۰۲۱۴u;
import T.p;
import Y0.d;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.E;
import p۰۶۲s0.InterfaceC۰۷۷۸m;
import p۰۶۲s0.p0;

/* JADX INFO: loaded from: classes.dex */
public interface e extends g, InterfaceC۰۷۷۸m {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [T.p] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [T.p] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [r0.e, s0.m] */
    @Override // p۰۵۹r0.g
    default Object a(h hVar) {
        C۰۲۱۴u r3;
        p pVar = ((p) this).f۶۴۷۰h;
        boolean z3 = pVar.f۶۴۸۲t;
        if (!z3) {
            d.Q("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z3) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        p pVar2 = pVar.f۶۴۷۴l;
        E eT = AbstractC۰۷۷۲g.t(this);
        while (eT != null) {
            if ((((p) eT.C.f۲۸۵۶f).f۶۴۷۳k & 32) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f۶۴۷۲j & 32) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof e) {
                                e eVar = (e) F3;
                                if (eVar.m().n(hVar)) {
                                    return eVar.m().A(hVar);
                                }
                            } else if ((F3.f۶۴۷۲j & 32) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                int i3 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar3 != null) {
                                    if ((pVar3.f۶۴۷۲j & 32) != 0) {
                                        i3++;
                                        dVar = dVar;
                                        if (i3 == 1) {
                                            F3 = pVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new J.d(new p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.b(F3);
                                                F3 = 0;
                                            }
                                            dVar.b(pVar3);
                                        }
                                    }
                                    pVar3 = pVar3.f۶۴۷۵m;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i3 == 1) {
                                }
                            }
                            F3 = AbstractC۰۷۷۲g.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f۶۴۷۴l;
                }
            }
            eT = eT.s();
            pVar2 = (eT == null || (r3 = eT.C) == null) ? null : (p0) r3.f۲۸۵۵e;
        }
        return hVar.f۱۰۲۹۲a.invoke();
    }

    default d m() {
        return b.f۱۰۲۸۵a;
    }
}
