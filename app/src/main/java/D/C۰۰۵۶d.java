package D;

import B.X;
import G0.C۰۱۷۲l;
import java.lang.reflect.InvocationTargetException;
import p۰۴۲m.C۰۶۱۵d;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۷۸w2.AbstractC۰۸۸۳z;

/* JADX INFO: renamed from: D.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۵۶d extends y {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final p۰۳۱j.y f۷۵۴E;

    public C۰۰۵۶d(p۰۵۵q.k kVar, boolean z3, float f3, E.B b3, E.C c3) {
        super(kVar, z3, f3, b3, c3);
        this.f۷۵۴E = new p۰۳۱j.y();
    }

    @Override // T.p
    public final void B0() {
        this.f۷۵۴E.a();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0058 A[LOOP:0: B:5:0x0012->B:15:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[EDGE_INSN: B:23:0x005b->B:16:0x005b BREAK  A[LOOP:0: B:5:0x0012->B:15:0x0058], SYNTHETIC] */
    @Override // D.y
    public final void I0(p۰۵۵q.n nVar, long j3, float f3) throws IllegalAccessException, InvocationTargetException {
        p۰۳۱j.y yVar = this.f۷۵۴E;
        Object[] objArr = yVar.f۸۶۴۹b;
        Object[] objArr2 = yVar.f۸۶۵۰c;
        long[] jArr = yVar.f۸۶۴۸a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j4 = jArr[i3];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j4) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            p pVar = (p) objArr2[i6];
                            pVar.f۷۹۳k.setValue(Boolean.TRUE);
                            pVar.f۷۹۱i.U(Y1.n.f۶۷۷۲a);
                        }
                        j4 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        boolean z3 = this.f۸۱۹v;
        p pVar2 = new p(z3 ? new Z.c(nVar.f۱۰۰۰۹a) : null, f3, z3);
        yVar.j(nVar, pVar2);
        AbstractC۰۸۸۳z.r(w0(), null, 0, new C۰۰۵۵c(pVar2, this, nVar, null), 3);
        AbstractC۰۷۷۲g.m(this);
    }

    @Override // D.y
    public final void J0(p۰۰۷c0.d dVar) {
        float f3;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i3;
        C۰۰۵۶d r3 = this;
        float f4 = ((C۰۰۶۰h) r3.f۸۲۲y.invoke()).f۷۶۶d;
        if (f4 == 0.0f) {
            return;
        }
        p۰۳۱j.y yVar = r3.f۷۵۴E;
        Object[] objArr5 = yVar.f۸۶۴۹b;
        Object[] objArr6 = yVar.f۸۶۵۰c;
        long[] jArr3 = yVar.f۸۶۴۸a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j3 = jArr3[i4];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8;
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                int i7 = 0;
                while (i7 < i6) {
                    if ((255 & j3) < 128) {
                        int i8 = (i4 << 3) + i7;
                        Object obj = objArr5[i8];
                        p pVar = (p) objArr6[i8];
                        long jB = p۰۰۱a0.u.b(f4, r3.f۸۲۱x.a());
                        if (pVar.f۷۸۶d == null) {
                            long jF = dVar.f();
                            float f5 = q.f۷۹۴a;
                            pVar.f۷۸۶d = Float.valueOf(Math.max(Z.f.d(jF), Z.f.b(jF)) * 0.3f);
                        }
                        if (pVar.f۷۸۳a == null) {
                            pVar.f۷۸۳a = new Z.c(dVar.y());
                        }
                        if (pVar.f۷۸۷e == null) {
                            pVar.f۷۸۷e = new Z.c(X.d.g(Z.f.d(dVar.f()) / 2.0f, Z.f.b(dVar.f()) / 2.0f));
                        }
                        float fFloatValue = (!((Boolean) pVar.f۷۹۳k.getValue()).booleanValue() || ((Boolean) pVar.f۷۹۲j.getValue()).booleanValue()) ? ((Number) pVar.f۷۸۸f.d()).floatValue() : 1.0f;
                        Float f6 = pVar.f۷۸۶d;
                        p۰۴۵m2.j.c(f6);
                        jArr2 = jArr3;
                        float fF0 = p۰۵۳o2.a.f0(f6.floatValue(), pVar.f۷۸۴b, ((Number) pVar.f۷۸۹g.d()).floatValue());
                        Z.c cVar = pVar.f۷۸۳a;
                        p۰۴۵m2.j.c(cVar);
                        float fD = Z.c.d(cVar.f۶۷۹۴a);
                        Z.c cVar2 = pVar.f۷۸۷e;
                        p۰۴۵m2.j.c(cVar2);
                        objArr3 = objArr5;
                        float fD2 = Z.c.d(cVar2.f۶۷۹۴a);
                        C۰۶۱۵d r4 = pVar.f۷۹۰h;
                        objArr4 = objArr6;
                        float fF1 = p۰۵۳o2.a.f0(fD, fD2, ((Number) r4.d()).floatValue());
                        Z.c cVar3 = pVar.f۷۸۳a;
                        p۰۴۵m2.j.c(cVar3);
                        i3 = length;
                        float fE = Z.c.e(cVar3.f۶۷۹۴a);
                        Z.c cVar4 = pVar.f۷۸۷e;
                        p۰۴۵m2.j.c(cVar4);
                        long jG = X.d.g(fF1, p۰۵۳o2.a.f0(fE, Z.c.e(cVar4.f۶۷۹۴a), ((Number) r4.d()).floatValue()));
                        long jB2 = p۰۰۱a0.u.b(p۰۰۱a0.u.d(jB) * fFloatValue, jB);
                        if (pVar.f۷۸۵c) {
                            float fD3 = Z.f.d(dVar.f());
                            float fB = Z.f.b(dVar.f());
                            C۰۱۷۲l r5 = dVar.a0();
                            long jN = r5.n();
                            r5.h().f();
                            ((C۰۱۷۲l) ((X) r5.f۲۴۴۱b).f۲۳۱h).h().s(0.0f, 0.0f, fD3, fB, 1);
                            dVar.r0(jB2, fF0, (120 & 4) != 0 ? dVar.y() : jG, 1.0f, (120 & 16) != 0 ? p۰۰۷c0.g.f۷۸۸۶a : null, null, 3);
                            r5.h().b();
                            r5.A(jN);
                        } else {
                            dVar.r0(jB2, fF0, (120 & 4) != 0 ? dVar.y() : jG, 1.0f, (120 & 16) != 0 ? p۰۰۷c0.g.f۷۸۸۶a : null, null, 3);
                        }
                    } else {
                        f4 = f4;
                        jArr2 = jArr3;
                        objArr3 = objArr5;
                        objArr4 = objArr6;
                        i3 = length;
                    }
                    j3 >>= 8;
                    i7++;
                    f4 = f4;
                    objArr5 = objArr3;
                    jArr3 = jArr2;
                    length = i3;
                    objArr6 = objArr4;
                    i5 = 8;
                    r3 = this;
                }
                f3 = f4;
                jArr = jArr3;
                objArr2 = objArr6;
                int i9 = length;
                int i10 = i5;
                objArr = objArr5;
                if (i6 != i10) {
                    return;
                } else {
                    length = i9;
                }
            } else {
                f3 = f4;
                jArr = jArr3;
                objArr = objArr5;
                objArr2 = objArr6;
            }
            if (i4 == length) {
                return;
            }
            i4++;
            r3 = this;
            f4 = f3;
            objArr5 = objArr;
            jArr3 = jArr;
            objArr6 = objArr2;
        }
    }

    @Override // D.y
    public final void L0(p۰۵۵q.n nVar) throws IllegalAccessException, InvocationTargetException {
        p pVar = (p) this.f۷۵۴E.e(nVar);
        if (pVar != null) {
            pVar.f۷۹۳k.setValue(Boolean.TRUE);
            pVar.f۷۹۱i.U(Y1.n.f۶۷۷۲a);
        }
    }
}
