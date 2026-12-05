package N1;

import android.graphics.Path;
import java.util.Iterator;
import java.util.List;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.K;
import p۰۰۱a0.u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۴۶۴۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f۴۶۴۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f۴۶۵۰j;

    public /* synthetic */ i(long j3, long j4, int i3) {
        this.f۴۶۴۸h = i3;
        this.f۴۶۴۹i = j3;
        this.f۴۶۵۰j = j4;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        switch (this.f۴۶۴۸h) {
            case 0:
                p۰۰۷c0.d dVar = (p۰۰۷c0.d) obj;
                p۰۴۵m2.j.f(dVar, "$this$Canvas");
                float fB = Z.f.b(dVar.f()) - dVar.O(30);
                float fD = Z.f.d(dVar.f()) / 2.0f;
                C۰۴۵۳j r3 = K.h();
                float fO = dVar.O(9);
                Path path = r3.f۶۹۶۳a;
                path.moveTo(0.0f, fO);
                path.quadTo(fD, dVar.O(21), Z.f.d(dVar.f()), dVar.O(7));
                long j3 = this.f۴۶۴۹i;
                float f3 = 1;
                p۰۰۷c0.d.F(dVar, r3, u.b(0.45f, j3), new p۰۰۷c0.h(dVar.O(f3), 0.0f, 0, 0, 30), 52);
                C۰۴۵۳j r4 = K.h();
                float fO2 = dVar.O(16);
                Path path2 = r4.f۶۹۶۳a;
                path2.moveTo(0.0f, fO2);
                path2.quadTo(fD, dVar.O(27), Z.f.d(dVar.f()), dVar.O(14));
                p۰۰۷c0.d.F(dVar, r4, u.b(0.3f, j3), new p۰۰۷c0.h(dVar.O(f3), 0.0f, 0, 0, 30), 52);
                long j4 = this.f۴۶۵۰j;
                dVar.r0(u.b(0.9f, j4), dVar.O(29), (120 & 4) != 0 ? dVar.y() : X.d.g(fD, fB), 1.0f, (120 & 16) != 0 ? p۰۰۷c0.g.f۷۸۸۶a : null, null, 3);
                for (Y1.g gVar : Z1.o.S(new Y1.g(Float.valueOf(0.1f), Float.valueOf(0.16f)), new Y1.g(Float.valueOf(0.28f), Float.valueOf(0.08f)), new Y1.g(Float.valueOf(0.7f), Float.valueOf(0.1f)), new Y1.g(Float.valueOf(0.88f), Float.valueOf(0.18f)), new Y1.g(Float.valueOf(0.6f), Float.valueOf(0.26f)), new Y1.g(Float.valueOf(0.38f), Float.valueOf(0.28f)))) {
                    float fFloatValue = ((Number) gVar.f۶۷۶۱h).floatValue();
                    float fFloatValue2 = ((Number) gVar.f۶۷۶۲i).floatValue();
                    float fD2 = Z.f.d(dVar.f()) * fFloatValue;
                    float fB2 = Z.f.b(dVar.f()) * fFloatValue2;
                    float fO3 = dVar.O((float) 2.4d);
                    C۰۴۵۳j r5 = K.h();
                    Path path3 = r5.f۶۹۶۳a;
                    path3.moveTo(fD2, fB2 - fO3);
                    float f4 = 0.32f * fO3;
                    float f5 = fD2 + f4;
                    float f6 = fB2 - f4;
                    r5.d(f5, f6);
                    r5.d(fD2 + fO3, fB2);
                    float f7 = fB2 + f4;
                    r5.d(f5, f7);
                    r5.d(fD2, fB2 + fO3);
                    float f8 = fD2 - f4;
                    r5.d(f8, f7);
                    r5.d(fD2 - fO3, fB2);
                    r5.d(f8, f6);
                    path3.close();
                    p۰۰۷c0.d.F(dVar, r5, j4, null, 60);
                }
                List listS = Z1.o.S(Float.valueOf(0.07f), Float.valueOf(0.05f), Float.valueOf(0.09f), Float.valueOf(0.06f), Float.valueOf(0.11f), Float.valueOf(0.05f), Float.valueOf(0.08f), Float.valueOf(0.06f), Float.valueOf(0.1f), Float.valueOf(0.05f), Float.valueOf(0.07f), Float.valueOf(0.09f));
                List listS2 = Z1.o.S(Float.valueOf(0.45f), Float.valueOf(0.7f), Float.valueOf(0.35f), Float.valueOf(0.85f), Float.valueOf(0.5f), Float.valueOf(0.95f), Float.valueOf(0.4f), Float.valueOf(0.65f), Float.valueOf(0.55f), Float.valueOf(0.8f), Float.valueOf(0.42f), Float.valueOf(0.6f));
                float fD3 = Z.f.d(dVar.f());
                Iterator it = listS.iterator();
                float fFloatValue3 = 0.0f;
                while (it.hasNext()) {
                    fFloatValue3 += ((Number) it.next()).floatValue();
                }
                float f9 = fD3 / fFloatValue3;
                int i3 = 0;
                float f10 = 0.0f;
                for (Object obj2 : listS) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        Z1.o.V();
                        throw null;
                    }
                    float fFloatValue4 = ((Number) obj2).floatValue() * f9;
                    float fFloatValue5 = ((Number) listS2.get(i3)).floatValue() * dVar.O(40);
                    float f11 = f10;
                    p۰۰۷c0.d.W(dVar, j3, X.d.g(f10, fB - fFloatValue5), X.d.h(0.92f * fFloatValue4, fFloatValue5), 0.0f, 120);
                    long jG = X.d.g((fFloatValue4 * 0.3f) + f11, fB - (fFloatValue5 * 0.7f));
                    float f12 = 3;
                    float f13 = 4;
                    p۰۰۷c0.d.W(dVar, j4, jG, X.d.h(dVar.O(f12), dVar.O(f13)), 0.0f, 120);
                    p۰۰۷c0.d.W(dVar, j4, X.d.g((fFloatValue4 * 0.55f) + f11, fB - (fFloatValue5 * 0.45f)), X.d.h(dVar.O(f12), dVar.O(f13)), 0.0f, 120);
                    f10 = f11 + fFloatValue4;
                    i3 = i4;
                }
                p۰۰۷c0.d.W(dVar, j3, X.d.g(0.0f, fB), X.d.h(Z.f.d(dVar.f()), dVar.O((float) 1.6d)), 0.0f, 120);
                return Y1.n.f۶۷۷۲a;
            default:
                p۰۰۷c0.d dVar2 = (p۰۰۷c0.d) obj;
                p۰۴۵m2.j.f(dVar2, "$this$Canvas");
                float fC = Z.f.c(dVar2.f()) / 2.0f;
                float f14 = 2;
                dVar2.r0(this.f۴۶۴۹i, fC - dVar2.O(f14), (120 & 4) != 0 ? dVar2.y() : 0L, 1.0f, (120 & 16) != 0 ? p۰۰۷c0.g.f۷۸۸۶a : new p۰۰۷c0.h(dVar2.O(f14), 0.0f, 0, 0, 30), null, 3);
                float f15 = 7;
                float fO4 = fC - dVar2.O(f15);
                p۰۰۷c0.h hVar = new p۰۰۷c0.h(dVar2.O(1), 0.0f, 0, 0, 30);
                long j5 = this.f۴۶۵۰j;
                dVar2.r0(j5, fO4, (120 & 4) != 0 ? dVar2.y() : 0L, 1.0f, (120 & 16) != 0 ? p۰۰۷c0.g.f۷۸۸۶a : hVar, null, 3);
                float f16 = 4;
                float f17 = 14;
                float f18 = 10;
                float f19 = (float) 1.6d;
                dVar2.S(j5, -160.0f, 40.0f, X.d.g((Z.f.d(dVar2.f()) / 2.0f) - dVar2.O(f15), dVar2.O(f16)), X.d.h(dVar2.O(f17), dVar2.O(f18)), 1.0f, new p۰۰۷c0.h(dVar2.O(f19), 0.0f, 0, 0, 30), null, 3);
                dVar2.S(j5, -20.0f, -40.0f, X.d.g((Z.f.d(dVar2.f()) / 2.0f) - dVar2.O(f15), dVar2.O(f16)), X.d.h(dVar2.O(f17), dVar2.O(f18)), 1.0f, new p۰۰۷c0.h(dVar2.O(f19), 0.0f, 0, 0, 30), null, 3);
                return Y1.n.f۶۷۷۲a;
        }
    }
}
