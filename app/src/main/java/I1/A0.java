package I1;

import java.util.List;
import p۰۰۱a0.C۰۴۵۳j;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A0 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۴۰۲h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f۳۴۰۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۳۴۰۴j;

    public /* synthetic */ A0(long j3, List list) {
        this.f۳۴۰۳i = j3;
        this.f۳۴۰۴j = list;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۳۴۰۲h) {
            case 0:
                H1.o oVar = (H1.o) obj;
                p۰۴۵m2.j.f(oVar, "state");
                B0 b3 = (B0) this.f۳۴۰۴j;
                String str = b3.f۳۴۰۶a;
                String str2 = str == null ? "" : str;
                String str3 = b3.f۳۴۰۷b;
                String str4 = str3 == null ? "" : str3;
                String str5 = b3.f۳۴۰۸c;
                String str6 = str5 == null ? "" : str5;
                String str7 = b3.f۳۴۰۹d;
                return H1.o.a(oVar, false, false, str2, str4, str6, str7 == null ? "" : str7, this.f۳۴۰۳i, 0, 0, 0, null, null, 0L, null, null, null, false, 0, 0L, 0, null, false, 0, null, null, null, false, 0, false, false, 0, null, null, null, false, false, false, 0, 0, false, 0, 0, null, false, false, false, false, null, 0, false, false, false, 0, null, false, false, false, false, null, null, 0, 0, false, false, 0, null, false, false, null, 0, 0, 0, false, false, false, null, 0, 0, -125, -1, 16383);
            default:
                p۰۰۷c0.d dVar = (p۰۰۷c0.d) obj;
                p۰۴۵m2.j.f(dVar, "$this$Canvas");
                for (int i3 = 1; i3 < 4; i3++) {
                    float fB = (Z.f.b(dVar.f()) * i3) / 4.0f;
                    dVar.N(p۰۰۱a0.u.b(0.5f, this.f۳۴۰۳i), X.d.g(0.0f, fB), X.d.g(Z.f.d(dVar.f()), fB), 1.0f, 0, 1.0f, null, 3);
                }
                List list = (List) this.f۳۴۰۴j;
                if (list.size() < 2) {
                    float f3 = 2;
                    dVar.N(G1.k.f۲۵۰۶a, X.d.g(0.0f, Z.f.b(dVar.f()) - dVar.O(f3)), X.d.g(Z.f.d(dVar.f()), Z.f.b(dVar.f()) - dVar.O(f3)), dVar.O(f3), 0, 1.0f, null, 3);
                } else {
                    Float fO0 = Z1.n.o0(list);
                    float fO = X.k.o(fO0 != null ? fO0.floatValue() : 0.0f, 1.0f);
                    float fD = Z.f.d(dVar.f()) / (list.size() - 1);
                    C۰۴۵۳j r12 = p۰۰۱a0.K.h();
                    int i4 = 0;
                    for (Object obj2 : list) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            Z1.o.V();
                            throw null;
                        }
                        float f4 = i4 * fD;
                        float fB2 = Z.f.b(dVar.f()) - ((Z.f.b(dVar.f()) - dVar.O(8)) * (((Number) obj2).floatValue() / fO));
                        if (i4 == 0) {
                            r12.f۶۹۶۳a.moveTo(f4, fB2);
                        } else {
                            r12.d(f4, fB2);
                        }
                        i4 = i5;
                    }
                    C۰۴۵۳j r3 = p۰۰۱a0.K.h();
                    r3.f۶۹۶۳a.addPath(r12.f۶۹۶۳a, Z.c.d(0L), Z.c.e(0L));
                    r3.d(Z.f.d(dVar.f()), Z.f.b(dVar.f()));
                    r3.d(0.0f, Z.f.b(dVar.f()));
                    r3.f۶۹۶۳a.close();
                    long j3 = G1.k.f۲۵۰۶a;
                    p۰۰۷c0.d.F(dVar, r3, p۰۰۱a0.u.b(0.22f, j3), null, 60);
                    p۰۰۷c0.d.F(dVar, r12, j3, new p۰۰۷c0.h(dVar.O((float) 2.2d), 0.0f, 0, 0, 30), 52);
                    dVar.r0(G1.k.f۲۵۰۷b, dVar.O(4), (120 & 4) != 0 ? dVar.y() : X.d.g(Z.f.d(dVar.f()) - dVar.O(2), Z.f.b(dVar.f()) - ((Z.f.b(dVar.f()) - dVar.O(8)) * (((Number) Z1.n.l0(list)).floatValue() / fO))), 1.0f, (120 & 16) != 0 ? p۰۰۷c0.g.f۷۸۸۶a : null, null, 3);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }

    public /* synthetic */ A0(B0 b3, long j3) {
        this.f۳۴۰۴j = b3;
        this.f۳۴۰۳i = j3;
    }
}
