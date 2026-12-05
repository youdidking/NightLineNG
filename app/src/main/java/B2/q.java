package B2;

import B0.C۰۰۳۴f;
import B0.G;
import E.A0;
import E.C0;
import E.C۰۱۳۳y0;
import E.D1;
import E.N0;
import F.C۰۱۵۷u;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import android.view.DragEvent;
import androidx.lifecycle.EnumC۰۵۰۱n;
import androidx.lifecycle.InterfaceC۰۵۰۶t;
import io.nekohasekai.libbox.Libbox;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import p۰۰۱a0.AbstractC۰۴۵۹p;
import p۰۰۱a0.C۰۴۵۱h;
import p۰۰۱a0.C۰۴۵۳j;
import p۰۰۱a0.M;
import p۰۰۱a0.N;
import p۰۰۱a0.S;
import p۰۰۳b.C۰۵۲۰f;
import p۰۲۲g1.L;
import p۰۳۸l.C۰۶۰۷l;
import p۰۳۸l.E;
import p۰۳۸l.F;
import p۰۳۸l.P;
import p۰۴۲m.I;
import p۰۵۴p.C۰۶۸۵k;
import p۰۵۴p.C۰۷۱۱x0;
import p۰۵۴p.X;
import p۰۵۶q0.J;
import p۰۵۶q0.O;
import p۰۵۸r.K;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۶۲s0.q0;
import p۰۶۲s0.r0;
import p۰۶۵t0.C۰۸۴۵t;
import p۰۶۵t0.ViewOnDragListenerC۰۸۳۹p0;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۹x.n0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p۰۴۵m2.k implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۶۲۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۶۳۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۶۳۱k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۶۳۲l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(C0 c3, H2.e eVar) {
        super(1);
        this.f۶۲۹i = 7;
        L l3 = L.f۸۳۳۱i;
        this.f۶۳۰j = c3;
        this.f۶۳۱k = eVar;
        this.f۶۳۲l = l3;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:15:0x0074 A[PHI: r2 r4
  0x0074: PHI (r2v102 int) = (r2v66 int), (r2v105 int) binds: [B:31:0x00e4, B:14:0x0072] A[DONT_GENERATE, DONT_INLINE]
  0x0074: PHI (r4v26 int) = (r4v14 int), (r4v28 int) binds: [B:31:0x00e4, B:14:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) throws IllegalAccessException, InvocationTargetException {
        boolean zBooleanValue;
        Y1.n nVar;
        Y1.n nVar2;
        P p3;
        long j3;
        int iC;
        int iC2;
        C۰۴۵۳j r3;
        switch (this.f۶۲۹i) {
            case 0:
                B1.c cVarA = AbstractC۰۰۴۱a.a((p۰۴۱l2.c) this.f۶۳۰j, this.f۶۳۱k, null);
                if (cVarA != null) {
                    AbstractC۰۸۸۳z.m((c2.i) this.f۶۳۲l, cVarA);
                }
                return Y1.n.f۶۷۷۲a;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                D1 d3 = (D1) this.f۶۳۱k;
                AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) this.f۶۳۰j, null, 0, new A0(d3, fFloatValue, null), 3).Q(new C۰۱۳۳y0(d3, (p۰۴۱l2.a) this.f۶۳۲l, 1));
                return Y1.n.f۶۷۷۲a;
            case 2:
                O o3 = (O) obj;
                boolean zH = ((J) this.f۶۳۰j).H();
                C۰۱۵۷u r4 = (C۰۱۵۷u) this.f۶۳۱k;
                float fD = zH ? r4.f۲۰۵۰u.d().d(r4.f۲۰۵۰u.f۲۰۴۳h.getValue()) : r4.f۲۰۵۰u.g();
                X x3 = r4.f۲۰۵۲w;
                float f3 = x3 == X.f۹۷۹۶i ? fD : 0.0f;
                if (x3 != X.f۹۷۹۵h) {
                    fD = 0.0f;
                }
                O.d(o3, (p۰۵۶q0.P) this.f۶۳۲l, p۰۵۳o2.a.r0(f3), p۰۵۳o2.a.r0(fD));
                return Y1.n.f۶۷۷۲a;
            case 3:
                Q.h hVar = (Q.h) this.f۶۳۰j;
                LinkedHashMap linkedHashMap = hVar.f۶۱۵۷b;
                Object obj2 = this.f۶۳۱k;
                if (!(!linkedHashMap.containsKey(obj2))) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                hVar.f۶۱۵۶a.remove(obj2);
                LinkedHashMap linkedHashMap2 = hVar.f۶۱۵۷b;
                Q.f fVar = (Q.f) this.f۶۳۲l;
                linkedHashMap2.put(obj2, fVar);
                return new Q.g(fVar, hVar, obj2, 0);
            case 4:
                r0 r0Var = (r0) obj;
                W.d dVar = (W.d) r0Var;
                if (((ViewOnDragListenerC۰۸۳۹p0) ((C۰۸۴۵t) AbstractC۰۷۷۲g.u((W.d) this.f۶۳۱k)).getDragAndDropManager()).f۱۱۳۱۲b.contains(dVar)) {
                    DragEvent dragEvent = (DragEvent) ((B.X) this.f۶۳۲l).f۲۳۱h;
                    if (p۰۰۰a.a.N(dVar, X.d.g(dragEvent.getX(), dragEvent.getY()))) {
                        ((p۰۴۵m2.u) this.f۶۳۰j).f۹۳۱۲h = r0Var;
                        return q0.f۱۰۷۱۹j;
                    }
                }
                return q0.f۱۰۷۱۷h;
            case 5:
                Y.s sVar = (Y.s) obj;
                if (p۰۴۵m2.j.a(sVar, (Y.s) this.f۶۳۱k)) {
                    zBooleanValue = false;
                } else {
                    if (p۰۴۵m2.j.a(sVar, ((androidx.compose.ui.focus.b) this.f۶۳۲l).f۷۲۰۹f)) {
                        throw new IllegalStateException("Focus search landed at the root.".toString());
                    }
                    zBooleanValue = ((Boolean) ((p۰۴۱l2.c) this.f۶۳۰j).i(sVar)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                p۰۰۳b.D d4 = (p۰۰۳b.D) this.f۶۳۰j;
                InterfaceC۰۵۰۶t r5 = (InterfaceC۰۵۰۶t) this.f۶۳۱k;
                c.c cVar = (c.c) this.f۶۳۲l;
                d4.a(r5, cVar);
                return new N0(3, cVar);
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                Throwable th = (Throwable) obj;
                ((p۰۴۱l2.c) this.f۶۳۰j).i(th);
                H2.e eVar = (H2.e) this.f۶۳۱k;
                ((p۰۸۶y2.b) eVar.f۳۳۳۶k).i(th, false);
                do {
                    Object objD = ((p۰۸۶y2.b) eVar.f۳۳۳۶k).d();
                    nVar = null;
                    if (objD instanceof p۰۸۶y2.h) {
                        objD = null;
                    }
                    nVar2 = Y1.n.f۶۷۷۲a;
                    if (objD != null) {
                        ((p۰۴۱l2.e) this.f۶۳۲l).invoke(objD, th);
                        nVar = nVar2;
                    }
                } while (nVar != null);
                return nVar2;
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                return new Q.g((R.r) this.f۶۳۰j, this.f۶۳۱k, (C۰۶۰۷l) this.f۶۳۲l);
            case 9:
                M m3 = (M) obj;
                Y0 y3 = (Y0) this.f۶۳۰j;
                m3.a(y3 != null ? ((Number) y3.getValue()).floatValue() : 1.0f);
                Y0 y4 = (Y0) this.f۶۳۱k;
                m3.e(y4 != null ? ((Number) y4.getValue()).floatValue() : 1.0f);
                m3.g(y4 != null ? ((Number) y4.getValue()).floatValue() : 1.0f);
                Y0 y5 = (Y0) this.f۶۳۲l;
                m3.m(y5 != null ? ((S) y5.getValue()).f۶۹۴۵a : S.f۶۹۴۳b);
                return Y1.n.f۶۷۷۲a;
            case 10:
                int iOrdinal = ((p۰۳۸l.v) obj).ordinal();
                S s3 = null;
                E e3 = (E) this.f۶۳۱k;
                F f4 = (F) this.f۶۳۲l;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        s3 = (S) this.f۶۳۰j;
                    } else {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                        f4.f۸۷۵۵a.getClass();
                        p3 = e3.f۸۷۵۲a;
                    }
                    if (s3 != null) {
                        j3 = s3.f۶۹۴۵a;
                    } else {
                        j3 = S.f۶۹۴۳b;
                    }
                    return new S(j3);
                }
                e3.f۸۷۵۲a.getClass();
                p3 = f4.f۸۷۵۵a;
                p3.getClass();
                if (s3 != null) {
                    j3 = s3.f۶۹۴۵a;
                } else {
                    j3 = S.f۶۹۴۳b;
                }
                return new S(j3);
            case 11:
                C۰۵۲۰f r12 = new C۰۵۲۰f((EnumC۰۵۰۱n) this.f۶۳۱k, 1, (InterfaceC۰۱۸۲d0) ((Y0) this.f۶۳۲l));
                InterfaceC۰۵۰۶t r6 = (InterfaceC۰۵۰۶t) this.f۶۳۰j;
                r6.e().a(r12);
                return new I(r6, 4, r12);
            case 12:
                float fFloatValue2 = ((Number) obj).floatValue();
                C۰۶۸۵k r7 = (C۰۶۸۵k) this.f۶۳۰j;
                float f5 = r7.f۹۸۸۸w ? 1.0f : -1.0f;
                p۰۵۴p.A0 a1 = r7.f۹۸۸۷v;
                long jD = a1.d(a1.g(f5 * fFloatValue2));
                p۰۵۴p.A0 a3 = ((C۰۷۱۱x0) this.f۶۳۲l).f۹۹۷۶a;
                float f6 = a1.f(a1.d(p۰۵۴p.A0.a(a3, a3.f۹۶۳۴h, jD, 1))) * f5;
                if (Math.abs(f6) < Math.abs(fFloatValue2)) {
                    CancellationException cancellationException = new CancellationException("Scroll animation cancelled because scroll was not consumed (" + f6 + " < " + fFloatValue2 + ')');
                    cancellationException.initCause(null);
                    ((p۰۷۸w2.X) this.f۶۳۱k).b(cancellationException);
                }
                return Y1.n.f۶۷۷۲a;
            case 13:
                O o4 = (O) obj;
                p۰۵۸r.J j4 = (p۰۵۸r.J) this.f۶۳۰j;
                boolean z3 = j4.f۱۰۱۵۳w;
                p۰۵۶q0.P p4 = (p۰۵۶q0.P) this.f۶۳۱k;
                J j5 = (J) this.f۶۳۲l;
                if (z3) {
                    O.f(o4, p4, j5.l(j4.f۱۰۱۵۱u), j5.l(j4.f۱۰۱۵۲v));
                } else {
                    O.d(o4, p4, j5.l(j4.f۱۰۱۵۱u), j5.l(j4.f۱۰۱۵۲v));
                }
                return Y1.n.f۶۷۷۲a;
            case 14:
                O o5 = (O) obj;
                K k2 = (K) this.f۶۳۰j;
                long j6 = ((N0.h) k2.f۱۰۱۵۴u.i((J) this.f۶۳۱k)).f۴۶۰۰a;
                if (k2.f۱۰۱۵۵v) {
                    O.g(o5, (p۰۵۶q0.P) this.f۶۳۲l, (int) (j6 >> 32), (int) (j6 & 4294967295L));
                } else {
                    O.h(o5, (p۰۵۶q0.P) this.f۶۳۲l, (int) (j6 >> 32), (int) (j6 & 4294967295L), null, 12);
                }
                return Y1.n.f۶۷۷۲a;
            case 15:
                O o6 = (O) obj;
                p۰۵۸r.L l3 = (p۰۵۸r.L) this.f۶۳۰j;
                boolean z4 = l3.f۱۰۱۶۰y;
                p۰۵۶q0.P p5 = (p۰۵۶q0.P) this.f۶۳۱k;
                J j7 = (J) this.f۶۳۲l;
                if (z4) {
                    O.f(o6, p5, j7.l(l3.f۱۰۱۵۶u), j7.l(l3.f۱۰۱۵۷v));
                } else {
                    O.d(o6, p5, j7.l(l3.f۱۰۱۵۶u), j7.l(l3.f۱۰۱۵۷v));
                }
                return Y1.n.f۶۷۷۲a;
            case 16:
                p۰۵۸r.O o7 = (p۰۵۸r.O) this.f۶۳۲l;
                p۰۵۸r.M m4 = o7.f۱۰۱۶۵u;
                J j8 = (J) this.f۶۳۱k;
                O.d((O) obj, (p۰۵۶q0.P) this.f۶۳۰j, j8.l(m4.c(j8.getLayoutDirection())), j8.l(o7.f۱۰۱۶۵u.d()));
                return Y1.n.f۶۷۷۲a;
            case 17:
                O o8 = (O) obj;
                List list = (List) this.f۶۳۰j;
                int size = list.size();
                int i3 = 0;
                while (true) {
                    p۰۶۱s.o oVar = (p۰۶۱s.o) this.f۶۳۱k;
                    if (i3 >= size) {
                        if (oVar != null) {
                            oVar.b(o8);
                        }
                        ((InterfaceC۰۱۸۲d0) this.f۶۳۲l).getValue();
                        return Y1.n.f۶۷۷۲a;
                    }
                    p۰۶۱s.o oVar2 = (p۰۶۱s.o) list.get(i3);
                    if (oVar2 != oVar) {
                        oVar2.b(o8);
                    }
                    i3++;
                }
                break;
            case 18:
                R.r rVar = (R.r) this.f۶۳۰j;
                s1.h hVar2 = (s1.h) this.f۶۳۱k;
                rVar.add(hVar2);
                return new Q.g((p۰۶۶t1.o) this.f۶۳۲l, hVar2, rVar, 2);
            case 19:
                H0.A a4 = (H0.A) obj;
                ((InterfaceC۰۱۸۲d0) this.f۶۳۱k).setValue(a4);
                InterfaceC۰۱۸۲d0 r8 = (InterfaceC۰۱۸۲d0) this.f۶۳۲l;
                boolean z5 = !p۰۴۵m2.j.a((String) r8.getValue(), a4.f۲۹۱۹a.f۴۶۳a);
                C۰۰۳۴f r13 = a4.f۲۹۱۹a;
                r8.setValue(r13.f۴۶۳a);
                if (z5) {
                    ((p۰۴۱l2.c) this.f۶۳۰j).i(r13.f۴۶۳a);
                }
                return Y1.n.f۶۷۷۲a;
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                p۰۰۷c0.d dVar2 = (p۰۰۷c0.d) obj;
                p۰۷۹x.O o9 = (p۰۷۹x.O) this.f۶۳۰j;
                n0 n0VarD = o9.d();
                if (n0VarD != null) {
                    p۰۰۱a0.r rVarH = dVar2.a0().h();
                    long j9 = ((B0.I) o9.f۱۱۸۳۹x.getValue()).f۴۳۸a;
                    long j10 = ((B0.I) o9.f۱۱۸۴۰y.getValue()).f۴۳۸a;
                    long j11 = o9.f۱۱۸۳۸w;
                    boolean zB = B0.I.b(j9);
                    H0.t tVar = (H0.t) this.f۶۳۲l;
                    G g3 = n0VarD.f۱۲۰۳۳a;
                    C۰۴۵۱h r9 = o9.f۱۱۸۳۷v;
                    if (!zB) {
                        r9.e(j11);
                        iC = tVar.c(B0.I.e(j9));
                        iC2 = tVar.c(B0.I.d(j9));
                        if (iC != iC2) {
                            r3 = g3.j(iC, iC2);
                            rVarH.d(r3, r9);
                        }
                    } else if (B0.I.b(j10)) {
                        H0.A a5 = (H0.A) this.f۶۳۱k;
                        if (!B0.I.b(a5.f۲۹۲۰b)) {
                            r9.e(j11);
                            long j12 = a5.f۲۹۲۰b;
                            iC = tVar.c(B0.I.e(j12));
                            iC2 = tVar.c(B0.I.d(j12));
                            if (iC != iC2) {
                                r3 = g3.j(iC, iC2);
                                rVarH.d(r3, r9);
                            }
                        }
                    } else {
                        long jB = g3.f۴۲۶a.f۴۱۷b.b();
                        p۰۰۱a0.u uVar = new p۰۰۱a0.u(jB);
                        if (jB == 16) {
                            uVar = null;
                        }
                        long j13 = uVar != null ? uVar.f۶۹۸۴a : p۰۰۱a0.u.f۶۹۷۷b;
                        r9.e(p۰۰۱a0.u.b(p۰۰۱a0.u.d(j13) * 0.2f, j13));
                        int iC3 = tVar.c(B0.I.e(j10));
                        int iC4 = tVar.c(B0.I.d(j10));
                        if (iC3 != iC4) {
                            r3 = g3.j(iC3, iC4);
                            rVarH.d(r3, r9);
                        }
                    }
                    long j14 = g3.f۴۲۸c;
                    float f7 = (int) (j14 >> 32);
                    B0.n nVar3 = g3.f۴۲۷b;
                    boolean z6 = f7 < nVar3.f۴۸۹d || nVar3.f۴۸۸c || ((float) ((int) (j14 & 4294967295L))) < nVar3.f۴۹۰e;
                    B0.F f8 = g3.f۴۲۶a;
                    boolean z7 = z6 && !p۰۵۳o2.a.Q(f8.f۴۲۱f, 3);
                    if (z7) {
                        long j15 = g3.f۴۲۸c;
                        Z.d dVarG = X.k.g(0L, X.d.h((int) (j15 >> 32), (int) (j15 & 4294967295L)));
                        rVarH.f();
                        p۰۰۱a0.r.r(rVarH, dVarG);
                    }
                    B0.C c3 = f8.f۴۱۷b.f۴۴۰a;
                    M0.j jVar = c3.f۴۰۶m;
                    M0.m mVar = c3.f۳۹۴a;
                    if (jVar == null) {
                        jVar = M0.j.f۴۴۹۳b;
                    }
                    M0.j jVar2 = jVar;
                    N n3 = c3.f۴۰۷n;
                    if (n3 == null) {
                        n3 = N.f۶۹۲۲d;
                    }
                    N n4 = n3;
                    p۰۰۷c0.e eVar2 = c3.f۴۰۹p;
                    if (eVar2 == null) {
                        eVar2 = p۰۰۷c0.g.f۷۸۸۶a;
                    }
                    p۰۰۷c0.e eVar3 = eVar2;
                    try {
                        AbstractC۰۴۵۹p r10 = mVar.c();
                        M0.l lVar = M0.l.f۴۴۹۸a;
                        if (r10 != null) {
                            B0.n.h(g3.f۴۲۷b, rVarH, r10, mVar != lVar ? mVar.a() : 1.0f, n4, jVar2, eVar3);
                        } else {
                            B0.n.g(g3.f۴۲۷b, rVarH, mVar != lVar ? mVar.b() : p۰۰۱a0.u.f۶۹۷۷b, n4, jVar2, eVar3);
                        }
                    } finally {
                        if (z7) {
                            rVarH.b();
                        }
                    }
                }
                return Y1.n.f۶۷۷۲a;
            default:
                H0.G g4 = (H0.G) ((p۰۴۵m2.u) this.f۶۳۲l).f۹۳۱۲h;
                H0.A aR = ((p۰۸۷z.s) this.f۶۳۱k).r((List) obj);
                if (g4 != null) {
                    g4.a(null, aR);
                }
                ((p۰۴۱l2.c) this.f۶۳۰j).i(aR);
                return Y1.n.f۶۷۷۲a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Y.s sVar, androidx.compose.ui.focus.b bVar, p۰۴۱l2.c cVar) {
        super(1);
        this.f۶۲۹i = 5;
        this.f۶۳۱k = sVar;
        this.f۶۳۲l = bVar;
        this.f۶۳۰j = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(Object obj, Object obj2, Object obj3, int i3) {
        super(1);
        this.f۶۲۹i = i3;
        this.f۶۳۰j = obj;
        this.f۶۳۱k = obj2;
        this.f۶۳۲l = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ArrayList arrayList, p۰۶۱s.o oVar, boolean z3, InterfaceC۰۱۸۲d0 r4) {
        super(1);
        this.f۶۲۹i = 17;
        this.f۶۳۰j = arrayList;
        this.f۶۳۱k = oVar;
        this.f۶۳۲l = r4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p۰۸۷z.s sVar, p۰۴۱l2.c cVar, p۰۴۵m2.u uVar) {
        super(1);
        this.f۶۲۹i = 21;
        this.f۶۳۱k = sVar;
        this.f۶۳۰j = cVar;
        this.f۶۳۲l = uVar;
    }
}
