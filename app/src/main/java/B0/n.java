package B0;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import java.util.ArrayList;
import java.util.List;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۶۰q;
import p۰۰۱a0.N;
import p۰۰۱a0.Q;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f۴۸۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f۴۸۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۴۸۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f۴۸۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f۴۹۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f۴۹۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f۴۹۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f۴۹۳h;

    public n(p pVar, long j3, int i3, boolean z3) {
        boolean z4;
        int iG;
        this.f۴۸۶a = pVar;
        this.f۴۸۷b = i3;
        if (N0.a.j(j3) != 0 || N0.a.i(j3) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) pVar.f۴۹۷b;
        int size = arrayList2.size();
        int i4 = 0;
        int i5 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i4 >= size) {
                z4 = false;
                break;
            }
            r rVar = (r) arrayList2.get(i4);
            s sVar = rVar.f۵۰۹a;
            int iH = N0.a.h(j3);
            if (N0.a.c(j3)) {
                iG = N0.a.g(j3) - ((int) Math.ceil(f3));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                iG = N0.a.g(j3);
            }
            C۰۰۲۹a r9 = new C۰۰۲۹a((J0.d) sVar, this.f۴۸۷b - i5, z3, p۰۳۶k0.c.d(iH, iG, 5));
            float fB = r9.b() + f3;
            C0.G g3 = r9.f۴۴۸d;
            int i6 = i5 + g3.f۶۷۶g;
            arrayList.add(new q(r9, rVar.f۵۱۰b, rVar.f۵۱۱c, i5, i6, f3, fB));
            if (g3.f۶۷۳d) {
                i5 = i6;
            } else {
                i5 = i6;
                if (i5 != this.f۴۸۷b || i4 == Z1.o.R((ArrayList) this.f۴۸۶a.f۴۹۷b)) {
                    i4++;
                    f3 = fB;
                }
            }
            z4 = true;
            f3 = fB;
            break;
        }
        this.f۴۹۰e = f3;
        this.f۴۹۱f = i5;
        this.f۴۸۸c = z4;
        this.f۴۹۳h = arrayList;
        this.f۴۸۹d = N0.a.h(j3);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            q qVar = (q) arrayList.get(i7);
            List list = qVar.f۵۰۲a.f۴۵۰f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i8 = 0; i8 < size3; i8++) {
                Z.d dVar = (Z.d) list.get(i8);
                arrayList4.add(dVar != null ? dVar.i(X.d.g(0.0f, qVar.f۵۰۷f)) : null);
            }
            Z1.t.Y(arrayList3, arrayList4);
        }
        if (arrayList3.size() < this.f۴۸۶a.f۴۹۹d.size()) {
            int size4 = this.f۴۸۶a.f۴۹۹d.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i9 = 0; i9 < size4; i9++) {
                arrayList5.add(null);
            }
            arrayList3 = Z1.n.q0(arrayList3, arrayList5);
        }
        this.f۴۹۲g = arrayList3;
    }

    public static void g(n nVar, p۰۰۱a0.r rVar, long j3, N n3, M0.j jVar, p۰۰۷c0.e eVar) {
        nVar.getClass();
        rVar.f();
        ArrayList arrayList = nVar.f۴۹۳h;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            q qVar = (q) arrayList.get(i3);
            qVar.f۵۰۲a.f(rVar, j3, n3, jVar, eVar, 3);
            rVar.t(0.0f, qVar.f۵۰۲a.b());
        }
        rVar.b();
    }

    public static void h(n nVar, p۰۰۱a0.r rVar, AbstractC۰۴۵۹p r18, float f3, N n3, M0.j jVar, p۰۰۷c0.e eVar) {
        nVar.getClass();
        rVar.f();
        ArrayList arrayList = nVar.f۴۹۳h;
        if (arrayList.size() <= 1 || (r18 instanceof Q)) {
            J0.j.b(nVar, rVar, r18, f3, n3, jVar, eVar, 3);
        } else if (r18 instanceof C۰۴۶۰q) {
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i3 = 0; i3 < size; i3++) {
                q qVar = (q) arrayList.get(i3);
                fB += qVar.f۵۰۲a.b();
                fMax = Math.max(fMax, qVar.f۵۰۲a.d());
            }
            X.d.h(fMax, fB);
            Matrix matrix = new Matrix();
            Shader shader = ((C۰۴۶۰q) r18).f۶۹۷۴c;
            shader.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                q qVar2 = (q) arrayList.get(i4);
                qVar2.f۵۰۲a.g(rVar, new C۰۴۶۰q(shader), f3, n3, jVar, eVar, 3);
                C۰۰۲۹a r5 = qVar2.f۵۰۲a;
                rVar.t(0.0f, r5.b());
                matrix.setTranslate(0.0f, -r5.b());
                shader.setLocalMatrix(matrix);
            }
        }
        rVar.b();
    }

    public final void a(long j3, float[] fArr) {
        i(I.e(j3));
        j(I.d(j3));
        p۰۴۵m2.s sVar = new p۰۴۵m2.s();
        sVar.f۹۳۱۰h = 0;
        p۰۵۳o2.a.V(this.f۴۹۳h, j3, new m(j3, fArr, sVar, new p۰۴۵m2.r()));
    }

    public final float b(int i3) {
        k(i3);
        ArrayList arrayList = this.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.T(i3, arrayList));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        return r3.f۴۴۸d.e(i3 - qVar.f۵۰۵d) + qVar.f۵۰۷f;
    }

    public final int c(float f3) {
        ArrayList arrayList = this.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.U(arrayList, f3));
        int i3 = qVar.f۵۰۴c - qVar.f۵۰۳b;
        int i4 = qVar.f۵۰۵d;
        if (i3 == 0) {
            return i4;
        }
        float f4 = f3 - qVar.f۵۰۷f;
        C0.G g3 = qVar.f۵۰۲a.f۴۴۸d;
        return i4 + g3.f۶۷۵f.getLineForVertical(((int) f4) - g3.f۶۷۷h);
    }

    public final float d(int i3) {
        k(i3);
        ArrayList arrayList = this.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.T(i3, arrayList));
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        return r3.f۴۴۸d.g(i3 - qVar.f۵۰۵d) + qVar.f۵۰۷f;
    }

    public final int e(long j3) {
        ArrayList arrayList = this.f۴۹۳h;
        q qVar = (q) arrayList.get(p۰۵۳o2.a.U(arrayList, Z.c.e(j3)));
        int i3 = qVar.f۵۰۴c;
        int i4 = qVar.f۵۰۳b;
        if (i3 - i4 == 0) {
            return i4;
        }
        long jG = X.d.g(Z.c.d(j3), Z.c.e(j3) - qVar.f۵۰۷f);
        C۰۰۲۹a r3 = qVar.f۵۰۲a;
        r3.getClass();
        int iE = (int) Z.c.e(jG);
        C0.G g3 = r3.f۴۴۸d;
        int i5 = iE - g3.f۶۷۷h;
        Layout layout = g3.f۶۷۵f;
        int lineForVertical = layout.getLineForVertical(i5);
        return i4 + layout.getOffsetForHorizontal(lineForVertical, (g3.b(lineForVertical) * (-1)) + Z.c.d(jG));
    }

    public final long f(Z.d dVar, int i3, B.r rVar) {
        long jA;
        long j3;
        ArrayList arrayList = this.f۴۹۳h;
        int iU = p۰۵۳o2.a.U(arrayList, dVar.f۶۷۹۷b);
        float f3 = ((q) arrayList.get(iU)).f۵۰۸g;
        float f4 = dVar.f۶۷۹۹d;
        if (f3 >= f4 || iU == Z1.o.R(arrayList)) {
            q qVar = (q) arrayList.get(iU);
            return qVar.a(qVar.f۵۰۲a.c(dVar.i(X.d.g(0.0f, -qVar.f۵۰۷f)), i3, rVar), true);
        }
        int iU2 = p۰۵۳o2.a.U(arrayList, f4);
        long jA2 = I.f۴۳۶b;
        while (true) {
            jA = I.f۴۳۶b;
            if (!I.a(jA2, jA) || iU > iU2) {
                break;
            }
            q qVar2 = (q) arrayList.get(iU);
            jA2 = qVar2.a(qVar2.f۵۰۲a.c(dVar.i(X.d.g(0.0f, -qVar2.f۵۰۷f)), i3, rVar), true);
            iU++;
        }
        if (I.a(jA2, jA)) {
            return jA;
        }
        while (true) {
            j3 = I.f۴۳۶b;
            if (!I.a(jA, j3) || iU > iU2) {
                break;
            }
            q qVar3 = (q) arrayList.get(iU2);
            jA = qVar3.a(qVar3.f۵۰۲a.c(dVar.i(X.d.g(0.0f, -qVar3.f۵۰۷f)), i3, rVar), true);
            iU2--;
        }
        return I.a(jA, j3) ? jA2 : p۰۳۶k0.c.u((int) (jA2 >> 32), (int) (4294967295L & jA));
    }

    public final void i(int i3) {
        p pVar = this.f۴۸۶a;
        if (i3 < 0 || i3 >= ((C۰۰۳۴f) pVar.f۴۹۸c).f۴۶۳a.length()) {
            StringBuilder sbL = A.k.l(i3, "offset(", ") is out of bounds [0, ");
            sbL.append(((C۰۰۳۴f) pVar.f۴۹۸c).f۴۶۳a.length());
            sbL.append(')');
            throw new IllegalArgumentException(sbL.toString().toString());
        }
    }

    public final void j(int i3) {
        p pVar = this.f۴۸۶a;
        if (i3 < 0 || i3 > ((C۰۰۳۴f) pVar.f۴۹۸c).f۴۶۳a.length()) {
            StringBuilder sbL = A.k.l(i3, "offset(", ") is out of bounds [0, ");
            sbL.append(((C۰۰۳۴f) pVar.f۴۹۸c).f۴۶۳a.length());
            sbL.append(']');
            throw new IllegalArgumentException(sbL.toString().toString());
        }
    }

    public final void k(int i3) {
        int i4 = this.f۴۹۱f;
        if (i3 < 0 || i3 >= i4) {
            throw new IllegalArgumentException(("lineIndex(" + i3 + ") is out of bounds [0, " + i4 + ')').toString());
        }
    }
}
