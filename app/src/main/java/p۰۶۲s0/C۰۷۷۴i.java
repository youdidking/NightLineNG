package p۰۶۲s0;

import H.C۰۱۸۱d;
import H.InterfaceC۰۲۲۰x;
import H.Z0;
import J.d;
import N0.b;
import T.p;
import T.q;
import Y1.n;
import p۰۴۱l2.e;
import p۰۴۵m2.k;
import p۰۵۶q0.H;
import p۰۶۵t0.AbstractC۰۸۲۷j0;
import p۰۶۵t0.T0;

/* JADX INFO: renamed from: s0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۷۷۴i extends k implements e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C۰۷۷۴i f۱۰۶۸۹j = new C۰۷۷۴i(2, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C۰۷۷۴i f۱۰۶۹۰k = new C۰۷۷۴i(2, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C۰۷۷۴i f۱۰۶۹۱l = new C۰۷۷۴i(2, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C۰۷۷۴i f۱۰۶۹۲m = new C۰۷۷۴i(2, 3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۰۶۹۳i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C۰۷۷۴i(int i3, int i4) {
        super(i3);
        this.f۱۰۶۹۳i = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T.p] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [T.p] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [J.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [J.d] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v5 */
    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC۰۷۷۶k r8 = (InterfaceC۰۷۷۶k) obj;
        switch (this.f۱۰۶۹۳i) {
            case 0:
                ((Number) obj2).intValue();
                r8.getClass();
                break;
            case 1:
                ((E) r8).a0((H) obj2);
                break;
            case 2:
                ((E) r8).b0((q) obj2);
                break;
            default:
                InterfaceC۰۲۲۰x r9 = (InterfaceC۰۲۲۰x) obj2;
                E e3 = (E) r8;
                e3.f۱۰۴۶۸A = r9;
                Z0 z3 = AbstractC۰۸۲۷j0.f۱۱۲۵۹f;
                P.e eVar = (P.e) r9;
                eVar.getClass();
                e3.X((b) C۰۱۸۱d.P(eVar, z3));
                e3.Y((N0.k) C۰۱۸۱d.P(eVar, AbstractC۰۸۲۷j0.f۱۱۲۶۵l));
                e3.c0((T0) C۰۱۸۱d.P(eVar, AbstractC۰۸۲۷j0.f۱۱۲۷۰q));
                p pVar = (p) e3.C.f۲۸۵۶f;
                if ((pVar.f۶۴۷۳k & 32768) != 0) {
                    while (pVar != null) {
                        if ((pVar.f۶۴۷۲j & 32768) != 0) {
                            ?? F3 = pVar;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof InterfaceC۰۷۷۷l) {
                                    p pVar2 = ((p) ((InterfaceC۰۷۷۷l) F3)).f۶۴۷۰h;
                                    if (pVar2.f۶۴۸۲t) {
                                        c0.d(pVar2);
                                    } else {
                                        pVar2.f۶۴۷۹q = true;
                                    }
                                } else if ((F3.f۶۴۷۲j & 32768) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                    p pVar3 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                    int i3 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f۶۴۷۲j & 32768) != 0) {
                                            i3++;
                                            dVar = dVar;
                                            if (i3 == 1) {
                                                F3 = pVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new d(new p[16]);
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
                        if ((pVar.f۶۴۷۳k & 32768) != 0) {
                            pVar = pVar.f۶۴۷۵m;
                        }
                    }
                }
                break;
        }
        return n.f۶۷۷۲a;
    }
}
