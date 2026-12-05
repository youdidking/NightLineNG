package p۰۶۲s0;

import H.C۰۲۱۴u;
import J.d;
import T.p;
import p۰۰۱a0.M;
import p۰۵۹r0.g;
import p۰۵۹r0.h;
import p۰۸۸z0.j;

/* JADX INFO: renamed from: s0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۷۰e implements g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۶۸h;

    public /* synthetic */ C۰۷۷۰e(int i3) {
        this.f۱۰۶۶۸h = i3;
    }

    @Override // p۰۵۹r0.g
    public Object a(h hVar) {
        return hVar.f۱۰۲۹۲a.invoke();
    }

    public void b(E e3, long j3, C۰۷۸۳s r12, boolean z3, boolean z4) {
        switch (this.f۱۰۶۶۸h) {
            case 1:
                e3.w(j3, r12, z3, z4);
                break;
            default:
                C۰۲۱۴u r9 = e3.C;
                b0 b0Var = (b0) r9.f۲۸۵۴d;
                M m3 = b0.f۱۰۶۳۷N;
                ((b0) r9.f۲۸۵۴d).U0(b0.f۱۰۶۴۱R, b0Var.N0(j3, true), r12, true, z4);
                break;
        }
    }

    public int c() {
        switch (this.f۱۰۶۶۸h) {
            case 1:
                return 16;
            default:
                return 8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [T.p] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [T.p] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public boolean d(p pVar) {
        switch (this.f۱۰۶۶۸h) {
            case 1:
                ?? dVar = 0;
                while (true) {
                    int i3 = 0;
                    if (pVar == 0) {
                        return false;
                    }
                    if (pVar instanceof m0) {
                        if (((m0) pVar).i0()) {
                            return true;
                        }
                    } else if ((pVar.f۶۴۷۲j & 16) != 0 && (pVar instanceof AbstractC۰۷۷۹n)) {
                        p pVar2 = ((AbstractC۰۷۷۹n) pVar).f۱۰۷۱۲v;
                        dVar = dVar;
                        pVar = pVar;
                        while (pVar2 != null) {
                            if ((pVar2.f۶۴۷۲j & 16) != 0) {
                                i3++;
                                dVar = dVar;
                                if (i3 == 1) {
                                    pVar = pVar2;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new d(new p[16]);
                                    }
                                    if (pVar != 0) {
                                        dVar.b(pVar);
                                        pVar = 0;
                                    }
                                    dVar.b(pVar2);
                                }
                            }
                            pVar2 = pVar2.f۶۴۷۵m;
                            dVar = dVar;
                            pVar = pVar;
                        }
                        if (i3 == 1) {
                        }
                    }
                    pVar = AbstractC۰۷۷۲g.f(dVar);
                }
                break;
            default:
                return false;
        }
    }

    public boolean e(E e3) {
        switch (this.f۱۰۶۶۸h) {
            case 1:
                return true;
            default:
                j jVarO = e3.o();
                boolean z3 = false;
                if (jVarO != null && jVarO.f۱۲۳۹۱j) {
                    z3 = true;
                }
                return !z3;
        }
    }
}
