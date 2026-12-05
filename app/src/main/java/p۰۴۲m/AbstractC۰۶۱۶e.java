package p۰۴۲m;

import B.C۰۰۲۶x;
import H.C۰۱۸۱d;
import H.Z;
import T.b;
import T.r;
import Y1.n;
import c2.d;
import c2.i;
import java.util.concurrent.CancellationException;
import p۰۱۱d2.a;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۴۵m2.u;
import p۰۶۵t0.C۰۸۴۸u0;

/* JADX INFO: renamed from: m.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۶۱۶e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۶۲۵n f۹۰۸۷a = new C۰۶۲۵n(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C۰۶۲۶o f۹۰۸۸b = new C۰۶۲۶o(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C۰۶۲۷p f۹۰۸۹c = new C۰۶۲۷p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C۰۶۲۸q f۹۰۹۰d = new C۰۶۲۸q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C۰۶۲۵n f۹۰۹۱e = new C۰۶۲۵n(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C۰۶۲۶o f۹۰۹۲f = new C۰۶۲۶o(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C۰۶۲۷p f۹۰۹۳g = new C۰۶۲۷p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C۰۶۲۸q f۹۰۹۴h = new C۰۶۲۸q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static C۰۶۱۵d a(float f3) {
        return new C۰۶۱۵d(Float.valueOf(f3), n0.f۹۱۵۲a, Float.valueOf(0.01f), 8);
    }

    public static final Object b(float f3, float f4, float f5, InterfaceC۰۶۲۳l r18, e eVar, d dVar) throws Throwable {
        m0 m0Var = n0.f۹۱۵۲a;
        Float f6 = new Float(f3);
        Float f7 = new Float(f4);
        C۰۶۲۵n r8 = new C۰۶۲۵n(new Float(f5).floatValue());
        Object objC = c(new C۰۶۲۴m(m0Var, f6, r8, 56), new Y(r18, m0Var, f6, f7, r8), Long.MIN_VALUE, new C۰۰۲۶x(eVar), dVar);
        a aVar = a.f۸۰۵۰h;
        n nVar = n.f۶۷۷۲a;
        if (objC != aVar) {
            objC = nVar;
        }
        return objC == aVar ? objC : nVar;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0182  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1, types: [m2.u] */
    /* JADX WARN: Type inference failed for: r19v1, types: [m.m] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [m2.u] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [m2.u] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [m.m] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [m.m] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final Object c(C۰۶۲۴m r25, InterfaceC۰۶۲۰i r26, long j3, c cVar, d dVar) throws Throwable {
        T t3;
        ?? r4;
        ?? r9;
        ?? r3;
        C۰۶۲۲k r5;
        C۰۶۲۲k r6;
        c cVar2;
        Object objI;
        u uVar;
        Object objI2;
        C۰۶۲۴m r10 = r25;
        InterfaceC۰۶۲۰i r7 = r26;
        if (dVar instanceof T) {
            t3 = (T) dVar;
            int i3 = t3.f۸۹۹۵m;
            r4 = -2147483648;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                t3.f۸۹۹۵m = i3 - Integer.MIN_VALUE;
            } else {
                t3 = new T(dVar);
            }
        } else {
            t3 = new T(dVar);
        }
        T t4 = t3;
        Object obj = t4.f۸۹۹۴l;
        a aVar = a.f۸۰۵۰h;
        ?? r8 = t4.f۸۹۹۵m;
        C۰۸۴۸u0 r12 = C۰۸۴۸u0.f۱۱۴۲۸h;
        try {
            if (r8 == 0) {
                Y0.d.T(obj);
                Object objB = r7.b(0L);
                r rVarG = r7.g(0L);
                u uVar2 = new u();
                if (j3 == Long.MIN_VALUE) {
                    try {
                        V v3 = new V(uVar2, objB, r26, rVarG, r25, g(t4.getContext()), cVar);
                        t4.f۸۹۹۰h = r10;
                        t4.f۸۹۹۱i = r7;
                        cVar2 = cVar;
                        t4.f۸۹۹۲j = cVar2;
                        t4.f۸۹۹۳k = uVar2;
                        t4.f۸۹۹۵m = 1;
                        if (r26.a()) {
                            AbstractC۰۶۲۱j.b(t4.getContext().O(r12));
                            objI = C۰۱۸۱d.I(t4.getContext()).i(v3, t4);
                        } else {
                            objI = C۰۱۸۱d.I(t4.getContext()).i(new Z(6, v3), t4);
                        }
                        if (objI == aVar) {
                            return aVar;
                        }
                        r4 = r10;
                        r8 = uVar2;
                    } catch (CancellationException e3) {
                        e = e3;
                        r3 = uVar2;
                        r9 = r10;
                        r5 = (C۰۶۲۲k) r3.f۹۳۱۲h;
                        if (r5 != null) {
                            r5.f۹۱۳۸i.setValue(Boolean.FALSE);
                        }
                        r6 = (C۰۶۲۲k) r3.f۹۳۱۲h;
                        if (r6 != null && r6.f۹۱۳۶g == r9.f۹۱۴۶k) {
                            r9.f۹۱۴۸m = false;
                        }
                        throw e;
                    }
                } else {
                    cVar2 = cVar;
                    try {
                        uVar = uVar2;
                        try {
                            C۰۶۲۲k r13 = new C۰۶۲۲k(objB, r26.d(), rVarG, j3, r26.e(), j3, new U(r10, 1));
                            f(r13, j3, g(t4.getContext()), r26, r25, cVar);
                            uVar.f۹۳۱۲h = r13;
                            r4 = r10;
                            r8 = uVar;
                        } catch (CancellationException e4) {
                            e = e4;
                            r3 = uVar;
                            r9 = r10;
                            r5 = (C۰۶۲۲k) r3.f۹۳۱۲h;
                            if (r5 != null) {
                                r5.f۹۱۳۸i.setValue(Boolean.FALSE);
                            }
                            r6 = (C۰۶۲۲k) r3.f۹۳۱۲h;
                            if (r6 != null) {
                                r9.f۹۱۴۸m = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e5) {
                        e = e5;
                        uVar = uVar2;
                    }
                }
            } else if (r8 == 1) {
                u uVar3 = t4.f۸۹۹۳k;
                c cVar3 = t4.f۸۹۹۲j;
                InterfaceC۰۶۲۰i r11 = t4.f۸۹۹۱i;
                C۰۶۲۴m r14 = t4.f۸۹۹۰h;
                Y0.d.T(obj);
                cVar2 = cVar3;
                r7 = r11;
                r8 = uVar3;
                r4 = r14;
            } else {
                if (r8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u uVar4 = t4.f۸۹۹۳k;
                c cVar4 = t4.f۸۹۹۲j;
                InterfaceC۰۶۲۰i r15 = t4.f۸۹۹۱i;
                C۰۶۲۴m r16 = t4.f۸۹۹۰h;
                Y0.d.T(obj);
                cVar2 = cVar4;
                r7 = r15;
                r8 = uVar4;
                r4 = r16;
            }
            do {
                Object obj2 = r8.f۹۳۱۲h;
                j.c(obj2);
                if (!((Boolean) ((C۰۶۲۲k) obj2).f۹۱۳۸i.getValue()).booleanValue()) {
                    return n.f۶۷۷۲a;
                }
                W w3 = new W(r8, g(t4.getContext()), r7, r4, cVar2);
                t4.f۸۹۹۰h = r4;
                t4.f۸۹۹۱i = r7;
                t4.f۸۹۹۲j = cVar2;
                t4.f۸۹۹۳k = r8;
                t4.f۸۹۹۵m = 2;
                if (r7.a()) {
                    AbstractC۰۶۲۱j.b(t4.getContext().O(r12));
                    objI2 = C۰۱۸۱d.I(t4.getContext()).i(w3, t4);
                } else {
                    objI2 = C۰۱۸۱d.I(t4.getContext()).i(new Z(6, w3), t4);
                }
            } while (objI2 != aVar);
            return aVar;
        } catch (CancellationException e6) {
            e = e6;
            r9 = r4;
            r3 = r8;
        }
    }

    public static Object d(C۰۶۲۴m r11, Float f3, P p3, d dVar) throws Throwable {
        Object objC = c(r11, new Y(p3, r11.f۹۱۴۳h, r11.f۹۱۴۴i.getValue(), f3, r11.f۹۱۴۵j), r11.f۹۱۴۶k, X.f۹۰۱۲j, dVar);
        return objC == a.f۸۰۵۰h ? objC : n.f۶۷۷۲a;
    }

    public static final r e(r rVar) {
        r rVarC = rVar.c();
        int iB = rVarC.b();
        for (int i3 = 0; i3 < iB; i3++) {
            rVarC.e(rVar.a(i3), i3);
        }
        return rVarC;
    }

    public static final void f(C۰۶۲۲k r3, long j3, float f3, InterfaceC۰۶۲۰i r6, C۰۶۲۴m r7, c cVar) {
        long jC = f3 == 0.0f ? r6.c() : (long) ((j3 - r3.f۹۱۳۲c) / f3);
        r3.f۹۱۳۶g = j3;
        r3.f۹۱۳۴e.setValue(r6.b(jC));
        r3.f۹۱۳۵f = r6.g(jC);
        if (r6.f(jC)) {
            r3.f۹۱۳۷h = r3.f۹۱۳۶g;
            r3.f۹۱۳۸i.setValue(Boolean.FALSE);
        }
        j(r3, r7);
        cVar.i(r3);
    }

    public static final float g(i iVar) {
        r rVar = (r) iVar.O(b.f۶۴۵۶w);
        float fC = rVar != null ? rVar.C() : 1.0f;
        if (fC >= 0.0f) {
            return fC;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static P h(float f3, Object obj, int i3) {
        if ((i3 & 2) != 0) {
            f3 = 1500.0f;
        }
        if ((i3 & 4) != 0) {
            obj = null;
        }
        return new P(1.0f, f3, obj);
    }

    public static l0 i(int i3, int i4, InterfaceC۰۶۳۴x r3, int i5) {
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        if ((i5 & 4) != 0) {
            r3 = AbstractC۰۶۳۵y.f۹۱۹۵a;
        }
        return new l0(i3, i4, r3);
    }

    public static final void j(C۰۶۲۲k r5, C۰۶۲۴m r6) {
        r6.f۹۱۴۴i.setValue(r5.f۹۱۳۴e.getValue());
        r rVar = r6.f۹۱۴۵j;
        r rVar2 = r5.f۹۱۳۵f;
        int iB = rVar.b();
        for (int i3 = 0; i3 < iB; i3++) {
            rVar.e(rVar2.a(i3), i3);
        }
        r6.f۹۱۴۷l = r5.f۹۱۳۷h;
        r6.f۹۱۴۶k = r5.f۹۱۳۶g;
        r6.f۹۱۴۸m = ((Boolean) r5.f۹۱۳۸i.getValue()).booleanValue();
    }
}
