package B;

import B0.C۰۰۳۴f;
import E.D1;
import E.E1;
import E.F0;
import E.K1;
import H.C۰۲۱۴u;
import H.C۰۲۱۵u0;
import H.C۰۲۱۶v;
import H.InterfaceC۰۱۸۲d0;
import android.content.Context;
import android.view.KeyEvent;
import java.io.File;
import java.util.ArrayList;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.AbstractC۰۷۷۹n;
import p۰۶۲s0.l0;
import p۰۶۲s0.o0;
import p۰۶۲s0.p0;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۶۵t0.M0;
import p۰۶۵t0.O0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۹x.n0;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends p۰۴۵m2.k implements p۰۴۱l2.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۲۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۲۸۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۲۹۰k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(Object obj, int i3, Object obj2) {
        super(0);
        this.f۲۸۸i = i3;
        this.f۲۸۹j = obj;
        this.f۲۹۰k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004e  */
    /* JADX WARN: Code duplicated, block: B:138:0x02cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x02d1 A[LOOP:3: B:129:0x029a->B:139:0x02d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:215:0x0412  */
    /* JADX WARN: Code duplicated, block: B:237:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [T.p] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [J.d] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v14 */
    @Override // p۰۴۱l2.a
    public final Object invoke() {
        long jG;
        long j3;
        n0 n0VarD;
        p۰۷۹x.O o3;
        p۰۷۹x.W w3;
        C۰۰۳۴f r9;
        p۰۷۹x.W w4;
        C۰۲۱۶v r3;
        int iR;
        p۰۵۶q0.O placementScope;
        p۰۸۸z0.n nVar;
        p۰۶۲s0.E e3;
        int i3 = 0;
        C۰۰۳۴f r8 = null;
        Y1.n nVar2 = Y1.n.f۶۷۷۲a;
        Object obj = this.f۲۹۰k;
        Object obj2 = this.f۲۸۹j;
        switch (this.f۲۸۸i) {
            case 0:
                long j4 = ((N0.j) ((InterfaceC۰۱۸۲d0) obj).getValue()).f۴۶۰۶a;
                Z z3 = (Z) obj2;
                Z.c cVarI = z3.i();
                if (cVarI == null) {
                    jG = 9205357640488583168L;
                } else {
                    p۰۷۹x.O o4 = z3.f۲۳۷d;
                    if (o4 != null && (w4 = o4.f۱۱۸۱۶a) != null) {
                        r8 = w4.f۱۱۸۸۰a;
                    }
                    if (r8 == null || r8.f۴۶۳a.length() == 0) {
                        jG = 9205357640488583168L;
                    } else {
                        p۰۷۹x.D d3 = (p۰۷۹x.D) z3.f۲۴۹p.getValue();
                        int i4 = d3 == null ? -1 : c0.f۲۷۲a[d3.ordinal()];
                        if (i4 == -1) {
                            jG = 9205357640488583168L;
                        } else {
                            if (i4 == 1 || i4 == 2) {
                                long j5 = z3.l().f۲۹۲۰b;
                                int i5 = B0.I.f۴۳۷c;
                                j3 = j5 >> 32;
                            } else {
                                if (i4 != 3) {
                                    throw new B1.c();
                                }
                                long j6 = z3.l().f۲۹۲۰b;
                                int i6 = B0.I.f۴۳۷c;
                                j3 = j6 & 4294967295L;
                            }
                            int i7 = (int) j3;
                            p۰۷۹x.O o5 = z3.f۲۳۷d;
                            if (o5 == null || (n0VarD = o5.d()) == null || (o3 = z3.f۲۳۷d) == null || (w3 = o3.f۱۱۸۱۶a) == null || (r9 = w3.f۱۱۸۸۰a) == null) {
                                jG = 9205357640488583168L;
                            } else {
                                int iS = X.k.s(z3.f۲۳۵b.c(i7), 0, r9.f۴۶۳a.length());
                                float fD = Z.c.d(n0VarD.d(cVarI.f۶۷۹۴a));
                                B0.G g3 = n0VarD.f۱۲۰۳۳a;
                                int iE = g3.e(iS);
                                float f3 = g3.f(iE);
                                float fG = g3.g(iE);
                                float fR = X.k.r(fD, Math.min(f3, fG), Math.max(f3, fG));
                                if (N0.j.a(j4, 0L) || Math.abs(fD - fR) <= ((int) (j4 >> 32)) / 2) {
                                    B0.n nVar3 = g3.f۴۲۷b;
                                    float fD2 = nVar3.d(iE);
                                    jG = X.d.g(fR, ((nVar3.b(iE) - fD2) / 2) + fD2);
                                } else {
                                    jG = 9205357640488583168L;
                                }
                            }
                        }
                    }
                }
                return new Z.c(jG);
            case 1:
                D1 d4 = (D1) obj2;
                if (((Boolean) d4.f۹۲۲c.f۲۰۳۹d.i(E1.f۹۲۹j)).booleanValue()) {
                    AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) obj, null, 0, new F0(d4, null), 3);
                }
                return Boolean.TRUE;
            case 2:
                E.I i8 = (E.I) obj;
                K1 k2 = (K1) obj2;
                if (!p۰۴۵m2.j.a(k2, i8.f۹۶۵a)) {
                    ArrayList arrayList = i8.f۹۶۶b;
                    p۰۴۵m2.j.f(arrayList, "<this>");
                    int iR2 = Z1.o.R(arrayList);
                    if (iR2 >= 0) {
                        int i9 = 0;
                        while (true) {
                            Object obj3 = arrayList.get(i3);
                            if (!p۰۴۵m2.j.a(((E.H) obj3).f۹۵۳a, k2)) {
                                if (i9 != i3) {
                                    arrayList.set(i9, obj3);
                                }
                                i9++;
                            }
                            if (i3 != iR2) {
                                i3++;
                            } else {
                                i3 = i9;
                            }
                        }
                    }
                    if (i3 < arrayList.size() && i3 <= (iR = Z1.o.R(arrayList))) {
                        while (true) {
                            arrayList.remove(iR);
                            if (iR != i3) {
                                iR--;
                            }
                        }
                    }
                    C۰۲۱۵u0 r4 = i8.f۹۶۷c;
                    if (r4 != null && (r3 = r4.f۲۸۶۱b) != null) {
                        r3.q(r4, null);
                    }
                }
                return nVar2;
            case 3:
                p۰۳۱j.B b3 = (p۰۳۱j.B) obj2;
                Object[] objArr = b3.f۸۵۴۶b;
                long[] jArr = b3.f۸۵۴۵a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j7 = jArr[i10];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j7) < 128) {
                                    ((C۰۲۱۶v) obj).A(objArr[(i10 << 3) + i12]);
                                }
                                j7 >>= 8;
                            }
                            if (i11 == 8) {
                                if (i10 != length) {
                                    i10++;
                                }
                            }
                        } else if (i10 != length) {
                            i10++;
                        }
                    }
                }
                return nVar2;
            case 4:
                ((X.b) obj2).f۶۶۶۱w.i((X.c) obj);
                return nVar2;
            case 5:
                ((p۰۴۵m2.u) obj2).f۹۳۱۲h = ((Y.s) obj).I0();
                return nVar2;
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                Context context = (Context) obj2;
                p۰۴۵m2.j.e(context, "applicationContext");
                String str = ((p۰۳۳j1.b) obj).f۸۶۶۹a;
                p۰۴۵m2.j.f(str, "name");
                String strConcat = str.concat(".preferences_pb");
                p۰۴۵m2.j.f(strConcat, "fileName");
                return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(strConcat));
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                ((p۰۸۶y2.f) obj2).j(obj);
                return nVar2;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                ((p۰۴۵m2.u) obj2).f۹۳۱۲h = AbstractC۰۷۷۲g.i((p۰۴۶n.K) obj, p۰۵۶q0.N.f۱۰۰۴۲a);
                return nVar2;
            case 9:
                C۰۲۱۴u r5 = ((p۰۶۲s0.E) obj2).C;
                if ((((T.p) r5.f۲۸۵۶f).f۶۴۷۳k & 8) != 0) {
                    for (T.p pVar = (p0) r5.f۲۸۵۵e; pVar != null; pVar = pVar.f۶۴۷۴l) {
                        if ((pVar.f۶۴۷۲j & 8) != 0) {
                            ?? F3 = pVar;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof o0) {
                                    o0 o0Var = (o0) F3;
                                    p۰۴۵m2.u uVar = (p۰۴۵m2.u) obj;
                                    if (o0Var.V()) {
                                        p۰۸۸z0.j jVar = new p۰۸۸z0.j();
                                        uVar.f۹۳۱۲h = jVar;
                                        jVar.f۱۲۳۹۱j = true;
                                    }
                                    if (o0Var.Z()) {
                                        ((p۰۸۸z0.j) uVar.f۹۳۱۲h).f۱۲۳۹۰i = true;
                                    }
                                    o0Var.k((p۰۸۸z0.j) uVar.f۹۳۱۲h);
                                } else if ((F3.f۶۴۷۲j & 8) != 0 && (F3 instanceof AbstractC۰۷۷۹n)) {
                                    T.p pVar2 = ((AbstractC۰۷۷۹n) F3).f۱۰۷۱۲v;
                                    int i13 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar2 != null) {
                                        if ((pVar2.f۶۴۷۲j & 8) != 0) {
                                            i13++;
                                            dVar = dVar;
                                            if (i13 == 1) {
                                                F3 = pVar2;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new J.d(new T.p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.b(F3);
                                                    F3 = 0;
                                                }
                                                dVar.b(pVar2);
                                            }
                                        }
                                        pVar2 = pVar2.f۶۴۷۵m;
                                        F3 = F3;
                                        dVar = dVar;
                                    }
                                    if (i13 == 1) {
                                    }
                                }
                                F3 = AbstractC۰۷۷۲g.f(dVar);
                            }
                        }
                    }
                }
                return nVar2;
            case 10:
                p۰۶۲s0.N n3 = (p۰۶۲s0.N) obj2;
                p۰۶۲s0.b0 b0Var = n3.a().f۱۰۶۵۷v;
                if (b0Var == null || (placementScope = b0Var.f۱۰۵۹۱p) == null) {
                    placementScope = ((C۰۸۴۵t) p۰۶۲s0.H.a(n3.f۱۰۵۶۶a)).getPlacementScope();
                }
                p۰۶۲s0.K k3 = (p۰۶۲s0.K) obj;
                p۰۴۱l2.c cVar = k3.f۱۰۵۴۱I;
                p۰۰۹d0.b bVar = k3.f۱۰۵۴۲J;
                if (bVar != null) {
                    p۰۶۲s0.b0 b0VarA = n3.a();
                    long j8 = k3.f۱۰۵۴۳K;
                    float f4 = k3.f۱۰۵۴۴L;
                    placementScope.getClass();
                    p۰۵۶q0.O.a(placementScope, b0VarA);
                    b0VarA.d1(N0.h.c(j8, b0VarA.f۱۰۰۴۸l), f4, bVar);
                } else if (cVar == null) {
                    p۰۶۲s0.b0 b0VarA2 = n3.a();
                    long j9 = k3.f۱۰۵۴۳K;
                    float f5 = k3.f۱۰۵۴۴L;
                    placementScope.getClass();
                    p۰۵۶q0.O.a(placementScope, b0VarA2);
                    b0VarA2.e0(N0.h.c(j9, b0VarA2.f۱۰۰۴۸l), f5, null);
                } else {
                    p۰۶۲s0.b0 b0VarA3 = n3.a();
                    long j10 = k3.f۱۰۵۴۳K;
                    float f6 = k3.f۱۰۵۴۴L;
                    placementScope.getClass();
                    p۰۵۶q0.O.a(placementScope, b0VarA3);
                    b0VarA3.e0(N0.h.c(j10, b0VarA3.f۱۰۰۴۸l), f6, cVar);
                }
                return nVar2;
            case 11:
                p۰۴۱l2.c cVarK = ((l0) obj2).f۱۰۷۰۹h.k();
                if (cVarK != null) {
                    p۰۶۲s0.P p3 = (p۰۶۲s0.P) obj;
                    p3.getClass();
                    cVarK.i(new p۰۶۲s0.O(p3));
                }
                return nVar2;
            case 12:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) obj));
            case 13:
                M0 m3 = (M0) obj2;
                p۰۸۸z0.h hVar = m3.f۱۱۱۰۵l;
                p۰۸۸z0.h hVar2 = m3.f۱۱۱۰۶m;
                Float f7 = m3.f۱۱۱۰۳j;
                Float f8 = m3.f۱۱۱۰۴k;
                float fFloatValue = (hVar == null || f7 == null) ? 0.0f : ((Number) hVar.f۱۲۳۵۹a.invoke()).floatValue() - f7.floatValue();
                float fFloatValue2 = (hVar2 == null || f8 == null) ? 0.0f : ((Number) hVar2.f۱۲۳۵۹a.invoke()).floatValue() - f8.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    p۰۶۵t0.E e4 = (p۰۶۵t0.E) obj;
                    int iY = e4.y(m3.f۱۱۱۰۱h);
                    O0 o6 = (O0) e4.m().f(e4.f۱۱۰۵۳n);
                    if (o6 != null) {
                        try {
                            c1.h hVar3 = e4.f۱۱۰۵۴o;
                            if (hVar3 != null) {
                                hVar3.f۷۹۰۶a.setBoundsInScreen(e4.d(o6));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    e4.f۱۱۰۴۳d.invalidate();
                    O0 o7 = (O0) e4.m().f(iY);
                    if (o7 != null && (nVar = o7.f۱۱۱۴۰a) != null && (e3 = nVar.f۱۲۳۹۶c) != null) {
                        if (hVar != null) {
                            e4.f۱۱۰۵۶q.i(iY, hVar);
                        }
                        if (hVar2 != null) {
                            e4.f۱۱۰۵۷r.i(iY, hVar2);
                        }
                        e4.t(e3);
                    }
                }
                if (hVar != null) {
                    m3.f۱۱۱۰۳j = (Float) hVar.f۱۲۳۵۹a.invoke();
                }
                if (hVar2 != null) {
                    m3.f۱۱۱۰۴k = (Float) hVar2.f۱۲۳۵۹a.invoke();
                }
                return nVar2;
            case 14:
                ((p۰۶۶t1.o) obj2).e((s1.h) obj, false);
                return nVar2;
            case 15:
                Z.d dVar2 = (Z.d) obj2;
                if (dVar2 != null) {
                    return dVar2;
                }
                p۰۵۶q0.r rVar = (p۰۵۶q0.r) obj;
                if (!rVar.p()) {
                    rVar = null;
                }
                if (rVar != null) {
                    return X.k.g(0L, p۰۰۰a.a.l0(rVar.x()));
                }
                return null;
            case 16:
                H0.A a3 = (H0.A) obj2;
                InterfaceC۰۱۸۲d0 r11 = (InterfaceC۰۱۸۲d0) obj;
                if (!B0.I.a(a3.f۲۹۲۰b, ((H0.A) r11.getValue()).f۲۹۲۰b)) {
                    r11.setValue(a3);
                } else if (!p۰۴۵m2.j.a(a3.f۲۹۲۱c, ((H0.A) r11.getValue()).f۲۹۲۱c)) {
                    r11.setValue(a3);
                }
                return nVar2;
            default:
                ((p۰۷۹x.O) obj2).f۱۱۸۳۶u.i(new H0.l(((H0.m) obj).f۲۹۹۳e));
                return Boolean.TRUE;
        }
    }
}
